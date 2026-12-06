package org.aaaa.mekacore.material;

public enum MaterialSet {
    SHINY,
    METALLIC,
    DULL;

    public static MaterialSet fromString(String s) {
        return switch (s.toLowerCase()) {
            case "shiny"    -> SHINY;
            case "dull"     -> DULL;
            default         -> METALLIC;
        };
    }
}