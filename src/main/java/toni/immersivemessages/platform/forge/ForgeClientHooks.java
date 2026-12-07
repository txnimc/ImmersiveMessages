package toni.immersivemessages.platform.forge;

//? forge {
/*import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.common.MinecraftForge;
import toni.immersivemessages.ImmersiveMessagesManager;

// Forge 1.20.1 replaces Gui.render (ForgeGui), so mixin/client/HudMixin never runs there: its own event instead.
final class ForgeClientHooks {
    private ForgeClientHooks() {
    }

    static void register() {
        MinecraftForge.EVENT_BUS.addListener((RenderGuiEvent.Post event) -> ImmersiveMessagesManager.render(event.getGuiGraphics()));
    }
}
*///?}
