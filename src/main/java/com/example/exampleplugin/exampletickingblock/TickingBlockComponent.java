package com.example.exampleplugin.exampletickingblock;

import com.example.exampleplugin.Plugin;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import javax.annotation.Nullable;

public class TickingBlockComponent implements Component<ChunkStore> {

    public static final BuilderCodec<TickingBlockComponent> CODEC = BuilderCodec
            .builder(TickingBlockComponent.class, TickingBlockComponent::new)
            .build();

    public static ComponentType<ChunkStore, TickingBlockComponent> getComponentType() {
        return Plugin.get().getTickingBlockComponentType();
    }

    public void runBlockAction(int x, int y, int z, World world) {
        world.execute(() -> {
            world.setBlock(x + 1, y, z, "Rock_Ice");
        });
    }

    @Nullable
    public Component<ChunkStore> clone() {
        return new TickingBlockComponent();
    }
}