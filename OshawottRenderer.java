package com.ltf.snowmammoth.entities.client.renderer;

import com.ltf.snowmammoth.AdvancedMod;
import com.ltf.snowmammoth.entities.client.model.OshawottModel;
import com.ltf.snowmammoth.world.entity.animal.oshawott.Oshawott;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class OshawottRenderer extends MobRenderer<Oshawott, OshawottModel<Oshawott>> {
    public OshawottRenderer(EntityRendererProvider.Context pContext){
        super(pContext,new OshawottModel<Oshawott>(
                pContext.bakeLayer(OshawottModel.OSHAWOTT_LAYER)
        ),0.77f);
    }

    @Override
    public ResourceLocation getTextureLocation(Oshawott pEntity) {
        return new ResourceLocation(AdvancedMod.MOD_ID,
                "textures/entity/caizhi/oshawott.png");
    }

    @Override
    protected void renderNameTag(Oshawott pEntity, Component pDisplayName, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()){
            pPoseStack.scale(0.5f,0.5f,0.5f);
        }
        super.renderNameTag(pEntity, pDisplayName, pPoseStack, pBuffer, pPackedLight);
    }
}
