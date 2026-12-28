package toni.immersivemessages.api;

import toni.immersivemessages.legacy.GuiGraphicsExtractor;
import org.joml.Vector2i;
import toni.lib.animation.AnimationKeyframe;
import toni.lib.animation.AnimationTimeline;

/** Replaces how a line is positioned. The graphics class is GuiGraphics before 26.1 (a 3D pose), GuiGraphicsExtractor since (a 2D pose). */
@FunctionalInterface
public interface OnPoseMessage {
    public abstract AnimationKeyframe applyPose(
        ImmersiveMessage tooltip,
        AnimationTimeline animation,
        GuiGraphicsExtractor context,
        Vector2i bgOffset,
        TextAnchor anchor,
        TextAnchor align,
        float objectWidth,
        float objectHeight);
}
