package org.aaaa.mekacore.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.minecraft.data.tags.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredItem;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.registry.MekaBlocks;
import org.aaaa.mekacore.registry.MekaItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class MekaItemTagsProvider extends ItemTagsProvider {

    private static final String[][] FORM_TAGS = {
            {"_long_rod",     "long_rods"},
            {"_rod",          "rods"},
            {"_double_plate", "double_plates"},
            {"_dense_plate",  "dense_plates"},
            {"_small_gear",   "small_gears"},
            {"_gear",         "gears"},
            {"_ingot",        "ingots"},
            {"_dust",         "dusts"},
            {"_gem",          "gems"},
            {"_nugget",       "nuggets"},
            {"_plate",        "plates"},
            {"_bolt",         "bolts"},
            {"_screw",        "screws"},
            {"_spool",        "spools"},
            {"_foil",         "foils"},
            {"_wire",         "wires"},
    };

    public MekaItemTagsProvider(PackOutput output,
                                CompletableFuture<HolderLookup.Provider> lookupProvider,
                                CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
                                ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Mekacore.MODID, existingFileHelper);
    }

    private static final TagKey<Item> ACCESSORIES_HAT =
            TagKey.create(
                    Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath("accessories", "hat")
            );

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (Map.Entry<String, DeferredItem<Item>> entry : MekaItems.MATERIAL_ITEMS.entrySet()) {
            String key = entry.getKey();
            Item item = entry.getValue().get();

            for (String[] form : FORM_TAGS) {
                if (key.endsWith(form[0])) {
                    addMaterialTag(form[1], key, form[0], item);
                    break;
                }
            }
        }
        tag(ACCESSORIES_HAT).add(MekaBlocks.DARREL_ITEM.get());
    }

    private void addMaterialTag(String category, String key, String suffix, Item item) {
        String materialId = key.substring(0, key.length() - suffix.length());
        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", category + "/" + materialId)))
                .add(item);
        tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", category)))
                .add(item);
    }
}