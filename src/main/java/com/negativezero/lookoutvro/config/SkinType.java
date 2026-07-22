package com.negativezero.lookoutvro.config;

import com.mojang.serialization.Codec;
import com.negativezero.lookoutvro.HudTextures;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.OptionEnum;

public enum SkinType implements OptionEnum{
	CRO(HudTextures.CRO),
	DEFAULT(HudTextures.VRO),
	GLO(HudTextures.GLO),
	SHMO(HudTextures.SHMO),
	SNO(HudTextures.SNO);
	
	public final static Codec<SkinType> CODEC = Codec.STRING.xmap(t -> valueOf(t), t -> t.toString().toUpperCase());
	
	public final ResourceLocation tex;
	SkinType(ResourceLocation textureloc) {
		tex = textureloc;
	}
	@Override
	public int getId() {
		return this.ordinal();
	}
	@Override
	public String getKey() {
		// TODO Auto-generated method stub
		return this.name().toUpperCase();
	}
}