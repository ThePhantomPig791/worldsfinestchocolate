package net.phantompig.worldsfinestchocolate.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.phantompig.worldsfinestchocolate.WorldsFinestChocolate;
import net.threetag.worldsfinest.item.HeartOfTheSwampItem;
import net.threetag.worldsfinest.item.WFItems;

import java.util.List;

@EventBusSubscriber(modid = WorldsFinestChocolate.MOD_ID)
public class WFCItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WorldsFinestChocolate.MOD_ID);

    public static final DeferredItem<Item> CHOCOLATE_BAR = ITEMS.registerItem("chocolate_bar", props -> new Item(props.food(WFCFood.CHOCOLATE_PROPERTIES, WFCFood.CHOCOLATE_CONSUMABLE)));
    public static final DeferredItem<Item> CHOCOLATE_COVERED_ANT = ITEMS.registerItem("chocolate_covered_ant", props -> new Item(props.food(WFCFood.CHOCOLATE_ANT_PROPERTIES, WFCFood.CHOCOLATE_CONSUMABLE)));
    public static final DeferredItem<Item> CHOCOLATE_COVERED_BULLET_ANT = ITEMS.registerItem("chocolate_covered_bullet_ant", props -> new Item(props.food(WFCFood.CHOCOLATE_ANT_PROPERTIES, WFCFood.CHOCOLATE_COVERED_BULLET_ANT_CONSUMABLE)));
    public static final DeferredItem<Item> CHOCOLATE_COVERED_CARPENTER_ANT = ITEMS.registerItem("chocolate_covered_carpenter_ant", props -> new Item(props.food(WFCFood.CHOCOLATE_ANT_PROPERTIES, WFCFood.CHOCOLATE_COVERED_CARPENTER_ANT_CONSUMABLE)));

    public static final DeferredItem<Item> CHOCOLATE_COVERED_ACORN = ITEMS.registerItem("chocolate_covered_acorn", props -> new Item(props.food(WFCFood.CHOCOLATE_COVERED_ACORN_PROPERTIES, WFCFood.CHOCOLATE_CONSUMABLE)));
    public static final DeferredItem<Item> CHOCOLATE_WITH_NUTS = ITEMS.registerItem("chocolate_with_nuts", props -> new Item(props.food(WFCFood.CHOCOLATE_WITH_NUTS_PROPERTIES, WFCFood.CHOCOLATE_WITH_NUTS_CONSUMABLE)));
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE_WITH_NUTS = ITEMS.registerItem("wrapped_chocolate_with_nuts", props -> new Item(props.food(WFCFood.CHOCOLATE_WITH_NUTS_PROPERTIES, WFCFood.CHOCOLATE_WITH_NUTS_CONSUMABLE).usingConvertsTo(Items.PAPER)));
    public static final DeferredItem<HeartOfTheSwampItem> CHOCOLATE_COVERED_HEART_OF_THE_SWAMP = ITEMS.registerItem("chocolate_covered_heart_of_the_swamp", props -> new HeartOfTheSwampItem(props.rarity(Rarity.UNCOMMON).food((new FoodProperties.Builder()).alwaysEdible().build(), WFCFood.CHOCOLATE_CONSUMABLE)));

    public static final DeferredItem<ShrunkenStructureWithEnlargeDiscItem> SHRUNKEN_STRUCTURE_WITH_ENLARGE_DISC = ITEMS.registerItem("shrunken_structure_with_enlarge_disc", props -> new ShrunkenStructureWithEnlargeDiscItem(props.stacksTo(1)));

    public static final DeferredItem<Item> ROADKILL = ITEMS.registerItem("roadkill", props -> new Item(props.food(WFCFood.ROADKILL_PROPERTIES, WFCFood.ROADKILL_CONSUMABLE)));
    public static final DeferredItem<Item> COOKED_ROADKILL = ITEMS.registerItem("cooked_roadkill", props -> new Item(props.food(WFCFood.COOKED_ROADKILL_PROPERTIES)));
    public static final DeferredItem<Item> CHOCOLATE_COVERED_ROADKILL = ITEMS.registerItem("chocolate_covered_roadkill", props -> new Item(props.food(WFCFood.COOKED_ROADKILL_PROPERTIES, WFCFood.CHOCOLATE_COVERED_ROADKILL_CONSUMABLE)));
    public static final DeferredItem<Item> WRAPPED_CHOCOLATE_COVERED_ROADKILL = ITEMS.registerItem("wrapped_chocolate_covered_roadkill", props -> new Item(props.food(WFCFood.COOKED_ROADKILL_PROPERTIES, WFCFood.CHOCOLATE_COVERED_ROADKILL_CONSUMABLE).usingConvertsTo(Items.PAPER)));

    public static void init(IEventBus bus) {
        ITEMS.register(bus);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void addToCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.insertAfter(Items.COOKIE.getDefaultInstance(), CHOCOLATE_BAR.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_BAR.toStack(), CHOCOLATE_COVERED_ACORN.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_COVERED_ACORN.toStack(), CHOCOLATE_WITH_NUTS.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_WITH_NUTS.toStack(), WRAPPED_CHOCOLATE_WITH_NUTS.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(WRAPPED_CHOCOLATE_WITH_NUTS.toStack(), CHOCOLATE_COVERED_ANT.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_COVERED_ANT.toStack(), CHOCOLATE_COVERED_BULLET_ANT.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_COVERED_BULLET_ANT.toStack(), CHOCOLATE_COVERED_CARPENTER_ANT.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(WFItems.HEART_OF_THE_SWAMP.toStack(), CHOCOLATE_COVERED_HEART_OF_THE_SWAMP.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            /*
            event.insertAfter(Items.COOKED_RABBIT.getDefaultInstance(), ROADKILL.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(ROADKILL.toStack(), COOKED_ROADKILL.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(COOKED_ROADKILL.toStack(), CHOCOLATE_COVERED_ROADKILL.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(CHOCOLATE_COVERED_ROADKILL.toStack(), WRAPPED_CHOCOLATE_COVERED_ROADKILL.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            */
        }
    }

    public static class WFCFood {
        public static final FoodProperties CHOCOLATE_PROPERTIES = (new FoodProperties.Builder()).nutrition(1).saturationModifier(0.1f).alwaysEdible().build();
        public static final FoodProperties CHOCOLATE_ANT_PROPERTIES = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.2f).alwaysEdible().build();
        public static final FoodProperties CHOCOLATE_COVERED_ACORN_PROPERTIES = (new FoodProperties.Builder()).nutrition(1).saturationModifier(0.4f).alwaysEdible().build();
        public static final FoodProperties CHOCOLATE_WITH_NUTS_PROPERTIES = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.5f).alwaysEdible().build();
        public static final FoodProperties ROADKILL_PROPERTIES = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.9f).build();
        public static final FoodProperties COOKED_ROADKILL_PROPERTIES = (new FoodProperties.Builder()).nutrition(9).saturationModifier(0.75f).build();

        public static final Consumable CHOCOLATE_CONSUMABLE = Consumables.defaultFood().consumeSeconds(0.8f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.SPEED, 140, 2), new MobEffectInstance(MobEffects.SLOWNESS, 300, 0)))).build();
        public static final Consumable CHOCOLATE_COVERED_BULLET_ANT_CONSUMABLE = Consumables.defaultFood().consumeSeconds(0.8f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.SPEED, 120, 3), new MobEffectInstance(MobEffects.SLOWNESS, 180, 0), new MobEffectInstance(MobEffects.POISON, 60, 2)))).build();
        public static final Consumable CHOCOLATE_COVERED_CARPENTER_ANT_CONSUMABLE = Consumables.defaultFood().consumeSeconds(0.8f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.SPEED, 180, 6), new MobEffectInstance(MobEffects.SLOWNESS, 1000, 1)))).build();
        public static final Consumable CHOCOLATE_WITH_NUTS_CONSUMABLE = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.SPEED, 140, 2), new MobEffectInstance(MobEffects.SLOWNESS, 240, 0)))).build();
        public static final Consumable ROADKILL_CONSUMABLE = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.POISON, 140, 0), new MobEffectInstance(MobEffects.HUNGER, 120, 0)))).build();
        public static final Consumable CHOCOLATE_COVERED_ROADKILL_CONSUMABLE = Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.SPEED, 80, 3), new MobEffectInstance(MobEffects.SLOWNESS, 120, 1)))).build();
    }
}
