package org.aaaa.mekacore.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.aaaa.mekacore.material.Material;

public class MaterialBlock extends Block {

    private final Material material;
    private final String textureLayer;

    public MaterialBlock(BlockBehaviour.Properties props, Material material, String textureLayer) {
        super(props);
        this.material = material;
        this.textureLayer = textureLayer;
    }

    public Material getMaterial() { return material; }
    public String getTextureLayer() { return textureLayer; }
}