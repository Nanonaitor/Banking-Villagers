package com.nanonaitor.banking;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.JigsawReplacementProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent;

import java.util.HashSet;
import java.util.Set;

/** Adds one standalone bank location to 40% of newly generated villages. */
public final class VillageBanks {
    private static final ResourceLocation STALL = new ResourceLocation(BankingVillagers.ID, "village/bank_stall");
    private static final long SALT = 0x42414E4B5F535441L;
    private static final Set<String> PENDING = new HashSet<>();

    private VillageBanks() {}
    public static void register() { MinecraftForge.EVENT_BUS.addListener(VillageBanks::loaded); }

    private static void loaded(ChunkEvent.Load event) {
        if (!event.isNewChunk() || !(event.getLevel() instanceof ServerLevel level)) return;
        ChunkAccess chunk = event.getChunk();
        for (var entry : chunk.getAllStarts().entrySet()) {
            StructureStart start = entry.getValue();
            if (start == null || !start.isValid() || !start.getChunkPos().equals(chunk.getPos()) || !isVillage(level, entry.getKey())) continue;
            ChunkPos origin = start.getChunkPos();
            BoundingBox box = start.getBoundingBox();
            String key = key(level, origin);
            synchronized (PENDING) { if (!PENDING.add(key)) continue; }
            level.getServer().execute(() -> {
                try { generate(level, origin, box); }
                finally { synchronized (PENDING) { PENDING.remove(key); } }
            });
        }
    }

    private static boolean isVillage(ServerLevel level, Structure structure) {
        ResourceLocation id = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(structure);
        return id != null && id.getNamespace().equals("minecraft") && id.getPath().startsWith("village_");
    }

    private static void generate(ServerLevel level, ChunkPos origin, BoundingBox village) {
        BankVillageData data = BankVillageData.get(level);
        String key = key(level, origin);
        if (data.has(key)) return;
        data.mark(key);

        if (!BankConfig.GENERATE_VILLAGE_BANKS.get()) return;
        int chance = BankConfig.VILLAGE_CHANCE.get();
        if (chance <= 0) return;
        RandomSource random = RandomSource.create(level.getSeed() ^ origin.toLong() ^ SALT);
        if (random.nextInt(100) >= chance) return;

        StructureTemplate template = level.getStructureManager().get(STALL).orElse(null);
        if (template == null) return;
        Rotation rotation = Rotation.getRandom(random);
        Vec3i size = template.getSize(rotation);
        BlockPos position = choosePosition(level, village, size, random);
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                .addProcessor(JigsawReplacementProcessor.INSTANCE);
        template.placeInWorld(level, position, position, settings, random, Block.UPDATE_CLIENTS);
    }

    private static BlockPos choosePosition(ServerLevel level, BoundingBox village, Vec3i size, RandomSource random) {
        int centerX = village.getCenter().getX(), centerZ = village.getCenter().getZ();
        int first = random.nextInt(4);
        BlockPos fallback = null;
        for (int attempt = 0; attempt < 4; attempt++) {
            int side = (first + attempt) & 3;
            int x, z;
            if (side == 0) { x = village.maxX() + 6; z = centerZ - size.getZ() / 2; }
            else if (side == 1) { x = village.minX() - size.getX() - 6; z = centerZ - size.getZ() / 2; }
            else if (side == 2) { x = centerX - size.getX() / 2; z = village.maxZ() + 6; }
            else { x = centerX - size.getX() / 2; z = village.minZ() - size.getZ() - 6; }
            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x + size.getX() / 2, z + size.getZ() / 2) - 1;
            BlockPos candidate = new BlockPos(x, y, z);
            if (fallback == null) fallback = candidate;
            int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
            for (int dx : new int[]{0, Math.max(0, size.getX() - 1)}) for (int dz : new int[]{0, Math.max(0, size.getZ() - 1)}) {
                int height = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x + dx, z + dz);
                min = Math.min(min, height); max = Math.max(max, height);
            }
            if (max - min <= 3 && level.getFluidState(candidate).isEmpty()) return candidate;
        }
        return fallback == null ? new BlockPos(centerX, village.maxY() + 1, centerZ) : fallback;
    }

    private static String key(ServerLevel level, ChunkPos origin) {
        return level.dimension().location() + ":" + origin.x + ":" + origin.z;
    }
}
