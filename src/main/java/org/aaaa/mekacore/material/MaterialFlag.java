package org.aaaa.mekacore.material;

public enum MaterialFlag {
    INGOT,
    PLATE,
    ROD,
    LONG_ROD,
    DOUBLE_PLATE,
    DENSE_PLATE,
    WIRE,
    SPOOL,
    FOIL,
    BOLT,
    SCREW,
    GEAR,
    SMALL_GEAR,
    NUGGET,
    NANOSWARM,
    BLOCK,
    NO_HOT,
    NO_DUST;

    public static MaterialFlag fromString(String s) {
        return switch (s.toLowerCase()) {
            case "ingot"        -> INGOT;
            case "plate"        -> PLATE;
            case "rod"          -> ROD;
            case "longrod",
                 "long_rod"     -> LONG_ROD;
            case "doubleplate",
                 "double_plate" -> DOUBLE_PLATE;
            case "denseplate",
                 "dense_plate"  -> DENSE_PLATE;
            case "wire"         -> WIRE;
            case "spool"        -> SPOOL;
            case "foil"         -> FOIL;
            case "bolt"         -> BOLT;
            case "screw"        -> SCREW;
            case "gear"         -> GEAR;
            case "smallgear",
                 "small_gear"   -> SMALL_GEAR;
            case "nugget"       -> NUGGET;
            case "nanoswarm"    -> NANOSWARM;
            case "block"        -> BLOCK;
            case "nohot",
                 "no_hot"       -> NO_HOT;
            case "nodust",
                 "no_dust" -> NO_DUST;
            default -> throw new IllegalArgumentException(
                    "[MekaCore] Unknown material flag: '" + s + "'"
            );
        };
    }
}