# BetterMChats (Fabric)

FiveM-style HUD + chat messages for Minecraft 1.21.1 - **Fabric** edition

## What's new in 1.1.7

- The HUD and chat history use the server's configured width and gap. The width adjusts to fit small screens.
- Use `/hudmute twt`, `/hudmute ad` or `/hudmute anon` to hide a channel. Full labels also work. Use `/hudunmute <channel>` to restore it and `/hudmuted` to list saved mutes.
- `/hud <raw>` broadcasts to everyone and requires permission level 3. `/clear chats group` suggests `admin`, `staff` and `user`.
- Admins can see an available update on their first login, as soon as the check finishes.

## Requirements

- Minecraft 1.21.1
- [Fabric Loader](https://fabricmc.net/use/) 0.16+
- [Fabric API](https://modrinth.com/mod/fabric-api) built for 1.21.1 (**required**, the mod will not load without it)
- Java 21

## Building

```
./gradlew build
```

Install the mod JAR from `build/libs/` on both the client and server. Use the file without the `-sources` suffix.

## Commands

Server commands include `/staff`, `/police`, `/gov`, `/twt`, `/system`, `/announce`, `/ooc`, `/robbery`, `/anon`, `/event`, `/ems`, `/ad`, `/me <action>`, `/hud <raw>`, `/clear chats all|group <group>|user <username>`. Client commands include `/hudmute <channel>`, `/hudunmute <channel>`, `/hudmuted`.