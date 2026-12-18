
package com.connor.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ConfigManager {

    private final ModuleManager moduleManager;

    private final Path configPath = FabricLoader
            .getInstance()
            .getConfigDir()
            .resolve("connorcore.properties");

    public ConfigManager(ModuleManager moduleManager) {
        this.moduleManager = moduleManager;
    }

    public void save() {
        Properties properties = new Properties();

        for (Module module : moduleManager.getModules()) {
            properties.setProperty(
                    module.getName(),
                    String.valueOf(module.isEnabled())
            );
        }

        try {
            Files.createDirectories(configPath.getParent());

            try (OutputStream output =
                         Files.newOutputStream(configPath)) {
                properties.store(output, "ConnorCore Config");
            }
        } catch (IOException e) {
            System.err.println("[ConnorCore] Config save failed: " + e.getMessage());
        }
    }

    public void load() {
        if (!Files.exists(configPath)) return;

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(configPath)) {
            properties.load(input);

            for (Module module : moduleManager.getModules()) {
                String value = properties.getProperty(module.getName());

                if (value != null) {
                    module.setEnabled(Boolean.parseBoolean(value));
                }
            }
        } catch (IOException e) {
            System.err.println("[ConnorCore] Config load failed: " + e.getMessage());
        }
    }
}
