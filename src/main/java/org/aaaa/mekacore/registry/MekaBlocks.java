package org.aaaa.mekacore.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.block.MaterialBlock;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialFlag;
import org.aaaa.mekacore.material.MaterialRegistry;
import org.aaaa.mekacore.block.DarrelBlock;

import java.util.HashMap;
import java.util.Map;

public class MekaBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Mekacore.MODID);

    public static final DeferredRegister.Items BLOCK_ITEMS =
            DeferredRegister.createItems(Mekacore.MODID);

    public static final Map<String, DeferredBlock<Block>> MATERIAL_BLOCKS = new HashMap<>();

    public static final DeferredBlock<DarrelBlock> DARREL =
            BLOCKS.register("darrel", DarrelBlock::new);

    public static final DeferredItem<BlockItem> DARREL_ITEM =
            BLOCK_ITEMS.registerItem(
                    "darrel",
                    props -> new BlockItem(DARREL.get(), props)
            );

    // block tiers matching your JS logic
    private static final java.util.Set<String> IRON_TIER = java.util.Set.of(
            "osmium", "iridium", "palladium", "platinum", "enderium",
            "signalum", "lumium", "uranium", "titanium", "ferroboron"
    );

    private static final java.util.Set<String> DIAMOND_TIER = java.util.Set.of(
            "extreme", "tough_alloy", "hard_carbon", "thermoconducting",
            "draconium", "awakened_draconium"
    );

    private static final java.util.Set<String> NETHERITE_TIER = java.util.Set.of(
            "neutronium"
    );

    public static void register(IEventBus bus) {
        for (Material mat : MaterialRegistry.getMaterials()) {
            if (!mat.hasFlag(MaterialFlag.BLOCK)) continue;
            registerMaterialBlock(mat);
        }
        BLOCKS.register(bus);
        BLOCK_ITEMS.register(bus);
    }

    private static void registerMaterialBlock(Material mat) {
        String id = mat.getId();
        String set = mat.getSet().name().toLowerCase();
        BlockTier tier = getTier(id);

        DeferredBlock<Block> block = BLOCKS.registerBlock(
                id + "_block",
                props -> new MaterialBlock(
                        props.strength(5.0f * tier.multiplier, 6.0f * tier.multiplier)
                                .sound(SoundType.METAL)
                                .requiresCorrectToolForDrops(),
                        mat,
                        "mekacore:block/sets/" + set + "/block"
                )
        );

        BLOCK_ITEMS.registerItem(
                id + "_block",
                props -> new BlockItem(block.get(), props)
        );

        MATERIAL_BLOCKS.put(id + "_block", block);
    }

    private static BlockTier getTier(String id) {
        if (NETHERITE_TIER.contains(id)) return new BlockTier(BlockTags.NEEDS_DIAMOND_TOOL, 20f);
        if (DIAMOND_TIER.contains(id))  return new BlockTier(BlockTags.NEEDS_DIAMOND_TOOL, 3f);
        if (IRON_TIER.contains(id))     return new BlockTier(BlockTags.NEEDS_IRON_TOOL, 1.5f);
        return new BlockTier(BlockTags.NEEDS_STONE_TOOL, 1f);
    }

    /** Which needs_*_tool tag a material's block belongs in. Used by datagen. */
    public static TagKey<Block> getToolTag(String materialId) {
        return getTier(materialId).tag();
    }

    private record BlockTier(TagKey<Block> tag, float multiplier) {}
}