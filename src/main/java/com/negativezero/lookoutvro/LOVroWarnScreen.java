package com.negativezero.lookoutvro;

import org.joml.Vector2i;

import com.negativezero.lookoutvro.config.Config;

import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class LOVroWarnScreen {

	private static float ticksWarned = 0;
	private static int FADE_DURATION = 40;
	private static float progress;
	
	public static final Identifier SCREEN_ID = LookOutVro.id("warning_overlay");

	public static void render(GuiGraphics context, DeltaTracker ticker) {
//		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!Config.ENABLED.getAsBoolean()) return;
		FADE_DURATION = Config.FADE_IN_TICKS.getAsInt();
		if (ticksWarned<0) progress = ticksWarned-1+ticker.getGameTimeDeltaPartialTick(false);
		else progress = ticksWarned-ticker.getGameTimeDeltaPartialTick(false);
		progress = Mth.clamp(ticksWarned, 0, FADE_DURATION);
		drawScreen(context, ticker, progress/FADE_DURATION);	
	
	}
	
	public static void updateWarning(ClientLevel world) {
		Minecraft mc = Minecraft.getInstance();
		if (!world.getEntitiesOfClass(Creeper.class, AABB.ofSize(mc.getCameraEntity().position(), 24, 24, 24), EntitySelector.LIVING_ENTITY_STILL_ALIVE).isEmpty()) {
			if (ticksWarned<=FADE_DURATION) ticksWarned++;
		} else {
			if (ticksWarned > 0) ticksWarned--;
		}
	}

	private static void drawScreen(GuiGraphics context, DeltaTracker ticker, float alpha) {
//		LOVroConfig config = AutoConfig.getConfigHolder(LOVroConfig.class).getConfig();
		if (!Config.ENABLED.getAsBoolean()) return;
		Minecraft mc = Minecraft.getInstance();
		Vector2i vroSize = Util.getScaledSize(context, (17/22d), 0.25d);
		Vector2i chatSize = Util.getScaledSize(context, 16/9d, 0.25d);
		Vector2i cornerSize = Util.getScaledSize(context, 1, 0.13d);
		int edgePad = context.guiWidth()/50;
		Util.drawTexture(context, Config.VRO_OUTFIT.get().tex, context.guiWidth()/25, context.guiHeight()*24/25-vroSize.y, vroSize.x, vroSize.y, Math.max(alpha, Math.clamp(Mth.sin((mc.getCameraEntity().tickCount+ticker.getGameTimeDeltaPartialTick(false))*Mth.HALF_PI/400f),0,1)));
		int chatY = context.guiHeight()*11/12-chatSize.y-vroSize.y;
		Util.drawTexture(context, HudTextures.CHAT_BUBBLE, context.guiWidth()/10, chatY, chatSize.x, chatSize.y, alpha);
		int a2white = ARGB.white(alpha);
		context.fill(context.guiWidth()/11, chatY+chatSize.y*2/7, context.guiWidth()/10+chatSize.x+context.guiWidth()/10/11, chatY+chatSize.y*5/7, a2white);
		Component warningText = Component.translatable("gui.overlay.creeper_warning").setStyle(Style.EMPTY.withColor(ChatFormatting.BLACK).withoutShadow());
		context.drawCenteredString(mc.font, warningText, context.guiWidth()/10+chatSize.x/2, chatY+chatSize.y*5/11, a2white);
//		if (alpha>0.6f) context.drawGuiTexture(RenderPipelines.GUI_INVERT, HudTextures.CHAT_BUBBLE, context.getScaledWindowWidth()/10, chatY, chatSize.x, chatSize.y, alpha);
		float opacity = Math.abs(Mth.sin((mc.getCameraEntity().tickCount+ticker.getGameTimeDeltaPartialTick(false))*Mth.HALF_PI/40f));
		for (int i=0; i<4; i++) {
			Util.drawTexture(context, HudTextures.WARNING, i%2==0?edgePad:(context.guiWidth()-edgePad-cornerSize.x), i/2==0?edgePad:(context.guiHeight()-cornerSize.y-edgePad), cornerSize.x, cornerSize.y, opacity*alpha);
		}
	}

}