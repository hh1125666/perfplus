package com.example.perfplus.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/** 客户端性能配置（config/perfplus-client.toml） */
public class PerfConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue HUD_ENABLED;
    public static final ModConfigSpec.BooleanValue SHOW_MEMORY;
    public static final ModConfigSpec.BooleanValue DYNAMIC_RENDER_DISTANCE;
    public static final ModConfigSpec.IntValue FPS_LOW;
    public static final ModConfigSpec.IntValue FPS_HIGH;
    public static final ModConfigSpec.IntValue MIN_RENDER_DISTANCE;
    public static final ModConfigSpec.IntValue MAX_RENDER_DISTANCE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        HUD_ENABLED = b.comment("右上角显示性能 HUD")
                .define("hud_enabled", true);
        SHOW_MEMORY = b.comment("HUD 里显示内存占用")
                .define("show_memory", true);
        DYNAMIC_RENDER_DISTANCE = b.comment("FPS 低时自动降低渲染距离")
                .define("dynamic_render_distance", true);
        FPS_LOW = b.comment("低于此 FPS 就降一档渲染距离")
                .defineInRange("fps_low", 40, 5, 240);
        FPS_HIGH = b.comment("高于此 FPS 就升一档渲染距离")
                .defineInRange("fps_high", 55, 5, 240);
        MIN_RENDER_DISTANCE = b.comment("自动调节的最低渲染距离（区块）")
                .defineInRange("min_render_distance", 4, 2, 32);
        MAX_RENDER_DISTANCE = b.comment("自动调节的最高渲染距离（区块）")
                .defineInRange("max_render_distance", 16, 2, 32);
        SPEC = b.build();
    }
}
