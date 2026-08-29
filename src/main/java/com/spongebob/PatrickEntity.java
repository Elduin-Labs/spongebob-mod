package com.spongebob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

/** The slow one. Wanders less and takes his time about it, but he is tough. */
public class PatrickEntity extends BikiniBottomEntity {

    public PatrickEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createPatrickAttributes() {
        return createCharacterAttributes()
                .add(EntityAttributes.MOVEMENT_SPEED, 0.19)
                .add(EntityAttributes.MAX_HEALTH, 30.0);
    }

    @Override
    protected String[] lines() {
        return new String[]{
                "Is this the Krusty Krab?",
                "The inner machinations of my mind are an enigma.",
                "Firmly grasp it!",
                "I love being purple.",
                "24?",
        };
    }

    @Override
    protected Formatting nameColour() {
        return Formatting.LIGHT_PURPLE;
    }
}
