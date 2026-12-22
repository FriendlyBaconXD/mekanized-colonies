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
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MekanizedColonies.MOD_ID)
public final class MekanizedColonies {
    public static final String MOD_ID = "mekanizedcolonies";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final TierCatalog TIER_CATALOG = new TierCatalog();

    public MekanizedColonies() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModJobs.JOBS.register(modEventBus);
        ModBuildings.BUILDINGS.register(modEventBus);
        modEventBus.addListener(this::commonSetup);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MekanizedColoniesConfig.SPEC);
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
}