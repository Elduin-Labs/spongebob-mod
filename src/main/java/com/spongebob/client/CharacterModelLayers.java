package com.spongebob.client;

import com.spongebob.BikiniBottomMod;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

/**
 * All three characters ride the vanilla biped model, so they need one shared layer and no
 * geometry of their own — the difference between them is the 64x64 skin.
 */
public final class CharacterModelLayers {
    public static final EntityModelLayer MAIN =
            new EntityModelLayer(Identifier.of(BikiniBottomMod.MOD_ID, "character"), "main");

    private CharacterModelLayers() {
    }

    public static TexturedModelData main() {
        return TexturedModelData.of(BipedEntityModel.getModelData(Dilation.NONE, 0.0F), 64, 64);
    }
}
