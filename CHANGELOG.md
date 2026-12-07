# Changelog

## 2.0.0

- Now for Minecraft 26.3, 26.1.2, 1.21.1 and 1.20.1 (Fabric and NeoForge, Forge on 1.20.1), rebuilt on the new mod template.
- Needs TxniLib 2.0 (and Fabric API on Fabric, which TxniLib uses for packets). Forge Config API Port is no longer used; the settings file is still `config/immersivemessages-client.toml`.
- The API is unchanged for mods using it: `ImmersiveMessage` builders, `sendServer`, `ImmersiveMessages.showToPlayer`, `/immersivemessages`. On 26.x the render callbacks (`OnRenderMessage`, `OnPoseMessage`) get the game's new `GuiGraphicsExtractor`.
- Caxton stays optional. On 1.21.1 and 1.20.1 custom fonts are drawn by the Caxton renderer as before; on 26.x Caxton supplies the fonts and the game draws the text, so `OnRenderMessageCaxton` only exists before 26.1. Without Caxton, messages with one of the built-in fonts fall back to the default font.
- Fixed `/immersivemessages sendcustom`: `borderTop` and `borderBottom` set the background colour.
- The typewriter sounds are no longer registry entries (they are only played on the client), so nothing is synced with servers.

## 1.0.18

- Fix memory issue with the vanilla renderer
