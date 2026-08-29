package com.spongebob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

/** The cheerful one. Too excited to walk anywhere without bouncing. */
public class SpongeBobEntity extends BikiniBottomEntity {

    /** Roughly one hop every second and a half while he is actually going somewhere. */
    private static final int HOP_CHANCE = 30;

    public SpongeBobEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createSpongeBobAttributes() {
        return createCharacterAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, 0.32);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();

        boolean walking = this.getVelocity().horizontalLengthSquared() > 1.0E-4;
        if (!this.getWorld().isClient() && this.isOnGround() && walking
                && this.random.nextInt(HOP_CHANCE) == 0) {
            this.getJumpControl().setActive();
        }
    }

    @Override
    protected String[] lines() {
        return new String[]{
                "I'm ready! I'm ready!",
                "Is mayonnaise an instrument?",
                "F is for friends who do stuff together!",
                "I'm a Goofy Goober, yeah!",
                "Order up!",
        };
    }

    @Override
    protected Formatting nameColour() {
        return Formatting.YELLOW;
    }
}
