package com.bettermchats.BetterMChats.client;

import com.bettermchats.BetterMChats.FiveMHudMod;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import java.util.Set;

@EventBusSubscriber(modid = FiveMHudMod.MODID, value = Dist.CLIENT)
public class ClientEventHandler {
    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        var dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("hudmute")
                .then(Commands.argument("channel", StringArgumentType.greedyString())
                        .executes(ctx -> setMuted(StringArgumentType.getString(ctx, "channel"), true))));
        dispatcher.register(Commands.literal("hudunmute")
                .then(Commands.argument("channel", StringArgumentType.greedyString())
                        .executes(ctx -> setMuted(StringArgumentType.getString(ctx, "channel"), false))));
        dispatcher.register(Commands.literal("hudmuted").executes(ctx -> {
            Set<String> muted = MuteManager.getMutedChannels();
            feedback(muted.isEmpty() ? "No channels muted." : "Muted channels: " + String.join(", ", muted));
            return 1;
        }));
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
        Minecraft.getInstance().gui.getChat().addMessage(Component.literal("[BetterMChats] " + text));
    }
}
