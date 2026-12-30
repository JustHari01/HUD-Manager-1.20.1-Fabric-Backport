package com.i5wear.hudmanager.mixin;

import com.i5wear.hudmanager.Manager;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.*;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.world.scores.*;
import net.minecraft.world.entity.PlayerRideableJumping;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Shadow private int screenWidth;
    @Shadow private int screenHeight;

    @Unique private void hudmanager$render(Manager m, GuiGraphics g, Runnable draw) {
        int w=screenWidth, h=screenHeight;
        boolean visible=m.apply(g);
        try {
            screenWidth=g.guiWidth();
            screenHeight=g.guiHeight();
            if (visible) draw.run();
        } finally {
            screenWidth=w;
            screenHeight=h;
            Manager.reset(g);
        }
    }

    // In 1.20.1 titles and action bar are drawn inline inside their own pose scopes.
    @Unique private void hudmanager$center(Manager m, PoseStack pose, float x, float y, float z) {
        float scale=m.display ? m.scale / 100f : 0;
        pose.translate(x + screenWidth*m.x/100f, screenHeight/2f + (y-screenHeight/2f)*scale + screenHeight*m.y/100f,z);
        pose.scale(scale,scale,1);
    }

    @WrapOperation(method="render",at=@At(value="INVOKE",target="Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",ordinal=0))
    private void hudmanager$action_bar(PoseStack pose,float x,float y,float z,Operation<Void> original) {
        hudmanager$center(Manager.ACTION_BAR,pose,x,y,z);
    }

    @WrapOperation(method="render",at=@At(value="INVOKE",target="Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V",ordinal=1))
    private void hudmanager$screen_title(PoseStack pose,float x,float y,float z,Operation<Void> original) {
        hudmanager$center(Manager.SCREEN_TITLE,pose,x,y,z);
    }

    @WrapOperation(method="render",at=@At(value="INVOKE",target="Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V"))
    private void hudmanager$list(PlayerTabOverlay overlay,GuiGraphics g,int width,Scoreboard board,Objective objective,Operation<Void> original) {
        hudmanager$render(Manager.PLAYER_LIST,g,()->original.call(overlay,g,g.guiWidth(),board,objective));
    }

    @WrapMethod(method="renderCrosshair")
    private void hudmanager$renderCrosshair(GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.CROSSHAIR,g,()->original.call(g));
    }

    @WrapMethod(method="renderEffects")
    private void hudmanager$renderEffects(GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.STATUS_EFFECT,g,()->original.call(g));
    }

    @WrapMethod(method="displayScoreboardSidebar")
    private void hudmanager$displayScoreboardSidebar(GuiGraphics g,Objective obj,Operation<Void> original) {
        hudmanager$render(Manager.SCOREBOARD,g,()->original.call(g,obj));
    }

    @WrapMethod(method="renderHotbar")
    private void hudmanager$renderHotbar(float delta,GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(delta,g));
    }

    @WrapMethod(method="renderJumpMeter")
    private void hudmanager$renderJumpMeter(PlayerRideableJumping mount,GuiGraphics g,int left,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(mount,g,screenWidth/2-91));
    }

    @WrapMethod(method="renderExperienceBar")
    private void hudmanager$renderExperienceBar(GuiGraphics g,int left,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(g,screenWidth/2-91));
    }

    @WrapMethod(method="renderSelectedItemName")
    private void hudmanager$renderSelectedItemName(GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(g));
    }

    @WrapMethod(method="renderPlayerHealth")
    private void hudmanager$renderPlayerHealth(GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(g));
    }

    @WrapMethod(method="renderVehicleHealth")
    private void hudmanager$renderVehicleHealth(GuiGraphics g,Operation<Void> original) {
        hudmanager$render(Manager.HOTBAR_GROUP,g,()->original.call(g));
    }
}
