package de.mystyles;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.function.*;

public class MenuScreen extends Screen {
    private static final String[] CORNERS = {"Oben links", "Oben rechts", "Unten links", "Unten rechts"};
    private int count;

    public MenuScreen() { super(Component.literal("My Styles")); }

    @Override
    protected void init() {
        count = 0;
        Config c = Config.I;
        slider("Totem Hand", 0.1f, 1.5f, () -> c.totemHand, v -> c.totemHand = v);
        slider("Totem Pop", 0.1f, 1.5f, () -> c.totemPop, v -> c.totemPop = v);
        slider("Schild", 0.3f, 1.5f, () -> c.shield, v -> c.shield = v);
        slider("Items in der Hand", 0.3f, 1.5f, () -> c.items, v -> c.items = v);
        slider("Overlay-Größe", 0.5f, 2f, () -> c.hudScale, v -> c.hudScale = v);
        button(() -> "Farbe: " + Hud.COLORS[c.color], () -> c.color = (c.color + 1) % Hud.COLORS.length);
        button(() -> "Position: " + CORNERS[c.corner], () -> c.corner = (c.corner + 1) % 4);
        toggle("Overlay", () -> c.hud, () -> c.hud = !c.hud);
        toggle("FPS", () -> c.fps, () -> c.fps = !c.fps);
        toggle("Koordinaten", () -> c.coords, () -> c.coords = !c.coords);
        toggle("Rüstung", () -> c.armor, () -> c.armor = !c.armor);
        toggle("Totem-Zähler", () -> c.totemCount, () -> c.totemCount = !c.totemCount);
        toggle("Feuer ausblenden", () -> c.noFire, () -> c.noFire = !c.noFire);
        toggle("Zoom (Taste C)", () -> c.zoom, () -> c.zoom = !c.zoom);
    }

    private int nextX() { return width / 2 + (count % 2 == 0 ? -155 : 5); }
    private int nextY() { return 32 + (count++ / 2) * 23; }

    private void toggle(String name, BooleanSupplier get, Runnable flip) {
        button(() -> name + ": " + (get.getAsBoolean() ? "§aAN" : "§cAUS"), flip);
    }

    private void button(Supplier<String> label, Runnable action) {
        int x = nextX(), y = nextY();
        addRenderableWidget(Button.builder(Component.literal(label.get()), b -> {
            action.run();
            b.setMessage(Component.literal(label.get()));
        }).bounds(x, y, 150, 20).build());
    }

    private void slider(String name, float min, float max, Supplier<Float> get, Consumer<Float> set) {
        int x = nextX(), y = nextY();
        addRenderableWidget(new AbstractSliderButton(x, y, 150, 20, Component.empty(), (get.get() - min) / (max - min)) {
            { updateMessage(); }
            @Override protected void updateMessage() {
                setMessage(Component.literal(name + ": " + Math.round(get.get() * 100) + "%"));
            }
            @Override protected void applyValue() { set.accept((float) (min + value * (max - min))); }
        });
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, "✦ My Styles ✦", width / 2, 14, Hud.color());
    }

    @Override public void onClose() { Config.save(); super.onClose(); }
    @Override public boolean isPauseScreen() { return false; }
}
