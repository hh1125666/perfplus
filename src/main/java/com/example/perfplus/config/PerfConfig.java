package com.example.perfplus.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/** 客户端性能配置（config/perfplus-client.toml） */
public class PerfConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue HUD_ENABLED;
    public static final ModConfigSpec.BooleanValue SHOW_MEMORY;
    public static final ModConfigSpec.BooleanValue CULL_ENTITIES;
    public static final ModConfigSpec.IntValue ENTITY_RENDER_DISTANCE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        HUD_ENABLED = b.comment("右上角显示性能 HUD")
                .define("hud_enabled", true);
        SHOW_MEMORY = b.comment("HUD 里显示内存占用")
                .define("show_memory", true);
        CULL_ENTITIES = b.comment("超远距离的实体不渲染（不改渲染距离，只是跳过绘制）")
                .define("cull_entities", true);
        ENTITY_RENDER_DISTANCE = b.comment("实体渲染距离上限（方块）")
                .defineInRange("entity_render_distance", 64, 16, 256);
        SPEC = b.build();
    }
}
