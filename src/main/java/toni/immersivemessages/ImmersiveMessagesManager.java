package toni.immersivemessages;

import net.minecraft.client.Minecraft;
import toni.lib.legacy.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.config.AllConfigs;
import toni.immersivemessages.renderers.ITooltipRenderer;
import toni.immersivemessages.renderers.VanillaRenderer;
import toni.lib.utils.PlatformUtils;

import java.util.LinkedList;
import java.util.Queue;

/** Client side: the queue of messages and the one on screen. {@link #render} runs every frame from the HUD hook. */
public class ImmersiveMessagesManager {
    private static final Queue<ImmersiveMessage> tooltipQueue = new LinkedList<>();

    private static final boolean CAXTON = PlatformUtils.isModLoaded("caxton");
    private static final ITooltipRenderer renderer = initRenderer();
    private static final ITooltipRenderer vanillaRenderer = new VanillaRenderer();

    public static ITooltipRenderer getRenderer() {
        if (forceVanillaRenderer)
            return vanillaRenderer;

        return renderer;
    }

    private static final float NANOSECONDS_PER_TICK = 1000000000.0f / 20; // 50 million ns per tick for 20 ticks per second
    private static long lastTime = System.nanoTime();

    private static ImmersiveMessage currentTooltip;
    private static double countdownToNextTooltip = 0f;
    private static long framesDrawn;

    public static boolean forceVanillaRenderer = false;

    /** Every frame the HUD is drawn. Timing is real time, so the animation speed does not depend on the tick rate. */
    public static void render(GuiGraphics graphics) {
        long currentTime = System.nanoTime();
        if (Minecraft.getInstance().isPaused())
        {
            lastTime = currentTime;
            return;
        }

        var partialTicks = (currentTime - lastTime) / NANOSECONDS_PER_TICK;
        lastTime = currentTime;

        countdownToNextTooltip -= partialTicks;
        if (currentTooltip == null) {
            if (tooltipQueue.isEmpty())
                return;

            currentTooltip = tooltipQueue.remove();
        }

        if (countdownToNextTooltip > 0)
            return;

        renderTooltip(graphics, partialTicks, currentTooltip, 0);
    }

    static void renderTooltip(GuiGraphics graphics, float deltaTicks, ImmersiveMessage tooltip, int depth) {
        tooltip.tick(deltaTicks);
        tooltip.animation.advancePlayhead(deltaTicks / 20);

        if (depth == 0 && tooltip.animation.getCurrent() >= tooltip.animation.duration)
        {
            currentTooltip = null;
            countdownToNextTooltip = 20f * AllConfigs.client().timeBetweenMessages.get();
            return;
        }

        getRenderer().render(tooltip, graphics, deltaTicks);
        if (depth == 0) framesDrawn++;

        if (tooltip.subtext != null)
            renderTooltip(graphics, deltaTicks, tooltip.subtext, depth + 1);
    }

    private static ITooltipRenderer initRenderer() {
        // Caxton has no build for 1.16.5
        //? if >=1.17 {
        if (CAXTON)
            return new toni.immersivemessages.renderers.CaxtonRenderer();
        //?}

        return new VanillaRenderer();
    }

    static void showToPlayer(LocalPlayer player, ImmersiveMessage tooltip) {
        if (!CAXTON) tooltip.useDefaultFontForImmersiveFonts();
        tooltipQueue.add(tooltip);
    }

    public static boolean hasTooltip() {
        return currentTooltip != null;
    }

    public static int queueCount() {
        return tooltipQueue.size();
    }

    /** How many frames a message has been drawn in (for the playtests). */
    public static long framesDrawn() {
        return framesDrawn;
    }
}
