package com.nanonaitor.banking;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashSet;
import java.util.Set;

final class BankVillageData extends SavedData {
    private final Set<String> processed = new HashSet<>();

    static BankVillageData get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(BankVillageData::load, BankVillageData::new, "banking_villagers_villages");
    }

    boolean has(String key) { return processed.contains(key); }
    void mark(String key) { if (processed.add(key)) setDirty(); }

    @Override public CompoundTag save(CompoundTag root) {
        ListTag values = new ListTag();
        processed.forEach(value -> values.add(StringTag.valueOf(value)));
        root.put("Processed", values); return root;
    }

    private static BankVillageData load(CompoundTag root) {
        BankVillageData data = new BankVillageData();
        ListTag values = root.getList("Processed", Tag.TAG_STRING);
        for (int i = 0; i < values.size(); i++) data.processed.add(values.getString(i));
        return data;
    }
}
