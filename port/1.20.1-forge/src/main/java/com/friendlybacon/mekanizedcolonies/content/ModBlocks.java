package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutMetallurgyWorks;
import com.friendlybacon.mekanizedcolonies.colony.BlockHutPowerStation;
import com.friendlybacon.mekanizedcolonies.power.PowerStationBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<net.minecraft.world.level.block.Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MekanizedColonies.MOD_ID);

    public static final RegistryObject<PowerStationBlock> POWER_STATION = BLOCKS.register(
            "power_station",
            () -> new PowerStationBlock(
                    BlockBehaviour.Properties.of()
                            .strength(4.0F, 6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.METAL)
            )
    );

    public static final RegistryObject<BlockHutPowerStation> POWER_STATION_HUT = BLOCKS.register(
            "blockhutpowerstation",
            BlockHutPowerStation::new
    );

    public static final RegistryObject<BlockHutMetallurgyWorks> METALLURGY_WORKS_HUT = BLOCKS.register(
            "blockhutmetallurgyworks",
            BlockHutMetallurgyWorks::new
    );

    private ModBlocks() {
    }
}