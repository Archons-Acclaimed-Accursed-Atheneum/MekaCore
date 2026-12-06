package org.aaaa.mekacore.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.block.MaterialBlock;
import org.aaaa.mekacore.item.MaterialItem;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialRegistry;
import org.aaaa.mekacore.registry.MekaBlocks;
import org.aaaa.mekacore.registry.MekaFluids;
import org.aaaa.mekacore.registry.MekaItems;

import java.util.Arrays;
import java.util.stream.Collectors;

public class MekaLangProvider extends LanguageProvider {

    public MekaLangProvider(PackOutput output) {
        super(output, Mekacore.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.mekacore.materials", "&[draconium]M&[gold]e&[diamond]k&[zinc]a&[redstone]C&[cobalt]o&[niter]r&[extreme]e &[iron]Materials");
        add("block.mekacore.darrel", "&[gold]Darrel");
        add("tooltip.mekacore.darrel", "&[gold]Composition: :3");

        MekaItems.MATERIAL_ITEMS.forEach((key, holder) -> {
            Material mat = ((MaterialItem) holder.get()).getMaterial();
            String suffix = key.substring(mat.getId().length() + 1);   // "double_plate"
            String name = suffix.equals("gem")
                    ? mat.getDisplay()
                    : mat.getDisplay() + " " + title(suffix);
            add("item.mekacore." + key, "&[" + mat.getId() + "]" + name);
        });

        for (MekaFluids.FluidEntry e : MekaFluids.FLUID_ENTRIES.values()) {
            String display = e.material().getDisplay();
            String name = switch (e.kind()) {
                case LIQUID   -> "Liquid " + display;
                case MOLTEN   -> "Molten " + display;
                case SOLUTION -> display + " Solution";
                case GAS      -> display + " Gas";
            };
            String colored = "&[" + e.material().getId() + "]";

            add("fluid_type.mekacore." + e.name(), colored + name);
            add("block.mekacore." + e.name(), colored + name);
            add("item.mekacore." + e.name() + "_bucket", colored + name + " Bucket");
        }

        for (Material mat : MaterialRegistry.getMaterials()) {
            if (mat.isInfusion()) {
                add("chemical.mekacore." + mat.getId(), "&[" + mat.getId() + "]" + mat.getDisplay());
            }
        }

        MekaBlocks.MATERIAL_BLOCKS.forEach((key, holder) -> {
            Material mat = ((MaterialBlock) holder.get()).getMaterial();
            add("block.mekacore." + key, "&[" + mat.getId() + "]" + mat.getDisplay() + " Block");
        });
    }

    private static String title(String snake) {
        return Arrays.stream(snake.split("_"))
                .map(w -> Character.toUpperCase(w.charAt(0)) + w.substring(1))
                .collect(Collectors.joining(" "));
    }
}