package com.nanonaitor.banking;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.level.Level;

public final class ZombieBankerEntity extends ZombieVillager {
    public ZombieBankerEntity(EntityType<? extends ZombieVillager> type, Level level) {
        super(type, level);
        setVillagerData(getVillagerData().setProfession(BankingVillagers.PROFESSION.get()));
        setPersistenceRequired();
    }

    @Override public void tick() {
        if (!level().isClientSide && getVillagerData().getProfession() != BankingVillagers.PROFESSION.get())
            setVillagerData(getVillagerData().setProfession(BankingVillagers.PROFESSION.get()));
        super.tick();
    }
}
