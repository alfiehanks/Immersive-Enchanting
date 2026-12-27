package me.alfie.immersiveenchanting.sound;

import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public class ModSounds {

    public static final Supplier<SoundEvent> BIBLIOCLASM = register("biblioclasm");
    public static final Supplier<SoundEvent> ARCANE_MEMORIES = register("arcane_memories");

    private static Supplier<SoundEvent> register(String name) {
        return ImmersiveEnchanting.REGISTRY.register(Registries.SOUND_EVENT, name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceId(ImmersiveEnchanting.MODID, name).mc()));
    }

    /** Loads this class, so the fields above are added to the registry. */
    public static void init() {
    }
}
