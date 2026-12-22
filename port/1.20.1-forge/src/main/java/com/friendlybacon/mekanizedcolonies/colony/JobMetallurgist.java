package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.ICitizenData;
import com.minecolonies.core.colony.jobs.AbstractJob;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobMetallurgist extends AbstractJob<EntityAIMetallurgist, JobMetallurgist> {
    public JobMetallurgist(final ICitizenData entity) {
        super(entity);
    }

    @Override
    public ResourceLocation getModel() {
        return new ResourceLocation("mekanizedcolonies", "textures/entity/citizen/metallurgist.png");
    }

    @NotNull
    @Override
    public EntityAIMetallurgist generateAI() {
        return new EntityAIMetallurgist(this);
    }
}
