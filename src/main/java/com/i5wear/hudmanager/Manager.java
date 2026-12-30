package com.i5wear.hudmanager;

import net.minecraft.client.gui.GuiGraphics;
import java.util.*;

public class Manager {
    public static final Map<String, Manager> ALL = new LinkedHashMap<>();
    public static int CURRENT_RESIZER = 100;
    private static final Deque<Integer> stack = new ArrayDeque<>();
    public final String key;
    public boolean display = true;
    public int scale = 100, x, y;

    public static final Manager ACTION_BAR = new Manager("Action_Bar");
    public static final Manager BOSS_BAR = new Manager("Boss_Bar");
    public static final Manager CLOSED_CAPTION = new Manager("Closed_Caption");
    public static final Manager CROSSHAIR = new Manager("Crosshair");
    public static final Manager DEBUG_SCREEN = new Manager("Debug_Screen");
    public static final Manager HOTBAR_GROUP = new Manager("Hotbar_Group");
    public static final Manager PLAYER_LIST = new Manager("Player_List");
    public static final Manager SCOREBOARD = new Manager("Scoreboard");
    public static final Manager SCREEN_TITLE = new Manager("Screen_Title");
    public static final Manager STATUS_EFFECT = new Manager("Status_Effect");
    public static final Manager TOAST_MESSAGE = new Manager("Toast_Message");
    public static final Manager TOOLTIP = new Manager("Tooltip");

    private Manager(String key) {
        this.key = key;
        ALL.put(key,this);
    }

    public static int modify(int value, int scale) {
        return Math.round(value * 100f / Math.max(1,scale));
    }

    public boolean apply(GuiGraphics graphics) {
        stack.push(CURRENT_RESIZER);
        CURRENT_RESIZER = Math.max(1, scale);
        graphics.pose().pushPose();
        graphics.pose().scale(CURRENT_RESIZER / 100f, CURRENT_RESIZER / 100f, 1);
        graphics.pose().translate(x * graphics.guiWidth() / 100f, y * graphics.guiHeight() / 100f, 0);
        return display && scale > 0;
    }

    public static void reset(GuiGraphics graphics) {
        CURRENT_RESIZER = stack.pop();
        graphics.pose().popPose();
    }
}
