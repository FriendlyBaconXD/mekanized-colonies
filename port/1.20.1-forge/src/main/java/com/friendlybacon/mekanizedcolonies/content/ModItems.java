package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MekanizedColonies.MOD_ID);

    public static final RegistryObject<BlockItem> POWER_STATION =
            ITEMS.register("power_station", () -> new BlockItem(ModBlocks.POWER_STATION.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> POWER_STATION_HUT =
            ITEMS.register("blockhutpowerstation", () -> new BlockItem(ModBlocks.POWER_STATION_HUT.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> METALLURGY_WORKS_HUT =
            ITEMS.register("blockhutmetallurgyworks", () -> new BlockItem(ModBlocks.METALLURGY_WORKS_HUT.get(), new Item.Properties()));

    private ModItems() {
    }
}