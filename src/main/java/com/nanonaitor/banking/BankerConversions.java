package com.nanonaitor.banking;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraftforge.event.entity.living.LivingConversionEvent;

final class BankerConversions {
    private BankerConversions() {}

    static void converted(LivingConversionEvent.Post event) {
        LivingEntity original = event.getEntity();
        LivingEntity vanilla = event.getOutcome();
        if (!(vanilla.level() instanceof ServerLevel level)) return;

        if (original instanceof BankerEntity && vanilla instanceof ZombieVillager zombie && !(zombie instanceof ZombieBankerEntity)) {
            ZombieBankerEntity replacement = BankingVillagers.ZOMBIE_BANKER.get().create(level);
            if (replacement == null) return;
            copy(vanilla, replacement);
            replacement.setBaby(zombie.isBaby());
            replacement.setVillagerData(zombie.getVillagerData().setProfession(BankingVillagers.PROFESSION.get()));
            vanilla.discard(); level.addFreshEntity(replacement);
        } else if (original instanceof ZombieBankerEntity && vanilla instanceof Villager villager && !(villager instanceof BankerEntity)) {
            BankerEntity replacement = BankingVillagers.BANKER.get().create(level);
            if (replacement == null) return;
            copy(vanilla, replacement);
            replacement.setBaby(villager.isBaby());
            replacement.setVillagerData(villager.getVillagerData().setProfession(BankingVillagers.PROFESSION.get()));
            vanilla.discard(); level.addFreshEntity(replacement);
        }
    }

    private static void copy(LivingEntity from, LivingEntity to) {
        to.copyPosition(from);
        to.setCustomName(from.getCustomName());
        to.setCustomNameVisible(from.isCustomNameVisible());
        to.setInvulnerable(from.isInvulnerable());
        to.setNoGravity(from.isNoGravity());
        to.setHealth(Math.min(to.getMaxHealth(), Math.max(1, from.getHealth())));
        if (to instanceof net.minecraft.world.entity.Mob mob) {
            mob.setNoAi(from instanceof net.minecraft.world.entity.Mob source && source.isNoAi());
            mob.setPersistenceRequired();
        }
    }
}
