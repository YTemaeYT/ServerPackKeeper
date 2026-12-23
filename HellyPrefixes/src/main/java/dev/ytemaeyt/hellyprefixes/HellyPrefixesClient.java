package dev.ytemaeyt.hellyprefixes;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class HellyPrefixesClient implements ClientModInitializer {
    private static final Properties CONFIG = new Properties();
    private static String find = "Игрок";
    private static String replacement = "Император";
    private static boolean enabled = true;

    @Override
    public void onInitializeClient() {
        load();
    }

    public static String replace(String input) {
        if (!enabled || input == null || find.isEmpty()) return input;
        return input.replace(find, replacement);
    }

    public static String findText() {
        return find;
    }

    public static String replacementText() {
        return replacement;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void update(String source, String target, boolean active) {
        find = source == null ? "" : source;
        replacement = target == null ? "" : target;
        enabled = active;
        save();
    }

    private static Path configPath() {
        return MinecraftClient.getInstance().runDirectory.toPath()
                .resolve("config").resolve("hellyprefixes.properties");
    }

    private static void load() {
        Path path = configPath();
        if (!Files.isRegularFile(path)) return;
        try (InputStream input = Files.newInputStream(path)) {
            CONFIG.load(input);
            find = CONFIG.getProperty("find", find);
            replacement = CONFIG.getProperty("replacement", replacement);
            enabled = Boolean.parseBoolean(CONFIG.getProperty("enabled", "true"));
        } catch (IOException exception) {
            System.err.println("[HellyPrefixes] Could not load config: " + exception.getMessage());
        }
    }

    private static void save() {
        Path path = configPath();
        try {
            Files.createDirectories(path.getParent());
            CONFIG.setProperty("find", find);
            CONFIG.setProperty("replacement", replacement);
            CONFIG.setProperty("enabled", Boolean.toString(enabled));
            try (OutputStream output = Files.newOutputStream(path)) {
                CONFIG.store(output, "HellyPrefixes local settings");
            }
        } catch (IOException exception) {
            System.err.println("[HellyPrefixes] Could not save config: " + exception.getMessage());
        }
    }
}
