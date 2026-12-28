package toni.immersivemessages.mixin.client;

import toni.immersivemessages.legacy.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.immersivemessages.ImmersiveMessagesManager;

/**
 * Draws the messages after the HUD, on every loader. The HUD is {@code Hud} since 26.3 and {@code Gui} before. Forge
 * 1.20.1 replaces {@code Gui.render} altogether (ForgeGui), so there the hook is a Forge event (platform/forge).
 */
@Mixin(net.minecraft.client.gui.Gui.class)
public class HudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void immersivemessages$afterHud(GuiGraphicsExtractor graphics, float partialTick, CallbackInfo ci) {
        ImmersiveMessagesManager.render(graphics);
    }
}
