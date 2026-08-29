package com.spongebob.client;

import com.spongebob.BikiniBottomMod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.util.Identifier;

public class BikiniBottomClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(
                CharacterModelLayers.MAIN, CharacterModelLayers::main);

        register(BikiniBottomMod.SPONGEBOB, "spongebob");
        register(BikiniBottomMod.PATRICK, "patrick");
        register(BikiniBottomMod.SQUIDWARD, "squidward");
    }

    private static <T extends com.spongebob.BikiniBottomEntity> void register(
            net.minecraft.entity.EntityType<T> type, String texture) {
        Identifier id = Identifier.of(BikiniBottomMod.MOD_ID, "textures/entity/" + texture + ".png");
        EntityRendererRegistry.register(type, context -> new CharacterRenderer<T>(context, id));
    }
}
