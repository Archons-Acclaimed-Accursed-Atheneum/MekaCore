package org.aaaa.mekacore.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.phoenix.chromatic_codes.api.ChromaticColors;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialRegistry;

@EventBusSubscriber(modid = Mekacore.MODID, value = Dist.CLIENT)
public class MekaChromatic {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (Material mat : MaterialRegistry.getMaterials()) {
                ChromaticColors.registerNamedColor(mat.getId(), mat.getColor());
            }
        });
    }
}