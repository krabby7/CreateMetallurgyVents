package net.krabby7.createmetallurgyvents.item;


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
    public static final DeferredItem<Item> INCOMPLETE_ROCKBREAKER;
    public static final DeferredItem<Item> OBDURIUM_ROD;





    public ModItems() {

    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    static {
        ROCKBREAKER = ITEMS.registerItem("rockbreaker", (properties) -> new RockbreakerItem(properties) {
        }, (new Item.Properties().durability(1)));
        INCOMPLETE_ROCKBREAKER = ITEMS.registerItem("incomplete_rockbreaker", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
        OBDURIUM_ROD = ITEMS.registerItem("obdurium_rod", (properties) -> new Item(properties) {
        }, (new Item.Properties()));
    }
}
