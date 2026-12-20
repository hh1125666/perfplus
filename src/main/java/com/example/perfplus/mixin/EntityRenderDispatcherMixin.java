package com.example.perfplus.mixin;

import com.example.perfplus.config.PerfConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 超过实体渲染距离上限的实体直接跳过绘制。
 * 只影响绘制，不改渲染距离设置。
 */
@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private static void perfplus$cullFarEntities(Entity entity, Frustum frustum,
                                                 double camX, double camY, double camZ,
                                                 CallbackInfoReturnable<Boolean> cir) {
        if (!PerfConfig.CULL_ENTITIES.get()) {
            return;
        }
        if (entity == Minecraft.getInstance().player) {
            return;
        }
        double max = PerfConfig.ENTITY_RENDER_DISTANCE.get();
        double dx = entity.getX() - camX;
        double dy = entity.getY() - camY;
        double dz = entity.getZ() - camZ;
        if (dx * dx + dy * dy + dz * dz > max * max) {
            cir.setReturnValue(false);
        }
    }
}
