package com.ltf.snowmammoth.item;

import com.ltf.snowmammoth.AdvancedMod;
import com.ltf.snowmammoth.world.entity.EntityTypeRegister;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OshawottEgg {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AdvancedMod.MOD_ID);
    public static void init(IEventBus iEventBus) {
        ITEMS.register(iEventBus);
    }
    public static final RegistryObject<Item> OSHAWOTT_SPAWN_EGG =
            ITEMS.register("oshawott_spawn_egg", () ->
                    new ForgeSpawnEggItem(
                            EntityTypeRegister.OSHAWOTT,   // 对应的实体类型
                            0x9d7044,                          // 背景色（深棕）
                            0x5c3e35,                          // 高亮色（暗红）
                            new Item.Properties()              // 物品属性（如堆叠数、耐久等）
                    )
            );
}
