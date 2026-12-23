package com.nanonaitor.banking;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Optional: all of this mod's recipes in the vanilla recipe book. */
@Mod.EventBusSubscriber(modid = "banking_villagers")
public final class RecipeBook {
    private RecipeBook() {}

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!BankConfig.UNLOCK_RECIPES.get() || !(event.getEntity() instanceof ServerPlayer player)) return;
        player.awardRecipes(player.server.getRecipeManager().getRecipes().stream()
            .filter(recipe -> recipe.getId().getNamespace().equals("banking_villagers")).toList());
    }
}
