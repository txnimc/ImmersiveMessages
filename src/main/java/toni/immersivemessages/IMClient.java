package toni.immersivemessages;

import net.minecraft.sounds.SoundEvent;
import toni.lib.utils.VersionUtils;

/**
 * The typewriter sounds. They are only ever played on the client as UI sounds (looked up in sounds.json by id), so
 * they are plain sound events and not registry entries: nothing to register per loader, nothing to sync.
 */
public class IMClient {
    public static final SoundEvent LOW = SoundEvent.createVariableRangeEvent(VersionUtils.resource(ImmersiveMessages.ID, "vocalsynthlow"));
    public static final SoundEvent LOWSHORT = SoundEvent.createVariableRangeEvent(VersionUtils.resource(ImmersiveMessages.ID, "vocalsynthlowshort"));

    public static void init() {
    }
}
