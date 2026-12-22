package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.blocks.AbstractBlockHut;
import com.minecolonies.api.colony.buildings.registry.BuildingEntry;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BlockHutUtilitySubstation extends AbstractBlockHut<BlockHutUtilitySubstation> {
    public BlockHutUtilitySubstation() { super(BlockBehaviour.Properties.of().strength(4.0F, 6.0F)); }
    @Override public String getHutName() { return "utility_substation"; }
    @Override public String getBlueprintName() { return "utility_substation"; }
    @Override public BuildingEntry getBuildingEntry() { return ModBuildings.UTILITY_SUBSTATION.get(); }
}