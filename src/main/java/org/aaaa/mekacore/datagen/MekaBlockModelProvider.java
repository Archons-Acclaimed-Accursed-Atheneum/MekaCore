
package org.aaaa.mekacore.datagen;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.block.MaterialBlock;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialFlag;
import org.aaaa.mekacore.material.MaterialRegistry;

public class MekaBlockModelProvider extends BlockStateProvider {

    public MekaBlockModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Mekacore.MODID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (Material mat : MaterialRegistry.getMaterials()) {
            if (!mat.hasFlag(MaterialFlag.BLOCK)) continue;

            String id = mat.getId();
            String set = mat.getSet().name().toLowerCase();
            String regId = id + "_block";

            var blockHolder = org.aaaa.mekacore.registry.MekaBlocks.MATERIAL_BLOCKS.get(regId);
            if (blockHolder == null) continue;

            MaterialBlock block = (MaterialBlock) blockHolder.get();

            BlockModelBuilder model = tintedCube(
                    regId,
                    modLoc("block/sets/" + set + "/block")
            );

            simpleBlock(block, model);
            simpleBlockItem(block, model);
        }
    }

    private BlockModelBuilder tintedCube(String name, net.minecraft.resources.ResourceLocation texture) {
        return models().getBuilder(name)
                .texture("all", texture)
                .element()
                .from(0, 0, 0)
                .to(16, 16, 16)
                .face(Direction.DOWN)
                .texture("#all")
                .cullface(Direction.DOWN)
                .tintindex(0)
                .end()
                .face(Direction.UP)
                .texture("#all")
                .cullface(Direction.UP)
                .tintindex(0)
                .end()
                .face(Direction.NORTH)
                .texture("#all")
                .cullface(Direction.NORTH)
                .tintindex(0)
                .end()
                .face(Direction.SOUTH)
                .texture("#all")
                .cullface(Direction.SOUTH)
                .tintindex(0)
                .end()
                .face(Direction.WEST)
                .texture("#all")
                .cullface(Direction.WEST)
                .tintindex(0)
                .end()
                .face(Direction.EAST)
                .texture("#all")
                .cullface(Direction.EAST)
                .tintindex(0)
                .end()
                .end();
    }
}
