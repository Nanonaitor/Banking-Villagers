package com.nanonaitor.banking;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.npc.Villager;
import net.minecraftforge.network.NetworkHooks;

import java.util.function.BooleanSupplier;

/** Optional bridge used by remote-villager mods without making either mod a hard dependency. */
public final class RemoteBankAccess {
    private RemoteBankAccess() {}

    public static boolean open(ServerPlayer player, Villager banker, BooleanSupplier valid, Runnable close) {
        if (player == null || banker == null || !banker.isAlive() || !BankingVillagers.isBanker(banker)) return false;
        BankData.Account account = BankData.get(player.serverLevel()).account(player.getUUID());
        NetworkHooks.openScreen(player, new SimpleMenuProvider(
                (id, inventory, ignored) -> new BankMenu(id, inventory, account, banker, valid, close),
                Component.translatable("container.banking_villagers.bank")));
        return player.containerMenu instanceof BankMenu;
    }
}
