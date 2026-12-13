package net.krabby7.createmetallurgyvents.item;


import net.krabby7.createmetallurgyvents.item.custom.BreacherItem;
import net.krabby7.createmetallurgyvents.item.custom.RockbreakerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("createmetallurgyvents");
    public static final DeferredItem<Item> ROCKBREAKER;
    public static final DeferredItem<Item> BREACHER;
    public static final DeferredItem<Item> BREACHER_CHARGE;
    public static final DeferredItem<Item> INCOMPLETE_ROCKBREAKER;
    public static final DeferredItem<Item> INCOMPLETE_BREACHER_CHARGE;
    public static final DeferredItem<Item> OBDURIUM_ROD;





    public ModItems() {

    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    static {
        ROCKBREAKER = ITEMS.registerItem("rockbreaker", (properties) -> new RockbreakerItem(properties) {
        }, (new Item.Properties().durability(1)));
        BREACHER = ITEMS.registerItem("breacher", (properties) -> new BreacherItem(properties) {
        }, (new Item.Properties().durability(1500).stacksTo(1).attributes(BreacherItem.createAttributes())));
        BREACHER_CHARGE = ITEMS.registerItem("breacher_charge", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
        INCOMPLETE_BREACHER_CHARGE = ITEMS.registerItem("incomplete_breacher_charge", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
        INCOMPLETE_ROCKBREAKER = ITEMS.registerItem("incomplete_rockbreaker", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
        OBDURIUM_ROD = ITEMS.registerItem("obdurium_rod", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
    }
}
