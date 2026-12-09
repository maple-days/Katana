package com.mfn233.katana;

import mods.flammpfeil.slashblade.SlashBlade;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;

/**
 * 与 SlashBlade 的联动：用「鞘 + 耀魂碎片 + 武士刀」做出露台系列。
 *
 * <h2>为什么 NBT 是手写的</h2>
 * 直接调用 SlashBlade 的 {@code ItemSlashBlade.getItemTagCompound} 等方法，会在本 mod
 * 注册配方时触发 {@code ItemSlashBlade} 的链接，而它会解析 SlashBlade 自己的
 * {@code entity/selector/EntitySelectorAttackable} —— 那个类 implements
 * {@code net.minecraft.command.IEntitySelector}，而 1.12.2 里**没有这个接口**
 * （只有 {@code EntitySelector} 类），于是当场：
 *
 * <pre>
 * java.lang.NoClassDefFoundError: net/minecraft/command/IEntitySelector
 *     at com.mfn233.katana.SlashBladeIntegration.buildWrappedBlade
 * </pre>
 *
 * 所以这里只用 {@code SlashBlade.wrapBlade} 这个字段（拿到底层物品）和
 * {@code SlashBlade.findItemStack}（拿耀魂碎片），NBT 直接按 SlashBlade 的键名写：
 *
 * <ul>
 *   <li>{@code WrapItem} —— 被包进去的刀，{@code ItemStack#writeToNBT}</li>
 *   <li>{@code CurrentItemName} —— {@code wrap.katana.&lt;刀名&gt;}，决定显示名</li>
 *   <li>{@code TextureName} —— SlashBlade 的 {@code model/&lt;名字&gt;.png}</li>
 *   <li>{@code BaseAttackModifier} —— 基础攻击力</li>
 * </ul>
 *
 * 不写 {@code display.Name}，所以 {@code item.wrap.katana.<刀名>.name} 的语言文本会生效。
 *
 * <h2>为什么配方用原生 {@link ShapedRecipes} 而不是自定义子类</h2>
 * JEI 是按配方对象的**具体类**挑选展示器的；自定义子类经常匹配不上，整条配方就被跳过
 * （SlashBlade 自带的 {@code RecipeWrapBlade} 也是子类，同样不在 JEI 里）。
 * 用原生 {@code ShapedRecipes} 实例，JEI 一定会当成普通有序合成显示。
 * 代价是合成时用固定产出、不再把输入刀的耐久/附魔带过去 —— 与 SlashBlade 的样本思路一致。
 */
public final class SlashBladeIntegration {

    static final String TAG_WRAP_ITEM = "WrapItem";
    private static final String TAG_CURRENT_ITEM_NAME = "CurrentItemName";
    private static final String TAG_TEXTURE_NAME = "TextureName";
    private static final String TAG_BASE_ATTACK_MODIFIER = "BaseAttackModifier";

    private SlashBladeIntegration() {
    }

    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        register(event, "wood_katana", ModItems.WOOD_KATANA, "BalkonWood", 2.0F);
        register(event, "stone_katana", ModItems.STONE_KATANA, "BalkonStone", 4.0F);
        register(event, "iron_katana", ModItems.IRON_KATANA, "BalkonIron", 6.0F);
        register(event, "diamond_katana", ModItems.DIAMOND_KATANA, "BalkonDiamond", 8.0F);
        register(event, "gold_katana", ModItems.GOLD_KATANA, "BalkonGold", 2.0F);
    }

    private static void register(RegistryEvent.Register<IRecipe> event, String suffix, Item katana,
                                 String textureName, float baseAttack) {
        ItemStack katanaStack = new ItemStack(katana);
        ItemStack sample = buildWrappedBlade(katanaStack, textureName, baseAttack);

        // 形状：耀魂碎片在 (2,0)、鞘在 (1,1)、武士刀在 (0,2)
        NonNullList<Ingredient> ingredients = NonNullList.from(Ingredient.EMPTY,
                Ingredient.EMPTY, Ingredient.EMPTY, proudSoulIngredient(),
                Ingredient.EMPTY, scabbardIngredient(), Ingredient.EMPTY,
                Ingredient.fromStacks(katanaStack), Ingredient.EMPTY, Ingredient.EMPTY);

        ShapedRecipes recipe = new ShapedRecipes(Tags.MOD_ID, 3, 3, ingredients, sample);
        recipe.setRegistryName(new ResourceLocation(Tags.MOD_ID, "wrap_" + suffix));
        event.getRegistry().register(recipe);
    }

    /** 耀魂碎片：SlashBlade 的 proudsoul */
    static Ingredient proudSoulIngredient() {
        return Ingredient.fromStacks(SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.ProudSoulStr, 1));
    }

    /** 空的鞘（ItemSlashBladeWrapper） */
    static Ingredient scabbardIngredient() {
        return Ingredient.fromStacks(new ItemStack(SlashBlade.wrapBlade, 1, 0));
    }

    /** 把刀包进鞘，只写 SlashBlade 认的那几个 NBT 键，不碰它的物品类 */
    public static ItemStack buildWrappedBlade(ItemStack katana, String textureName, float baseAttack) {
        ItemStack out = new ItemStack(SlashBlade.wrapBlade, 1, 0);

        NBTTagCompound wrapTag = new NBTTagCompound();
        katana.writeToNBT(wrapTag);

        NBTTagCompound tag = new NBTTagCompound();
        tag.setTag(TAG_WRAP_ITEM, wrapTag);

        ResourceLocation inner = katana.getItem().getRegistryName();
        if (inner != null) {
            tag.setString(TAG_CURRENT_ITEM_NAME, "wrap." + inner.toString().replace(':', '.'));
        }
        tag.setString(TAG_TEXTURE_NAME, textureName);
        tag.setFloat(TAG_BASE_ATTACK_MODIFIER, baseAttack);

        out.setTagCompound(tag);
        return out;
    }
}
