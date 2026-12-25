package de.mystyles;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.ArrayList;
import java.util.List;

public class Hud {
    public static final String[] COLORS = {"Weiß", "Aqua", "Pink", "Grün", "Regenbogen"};

    public static int color() {
        return switch (Config.I.color) {
            case 1 -> 0xFF55FFFF;
            case 2 -> 0xFFFF66CC;
            case 3 -> 0xFF55FF55;
            case 4 -> 0xFF000000 | java.awt.Color.HSBtoRGB((System.currentTimeMillis() % 4000) / 4000f, 0.7f, 1f);
            default -> 0xFFFFFFFF;
        };
    }

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        Config c = Config.I;
        if (!c.hud || mc.player == null || mc.options.hideGui || mc.getDebugOverlay().showDebugScreen()) return;

        List<String> lines = new ArrayList<>();
        if (c.fps) lines.add("FPS: " + mc.getFps());
        if (c.coords) {
            lines.add("XYZ: " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ());
            lines.add("Richtung: " + mc.player.getDirection().getName());
        }
        if (c.totemCount) {
            int n = 0;
            for (int i = 0; i < mc.player.getInventory().getContainerSize(); i++) {
                ItemStack s = mc.player.getInventory().getItem(i);
                if (s.is(Items.TOTEM_OF_UNDYING)) n += s.getCount();
            }
            lines.add("Totems: " + n);
        }
        List<ItemStack> gear = new ArrayList<>();
        if (c.armor) {
            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                ItemStack s = mc.player.getItemBySlot(slot);
                if (!s.isEmpty()) gear.add(s);
            }
        }

        int w = 0;
        for (String l : lines) w = Math.max(w, mc.font.width(l));
        w = Math.max(w, gear.size() * 18) + 8;
        int h = lines.size() * 11 + (gear.isEmpty() ? 0 : 20) + 6;
        float sc = c.hudScale;
        int sw = (int) (g.guiWidth() / sc), sh = (int) (g.guiHeight() / sc);
        int x = (c.corner == 1 || c.corner == 3) ? sw - w - 4 : 4;
        int y = c.corner >= 2 ? sh - h - 4 : 4;

        g.pose().pushPose();
        g.pose().scale(sc, sc, 1f);
        if (h > 6) {
            g.fill(x, y, x + w, y + h, 0x90000000);
            g.fill(x, y, x + 2, y + h, color());
            int ty = y + 4;
            for (String l : lines) { g.drawString(mc.font, l, x + 6, ty, color()); ty += 11; }
            int ix = x + 5;
            for (ItemStack s : gear) {
                g.renderItem(s, ix, ty);
                g.renderItemDecorations(mc.font, s, ix, ty);
                ix += 18;
            }
        }
        g.pose().popPose();
    }
}
