package com.aetherteam.aether.client.renderer.accessory;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;

/**
 * Utilities for posing accessory models.
 */
public final class AccessoryPoseUtils {
    private AccessoryPoseUtils() {
    }

    /**
     * Copies the pose of each humanoid part from the entity's rendered model to an accessory model.
     * This replaces the deprecated {@link io.wispforest.accessories.api.client.AccessoryRenderer#followBodyRotations(net.minecraft.world.entity.LivingEntity, HumanoidModel)},
     * which resolved the entity renderer through the dispatcher on every call.
     *
     * @param source The {@link EntityModel} this frame for the entity.
     * @param target The accessory model to pose.
     */
    public static void copyHumanoidPose(EntityModel<?> source, HumanoidModel<?> target) {
        if (source instanceof HumanoidModel<?> humanoidSource) {
            target.head.copyFrom(humanoidSource.head);
            target.body.copyFrom(humanoidSource.body);
            target.rightArm.copyFrom(humanoidSource.rightArm);
            target.leftArm.copyFrom(humanoidSource.leftArm);
            target.rightLeg.copyFrom(humanoidSource.rightLeg);
            target.leftLeg.copyFrom(humanoidSource.leftLeg);
        }
    }
}
