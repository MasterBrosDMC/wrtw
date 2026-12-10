package com.pvz2mod.entity;

import com.pvz2mod.Pvz2Mod;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

import java.util.List;

public class LawnMowerEntity extends PathfinderMob {
    private boolean activated = false;
    private int activeTicks = 0;

    public LawnMowerEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 200.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide() || !(this.level() instanceof ServerLevel serverLevel)) return;

        if (!activated) {
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            List<PvzZombieEntity> touching = serverLevel.getEntitiesOfClass(
                    PvzZombieEntity.class, this.getBoundingBox().inflate(1.4));
            if (!touching.isEmpty()) {
                activated = true;
                serverLevel.playSound(null, this.blockPosition(), Pvz2Mod.LAWN_MOWER_SOUND, SoundSource.NEUTRAL, 1.2F, 1.0F);
            }
        } else {
            activeTicks++;
            this.setYRot(90.0F);
            this.setPos(this.getX() - 0.65, this.getY(), this.getZ());
            serverLevel.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 0.3, this.getZ(), 2, 0.1, 0.1, 0.1, 0.02);

            List<PvzZombieEntity> hit = serverLevel.getEntitiesOfClass(
                    PvzZombieEntity.class, this.getBoundingBox().inflate(1.6));
            for (PvzZombieEntity z : hit) {
                z.hurtServer(serverLevel, this.damageSources().mobAttack(this), 9999.0F);
            }

            if (activeTicks >= 60) {
                this.discard();
            }
        }
    }
}
