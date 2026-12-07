package toni.immersivemessages.api;

// Caxton's own renderer is only used before 26.1; on 26.x Caxton draws through the vanilla text calls (OnRenderMessage).
//? if <26.1 {
/*import net.minecraft.client.gui.GuiGraphics;
import xyz.flirora.caxton.layout.CaxtonText;
import xyz.flirora.caxton.render.CaxtonTextRenderer;

@FunctionalInterface
public interface OnRenderMessageCaxton {
    public abstract void render(ImmersiveMessage tooltip, GuiGraphics graphics, CaxtonTextRenderer renderer, CaxtonText text, int yOffset);
}
*///?}
