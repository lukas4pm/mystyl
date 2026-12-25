package de.mystyles;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;

public class Config {
    public float totemHand = 0.6f, totemPop = 0.5f, shield = 1f, items = 1f, hudScale = 1f;
    public boolean hud = true, fps = true, coords = true, armor = true, totemCount = true, noFire = false, zoom = true;
    public int color = 1, corner = 0;

    public static Config I = new Config();
    private static Path path() { return FabricLoader.getInstance().getConfigDir().resolve("mystyles.json"); }

    public static void load() {
        try {
            Config c = new Gson().fromJson(Files.readString(path()), Config.class);
            if (c != null) I = c;
        } catch (Exception ignored) { }
    }
    public static void save() {
        try { Files.writeString(path(), new Gson().toJson(I)); } catch (Exception ignored) { }
    }
}
