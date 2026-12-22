package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.entity.ai.statemachine.AITarget;
import com.minecolonies.api.entity.ai.statemachine.states.IAIState;
import com.minecolonies.core.entity.ai.workers.AbstractAISkeleton;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import org.jetbrains.annotations.NotNull;

import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.IDLE;
import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.START_WORKING;

public class EntityAIEngineer extends AbstractAISkeleton<JobEngineer> {
    public EntityAIEngineer(@NotNull final JobEngineer job) {
        super(job);
        super.registerTarget(new AITarget<IAIState>(IDLE, START_WORKING, 100));
        super.registerTarget(new AITarget<IAIState>(START_WORKING, this::tendWorkshop, 100));
        worker.setCanPickUpLoot(true);
    }

    private IAIState tendWorkshop() {
        if (job.getWorkBuilding() == null) return IDLE;
        Level level = worker.level();
        BlockPos hut = job.getWorkBuilding().getPosition();
        for (BlockPos pos : BlockPos.betweenClosed(hut.offset(-4, -1, -4), hut.offset(4, 2, 4))) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be != null && level.getCapability(Capabilities.EnergyStorage.BLOCK, pos, null) != null) {
                worker.getCitizenExperienceHandler().addExperience(0.02);
                break;
            }
        }
        return IDLE;
    }
}