package com.example.perfplus;

import com.example.perfplus.config.PerfConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(PerfPlus.MODID)
public class PerfPlus {
    public static final String MODID = "perfplus";

    public PerfPlus(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, PerfConfig.SPEC);
    }
}
