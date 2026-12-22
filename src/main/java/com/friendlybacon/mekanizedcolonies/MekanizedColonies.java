package com.friendlybacon.mekanizedcolonies;

import com.friendlybacon.mekanizedcolonies.config.MekanizedColoniesConfig;
import com.friendlybacon.mekanizedcolonies.tier.TierCatalog;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

/**
 * Main entry point for Mekanized Colonies.
 *
 * <p>The first milestone is deliberately small: establish a stable integration
 * boundary, discover Mekanism tiers, and expose a research plan before adding
 * citizen jobs or building schematics.</p>
 */
@Mod(MekanizedColonies.MOD_ID)
public final class MekanizedColonies {
    public static final String MOD_ID = "mekanizedcolonies";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final TierCatalog TIER_CATALOG = new TierCatalog();

    public MekanizedColonies(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modContainer.registerConfig(
                net.neoforged.fml.config.ModConfig.Type.COMMON,
                MekanizedColoniesConfig.SPEC
        );
        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            TIER_CATALOG.discover();
            LOGGER.info(
                    "Mekanized Colonies discovered {} tier definitions; Mekanism loaded: {}, MineColonies loaded: {}",
                    TIER_CATALOG.size(),
                    ModList.get().isLoaded("mekanism"),
                    ModList.get().isLoaded("minecolonies")
            );
        });
    }
}
