package toni.immersivemessages.renderers;

import toni.lib.legacy.GuiGraphics;
import toni.immersivemessages.api.ImmersiveMessage;

public interface ITooltipRenderer {
    public void render(ImmersiveMessage tooltip, GuiGraphics graphics, float deltaTicks);
}
