package com.example.botmod.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.List;

public class BotScreen extends Screen {

    private static final int MAX_BOTS = 10;

    private final BotManager manager;
    private TextFieldWidget nickField;
    private TextFieldWidget countField;

    public BotScreen(BotManager manager) {
        super(Text.literal("Bot Panel"));
        this.manager = manager;
    }

    @Override
    protected void init() {
        int cx = width / 2;

        nickField = new TextFieldWidget(textRenderer, cx - 100, 50, 200, 20, Text.literal("Nick"));
        nickField.setMaxLength(16);
        nickField.setText("Bot");
        addDrawableChild(nickField);

        countField = new TextFieldWidget(textRenderer, cx - 100, 90, 200, 20, Text.literal("Ilość"));
        countField.setMaxLength(2);
        countField.setText("1");
        addDrawableChild(countField);

        addDrawableChild(ButtonWidget.builder(Text.literal("Start"), b -> {
            int count = parseCount();
            manager.start(nickField.getText().trim(), count);
        }).dimensions(cx - 100, 125, 95, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Stop"), b -> manager.stopAll())
                .dimensions(cx + 5, 125, 95, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Zamknij"), b -> close())
                .dimensions(cx - 100, height - 28, 200, 20).build());
    }

    private int parseCount() {
        try {
            int n = Integer.parseInt(countField.getText().trim());
            return Math.max(1, Math.min(MAX_BOTS, n));
        } catch (NumberFormatException e) {
            manager.log("Zła liczba botów, ustawiam 1");
            return 1;
        }
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xCC101418);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int cx = width / 2;

        context.drawCenteredTextWithShadow(textRenderer, Text.literal("BOT PANEL"), cx, 12, 0xFFFFFF);

        context.drawTextWithShadow(textRenderer, Text.literal("Nick:"), cx - 100, 40, 0xAAAAAA);
        context.drawTextWithShadow(textRenderer, Text.literal("Ilość botów (1-" + MAX_BOTS + "):"), cx - 100, 80, 0xAAAAAA);

        context.drawTextWithShadow(textRenderer, Text.literal("Aktywne: " + manager.getBotCount()),
                cx - 100, 150, 0x55FFFF);

        int top = 170;
        int bottom = height - 36;
        context.fill(cx - 150, top, cx + 150, bottom, 0xAA000000);
        context.drawBorder(cx - 150, top, 300, bottom - top, 0xFF444444);

        List<String> lines = manager.getLog();
        int maxLines = (bottom - top - 8) / 10;
        int start = Math.max(0, lines.size() - maxLines);
        int y = top + 4;
        for (int i = start; i < lines.size(); i++) {
            context.drawTextWithShadow(textRenderer, Text.literal(lines.get(i)), cx - 145, y, 0x55FF55);
            y += 10;
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
