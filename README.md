# BetterMChats (1.21.1)

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-brightgreen?logo=minecraft)
![NeoForge](https://img.shields.io/badge/NeoForge-21.1.235-orange?logo=curseforge)
![Java](https://img.shields.io/badge/Java-21%2B-red?logo=openjdk)
![Version](https://img.shields.io/badge/Version-1.1.7-blue)

> FiveM-style chat channels and HUD overlay for Minecraft NeoForge 1.21.1

A server-side mod (with a required client component) that replaces Minecraft's default chat with a sleek, GTA/FiveM-inspired HUD. Messages appear as styled, icon-tagged boxes that slide in and fade out, making it ideal for roleplay servers and immersive custom experiences.

---

## Features

- Custom chat overlay — replaces the vanilla chat with a styled HUD overlay
- Multiple chat channels — each with its own icon, color, and label
- Staff-only channels — restricted channels for operators
- Smooth animations — messages slide in and fade out
- Scrollable chat history — browse previous messages
- Server-configurable HUD — layout sync via packets
- System message interception — styled system messages

---

## What's new in 1.1.7

- Expired messages now leave the HUD safely and remain in chat history.
- The HUD and chat history use the server's configured width and gap. The width adjusts to fit small screens.
- Use `/hudmute twt`, `/hudmute ad` or `/hudmute anon` to hide a channel. Full labels also work. Use `/hudunmute <channel>` to restore it and `/hudmuted` to list saved mutes.
- `/hud <raw>` broadcasts to everyone and requires permission level 3. `/clear chats group` suggests `admin`, `staff` and `user`.
- Admins can see an available update on their first login, as soon as the check finishes.

## Requirements

| Dependency | Version |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.235+ |
| Java | 21+ |

> ⚠️ Both the **server** and **client** must have this mod installed.

---

## Installation

1. Download the .jar file from releases  
2. Place it in:

mods/

3. Launch the game  

---

## Building

./gradlew build
