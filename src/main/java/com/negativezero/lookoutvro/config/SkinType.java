package com.negativezero.lookoutvro.config;

import com.negativezero.lookoutvro.HudTextures;

import net.minecraft.resources.Identifier;

public enum SkinType{
	CRO(HudTextures.CRO),
	DEFAULT(HudTextures.VRO),
	GLO(HudTextures.GLO),
	SHMO(HudTextures.SHMO),
	SNO(HudTextures.SNO);
	
	public final Identifier tex;
	SkinType(Identifier textureloc) {
		tex = textureloc;
	}
}