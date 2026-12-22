package com.friendlybacon.mekanizedcolonies.power;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import com.friendlybacon.mekanizedcolonies.config.MekanizedColoniesConfig;
import net.neoforged.fml.ModList;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Runtime boundary for MineColonies.
 *
 * <p>MineColonies is a required runtime dependency, but it is intentionally
 * not a compile-time dependency of the gameplay layer. This keeps the core
 * power code usable by the future Forge adapter and makes API drift fail
 * closed instead of crashing the game.</p>
 */
final class MineColoniesBridge {
    private static final String COLONY_MANAGER =
            "com.minecolonies.api.colony.IColonyManager";

    private MineColoniesBridge() {
    }

    static boolean isPowerUnlocked(Level level, BlockPos pos) {
        boolean inColony = colonyAt(level, pos) != null;
        if (!inColony && !MekanizedColoniesConfig.STRICT_PLAYER_PROGRESSION.get()) {
            return true;
        }

        return hasCompletedResearch(level, pos, "power_foundations");
    }

    static boolean hasCompletedResearch(Level level, BlockPos pos, String researchKey) {
        Object colony = colonyAt(level, pos);
        if (colony == null) {
            return !MekanizedColoniesConfig.STRICT_PLAYER_PROGRESSION.get();
        }

        try {
            Object researchManager = invoke(colony, "getResearchManager");
            Object researchTree = invoke(researchManager, "getResearchTree");
            ResourceLocation researchId = ResourceLocation.fromNamespaceAndPath(
                    MekanizedColonies.MOD_ID,
                    "technology/" + researchKey
            );

            Object completed = invoke(researchTree, "hasCompletedResearch", researchId);
            if (completed instanceof Boolean result) {
                return result;
            }

            completed = invoke(researchTree, "isComplete", researchId);
            return completed instanceof Boolean result && result;
        } catch (ReflectiveOperationException | LinkageError exception) {
            MekanizedColonies.LOGGER.warn(
                    "MineColonies research API was unavailable; denying gated power integration",
                    exception
            );
            return false;
        }
    }

    private static Object colonyAt(Level level, BlockPos pos) {
        if (!ModList.get().isLoaded("minecolonies")) {
            return null;
        }

        try {
            Class<?> managerClass = Class.forName(COLONY_MANAGER);
            Object manager = managerClass.getMethod("getInstance").invoke(null);
            Object colony = invoke(manager, "getColonyByPosFromWorld", level, pos);
            if (colony != null) {
                return colony;
            }
            return invoke(manager, "getIColony", level, pos);
        } catch (ReflectiveOperationException | LinkageError exception) {
            return null;
        }
    }

    private static Object invoke(Object target, String name, Object... arguments)
            throws ReflectiveOperationException {
        if (target == null) {
            throw new NoSuchMethodException(name);
        }

        for (Method method : target.getClass().getMethods()) {
            if (!method.getName().equals(name)
                    || method.getParameterCount() != arguments.length) {
                continue;
            }
            try {
                return method.invoke(target, arguments);
            } catch (IllegalArgumentException exception) {
                // Try the next overload when the implementation exposes one.
            } catch (InvocationTargetException exception) {
                Throwable cause = exception.getCause();
                if (cause instanceof RuntimeException runtimeException) {
                    throw runtimeException;
                }
                throw exception;
            }
        }

        throw new NoSuchMethodException(name);
    }
}
