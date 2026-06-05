package com.hackclub.hackclubmod.world;

import com.hackclub.hackclubmod.Hackclubmod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;

public class ModWorldGen {

    private static final RegistryKey<net.minecraft.world.gen.feature.PlacedFeature> STARFALL_CRYSTAL_ORE =
        RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Hackclubmod.MOD_ID, "starfall_crystal_ore"));

    public static void initialize() {
        BiomeModifications.addFeature(
            BiomeSelectors.foundInOverworld(),
            GenerationStep.Feature.UNDERGROUND_ORES,
            STARFALL_CRYSTAL_ORE
        );
    }
}
