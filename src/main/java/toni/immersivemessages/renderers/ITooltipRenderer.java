package toni.immersivemessages.renderers;

import toni.immersivemessages.legacy.GuiGraphicsExtractor;
import toni.immersivemessages.api.ImmersiveMessage;

public interface ITooltipRenderer {
    public void render(ImmersiveMessage tooltip, GuiGraphicsExtractor graphics, float deltaTicks);
}
