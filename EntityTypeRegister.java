package com.ltf.snowmammoth.world.entity;

import com.ltf.snowmammoth.AdvancedMod;
import com.ltf.snowmammoth.world.entity.animal.oshawott.Oshawott;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EntityTypeRegister {

        public static DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, AdvancedMod.MOD_ID);
        public static void init(IEventBus iEventBus){ENTITY_TYPES.register(iEventBus);}
        public static final RegistryObject<EntityType<Oshawott>> OSHAWOTT = ENTITY_TYPES.register("oshawott",
                () -> EntityType.Builder.of(Oshawott::new, MobCategory.CREATURE)
                        .sized(0.6F, 1.8F)
                        .build("oshawott"));
}
