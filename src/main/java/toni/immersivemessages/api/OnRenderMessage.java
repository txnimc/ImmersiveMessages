package toni.immersivemessages.api;

import toni.immersivemessages.legacy.GuiGraphicsExtractor;
import net.minecraft.network.chat.FormattedText;

/** Replaces how a line is drawn (the pose is already applied). The graphics class is GuiGraphics before 26.1. */
@FunctionalInterface
public interface OnRenderMessage {
    public abstract void render(ImmersiveMessage tooltip, GuiGraphicsExtractor graphics, FormattedText line, int yOffset);
}
