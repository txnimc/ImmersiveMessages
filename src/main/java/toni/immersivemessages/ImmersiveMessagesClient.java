package toni.immersivemessages;

import net.minecraft.client.Minecraft;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.config.AllConfigs;
import toni.immersivemessages.networking.TooltipPacket;
import toni.immersivemessages.platform.Platform;
import toni.immersivemessages.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link ImmersiveMessages#init}. Never runs on a dedicated server. */
public final class ImmersiveMessagesClient {
    private static long framesAtMark;

    private ImmersiveMessagesClient() {
    }

    public static void init() {
        AllConfigs.registerClient();
        TooltipPacket.registerClient();
        IMClient.init();

        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). They only run during a playtest.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        // im_mark, then send a message, then im_drawn: frames were drawn with a message since the mark
        PlaytestChecks.register("im_mark", () -> {
            framesAtMark = ImmersiveMessagesManager.framesDrawn();
            return PlaytestChecks.result(true, "at frame " + framesAtMark);
        });
        PlaytestChecks.register("im_drawn", () -> {
            long frames = ImmersiveMessagesManager.framesDrawn() - framesAtMark;
            return PlaytestChecks.result(frames > 0, frames + " frames with a message, renderer "
                + ImmersiveMessagesManager.getRenderer().getClass().getSimpleName());
        });
        PlaytestChecks.register("im_idle", () -> PlaytestChecks.result(
            !ImmersiveMessagesManager.hasTooltip() && ImmersiveMessagesManager.queueCount() == 0,
            "showing " + ImmersiveMessagesManager.hasTooltip() + ", queued " + ImmersiveMessagesManager.queueCount()));
        PlaytestChecks.registerWithArgument("im_renderer", want -> {
            String name = ImmersiveMessagesManager.getRenderer().getClass().getSimpleName();
            return PlaytestChecks.result(name.toLowerCase().startsWith(want.toLowerCase()), name);
        });
        // the client-side API, as another mod would call it
        PlaytestChecks.registerWithArgument("im_show", text -> {
            ImmersiveMessages.showToPlayer(Minecraft.getInstance().player,
                ImmersiveMessage.builder(4f, text).fadeIn().fadeOut().slideUp());
            return PlaytestChecks.result(true, "queued " + ImmersiveMessagesManager.queueCount());
        });
        ImmersiveMessages.LOG.info("{} client ready", ImmersiveMessages.NAME);
    }
}
