package toni.immersivemessages.config;

import toni.immersivemessages.ImmersiveMessages;
import toni.lib.config.ConfigBase;
import toni.lib.config.ConfigType;

/** The config files (TxniLib's ConfigBase reads and writes them): config/immersivemessages-client.toml, client only. */
public class AllConfigs {
    private static CClient client;

    public static CClient client() {
        return client;
    }

    /** Client start. */
    public static void registerClient() {
        if (client == null) client = ConfigBase.register(ImmersiveMessages.ID, ConfigType.CLIENT, CClient::new);
    }
}
