package com.negativezero.lookoutvro;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = LookOutVro.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = LookOutVro.MODID, value = Dist.CLIENT)
public class LookOutVroClient {
	public LookOutVroClient(ModContainer container) {
		// Allows NeoForge to create a config screen for this mod's configs.
		// The config screen is accessed by going to the Mods screen > clicking on your
		// mod > clicking on config.
		// Do not forget to add translations for your config options to the en_us.json
		// file.
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
	}

	@SubscribeEvent
	static void onClientSetup(FMLClientSetupEvent event) {
		// Some client setup code
		LookOutVro.LOGGER.info("HELLO FROM CLIENT SETUP");
		LookOutVro.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
	}
	
	@SubscribeEvent
	static void onGuiRegister(RegisterGuiLayersEvent event) {
//    	ClientHooks.drawScreen(null, null, 0, 0, 0);
		event.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, LOVroWarnScreen.SCREEN_ID, LOVroWarnScreen::render);
	}

	@SubscribeEvent
	static void onWorldTick(LevelTickEvent.Pre event) {
		if (event.getLevel().isClientSide()) {
			LOVroWarnScreen.updateWarning((ClientLevel) event.getLevel());
		}
	}
}
