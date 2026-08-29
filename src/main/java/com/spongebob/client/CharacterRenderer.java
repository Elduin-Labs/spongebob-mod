package com.spongebob.client;

import com.spongebob.BikiniBottomEntity;

import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Identifier;

/** Draws one Bikini Bottom character on the vanilla biped model with its own skin. */
public class CharacterRenderer<T extends BikiniBottomEntity>
        extends BipedEntityRenderer<T, BipedEntityRenderState, BipedEntityModel<BipedEntityRenderState>> {

    private final Identifier texture;

    public CharacterRenderer(EntityRendererFactory.Context context, Identifier texture) {
        super(context, new BipedEntityModel<>(context.getPart(CharacterModelLayers.MAIN)), 0.5F);
        this.texture = texture;
    }

    @Override
    public BipedEntityRenderState createRenderState() {
        return new BipedEntityRenderState();
    }

    @Override
    public Identifier getTexture(BipedEntityRenderState state) {
        return this.texture;
    }
}
