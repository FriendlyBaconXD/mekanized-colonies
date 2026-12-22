package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.friendlybacon.mekanizedcolonies.power.PowerStationBlockEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * Block entity types owned by Mekanized Colonies.
 */
public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MekanizedColonies.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PowerStationBlockEntity>>
            POWER_STATION = BLOCK_ENTITY_TYPES.register(
                    "power_station",
                    () -> BlockEntityType.Builder.of(
                            PowerStationBlockEntity::new,
                            ModBlocks.POWER_STATION.get()
                    ).build(null)
            );

    private ModBlockEntities() {
    }
}
