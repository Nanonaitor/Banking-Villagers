package com.nanonaitor.banking;

import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public final class ZombieBankerEntity extends EntityZombieVillager {
    public ZombieBankerEntity(World world) { super(world); enablePersistence(); forceBankerProfession(); }

    private void forceBankerProfession() {
        if (BankingVillagers.BANKER_PROFESSION == null) return;
        int id = net.minecraftforge.fml.common.registry.VillagerRegistry.getId(BankingVillagers.BANKER_PROFESSION);
        if (getProfession() != id) setProfession(id);
    }

    @Override public void onLivingUpdate() { forceBankerProfession(); super.onLivingUpdate(); }
    @Override public void readEntityFromNBT(NBTTagCompound tag) { super.readEntityFromNBT(tag); forceBankerProfession(); }
}
