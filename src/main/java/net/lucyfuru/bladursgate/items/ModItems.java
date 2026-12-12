package net.lucyfuru.bladursgate.items;

import net.lucyfuru.bladursgate.BladursGate;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BladursGate.MOD_ID);

    /** Registro del pueblo */
    public static final DeferredItem<Item> VILLAGES_REGISTER = ITEMS.register("villages_register",
            () -> new Item(new Item.Properties()));

    /** Libros de lenguajes */
    public static final DeferredItem<Item> COMMON_WRITINGS = ITEMS.register("common_writings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ELVISH_WRITINGS = ITEMS.register("elvish_writings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DWARVISH_WRITINGS = ITEMS.register("dwarvish_writings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DRACONIAN_WRITINGS = ITEMS.register("draconian_writings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AQUAN_WRITINGS = ITEMS.register("aquan_writings",
            () -> new Item(new Item.Properties()));

    /** Oro */
    public static final DeferredItem<Item> GOLD_COIN = ITEMS.register("gold_coin",
            () -> new Item(new Item.Properties()));

    /** Plata */
    public static final DeferredItem<Item> SILVER_COIN = ITEMS.register("silver_coin",
            () -> new Item(new Item.Properties()));

    /** Acero */
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_STEEL = ITEMS.register("raw_steel",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> STEEL_CLUMP = ITEMS.register("steel_clump",
            () -> new Item(new Item.Properties()));

    /** Mithrilo */
    public static final DeferredItem<Item> MYTHRIL_INGOT = ITEMS.register("mythril_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_MYTHRIL = ITEMS.register("raw_mythril",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MYTHRIL_CLUMP = ITEMS.register("mythril_clump",
            () -> new Item(new Item.Properties()));

    /** Varios */
    public static final DeferredItem<Item> EMPTY_SOUL_BOTTLE = ITEMS.register("empty_soul_bottle",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOUL_BOTTLE = ITEMS.register("soul_bottle",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COIN_BAG = ITEMS.register("coin_bag",
            () -> new Item(new Item.Properties()));

    //Registrador
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);

    }
}
