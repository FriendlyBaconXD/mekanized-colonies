package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.world.item.BlockItem;

/**
 * Items owned by Mekanized Colonies.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MekanizedColonies.MOD_ID);

    public static final DeferredItem<BlockItem> POWER_STATION =
            ITEMS.registerSimpleBlockItem(ModBlocks.POWER_STATION);

    public static final DeferredItem<BlockItem> POWER_STATION_HUT =
            ITEMS.registerSimpleBlockItem(ModBlocks.POWER_STATION_HUT);

    public static final DeferredItem<BlockItem> METALLURGY_WORKS_HUT =
            ITEMS.registerSimpleBlockItem(ModBlocks.METALLURGY_WORKS_HUT);

    private ModItems() {
    }
}
