package org.aaaa.mekacore.material;

import java.util.Arrays;

public class Materials {

    private static final MaterialFlag[] BASIC = {
            MaterialFlag.PLATE, MaterialFlag.ROD,
            MaterialFlag.NUGGET, MaterialFlag.BLOCK
    };

    private static final MaterialFlag[] EXTENDED = {
            MaterialFlag.PLATE, MaterialFlag.ROD, MaterialFlag.GEAR,
            MaterialFlag.DOUBLE_PLATE, MaterialFlag.DENSE_PLATE, MaterialFlag.NUGGET,
            MaterialFlag.BLOCK, MaterialFlag.BOLT, MaterialFlag.SCREW, MaterialFlag.LONG_ROD
    };

    private static final MaterialFlag[] ALL = {
            MaterialFlag.PLATE, MaterialFlag.ROD, MaterialFlag.LONG_ROD,
            MaterialFlag.DOUBLE_PLATE, MaterialFlag.DENSE_PLATE, MaterialFlag.WIRE,
            MaterialFlag.SPOOL, MaterialFlag.FOIL, MaterialFlag.BOLT, MaterialFlag.SCREW,
            MaterialFlag.GEAR, MaterialFlag.SMALL_GEAR, MaterialFlag.NUGGET, MaterialFlag.BLOCK
    };


    private static MaterialFlag[] concat(MaterialFlag[] base, MaterialFlag... extra) {
        MaterialFlag[] result = Arrays.copyOf(base, base.length + extra.length);
        System.arraycopy(extra, 0, result, base.length, extra.length);
        return result;
    }

    public static void register() {

        // ============================================================
        // ELEMENTS
        // ============================================================

        MaterialRegistry.create("aluminum")
                .display("Aluminium").element("Al")
                .color(0xBFC9D0).iconSet(MaterialSet.METALLIC)
                .ingot().molten(933)
                .flags(ALL)
                .register();

        MaterialRegistry.create("argon")
                .display("Argon").element("Ar")
                .color(0x00FF00).iconSet(MaterialSet.DULL)
                .liquid(87).gaseous(87)
                .register();

        MaterialRegistry.create("arsenic")
                .display("Arsenic").element("As")
                .color(0x77766D).iconSet(MaterialSet.DULL)
                .dust().molten(1090)
                .toxicity("systemic")
                .register();

        MaterialRegistry.create("awakened_draconium")
                .display("Awakened Draconium").element("Dn")
                .color(0xFC5B00).iconSet(MaterialSet.SHINY)
                .ingot().molten(5000)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("barium")
                .display("Barium").element("Ba")
                .color(0x83824C).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1000)
                .register();

        MaterialRegistry.create("beryllium")
                .display("Beryllium").element("Be")
                .color(0xA3B5A0).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1560)
                .flags(BASIC)
                .toxicity("respiratory")
                .register();

        MaterialRegistry.create("boron")
                .display("Boron").element("B")
                .color(0x707070).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2350)
                .flags(concat(EXTENDED, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("calcium")
                .display("Calcium").element("Ca")
                .color(0xD8D8D8).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1115)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("carbon")
                .display("Carbon").element("C")
                .color(0x292929).iconSet(MaterialSet.DULL)
                .ingot()
                .flags(BASIC)
                .register();

        MaterialRegistry.create("chlorine")
                .display("Chlorine").element("Cl")
                .color(0xFFFF00).iconSet(MaterialSet.DULL)
                .dust().gaseous(239)
                .register();

        MaterialRegistry.create("chromium")
                .display("Chromium").element("Cr")
                .color(0xA9B4C0).iconSet(MaterialSet.SHINY)
                .ingot().molten(2180)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("cobalt")
                .display("Cobalt").element("Co")
                .color(0x1B5CAD).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1768)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("copper")
                .display("Copper").element("Cu")
                .color(0xE47B55).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1358)
                .flags(concat(ALL, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("draconium")
                .display("Draconium").element("Dn")
                .color(0x9449B9).iconSet(MaterialSet.SHINY)
                .ingot().molten(4000)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("gold")
                .display("Gold").element("Au")
                .color(0xFAF25E).iconSet(MaterialSet.SHINY)
                .ingot().molten(1337)
                .flags(concat(ALL, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("helium")
                .display("Helium").element("He")
                .color(0xF5F0D0).iconSet(MaterialSet.DULL)
                .liquid(4).gaseous(4)
                .register();

        MaterialRegistry.create("hydrogen")
                .display("Hydrogen").element("H")
                .color(0xB8DFFF).iconSet(MaterialSet.DULL)
                .liquid(20).gaseous(20)
                .register();

        MaterialRegistry.create("iron")
                .display("Iron").element("Fe")
                .color(0xD5D5D5).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1811)
                .flags(concat(ALL, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("iridium")
                .display("Iridium").element("Ir")
                .color(0xC4C4B2).iconSet(MaterialSet.SHINY)
                .ingot().molten(2719)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("lead")
                .display("Lead").element("Pb")
                .color(0x4A4063).iconSet(MaterialSet.DULL)
                .ingot().molten(600)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("lithium")
                .display("Lithium").element("Li")
                .color(0x747474).iconSet(MaterialSet.DULL)
                .ingot().molten(453)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("magnesium")
                .display("Magnesium").element("Mg")
                .color(0xD1A8D0).iconSet(MaterialSet.METALLIC)
                .ingot().molten(923)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("manganese")
                .display("Manganese").element("Mn")
                .color(0x777078).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1519)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("mercury")
                .display("Mercury").element("Hg")
                .color(0xB7BEC9).iconSet(MaterialSet.SHINY)
                .dust().liquid(303)
                .toxicity("neuro")
                .register();

        MaterialRegistry.create("neutronium")
                .display("Neutronium").element("Nt")
                .color(0x1F1928).iconSet(MaterialSet.DULL)
                .ingot().molten(9999)
                .flags(EXTENDED)
                .toxicity("neutronium")
                .register();

        MaterialRegistry.create("nickel")
                .display("Nickel").element("Ni")
                .color(0xD0CB8F).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1728)
                .flags(concat(BASIC, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("niobium")
                .display("Niobium").element("Nb")
                .color(0xBEB4C8).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2750)
                .register();

        MaterialRegistry.create("nitrogen")
                .display("Nitrogen").element("N")
                .color(0x7999D9).iconSet(MaterialSet.DULL)
                .liquid(77).gaseous(77)
                .register();

        MaterialRegistry.create("osmium")
                .display("Osmium").element("Os")
                .color(0x718A9C).iconSet(MaterialSet.METALLIC)
                .ingot().molten(3306)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("oxygen")
                .display("Oxygen").element("O")
                .color(0x77A9E8).iconSet(MaterialSet.DULL)
                .liquid(90).gaseous(90)
                .register();

        MaterialRegistry.create("palladium")
                .display("Palladium").element("Pd")
                .color(0xA3B6B6).iconSet(MaterialSet.SHINY)
                .ingot().molten(1828)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("phosphorus")
                .display("Phosphorus").element("P")
                .color(0xD9B15D).iconSet(MaterialSet.DULL)
                .dust()
                .register();

        MaterialRegistry.create("platinum")
                .display("Platinum").element("Pt")
                .color(0x91DAE7).iconSet(MaterialSet.SHINY)
                .ingot().molten(2041)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("potassium")
                .display("Potassium").element("K")
                .color(0x6EE0AA).iconSet(MaterialSet.METALLIC)
                .ingot().molten(336)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("sodium")
                .display("Sodium").element("Na")
                .color(0xC79799).iconSet(MaterialSet.METALLIC)
                .ingot().molten(371)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("silicon")
                .display("Silicon").element("Si")
                .color(0x777E8A).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1687)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("silver")
                .display("Silver").element("Ag")
                .color(0xC4CFD7).iconSet(MaterialSet.SHINY)
                .ingot().molten(1235)
                .flags(concat(BASIC, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("sulfur")
                .display("Sulfur").element("S")
                .color(0xE8D64B).iconSet(MaterialSet.DULL)
                .dust().molten(388)
                .toxicity("nausea")
                .register();

        MaterialRegistry.create("tin")
                .display("Tin").element("Sn")
                .color(0xC0C0C0).iconSet(MaterialSet.METALLIC)
                .ingot().molten(505)
                .flags(concat(BASIC, MaterialFlag.NO_HOT))
                .register();

        MaterialRegistry.create("thorium")
                .display("Thorium").element("Th")
                .color(0x2A2A2A).iconSet(MaterialSet.DULL)
                .ingot().molten(2023)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("titanium")
                .display("Titanium").element("Ti")
                .color(0x3A4957).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1941)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("tungsten")
                .display("Tungsten").element("W")
                .color(0x2E2E2E).iconSet(MaterialSet.METALLIC)
                .ingot().molten(3695)
                .flags(BASIC)
                .register();

        MaterialRegistry.create("uranium")
                .display("Uranium").element("U")
                .color(0x72A84A).iconSet(MaterialSet.SHINY)
                .ingot().molten(1405)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("zinc")
                .display("Zinc").element("Zn")
                .color(0xB9B981).iconSet(MaterialSet.METALLIC)
                .ingot().molten(693)
                .flags(concat(BASIC, MaterialFlag.NO_HOT))
                .register();

        // ============================================================
        // MINERALS AND SIMPLE COMPOUNDS
        // ============================================================

        MaterialRegistry.create("coal")
                .display("Coal")
                .color(0x242424).iconSet(MaterialSet.DULL)
                .gem()
                .component("1x carbon")
                .register();

        MaterialRegistry.create("diamond")
                .display("Diamond")
                .color(0x56CDC4).iconSet(MaterialSet.DULL)
                .gem()
                .component("1x carbon")
                .register();

        MaterialRegistry.create("pyrite")
                .display("Pyrite")
                .color(0xB59B50).iconSet(MaterialSet.SHINY)
                .gem()
                .component("1x iron", "2x sulfur")
                .register();

        MaterialRegistry.create("ruby")
                .display("Ruby")
                .color(0xC82038).iconSet(MaterialSet.SHINY)
                .gem()
                .component("1x chromium", "2x aluminum", "3x oxygen")
                .register();

        MaterialRegistry.create("ender_pearl")
                .display("Ender Pearl")
                .color(0x3EAD9C).iconSet(MaterialSet.SHINY)
                .dust()
                .component("1x beryllium", "4x potassium", "5x nitrogen")
                .register();

        MaterialRegistry.create("quartz")
                .display("Quartz")
                .color(0xE8E2D8).iconSet(MaterialSet.SHINY)
                .gem()
                .component("1x silicon", "2x oxygen")
                .register();

        MaterialRegistry.create("obsidian")
                .display("Obsidian")
                .color(0x503264).iconSet(MaterialSet.SHINY)
                .dust()
                .flags(MaterialFlag.NO_HOT)
                .component("1x magnesium", "1x iron", "2x silicon", "4x oxygen")
                .register();

        MaterialRegistry.create("soldering_alloy")
                .display("Soldering Alloy")
                .color(0x9696A0).iconSet(MaterialSet.METALLIC)
                .molten(500)
                .component("4x tin", "4x zinc", "1x lead")
                .register();

        // ============================================================
        // FIRST GENERATION - ELEMENTAL COMPOUNDS
        // ============================================================

        MaterialRegistry.create("albite")
                .display("Albite")
                .color(0xE5E2D8).iconSet(MaterialSet.DULL)
                .dust()
                .component("1x sodium", "1x aluminum", "3x silicon", "8x oxygen")
                .register();

        MaterialRegistry.create("asbestos")
                .display("Asbestos")
                .color(0xE6E6E6).iconSet(MaterialSet.DULL)
                .dust()
                .component("3x magnesium", "2x silicon", "4x hydrogen", "9x oxygen")
                .toxicity("respiratory")
                .register();

        MaterialRegistry.create("biotite")
                .display("Biotite")
                .color(0x39313A).iconSet(MaterialSet.DULL)
                .dust()
                .component("1x potassium", "3x magnesium", "3x iron", "1x aluminum", "3x silicon", "10x oxygen", "2x hydrogen")
                .register();

        MaterialRegistry.create("hornblende")
                .display("Hornblende")
                .color(0x39483C).iconSet(MaterialSet.DULL)
                .dust()
                .component("2x calcium", "3x magnesium", "2x iron", "2x aluminum", "7x silicon", "24x oxygen", "2x hydrogen")
                .register();

        MaterialRegistry.create("niter")
                .display("Potassium Nitrate")
                .color(0x96E4E3).iconSet(MaterialSet.DULL)
                .gem()
                .component("1x potassium", "3x nitrogen", "3x oxygen")
                .register();

        MaterialRegistry.create("orthoclase")
                .display("Orthoclase")
                .color(0xD9A47C).iconSet(MaterialSet.DULL)
                .dust()
                .component("1x potassium", "1x aluminum", "3x silicon", "8x oxygen")
                .register();

        MaterialRegistry.create("sodium_hydroxide")
                .display("Sodium Hydroxide")
                .color(0x003380).iconSet(MaterialSet.DULL)
                .solution(303).molten(596)
                .component("1x sodium", "1x oxygen", "1x hydrogen")
                .register();

        MaterialRegistry.create("pyrochlore")
                .display("Pyrochlore")
                .color(0x2B1100).iconSet(MaterialSet.DULL)
                .gem()
                .component("2x calcium", "2x niobium", "7x oxygen")
                .register();

        // ============================================================
        // BIOCHEMISTRY
        // ============================================================

        MaterialRegistry.create("tallow")
                .display("Tallow")
                .color(0xF5F0DC).iconSet(MaterialSet.DULL)
                .dust()
                .flags(MaterialFlag.NO_HOT)
                .register();

        MaterialRegistry.create("rendered_fat")
                .display("Rendered Fat")
                .color(0xEDE5A0).iconSet(MaterialSet.DULL)
                .liquid(303)
                .register();

        MaterialRegistry.create("cholesterol")
                .display("Cholesterol")
                .color(0xD4C85A).iconSet(MaterialSet.SHINY)
                .liquid(303)
                .component("27x carbon", "46x hydrogen", "1x oxygen")
                .register();

        MaterialRegistry.create("unsaponified_cholesterol")
                .display("Unsaponified Cholesterol")
                .color(0xE8E070).iconSet(MaterialSet.DULL)
                .liquid(303)
                .component("1x cholesterol", "4x calcium")
                .register();

        MaterialRegistry.create("pregnenolone")
                .display("Pregnenolone")
                .color(0x1A6B8A).iconSet(MaterialSet.DULL)
                .liquid(303)
                .register();

        MaterialRegistry.create("isocaproaldehyde")
                .display("Isocaproaldehyde")
                .color(0x1A6B8A).iconSet(MaterialSet.DULL)
                .liquid(303)
                .register();

        MaterialRegistry.create("11_deoxycortisol")
                .display("11-Deoxycortisol")
                .color(0x4A8A3A).iconSet(MaterialSet.DULL)
                .liquid(303)
                .register();

        MaterialRegistry.create("cortisol")
                .display("Corticosteroid")
                .color(0xE8B86D).iconSet(MaterialSet.DULL)
                .liquid(303)
                .register();

        // ============================================================
        // SECOND GENERATION - COMPOUNDS OF COMPOUNDS
        // ============================================================

        MaterialRegistry.create("redstone")
                .display("Redstone")
                .color(0xC92828).iconSet(MaterialSet.SHINY)
                .dust()
                .component("1x silicon", "5x pyrite", "1x ruby", "3x mercury")
                .register();

        MaterialRegistry.create("glowstone")
                .display("Glowstone")
                .color(0xF5D66B).iconSet(MaterialSet.SHINY)
                .dust()
                .component("1x redstone", "1x gold")
                .register();

        MaterialRegistry.create("bncf")
                .display("Barium-Niobium-Calcium-Ferrite Perovskite")
                .color(0x3D2210).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2000)
                .flags(MaterialFlag.NO_HOT)
                .component("1x barium", "2x pyrochlore", "1x iron")
                .register();

        // ============================================================
        // THIRD GENERATION - COMPLEX MINERALS AND ROCKS
        // ============================================================

        MaterialRegistry.create("andesite")
                .display("Andesite")
                .color(0xBEBEBE).iconSet(MaterialSet.DULL)
                .dust()
                .component("4x asbestos", "1x niter")
                .register();

        MaterialRegistry.create("diorite")
                .display("Diorite")
                .color(0xC5C5C5).iconSet(MaterialSet.DULL)
                .dust()
                .component("5x albite", "3x hornblende", "2x biotite")
                .register();

        MaterialRegistry.create("granite")
                .display("Granite")
                .color(0xCFA18C).iconSet(MaterialSet.SHINY)
                .dust()
                .component("3x quartz", "4x orthoclase", "2x albite", "1x biotite")
                .register();

        MaterialRegistry.create("igneous_alloy")
                .display("Igneous Alloy")
                .color(0xA87950).iconSet(MaterialSet.DULL)
                .ingot()
                .flags(concat(EXTENDED, MaterialFlag.NO_HOT))
                .component("1x andesite", "1x diorite", "1x granite")
                .register();

        // ============================================================
        // ALLOYS
        // ============================================================

        MaterialRegistry.create("brass")
                .display("Brass")
                .color(0x97593C).iconSet(MaterialSet.SHINY)
                .ingot().molten(1200)
                .flags(BASIC).infusion()
                .component("1x copper", "1x zinc")
                .register();

        MaterialRegistry.create("bronze")
                .display("Bronze")
                .color(0xDB8956).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1300)
                .flags(BASIC)
                .component("3x copper", "1x tin")
                .register();

        MaterialRegistry.create("constantan")
                .display("Constantan")
                .color(0xE5CB68).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1500)
                .flags(BASIC)
                .component("1x copper", "1x nickel")
                .register();

        MaterialRegistry.create("electrum")
                .display("Electrum")
                .color(0xDDD472).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1300)
                .flags(BASIC)
                .component("1x gold", "1x silver")
                .register();

        MaterialRegistry.create("ferroboron")
                .display("Ferroboron")
                .color(0x6D6D6D).iconSet(MaterialSet.DULL)
                .ingot().molten(1800)
                .flags(BASIC)
                .component("1x iron", "1x boron")
                .register();

        MaterialRegistry.create("hard_carbon")
                .display("Hard Carbon")
                .color(0x247E73).iconSet(MaterialSet.DULL)
                .ingot().molten(4000)
                .flags(BASIC)
                .component("1x carbon", "1x diamond")
                .register();

        MaterialRegistry.create("invar")
                .display("Invar")
                .color(0xD6D8CF).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1700)
                .flags(BASIC)
                .component("1x nickel", "2x iron")
                .register();

        MaterialRegistry.create("netherite")
                .display("Netherite").element("Nr") // Ne is neon btw
                .color(0x595659).iconSet(MaterialSet.SHINY)
                .ingot().molten(2000)
                .flags(EXTENDED)
                .register();

        MaterialRegistry.create("stainless_steel")
                .display("Stainless Steel")
                .color(0xDFE4E4).iconSet(MaterialSet.SHINY)
                .ingot().molten(1700)
                .flags(ALL)
                .component("6x iron", "1x chromium", "1x manganese", "1x nickel")
                .register();

        MaterialRegistry.create("steel")
                .display("Steel")
                .color(0x626C78).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1800)
                .flags(ALL)
                .component("1x iron")
                .register();

        MaterialRegistry.create("tough_alloy")
                .display("Tough Alloy")
                .color(0x191323).iconSet(MaterialSet.DULL)
                .ingot().molten(2000)
                .flags(BASIC)
                .component("1x ferroboron", "1x lithium")
                .register();

        MaterialRegistry.create("extreme")
                .display("Extreme Alloy")
                .color(0x73293B).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2500)
                .flags(BASIC)
                .component("1x ferroboron", "1x lithium", "2x carbon")
                .register();

        MaterialRegistry.create("enderium")
                .display("Enderium")
                .color(0x0F6464).iconSet(MaterialSet.METALLIC)
                .ingot().molten(1500)
                .flags(EXTENDED)
                .component("3x lead", "1x silver", "4x ender_pearl")
                .register();

        MaterialRegistry.create("lumium")
                .display("Lumium")
                .color(0xFCFCD6).iconSet(MaterialSet.SHINY)
                .ingot().molten(1200)
                .flags(EXTENDED)
                .component("3x tin", "1x silver", "4x glowstone")
                .register();

        MaterialRegistry.create("osmic-brass")
                .display("Osmic-Brass")
                .color(0x846F6C).iconSet(MaterialSet.METALLIC)
                .ingot()
                .flags(BASIC).infusion()
                .component("1x brass", "1x osmium")
                .register();

        MaterialRegistry.create("refined_glowstone")
                .display("Refined Glowstone")
                .color(0xFCFAC8).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2650)
                .flags(concat(EXTENDED, MaterialFlag.NO_DUST))
                .component("1x glowstone", "1x diamond")
                .register();

        MaterialRegistry.create("refined_obsidian")
                .display("Refined Obsidian")
                .color(0x8067AA).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2650)
                .flags(EXTENDED)
                .component("1x obsidian", "1x diamond")
                .register();

        MaterialRegistry.create("signalum")
                .display("Signalum")
                .color(0xE99317).iconSet(MaterialSet.SHINY)
                .ingot().molten(1300)
                .flags(EXTENDED)
                .component("3x copper", "1x silver", "4x redstone")
                .register();

        MaterialRegistry.create("thermoconducting")
                .display("Thermoconducting")
                .color(0x717E5C).iconSet(MaterialSet.METALLIC)
                .ingot().molten(2800)
                .flags(BASIC)
                .component("1x extreme", "1x boron", "1x arsenic")
                .register();
    }
}