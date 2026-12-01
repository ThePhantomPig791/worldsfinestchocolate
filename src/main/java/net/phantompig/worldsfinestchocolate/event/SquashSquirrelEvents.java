package net.phantompig.worldsfinestchocolate.event;

import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.phantompig.worldsfinestchocolate.WorldsFinestChocolate;
import net.phantompig.worldsfinestchocolate.entity.WFCEntityTypeTags;
import net.phantompig.worldsfinestchocolate.item.WFCItems;

@EventBusSubscriber(modid = WorldsFinestChocolate.MOD_ID)
public class SquashSquirrelEvents {
    @SubscribeEvent
    public static void onEntityDamage(LivingDamageEvent.Post event) {
        if (event.getEntity().is(WFCEntityTypeTags.SQUASHABLE) && event.getSource().is(DamageTypes.FALLING_ANVIL) && event.getEntity().isDeadOrDying()) {
            LivingEntity entity = event.getEntity();
            ItemEntity roadkill = new ItemEntity(entity.level(), entity.getX(), entity.getY(), entity.getZ(), WFCItems.ROADKILL.get().getDefaultInstance(), 2 * Math.random() - 1, Math.random(), 2 * Math.random() - 1);
            entity.level().addFreshEntity(roadkill);
        }
    }
}
