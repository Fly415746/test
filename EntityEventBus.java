package com.ltf.snowmammoth.world.entity;

import com.ltf.snowmammoth.AdvancedMod;
import com.ltf.snowmammoth.entities.client.model.OshawottModel;
import com.ltf.snowmammoth.world.entity.animal.oshawott.Oshawott;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class EntityEventBus {
    @Mod.EventBusSubscriber(modid = AdvancedMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public class ClientModEvents {
        @SubscribeEvent
        public static void registerlayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(OshawottModel.OSHAWOTT_LAYER, OshawottModel::createBodyLayer);
        }
    }


    @Mod.EventBusSubscriber(modid = AdvancedMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public class ModEvents {
        @SubscribeEvent
        public static void registerAttribute(EntityAttributeCreationEvent event) {
            event.put(EntityTypeRegister.OSHAWOTT.get(), Oshawott.createAttributes().build());
        }

    }
}
