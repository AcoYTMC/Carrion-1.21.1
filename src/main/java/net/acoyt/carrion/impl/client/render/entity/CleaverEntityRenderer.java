package net.acoyt.carrion.impl.client.render.entity;

import net.acoyt.carrion.impl.entity.CleaverEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

@Environment(EnvType.CLIENT)
public class CleaverEntityRenderer extends EntityRenderer<CleaverEntity> {
    public final ItemRenderer itemRenderer;

    public CleaverEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
        this.shadowRadius = 0.5F;
        this.shadowOpacity = 0.5F;
    }

    public void render(CleaverEntity entity, float entityYaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider bufferIn, int packedLightIn) {
        matrices.push();

        ItemStack stack = entity.getItem();
        float age = entity.getAgeException();
        boolean isInWater = entity.isSubmergedInWater();
        float rotSpeed = isInWater ? 10.0F : 135.0F;
        BakedModel iBakedModel = this.itemRenderer.getModel(stack, entity.getWorld(), null, 1);

        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(entity.getYaw() - 270.0f));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(MathHelper.lerp(tickDelta, entity.prevPitch, entity.getPitch()) + rotSpeed * age));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0f));

        itemRenderer.renderItem(
                stack,
                ModelTransformationMode.THIRD_PERSON_RIGHT_HAND,
                false,
                matrices,
                bufferIn,
                packedLightIn,
                OverlayTexture.DEFAULT_UV,
                iBakedModel
        );

        matrices.scale(1, 1, 1);

        matrices.pop();

        super.render(entity, entityYaw, tickDelta, matrices, bufferIn, packedLightIn);
    }

    @SuppressWarnings("deprecation")
    public Identifier getTexture(CleaverEntity entity) {
        return SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE;
    }
}
