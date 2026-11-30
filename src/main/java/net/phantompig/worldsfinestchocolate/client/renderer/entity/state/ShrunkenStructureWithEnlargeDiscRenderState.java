package net.phantompig.worldsfinestchocolate.client.renderer.entity.state;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import net.threetag.worldsfinest.client.renderer.entity.state.ShrunkenStructureRenderState;
import net.threetag.worldsfinest.item.WFItems;

public class ShrunkenStructureWithEnlargeDiscRenderState extends ShrunkenStructureRenderState {
    public static final ItemStack ITEM_STACK = WFItems.ENLARGE_DISC.toStack();
    public final ItemStackRenderState item;

    public ShrunkenStructureWithEnlargeDiscRenderState() {
        super();
        this.item = new ItemStackRenderState();
    }
}
