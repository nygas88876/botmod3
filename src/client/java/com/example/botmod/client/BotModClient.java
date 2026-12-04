package com.example.botmod.client;

import com.mojang.blaze3d.platform.InputUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class BotModClient implements ClientModInitializer {

    public static final BotManager MANAGER = new BotManager();
    private static KeyBinding openKey;

    @Override
    public void onInitializeClient() {
        // Domyślnie klawisz B, zmiana w Opcje -> Sterowanie
        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.botmod.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                client.setScreen(new BotScreen(MANAGER));
            }
        });
    }
}
