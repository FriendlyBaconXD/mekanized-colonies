package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.IColony;
import com.minecolonies.core.colony.buildings.AbstractBuilding;
import net.minecraft.core.BlockPos;

public class BuildingMetallurgyWorks extends AbstractBuilding {
    public BuildingMetallurgyWorks(final IColony colony, final BlockPos pos) {
        super(colony, pos);
    }

    @Override
    public String getSchematicName() {
        return "metallurgy_works";
    }
}
