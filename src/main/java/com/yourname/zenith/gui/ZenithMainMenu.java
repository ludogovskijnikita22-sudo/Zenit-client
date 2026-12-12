package com.yourname.zenith.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ZenithMainMenu extends Screen {
    public ZenithMainMenu() {
        super(Component.literal("Zenith Client"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Тёмный полупрозрачный фон (можно заменить на blit с картинкой)
        graphics.fill(0, 0, this.width, this.height, 0x80000000);

        // Заголовок по центру
        graphics.drawCenteredString(this.font, "ZENITH CLIENT", this.width / 2, 40, 0xFFFFFF);

        // Пример кнопок (в реальном проекте используйте Button.builder в init())
        graphics.drawString(this.font, "Multiplayer", 40, 100, 0xFFFFFF);
        graphics.drawString(this.font, "Singleplayer", 40, 120, 0xFFFFFF);
        graphics.drawString(this.font, "Options...", 40, 140, 0xFFFFFF);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    // Перехват открытия ванильного меню
    public static class Events {
        @SubscribeEvent
        public static void onScreenOpening(ScreenEvent.Opening event) {
            if (event.getScreen() instanceof TitleScreen) {
                event.setNewScreen(new ZenithMainMenu());
            }
        }
    }
}
