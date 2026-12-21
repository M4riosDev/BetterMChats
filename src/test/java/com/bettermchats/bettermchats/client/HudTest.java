package com.bettermchats.bettermchats.client;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class HudTest {
    @Test
    void savedAliasesAndLabelsMuteTheSameChannel(@TempDir Path config) throws IOException {
        Files.writeString(config.resolve("muted_channels.json"),
                "{\"mutedChannels\":[\"TWT\",\"ad\",\"ANONYMOUS\",\"twitter\"]}");
        MuteManager.loadFrom(config.toFile());
        assertEquals(Set.of("TWITTER", "ADVERTISEMENT", "ANONYMOUS"), MuteManager.getMutedChannels());
        assertTrue(MuteManager.isChannelMuted(" twt "));
        assertTrue(MuteManager.isChannelMuted("ADVERTISEMENT"));
        assertTrue(MuteManager.isChannelMuted("anon"));

        MuteManager.unmuteChannel("Twitter");
        MuteManager.unmuteChannel("AD");
        MuteManager.unmuteChannel("anon");
        MuteManager.muteChannel("police");
        MuteManager.loadFrom(config.toFile());
        assertEquals(Set.of("POLICE"), MuteManager.getMutedChannels());
    }

    @Test
    void expirationKeepsHistoryAndMessagesStillFading() {
        ClientHudState.apply(0, 8, 8, 340, 18, 4, 8, 1000, 200, true, 14);
        HudOverlay.clearAllMessages();
        var expired = new HudOverlay.Entry(Markup.parse("old"), 0);
        var fading = new HudOverlay.Entry(Markup.parse("recent"), 1);
        HudOverlay.ENTRIES.add(fading);
        HudOverlay.ENTRIES.add(expired);
        HudOverlay.HISTORY.add(expired);

        HudOverlay.expireMessages(1200);
        assertEquals(1, HudOverlay.ENTRIES.size());
        assertSame(fading, HudOverlay.ENTRIES.get(0));
        assertSame(expired, HudOverlay.HISTORY.get(0));
        HudOverlay.expireMessages(1201);
        assertTrue(HudOverlay.ENTRIES.isEmpty());
        HudOverlay.clearAllMessages();
    }

    @Test
    void layoutUsesServerSettingsWithinScreenBounds() {
        ClientHudState.apply(0, 40, 8, 640, 18, 17, 8, 1000, 0, false, 14);
        assertEquals(640, ClientHudState.widthFor(1024));
        assertEquals(304, ClientHudState.widthFor(320));
        assertEquals(16, ClientHudState.offsetFor(320, 304));
        assertEquals(17, HudOverlay.measure(null, 0, 640, 18, Markup.parse("text")).gap);

        ClientHudState.apply(0, 8, 8, 999, 18, 0, 8, 1000, 0, false, 14);
        assertEquals(900, ClientHudState.widthFor(1024));
        assertEquals(0, HudOverlay.measure(null, 0, 900, 18, Markup.parse("text")).gap);
    }
}
