package org.aaaa.mekacore.client;

import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.model.DynamicFluidContainerModel;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import org.aaaa.mekacore.block.MaterialBlock;
import org.aaaa.mekacore.item.MaterialItem;
import org.aaaa.mekacore.registry.MekaBlocks;
import org.aaaa.mekacore.registry.MekaFluids;
import org.aaaa.mekacore.registry.MekaItems;

@EventBusSubscriber(modid = "mekacore", value = Dist.CLIENT)
public class MekaColorHandlers {

    @SubscribeEvent
    public static void onItemColors(RegisterColorHandlersEvent.Item event) {
        ItemColor color = (stack, tintIndex) -> {
            if (tintIndex != 0) return -1; // layer1 (hot overlay etc) = no tint

            Item item = stack.getItem();
            if (item instanceof MaterialItem mat) {
                return 0xFF000000 | mat.getMaterial().getColor();
            }
            if (item instanceof BlockItem bi && bi.getBlock() instanceof MaterialBlock mb) {
                return 0xFF000000 | mb.getMaterial().getColor();
            }

            return -1;
        };

        event.register(new DynamicFluidContainerModel.Colors(),
                MekaFluids.FLUID_ENTRIES.values().stream()
                        .map(e -> e.bucket().get())
                        .toArray(Item[]::new));

        for (DeferredItem<Item> deferredItem : MekaItems.MATERIAL_ITEMS.values()) {
            event.register(color, deferredItem.get());
        }
        for (DeferredHolder<Item, ?> entry : MekaBlocks.BLOCK_ITEMS.getEntries()) {
            event.register(color, (ItemLike) entry.get());
        }

        event.register(new DynamicFluidContainerModel.Colors(),
                MekaFluids.FLUID_ENTRIES.values().stream()
                        .map(e -> e.bucket().get())
                        .toArray(Item[]::new));
    }

    @SubscribeEvent
    public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
        BlockColor handler = (state, level, pos, tintIndex) -> {
            if (state.getBlock() instanceof MaterialBlock block) {
                return block.getMaterial().getColor();
            }

            return -1;
        };

        for (var entry : MekaBlocks.MATERIAL_BLOCKS.values()) {
            event.register(handler, entry.get());
        }
    }
}