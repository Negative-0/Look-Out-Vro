package com.negativezero.lookoutvro;

import org.joml.Vector2i;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class Util {

	public static void renderOverlay(GuiGraphics context, ResourceLocation texture, float opacity) {
//		int i = ARGB.white(opacity);
//		context.blit(
//			texture,
//			0,
//			0,
//			0.0F,
//			0.0F,
//			context.guiWidth(),
//			context.guiHeight(),
//			context.guiWidth(),
//			context.guiHeight(),
//			i
//		);
	}
	
	public static void drawTexture(GuiGraphics context, ResourceLocation sprite, int x, int y, int width, int height, float opacity) {
//		int i = ARGB.white(opacity);
//		RenderSystem.disableDepthTest();
//		RenderSystem.depthMask(false);
		context.setColor(1.0F, 1.0F, 1.0F, opacity);
		context.blit(
//			RenderPipelines.GUI_TEXTURED,
			sprite,
			x,
			y,
			0.0F,
			0.0F,
			width,
			height,
			width,
			height
		);
		context.setColor(1.0F, 1.0F, 1.0F, 1.0F);
//		RenderSystem.depthMask(true);
//		RenderSystem.enableDepthTest();
	}

	public static Vector2i getScaledSize(GuiGraphics context, double ratio, double screenPercent) {
		int width = context.guiWidth();
		int height = context.guiHeight();
		if (height>width) height = (int) (width/ratio);
		else width = (int) (height*ratio);
		return new Vector2i(width, height).div((float) (1/screenPercent));
	}

	public static void drawTexture(GuiGraphics context, ResourceLocation vro, int x, int y, int width, int height) {
		drawTexture(context, vro, x, y, width, height, 1.0f);
	}
	
}
