package com.negativezero.lookoutvro.config;

import com.google.common.collect.ImmutableList;

import net.minecraft.client.OptionInstance;
import net.minecraft.client.OptionInstance.Enum;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;

@OnlyIn(Dist.CLIENT)
public class LOVroConfigScreen extends Screen {
    private static final int OPTIONS_LIST_TOP_HEIGHT = 24;
    private static final int OPTIONS_LIST_BOTTOM_OFFSET = 32;
    private static final int OPTIONS_LIST_ITEM_HEIGHT = 25;

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int DONE_BUTTON_TOP_OFFSET = 26;

    private OptionsList optionsList;

	public LOVroConfigScreen(Screen u, ForgeConfigSpec spec) {
		super(tText("lookoutvro.configuration.title"));
		// TODO Auto-generated constructor stub
		

	}
	
	@Override
	protected void init() {
		
		this.optionsList = new OptionsList(minecraft, width, height, OPTIONS_LIST_TOP_HEIGHT, height - OPTIONS_LIST_BOTTOM_OFFSET, OPTIONS_LIST_ITEM_HEIGHT);
		optionsList.addBig(OptionInstance.createBoolean("Enabled", bool -> Tooltip.create(tText("lookoutvro.configuration.enabled")), Config.ENABLED.get(), bool -> Config.ENABLED.set(bool)));
		optionsList.addBig(OptionInstance.createBoolean("Danger Pointer", bool -> Tooltip.create(tText("lookoutvro.configuration.dangerPointer.@Tooltip")), Config.DANGER_POINTER.get(), bool -> Config.DANGER_POINTER.set(bool)));
		OptionInstance.IntRange intRange = new OptionInstance.IntRange(1, 200);
		optionsList.addBig(new OptionInstance<Integer>("Fade in ticks", t -> Tooltip.create(tText("lookoutvro.configuration.fadeInTicks")), (t, u) -> t.copy().append(": ").append(Component.literal(u.toString())), intRange, Config.FADE_IN_TICKS.get(), t -> Config.FADE_IN_TICKS.set(t)));
		Enum<SkinType> enumRange = new Enum<SkinType>(ImmutableList.copyOf(SkinType.values()), SkinType.CODEC);
		optionsList.addBig(new OptionInstance<SkinType>("Vro Outfit", OptionInstance.<SkinType>noTooltip(), OptionInstance.<SkinType>forOptionEnum(), enumRange, Config.VRO_OUTFIT.get(), t -> Config.VRO_OUTFIT.set(t)));
		this.addWidget(optionsList);
        this.addRenderableWidget(Button.builder(tText("gui.done"), button -> this.onClose())
        		.bounds((this.width-BUTTON_WIDTH)/2, height - DONE_BUTTON_TOP_OFFSET, BUTTON_WIDTH, BUTTON_HEIGHT)
        		.build()
        		);
	}
	
	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		// TODO Auto-generated method stub
		this.renderBackground(guiGraphics);
        this.optionsList.render(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.drawCenteredString(this.font, this.title.getVisualOrderText(),
                this.width / 2, 8, 0xFFFFFF);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
	}
	
	private static Component tText(String translate) {
		return Component.translatable(translate);
	}

}
