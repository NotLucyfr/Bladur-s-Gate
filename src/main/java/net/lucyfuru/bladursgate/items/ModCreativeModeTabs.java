package net.lucyfuru.bladursgate.items;

import net.lucyfuru.bladursgate.BladursGate;
import net.lucyfuru.bladursgate.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BladursGate.MOD_ID);

    //Pestaña a añadir objetos

    public static final Supplier<CreativeModeTab> BLADURSGATE_ITEMS_TAB = CREATIVE_MODE_TAB.register("bladursgate_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.VILLAGES_REGISTER.get()))
                    .title(Component.translatable("creativetab.bladursgate.villagesregister_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get()));
                        ModBlocks.BLOCKS.getEntries().forEach(block -> output.accept(block.get()));




                        /*
                        output.accept(ModItems.VILLAGES_REGISTER);
                        output.accept(ModItems.COMMON_WRITINGS);
                        output.accept(ModItems.ELVISH_WRITINGS);
                        output.accept(ModItems.DWARVISH_WRITINGS);
                        output.accept(ModItems.DRACONIAN_WRITINGS);
                        output.accept(ModItems.AQUAN_WRITINGS);
                        output.accept(ModItems.GOLD_COIN);
                        output.accept(ModItems.SILVER_COIN);
                        output.accept(ModItems.STEEL_INGOT);
                        output.accept(ModItems.RAW_STEEL);
                        output.accept(ModItems.STEEL_CLUMP);
                        output.accept(ModBlocks.STEEL_BLOCK);
                        */

                    }).build());

    public static void register (IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
