package org.aaaa.mekacore.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.aaaa.mekacore.registry.MekaBlocks;

import java.util.List;
import java.util.Set;

public class MekaBlockLootTables extends BlockLootSubProvider {

    public MekaBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        for (DeferredBlock<Block> block : MekaBlocks.MATERIAL_BLOCKS.values()) {
            dropSelf(block.get());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        List<Block> blocks = MekaBlocks.MATERIAL_BLOCKS.values().stream()
                .map(DeferredBlock::get)
                .toList();
        return blocks;
    }
}