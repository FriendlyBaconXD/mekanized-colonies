package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.colony.ICitizenData;
import com.minecolonies.core.colony.jobs.AbstractJob;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class JobEngineer extends AbstractJob<EntityAIEngineer, JobEngineer> {
    public JobEngineer(final ICitizenData entity) { super(entity); }
    @Override public ResourceLocation getModel() { return ResourceLocation.fromNamespaceAndPath("mekanizedcolonies", "textures/entity/citizen/engineer.png"); }
    @NotNull @Override public EntityAIEngineer generateAI() { return new EntityAIEngineer(this); }
}