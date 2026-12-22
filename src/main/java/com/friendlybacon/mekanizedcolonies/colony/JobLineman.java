package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.ICitizenData;
import com.minecolonies.core.colony.jobs.AbstractJob;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobLineman extends AbstractJob<EntityAILineman, JobLineman> {
    public JobLineman(final ICitizenData entity) { super(entity); }
    @Override public ResourceLocation getModel() { return ResourceLocation.fromNamespaceAndPath("mekanizedcolonies", "textures/entity/citizen/lineman.png"); }
    @NotNull @Override public EntityAILineman generateAI() { return new EntityAILineman(this); }
}