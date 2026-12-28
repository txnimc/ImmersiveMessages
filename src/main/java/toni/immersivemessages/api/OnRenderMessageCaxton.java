package toni.immersivemessages.api;

// Caxton's own text renderer, used when Caxton is installed. It has no build for 1.16.5.
//? if >=1.17 {
import toni.lib.legacy.GuiGraphics;
import xyz.flirora.caxton.layout.CaxtonText;
import xyz.flirora.caxton.render.CaxtonTextRenderer;

@FunctionalInterface
public interface OnRenderMessageCaxton {
    public abstract void render(ImmersiveMessage tooltip, GuiGraphics graphics, CaxtonTextRenderer renderer, CaxtonText text, int yOffset);
}
//?}
