package com.negativezero.lookoutvro;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.negativezero.lookoutvro.config.Config;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(LookOutVro.MODID)
public class LookOutVro {
	// Define mod id in a common place for everything to reference
	public static final String MODID = "lookoutvro";
	// Directly reference a slf4j logger
	public static final Logger LOGGER = LogUtils.getLogger();

	public LookOutVro() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		// Register the commonSetup method for modloading
		modEventBus.addListener(this::commonSetup);
		if (FMLEnvironment.dist == Dist.CLIENT) {
			modEventBus.addListener(LookOutVroClient::clientSetup);
			modEventBus.addListener(LookOutVroClient::onGuiRegister);
		}

		ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
	}

	private void commonSetup(final FMLCommonSetupEvent event) {
		// Some common setup code
		LOGGER.info("HELLO FROM COMMON SETUP");

//        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
//            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
//        }
//
//        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());
//
//        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
	}

	// You can use SubscribeEvent and let the Event Bus discover methods to call
//    @SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		// Do something when the server starts
//        LOGGER.info("HELLO from server starting");
	}

	public static ResourceLocation id(String string) {
		// TODO Auto-generated method stub
		return ResourceLocation.tryBuild(MODID, string);
	}
}
