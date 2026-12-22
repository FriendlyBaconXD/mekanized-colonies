package com.friendlybacon.mekanizedcolonies.colony;

import com.minecolonies.api.entity.ai.statemachine.AITarget;
import com.minecolonies.api.entity.ai.statemachine.states.IAIState;
import com.minecolonies.core.entity.ai.workers.AbstractAISkeleton;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;

import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.IDLE;
import static com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState.START_WORKING;

/**
 * AI for the metallurgy works worker.
 * Tends nearby Mekanism machines by pushing input items and pulling outputs via capabilities.
 */
public class EntityAIMetallurgist extends AbstractAISkeleton<JobMetallurgist> {
    public EntityAIMetallurgist(@NotNull final JobMetallurgist job) {
        super(job);
        super.registerTarget(new AITarget<IAIState>(IDLE, START_WORKING, 100));
        super.registerTarget(new AITarget<IAIState>(START_WORKING, this::tendMetallurgy, 80));
        worker.setCanPickUpLoot(true);
    }

    private IAIState tendMetallurgy() {
        if (job.getWorkBuilding() == null) return IDLE;
        Level level = worker.level();
        BlockPos hut = job.getWorkBuilding().getPosition();
        IItemHandler hutHandler = level.getCapability(Capabilities.ItemHandler.BLOCK, hut, Direction.UP);

        for (BlockPos pos : BlockPos.betweenClosed(hut.offset(-4, -1, -4), hut.offset(4, 2, 4))) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be == null) continue;
            IItemHandler machine = level.getCapability(Capabilities.ItemHandler.BLOCK, pos, Direction.NORTH);
            if (machine == null) continue;

            // Pull outputs from machine into hut when possible.
            if (hutHandler != null) {
                for (int slot = 0; slot < machine.getSlots(); slot++) {
                    ItemStack extracted = machine.extractItem(slot, 1, true);
                    if (extracted.isEmpty()) continue;
                    ItemStack remainder = insert(hutHandler, extracted, true);
                    if (remainder.getCount() < extracted.getCount()) {
                        ItemStack pulled = machine.extractItem(slot, extracted.getCount() - remainder.getCount(), false);
                        insert(hutHandler, pulled, false);
                        worker.getCitizenExperienceHandler().addExperience(0.05);
                        return START_WORKING;
                    }
                }
            }

            // Push inputs from hut into machine when possible.
            if (hutHandler != null) {
                for (int hSlot = 0; hSlot < hutHandler.getSlots(); hSlot++) {
                    ItemStack available = hutHandler.extractItem(hSlot, 1, true);
                    if (available.isEmpty()) continue;
                    ItemStack remainder = insert(machine, available, true);
                    if (remainder.getCount() < available.getCount()) {
                        ItemStack moved = hutHandler.extractItem(hSlot, available.getCount() - remainder.getCount(), false);
                        insert(machine, moved, false);
                        worker.getCitizenExperienceHandler().addExperience(0.05);
                        return START_WORKING;
                    }
                }
            }
        }
        worker.getCitizenExperienceHandler().addExperience(0.02);
        return IDLE;
    }

    private static ItemStack insert(IItemHandler handler, ItemStack stack, boolean simulate) {
        ItemStack remaining = stack.copy();
        for (int slot = 0; slot < handler.getSlots() && !remaining.isEmpty(); slot++) {
            remaining = handler.insertItem(slot, remaining, simulate);
        }
        return remaining;
    }
}