package com.mfn233.katana;

import net.minecraft.item.Item;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Katana —— 五把基础武士刀（木 / 石 / 铁 / 金 / 钻石），以及与 SlashBlade 的包鞘联动。
 *
 * <p>数值参考原版对应的剑，但**伤害略低、攻速略高**，见 {@link ModItems}。
 *
 * <p>注册方式：本类在构造时把自己挂到 {@code MinecraftForge.EVENT_BUS}。
 * 1.12.2 的 {@code RegistryEvent} 就是在这条总线上发出的
 * （{@code GameData.fireRegistryEvents} 里直接 {@code MinecraftForge.EVENT_BUS.post}）。
 *
 * <p>SlashBlade 是**可选**前置：{@code dependencies = "after:..."} 只保证装了它时本 mod 在其后加载，
 * 没装也照常工作，只是包鞘联动不可用。
 */
@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        dependencies = "after:flammpfeil.slashblade",
        acceptableRemoteVersions = "*")
public class KatanaMod {

    public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);

    /** SlashBlade 的 mod id */
    private static final String SLASHBLADE = "flammpfeil.slashblade";

    public KatanaMod() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        KatanaConfig.load(event.getSuggestedConfigurationFile());
        if (event.getSide() == Side.CLIENT) {
            ClientRegistry.register();
        }
        LOGGER.info("{} loaded: {} katanas", Tags.MOD_NAME, ModItems.ALL.size());
    }

    @SubscribeEvent
    public void onRegisterItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(ModItems.ALL.toArray(new Item[0]));
    }

    /**
     * 包鞘联动：只在配置开启且装了 SlashBlade 时注册。
     *
     * <p>配方注册发生在 init 阶段（{@code RegistryEvent.Register<IRecipe>}），
     * 此时 SlashBlade 的 {@code wrapBlade} 早已就绪（它在 preInit 里注册）。
     */
    @SubscribeEvent
    public void onRegisterRecipes(RegistryEvent.Register<IRecipe> event) {
        if (!KatanaConfig.slashBladeIntegration) {
            LOGGER.info("SlashBlade integration disabled in config/katana.cfg, skipping wrap recipes");
            return;
        }
        if (!Loader.isModLoaded(SLASHBLADE)) {
            LOGGER.info("SlashBlade not installed, wrap recipes skipped");
            return;
        }
        // 这个类的字节码里有 SlashBlade 的类型引用，必须等确认装了 SlashBlade 再触碰。
        // 外面再包一层兜底：联动万一在某个环境下注册失败，只禁用联动，不能让游戏起不来。
        try {
            SlashBladeIntegration.registerRecipes(event);
            LOGGER.info("SlashBlade integration enabled: 5 wrap recipes registered");
        } catch (Throwable t) {
            LOGGER.error("SlashBlade integration failed to register, wrap recipes are disabled", t);
        }
    }
}
