package org.aaaa.mekacore.material;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public class Material {



    private final String id;
    private final String display;
    private final int color;
    private final MaterialSet set;
    private final MaterialForm form;
    private final Set<MaterialFlag> flags;

    // Chemical
    private final String element;
    private final String[] composition;

    // Physical
    private final int temperature;
    private final boolean liquid;
    private final boolean molten;
    private final boolean gaseous;
    private final boolean solution;
    private final boolean infusion;

    // Gameplay
    private final String toxicity;

    Material(
            String id,
            String display,
            int color,
            MaterialSet set,
            MaterialForm form,
            Set<MaterialFlag> flags,
            String element,
            String[] composition,
            int temperature,
            boolean liquid,
            boolean molten,
            boolean gaseous,
            boolean solution,
            boolean infusion,
            String toxicity
    ) {
        this.id          = id;
        this.display     = display;
        this.color       = color;
        this.set         = set;
        this.form        = form;
        this.flags       = flags.isEmpty()
                ? Collections.emptySet()
                : Collections.unmodifiableSet(EnumSet.copyOf(flags));
        this.element     = element;
        this.composition = composition;
        this.temperature = temperature;
        this.liquid      = liquid;
        this.molten      = molten;
        this.gaseous     = gaseous;
        this.solution    = solution;
        this.toxicity    = toxicity;
        this.infusion    = infusion;
    }

    public String getId()          { return id; }
    public String getDisplay()     { return display; }
    public int getColor()          { return color; }
    public MaterialSet getSet()    { return set; }
    public MaterialForm getForm()  { return form; }
    public Set<MaterialFlag> getFlags() { return flags; }

    public String getElement()     { return element; }
    public String[] getComposition() {return composition;}

    public int getTemperature()    { return temperature; }
    public boolean isLiquid()      { return liquid; }
    public boolean isMolten()      { return molten; }
    public boolean isGaseous()     { return gaseous; }
    public boolean isSolution()    { return solution; }
    public boolean isInfusion()    { return infusion; }

    public String getToxicity()    { return toxicity; }

    public boolean hasFlag(MaterialFlag flag) {
        return flags.contains(flag);
    }

    public boolean hasForm() {
        return form != MaterialForm.NONE;
    }

    @Override
    public String toString() {
        return "Material{id='" + id + "', form=" + form + ", flags=" + flags + "}";
    }
}