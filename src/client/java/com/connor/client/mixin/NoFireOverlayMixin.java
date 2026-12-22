package com.connor.client.mixin;

import com.connor.client.ClientContext;
import com.connor.client.ClientInitializer;
import com.connor.client.Module;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class NoFireOverlayMixin {

    @Inject(
        method = "renderFireOverlay",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void connorCore$removeFire(
        MatrixStack matrices,
        VertexConsumerProvider vertexConsumers,
        CallbackInfo ci
    ) {
        ClientContext context = ClientInitializer.getContext();

        if (context == null) return;

        Module module = context.getModuleManager()
                .getModule("NoFireOverlay");

        if (module != null && module.isEnabled()) {
            ci.cancel();
        }
    }
}
