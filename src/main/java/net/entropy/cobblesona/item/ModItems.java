package net.entropy.cobblesona.item;

import net.entropy.cobblesona.CobbleSona;
import net.entropy.cobblesona.component.ModDataComponents;
import net.entropy.cobblesona.item.custom.MetaNavigatorItem;
import net.entropy.cobblesona.item.custom.StampCardItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CobbleSona.MOD_ID);

    public static final DeferredItem<Item> META_NAVIGATOR = ITEMS.register("meta_navigator",
            () -> new MetaNavigatorItem(new Item.Properties()));

    public static final DeferredItem<Item> STAMP_CARD = ITEMS.register("stamp_card",
            () -> new StampCardItem(new Item.Properties()
                    .stacksTo(1)
                    .component(ModDataComponents.STAMPCOUNT, 0)));

    public static final DeferredItem<Item> MASQUERADE_MASK = ITEMS.register("masquerade_mask",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> KNIGHT_MASK = ITEMS.register("knight_mask",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TENGU_MASK = ITEMS.register("tengu_mask",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WHITE_VELVET_FABRIC = ITEMS.register("white_velvet_fabric",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COGNITIVE_FABRIC = ITEMS.register("cognitive_fabric",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PANCAKES = ITEMS.register("pancakes",
            () -> new Item(new Item.Properties().food(ModFoodProperties.PANCAKES)) {
                @Override
                public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("text.entropyscobblesona.pancakes.tooltip"));
                    super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
                }
            });

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
