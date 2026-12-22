package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.entity.ai.statemachine.AITarget;
import com.minecolonies.api.entity.ai.statemachine.states.IAIState;
import com.minecolonies.core.entity.ai.workers.AbstractAISkeleton;
import org.jetbrains.annotations.NotNull;

import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.IDLE;
import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.START_WORKING;

/**
 * Minimal AI for the metallurgy works worker.
 *
 * <p>Represents a citizen assigned to operate Mekanism ore-processing machines.
 * Machine I/O is handled by real Mekanism blocks placed in the building; this AI
 * keeps the role staffed and ready for deeper machine-operation logic.</p>
 */
public class EntityAIMetallurgist extends AbstractAISkeleton<JobMetallurgist> {
    public EntityAIMetallurgist(@NotNull final JobMetallurgist job) {
        super(job);
        super.registerTarget(new AITarget<IAIState>(IDLE, START_WORKING, 100));
        super.registerTarget(new AITarget<IAIState>(START_WORKING, this::tendMetallurgy, 100));
        worker.setCanPickUpLoot(true);
    }

    private IAIState tendMetallurgy() {
        if (job.getWorkBuilding() == null) {
            return IDLE;
        }
        worker.getCitizenExperienceHandler().addExperience(0.05);
        return IDLE;
    }
}
