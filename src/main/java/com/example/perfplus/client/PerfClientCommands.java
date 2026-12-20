package com.example.perfplus.client;

import com.example.perfplus.PerfPlus;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

/** /perfclear —— 客户端手动清理一次内存 */
@EventBusSubscriber(modid = PerfPlus.MODID, value = Dist.CLIENT)
public class PerfClientCommands {

    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("perfclear").executes(ctx -> {
                    Runtime rt = Runtime.getRuntime();
                    long before = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
                    System.gc();
                    long after = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
                    ctx.getSource().sendSuccess(
                            () -> Component.literal("内存清理: " + before + "MB -> " + after + "MB"), false);
                    return 1;
                }));
    }
}
