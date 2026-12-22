package com.friendlybacon.mekanizedcolonies.power;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

/**
 * Small, deterministic bridge between the station buffer and real energy
 * capabilities exposed by Mekanism machines, generators, cubes, and cables.
 */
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

            IEnergyStorage capability = level.getCapability(
                    Capabilities.EnergyStorage.BLOCK,
                    neighborPos,
                    direction.getOpposite()
            );
            if (capability == null) {
                continue;
            }

            Neighbor neighbor = new Neighbor(neighborPos, capability);
            if (capability.canExtract() && capability.getEnergyStored() > 0) {
                sources.add(neighbor);
            }
            if (capability.canReceive()) {
                targets.add(neighbor);
            }
        }

        pullIntoStation(station, sources);
        pushFromStation(station, targets, sources);
    }

    private static void pullIntoStation(
            PowerStationBlockEntity station,
            List<Neighbor> sources
    ) {
        int room = station.mutableEnergyStorage().getMaxEnergyStored()
                - station.mutableEnergyStorage().getEnergyStored();
        if (room <= 0) {
            return;
        }

        for (Neighbor source : sources) {
            if (room <= 0) {
                return;
            }

            int request = Math.min(
                    Math.min(room, PowerStationBlockEntity.TRANSFER_PER_TICK),
                    source.energy().getEnergyStored()
            );
            int accepted = station.mutableEnergyStorage().receiveEnergy(request, true);
            if (accepted <= 0) {
                continue;
            }

            int extracted = source.energy().extractEnergy(accepted, false);
            if (extracted > 0) {
                int stored = station.mutableEnergyStorage().receiveEnergy(extracted, false);
                if (stored < extracted) {
                    source.energy().receiveEnergy(extracted - stored, false);
                }
                room -= stored;
            }
        }
    }

    private static void pushFromStation(
            PowerStationBlockEntity station,
            List<Neighbor> targets,
            List<Neighbor> sources
    ) {
        for (Neighbor target : targets) {
            if (isSource(target, sources)) {
                continue;
            }

            int available = station.mutableEnergyStorage().getEnergyStored();
            if (available <= 0) {
                return;
            }

            int offer = Math.min(available, PowerStationBlockEntity.TRANSFER_PER_TICK);
            int accepted = target.energy().receiveEnergy(offer, true);
            if (accepted <= 0) {
                continue;
            }

            int extracted = station.mutableEnergyStorage().extractEnergy(accepted, false);
            if (extracted > 0) {
                int received = target.energy().receiveEnergy(extracted, false);
                if (received < extracted) {
                    station.mutableEnergyStorage().receiveEnergy(extracted - received, false);
                }
            }
        }
    }

    private static boolean isSource(Neighbor target, List<Neighbor> sources) {
        return sources.stream().anyMatch(source -> source.pos().equals(target.pos()));
    }

    private record Neighbor(BlockPos pos, IEnergyStorage energy) {
    }
}
