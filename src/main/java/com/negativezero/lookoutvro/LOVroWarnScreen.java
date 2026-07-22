package com.negativezero.lookoutvro;

import org.joml.Vector2i;

import com.negativezero.lookoutvro.config.Config;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.gui.overlay.ForgeGui;

@OnlyIn(Dist.CLIENT)
public class LOVroWarnScreen {

	private static float ticksWarned = 0;
	private static int FADE_DURATION = 40;
	private static float progress;
	
	public static final ResourceLocation SCREEN_ID = LookOutVro.id("warning_overlay");

	public static void render(ForgeGui gui, GuiGraphics context, float partials, int width, int height) {
//		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!Config.ENABLED.get()) return;
		gui.setupOverlayRenderState(true, false);
		FADE_DURATION = Config.FADE_IN_TICKS.get();
		if (ticksWarned<0) progress = ticksWarned-1+partials;
		else progress = ticksWarned-partials;
		progress = Mth.clamp(ticksWarned, 0, FADE_DURATION);
		drawScreen(context, partials, progress/FADE_DURATION, width, height);	
	
	}
	
	public static void updateWarning(ClientLevel world) {
		Minecraft mc = Minecraft.getInstance();
		if (!world.getEntitiesOfClass(Creeper.class, AABB.ofSize(mc.getCameraEntity().position(), 24, 24, 24), EntitySelector.LIVING_ENTITY_STILL_ALIVE).isEmpty()) {
			if (ticksWarned<=FADE_DURATION) ticksWarned++;
		} else {
			if (ticksWarned > 0) ticksWarned--;
		}
	}

	@SuppressWarnings("unused")
	private static void drawScreen(GuiGraphics context, float ticker, float alpha) {
		drawScreen(context, ticker, alpha, context.guiWidth(), context.guiHeight());
	}

	private static void drawScreen(GuiGraphics context, float ticker, float alpha, int width, int height) {
//		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!Config.ENABLED.get()) return;
		Minecraft mc = Minecraft.getInstance();
		Vector2i vroSize = Util.getScaledSize(context, (17/22d), 0.25d);
		Vector2i chatSize = Util.getScaledSize(context, 16/9d, 0.25d);
		Vector2i cornerSize = Util.getScaledSize(context, 1, 0.13d);
		int edgePad = width/50;
		Util.drawTexture(context, Config.VRO_OUTFIT.get().tex, width/25, height*24/25-vroSize.y, vroSize.x, vroSize.y, Math.max(alpha, Mth.clamp(Mth.sin((mc.getCameraEntity().tickCount+ticker)*Mth.HALF_PI/400f),0,1)));
		int chatY = height*11/12-chatSize.y-vroSize.y;
		Util.drawTexture(context, HudTextures.CHAT_BUBBLE, width/10, chatY, chatSize.x, chatSize.y, alpha);
		float opacity = Mth.clamp(Math.abs(Mth.sin((mc.getCameraEntity().tickCount+ticker)*Mth.HALF_PI/40f)),0.0f,1.0f);
		for (int i=0; i<4; i++) {
			Util.drawTexture(context, HudTextures.WARNING, i%2==0?edgePad:(width-edgePad-cornerSize.x), i/2==0?edgePad:(height-cornerSize.y-edgePad), cornerSize.x, cornerSize.y, alpha*opacity);
		}
		int a2white = ARGB32.color((int)Mth.clamp(alpha*255, 0, 255), 255,255,255);
		context.fill(width/11, chatY+chatSize.y*2/7, width/10+chatSize.x+width/10/11, chatY+chatSize.y*5/7, a2white);
		Component warningText = Component.translatable("gui.overlay.creeper_warning").setStyle(Style.EMPTY.withColor(ChatFormatting.BLACK));
		FormattedCharSequence text = warningText.getVisualOrderText();
		if (ARGB32.alpha(a2white)>0)
			context.drawString(mc.font, text, width/10+chatSize.x/2-mc.font.width(text)/2, chatY+chatSize.y*5/11, a2white, false);
//		context.drawCenteredString(mc.font, warningText, context.guiWidth()/10+chatSize.x/2, chatY+chatSize.y*5/11, a2white);
//		if (alpha>0.6f) context.drawGuiTexture(RenderPipelines.GUI_INVERT, HudTextures.CHAT_BUBBLE, context.getScaledWindowWidth()/10, chatY, chatSize.x, chatSize.y, alpha);
//		Util.drawTexture(context, HudTextures.WARNING, width/10, chatY, chatSize.x, chatSize.y, alpha);
	}

}