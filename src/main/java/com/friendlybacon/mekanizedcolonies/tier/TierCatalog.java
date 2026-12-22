package com.friendlybacon.mekanizedcolonies.tier;

import com.friendlybacon.mekanizedcolonies.config.MekanizedColoniesConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Discovers the progression ladder from base Mekanism and loaded addon mods.
 *
 * <p>The catalog is intentionally independent of MineColonies internals. A
 * future MineColonies adapter can translate {@link #researchPlan()} into
 * actual research nodes without making the registry scanner depend on an
 * unstable implementation class.</p>
 */
public final class TierCatalog {
    private final Map<String, TierDefinition> definitions = new LinkedHashMap<>();

    public synchronized void discover() {
        definitions.clear();
        addBaseTiers();

        Map<String, ExternalDetection> external = new LinkedHashMap<>();
        inspectRegistry(BuiltInRegistries.ITEM.keySet(), external);
        inspectRegistry(BuiltInRegistries.BLOCK.keySet(), external);

        for (ExternalDetection detection : external.values()) {
            TierDiscoverer.Marker marker = detection.marker();
            String override = overrideFor(detection.namespace());
            String id = marker == null
                    ? "mapped_" + detection.namespace()
                    : marker.id() + "_" + detection.namespace();
            int rank = marker == null ? highestRank() + 1 : marker.rank();
            String research = override != null
                    ? override
                    : marker == null ? "external_addon_tiers" : marker.researchKey();
            definitions.putIfAbsent(
                    id,
                    new TierDefinition(
                            id,
                            rank,
                            research,
                            detection.namespace(),
                            true,
                            marker != null || override != null,
                            marker == null
                                    && override == null
                                    && MekanizedColoniesConfig.LOCK_UNKNOWN_ADDON_TIERS.get()
                    )
            );
        }
    }

    public synchronized int size() {
        return definitions.size();
    }

    public synchronized List<TierDefinition> all() {
        return definitions.values().stream()
                .sorted(Comparator.comparingInt(TierDefinition::rank).thenComparing(TierDefinition::id))
                .toList();
    }

    /**
     * Returns the ordered research nodes the MineColonies adapter should expose.
     */
    public synchronized List<String> researchPlan() {
        return all().stream()
                .map(TierDefinition::researchKey)
                .distinct()
                .toList();
    }

    private void addBaseTiers() {
        addBase("basic", 1, "power_foundations");
        addBase("advanced", 2, "industrial_workforce");
        addBase("elite", 3, "advanced_engineering");
        addBase("ultimate", 4, "high_energy_systems");
    }

    private void addBase(String id, int rank, String researchKey) {
        definitions.put(id, new TierDefinition(id, rank, researchKey, "mekanism", false, true, false));
    }

    private String overrideFor(String namespace) {
        for (String rawOverride : MekanizedColoniesConfig.TIER_OVERRIDES.get()) {
            String[] parts = rawOverride.split("=", 2);
            if (parts.length == 2
                    && parts[0].trim().equalsIgnoreCase(namespace)
                    && !parts[1].trim().isEmpty()) {
                return parts[1].trim().toLowerCase(Locale.ROOT);
            }
        }
        return null;
    }

    private void inspectRegistry(Iterable<ResourceLocation> ids, Map<String, ExternalDetection> external) {
        for (ResourceLocation id : ids) {
            if (!TierDiscoverer.isMekanismAddon(id)) {
                continue;
            }

            ExternalDetection detection = external.computeIfAbsent(
                    id.getNamespace(),
                    ExternalDetection::new
            );
            TierDiscoverer.marker(id).ifPresent(detection::consider);
        }
    }

    private int highestRank() {
        return definitions.values().stream()
                .mapToInt(TierDefinition::rank)
                .max()
                .orElse(4);
    }

    private static final class ExternalDetection {
        private final String namespace;
        private TierDiscoverer.Marker marker;

        private ExternalDetection(String namespace) {
            this.namespace = namespace;
        }

        private String namespace() {
            return namespace;
        }

        private TierDiscoverer.Marker marker() {
            return marker;
        }

        private void consider(TierDiscoverer.Marker candidate) {
            if (marker == null || candidate.rank() > marker.rank()) {
                marker = candidate;
            }
        }
    }
}
