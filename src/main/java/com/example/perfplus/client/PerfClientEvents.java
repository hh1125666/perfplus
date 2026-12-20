package com.example.perfplus.client;

import com.example.perfplus.PerfPlus;
import com.example.perfplus.config.PerfConfig;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = PerfPlus.MODID, value = Dist.CLIENT)
public class PerfClientEvents {

    private static int cooldown = 0;

    /** 每 2 秒判定一次，FPS 低就降一档渲染距离，恢复后慢慢升回来 */
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!PerfConfig.DYNAMIC_RENDER_DISTANCE.get()) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            return;
        }
        if (--cooldown > 0) {
            return;
        }
        cooldown = 40;

        int fps = mc.getFps();
        int cur = mc.options.renderDistance().get();
        int target = cur;
        if (fps < PerfConfig.FPS_LOW.get()) {
            target = Math.max(PerfConfig.MIN_RENDER_DISTANCE.get(), cur - 1);
        } else if (fps > PerfConfig.FPS_HIGH.get()) {
            target = Math.min(PerfConfig.MAX_RENDER_DISTANCE.get(), cur + 1);
        }
        if (target != cur) {
            mc.options.renderDistance().set(target);
        }
    }
}
