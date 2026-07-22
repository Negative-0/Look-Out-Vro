package com.negativezero.lookoutvro.client;

import com.negativezero.lookoutvro.LookOutVro;
import com.negativezero.lookoutvro.client.config.LOVroConfig;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

public class LookOutVroClint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		// TODO Auto-generated method stub
		AutoConfig.register(LOVroConfig.class, Toml4jConfigSerializer::new);
//		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
//		LookOutVro.LOGGER.info("Config contains Enabled: {} FadeTicks: {}!", config.enabled, config.fadeInTicks);
		
		ClientTickEvents.START_WORLD_TICK.register(LOVroWarnScreen::updateWarning);
		HudElementRegistry.attachElementAfter(VanillaHudElements.MISC_OVERLAYS, LookOutVro.id("warning_overlay"), LOVroWarnScreen::render);

	}

}
