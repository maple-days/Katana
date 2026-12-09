package com.mfn233.katana;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 客户端专用：给五个物品注册物品模型（{@code inventory} 变体）。
 *
 * <p>这个类只在客户端被 {@link KatanaMod#preInit} 调用，服务端不会加载到它，
 * 所以里面的客户端类引用不会在专用服务器上炸。
 */
@SideOnly(Side.CLIENT)
public final class ClientRegistry {

    private ClientRegistry() {
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.register(new ClientRegistry());
    }

    @SubscribeEvent
    public void onModelRegistry(ModelRegistryEvent event) {
        for (Item item : ModItems.all()) {
            ModelLoader.setCustomModelResourceLocation(item, 0,
                    new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
    }
}
