package org.aaaa.mekacore.registry;

import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalBuilder;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialRegistry;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Mekanism infusion types, one per material marked .infusion().
 *
 * Mekanism 10.7+ has a single Chemical type and registry (gas / infusion / pigment / slurry are
 * all just Chemical), so an "infusion type" is a Chemical built from ChemicalBuilder.infuseType().
 * Registry name is mekacore:<material id>, tinted with the material's color.
 */
public class MekaChemicals {

    public static final DeferredRegister<Chemical> CHEMICALS =
            DeferredRegister.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, Mekacore.MODID);

    /** material id -> its infusion chemical */
    public static final Map<String, DeferredHolder<Chemical, Chemical>> INFUSIONS = new LinkedHashMap<>();

    public static void register(IEventBus bus) {
        for (Material mat : MaterialRegistry.getMaterials()) {
            if (!mat.isInfusion()) continue;

            int tint = mat.getColor() & 0xFFFFFF; // Mekanism wants plain RRGGBB

            INFUSIONS.put(mat.getId(), CHEMICALS.register(
                    mat.getId(),
                    () -> new Chemical(ChemicalBuilder.infuseType().tint(tint))
            ));
        }

        CHEMICALS.register(bus);
    }
}