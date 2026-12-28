package toni.immersivemessages;

import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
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

    public ResourceLocation getLocation() {
        return VersionUtils.resource(ImmersiveMessages.ID, font);
    }

    public static ResourceLocation defaultFont() {
        return VersionUtils.resource("minecraft", "default");
    }

    /** {@code style.withFont}, which a 1.16.5 dedicated server does not have on Fabric. */
    public static Style withFont(Style style, ResourceLocation font) {
        //? if >=1.17 {
        return style.withFont(font);
        //?} else {
        /*return net.minecraft.network.chat.Component.Serializer.fromJson("{\"text\":\"\",\"font\":\"" + font + "\"}").getStyle().applyTo(style);
        *///?}
    }

    /** The style uses one of this mod's fonts. */
    public static boolean isImmersiveFont(Style style) {
        return style.getFont() != null && ImmersiveMessages.ID.equals(style.getFont().getNamespace());
    }
}
