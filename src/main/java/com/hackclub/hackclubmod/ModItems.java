package com.hackclub.hackclubmod;

import com.hackclub.hackclubmod.item.StarweaveWandItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    public static final Item CELESTIAL_DUST = register("celestial_dust",
        key -> new Item(new Item.Settings().registryKey(key)));

    public static final Item STAR_FRAGMENT = register("star_fragment",
        key -> new Item(new Item.Settings().registryKey(key)));

    public static final Item STARWEAVE_WAND = register("starweave_wand",
        key -> new StarweaveWandItem(new Item.Settings().registryKey(key).maxDamage(128)));

    private static Item register(String name, Function<RegistryKey<Item>, Item> itemFactory) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Hackclubmod.MOD_ID, name));
        return Registry.register(Registries.ITEM, key, itemFactory.apply(key));
    }

    public static void initialize() {}
}
