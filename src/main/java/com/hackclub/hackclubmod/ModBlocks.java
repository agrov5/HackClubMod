package com.hackclub.hackclubmod;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.FlowerBlock;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

import java.util.function.Function;

public class ModBlocks {

    public static final Block STARFALL_CRYSTAL_ORE = register("starfall_crystal_ore",
        key -> new ExperienceDroppingBlock(
            UniformIntProvider.create(3, 7),
            AbstractBlock.Settings.create()
                .registryKey(key)
                .mapColor(MapColor.STONE_GRAY)
                .requiresTool()
                .strength(3.0f, 3.0f)
                .sounds(BlockSoundGroup.STONE)
        )
    );

    public static final Block ASTRAL_LANTERN = register("astral_lantern",
        key -> new Block(AbstractBlock.Settings.create()
            .registryKey(key)
            .mapColor(MapColor.PALE_YELLOW)
            .strength(0.3f)
            .sounds(BlockSoundGroup.GLASS)
            .luminance(state -> 15)
            .nonOpaque()
        )
    );

    public static final Block VOID_BLOSSOM = register("void_blossom",
        key -> new FlowerBlock(
            SuspiciousStewEffectsComponent.DEFAULT,
            AbstractBlock.Settings.create()
                .registryKey(key)
                .mapColor(MapColor.PURPLE)
                .noCollision()
                .breakInstantly()
                .sounds(BlockSoundGroup.GRASS)
                .pistonBehavior(PistonBehavior.DESTROY)
                .offset(AbstractBlock.OffsetType.XZ)
        )
    );

    private static Block register(String name, Function<RegistryKey<Block>, Block> blockFactory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Hackclubmod.MOD_ID, name));
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Hackclubmod.MOD_ID, name));
        Block block = blockFactory.apply(blockKey);
        Registry.register(Registries.BLOCK, blockKey, block);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings().registryKey(itemKey)));
        return block;
    }

    public static void initialize() {}
}
