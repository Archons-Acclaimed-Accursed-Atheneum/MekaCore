package org.aaaa.mekacore.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.registry.MekaBlocks;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class MekaBlockTagsProvider extends BlockTagsProvider {

    private static final String SUFFIX = "_block";

    public MekaBlockTagsProvider(PackOutput output,
                                 CompletableFuture<HolderLookup.Provider> lookupProvider,
                                 ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Mekacore.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (Map.Entry<String, DeferredBlock<Block>> entry : MekaBlocks.MATERIAL_BLOCKS.entrySet()) {
            String key = entry.getKey();
            String materialId = key.substring(0, key.length() - SUFFIX.length());
            Block block = entry.getValue().get();

            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
            tag(MekaBlocks.getToolTag(materialId)).add(block);
            tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "storage_blocks/" + materialId))).add(block);
        }
    }
}