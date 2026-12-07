package toni.immersivemessages.renderers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;
import org.joml.Vector2i;
import org.joml.Vector3i;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.util.AnimationUtil;
import toni.immersivemessages.util.Pose;
import toni.immersivemessages.util.RenderUtil;

import java.util.ArrayList;

public class VanillaRenderer implements ITooltipRenderer {
    @Override
    public void render(ImmersiveMessage tooltip, GuiGraphicsExtractor graphics, float deltaTicks) {
        var font = Minecraft.getInstance().font;

        var textLines = new ArrayList<FormattedText>();
        textLines.add(tooltip.getText());

        var size = wrapText(textLines, tooltip, false);
        var bgOffset = tooltip.anchor.getNormalized();
        bgOffset = bgOffset.add(tooltip.align.getNormalized().mul(-1));

        if (tooltip.background)
            RenderUtil.drawBackground(tooltip, graphics, size, bgOffset.mul(-3, new Vector2i()), deltaTicks);

        int yOffset = 0;
        int alpha = Math.max(0, Math.min(255, tooltip.animation.getColor() >>> 24));

        for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber)
        {
            FormattedText line = textLines.get(lineNumber);
            if (line != null)
            {
                Pose.push(graphics);

                var lineWidth = tooltip.typewriter && !tooltip.typewriterCenterAligned ? getTypewriterWidth(graphics, tooltip, textLines.size() == 1 ? tooltip.getRawText() : line) : font.width(line);

                if (tooltip.onPoseMessage != null) {
                    tooltip.onPoseMessage.applyPose(tooltip, tooltip.animation, graphics, bgOffset.mul(-6, new Vector2i()), tooltip.anchor, tooltip.align, lineWidth, size.y);
                } else {
                    AnimationUtil.applyPose(tooltip.animation, graphics, bgOffset.mul(-6, new Vector2i()), tooltip.anchor, tooltip.align, lineWidth, size.y);
                }


                if (tooltip.onRenderMessage != null) {
                    tooltip.onRenderMessage.render(tooltip, graphics, line, yOffset);
                } else {
                    // below alpha 4 vanilla draws text fully opaque (it takes it for "no alpha given"): skip those frames
                    if (alpha >= 4) {
                        graphics.text(font, Language.getInstance().getVisualOrder(line), 0, yOffset, (alpha << 24) | 0xFFFFFF, tooltip.shadow);
                    }
                }

                Pose.pop(graphics);
            }

            yOffset += 10;
        }

        //? if <26.1 {
        /*graphics.flush();
        *///?}
    }

    private static Vector3i wrapText(ArrayList<FormattedText> textLines, ImmersiveMessage tooltip, boolean isCallingFromRoot) {
        if (tooltip.parent == null || isCallingFromRoot) {
            var size = RenderUtil.wrapText(textLines, tooltip.wrapMaxWidth, (line) -> Minecraft.getInstance().font.width(line));

            if (tooltip.subtext != null) {
                var subtextLines = new ArrayList<FormattedText>();
                subtextLines.add(tooltip.subtext.getText());
                var subtextSize = wrapText(subtextLines, tooltip.subtext, true);

                var yOffset = Math.max(0, tooltip.subtext.yLevel - tooltip.yLevel);
                var xOffset = Math.max(0, tooltip.subtext.xLevel - tooltip.xLevel);
                return new Vector3i(
                    Math.max(size.x, (int) xOffset + subtextSize.x),
                    Math.max(size.y, (int) yOffset + subtextSize.y),
                    Math.max(size.z, subtextSize.z)
                );
            }

            return size;
        } else {
            return wrapText(textLines, tooltip.parent, false);
        }
    }

    private float getTypewriterWidth(GuiGraphicsExtractor graphics, ImmersiveMessage tooltip, FormattedText line) {
        if (tooltip.wrapMaxWidth >= 0)
            return tooltip.wrapMaxWidth == 0 ? graphics.guiWidth() / 2f : Math.max(tooltip.wrapMaxWidth, graphics.guiWidth() / 2f);

        return Minecraft.getInstance().font.width(line);
    }
}
