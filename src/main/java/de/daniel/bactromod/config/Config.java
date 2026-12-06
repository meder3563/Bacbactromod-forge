package de.daniel.bactromod.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import de.daniel.bactromod.BactroMod;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;

public class Config {

    private static final Path configPath = FMLPaths.CONFIGDIR.get().resolve("bactromod.json");
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static volatile ConfigData configData;

    static {
        try {
            if (!Files.exists(configPath)) {
                Files.createDirectories(configPath.getParent());
                save(new ConfigData());
            } else {
                try (Reader reader = Files.newBufferedReader(configPath)) {
                    configData = gson.fromJson(reader, ConfigData.class);
                    if (configData == null) configData = new ConfigData();
                } catch (RuntimeException | IOException e) {
                    Path backup = configPath.resolveSibling("bactromod_old_" + Instant.now().getEpochSecond() + ".json");
                    Files.move(configPath, backup);
                    BactroMod.LOGGER.warn("Config file is invalid, replaced with defaults. Backup: {}", backup);
                    save(new ConfigData());
                }
            }
        } catch (IOException e) {
            configData = new ConfigData();
            BactroMod.LOGGER.error("Could not load config file, using defaults.", e);
        }
    }

    public static void save(ConfigData config) {
        configData = config;
        try (Writer writer = Files.newBufferedWriter(configPath)) {
            gson.toJson(config, writer);
        } catch (IOException e) {
            BactroMod.LOGGER.error("Could not save config file.", e);
        }
    }

    public static ConfigData load() {
        if (configData == null) configData = new ConfigData();
        return configData;
    }

}
