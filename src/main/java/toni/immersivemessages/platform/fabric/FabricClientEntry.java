package toni.immersivemessages.platform.fabric;

//? fabric {
import toni.immersivemessages.ImmersiveMessagesClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ImmersiveMessagesClient.init();
    }
}
//?}
