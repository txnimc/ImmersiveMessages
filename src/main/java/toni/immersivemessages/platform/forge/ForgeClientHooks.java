package toni.immersivemessages.platform.forge;

//? forge {
/*import net.minecraftforge.common.MinecraftForge;
import toni.immersivemessages.ImmersiveMessagesManager;
import toni.lib.legacy.GuiGraphics;

// Forge replaces Gui.render (ForgeGui, ForgeIngameGui), so mixin/client/HudMixin never runs there: its own event instead.
final class ForgeClientHooks {
    private ForgeClientHooks() {
    }

    static void register() {
        //? if >=1.19 {
        MinecraftForge.EVENT_BUS.addListener((net.minecraftforge.client.event.RenderGuiEvent.Post event) ->
            ImmersiveMessagesManager.render(new GuiGraphics(event.getPoseStack())));
        //?} else {
        /^MinecraftForge.EVENT_BUS.addListener((net.minecraftforge.client.event.RenderGameOverlayEvent.Post event) -> {
            if (event.getType() == net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType.ALL)
                ImmersiveMessagesManager.render(new GuiGraphics(event.getMatrixStack()));
        });
        ^///?}
    }
}
*///?}
