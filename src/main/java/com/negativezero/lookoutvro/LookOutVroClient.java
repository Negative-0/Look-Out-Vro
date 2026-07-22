package com.negativezero.lookoutvro;

import com.negativezero.lookoutvro.config.Config;
import com.negativezero.lookoutvro.config.LOVroConfigScreen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.ConfigScreenHandler.ConfigScreenFactory;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.event.TickEvent.LevelTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
//@OnlyIn(value = Dist.CLIENT)
@Mod(value = LookOutVro.MODID)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = LookOutVro.MODID, value = Dist.CLIENT)
public class LookOutVroClient {
	public LookOutVroClient(ModContainer container) {
		// Allows NeoForge to create a config screen for this mod's configs.
		// The config screen is accessed by going to the Mods screen > clicking on your
		// mod > clicking on config.
		// Do not forget to add translations for your config options to the en_us.json
		// file.
	}

    static void clientSetup(final FMLClientSetupEvent event) {
		LookOutVro.LOGGER.info("HELLO FROM CLIENT SETUP");
		LookOutVro.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
		ModContainer modContainer = ModLoadingContext.get().getActiveContainer();
		modContainer.registerExtensionPoint(ConfigScreenFactory.class, 
				() -> new ConfigScreenFactory((t, u) -> new LOVroConfigScreen(u, Config.SPEC)));

	}
	
	static void onGuiRegister(RegisterGuiOverlaysEvent event) {
		LookOutVro.LOGGER.info("Registered screen for Vro.");
		event.registerBelow(VanillaGuiOverlay.HOTBAR.id(), LOVroWarnScreen.SCREEN_ID.getPath(), LOVroWarnScreen::render);
	}

	@SubscribeEvent
	static void onWorldTick(LevelTickEvent event) {
		if (event.level.isClientSide()) {
//			LookOutVro.LOGGER.info("Ticked client world");
			LOVroWarnScreen.updateWarning((ClientLevel) event.level);
		}
	}
}
