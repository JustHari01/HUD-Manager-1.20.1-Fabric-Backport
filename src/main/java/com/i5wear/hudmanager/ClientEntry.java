package com.i5wear.hudmanager;

import com.google.gson.*;
import java.nio.file.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

public final class ClientEntry implements ClientModInitializer {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hudmanager.json");
    private static int read(JsonObject obj, String key, int fallback, int min, int max) {
        return obj.has(key) ? Math.min(max, Math.max(min,obj.get(key).getAsInt())) : fallback;
    }
    public void onInitializeClient() {
        if (!Files.exists(FILE)) { save(); return; }
        try {
            JsonObject data = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
            for (Manager m: Manager.ALL.values()) {
                JsonObject o = data.getAsJsonObject(m.key);
                if(o==null) continue;
                m.display = !o.has("display") || o.get("display").getAsBoolean();
                m.scale = read(o,"scale",100,0,200);
                m.x = read(o,"x",0,-100,100);
                m.y = read(o,"y",0,-100,100);
            }
        } catch(Exception e) { LoggerFactory.getLogger("hudmanager").warn("Cannot read HUD settings",e); }
    }
    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            JsonObject data = new JsonObject();
            for (Manager m: Manager.ALL.values()) {
                JsonObject o = new JsonObject();
                o.addProperty("display",m.display);
                o.addProperty("scale",m.scale);
                o.addProperty("x",m.x);
                o.addProperty("y",m.y);
                data.add(m.key,o);
            }
            Path temp = FILE.resolveSibling("hudmanager.json.tmp");
            Files.writeString(temp,new GsonBuilder().setPrettyPrinting().create().toJson(data));
            Files.move(temp,FILE,StandardCopyOption.REPLACE_EXISTING);
        } catch(Exception e) { LoggerFactory.getLogger("hudmanager").error("Cannot save HUD settings",e); }
    }
}
