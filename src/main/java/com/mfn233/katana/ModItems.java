package com.mfn233.katana;

import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 五把基础武士刀。
 *
 * <p>数值参考原版对应的剑，伤害略低、攻速略高（原版剑统一 1.6 攻速）：
 *
 * <pre>
 * 材质   原版剑伤害   武士刀伤害   武士刀攻速   耐久
 * 木        4.0          3.5          1.8        59
 * 石        5.0          4.5          1.8       131
 * 铁        6.0          5.5          1.8       250
 * 金        4.0          3.5          1.8        32
 * 钻石      7.0          6.5          1.8      1561
 * </pre>
 *
 * 耐久、附魔能力、挖掘等级全部沿用对应的 {@link Item.ToolMaterial}，与同材质原版剑一致。
 */
public final class ModItems {

    public static final List<Item> ALL = new ArrayList<Item>();

    public static final ItemKatana WOOD_KATANA = katana("wood_katana", Item.ToolMaterial.WOOD, 3.5F, 1.8F);
    public static final ItemKatana STONE_KATANA = katana("stone_katana", Item.ToolMaterial.STONE, 4.5F, 1.8F);
    public static final ItemKatana IRON_KATANA = katana("iron_katana", Item.ToolMaterial.IRON, 5.5F, 1.8F);
    public static final ItemKatana GOLD_KATANA = katana("gold_katana", Item.ToolMaterial.GOLD, 3.5F, 1.8F);
    public static final ItemKatana DIAMOND_KATANA = katana("diamond_katana", Item.ToolMaterial.DIAMOND, 6.5F, 1.8F);

    private ModItems() {
    }

    private static ItemKatana katana(String name, Item.ToolMaterial material, float totalDamage, float attackSpeed) {
        ItemKatana item = new ItemKatana(material, totalDamage, attackSpeed);
        item.setRegistryName(Tags.MOD_ID, name);
        item.setTranslationKey(Tags.MOD_ID + "." + name);
        ALL.add(item);
        return item;
    }

    /** 只读视图，给客户端注册模型用 */
    public static List<Item> all() {
        return Collections.unmodifiableList(ALL);
    }
}
