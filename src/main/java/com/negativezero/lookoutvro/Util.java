package com.negativezero.lookoutvro;

import org.joml.Vector2i;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public class Util {

	public static void renderOverlay(GuiGraphics context, Identifier texture, float opacity) {
		int i = ARGB.white(opacity);
		context.blit(
			RenderPipelines.GUI_TEXTURED,
			texture,
			0,
			0,
			0.0F,
			0.0F,
			context.guiWidth(),
			context.guiHeight(),
			context.guiWidth(),
			context.guiHeight(),
			i
		);
	}
	
	public static void drawTexture(GuiGraphics context, Identifier sprite, int x, int y, int width, int height, float opacity) {
		int i = ARGB.white(opacity);
		context.blit(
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

	public static Vector2i getScaledSize(GuiGraphics context, double ratio, double screenPercent) {
		int width = context.guiWidth();
		int height = context.guiHeight();
		if (height>width) height = (int) (width/ratio);
		else width = (int) (height*ratio);
		return new Vector2i(width, height).div((float) (1/screenPercent));
	}

	public static void drawTexture(GuiGraphics context, Identifier vro, int x, int y, int width, int height) {
		drawTexture(context, vro, x, y, width, height, 1.0f);
	}
	
}
