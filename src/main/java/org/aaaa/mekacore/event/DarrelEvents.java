package org.aaaa.mekacore.event;

import io.wispforest.accessories.api.AccessoriesCapability;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.registry.MekaBlocks;

@EventBusSubscriber(modid = Mekacore.MODID)
public class DarrelEvents {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.level().isClientSide()) return;
        if (player.tickCount % 60 != 0) return;

        AccessoriesCapability capability =
                AccessoriesCapability.get(player);

        if (capability == null) return;

        boolean hasDarrel =
                capability.isEquipped(MekaBlocks.DARREL_ITEM.get());

        if (!hasDarrel) return;

        player.addEffect(new MobEffectInstance(
                MobEffects.DAMAGE_RESISTANCE,
                80,
                5,
                true,
                false
        ));

        player.addEffect(new MobEffectInstance(
                MobEffects.LUCK,
                80,
                255,
                true,
                false
        ));
    }
}