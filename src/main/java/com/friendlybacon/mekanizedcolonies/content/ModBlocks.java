package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutEngineeringWorkshop;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutMetallurgyWorks;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutPowerStation;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutUtilitySubstation;
import com.friendlybacon.mekanizedcolonies.power.PowerStationBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MekanizedColonies.MOD_ID);

    public static final DeferredBlock<PowerStationBlock> POWER_STATION = BLOCKS.register("power_station",
            () -> new PowerStationBlock(BlockBehaviour.Properties.of().strength(4.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final DeferredBlock<BlockHutPowerStation> POWER_STATION_HUT = BLOCKS.register("blockhutpowerstation", BlockHutPowerStation::new);
    public static final DeferredBlock<BlockHutMetallurgyWorks> METALLURGY_WORKS_HUT = BLOCKS.register("blockhutmetallurgyworks", BlockHutMetallurgyWorks::new);
    public static final DeferredBlock<BlockHutEngineeringWorkshop> ENGINEERING_WORKSHOP_HUT = BLOCKS.register("blockhutengineeringworkshop", BlockHutEngineeringWorkshop::new);
    public static final DeferredBlock<BlockHutUtilitySubstation> UTILITY_SUBSTATION_HUT = BLOCKS.register("blockhututilitysubstation", BlockHutUtilitySubstation::new);

    private ModBlocks() {}
}