package com.friendlybacon.mekanizedcolonies.colony;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.friendlybacon.mekanizedcolonies.content.ModBlocks;
import com.minecolonies.api.colony.buildings.registry.BuildingEntry;
import com.minecolonies.api.entity.citizen.Skill;
import com.minecolonies.apiimp.CommonMinecoloniesAPIImpl;
import com.minecolonies.core.colony.buildings.modules.WorkerBuildingModule;
import com.minecolonies.core.colony.buildings.moduleviews.WorkerBuildingModuleView;
import com.minecolonies.core.colony.buildings.views.EmptyView;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBuildings {
    public static final DeferredRegister<BuildingEntry> BUILDINGS =
            DeferredRegister.create(CommonMinecoloniesAPIImpl.BUILDINGS, MekanizedColonies.MOD_ID);

    public static final BuildingEntry.ModuleProducer<WorkerBuildingModule, WorkerBuildingModuleView> POWER_ENGINEER_WORK =
            new BuildingEntry.ModuleProducer<>(
                    "power_engineer_work",
                    () -> new WorkerBuildingModule(ModJobs.POWER_ENGINEER.get(), Skill.Knowledge, Skill.Intelligence, false, b -> 1),
                    () -> WorkerBuildingModuleView::new
            );

    public static final BuildingEntry.ModuleProducer<WorkerBuildingModule, WorkerBuildingModuleView> METALLURGIST_WORK =
            new BuildingEntry.ModuleProducer<>(
                    "metallurgist_work",
                    () -> new WorkerBuildingModule(ModJobs.METALLURGIST.get(), Skill.Strength, Skill.Focus, false, b -> 1),
                    () -> WorkerBuildingModuleView::new
            );

    public static final DeferredHolder<BuildingEntry, BuildingEntry> POWER_STATION =
            BUILDINGS.register("power_station", () -> new BuildingEntry.Builder()
                    .setBuildingBlock(ModBlocks.POWER_STATION_HUT.get())
                    .setBuildingProducer(BuildingPowerStation::new)
                    .setBuildingViewProducer(() -> EmptyView::new)
                    .setRegistryName(ResourceLocation.fromNamespaceAndPath(MekanizedColonies.MOD_ID, "power_station"))
                    .addBuildingModuleProducer(POWER_ENGINEER_WORK)
                    .createBuildingEntry());

    public static final DeferredHolder<BuildingEntry, BuildingEntry> METALLURGY_WORKS =
            BUILDINGS.register("metallurgy_works", () -> new BuildingEntry.Builder()
                    .setBuildingBlock(ModBlocks.METALLURGY_WORKS_HUT.get())
                    .setBuildingProducer(BuildingMetallurgyWorks::new)
                    .setBuildingViewProducer(() -> EmptyView::new)
                    .setRegistryName(ResourceLocation.fromNamespaceAndPath(MekanizedColonies.MOD_ID, "metallurgy_works"))
                    .addBuildingModuleProducer(METALLURGIST_WORK)
                    .createBuildingEntry());

    private ModBuildings() {
    }
}
