<p align="center">
  <a href="https://github.com/maple-days"><img src="https://github.com/maple-days.png?size=96" width="56" alt="Maple Days"></a>
</p>

<p align="center">
  <sub><b>Maple Days</b> · 《打脸日常》整合包 Mod · Minecraft 1.12.2</sub>
</p>

# Katana

五把基础武士刀：木、石、铁、金、钻石。数值比原版同材质剑**伤害略低、攻速略高**，
并可与 **SlashBlade** 联动，用「鞘 + 耀魂碎片」包鞘成露台系列。

灵感来自 **Balkon's WeaponMod**；贴图全部原创。

## 物品

| 物品 | 伤害 | 攻速 | 耐久 |
|---|---|---|---|
| 木武士刀 | 3.5 | 1.8 | 59 |
| 石武士刀 | 4.5 | 1.8 | 131 |
| 铁武士刀 | 5.5 | 1.8 | 250 |
| 金武士刀 | 3.5 | 1.8 | 32 |
| 钻石武士刀 | 6.5 | 1.8 | 1561 |

对照原版剑（伤害 4 / 5 / 6 / 4 / 7，攻速统一 1.6）：伤害各低 0.5，攻速从 1.6 提到 1.8。
耐久、附魔能力、挖掘等级沿用同材质原版剑。

## 合成

三格斜线，2 份材料 + 1 根木棍，成本与原版对应剑相同：

```
  . . X        X = 对应材料
  . X .        S = 木棍
  S . .
```

| 武士刀 | 材料 |
|---|---|
| 木 | 任意木板（`plankWood` 矿物词典） |
| 石 | 圆石 |
| 铁 | 铁锭 |
| 金 | 金锭 |
| 钻石 | 钻石 |

## 与 SlashBlade 的联动

安装 [SlashBlade](https://github.com/flammpfeil/SlashBlade) 后，用 SlashBlade **自带**的包鞘配方
即可把武士刀包成露台系列：

```
  . . 耀魂碎片
  . 鞘 .
  武士刀 . .
```

| 武士刀 | 产物 | 基础攻击力 |
|---|---|---|
| 木武士刀 | 「击柝」露台 | 2.0 |
| 石武士刀 | 「锐岩」露台 | 4.0 |
| 铁武士刀 | 利刀「铁」露台 | 6.0 |
| 金武士刀 | 宝刀「山吹」露台 | 2.0 |
| 钻石武士刀 | 名刀「金刚」露台 | 8.0 |

外观沿用 SlashBlade 包里现成的 `Balkon*` 贴图，与原 Balkon 联动一致。

### 怎么关掉

联动开关在 `config/katana.cfg`：

```ini
integration {
    B:slashBladeIntegration=true
}
```

改成 `false` 后武士刀不再能包鞘（SlashBlade 的配方仍在，只是不认识这五把刀）。
没装 SlashBlade 时这项配置没有任何效果。

## 语言

`en_us` / `zh_cn` / `ja_jp` 三种，物品名与露台系列名都已本地化。

## 兼容性

| 项 | 值 |
|---|---|
| Minecraft | 1.12.2 |
| 加载器 | Forge 14.23.5.2847+ / Cleanroom |
| 前置 | 无（SlashBlade 为**可选**，`after:flammpfeil.slashblade`） |
| 环境 | 客户端 + 服务端 |

## 构建

编译期需要 SlashBlade 本体做可选依赖，放进 `libs/slashblade.jar`（不入库）：

```bash
./gradlew build
# 产物：build/libs/Katana-<version>.jar
```

## 已知限制

**JEI 的物品列表里没有露台系列这个独立条目。**

它们不是注册出来的物品，而是「鞘 + 武士刀」合成出来的、带 NBT 的 `slashbladeWrapper` 变体。
JEI 只索引注册过的 NBT 子类型（SlashBlade 登记了 24 个，其中不含用我们这几把刀包出来的结果），
所以按名字搜不到它们。

**不影响使用**：在 JEI 里对武士刀按「用途」就能看到对应的包鞘配方；合成出来的刀，
名字、外观、数值都正常。只是它不会作为独立条目出现在 JEI 的物品搜索里。

## 致谢与许可

| 对象 | 许可 |
|---|---|
| 代码 | **MIT**，见 [LICENSE](LICENSE) |
| 贴图（`assets/katana/textures/items/*.png`） | **CC BY-NC-SA 4.0**，作者 MFn233 |
| 灵感来源 | [Balkon's WeaponMod](https://www.curseforge.com/minecraft/mc-mods/balkons-weaponmod) |

贴图可自由转载、修改，但需署名、非商业使用、并以相同方式共享。
