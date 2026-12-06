package org.aaaa.mekacore.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aaaa.mekacore.Mekacore;

import java.util.function.Supplier;

public class MekaCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(
                    net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB,
                    Mekacore.MODID
            );

    public static final Supplier<CreativeModeTab> MATERIALS = CREATIVE_TABS.register(
            "materials",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.mekacore.materials"))
                    .icon(() -> new ItemStack(MekaItems.MATERIAL_ITEMS.values()
                            .iterator().next().get()))
                    .displayItems((parameters, output) -> {
                        MekaItems.MATERIAL_ITEMS.values().forEach(item ->
                                output.accept(item.get()));

                        MekaBlocks.BLOCK_ITEMS.getEntries().forEach(item ->
                                output.accept(item.get()));

                        MekaFluids.FLUID_ENTRIES.values().forEach(e -> output.accept(e.bucket().get()));
                    })
                    .build()
    );

    public static void register(IEventBus bus) {
        CREATIVE_TABS.register(bus);
    }
}