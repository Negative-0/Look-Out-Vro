package com.negativezero.lookoutvro.client;

import org.joml.Vector2i;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class Util {
	
	public static MatrixStack stack;
	public final static float HALF_PI = Float.valueOf((float) (Math.PI/2.0d));

	public static void renderOverlay(DrawContext context, Identifier texture, float opacity) {
//		int i = ColorHelper.getWhite(opacity);
//		
//		context.drawTexture(
//			RenderPipelines.GUI_TEXTURED,
//			texture,
//			0,
//			0,
//			0.0F,
//			0.0F,
//			context.getScaledWindowWidth(),
//			context.getScaledWindowHeight(),
//			context.getScaledWindowWidth(),
//			context.getScaledWindowHeight(),
//			i
//		);
	}
	
	public static void drawTexture(DrawContext context, Identifier sprite, int x, int y, int width, int height, float opacity) {
		if (opacity<=0) return;
		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, opacity);
		context.drawTexture(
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
		RenderSystem.depthMask(true);
		RenderSystem.enableDepthTest();
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
	}

	public static Vector2i getScaledSize(double ratio, double screenPercent, DrawContext context) {
		int width = context.getScaledWindowWidth();
		int height = context.getScaledWindowHeight();
		if (height>width) height = (int) (width/ratio);
		else width = (int) (height*ratio);
		return new Vector2i(width, height).div((float) (1/screenPercent));
	}

	public static void drawTexture(DrawContext context, Identifier vro, int x, int y, int width, int height) {
		drawTexture(context, vro, x, y, width, height, 1.0f);
	}
	
}
