
package com.connor.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ConnorMenuScreen extends Screen {

    public ConnorMenuScreen() {
        super(Text.literal("ConnorCore"));
    }

    @Override
    protected void init() {
        if (ClientInitializer.getContext() == null) return;

        int buttonWidth = 150;
        int buttonHeight = 24;
        int gap = 8;
        int columns = 2;

        int startX = (this.width - (buttonWidth * columns + gap)) / 2;
        int startY = 55;

        var modules = ClientInitializer.getContext()
                .getModuleManager()
                .getModules();

        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);

            int column = i % columns;
            int row = i / columns;

            int x = startX + column * (buttonWidth + gap);
            int y = startY + row * (buttonHeight + gap);

            addDrawableChild(ButtonWidget.builder(
                    Text.literal(module.getName() + ": "
                            + (module.isEnabled() ? "ON" : "OFF")),
                    button -> {
                        module.toggle();
                        this.client.setScreen(new ConnorMenuScreen());
                    }
            ).dimensions(x, y, buttonWidth, buttonHeight).build());
        }

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Закрыть"),
                button -> this.client.setScreen(null)
        ).dimensions(this.width / 2 - 75, this.height - 35, 150, 24).build());
    }

    @Override
    public void render(
            net.minecraft.client.gui.DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        this.renderBackground(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "CONNORCORE",
                this.width / 2,
                25,
                0xFFB56BFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
