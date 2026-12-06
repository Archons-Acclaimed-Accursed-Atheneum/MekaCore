package org.aaaa.mekacore.material;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class MaterialRegistry {

    private static final Map<String, Material> REGISTRY = new LinkedHashMap<>();
    private static boolean frozen = false;

    public static void register(Material material) {
        if (frozen) {
            throw new IllegalStateException(
                    "[MekaCore] Cannot register material '" + material.getId() +
                            "': registry is frozen"
            );
        }
        if (REGISTRY.containsKey(material.getId())) {
            throw new IllegalStateException(
                    "[MekaCore] Duplicate material ID: '" + material.getId() + "'"
            );
        }
        REGISTRY.put(material.getId(), material);
    }

    public static MaterialBuilder create(String id) {
        return new MaterialBuilder(id);
    }

    public static Material get(String id) {
        return REGISTRY.get(id);
    }

    public static Collection<Material> getMaterials() {
        return Collections.unmodifiableCollection(REGISTRY.values());
    }

    public static boolean contains(String id) {
        return REGISTRY.containsKey(id);
    }

    public static void freeze() {
        frozen = true;
    }

    public static int size() {
        return REGISTRY.size();
    }
}