package net.phantompig.worldsfinestchocolate.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.phantompig.worldsfinestchocolate.WorldsFinestChocolate;

public class WFCEntityTypeTags {
    public static final TagKey<EntityType<?>> SQUASHABLE = TagKey.create(Registries.ENTITY_TYPE, WorldsFinestChocolate.id("squashable"));
}
