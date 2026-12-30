package com.i5wear.hudmanager.mixin;

import com.i5wear.hudmanager.Manager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.joml.Vector2i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractWidget.class)
public abstract class WidgetTooltipHolderMixin {
    @ModifyReturnValue(method="createTooltipPositioner",at=@At("RETURN"))
    private ClientTooltipPositioner hudmanager$position(ClientTooltipPositioner original) {
        return (w,h,x,y,tw,th)->{
            int scale=Manager.TOOLTIP.scale;
            var p=original.positionTooltip(w*scale/100,h*scale/100,x*scale/100,y*scale/100,tw*scale/100,th*scale/100);
            return new Vector2i(Manager.modify(p.x(),scale),Manager.modify(p.y(),scale));
        };
    }
}
