package com.friendlybacon.mekanizedcolonies.config;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

/**
 * Server-owner controls for progression and unknown Mekanism addon tiers.
 */
public final class MekanizedColoniesConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue STRICT_PLAYER_PROGRESSION = BUILDER
            .comment(
                    "When true, Mekanized Colonies also blocks player-facing integration " +
                    "for tiers that have not been unlocked by research. When false, only " +
                    "citizens, colony buildings, and colony-owned equipment are gated."
            )
            .define("strictPlayerProgression", false);

    public static final ModConfigSpec.BooleanValue LOCK_UNKNOWN_ADDON_TIERS = BUILDER
            .comment(
                    "Unknown tiers exposed by Mekanism addon mods fail closed and require " +
                    "the externalAddonTiers research node."
            )
            .define("lockUnknownAddonTiers", true);

    public static final ModConfigSpec.ConfigValue<List<? extends String>> TIER_OVERRIDES = BUILDER
            .comment(
                    "Optional tier overrides in the form namespace=research_key. " +
                    "Example: mekanism_evolution=transcendent_engineering"
            )
            .defineListAllowEmpty("tierOverrides", List.of(), value -> value instanceof String);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private MekanizedColoniesConfig() {
    }
}
