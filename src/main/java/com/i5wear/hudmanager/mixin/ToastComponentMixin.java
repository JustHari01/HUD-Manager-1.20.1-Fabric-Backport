package com.i5wear.hudmanager.mixin;

import com.i5wear.hudmanager.Manager;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ToastComponent.class)
public abstract class ToastComponentMixin {

    @WrapMethod(method = "render")
    private void modifyToastMessage(GuiGraphics graphics, Operation<Void> original) {
        boolean visible = Manager.TOAST_MESSAGE.apply(graphics);
        try { if (visible) original.call(graphics); } finally { Manager.reset(graphics); }
    }
}