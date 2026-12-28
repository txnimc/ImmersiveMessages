package toni.immersivemessages.mixin;

import net.minecraft.network.chat.TextColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** {@code TextColor.getValue()} does not exist on a 1.16.5 dedicated server, where the command reads colours. */
@Mixin(TextColor.class)
public interface TextColorAccessor {
    @Accessor("value")
    int immersivemessages$value();
}
