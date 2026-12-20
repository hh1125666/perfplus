package com.example.perfplus.client;

import com.example.perfplus.config.PerfConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** 右上角：FPS / 内存 / 渲染距离 */
public class PerfHud {

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (!PerfConfig.HUD_ENABLED.get() || mc.options.hideGui || mc.level == null) {
            return;
        }

        var font = mc.font;
        int right = g.guiWidth() - 4;
        int y = 4;

        int fps = mc.getFps();
        String fpsText = fps + " FPS";
        g.drawString(font, fpsText, right - font.width(fpsText), y, colorForFps(fps), true);
        y += 10;

        if (PerfConfig.SHOW_MEMORY.get()) {
            Runtime rt = Runtime.getRuntime();
            long used = (rt.totalMemory() - rt.freeMemory()) / 1048576L;
            long max = rt.maxMemory() / 1048576L;
            String mem = "MEM " + used + "/" + max + "MB";
            g.drawString(font, mem, right - font.width(mem), y, 0xCCCCCC, true);
            y += 10;
        }

        String rd = "RD " + mc.options.renderDistance().get();
        g.drawString(font, rd, right - font.width(rd), y, 0xCCCCCC, true);
    }

    private static int colorForFps(int fps) {
        if (fps >= 60) return 0x55FF55;
        if (fps >= 30) return 0xFFFF55;
        return 0xFF5555;
    }
}
