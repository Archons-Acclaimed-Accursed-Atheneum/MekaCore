package org.aaaa.mekacore.client;

import com.mojang.blaze3d.vertex.PoseStack;
import io.wispforest.accessories.api.client.AccessoryRenderer;
import io.wispforest.accessories.api.client.SimpleAccessoryRenderer;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.client.model.EntityModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class DarrelRenderer implements SimpleAccessoryRenderer {

    @Override
    public <M extends LivingEntity> void align(ItemStack stack, SlotReference reference, EntityModel<M> model, PoseStack matrices) {
        if (model instanceof net.minecraft.client.model.HumanoidModel<?> humanoid) {
            AccessoryRenderer.transformToModelPart(matrices, humanoid.head);
            matrices.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
            matrices.translate(0, -1, 0.5); // forward and up
            matrices.scale(1.5f, 1.5f, 1.5f);  // bigger
        }
    }
}