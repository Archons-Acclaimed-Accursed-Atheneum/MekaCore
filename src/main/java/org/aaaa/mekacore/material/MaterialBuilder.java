package org.aaaa.mekacore.material;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public class MaterialBuilder {

    private final String id;
    private String display;
    private int color = 0xFFFFFF;
    private MaterialSet set = MaterialSet.METALLIC;
    private MaterialForm form = MaterialForm.NONE;
    private final Set<MaterialFlag> flags = EnumSet.noneOf(MaterialFlag.class);

    // Chemical
    private String element = null;
    private String[] composition = new String[0]; // entries like "3x copper"

    // Physical
    private int temperature = 303;
    private boolean liquid = false;
    private boolean molten = false;
    private boolean gaseous = false;
    private boolean solution = false;
    private boolean infusion = false;

    // Gameplay
    private String toxicity = null;

    public MaterialBuilder(String id) {
        this.id = id;
        this.display = id; // fallback display name
    }

    public MaterialBuilder display(String display) {
        this.display = display;
        return this;
    }

    public MaterialBuilder color(int color) {
        this.color = color;
        return this;
    }

    public MaterialBuilder iconSet(MaterialSet set) {
        this.set = set;
        return this;
    }

    public MaterialBuilder iconSet(String set) {
        this.set = MaterialSet.fromString(set);
        return this;
    }

    // Forms — mutually exclusive
    public MaterialBuilder ingot() {
        if (this.form != MaterialForm.NONE) {
            throw new IllegalStateException(
                    "[MekaCore] Material '" + id + "': form already set to " + this.form
            );
        }
        this.form = MaterialForm.INGOT;
        return this;
    }

    public MaterialBuilder gem() {
        if (this.form != MaterialForm.NONE) {
            throw new IllegalStateException(
                    "[MekaCore] Material '" + id + "': form already set to " + this.form
            );
        }
        this.form = MaterialForm.GEM;
        return this;
    }

    public MaterialBuilder dust() {
        if (this.form != MaterialForm.NONE) {
            throw new IllegalStateException(
                    "[MekaCore] Material '" + id + "': form already set to " + this.form
            );
        }
        this.form = MaterialForm.DUST;
        return this;
    }

    public MaterialBuilder flags(MaterialFlag... flags) {
        Collections.addAll(this.flags, flags);
        return this;
    }

    // Chemical
    public MaterialBuilder element(String symbol) {
        this.element = symbol;
        return this;
    }

    /** e.g. .component("3x copper", "1x silver", "4x redstone") */
    public MaterialBuilder component(String... entries) {
        this.composition = entries;
        return this;
    }

    // Physical
    public MaterialBuilder liquid(int temperature) {
        this.liquid = true;
        this.temperature = temperature;
        return this;
    }

    public MaterialBuilder molten(int temperature) {
        this.molten = true;
        this.temperature = temperature;
        return this;
    }

    public MaterialBuilder gaseous(int temperature) {
        this.gaseous = true;
        this.temperature = temperature;
        return this;
    }

    public MaterialBuilder solution(int temperature) {
        this.solution = true;
        this.temperature = temperature;
        return this;
    }

    public MaterialBuilder infusion() {
        this.infusion = true;
        return this;
    }

    // Gameplay
    public MaterialBuilder toxicity(String type) {
        this.toxicity = type;
        return this;
    }

    public Material build() {
        if (id == null || id.isBlank()) {
            throw new IllegalStateException("[MekaCore] Material ID cannot be null or empty");
        }
        return new Material(
                id, display, color, set, form, flags,
                element, composition,
                temperature, liquid, molten, gaseous, solution,
                infusion, toxicity
        );
    }

    public void register() {
        MaterialRegistry.register(this.build());
    }
}