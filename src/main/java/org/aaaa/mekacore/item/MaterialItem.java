package org.aaaa.mekacore.item;

import net.minecraft.world.item.Item;
import org.aaaa.mekacore.material.Material;

public class MaterialItem extends Item {

    private final Material material;
    private final String[] textureLayers;

    public MaterialItem(Properties props, Material material, String... textureLayers) {
        super(props);
        this.material = material;
        this.textureLayers = textureLayers;
    }

    public Material getMaterial() { return material; }
    public String[] getTextureLayers() { return textureLayers; }
}