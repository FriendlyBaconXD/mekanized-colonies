package com.friendlybacon.mekanizedcolonies.power;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.energy.IEnergyStorage;

import java.util.ArrayList;
import java.util.List;

final class PowerNetwork {
    private static final Direction[] DIRECTIONS = Direction.values();

    private PowerNetwork() {
    }

    static void tick(PowerStationBlockEntity station) {
        if (!station.canOperate()) {
            return;
        }

        Level level = station.getLevel();
        if (level == null) {
            return;
        }

        BlockPos stationPos = station.getBlockPos();
        List<Neighbor> sources = new ArrayList<>();
        List<Neighbor> targets = new ArrayList<>();

        for (Direction direction : DIRECTIONS) {
            BlockPos neighborPos = stationPos.relative(direction);
            if (!level.hasChunkAt(neighborPos)) {
                continue;
            }

            BlockEntity be = level.getBlockEntity(neighborPos);
            if (be == null) {
                continue;
            }
            IEnergyStorage capability = be.getCapability(ForgeCapabilities.ENERGY, direction.getOpposite()).orElse(null);
            if (capability == null || capability == station.energyStorage()) {
                continue;
            }

            Neighbor neighbor = new Neighbor(capability);
            if (capability.canExtract()) {
                sources.add(neighbor);
            }
            if (capability.canReceive()) {
                targets.add(neighbor);
            }
        }

        pullIntoStation(station, sources);
        pushFromStation(station, targets);
    }

    private static void pullIntoStation(PowerStationBlockEntity station, List<Neighbor> sources) {
        int needed = station.energyStorage().getMaxEnergyStored() - station.energyStorage().getEnergyStored();
        if (needed <= 0) {
            return;
        }

        for (Neighbor source : sources) {
            int room = station.energyStorage().getMaxEnergyStored() - station.energyStorage().getEnergyStored();
            if (room <= 0) {
                return;
            }

            int simulated = source.storage.extractEnergy(Math.min(PowerStationBlockEntity.TRANSFER_PER_TICK, room), true);
            if (simulated <= 0) {
                continue;
            }

            int accepted = station.energyStorage().receiveEnergy(simulated, false);
            if (accepted > 0) {
                source.storage.extractEnergy(accepted, false);
            }
        }
    }

    private static void pushFromStation(PowerStationBlockEntity station, List<Neighbor> targets) {
        int available = station.energyStorage().getEnergyStored();
        if (available <= 0) {
            return;
        }

        for (Neighbor target : targets) {
            int stored = station.energyStorage().getEnergyStored();
            if (stored <= 0) {
                return;
            }

            int simulated = target.storage.receiveEnergy(Math.min(PowerStationBlockEntity.TRANSFER_PER_TICK, stored), true);
            if (simulated <= 0) {
                continue;
            }

            int extracted = station.energyStorage().extractEnergy(simulated, false);
            if (extracted > 0) {
                target.storage.receiveEnergy(extracted, false);
            }
        }
    }

    private record Neighbor(IEnergyStorage storage) {
    }
}