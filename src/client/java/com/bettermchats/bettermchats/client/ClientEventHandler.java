package com.bettermchats.bettermchats.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.Set;

public class ClientEventHandler {
    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("hudmute")
                    .then(ClientCommandManager.argument("channel", StringArgumentType.greedyString())
                            .executes(ctx -> setMuted(StringArgumentType.getString(ctx, "channel"), true))));
            dispatcher.register(ClientCommandManager.literal("hudunmute")
                    .then(ClientCommandManager.argument("channel", StringArgumentType.greedyString())
                            .executes(ctx -> setMuted(StringArgumentType.getString(ctx, "channel"), false))));
            dispatcher.register(ClientCommandManager.literal("hudmuted").executes(ctx -> {
                Set<String> muted = MuteManager.getMutedChannels();
                feedback(muted.isEmpty() ? "No channels muted." : "Muted channels: " + String.join(", ", muted));
                return 1;
            }));
        });
    }

    private static int setMuted(String channel, boolean muted) {
        String label = MuteManager.normalize(channel);
        if (label.isEmpty()) return 0;
        if (muted) {
            MuteManager.muteChannel(label);
        } else {
            MuteManager.unmuteChannel(label);
        }
        feedback((muted ? "Muted: " : "Unmuted: ") + label);
        return 1;
    }

    private static void feedback(String text) {
        MinecraftClient.getInstance().inGameHud.getChatHud().addMessage(Text.literal("[BetterMChats] " + text));
    }
}
