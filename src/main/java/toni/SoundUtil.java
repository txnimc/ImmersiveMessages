package toni;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import toni.immersivemessages.api.ImmersiveMessage;

public class SoundUtil {
    public static void playSoundEffect(ImmersiveMessage immersiveMessage) {
        var handler = Minecraft.getInstance().getSoundManager();
        //? if >=26.4 {
        handler.play(SimpleSoundInstance.forUI(net.minecraft.core.Holder.direct(immersiveMessage.soundEffect.getSoundEvent()), 1f, 0.01f));
        //?} else {
        /*handler.play(SimpleSoundInstance.forUI(immersiveMessage.soundEffect.getSoundEvent(), 1f, 0.01f));
        *///?}
    }
}
