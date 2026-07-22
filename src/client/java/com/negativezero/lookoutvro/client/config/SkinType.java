package com.negativezero.lookoutvro.client.config;

import com.negativezero.lookoutvro.client.HudTextures;

import net.minecraft.util.Identifier;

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