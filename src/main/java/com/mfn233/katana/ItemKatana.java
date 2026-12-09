package com.mfn233.katana;

import com.google.common.collect.Multimap;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemSword;

/**
 * 武士刀。行为与 {@link ItemSword} 完全一致，只改两个战斗属性。
 *
 * <p>数值口径和原版一致：属性修饰符里的攻击力要**比面板显示少 1.0**
 * （玩家基础攻击力是 1.0）。所以构造参数传的是面板值，内部减掉 1。
 *
 * @see ModItems 里五把刀的具体数值
 */
public class ItemKatana extends ItemSword {

    /** 攻击力属性修饰符的值（面板伤害 = 该值 + 1.0） */
    private final float damageModifier;

    /** 面板攻速。原版剑是 1.6，玩家基础攻速 4.0，所以修饰符 = 面板 - 4.0 */
    private final float attackSpeed;

    public ItemKatana(ToolMaterial material, float totalDamage, float attackSpeed) {
        super(material);
        this.damageModifier = totalDamage - 1.0F;
        this.attackSpeed = attackSpeed;
        this.setCreativeTab(CreativeTabs.COMBAT);
    }

    @Override
    public Multimap<String, AttributeModifier> getItemAttributeModifiers(EntityEquipmentSlot slot) {
        Multimap<String, AttributeModifier> map = super.getItemAttributeModifiers(slot);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            // ItemSword 已经按材质塞了一份，先清掉再按武士刀的数值放回去
            map.removeAll(SharedMonsterAttributes.ATTACK_DAMAGE.getName());
            map.removeAll(SharedMonsterAttributes.ATTACK_SPEED.getName());
            map.put(SharedMonsterAttributes.ATTACK_DAMAGE.getName(),
                    new AttributeModifier(ATTACK_DAMAGE_MODIFIER, "Weapon modifier", this.damageModifier, 0));
            map.put(SharedMonsterAttributes.ATTACK_SPEED.getName(),
                    new AttributeModifier(ATTACK_SPEED_MODIFIER, "Weapon modifier", this.attackSpeed - 4.0D, 0));
        }
        return map;
    }
}
