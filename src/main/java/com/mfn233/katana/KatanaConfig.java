package com.mfn233.katana;

import net.minecraftforge.common.config.Configuration;

import java.io.File;

/**
 * 模组配置，落在 {@code config/katana.cfg}。
 *
 * <p>目前只有一个开关：与 SlashBlade 的包鞘联动。
 */
public final class KatanaConfig {

    private static final String CATEGORY = "integration";

    /** 是否允许用「鞘 + 耀魂碎片」把武士刀包成露台系列（需要装 SlashBlade） */
    public static boolean slashBladeIntegration = true;

    private KatanaConfig() {
    }

    public static void load(File file) {
        Configuration config = new Configuration(file);
        config.load();

        slashBladeIntegration = config.getBoolean(
                "slashBladeIntegration", CATEGORY, true,
                "允许用「鞘 + 耀魂碎片」把武士刀包成拔刀剑的露台系列。需要安装 SlashBlade。\n"
                        + "Wrap katanas into SlashBlade's Rodai series with a scabbard and a proud soul. Requires SlashBlade.");

        if (config.hasChanged()) {
            config.save();
        }
    }
}
