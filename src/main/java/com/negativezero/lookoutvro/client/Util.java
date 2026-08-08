package com.negativezero.lookoutvro.client;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3i;

public class Util {
	
	public static MatrixStack stack;
	public final static float HALF_PI = Float.valueOf((float) (Math.PI/2.0d));

	public static void renderOverlay(DrawableHelper context, Identifier texture, float opacity) {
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
	
	public static void drawTexture(DrawableHelper context, Identifier sprite, int x, int y, int width, int height, float opacity) {
//		int i = ColorHelper.getWhite(opacity);
//		MinecraftClient mc = MinecraftClient.getInstance();
		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, opacity);
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderTexture(0, sprite);
		DrawableHelper.drawTexture(
			stack,
			x,
			y,
			context.getZOffset(),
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

	public static Vec3i getScaledSize(double ratio, double screenPercent) {
		Window window = MinecraftClient.getInstance().getWindow();
		int width = window.getScaledWidth();
		int height = window.getScaledHeight();
		if (height>width) height = (int) (width/ratio);
		else width = (int) (height*ratio);
		return new Vec3i(width*screenPercent, height*screenPercent, width*screenPercent);
	}

	public static void drawTexture(DrawableHelper context, Identifier vro, int x, int y, int width, int height) {
		drawTexture(context, vro, x, y, width, height, 1.0f);
	}
	
}
