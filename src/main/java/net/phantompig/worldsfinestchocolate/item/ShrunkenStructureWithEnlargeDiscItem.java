package net.phantompig.worldsfinestchocolate.item;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.phantompig.worldsfinestchocolate.entity.ShrunkenStructureWithEnlargeDiscEntity;
import net.threetag.worldsfinest.item.ShrunkenStructureItem;

public class ShrunkenStructureWithEnlargeDiscItem extends ShrunkenStructureItem {
    public ShrunkenStructureWithEnlargeDiscItem(Properties properties) {
        super(properties);
    }

    @Override
    public Entity createEntity(Level level, Entity location, ItemStack stack) {
        ShrunkenStructureWithEnlargeDiscEntity entity = new ShrunkenStructureWithEnlargeDiscEntity(level, location.getX(), location.getY(), location.getZ(), stack);
        entity.setDeltaMovement(location.getDeltaMovement());
        return entity;
    }
}
