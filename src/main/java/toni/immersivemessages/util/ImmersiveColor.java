package toni.immersivemessages.util;

import com.google.common.hash.Hashing;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import org.joml.Vector3f;

import java.util.function.UnaryOperator;

public class ImmersiveColor {
    public final static ImmersiveColor TRANSPARENT_BLACK = new ImmersiveColor(0, 0, 0, 0).setImmutable();
    public final static ImmersiveColor BLACK = new ImmersiveColor(0, 0, 0).setImmutable();
    public final static ImmersiveColor WHITE = new ImmersiveColor(255, 255, 255).setImmutable();
    public final static ImmersiveColor RED = new ImmersiveColor(255, 0, 0).setImmutable();
    public final static ImmersiveColor GREEN = new ImmersiveColor(0, 255, 0).setImmutable();
    public final static ImmersiveColor SPRING_GREEN = new ImmersiveColor(0, 255, 187).setImmutable();

    protected boolean mutable = true;
    protected int value;

    public ImmersiveColor(int r, int g, int b) {
        this(r, g, b, 0xff);
    }

    public ImmersiveColor(int r, int g, int b, int a) {
        value = ((a & 0xff) << 24) |
                ((r & 0xff) << 16) |
                ((g & 0xff) << 8)  |
                ((b & 0xff) << 0);
    }

    public ImmersiveColor(float r, float g, float b, float a) {
        this(
                (int) (0.5 + 0xff * Math.clamp(r, 0, 1)),
                (int) (0.5 + 0xff * Math.clamp(g, 0, 1)),
                (int) (0.5 + 0xff * Math.clamp(b, 0, 1)),
                (int) (0.5 + 0xff * Math.clamp(a, 0, 1))
        );
    }

    public ImmersiveColor(int rgba) {
        value = rgba;
    }

    public ImmersiveColor(int rgb, boolean hasAlpha) {
        if (hasAlpha) {
            value = rgb;
        } else {
            value = rgb | 0xff_000000;
        }
    }

    public ImmersiveColor copy() {
        return copy(true);
    }

    public ImmersiveColor copy(boolean mutable) {
        if (mutable)
            return new ImmersiveColor(value);
        else
            return new ImmersiveColor(value).setImmutable();
    }

    /**
     * Mark this color as immutable. Attempting to mutate this color in the future
     * will instead cause a copy to be created that can me modified.
     */
    public ImmersiveColor setImmutable() {
        this.mutable = false;
        return this;
    }

    /**
     * @return the red component in the range 0-255.
     * @see #getRGB
     */
    public int getRed() {
        return (getRGB() >> 16) & 0xff;
    }

    /**
     * @return the green component in the range 0-255.
     * @see #getRGB
     */
    public int getGreen() {
        return (getRGB() >> 8) & 0xff;
    }

    /**
     * @return the blue component in the range 0-255.
     * @see #getRGB
     */
    public int getBlue() {
        return (getRGB() >> 0) & 0xff;
    }

    /**
     * @return the alpha component in the range 0-255.
     * @see #getRGB
     */
    public int getAlpha() {
        return (getRGB() >> 24) & 0xff;
    }

    /**
     * @return the red component in the range 0-1f.
     */
    public float getRedAsFloat() {
        return getRed() / 255f;
    }

    /**
     * @return the green component in the range 0-1f.
     */
    public float getGreenAsFloat() {
        return getGreen() / 255f;
    }

    /**
     * @return the blue component in the range 0-1f.
     */
    public float getBlueAsFloat() {
        return getBlue() / 255f;
    }

    /**
     * @return the alpha component in the range 0-1f.
     */
    public float getAlphaAsFloat() {
        return getAlpha() / 255f;
    }

    /**
     * Returns the RGB value representing this color
     * (Bits 24-31 are alpha, 16-23 are red, 8-15 are green, 0-7 are blue).
     * @return the RGB value of the color
     */
    public int getRGB() {
        return value;
    }

    public Vec3 asVector() {
        return new Vec3(getRedAsFloat(), getGreenAsFloat(), getBlueAsFloat());
    }

    public Vector3f asVectorF() {
        return new Vector3f(getRedAsFloat(), getGreenAsFloat(), getBlueAsFloat());
    }

    public ImmersiveColor setRed(int r) {
        return ensureMutable().setRedUnchecked(r);
    }

    public ImmersiveColor setGreen(int g) {
        return ensureMutable().setGreenUnchecked(g);
    }

    public ImmersiveColor setBlue(int b) {
        return ensureMutable().setBlueUnchecked(b);
    }

    public ImmersiveColor setAlpha(int a) {
        return ensureMutable().setAlphaUnchecked(a);
    }

    public ImmersiveColor setRed(float r) {
        return ensureMutable().setRedUnchecked((int) (0xff * Math.clamp(r, 0, 1)));
    }

    public ImmersiveColor setGreen(float g) {
        return ensureMutable().setGreenUnchecked((int) (0xff * Math.clamp(g, 0, 1)));
    }

    public ImmersiveColor setBlue(float b) {
        return ensureMutable().setBlueUnchecked((int) (0xff * Math.clamp(b, 0, 1)));
    }

    public ImmersiveColor setAlpha(float a) {
        return ensureMutable().setAlphaUnchecked((int) (0xff * Math.clamp(a, 0, 1)));
    }

    public ImmersiveColor scaleAlpha(float factor) {
        return ensureMutable().setAlphaUnchecked((int) (getAlpha() * Math.clamp(factor, 0, 1)));
    }

    public ImmersiveColor mixWith(ImmersiveColor other, float weight) {
        return ensureMutable()
                .setRedUnchecked((int) (getRed() + (other.getRed() - getRed()) * weight))
                .setGreenUnchecked((int) (getGreen() + (other.getGreen() - getGreen()) * weight))
                .setBlueUnchecked((int) (getBlue() + (other.getBlue() - getBlue()) * weight))
                .setAlphaUnchecked((int) (getAlpha() + (other.getAlpha() - getAlpha()) * weight));
    }

    public ImmersiveColor darker() {
        int a = getAlpha();
        return ensureMutable().mixWith(BLACK, .25f).setAlphaUnchecked(a);
    }

    public ImmersiveColor brighter() {
        int a = getAlpha();
        return ensureMutable().mixWith(WHITE, .25f).setAlphaUnchecked(a);
    }

    public ImmersiveColor setValue(int value) {
        return ensureMutable().setValueUnchecked(value);
    }

    public ImmersiveColor modifyValue(UnaryOperator<Integer> function) {
        int newValue = function.apply(value);
        if (newValue == value)
            return this;

        return ensureMutable().setValueUnchecked(newValue);
    }

    // ********* //

    protected ImmersiveColor ensureMutable() {
        if (this.mutable)
            return this;

        return new ImmersiveColor(this.value);
    }

    protected ImmersiveColor setRedUnchecked(int r) {
        this.value = (this.value & 0xff_00ffff) | ((r & 0xff) << 16);
        return this;
    }

    protected ImmersiveColor setGreenUnchecked(int g) {
        this.value = (this.value & 0xff_ff00ff) | ((g & 0xff) << 8);
        return this;
    }

    protected ImmersiveColor setBlueUnchecked(int b) {
        this.value = (this.value & 0xff_ffff00) | ((b & 0xff) << 0);
        return this;
    }

    protected ImmersiveColor setAlphaUnchecked(int a) {
        this.value = (this.value & 0x00_ffffff) | ((a & 0xff) << 24);
        return this;
    }

    protected ImmersiveColor setValueUnchecked(int value) {
        this.value = value;
        return this;
    }

    // ********* //

    public static ImmersiveColor mixColors(ImmersiveColor c1, ImmersiveColor c2, float w) {
        return new ImmersiveColor(
                (int) (c1.getRed() + (c2.getRed() - c1.getRed()) * w),
                (int) (c1.getGreen() + (c2.getGreen() - c1.getGreen()) * w),
                (int) (c1.getBlue() + (c2.getBlue() - c1.getBlue()) * w),
                (int) (c1.getAlpha() + (c2.getAlpha() - c1.getAlpha()) * w)
        );
    }


    public static int mixColors(int color1, int color2, float w) {
        int a1 = (color1 >> 24);
        int r1 = (color1 >> 16) & 0xFF;
        int g1 = (color1 >> 8) & 0xFF;
        int b1 = color1 & 0xFF;
        int a2 = (color2 >> 24);
        int r2 = (color2 >> 16) & 0xFF;
        int g2 = (color2 >> 8) & 0xFF;
        int b2 = color2 & 0xFF;

        return
                ((int) (a1 + (a2 - a1) * w) << 24) +
                        ((int) (r1 + (r2 - r1) * w) << 16) +
                        ((int) (g1 + (g2 - g1) * w) << 8) +
                        ((int) (b1 + (b2 - b1) * w) << 0);
    }

    public static ImmersiveColor rainbowColor(int timeStep) {
        int localTimeStep = Math.abs(timeStep) % 1536;
        int timeStepInPhase = localTimeStep % 256;
        int phaseBlue = localTimeStep / 256;
        int red = colorInPhase(phaseBlue + 4, timeStepInPhase);
        int green = colorInPhase(phaseBlue + 2, timeStepInPhase);
        int blue = colorInPhase(phaseBlue, timeStepInPhase);
        return new ImmersiveColor(red, green, blue);
    }

    private static int colorInPhase(int phase, int progress) {
        phase = phase % 6;
        if (phase <= 1)
            return 0;
        if (phase == 2)
            return progress;
        if (phase <= 4)
            return 255;
        else
            return 255 - progress;
    }

    public static ImmersiveColor generateFromLong(long l) {
        return rainbowColor(Hashing.crc32().hashLong(l).asInt())
                .mixWith(WHITE, 0.5f);
    }

}
