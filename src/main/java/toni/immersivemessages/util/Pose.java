package toni.immersivemessages.util;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** The GUI pose stack: 3D (PoseStack) before 26.1, 2D (Matrix3x2fStack, no depth) since. */
public final class Pose {
    private Pose() {
    }

    public static void push(GuiGraphicsExtractor graphics) {
        //? if >=26.1 {
        graphics.pose().pushMatrix();
        //?} else {
        /*graphics.pose().pushPose();
        *///?}
    }

    public static void pop(GuiGraphicsExtractor graphics) {
        //? if >=26.1 {
        graphics.pose().popMatrix();
        //?} else {
        /*graphics.pose().popPose();
        *///?}
    }

    /** z is the draw depth before 26.1; since then things are drawn in the order they are submitted. */
    public static void translate(GuiGraphicsExtractor graphics, float x, float y, float z) {
        //? if >=26.1 {
        graphics.pose().translate(x, y);
        //?} else {
        /*graphics.pose().translate(x, y, z);
        *///?}
    }
}
