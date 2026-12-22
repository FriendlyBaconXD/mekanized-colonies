package com.friendlybacon.mekanizedcolonies.colony;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.minecolonies.api.colony.jobs.registry.JobEntry;
import com.minecolonies.apiimp.CommonMinecoloniesAPIImpl;
import com.minecolonies.core.colony.jobs.views.DefaultJobView;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public final class ModJobs {
    public static final DeferredRegister<JobEntry> JOBS =
            DeferredRegister.create(CommonMinecoloniesAPIImpl.JOBS, MekanizedColonies.MOD_ID);

    public static final RegistryObject<JobEntry, JobEntry> POWER_ENGINEER =
            JOBS.register("power_engineer", () -> new JobEntry.Builder()
                    .setJobProducer(JobPowerEngineer::new)
                    .setJobViewProducer(() -> DefaultJobView::new)
                    .setRegistryName(new ResourceLocation(MekanizedColonies.MOD_ID, "power_engineer"))
                    .createJobEntry());

    public static final RegistryObject<JobEntry, JobEntry> METALLURGIST =
            JOBS.register("metallurgist", () -> new JobEntry.Builder()
                    .setJobProducer(JobMetallurgist::new)
                    .setJobViewProducer(() -> DefaultJobView::new)
                    .setRegistryName(new ResourceLocation(MekanizedColonies.MOD_ID, "metallurgist"))
                    .createJobEntry());

    private ModJobs() {
    }
}
