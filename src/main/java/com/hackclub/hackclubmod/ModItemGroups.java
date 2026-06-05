package com.hackclub.hackclubmod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup STELLAR_ECHOES = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(Hackclubmod.MOD_ID, "stellar_echoes"),
        FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.STAR_FRAGMENT))
            .displayName(Text.translatable("itemGroup.hackclubmod.stellar_echoes"))
            .entries((context, entries) -> {
                entries.add(ModItems.CELESTIAL_DUST);
                entries.add(ModItems.STAR_FRAGMENT);
                entries.add(ModItems.STARWEAVE_WAND);
                entries.add(ModBlocks.STARFALL_CRYSTAL_ORE);
                entries.add(ModBlocks.ASTRAL_LANTERN);
                entries.add(ModBlocks.VOID_BLOSSOM);
            })
            .build()
    );

    public static void initialize() {}
}
