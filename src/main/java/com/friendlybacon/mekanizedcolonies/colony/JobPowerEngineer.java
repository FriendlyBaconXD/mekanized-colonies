package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.ICitizenData;
import com.minecolonies.core.colony.jobs.AbstractJob;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * Job for the power station worker.
 */
public class JobPowerEngineer extends AbstractJob<EntityAIPowerEngineer, JobPowerEngineer> {
    public JobPowerEngineer(final ICitizenData entity) {
        super(entity);
    }

    @Override
    public ResourceLocation getModel() {
        return ResourceLocation.fromNamespaceAndPath("mekanizedcolonies", "textures/entity/citizen/powerengineer.png");
    }

    @NotNull
    @Override
    public EntityAIPowerEngineer generateAI() {
        return new EntityAIPowerEngineer(this);
    }
}
