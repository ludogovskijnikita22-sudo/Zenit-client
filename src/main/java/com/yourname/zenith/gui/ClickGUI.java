package com.yourname.zenith.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClickGUI extends Screen {
    public ClickGUI() {
        super(Component.literal("Zenith ClickGUI"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Затемнение фона
        graphics.fill(0, 0, this.width, this.height, 0x80000000);

        int panelWidth = 110;
        int panelHeight = 240;
        int startX = this.width / 2 - (panelWidth * 5 + 40) / 2;
        int startY = 50;
        int panelColor = 0xCC1E1E1E;

        String[] categories = {"Combat", "Movement", "Render", "Player", "Utils"};

        for (int i = 0; i < categories.length; i++) {
            int x = startX + i * (panelWidth + 10);
            graphics.fill(x, startY, x + panelWidth, startY + panelHeight, panelColor);
            graphics.drawString(this.font, categories[i], x + 4, startY + 4, 0xFFFFFF);
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
