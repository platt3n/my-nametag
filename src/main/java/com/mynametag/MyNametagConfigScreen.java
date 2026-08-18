package com.mynametag;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class MyNametagConfigScreen extends Screen {
	private final Screen parent;

	public MyNametagConfigScreen(Screen parent) {
		super(Component.translatable("mynametag.screen.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		this.addRenderableWidget(new StringWidget(this.width / 2 - 100, 20, 200, 20, this.title, this.font));

		this.addRenderableWidget(CycleButton.onOffBuilder(MyNametagConfig.isEnabled())
				.create(this.width / 2 - 100, this.height / 2 - 20, 200, 20,
						Component.translatable("mynametag.option.show_own_name"),
						(button, value) -> MyNametagConfig.setEnabled(value)));

		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
				.bounds(this.width / 2 - 100, this.height - 27, 200, 20)
				.build());
	}

	@Override
	public void onClose() {
		this.minecraft.gui.setScreen(this.parent);
	}
}
