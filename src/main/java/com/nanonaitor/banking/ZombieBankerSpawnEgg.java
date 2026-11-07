package com.nanonaitor.banking;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeSpawnEggItem;

public final class ZombieBankerSpawnEgg extends ForgeSpawnEggItem {
    public ZombieBankerSpawnEgg() { super(BankingVillagers.ZOMBIE_BANKER, 0x315234, 0xD6B24F, new Properties()); }
    @Override public InteractionResult useOn(UseOnContext context) { return context.getPlayer()!=null&&context.getPlayer().getAbilities().instabuild?super.useOn(context):InteractionResult.FAIL; }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) { return player.getAbilities().instabuild?super.use(level,player,hand):InteractionResultHolder.fail(player.getItemInHand(hand)); }
}
