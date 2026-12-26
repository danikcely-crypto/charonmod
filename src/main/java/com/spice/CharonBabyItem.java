package com.spice.charonmod;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class CharonBabyItem extends Item {
    public CharonBabyItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (stack.getDamage() >= stack.getMaxDamage() - 1) {
            return ActionResult.FAIL;
        }

        user.setCurrentHand(hand);

        if (!world.isClient) {
            world.playSound(
                null,
                user.getX(), user.getY(), user.getZ(),
                ModSounds.VAPE_PUFF,
                SoundCategory.PLAYERS,
                0.8f,
                0.95f + world.random.nextFloat() * 0.1f
            );
        }
        return ActionResult.CONSUME;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 40;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.TOOT_HORN;
    }

    @Override
    public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        int ticksUsed = this.getMaxUseTime(stack, user) - remainingUseTicks;
        if (ticksUsed < 5) return false;

        releaseVapor(world, user, ticksUsed);
        if (user instanceof PlayerEntity player && !player.isCreative()) {
            stack.damage(1, player, LivingEntity.getSlotForHand(user.getActiveHand()));
        }
        return true;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        releaseVapor(world, user, 40);
        if (user instanceof PlayerEntity player && !player.isCreative()) {
            stack.damage(1, player, LivingEntity.getSlotForHand(user.getActiveHand()));
        }
        return stack;
    }

    private void releaseVapor(World world, LivingEntity user, int power) {
        if (world instanceof ServerWorld serverWorld) {
            Vec3d look = user.getRotationVector();
            Vec3d mouthPos = user.getEyePos().add(look.multiply(0.4)).add(0, -0.15, 0);

            int smokeCount = Math.min(70, 20 + power * 2);

            for (int i = 0; i < smokeCount; i++) {
                double spread = 0.08 + (power / 100.0);
                double vx = look.x * (0.15 + world.random.nextDouble() * 0.25) + (world.random.nextDouble() - 0.5) * spread;
                double vy = look.y * (0.15 + world.random.nextDouble() * 0.2) + (world.random.nextDouble() - 0.5) * spread + 0.02;
                double vz = look.z * (0.15 + world.random.nextDouble() * 0.25) + (world.random.nextDouble() - 0.5) * spread;

                if (i % 2 == 0) {
                    serverWorld.spawnParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        mouthPos.x, mouthPos.y, mouthPos.z, 0, vx, vy, vz, 0.05);
                } else {
                    serverWorld.spawnParticles(ParticleTypes.CLOUD,
                        mouthPos.x, mouthPos.y, mouthPos.z, 0, vx, vy, vz, 0.03);
                }
            }
        }
    }
}
