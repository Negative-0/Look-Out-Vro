package com.negativezero.lookoutvro.client;

import org.joml.Vector2i;

import com.negativezero.lookoutvro.client.config.LOVroConfig;

import me.shedaniel.autoconfig.AutoConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;

public class LOVroWarnScreen {

	private static float ticksWarned = 0;
	private static int FADE_DURATION = 40;
	private static float progress;

	public static void render(DrawContext context, RenderTickCounter ticker) {
		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!config.enabled) return;
		FADE_DURATION = config.fadeInTicks;
		if (ticksWarned<0) progress = ticksWarned-1+ticker.getTickProgress(false);
		else progress = ticksWarned-ticker.getTickProgress(false);
		progress = MathHelper.clamp(ticksWarned, 0, FADE_DURATION);
		drawScreen(context, ticker, progress/FADE_DURATION);	
	
	}
	
	public static void updateWarning(ClientWorld world) {
		MinecraftClient mc = MinecraftClient.getInstance();
		if (!world.getEntitiesByClass(CreeperEntity.class, Box.of(mc.getCameraEntity().getEntityPos(), 24, 24, 24), EntityPredicates.VALID_LIVING_ENTITY).isEmpty()) {
			if (ticksWarned<=FADE_DURATION) ticksWarned++;
		} else {
			if (ticksWarned > 0) ticksWarned--;
		}
	}

	private static void drawScreen(DrawContext context, RenderTickCounter ticker, float alpha) {
		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!config.enabled) return;
		MinecraftClient mc = MinecraftClient.getInstance();
		Vector2i vroSize = Util.getScaledSize(context, (17/22d), 0.25d);
		Vector2i chatSize = Util.getScaledSize(context, 16/9d, 0.25d);
		Vector2i cornerSize = Util.getScaledSize(context, 1, 0.13d);
		int edgePad = context.getScaledWindowWidth()/50;
		Util.drawTexture(context, config.vroOutfit.tex, context.getScaledWindowWidth()/25, context.getScaledWindowHeight()*24/25-vroSize.y, vroSize.x, vroSize.y, Math.max(alpha, Math.clamp(MathHelper.sin((mc.getCameraEntity().age+ticker.getTickProgress(false))*MathHelper.HALF_PI/400f),0,1)));
		int chatY = context.getScaledWindowHeight()*11/12-chatSize.y-vroSize.y;
		Util.drawTexture(context, HudTextures.CHAT_BUBBLE, context.getScaledWindowWidth()/10, chatY, chatSize.x, chatSize.y, alpha);
		int a2white = ColorHelper.getWhite(alpha);
		context.fill(context.getScaledWindowWidth()/11, chatY+chatSize.y*2/7, context.getScaledWindowWidth()/10+chatSize.x+context.getScaledWindowWidth()/10/11, chatY+chatSize.y*5/7, a2white);
		Text warningText = Text.translatable("gui.overlay.creeper_warning").setStyle(Style.EMPTY.withColor(Formatting.BLACK).withoutShadow());
		context.drawCenteredTextWithShadow(mc.textRenderer, warningText, context.getScaledWindowWidth()/10+chatSize.x/2, chatY+chatSize.y*5/11, a2white);
//		if (alpha>0.6f) context.drawGuiTexture(RenderPipelines.GUI_INVERT, HudTextures.CHAT_BUBBLE, context.getScaledWindowWidth()/10, chatY, chatSize.x, chatSize.y, alpha);
		float opacity = Math.abs(MathHelper.sin((mc.getCameraEntity().age+ticker.getTickProgress(false))*MathHelper.HALF_PI/40f));
		for (int i=0; i<4; i++) {
			Util.drawTexture(context, HudTextures.WARNING, i%2==0?edgePad:(context.getScaledWindowWidth()-edgePad-cornerSize.x), i/2==0?edgePad:(context.getScaledWindowHeight()-cornerSize.y-edgePad), cornerSize.x, cornerSize.y, opacity*alpha);
		}
	}

}