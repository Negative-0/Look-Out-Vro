package com.negativezero.lookoutvro.client;

import org.joml.Vector2i;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;

public class Util {

	public static void renderOverlay(DrawContext context, Identifier texture, float opacity) {
		int i = ColorHelper.getWhite(opacity);
		context.drawTexture(
			RenderPipelines.GUI_TEXTURED,
			texture,
			0,
			0,
			0.0F,
			0.0F,
			context.getScaledWindowWidth(),
			context.getScaledWindowHeight(),
			context.getScaledWindowWidth(),
			context.getScaledWindowHeight(),
			i
		);
	}
	
	public static void drawTexture(DrawContext context, Identifier sprite, int x, int y, int width, int height, float opacity) {
		int i = ColorHelper.getWhite(opacity);
		context.drawTexture(
			RenderPipelines.GUI_TEXTURED,
			sprite,
			x,
			y,
			0.0F,
			0.0F,
			width,
			height,
			width,
			height,
			i
		);
	}

	public static Vector2i getScaledSize(DrawContext context, double ratio, double screenPercent) {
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
