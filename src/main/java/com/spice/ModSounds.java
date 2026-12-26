package com.spice.charonmod;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final Identifier VAPE_PUFF_ID = Identifier.of(CharonMod.MOD_ID, "vape_puff");
    public static final SoundEvent VAPE_PUFF = SoundEvent.of(VAPE_PUFF_ID);

    public static void registerSounds() {
        Registry.register(Registries.SOUND_EVENT, VAPE_PUFF_ID, VAPE_PUFF);
    }
}
