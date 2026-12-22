package com.friendlybacon.mekanizedcolonies.content;

import com.friendlybacon.mekanizedcolonies.MekanizedColonies;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MekanizedColonies.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MekanizedColonies.MOD_ID))
                    .icon(() -> new ItemStack(ModItems.POWER_STATION.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.POWER_STATION.get());
                        output.accept(ModItems.POWER_STATION_HUT.get());
                        output.accept(ModItems.METALLURGY_WORKS_HUT.get());
                        output.accept(ModItems.ENGINEERING_WORKSHOP_HUT.get());
                        output.accept(ModItems.UTILITY_SUBSTATION_HUT.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}