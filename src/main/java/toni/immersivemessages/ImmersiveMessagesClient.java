package toni.immersivemessages;

import net.minecraft.client.Minecraft;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.config.AllConfigs;
import toni.immersivemessages.networking.TooltipPacket;
import toni.immersivemessages.platform.Platform;

/** Client-only setup, called by each loader's client entry after {@link ImmersiveMessages#init}. Never runs on a dedicated server. */
public final class ImmersiveMessagesClient {

    private ImmersiveMessagesClient() {
    }

    public static void init() {
        AllConfigs.registerClient();
        TooltipPacket.registerClient();
        IMClient.init();

        ImmersiveMessages.LOG.info("{} client ready", ImmersiveMessages.NAME);
    }
}
