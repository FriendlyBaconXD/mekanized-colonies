package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.blocks.AbstractBlockHut;
import com.minecolonies.api.colony.buildings.registry.BuildingEntry;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BlockHutMetallurgyWorks extends AbstractBlockHut<BlockHutMetallurgyWorks> {
    public BlockHutMetallurgyWorks() {
        super(BlockBehaviour.Properties.of().strength(4.0F, 6.0F));
    }

    @Override
    public String getHutName() {
        return "metallurgy_works";
    }

    @Override
    public String getBlueprintName() {
        return "metallurgy_works";
    }

    @Override
    public BuildingEntry getBuildingEntry() {
        return ModBuildings.METALLURGY_WORKS.get();
    }
}
