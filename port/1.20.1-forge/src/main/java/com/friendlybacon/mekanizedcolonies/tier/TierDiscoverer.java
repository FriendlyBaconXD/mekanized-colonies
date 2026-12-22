package com.friendlybacon.mekanizedcolonies.tier;

import net.minecraft.resources.ResourceLocation;

import java.util.Locale;
import java.util.Optional;

/**
 * Conservative registry-name discovery for Mekanism addon tiers.
 *
 * <p>Addon mods are not forced to depend on this project. Known markers give
 * useful automatic behavior, while unknown addon namespaces are surfaced as a
 * locked tier so a server owner can map them through configuration.</p>
 */
public final class TierDiscoverer {
    private TierDiscoverer() {
    }

    public static boolean isMekanismAddon(ResourceLocation id) {
        String namespace = id.getNamespace().toLowerCase(Locale.ROOT);
        String path = id.getPath().toLowerCase(Locale.ROOT);
        return !namespace.equals("mekanism")
                && (namespace.contains("mekanism") || path.contains("mekanism"));
    }

    public static Optional<Marker> marker(ResourceLocation id) {
        if (!isMekanismAddon(id)) {
            return Optional.empty();
        }

        String text = (id.getNamespace() + ":" + id.getPath()).toLowerCase(Locale.ROOT);
        if (containsAny(text, "singularity", "infinite")) {
            return Optional.of(new Marker("transcendent", 8, "transcendent_engineering"));
        }
        if (containsAny(text, "absolute", "supreme", "quantum")) {
            return Optional.of(new Marker("evolved", 7, "evolved_engineering"));
        }
        if (containsAny(text, "evolution", "evolved", "superior", "advanced_plus")) {
            return Optional.of(new Marker("evolution", 5, "evolutionary_engineering"));
        }
        return Optional.empty();
    }

    private static boolean containsAny(String text, String... markers) {
        for (String marker : markers) {
            if (text.contains(marker)) {
                return true;
            }
        }
        return false;
    }

    public record Marker(String id, int rank, String researchKey) {
    }
}
