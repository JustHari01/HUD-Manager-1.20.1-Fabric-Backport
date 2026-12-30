package com.i5wear.hudmanager;

import com.terraformersmc.modmenu.api.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.function.IntConsumer;

public final class Menu implements ModMenuApi {
    public ConfigScreenFactory<?> getModConfigScreenFactory() { return Editor::new; }

    public static final class Editor extends Screen {
        private final Screen parent;
        private Manager selected=Manager.HOTBAR_GROUP;
        public Editor(Screen parent) {
            super(Component.translatable("hudmanager.configuration.title"));
            this.parent=parent;
        }
        private Component text(String name) { return Component.translatable("hudmanager.configuration."+name); }
        private void button(int x,int y,int w,Component label,Runnable action) {
            addRenderableWidget(Button.builder(label,b->action.run()).bounds(x,y,w,20).build());
        }
        private void slider(int y,String name,int n,int min,IntConsumer update) {
            addRenderableWidget(new AbstractSliderButton(width/2-148,y,296,20,Component.empty(),(n-min)/200.0) {
                { updateMessage(); }
                private int number(){return min+(int)Math.round(value*200);}
                protected void updateMessage(){setMessage(text(name).copy().append(": "+number()+"%"));}
                protected void applyValue(){update.accept(number());}
            });
        }
        protected void init() {
            int i=0,x=width/2-148,y=Math.max(20,height/2-96);
            for(Manager m:Manager.ALL.values()){
                button(x+(i%3)*99,y+i/3*21,98,text(m.key).copy().withStyle(m==selected?net.minecraft.ChatFormatting.YELLOW:net.minecraft.ChatFormatting.WHITE),()->{selected=m;rebuildWidgets();});
                i++;
            }
            button(x,y+88,146,text("Display").copy().append(selected.display?" ON":" OFF"),()->{selected.display=!selected.display;rebuildWidgets();});
            button(x+150,y+88,146,Component.translatable("controls.reset"),()->{selected.display=true;selected.scale=100;selected.x=selected.y=0;rebuildWidgets();});
            slider(y+110,"Resizer",selected.scale,0,v->selected.scale=v);
            slider(y+131,"OffsetX",selected.x,-100,v->selected.x=v);
            slider(y+152,"OffsetY",selected.y,-100,v->selected.y=v);
            button(x,y+175,296,Component.translatable("gui.done"),this::onClose);
        }
        public void render(GuiGraphics g,int x,int y,float tick){
            renderBackground(g);
            g.drawCenteredString(font,title,width/2,Math.max(5,height/2-111),0xffffff);
            super.render(g,x,y,tick);
        }
        public void onClose(){ClientEntry.save();minecraft.setScreen(parent);}
    }
}
