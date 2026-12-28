package toni.immersivemessages.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import toni.lib.legacy.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.immersivemessages.ImmersiveMessagesManager;

/**
 * Draws the messages after the HUD on Fabric. Forge replaces {@code Gui.render} altogether (ForgeGui, ForgeIngameGui),
 * so there the hook is a Forge event (platform/forge).
 */
@Mixin(net.minecraft.client.gui.Gui.class)
public class HudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void immersivemessages$afterHud(PoseStack poseStack, float partialTick, CallbackInfo ci) {
        ImmersiveMessagesManager.render(new GuiGraphics(poseStack));
    }
}
