package com.hackclub.hackclubmod.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.List;

public class StarweaveWandItem extends Item {

    private static final int RANGE = 8;
    private static final int GLOW_DURATION_TICKS = 300;
    private static final int COOLDOWN_TICKS = 40;

    public StarweaveWandItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (world instanceof ServerWorld serverWorld) {
            List<LivingEntity> nearby = world.getEntitiesByClass(
                LivingEntity.class,
                user.getBoundingBox().expand(RANGE),
                entity -> entity != user
            );

            for (LivingEntity entity : nearby) {
                entity.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.GLOWING, GLOW_DURATION_TICKS, 0, false, false, true));
            }

            serverWorld.spawnParticles(
                ParticleTypes.END_ROD,
                user.getX(), user.getEyeY(), user.getZ(),
                30, 0.5, 0.5, 0.5, 0.15
            );
        }

        stack.damage(1, user, hand);
        user.getItemCooldownManager().set(stack, COOLDOWN_TICKS);
        return ActionResult.SUCCESS;
    }
}
