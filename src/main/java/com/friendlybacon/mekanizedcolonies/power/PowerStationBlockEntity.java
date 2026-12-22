package com.friendlybacon.mekanizedcolonies.power;

import com.friendlybacon.mekanizedcolonies.content.ModBlockEntities;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.energy.IEnergyStorage;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Persistent energy buffer for the colony power station.
 */
public final class PowerStationBlockEntity extends BlockEntity {
    public static final int CAPACITY = 4_000_000;
    public static final int TRANSFER_PER_TICK = 50_000;
    private static final String ENERGY_TAG = "energy";

    private final EnergyStorage energy = new EnergyStorage(
            CAPACITY,
            TRANSFER_PER_TICK,
            TRANSFER_PER_TICK
    ) {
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

    public PowerStationBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POWER_STATION.get(), pos, state);
    }

    public static void serverTick(
            Level level,
            BlockPos pos,
            BlockState state,
            PowerStationBlockEntity station
    ) {
        if (!level.isClientSide) {
            PowerNetwork.tick(station);
        }
    }

    public IEnergyStorage energyStorage() {
        return energy;
    }

    EnergyStorage mutableEnergyStorage() {
        return energy;
    }

    public boolean canOperate() {
        return level != null && MineColoniesBridge.isPowerUnlocked(level, worldPosition);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put(ENERGY_TAG, energy.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        Tag savedEnergy = tag.get(ENERGY_TAG);
        if (savedEnergy != null) {
            energy.deserializeNBT(registries, savedEnergy);
        }
    }
}
