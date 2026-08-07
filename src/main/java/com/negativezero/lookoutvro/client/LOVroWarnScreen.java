package com.negativezero.lookoutvro.client;

import com.negativezero.lookoutvro.LookOutVro;
import com.negativezero.lookoutvro.client.config.LOVroConfig;

import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.hud.BackgroundHelper.ColorMixer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;

public class LOVroWarnScreen {

	private static float ticksWarned = 0;
	private static int FADE_DURATION = 40;
	private static float progress;

	public static void render(DrawableHelper context, float ticker) {
		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!config.enabled) return;
		FADE_DURATION = config.fadeInTicks;
		if (ticksWarned<0) progress = ticksWarned-1+ticker;
		else progress = ticksWarned-ticker;
		progress = MathHelper.clamp(ticksWarned, 0, FADE_DURATION);
		drawScreen(context, ticker, progress/FADE_DURATION);	
	
	}
	
	public static void oldRender(MatrixStack matrixStack, float tickDelta) {
		Util.stack = matrixStack;
		Util.stack.push();
		
		render(MinecraftClient.getInstance().inGameHud, tickDelta);
		
		Util.stack.pop();
	}
	
	public static void updateWarning(ClientWorld world) {
		LookOutVro.LOGGER.info("Updating warn!");
		MinecraftClient mc = MinecraftClient.getInstance();
		if (!world.getEntitiesByClass(CreeperEntity.class, Box.method_30048(24, 24, 24).offset(mc.getCameraEntity().getPos()), EntityPredicates.VALID_LIVING_ENTITY).isEmpty()) {
			if (ticksWarned<=FADE_DURATION) ticksWarned++;
		} else {
			if (ticksWarned > 0) ticksWarned--;
		}
	}

	private static void drawScreen(DrawableHelper context, float ticker, float alpha) {
		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!config.enabled) return;
		MinecraftClient mc = MinecraftClient.getInstance();
		int width = mc.getWindow().getScaledWidth();
		int height = mc.getWindow().getScaledHeight();
		Vec3i vroSize = Util.getScaledSize((17/22d), 0.25d);
		Vec3i chatSize = Util.getScaledSize(16/9d, 0.25d);
		Vec3i cornerSize = Util.getScaledSize(1, 0.13d);
		int edgePad = width/50;
		Util.drawTexture(context, config.vroOutfit.tex, width/25, height*24/25-vroSize.getY(), vroSize.getX(), vroSize.getY(), Math.max(alpha, MathHelper.clamp(MathHelper.sin((mc.getCameraEntity().age+ticker)*Util.HALF_PI/400f),0,1)));
		int chatY = height*11/12-chatSize.getY()-vroSize.getY();
		Util.drawTexture(context, HudTextures.CHAT_BUBBLE, width/10, chatY, chatSize.getX(), chatSize.getY(), alpha);
//		int a2white = ColorHelper.getWhite(alpha);
//		context.fill(, a2white);
		float opacity = Math.abs(MathHelper.sin((mc.getCameraEntity().age+ticker)*Util.HALF_PI/40f));
		for (int i=0; i<4; i++) {
			Util.drawTexture(context, HudTextures.WARNING, i%2==0?edgePad:(width-edgePad-cornerSize.getX()), i/2==0?edgePad:(height-cornerSize.getY()-edgePad), cornerSize.getX(), cornerSize.getY(), opacity*alpha);
		}
		int argb = ColorMixer.getArgb((int) MathHelper.clamp(alpha*255, 0, 255), 255, 255, 255);
		DrawableHelper.fill(Util.stack, width/11, chatY+chatSize.getY()*2/7, width/10+chatSize.getX()+width/10/11, chatY+chatSize.getY()*5/7, argb);
		Text warningText = new TranslatableText("gui.overlay.creeper_warning").setStyle(Style.EMPTY.withColor(Formatting.BLACK));
		OrderedText text = warningText.asOrderedText();
		if (ColorMixer.getAlpha(argb)>0) {
			mc.textRenderer.draw(Util.stack, text, width/10+chatSize.getX()/2-mc.textRenderer.getWidth(text)/2, chatY+chatSize.getY()*5/11, argb);
		}
//		DrawableHelper.drawCenteredText(Util.stack, mc.textRenderer, warningText, width/10+chatSize.getX()/2, chatY+chatSize.getY()*5/11, argb);
//		context.drawCenteredTextWithShadow(mc.textRenderer, warningText, width/10+chatSize.getX()/2, chatY+chatSize.getY()*5/11, a2white);
//		if (alpha>0.6f) context.drawGuiTexture(RenderPipelines.GUI_INVERT, HudTextures.CHAT_BUBBLE, width/10, chatY, chatSize.x, chatSize.y, alpha);
	}

}