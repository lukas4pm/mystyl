package de.mystyles;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class MyStyles implements ClientModInitializer {
    public static KeyMapping menuKey, zoomKey;

    @Override
    public void onInitializeClient() {
        Config.load();
        menuKey = key("Menü öffnen", GLFW.GLFW_KEY_RIGHT_SHIFT);
        zoomKey = key("Zoom", GLFW.GLFW_KEY_C);
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menuKey.consumeClick()) mc.setScreen(new MenuScreen());
        });
        HudRenderCallback.EVENT.register((g, delta) -> Hud.render(g));
    }

    private static KeyMapping key(String name, int code) {
        return KeyBindingHelper.registerKeyBinding(new KeyMapping(name, InputConstants.Type.KEYSYM, code, "My Styles"));
    }
}
