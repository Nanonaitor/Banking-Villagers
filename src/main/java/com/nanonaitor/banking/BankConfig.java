package com.nanonaitor.banking;
import net.minecraftforge.common.config.Config;
@Config(modid=BankingVillagers.ID)
public final class BankConfig {
 @Config.Comment("Starting slots. Reduced capacity retains occupied overflow for withdrawal only.") @Config.RangeInt(min=1,max=16384) public static int startingSlots=162;
 @Config.Comment("One-time bank space multiplier.") @Config.RangeInt(min=2,max=8) public static int spaceMultiplier=2;
 @Config.Comment("One-time bank stack multiplier. Withdrawals use normal stack sizes.") @Config.RangeInt(min=2,max=8) public static int stackMultiplier=2;
 @Config.Comment("Registry ID used as payment for both upgrades.") public static String currencyItem="minecraft:emerald";
 @Config.RangeInt(min=1,max=4096) public static int spaceCost=32;
 @Config.RangeInt(min=1,max=4096) public static int stackCost=64;
 @Config.Comment("Chance that a villager breeding baby is a banker, from 0 to 1.") @Config.RangeDouble(min=0,max=1) public static double babyBankerChance=.1;
 @Config.Comment("Whether newly generated villages may receive a bank location. Restart required.") public static boolean generateVillageBanks=true;
 @Config.Comment("Chance that a newly generated village receives exactly one bank location, from 0 to 100. Restart required.") @Config.RangeInt(min=0,max=100) public static int bankLocationChance=40;
 @Config.Comment("Give every player all of this mod's recipes in the vanilla recipe book when they join. Off: the book is left alone.") public static boolean unlockRecipesInBook=false;
}
