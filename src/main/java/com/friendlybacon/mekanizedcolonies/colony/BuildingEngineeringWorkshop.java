package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.IColony;
import com.minecolonies.core.colony.buildings.AbstractBuilding;
import net.minecraft.core.BlockPos;

public class BuildingEngineeringWorkshop extends AbstractBuilding {
    public BuildingEngineeringWorkshop(final IColony colony, final BlockPos pos) { super(colony, pos); }
    @Override public String getSchematicName() { return "engineering_workshop"; }
}