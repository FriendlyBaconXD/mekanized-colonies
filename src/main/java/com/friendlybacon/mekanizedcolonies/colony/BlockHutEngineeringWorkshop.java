package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.blocks.AbstractBlockHut;
import com.minecolonies.api.colony.buildings.registry.BuildingEntry;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BlockHutEngineeringWorkshop extends AbstractBlockHut<BlockHutEngineeringWorkshop> {
    public BlockHutEngineeringWorkshop() { super(BlockBehaviour.Properties.of().strength(4.0F, 6.0F)); }
    @Override public String getHutName() { return "engineering_workshop"; }
    @Override public String getBlueprintName() { return "engineering_workshop"; }
    @Override public BuildingEntry getBuildingEntry() { return ModBuildings.ENGINEERING_WORKSHOP.get(); }
}