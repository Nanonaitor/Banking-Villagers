package com.nanonaitor.banking;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

/** Optional: all of this mod's recipes in the vanilla recipe book. */
@Mod.EventBusSubscriber(modid = "banking_villagers")
public final class RecipeBook {
    private RecipeBook() {}

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!BankConfig.unlockRecipesInBook) return;
        List<IRecipe> own = new ArrayList<>();
        for (IRecipe recipe : CraftingManager.REGISTRY)
            if (recipe.getRegistryName().getResourceDomain().equals("banking_villagers")) own.add(recipe);
        event.player.unlockRecipes(own);
    }
}
