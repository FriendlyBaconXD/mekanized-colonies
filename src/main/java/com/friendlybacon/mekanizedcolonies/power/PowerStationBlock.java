package com.friendlybacon.mekanizedcolonies.power;

import com.friendlybacon.mekanizedcolonies.content.ModBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * The first colony-power building component.
 *
 * <p>The station is intentionally a normal block with a normal energy
 * capability. That makes it safe for MineColonies builders and Colony
 * Autopilot to place, while real Mekanism machines can connect to it without a
 * bespoke machine implementation.</p>
 */
public final class PowerStationBlock extends BaseEntityBlock {
    public static final MapCodec<PowerStationBlock> CODEC = simpleCodec(PowerStationBlock::new);

    public PowerStationBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PowerStationBlockEntity(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState state,
            BlockEntityType<T> type
    ) {
        return level.isClientSide
                ? null
                : createTickerHelper(
                        type,
                        ModBlockEntities.POWER_STATION.get(),
                        PowerStationBlockEntity::serverTick
                );
    }
}
