package net.phantompig.worldsfinestchocolate.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.phantompig.worldsfinestchocolate.client.renderer.entity.state.ShrunkenStructureWithEnlargeDiscRenderState;
import net.threetag.worldsfinest.client.renderer.entity.ShrunkenStructureEntityRenderer;
import net.threetag.worldsfinest.client.renderer.entity.state.ShrunkenStructureRenderState;
import net.threetag.worldsfinest.entity.ShrunkenStructureEntity;

public class ShrunkenStructureWithEnlargeDiscEntityRenderer extends ShrunkenStructureEntityRenderer {
    public final ItemModelResolver itemModelResolver;

    public ShrunkenStructureWithEnlargeDiscEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public ShrunkenStructureRenderState createRenderState() {
        return new ShrunkenStructureWithEnlargeDiscRenderState();
    }

    @Override
    public void extractRenderState(ShrunkenStructureEntity entity, ShrunkenStructureRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        if (state instanceof ShrunkenStructureWithEnlargeDiscRenderState dState) {
            this.itemModelResolver.updateForNonLiving(dState.item, ShrunkenStructureWithEnlargeDiscRenderState.ITEM_STACK, ItemDisplayContext.FIXED, entity);
        }
    }

    @Override
    public void submit(ShrunkenStructureRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state instanceof ShrunkenStructureWithEnlargeDiscRenderState dState) {
            poseStack.pushPose();
            poseStack.scale(0.5f, 0.5f, 0.5f);
            poseStack.rotateAround(Direction.Axis.X.getPositive().getRotation(), 0.5f, 0.5f, 0.5f);
            poseStack.translate(1, 0, 1.0125f);
            dState.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
            poseStack.popPose();
        }
        super.submit(state, poseStack, submitNodeCollector, camera);
    }
}
