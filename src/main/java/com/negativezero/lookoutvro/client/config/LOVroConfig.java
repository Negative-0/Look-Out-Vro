package com.negativezero.lookoutvro.client.config;

import com.negativezero.lookoutvro.LookOutVro;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = LookOutVro.MOD_ID)
public class LOVroConfig implements ConfigData {
	public boolean enabled = true;
	
	@ConfigEntry.Gui.Tooltip()
	public boolean dangerPointer = false;
	
	@ConfigEntry.BoundedDiscrete(min = 1, max = 200)
	public int fadeInTicks = 40;
	
	public SkinType vroOutfit = SkinType.DEFAULT;
	
	@Override
	public void validatePostLoad() throws ValidationException {
		// TODO Auto-generated method stub
		if (fadeInTicks > 200 || fadeInTicks < 1) {
			fadeInTicks = 40;
		}
		ConfigData.super.validatePostLoad();
	}
}
