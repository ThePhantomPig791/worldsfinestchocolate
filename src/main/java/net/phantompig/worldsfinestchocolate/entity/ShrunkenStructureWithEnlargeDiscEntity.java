package net.phantompig.worldsfinestchocolate.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.threetag.worldsfinest.entity.ShrunkenStructureEntity;

public class ShrunkenStructureWithEnlargeDiscEntity extends ShrunkenStructureEntity {
    public ShrunkenStructureWithEnlargeDiscEntity(EntityType<? extends ShrunkenStructureEntity> type, Level level) {
        super(type, level);
    }

    public ShrunkenStructureWithEnlargeDiscEntity(Level level, double x, double y, double z, ItemStack stack) {
        this(WFCEntityTypes.SHRUNKEN_STRUCTURE_WITH_ENLARGE_DISC.get(), level);
        this.setPos(x, y, z);
        this.setItem(stack);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround()) {
            this.enlarge(); // will just return if it's already enlarging, so i don't need to check that myself
        }
    }
}
