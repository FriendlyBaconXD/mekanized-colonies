package com.friendlybacon.mekanizedcolonies.power;

import com.friendlybacon.mekanizedcolonies.content.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PowerStationBlockEntity extends BlockEntity {
    public static final int CAPACITY = 4_000_000;
    public static final int TRANSFER_PER_TICK = 50_000;
    private static final String ENERGY_TAG = "energy";

    private final EnergyStorage energy = new EnergyStorage(CAPACITY, TRANSFER_PER_TICK, TRANSFER_PER_TICK) {
        @Override
        public int receiveEnergy(int maxReceive, boolean simulate) {
            int received = super.receiveEnergy(maxReceive, simulate);
            if (!simulate && received > 0) {
                PowerStationBlockEntity.this.setChanged();
            }
            return received;
        }

        @Override
        public int extractEnergy(int maxExtract, boolean simulate) {
            int extracted = super.extractEnergy(maxExtract, simulate);
            if (!simulate && extracted > 0) {
                PowerStationBlockEntity.this.setChanged();
            }
            return extracted;
        }
    };

    private LazyOptional<IEnergyStorage> energyOptional = LazyOptional.of(() -> energy);

    public PowerStationBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POWER_STATION.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, PowerStationBlockEntity station) {
        PowerNetwork.tick(station);
    }

    public boolean canOperate() {
        return level != null && MineColoniesBridge.isPowerUnlocked(level, worldPosition);
    }

    public EnergyStorage energyStorage() {
        return energy;
    }

    @Override
    public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ENERGY) {
            return energyOptional.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        energyOptional.invalidate();
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        energyOptional = LazyOptional.of(() -> energy);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put(ENERGY_TAG, energy.serializeNBT());
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains(ENERGY_TAG)) {
            energy.deserializeNBT(tag.get(ENERGY_TAG));
        }
    }
}