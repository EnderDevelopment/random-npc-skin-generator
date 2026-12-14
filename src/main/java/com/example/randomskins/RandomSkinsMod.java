package com.example.randomskins;

import net.fabricmc.api.ModInitializer;

public class RandomSkinsMod implements ModInitializer {
    public static final String MOD_ID = "randomskins";

    @Override
    public void onInitialize() {
        ModSkins.init();
        ModCommands.init();
    }
}
