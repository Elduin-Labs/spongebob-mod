package com.spongebob;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

/** Registers the three Bikini Bottom mobs and a spawn egg for each. */
public class BikiniBottomMod implements ModInitializer {
    public static final String MOD_ID = "spongebob";

    public static final EntityType<SpongeBobEntity> SPONGEBOB =
            registerCharacter("spongebob", SpongeBobEntity::new, 0.6F, 1.8F);

    public static final EntityType<PatrickEntity> PATRICK =
            registerCharacter("patrick", PatrickEntity::new, 0.7F, 1.7F);

    public static final EntityType<SquidwardEntity> SQUIDWARD =
            registerCharacter("squidward", SquidwardEntity::new, 0.6F, 2.0F);

    public static final Item SPONGEBOB_SPAWN_EGG = registerEgg("spongebob", SPONGEBOB);
    public static final Item PATRICK_SPAWN_EGG = registerEgg("patrick", PATRICK);
    public static final Item SQUIDWARD_SPAWN_EGG = registerEgg("squidward", SQUIDWARD);

    private static <T extends BikiniBottomEntity> EntityType<T> registerCharacter(
            String name, EntityType.EntityFactory<T> factory, float width, float height) {
        RegistryKey<EntityType<?>> key =
                RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(MOD_ID, name));
        return Registry.register(Registries.ENTITY_TYPE, key,
                EntityType.Builder.create(factory, SpawnGroup.CREATURE)
                        .dimensions(width, height)
                        .eyeHeight(height * 0.9F)
                        .maxTrackingRange(10)
                        .build(key));
    }

    private static Item registerEgg(String name, EntityType<? extends net.minecraft.entity.mob.MobEntity> type) {
        RegistryKey<Item> key =
                RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, name + "_spawn_egg"));
        return Registry.register(Registries.ITEM, key,
                new SpawnEggItem(type, new Item.Settings().registryKey(key)));
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(SPONGEBOB, SpongeBobEntity.createSpongeBobAttributes());
        FabricDefaultAttributeRegistry.register(PATRICK, PatrickEntity.createPatrickAttributes());
        FabricDefaultAttributeRegistry.register(SQUIDWARD, SquidwardEntity.createSquidwardAttributes());

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.add(SPONGEBOB_SPAWN_EGG);
            entries.add(PATRICK_SPAWN_EGG);
            entries.add(SQUIDWARD_SPAWN_EGG);
        });
    }
}
