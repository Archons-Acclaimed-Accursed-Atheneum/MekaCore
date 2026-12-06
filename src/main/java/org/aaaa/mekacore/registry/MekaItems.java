package org.aaaa.mekacore.registry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.item.MaterialItem;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialFlag;
import org.aaaa.mekacore.material.MaterialForm;
import org.aaaa.mekacore.material.MaterialRegistry;

import java.util.HashMap;
import java.util.Map;

public class MekaItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Mekacore.MODID);

    // map of registry id (e.g. "iron_plate") -> DeferredItem for lookup later
    public static final Map<String, DeferredItem<Item>> MATERIAL_ITEMS = new HashMap<>();

    // map of registry id -> the material it was made from (used by MaterialTooltips)
    public static final Map<String, Material> ITEM_MATERIALS = new HashMap<>();

    public static void register(IEventBus bus) {
        for (Material mat : MaterialRegistry.getMaterials()) {
            registerMaterialItems(mat);
        }
        ITEMS.register(bus);
    }

    private static void registerMaterialItems(Material mat) {
        String id = mat.getId();
        String set = mat.getSet().name().toLowerCase();

        // FORM — base item (+ dust, unless the material has NO_DUST)
        if (mat.getForm() == MaterialForm.INGOT) {
            registerItem(id + "_ingot", mat, set, "ingot");
            registerDust(id, mat, set);

            if (!mat.hasFlag(MaterialFlag.NO_HOT)) {
                registerDualLayerItem(id + "_hot_ingot", mat, set, "ingot", "hot_overlay");
            }
        } else if (mat.getForm() == MaterialForm.GEM) {
            registerItem(id + "_gem", mat, set, "gem");
            registerDust(id, mat, set);
        } else if (mat.getForm() == MaterialForm.DUST) {
            registerDust(id, mat, set);
        }

        // FLAGS — extra forms
        for (MaterialFlag flag : mat.getFlags()) {
            if (flag == MaterialFlag.NO_HOT) continue;
            if (flag == MaterialFlag.NO_DUST) continue;
            if (flag == MaterialFlag.BLOCK) continue;

            String suffix = flagToSuffix(flag);
            String texture = flagToTexture(flag);
            if (suffix == null || texture == null) continue;

            if (flag == MaterialFlag.SPOOL) {
                registerSpoolItem(id + "_wire_spool", mat, set);
            } else {
                registerItem(id + "_" + suffix, mat, set, texture);
            }
        }
    }

    private static void registerDust(String id, Material mat, String set) {
        if (mat.hasFlag(MaterialFlag.NO_DUST)) return;
        registerItem(id + "_dust", mat, set, "dust");
    }

    private static void registerItem(String regId, Material mat, String set, String texture) {
        DeferredItem<Item> item = ITEMS.registerItem(
                regId,
                props -> new MaterialItem(props, mat, "mekacore:item/sets/" + set + "/" + texture)
        );
        MATERIAL_ITEMS.put(regId, item);
        ITEM_MATERIALS.put(regId, mat);
    }

    private static void registerDualLayerItem(
            String regId, Material mat, String set, String layer0, String layer1
    ) {
        DeferredItem<Item> item = ITEMS.registerItem(
                regId,
                props -> new MaterialItem(
                        props, mat,
                        "mekacore:item/sets/" + set + "/" + layer0,
                        "mekacore:item/sets/" + set + "/" + layer1
                )
        );
        MATERIAL_ITEMS.put(regId, item);
        ITEM_MATERIALS.put(regId, mat);
    }

    private static void registerSpoolItem(String regId, Material mat, String set) {
        DeferredItem<Item> item = ITEMS.registerItem(
                regId,
                props -> new MaterialItem(
                        props, mat,
                        "mekacore:item/wire_spool_overlay",
                        "mekacore:item/sets/" + set + "/wire"
                )
        );
        MATERIAL_ITEMS.put(regId, item);
        ITEM_MATERIALS.put(regId, mat);
    }

    private static String flagToSuffix(MaterialFlag flag) {
        return switch (flag) {
            case PLATE        -> "plate";
            case ROD          -> "rod";
            case LONG_ROD     -> "long_rod";
            case DOUBLE_PLATE -> "double_plate";
            case DENSE_PLATE  -> "dense_plate";
            case WIRE         -> "wire";
            case SPOOL        -> "wire_spool";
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

    private static String flagToTexture(MaterialFlag flag) {
        return switch (flag) {
            case PLATE        -> "plate";
            case ROD          -> "rod";
            case LONG_ROD     -> "long_rod";
            case DOUBLE_PLATE -> "double_plate";
            case DENSE_PLATE  -> "dense_plate";
            case WIRE         -> "wire";
            case SPOOL        -> "wire_spool";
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