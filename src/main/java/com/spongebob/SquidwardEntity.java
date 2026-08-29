package com.spongebob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

/** The grumpy one. Would rather you kept your distance, and walks off if you don't. */
public class SquidwardEntity extends BikiniBottomEntity {

    /** How close you can get before he decides he has somewhere else to be. */
    private static final float PERSONAL_SPACE = 6.0F;

    public SquidwardEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createSquidwardAttributes() {
        return createCharacterAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, 0.26);
    }

    @Override
    protected void initGoals() {
        super.initGoals();
        // Ahead of wandering, so avoiding you wins over whatever he was strolling towards.
        this.goalSelector.add(1, new FleeEntityGoal<>(this, PlayerEntity.class,
                PERSONAL_SPACE, 1.0, 1.25));
    }

    @Override
    protected String[] lines() {
        return new String[]{
                "Oh, it's you.",
                "I'm on my break.",
                "Future... Squidward...",
                "Everything is chaos!",
                "Go away.",
        };
    }

    @Override
    protected Formatting nameColour() {
        return Formatting.AQUA;
    }
}
