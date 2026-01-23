package com.example.exampleplugin.exampletickingblock;

import com.example.exampleplugin.Plugin;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.server.core.asset.type.blocktick.BlockTickStrategy;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.chunk.BlockComponentChunk;
import com.hypixel.hytale.server.core.universe.world.chunk.WorldChunk;
import com.hypixel.hytale.server.core.universe.world.chunk.section.BlockSection;
import com.hypixel.hytale.server.core.universe.world.chunk.section.ChunkSection;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class TickingBlockSystem extends EntityTickingSystem<ChunkStore> {


    public void tick(
            float dt,
            int index,
            @Nonnull ArchetypeChunk<ChunkStore> archetypeChunk,
            @Nonnull Store<ChunkStore> store,
            @Nonnull CommandBuffer<ChunkStore> commandBuffer) {

        BlockSection blocks = archetypeChunk.getComponent(index, BlockSection.getComponentType());

        assert blocks != null;
        assert blocks.getTickingBlocksCountCopy() != 0;

        ChunkSection section = archetypeChunk.getComponent(index, ChunkSection.getComponentType());

        assert section != null;

        BlockComponentChunk blockComponentChunk = commandBuffer.getComponent(section.getChunkColumnReference(), BlockComponentChunk.getComponentType());

        assert blockComponentChunk != null;

        blocks.forEachTicking(
                blockComponentChunk,
                commandBuffer,
                section.getY(),
                (chunk, buffer, x, y, z, blockId) -> HandleBlock(section, chunk, buffer, x, y, z));

    }

    public BlockTickStrategy HandleBlock(
            ChunkSection section,
            BlockComponentChunk chunk,
            CommandBuffer<ChunkStore> buffer,
            int x, int y, int z)
    {
        Ref<ChunkStore> blockRef = chunk.getEntityReference(ChunkUtil.indexBlockInColumn(x, y, z));

        if (blockRef == null) return BlockTickStrategy.IGNORED;

        TickingBlockComponent tickingBlockComponent = buffer.getComponent(blockRef, TickingBlockComponent.getComponentType());
        Plugin.log(String.valueOf(TickingBlockComponent.getComponentType() == null));

        if (tickingBlockComponent == null) return BlockTickStrategy.IGNORED;

        WorldChunk worldChunk = buffer.getComponent(section.getChunkColumnReference(), WorldChunk.getComponentType());

        assert worldChunk != null;

        int globalX = x + (worldChunk.getX() * 32);
        int globalZ = z + (worldChunk.getZ() * 32);

        tickingBlockComponent.runBlockAction(globalX, y, globalZ, worldChunk.getWorld());

        return BlockTickStrategy.CONTINUE;
    }

    @Override
    public Query<ChunkStore> getQuery() {
        return Query.and(BlockSection.getComponentType(), ChunkSection.getComponentType());
    }
}
