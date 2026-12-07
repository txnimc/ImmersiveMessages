package toni.immersivemessages.renderers;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import toni.immersivemessages.api.ImmersiveMessage;

public interface ITooltipRenderer {
    public void render(ImmersiveMessage tooltip, GuiGraphicsExtractor graphics, float deltaTicks);
}
