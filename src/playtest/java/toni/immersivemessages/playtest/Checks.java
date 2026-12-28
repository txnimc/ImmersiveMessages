package toni.immersivemessages.playtest;

import toni.immersivemessages.*;
import net.minecraft.client.Minecraft;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.config.AllConfigs;
import toni.immersivemessages.networking.TooltipPacket;
import toni.immersivemessages.platform.Platform;
import ol1v3.comparator.api.CheckSet;

/** Immersive Messages's playtest checks (`java <name>` in dev/playtest scripts). Only part of dev runs, never of the release jar. */
public final class Checks implements CheckSet {
    private static long framesAtMark;

    @Override
    public void register() {
        // im_mark, then send a message, then im_drawn: frames were drawn with a message since the mark
        ol1v3.comparator.api.Checks.register("im_mark", () -> {
            framesAtMark = ImmersiveMessagesManager.framesDrawn();
            return ol1v3.comparator.api.Checks.result(true, "at frame " + framesAtMark);
        });
        ol1v3.comparator.api.Checks.register("im_drawn", () -> {
            long frames = ImmersiveMessagesManager.framesDrawn() - framesAtMark;
            return ol1v3.comparator.api.Checks.result(frames > 0, frames + " frames with a message, renderer "
                + ImmersiveMessagesManager.getRenderer().getClass().getSimpleName());
        });
        ol1v3.comparator.api.Checks.register("im_idle", () -> ol1v3.comparator.api.Checks.result(
            !ImmersiveMessagesManager.hasTooltip() && ImmersiveMessagesManager.queueCount() == 0,
            "showing " + ImmersiveMessagesManager.hasTooltip() + ", queued " + ImmersiveMessagesManager.queueCount()));
        ol1v3.comparator.api.Checks.registerWithArgument("im_renderer", want -> {
            String name = ImmersiveMessagesManager.getRenderer().getClass().getSimpleName();
            return ol1v3.comparator.api.Checks.result(name.toLowerCase().startsWith(want.toLowerCase()), name);
        });
        // everything sendcustom can set, written as the packet does and read back (also on a dedicated server)
        ol1v3.comparator.api.Checks.register("im_encode", () -> {
            var sent = ImmersiveMessage.toast(4f, "Title", "Subtitle").bold().color(0x12AB56).font("immersivemessages:norse")
                .backgroundColor(0xFF102030).rainbow().shake().wave().obfuscate().sound(toni.immersivemessages.api.SoundEffect.LOWSHORT);
            var buffer = io.netty.buffer.Unpooled.buffer();
            ImmersiveMessage.CODEC.encode(buffer, sent);
            var got = ImmersiveMessage.CODEC.decode(buffer);
            boolean same = buffer.readableBytes() == 0 && got.style.equals(sent.style) && got.getRawText().equals(sent.getRawText())
                && got.subtext.getRawText().getString().equals("Subtitle") && got.anchor == sent.anchor && got.rainbow == sent.rainbow;
            return ol1v3.comparator.api.Checks.result(same, got.style + " / " + got.getRawText().getString());
        });
        // the typewriter sounds are found (sounds.json)
        ol1v3.comparator.api.Checks.register("im_sounds", () -> ol1v3.comparator.api.Checks.result(
            java.util.stream.Stream.of(IMClient.LOW, IMClient.LOWSHORT)
                .allMatch(sound -> Minecraft.getInstance().getSoundManager().getSoundEvent(sound.getLocation()) != null), "typewriter sounds"));
        // the client-side API, as another mod would call it
        // im_show_at <anchor 0-8> <text>: an API message with a background at an anchor, y left at its default
        ol1v3.comparator.api.Checks.registerWithArgument("im_show_at", arg -> {
            String[] parts = arg.trim().split(" ", 2);
            ImmersiveMessages.showToPlayer(Minecraft.getInstance().player,
                ImmersiveMessage.builder(4f, parts[1]).anchor(toni.immersivemessages.api.TextAnchor.fromInt(Integer.parseInt(parts[0]))).background().fadeIn().fadeOut());
            return ol1v3.comparator.api.Checks.result(true, "queued " + ImmersiveMessagesManager.queueCount());
        });
        ol1v3.comparator.api.Checks.registerWithArgument("im_show", text -> {
            ImmersiveMessages.showToPlayer(Minecraft.getInstance().player,
                ImmersiveMessage.builder(4f, text).fadeIn().fadeOut().slideUp());
            return ol1v3.comparator.api.Checks.result(true, "queued " + ImmersiveMessagesManager.queueCount());
        });
    }
}
