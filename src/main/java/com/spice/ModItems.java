package com.spice.charonmod;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final RegistryKey<Item> CHARON_BABY_KEY = RegistryKey.of(
        RegistryKeys.ITEM, Identifier.of(CharonMod.MOD_ID, "charon_baby")
    );

    public static final Item CHARON_BABY = Registry.register(
        Registries.ITEM,
        CHARON_BABY_KEY,
        new CharonBabyItem(new Item.Settings().registryKey(CHARON_BABY_KEY).maxDamage(500))
    );

    public static void registerItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(CHARON_BABY);
        });
    }
}
