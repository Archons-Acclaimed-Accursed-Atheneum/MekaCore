package org.aaaa.mekacore.material;

import com.mojang.logging.LogUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.registry.MekaFluids;
import org.aaaa.mekacore.registry.MekaItems;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Port of kubejs/client_scripts/rainbowvomit.js
 * Call MaterialTooltips.register() once from mod init (the event only fires on the client anyway).
 * Composition/element and toxicity show on every material item.
 * The temperature line only shows on buckets (liquid_, molten_, solution_, gas_ ... _bucket).
 */
public final class MaterialTooltips {

    private MaterialTooltips() {}

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final String BUCKET_SUFFIX = "_bucket";
    private static final int MAX_DEPTH = 20;
    private static final Pattern ENTRY = Pattern.compile("^(\\d+)x\\s+(.+)$");
    private static final String SUBSCRIPT_DIGITS =
            "\u2080\u2081\u2082\u2083\u2084\u2085\u2086\u2087\u2088\u2089";


    /** item path (no namespace) -> material. Built lazily on the first tooltip, after registration is done. */
    private static Map<String, Material> itemIndex = null;

    /** cache key: item path for buckets (their temperature differs per fluid), material id otherwise */
    private static final Map<String, List<Component>> TOOLTIP_CACHE = new HashMap<>();

    public static void register() {
        NeoForge.EVENT_BUS.addListener(MaterialTooltips::onItemTooltip);
    }

    // ============================================================
    // EVENT
    // ============================================================

    private static void onItemTooltip(ItemTooltipEvent event) {
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem());
        if (!key.getNamespace().equals(Mekacore.MODID)) return;

        String path = key.getPath();

        Material mat = index().get(path);
        if (mat == null) return;

        event.getToolTip().addAll(tooltipFor(path, mat));
    }

    // ============================================================
    // ITEM ID -> MATERIAL INDEX
    // ============================================================

    private static Map<String, Material> index() {
        if (itemIndex == null) {
            // Everything MekaItems/MekaFluids registered (dust, ingot, plates, buckets, etc.)
            Map<String, Material> map = new HashMap<>(MekaItems.ITEM_MATERIALS);

            // Block items live in MekaBlocks, registered as <id>_block.
            // Matched by name, so an ID that matches no real item is harmless.
            for (Material mat : MaterialRegistry.getMaterials()) {
                if (mat.hasFlag(MaterialFlag.BLOCK)) {
                    map.putIfAbsent(mat.getId() + "_block", mat);
                }
            }

            itemIndex = map;
        }
        return itemIndex;
    }

    // ============================================================
    // TOOLTIP BUILDING
    // ============================================================

    private static List<Component> tooltipFor(String path, Material mat) {
        boolean bucket = path.endsWith(BUCKET_SUFFIX);
        String cacheKey = bucket ? path : mat.getId();
        return TOOLTIP_CACHE.computeIfAbsent(cacheKey, k -> buildTooltip(path, mat, bucket));
    }

    private static List<Component> buildTooltip(String path, Material mat, boolean bucket) {
        List<Component> tooltip = new ArrayList<>();

        Component composition = createComposition(mat);
        if (composition != null) tooltip.add(composition);

        if (bucket) {
            tooltip.add(createTemperatureTooltip(bucketTemperature(path, mat)));
        }

        Component toxicity = createToxicityTooltip(mat);
        if (toxicity != null) tooltip.add(toxicity);

        return tooltip;
    }

    /** The bucket's own fluid temperature (a solution bucket is room temp even if the metal melts at 596). */
    private static int bucketTemperature(String path, Material mat) {
        String fluidName = path.substring(0, path.length() - BUCKET_SUFFIX.length());
        MekaFluids.FluidEntry entry = MekaFluids.FLUID_ENTRIES.get(fluidName);
        return entry != null ? entry.temperature() : mat.getTemperature();
    }

    private static Component createComposition(Material mat) {
        if (mat.getElement() != null) {
            return Component.literal("Element: ").withStyle(ChatFormatting.DARK_GRAY)
                    .append(colored(mat.getElement(), mat.getColor()));
        }

        MutableComponent formula = formatComposition(mat, 0);
        if (formula == null) return null;

        return Component.literal("").withStyle(ChatFormatting.YELLOW).append(formula);
    }

    private static MutableComponent formatComposition(Material mat, int depth) {
        String[] composition = mat.getComposition();
        if (composition == null || composition.length == 0 || depth > MAX_DEPTH) return null;

        MutableComponent result = Component.literal("");

        for (String entry : composition) {
            Matcher m = ENTRY.matcher(entry.trim());
            if (!m.matches()) {
                LOGGER.error("[MekaCore Composition] {}: bad entry '{}', expected 'Nx id'", mat.getId(), entry);
                continue;
            }

            int amount = Integer.parseInt(m.group(1));
            String refId = m.group(2);

            Material part = MaterialRegistry.get(refId);
            if (part == null) {
                LOGGER.error("[MekaCore Composition] {}: invalid reference {}", mat.getId(), refId);
                continue;
            }

            if (part.getElement() != null) {
                result.append(colored(part.getElement(), part.getColor()));
            } else {
                MutableComponent nested = formatComposition(part, depth + 1);
                if (nested == null) continue;

                result.append(white("(")).append(nested).append(white(")"));
            }

            if (amount != 1) {
                result.append(white(subscript(amount)));
            }
        }

        return result;
    }

    private static Component createTemperatureTooltip(int rawTemp) {
        int temp = rawTemp <= 0 ? 303 : rawTemp;
        String base = "Temperature: " + temp + " K";

        if (temp < 100) {
            return Component.literal(base + " (Cryogenic)").withStyle(ChatFormatting.DARK_AQUA);
        } else if (temp < 223) {
            return Component.literal(base + " (Cold)").withStyle(ChatFormatting.AQUA);
        } else if (temp <= 1200) {
            return Component.literal(base).withStyle(ChatFormatting.DARK_GRAY);
        } else if (temp <= 1800) {
            return Component.literal(base + " (Molten)").withStyle(ChatFormatting.RED);
        } else {
            return Component.literal(base + " (Plasma)").withStyle(ChatFormatting.GOLD);
        }
    }

    private static Component createToxicityTooltip(Material mat) {
        String type = mat.getToxicity();
        if (type == null) return null;

        String message = switch (type) {
            case "respiratory" -> "Toxic: Permanent Poison after 10 seconds";
            case "systemic"    -> "Toxic: Escalating Poison after 40 seconds (every 30 seconds)";
            case "nausea"      -> "Toxic: Causes immediate Nausea";
            case "neuro"       -> "Toxic: Wither after 40 seconds; additional effects after 180 and 420 seconds";
            case "neutronium"  -> "Toxic: Weakness, Slowness and Wither after 90 seconds";
            default            -> null;
        };
        if (message == null) return null;

        return Component.literal(message).withStyle(ChatFormatting.RED);
    }

    // ============================================================
    // TEXT HELPERS
    // ============================================================

    private static MutableComponent colored(String text, int rgb) {
        return Component.literal(text).withStyle(style -> style.withColor(rgb));
    }

    private static MutableComponent white(String text) {
        return Component.literal(text).withStyle(ChatFormatting.WHITE);
    }

    private static String subscript(int amount) {
        StringBuilder sb = new StringBuilder();
        for (char c : String.valueOf(amount).toCharArray()) {
            sb.append(c >= '0' && c <= '9' ? SUBSCRIPT_DIGITS.charAt(c - '0') : c);
        }
        return sb.toString();
    }
}