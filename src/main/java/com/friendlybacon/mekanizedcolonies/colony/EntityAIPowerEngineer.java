package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.entity.ai.statemachine.AITarget;
import com.minecolonies.api.entity.ai.statemachine.states.IAIState;
import com.minecolonies.core.entity.ai.workers.AbstractAISkeleton;
import org.jetbrains.annotations.NotNull;

import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.IDLE;
import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.START_WORKING;

/**
 * Minimal AI for the power station worker.
 *
 * <p>The worker keeps the power station staffed and periodically validates the
 * building. Energy transfer itself is handled by the Power Station block entity,
 * so this AI focuses on making the role real and extensible.</p>
 */
public class EntityAIPowerEngineer extends AbstractAISkeleton<JobPowerEngineer> {
    public EntityAIPowerEngineer(@NotNull final JobPowerEngineer job) {
        super(job);
        super.registerTarget(new AITarget<IAIState>(IDLE, START_WORKING, 100));
        super.registerTarget(new AITarget<IAIState>(START_WORKING, this::checkPowerStation, 100));
        worker.setCanPickUpLoot(true);
    }

    private IAIState checkPowerStation() {
        if (job.getWorkBuilding() == null) {
            return IDLE;
        }

        // Lightweight "tending" tick: confirms assignment and gives small progression.
        worker.getCitizenExperienceHandler().addExperience(0.05);
        return IDLE;
    }
}
