package fox.ghosthitbox;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Properties;

public final class ConfigStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("ghosthitbox.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (var r = Files.newBufferedReader(FILE)) {
            p.load(r);
        } catch (IOException e) {
            return;
        }
        GhostConfig.enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
        for (Map.Entry<Block, Boolean> e : GhostConfig.BLOCKS.entrySet()) {
            String v = p.getProperty(Registries.BLOCK.getId(e.getKey()).getPath());
            if (v != null) e.setValue(Boolean.parseBoolean(v));
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(GhostConfig.enabled));
        for (Map.Entry<Block, Boolean> e : GhostConfig.BLOCKS.entrySet()) {
            p.setProperty(Registries.BLOCK.getId(e.getKey()).getPath(), Boolean.toString(e.getValue()));
        }
        try (var w = Files.newBufferedWriter(FILE)) {
            p.store(w, "Ghost Hitbox config");
        } catch (IOException ignored) {
        }
    }

    private ConfigStore() {}
}
