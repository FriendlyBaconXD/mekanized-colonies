package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.blocks.AbstractBlockHut;
import com.minecolonies.api.colony.buildings.registry.BuildingEntry;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.NotNull;

/**
 * Hut block for the Mekanized power station.
 */
public class BlockHutPowerStation extends AbstractBlockHut<BlockHutPowerStation> {
    public BlockHutPowerStation() {
        super(BlockBehaviour.Properties.of().strength(4.0F, 6.0F));
    }

    @Override
    public String getHutName() {
        return "power_station";
    }

    @Override
    public String getBlueprintName() {
        return "power_station";
    }

    @Override
    public BuildingEntry getBuildingEntry() {
        return ModBuildings.POWER_STATION.get();
    }
}
