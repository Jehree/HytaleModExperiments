package com.example.exampleplugin;

import com.example.exampleplugin.exampletickingblock.TickingBlockComponent;
import com.example.exampleplugin.exampletickingblock.TickingBlockInitSystem;
import com.example.exampleplugin.exampletickingblock.TickingBlockSystem;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

public class Plugin extends JavaPlugin {

    protected static Plugin instance;
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private ComponentType<ChunkStore, TickingBlockComponent> tickingBlockComponentType;

    public static Plugin get(){

        return instance;
    }

    public static void log(String text){

        LOGGER.atInfo().log(text);
    }

    public ComponentType<ChunkStore, TickingBlockComponent> getTickingBlockComponentType(){
        return tickingBlockComponentType;
    }

    public Plugin(JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Hello from %s version %s", this.getName(), this.getManifest().getVersion().toString());
    }

    @Override
    protected void setup() {
        instance = this;

        getCommandRegistry().registerCommand(new ExampleCommand(this.getName(), this.getManifest().getVersion().toString()));
        getCommandRegistry().registerCommand(new HealPlayerCommand());

        log("1");
        this.tickingBlockComponentType = this.getChunkStoreRegistry().registerComponent(TickingBlockComponent.class, "Example_Block", TickingBlockComponent.CODEC);
        log("2");
        this.getChunkStoreRegistry().registerSystem(new TickingBlockSystem());
        log("3");
        this.getChunkStoreRegistry().registerSystem(new TickingBlockInitSystem());
    }
}
