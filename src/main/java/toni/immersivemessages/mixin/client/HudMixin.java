package toni.immersivemessages.mixin.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.immersivemessages.ImmersiveMessagesManager;

/**
 * Draws the messages after the HUD, on every loader. The HUD is {@code Hud} since 26.3 and {@code Gui} before. Forge
 * 1.20.1 replaces {@code Gui.render} altogether (ForgeGui), so there the hook is a Forge event (platform/forge).
 */
//? if >=26.3 {
@Mixin(net.minecraft.client.gui.Hud.class)
//?} else {
/*@Mixin(net.minecraft.client.gui.Gui.class)
*///?}
public class HudMixin {
    //? if >=26.4 {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void immersivemessages$afterHud(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        ImmersiveMessagesManager.render(graphics);
    }
    //?} elif >=26.1 {
    /*@Inject(method = "extractRenderState", at = @At("TAIL"))
    private void immersivemessages$afterHud(GuiGraphicsExtractor graphics, net.minecraft.client.DeltaTracker delta, CallbackInfo ci) {
        ImmersiveMessagesManager.render(graphics);
    }
    *///?} elif >=1.21 {
    /*@Inject(method = "render", at = @At("TAIL"))
    private void immersivemessages$afterHud(GuiGraphicsExtractor graphics, net.minecraft.client.DeltaTracker delta, CallbackInfo ci) {
        ImmersiveMessagesManager.render(graphics);
    }
    *///?} else {
    /*@Inject(method = "render", at = @At("TAIL"))
    private void immersivemessages$afterHud(GuiGraphicsExtractor graphics, float partialTick, CallbackInfo ci) {
        ImmersiveMessagesManager.render(graphics);
    }
    *///?}
}
