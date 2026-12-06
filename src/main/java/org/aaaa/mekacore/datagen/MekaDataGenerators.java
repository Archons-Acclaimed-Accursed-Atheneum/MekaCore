package org.aaaa.mekacore.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MekaDataGenerators {

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(MekaDataGenerators::gatherData);
    }

    private static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        // Client
        generator.addProvider(event.includeClient(),
                new MekaItemModelProvider(output, existingFileHelper));

        generator.addProvider(event.includeClient(),
                new MekaBlockModelProvider(output, existingFileHelper));

        generator.addProvider(event.includeClient(),
                new MekaLangProvider(output));

        // Server


        MekaBlockTagsProvider blockTags = new MekaBlockTagsProvider(output, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(),
                new MekaItemTagsProvider(output, lookupProvider, blockTags.contentsGetter(), existingFileHelper));


        generator.addProvider(event.includeServer(),
                new LootTableProvider(output, Set.of(), List.of(
                        new LootTableProvider.SubProviderEntry(MekaBlockLootTables::new, LootContextParamSets.BLOCK)
                ), lookupProvider));
    }
}