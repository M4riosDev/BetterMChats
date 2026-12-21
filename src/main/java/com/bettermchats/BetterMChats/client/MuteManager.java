package com.bettermchats.BetterMChats.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.bettermchats.BetterMChats.FiveMHudMod;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class MuteManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String MUTE_FILE_NAME = "muted_channels.json";
    private static final Set<String> MUTED_CHANNELS = new HashSet<>();
    private static File configDir;

    public static void init() {
        loadFrom(new File(Minecraft.getInstance().gameDirectory, "config/bettermchats"));
    }

    static void loadFrom(File directory) {
        configDir = directory;
        MUTED_CHANNELS.clear();
        try {
            if (!configDir.exists()) {
                configDir.mkdirs();
            }
            loadMutedChannels();
        } catch (Exception e) {
            FiveMHudMod.LOGGER.error("[BetterMChats] Failed to initialize MuteManager", e);
        }
    }

    static String normalize(String channel) {
        String key = channel.trim().toUpperCase(Locale.ROOT);
        return switch (key) {
            case "TWT" -> "TWITTER";
            case "AD" -> "ADVERTISEMENT";
            case "ANON" -> "ANONYMOUS";
            default -> key;
        };
    }

    public static void muteChannel(String channel) {
        String normalized = normalize(channel);
        MUTED_CHANNELS.add(normalized);
        saveMutedChannels();
    }

    public static void unmuteChannel(String channel) {
        String normalized = normalize(channel);
        MUTED_CHANNELS.remove(normalized);
        saveMutedChannels();
    }

    public static void toggleMute(String channel) {
        String normalized = normalize(channel);
        if (MUTED_CHANNELS.contains(normalized)) {
            unmuteChannel(normalized);
        } else {
            muteChannel(normalized);
        }
    }

    public static boolean isChannelMuted(String channel) {
        if (channel == null || channel.isEmpty()) return false;
        return MUTED_CHANNELS.contains(normalize(channel));
    }

    public static Set<String> getMutedChannels() {
        return new HashSet<>(MUTED_CHANNELS);
    }

    private static void loadMutedChannels() {
        try {
            File file = new File(configDir, MUTE_FILE_NAME);
            if (file.exists()) {
                try (FileReader reader = new FileReader(file)) {
                    MuteData data = GSON.fromJson(reader, MuteData.class);
                    if (data != null && data.mutedChannels != null) {
                        for (String channel : data.mutedChannels) {
                            if (channel != null && !channel.isBlank()) {
                                MUTED_CHANNELS.add(normalize(channel));
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            FiveMHudMod.LOGGER.error("[BetterMChats] Failed to load muted channels", e);
        }
    }

    private static void saveMutedChannels() {
        try {
            File file = new File(configDir, MUTE_FILE_NAME);
            MuteData data = new MuteData();
            data.mutedChannels.addAll(MUTED_CHANNELS);
            
            try (FileWriter writer = new FileWriter(file)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception e) {
            FiveMHudMod.LOGGER.error("[BetterMChats] Failed to save muted channels", e);
        }
    }

    private static class MuteData {
        public Set<String> mutedChannels = new HashSet<>();
    }
}
