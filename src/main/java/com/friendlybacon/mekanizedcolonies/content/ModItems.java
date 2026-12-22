package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MekanizedColonies.MOD_ID);

    public static final DeferredItem<BlockItem> POWER_STATION = ITEMS.registerSimpleBlockItem(ModBlocks.POWER_STATION);
    public static final DeferredItem<BlockItem> POWER_STATION_HUT = ITEMS.registerSimpleBlockItem(ModBlocks.POWER_STATION_HUT);
    public static final DeferredItem<BlockItem> METALLURGY_WORKS_HUT = ITEMS.registerSimpleBlockItem(ModBlocks.METALLURGY_WORKS_HUT);
    public static final DeferredItem<BlockItem> ENGINEERING_WORKSHOP_HUT = ITEMS.registerSimpleBlockItem(ModBlocks.ENGINEERING_WORKSHOP_HUT);
    public static final DeferredItem<BlockItem> UTILITY_SUBSTATION_HUT = ITEMS.registerSimpleBlockItem(ModBlocks.UTILITY_SUBSTATION_HUT);

    private ModItems() {}
}