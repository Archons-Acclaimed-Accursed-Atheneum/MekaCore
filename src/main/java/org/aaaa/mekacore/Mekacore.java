package org.aaaa.mekacore;

import com.mojang.logging.LogUtils;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.TextureAtlasStitchedEvent;
import org.aaaa.mekacore.client.DarrelRenderer;
import org.aaaa.mekacore.material.MaterialTooltips;
import org.aaaa.mekacore.material.Materials;
import org.aaaa.mekacore.registry.*;
import org.aaaa.mekacore.datagen.MekaDataGenerators;
import org.slf4j.Logger;

@Mod(Mekacore.MODID)
public class Mekacore {

    public static final String MODID = "mekacore";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Mekacore(IEventBus modEventBus) {
        LOGGER.info("[MekaCore] Registering materials...");
        Materials.register();
        MekaDataGenerators.register(modEventBus);
        MekaItems.register(modEventBus);
        MekaBlocks.register(modEventBus);
        MekaFluids.register(modEventBus);
        MekaChemicals.register(modEventBus);
        MaterialTooltips.register();
        MekaCreativeTabs.register(modEventBus);

        AccessoriesRendererRegistry.registerRenderer(
                net.minecraft.core.registries.BuiltInRegistries.ITEM
                        .get(net.minecraft.resources.ResourceLocation.parse("mekacore:darrel")),
                DarrelRenderer::new
        );
    }
}