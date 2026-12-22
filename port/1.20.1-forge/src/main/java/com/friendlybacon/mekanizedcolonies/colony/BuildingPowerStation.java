package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.IColony;
import com.minecolonies.core.colony.buildings.AbstractBuilding;
import net.minecraft.core.BlockPos;

/**
 * MineColonies building that represents a Mekanized colony power station.
 */
public class BuildingPowerStation extends AbstractBuilding {
    public BuildingPowerStation(final IColony colony, final BlockPos pos) {
        super(colony, pos);
    }

    @Override
    public String getSchematicName() {
        return "power_station";
    }
}
