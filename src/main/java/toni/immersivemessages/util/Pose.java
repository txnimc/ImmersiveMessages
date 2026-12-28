package toni.immersivemessages.util;

import toni.immersivemessages.legacy.GuiGraphicsExtractor;

/** The GUI pose stack: 3D (PoseStack) before 26.1, 2D (Matrix3x2fStack, no depth) since. */
public final class Pose {
    private Pose() {
    }

    public static void push(GuiGraphicsExtractor graphics) {
        graphics.pose().pushPose();
    }

    public static void pop(GuiGraphicsExtractor graphics) {
        graphics.pose().popPose();
    }

    /** z is the draw depth before 26.1; since then things are drawn in the order they are submitted. */
    public static void translate(GuiGraphicsExtractor graphics, float x, float y, float z) {
        graphics.pose().translate(x, y, z);
    }
}
