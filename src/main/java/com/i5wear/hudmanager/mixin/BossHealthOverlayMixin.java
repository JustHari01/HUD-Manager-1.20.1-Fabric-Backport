package com.i5wear.hudmanager.mixin;

import com.i5wear.hudmanager.Manager;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BossHealthOverlay.class)
public class BossHealthOverlayMixin {

    @WrapMethod(method = "render")
    private void modifyBossBar(GuiGraphics graphics, Operation<Void> original) {
        boolean visible = Manager.BOSS_BAR.apply(graphics);
        try { if (visible) original.call(graphics); } finally { Manager.reset(graphics); }
    }
}