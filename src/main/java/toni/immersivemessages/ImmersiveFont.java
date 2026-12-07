package toni.immersivemessages;

import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import toni.lib.utils.VersionUtils;

/**
 * The fonts shipped with the mod. They are Caxton fonts: a client without Caxton cannot load them and shows the
 * message in the default font instead (see {@link ImmersiveMessagesManager}).
 */
public enum ImmersiveFont {
    KALAM("kalam"),
    ROBOTO("roboto"),
    MINECRAFTER("minecrafter"),
    NORSE("norse"),
    ANTON("anton");

    private final String font;

    ImmersiveFont(String font) {
        this.font = font;
    }

    public Identifier getLocation() {
        return VersionUtils.resource(ImmersiveMessages.ID, font);
    }

    public static Identifier defaultFont() {
        return VersionUtils.resource("minecraft", "default");
    }

    /** {@code style.withFont}, which takes a font description since 26.1. */
    public static Style withFont(Style style, Identifier font) {
        //? if >=26.1 {
        return style.withFont(new net.minecraft.network.chat.FontDescription.Resource(font));
        //?} else {
        /*return style.withFont(font);
        *///?}
    }

    /** The style uses one of this mod's fonts. */
    public static boolean isImmersiveFont(Style style) {
        //? if >=26.1 {
        return style.getFont() instanceof net.minecraft.network.chat.FontDescription.Resource resource
            && ImmersiveMessages.ID.equals(resource.id().getNamespace());
        //?} else {
        /*return style.getFont() != null && ImmersiveMessages.ID.equals(style.getFont().getNamespace());
        *///?}
    }
}
