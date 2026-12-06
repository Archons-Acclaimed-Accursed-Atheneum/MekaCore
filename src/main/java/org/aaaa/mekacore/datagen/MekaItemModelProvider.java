package org.aaaa.mekacore.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.loaders.DynamicFluidContainerModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialFlag;
import org.aaaa.mekacore.material.MaterialForm;
import org.aaaa.mekacore.material.MaterialRegistry;
import org.aaaa.mekacore.registry.MekaFluids;

public class MekaItemModelProvider extends ItemModelProvider {

    public MekaItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Mekacore.MODID, helper);
    }

    @Override
    protected void registerModels() {
        for (Material mat : MaterialRegistry.getMaterials()) {
            String id = mat.getId();
            String set = mat.getSet().name().toLowerCase();

            // FORM
            boolean hasDust = !mat.hasFlag(MaterialFlag.NO_DUST);

            if (mat.getForm() == MaterialForm.INGOT) {
                singleLayer(id + "_ingot", set, "ingot");
                if (hasDust) singleLayer(id + "_dust", set, "dust");

                if (!mat.hasFlag(MaterialFlag.NO_HOT)) {
                    dualLayer(id + "_hot_ingot", set, "ingot", "hot_overlay");
                }
            } else if (mat.getForm() == MaterialForm.GEM) {
                singleLayer(id + "_gem", set, "gem");
                if (hasDust) singleLayer(id + "_dust", set, "dust");
            } else if (mat.getForm() == MaterialForm.DUST) {
                if (hasDust) singleLayer(id + "_dust", set, "dust");
            }

            // FLAGS
            for (MaterialFlag flag : mat.getFlags()) {
                if (flag == MaterialFlag.NO_HOT) continue;
                if (flag == MaterialFlag.BLOCK) continue;

                if (flag == MaterialFlag.SPOOL) {
                    spoolLayer(id + "_wire_spool", set);
                    continue;
                }

                String texture = flagToTexture(flag);
                String suffix = flagToSuffix(flag);
                if (texture == null || suffix == null) continue;

                singleLayer(id + "_" + suffix, set, texture);
            }
        }

        // FLUID BUCKETS (dynamic fluid container, tinted by MekaColorHandlers)
        for (MekaFluids.FluidEntry e : MekaFluids.FLUID_ENTRIES.values()) {
            withExistingParent(e.name() + "_bucket",
                    ResourceLocation.fromNamespaceAndPath("neoforge", "item/bucket"))
                    .customLoader(DynamicFluidContainerModelBuilder::begin)
                    .fluid(e.source().get())
                    .flipGas(e.kind() == MekaFluids.FluidKind.GAS)
                    .end();
        }
    }

    private void singleLayer(String name, String set, String texture) {
        withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", modLoc("item/sets/" + set + "/" + texture));
    }

    private void dualLayer(String name, String set, String layer0, String layer1) {
        withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", modLoc("item/sets/" + set + "/" + layer0))
                .texture("layer1", modLoc("item/sets/" + set + "/" + layer1));
    }

    private void spoolLayer(String name, String set) {
        withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", modLoc("item/sets/" + set + "/wire"))
                .texture("layer1", modLoc("item/wire_spool_overlay"));
    }

    private String flagToTexture(MaterialFlag flag) {
        return switch (flag) {
            case PLATE        -> "plate";
            case ROD          -> "rod";
            case LONG_ROD     -> "long_rod";
            case DOUBLE_PLATE -> "double_plate";
            case DENSE_PLATE  -> "dense_plate";
            case WIRE         -> "wire";
            case FOIL         -> "foil";
            case BOLT         -> "bolt";
            case SCREW        -> "screw";
            case GEAR         -> "gear";
            case SMALL_GEAR   -> "small_gear";
            case NUGGET       -> "nugget";
            case NANOSWARM    -> "nanoswarm";
            default           -> null;
        };
    }

    private String flagToSuffix(MaterialFlag flag) {
        return switch (flag) {
            case PLATE        -> "plate";
            case ROD          -> "rod";
            case LONG_ROD     -> "long_rod";
            case DOUBLE_PLATE -> "double_plate";
            case DENSE_PLATE  -> "dense_plate";
            case WIRE         -> "wire";
            case FOIL         -> "foil";
            case BOLT         -> "bolt";
            case SCREW        -> "screw";
            case GEAR         -> "gear";
            case SMALL_GEAR   -> "small_gear";
            case NUGGET       -> "nugget";
            case NANOSWARM    -> "nanoswarm";
            default           -> null;
        };
    }
}