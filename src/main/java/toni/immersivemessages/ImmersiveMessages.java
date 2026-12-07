package toni.immersivemessages;

import net.minecraft.client.player.LocalPlayer;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.networking.TooltipPacket;
import toni.immersivemessages.platform.Platform;
import toni.immersivemessages.playtest.PlaytestBoot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 *
 * <p>Other mods use {@link ImmersiveMessage} (build one, then {@code sendServer(player)} from the server or
 * {@link #showToPlayer} on the client).
 */
public final class ImmersiveMessages {
    public static final String MOD_ID = "immersivemessages";
    public static final String NAME = "Immersive Messages";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    // the names the 1.x versions of this mod had: other mods compile against them
    public static final String ID = MOD_ID;
    public static final String MODNAME = NAME;
    public static final org.apache.logging.log4j.Logger LOGGER = org.apache.logging.log4j.LogManager.getLogger(NAME);

    private ImmersiveMessages() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        PlaytestBoot.init();
        TooltipPacket.register();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }

    /** Client only: queues a message for this client. From the server, use {@link ImmersiveMessage#sendServer}. */
    public static void showToPlayer(LocalPlayer player, ImmersiveMessage tooltip) {
        ImmersiveMessagesManager.showToPlayer(player, tooltip);
    }

    public static boolean isDedicatedServer() {
        return !Platform.get().isClient();
    }
}
