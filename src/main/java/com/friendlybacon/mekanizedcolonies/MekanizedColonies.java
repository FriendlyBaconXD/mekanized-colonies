package com.friendlybacon.mekanizedcolonies;

import com.friendlybacon.mekanizedcolonies.config.MekanizedColoniesConfig;
import com.friendlybacon.mekanizedcolonies.content.ModBlockEntities;
import com.friendlybacon.mekanizedcolonies.content.ModBlocks;
import com.friendlybacon.mekanizedcolonies.content.ModCreativeTabs;
import com.friendlybacon.mekanizedcolonies.content.ModItems;
import com.friendlybacon.mekanizedcolonies.colony.ModBuildings;
import com.friendlybacon.mekanizedcolonies.colony.ModJobs;
import com.friendlybacon.mekanizedcolonies.tier.TierCatalog;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

/**
 * Main entry point for Mekanized Colonies.
 *
 * <p>The first milestone establishes a stable integration boundary, discovers
 * Mekanism tiers, and provides a real energy bridge that can be placed by a
 * normal builder or an autopilot-compatible schematic.</p>
 */
@Mod(MekanizedColonies.MOD_ID)
public final class MekanizedColonies {
    public static final String MOD_ID = "mekanizedcolonies";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final TierCatalog TIER_CATALOG = new TierCatalog();

    public MekanizedColonies(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModJobs.JOBS.register(modEventBus);
        ModBuildings.BUILDINGS.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerCapabilities);
        modContainer.registerConfig(
                net.neoforged.fml.config.ModConfig.Type.COMMON,
                MekanizedColoniesConfig.SPEC
        );
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            TIER_CATALOG.discover();
            LOGGER.info(
                    "Mekanized Colonies discovered {} tier definitions; Mekanism loaded: {}, MineColonies loaded: {}, Colony Autopilot loaded: {}",
                    TIER_CATALOG.size(),
                    ModList.get().isLoaded("mekanism"),
                    ModList.get().isLoaded("minecolonies"),
                    ModList.get().isLoaded("colonyautopilot")
            );
        });
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.POWER_STATION.get(),
                (station, direction) -> station.canOperate() ? station.energyStorage() : null
        );
    }
}
