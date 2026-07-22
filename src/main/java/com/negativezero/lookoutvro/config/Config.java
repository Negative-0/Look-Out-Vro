package com.negativezero.lookoutvro.config;

import com.example.examplemod.ExampleMod;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@Mod.EventBusSubscriber(modid = ExampleMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLED = BUILDER
    		.comment("Enable/Disable the entire warning screen.")
    		.define("enabled", true);
    
    public static final ForgeConfigSpec.BooleanValue DANGER_POINTER = BUILDER
    		.comment("This feature has not been implemented yet.")
    		.define("dangerPointer", false);
    
    public static final ForgeConfigSpec.IntValue FADE_IN_TICKS = BUILDER
    		.comment("Time in ticks for screen fade-in")
    		.defineInRange("fadeInTicks", 40, 1, 200);
    
    public static final ForgeConfigSpec.EnumValue<SkinType> VRO_OUTFIT = BUILDER
    		.comment("Appearance of friend")
    		.defineEnum("vroOutfit", SkinType.DEFAULT);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
    	
    }

//    private static boolean validateItemName(final Object obj) {
//        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(Identifier.parse(itemName));
//    }
}
