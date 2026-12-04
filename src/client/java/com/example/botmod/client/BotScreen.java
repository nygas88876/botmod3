package com.example.botmod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class BotScreen extends Screen {

    private static final int MAX_BOTS = 10;

    private final BotManager manager;
    private EditBox nickField;
    private EditBox countField;

    public BotScreen(BotManager manager) {
        super(Component.literal("Bot Panel"));
        this.manager = manager;
    }

    @Override
    protected void init() {
        int cx = width / 2;

        nickField = new EditBox(font, cx - 100, 50, 200, 20, Component.literal("Nick"));
        nickField.setMaxLength(16);
        nickField.setValue("Bot");
        addRenderableWidget(nickField);

        countField = new EditBox(font, cx - 100, 90, 200, 20, Component.literal("Ilość"));
        countField.setMaxLength(2);
        countField.setValue("1");
        addRenderableWidget(countField);

        addRenderableWidget(Button.builder(Component.literal("Start"), b -> {
            int count = parseCount();
            manager.start(nickField.getValue().trim(), count);
        }).bounds(cx - 100, 125, 95, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Stop"), b -> manager.stopAll())
                .bounds(cx + 5, 125, 95, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Zamknij"), b -> onClose())
                .bounds(cx - 100, height - 28, 200, 20).build());
    }

    private int parseCount() {
        try {
            int n = Integer.parseInt(countField.getValue().trim());
            return Math.max(1, Math.min(MAX_BOTS, n));
        } catch (NumberFormatException e) {
            manager.log("Zła liczba botów, ustawiam 1");
            return 1;
        }
    }

    @Override
    protected void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0xCC101418);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);

        int cx = width / 2;

        g.drawCenteredString(font, Component.literal("§lBOT PANEL"), cx, 12, 0xFFFFFF);

        g.drawString(font, Component.literal("Nick:"), cx - 100, 40, 0xAAAAAA);
        g.drawString(font, Component.literal("Ilość botów (1-" + MAX_BOTS + "):"), cx - 100, 80, 0xAAAAAA);

        g.drawString(font, Component.literal("Aktywne: " + manager.getBotCount()),
                cx - 100, 150, 0x55FFFF);

        int top = 170;
        int bottom = height - 36;
        g.fill(cx - 150, top, cx + 150, bottom, 0xAA000000);
        g.renderOutline(cx - 150, top, 300, bottom - top, 0xFF444444);

        List<String> lines = manager.getLog();
        int maxLines = (bottom - top - 8) / 10;
        int start = Math.max(0, lines.size() - maxLines);
        int y = top + 4;
        for (int i = start; i < lines.size(); i++) {
            g.drawString(font, Component.literal(lines.get(i)), cx - 145, y, 0x55FF55);
            y += 10;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
