package com.ltf.snowmammoth.sounds;

import com.ltf.snowmammoth.AdvancedMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OshawottSoundEvents {

    // 创建一个延迟注册器，用于注册 SoundEvent 类型的对象
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, AdvancedMod.MOD_ID);

    // 初始化方法，在模组启动时被调用，用于向事件总线注册音效
    public static void init(IEventBus iEventBus) {
        SOUND_EVENTS.register(iEventBus);
    }


    public static final RegistryObject<SoundEvent> Oshawott_AMBIENT = SOUND_EVENTS.register("oshawott_ambient",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AdvancedMod.MOD_ID, "oshawott_ambient")));


    public static final RegistryObject<SoundEvent> Oshawott_DEATH = SOUND_EVENTS.register("oshawott_death",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AdvancedMod.MOD_ID, "oshawott_death")));


    public static final RegistryObject<SoundEvent> Oshawott_HURT = SOUND_EVENTS.register("oshawott_hurt",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AdvancedMod.MOD_ID, "oshawott_hurt")));


    public static final RegistryObject<SoundEvent> Oshawott_ATTACK = SOUND_EVENTS.register("oshawott_attack",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(AdvancedMod.MOD_ID, "oshawott_attack")));
}