package com.friendlybacon.mekanizedcolonies.tier;

/**
 * A progression tier used by the colony research adapter.
 *
 * @param id             stable internal tier identifier
 * @param rank           ordered strength, where larger values are stronger
 * @param researchKey    MineColonies research node to unlock the tier
 * @param source         registry namespace or provider that supplied it
 * @param external       whether the tier came from an addon rather than base Mekanism
 * @param mapped         whether the addon tier was confidently identified
 */
public record TierDefinition(
        String id,
        int rank,
        String researchKey,
        String source,
        boolean external,
        boolean mapped
) {
}
