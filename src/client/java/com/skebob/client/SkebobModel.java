package com.skebob.client;

import com.skebob.entity.SkebobEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class SkebobModel extends EntityModel<SkebobEntity> {
    private final ModelPart root;
    private final ModelPart headBody;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public SkebobModel(ModelPart root) {
        this.root = root;
        this.headBody = root.getChild("head_body");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        ModelPartData headBody = root.addChild("head_body", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-6.0F, -12.0F, -6.0F, 12.0F, 12.0F, 12.0F)
                .uv(0, 24).cuboid(-5.0F, -13.0F, -5.0F, 10.0F, 1.0F, 10.0F)
                .uv(0, 35).cuboid(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F),
                ModelTransform.pivot(0.0F, 13.0F, 0.0F));

        headBody.addChild("beak", ModelPartBuilder.create()
                .uv(40, 24).cuboid(-1.5F, -6.0F, -11.0F, 3.0F, 2.0F, 5.0F)
                .uv(40, 31).cuboid(-1.0F, -4.0F, -12.0F, 2.0F, 2.0F, 3.0F),
                ModelTransform.NONE);

        headBody.addChild("tuft", ModelPartBuilder.create()
                .uv(48, 0).cuboid(-2.0F, -16.0F, -1.0F, 1.0F, 3.0F, 2.0F)
                .uv(48, 5).cuboid(1.0F, -17.0F, 0.0F, 1.0F, 4.0F, 2.0F),
                ModelTransform.NONE);

        root.addChild("left_leg", ModelPartBuilder.create()
                .uv(56, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
                .uv(48, 13).cuboid(-2.0F, 10.0F, -4.0F, 4.0F, 1.0F, 4.0F),
                ModelTransform.pivot(2.5F, 13.0F, 0.0F));

        root.addChild("right_leg", ModelPartBuilder.create()
                .uv(56, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F)
                .uv(48, 13).cuboid(-2.0F, 10.0F, -4.0F, 4.0F, 1.0F, 4.0F),
                ModelTransform.pivot(-2.5F, 13.0F, 0.0F));

        return TexturedModelData.of(modelData, 64, 64);
    }

    @Override
    public void setAngles(SkebobEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.leftLeg.pitch = MathHelper.cos(limbAngle * 0.6662F) * 1.4F * limbDistance;
        this.rightLeg.pitch = MathHelper.cos(limbAngle * 0.6662F + 3.1415927F) * 1.4F * limbDistance;
        this.headBody.pivotY = 13.0F + Math.abs(MathHelper.cos(limbAngle * 0.6662F)) * 1.5F * limbDistance;
        this.headBody.roll = MathHelper.cos(limbAngle * 0.6662F) * 0.12F * limbDistance;
        this.headBody.yaw = headYaw * 0.017453292F * 0.5F;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha) {
        root.render(matrices, vertices, light, overlay, red, green, blue, alpha);
    }
}
