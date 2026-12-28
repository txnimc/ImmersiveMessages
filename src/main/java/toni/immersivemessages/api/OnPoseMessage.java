package toni.immersivemessages.api;

import toni.lib.legacy.GuiGraphics;
import toni.immersivemessages.legacy.Vector2i;
import toni.lib.animation.AnimationKeyframe;
import toni.lib.animation.AnimationTimeline;

/** Replaces how a line is positioned. The graphics class is GuiGraphics before 26.1 (a 3D pose), GuiGraphics since (a 2D pose). */
@FunctionalInterface
public interface OnPoseMessage {
    public abstract AnimationKeyframe applyPose(
        ImmersiveMessage tooltip,
        AnimationTimeline animation,
        GuiGraphics context,
        Vector2i bgOffset,
        TextAnchor anchor,
        TextAnchor align,
        float objectWidth,
        float objectHeight);
}
