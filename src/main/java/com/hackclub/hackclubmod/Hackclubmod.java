package com.hackclub.hackclubmod;

import com.hackclub.hackclubmod.world.ModWorldGen;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hackclubmod implements ModInitializer {

    public static final String MOD_ID = "hackclubmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModItems.initialize();
        ModItemGroups.initialize();
        ModWorldGen.initialize();
        LOGGER.info("Stellar Echoes initialized!");
    }
}
