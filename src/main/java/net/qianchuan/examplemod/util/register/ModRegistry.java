package net.qianchuan.examplemod.util.register;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.numbers.NumberFormatType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.dialog.action.Action;
import net.minecraft.server.dialog.body.DialogBody;
import net.minecraft.server.dialog.input.InputControl;
import net.minecraft.server.level.TicketType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.StatType;
import net.minecraft.util.valueproviders.FloatProviderType;
import net.minecraft.util.valueproviders.IntProviderType;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.animal.ChickenVariant;
import net.minecraft.world.entity.animal.CowVariant;
import net.minecraft.world.entity.animal.PigVariant;
import net.minecraft.world.entity.animal.frog.FrogVariant;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.entity.schedule.Schedule;
import net.minecraft.world.entity.variant.SpawnCondition;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentLocationBasedEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import net.minecraft.world.item.enchantment.providers.EnchantmentProvider;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.PositionSourceType;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSizeType;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacerType;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorPreset;
import net.minecraft.world.level.levelgen.heightproviders.HeightProviderType;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasBinding;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.rule.blockentity.RuleBlockEntityModifierType;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryType;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.level.storage.loot.providers.nbt.LootNbtProviderType;
import net.minecraft.world.level.storage.loot.providers.number.LootNumberProviderType;
import net.minecraft.world.level.storage.loot.providers.score.LootScoreProviderType;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.registries.*;
import net.qianchuan.examplemod.advancement.predicate.ExampleEntitySubPredicate;
import net.qianchuan.examplemod.advancement.trigger.ExampleTrigger;
import net.qianchuan.examplemod.block.ExampleSensor;
import net.qianchuan.examplemod.block.blockentity.ExampleBlockEntity;
import net.qianchuan.examplemod.command.ExampleCommandArgument;
import net.qianchuan.examplemod.component.ExampleDataComponentPredicate;
import net.qianchuan.examplemod.effect.ExampleMobEffect;
import net.qianchuan.examplemod.enchantment.ExampleEnchantmentEntityEffect;
import net.qianchuan.examplemod.enchantment.ExampleEnchantmentProvider;
import net.qianchuan.examplemod.enchantment.ExampleEnchantmentValue;
import net.qianchuan.examplemod.entity.ExampleSpawnCondition;
import net.qianchuan.examplemod.entity.animal.ExampleAnimal;
import net.qianchuan.examplemod.entity.monster.ExampleMonster;
import net.qianchuan.examplemod.gametest.ExampleTestEnvironment;
import net.qianchuan.examplemod.gametest.ExampleTestInstance;
import net.qianchuan.examplemod.item.*;
import net.qianchuan.examplemod.loot.ExampleLootFunction;
import net.qianchuan.examplemod.loot.ExampleLootItemCondition;
import net.qianchuan.examplemod.loot.ExampleLootNbtProvider;
import net.qianchuan.examplemod.menu.ExampleMenu;
import net.qianchuan.examplemod.network.ExampleFormat;
import net.qianchuan.examplemod.recipe.ExampleRecipeDisplay;
import net.qianchuan.examplemod.server.ExampleInput;
import net.qianchuan.examplemod.util.ExampleFloatProvider;
import net.qianchuan.examplemod.util.ExampleHeightProvider;
import net.qianchuan.examplemod.util.ExampleIntProvider;
import net.qianchuan.examplemod.util.ExampleRegistry;
import net.qianchuan.examplemod.world.ExampleBlockPredicate;
import net.qianchuan.examplemod.world.ExamplePositionSource;
import net.qianchuan.examplemod.world.biome.ExampleBiomeSource;
import net.qianchuan.examplemod.world.carver.ExampleWorldCarver;
import net.qianchuan.examplemod.world.carver.ExampleWorldCarverConfiguration;
import net.qianchuan.examplemod.world.chunk.ExampleChunkGenerator;
import net.qianchuan.examplemod.world.feature.ExampleBlockStateProvider;
import net.qianchuan.examplemod.world.feature.ExampleFeature;
import net.qianchuan.examplemod.world.feature.ExampleFeatureConfiguration;
import net.qianchuan.examplemod.world.feature.ExamplePlacementModifier;
import net.qianchuan.examplemod.world.feature.tree.*;
import net.qianchuan.examplemod.world.struture.*;
import net.qianchuan.examplemod.world.struture.test.ExampleTest;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static net.qianchuan.examplemod.ExampleMod.MOD_ID;
import static net.qianchuan.examplemod.item.ExampleToolMaterials.COPPER_MATERIAL;

public class ModRegistry {
    public static final DeferredRegister<Activity> ACTIVITIES = DeferredRegister.create(BuiltInRegistries.ACTIVITY, MOD_ID);
    public static final DeferredHolder<Activity, Activity> EXAMPLE_ACTIVITY = ACTIVITIES.register("example_activity",
            () -> new Activity("example_activity"));
    
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MOD_ID);
    public static final Supplier<AttachmentType<ItemStackHandler>> HANDLER = ATTACHMENT_TYPES.register("handler",
            () -> AttachmentType.serializable(() -> new ItemStackHandler(1)).build());
    public static final Supplier<AttachmentType<Integer>> MANA = ATTACHMENT_TYPES.register("mana",
            () -> AttachmentType.builder(() -> 0).serialize(Codec.INT.fieldOf("mana")).build());
    
    //属性
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, MOD_ID);
    public static final DeferredHolder<Attribute, Attribute> EXAMPLE_ATTRIBUTE = ATTRIBUTES.register("example_attribute",
            () -> new RangedAttribute("attribute.name", 0.0, 0.0, 1024.0));
    
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MOD_ID);
    
    //生物群系源
    public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES = DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends BiomeSource>, MapCodec<ExampleBiomeSource>> EXAMPLE_BIOME_SOURCE = BIOME_SOURCES.register("example_biome_source",
            () -> ExampleBiomeSource.CODEC);
    
    //方块
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    
    //方块实体类型
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MOD_ID);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ExampleBlockEntity>> EXAMPLE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("example_block_entity",
            () -> new BlockEntityType<>(ExampleBlockEntity::new, EXAMPLE_BLOCK.get()));
    
    //方块谓词：匹配方块/匹配方块标签/匹配流体/方块的某个方向具有完整的方块支撑表面/方块是否为固体方块/方块是否为可替代方块/方块是否可以放置在指定位置/Y轴坐标在世界界限内/任一谓词成功时即成功/所有谓词成功时才成功/不满足某个方块谓词/永远成功/是否没有任何可碰撞的实体
    public static final DeferredRegister<BlockPredicateType<?>> BLOCK_PREDICATE_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_PREDICATE_TYPE, MOD_ID);
    public static final DeferredHolder<BlockPredicateType<?>, BlockPredicateType<ExampleBlockPredicate>> EXAMPLE_BLOCK_PREDICATE = BLOCK_PREDICATE_TYPES.register("example_block_predicate",
            () -> () -> ExampleBlockPredicate.CODEC);
    
    //方块状态提供器
    public static final DeferredRegister<BlockStateProviderType<?>> BLOCK_STATE_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCKSTATE_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<BlockStateProviderType<?>, BlockStateProviderType<ExampleBlockStateProvider>> EXAMPLE_BLOCK_STATE_PROVIDER = BLOCK_STATE_PROVIDER_TYPES.register("example_block_state_provider",
            () -> new BlockStateProviderType<>(ExampleBlockStateProvider.CODEC));
    
    //方块类型（未使用）
    public static final DeferredRegister<MapCodec<? extends Block>> BLOCK_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_TYPE, MOD_ID);
    
    //区块生成器类型
    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS = DeferredRegister.create(BuiltInRegistries.CHUNK_GENERATOR, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends ChunkGenerator>, MapCodec<ExampleChunkGenerator>> EXAMPLE_GENERATOR = CHUNK_GENERATORS.register("empty",
            () -> ExampleChunkGenerator.CODEC);
    
    //区块状态：空/结构开始/结构引用/生物群系/噪声生成/地表规则/洞穴雕刻/地物放置/初始化光照/光照/初始生物生成/完全
    public static final DeferredRegister<ChunkStatus> CHUNK_STATUSES = DeferredRegister.create(BuiltInRegistries.CHUNK_STATUS, MOD_ID);
    
    //消耗使用效果类型
    public static final DeferredRegister<ConsumeEffect.Type<?>> CONSUME_EFFECT_TYPES = DeferredRegister.create(BuiltInRegistries.CONSUME_EFFECT_TYPE, MOD_ID);
    public static final DeferredHolder<ConsumeEffect.Type<?>, ConsumeEffect.Type<ExampleConsumeEffect>> EXAMPLE_CONSUME_EFFECT = CONSUME_EFFECT_TYPES.register("example_consume_effect",
            () -> new ConsumeEffect.Type<>(ExampleConsumeEffect.CODEC, ExampleConsumeEffect.STREAM_CODEC));
    
    //命令参数
    public static final DeferredRegister<ArgumentTypeInfo<?, ?>> COMMAND_ARGUMENT_TYPES = DeferredRegister.create(BuiltInRegistries.COMMAND_ARGUMENT_TYPE, MOD_ID);
    public static final DeferredHolder<ArgumentTypeInfo<?, ?>, SingletonArgumentInfo<ExampleCommandArgument>> EXAMPLE_COMMAND_ARGUMENT = COMMAND_ARGUMENT_TYPES.register("example_command_argument",
            () -> ArgumentTypeInfos.registerByClass(ExampleCommandArgument.class, SingletonArgumentInfo.contextFree(ExampleCommandArgument::new)));
    
    //数据组件类型
    public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MOD_ID);
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Float>> EXAMPLE_DATA_COMPONENT = DATA_COMPONENTS.register("example_data_component",
            () -> DataComponentType.<Float>builder().persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT).build());
    
    //数据组件谓词类型
    public static final DeferredRegister<DataComponentPredicate.Type<?>> DATA_COMPONENT_PREDICATE_TYPES = DeferredRegister.create(BuiltInRegistries.DATA_COMPONENT_PREDICATE_TYPE, MOD_ID);
    public static final DeferredHolder<DataComponentPredicate.Type<?>, DataComponentPredicate.Type<ExampleDataComponentPredicate>> EXAMPLE_DATA_COMPONENT_PREDICATE = DATA_COMPONENT_PREDICATE_TYPES.register("example_data_component_predicate",
            () -> new DataComponentPredicate.Type<>(ExampleDataComponentPredicate.CODEC));
    
    //饰纹陶罐陶片图案类型
    public static final DeferredRegister<DecoratedPotPattern> DECORATED_POT_PATTERNS = DeferredRegister.create(BuiltInRegistries.DECORATED_POT_PATTERN, MOD_ID);
    
    //密度函数类型
    public static final DeferredRegister<MapCodec<? extends DensityFunction>> DENSITY_FUNCTION_TYPES = DeferredRegister.create(BuiltInRegistries.DENSITY_FUNCTION_TYPE, MOD_ID);
    
    //对话框操作类型
    public static final DeferredRegister<MapCodec<? extends Action>> DIALOG_ACTION_TYPES = DeferredRegister.create(BuiltInRegistries.DIALOG_ACTION_TYPE, MOD_ID);
   
    //对话框主体类型
    public static final DeferredRegister<MapCodec<? extends DialogBody>> DIALOG_BODY_TYPES = DeferredRegister.create(BuiltInRegistries.DIALOG_BODY_TYPE, MOD_ID);
  
    //对话框类型
    public static final DeferredRegister<MapCodec<? extends Dialog>> DIALOG_TYPES = DeferredRegister.create(BuiltInRegistries.DIALOG_TYPE, MOD_ID);
    
    //魔咒效果组件类型
    public static final DeferredRegister<DataComponentType<?>> ENCHANTMENT_EFFECT_COMPONENT_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, MOD_ID);
    
    //魔咒实体效果类型
    public static final DeferredRegister<MapCodec<? extends EnchantmentEntityEffect>> ENCHANTMENT_ENTITY_EFFECT_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends EnchantmentEntityEffect>, MapCodec<ExampleEnchantmentEntityEffect>> EXAMPLE_ENCHANTMENT_ENTITY_EFFECT = ENCHANTMENT_ENTITY_EFFECT_TYPES.register("example_enchantment_entity_effect",
            () -> ExampleEnchantmentEntityEffect.CODEC);
    
    //魔咒等级依赖函数类型
    public static final DeferredRegister<MapCodec<? extends LevelBasedValue>> ENCHANTMENT_LEVEL_BASED_VALUE_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_LEVEL_BASED_VALUE_TYPE, MOD_ID);
    
    //魔咒位置依赖效果类型
    public static final DeferredRegister<MapCodec<? extends EnchantmentLocationBasedEffect>> ENCHANTMENT_LOCATION_BASED_EFFECT_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_LOCATION_BASED_EFFECT_TYPE, MOD_ID);
    
    
    //魔咒提供器类型
    public static final DeferredRegister<MapCodec<? extends EnchantmentProvider>> ENCHANTMENT_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends EnchantmentProvider>, MapCodec<ExampleEnchantmentProvider>> EXAMPLE_ENCHANTMENT_PROVIDER_TYPE = ENCHANTMENT_PROVIDER_TYPES.register("example_enchantment_provider",
            () -> ExampleEnchantmentProvider.CODEC);
    
    //魔咒值依赖效果类型
    public static final DeferredRegister<MapCodec<? extends EnchantmentValueEffect>> ENCHANTMENT_VALUE_EFFECT_TYPES = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_VALUE_EFFECT_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends EnchantmentValueEffect>, MapCodec<ExampleEnchantmentValue>> EXAMPLE_ENCHANTMENT_VALUE_EFFECT = ENCHANTMENT_VALUE_EFFECT_TYPES.register("example_enchantment_value_effect",
            () -> ExampleEnchantmentValue.CODEC);
    
    //实体
    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(MOD_ID);
    public static final DeferredHolder<EntityType<?>, EntityType<ExampleMonster>> EXAMPLE_MOB = ENTITIES.register("example_monster",
            () -> EntityType.Builder.of(ExampleMonster::new, MobCategory.MONSTER).sized(2.0f, 0.7f).build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_mob"))));
    public static final DeferredHolder<EntityType<?>, EntityType<ExampleAnimal>> EXAMPLE_ANIMAL = ENTITIES.register("example_animal",
            () -> EntityType.Builder.of(ExampleAnimal::new, MobCategory.AMBIENT).sized(0.8f, 0.8f).build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_animal"))));
    //实体子谓词类型
    public static final DeferredRegister<MapCodec<? extends EntitySubPredicate>> ENTITY_SUB_PREDICATE_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_SUB_PREDICATE_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends EntitySubPredicate>, MapCodec<ExampleEntitySubPredicate>> EXAMPLE_ENTITY_SUB_PREDICATE = ENTITY_SUB_PREDICATE_TYPES.register("example_entity_sub_predicate",
            () -> ExampleEntitySubPredicate.CODEC);
    
    //地物类型
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(BuiltInRegistries.FEATURE, MOD_ID);
    public static final DeferredHolder<Feature<?>, Feature<ExampleFeatureConfiguration>> EXAMPLE_FEATURE = FEATURES.register("example_feature",
            () -> new ExampleFeature(ExampleFeatureConfiguration.CODEC));
    
    //树地物中最小空间要求数据定义类型
    public static final DeferredRegister<FeatureSizeType<?>> FEATURE_SIZE_TYPES = DeferredRegister.create(BuiltInRegistries.FEATURE_SIZE_TYPE, MOD_ID);
    public static final DeferredHolder<FeatureSizeType<?>, FeatureSizeType<ExampleFeatureSize>> EXAMPLE_FEATURE_SIZE_TYPE = FEATURE_SIZE_TYPES.register("example_feature_size",
            () -> new FeatureSizeType<>(ExampleFeatureSize.CODEC));
    
    //浮点数类型：常量/均匀分布/正态分布/梯形分布
    public static final DeferredRegister<FloatProviderType<?>> FLOAT_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.FLOAT_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<FloatProviderType<?>, FloatProviderType<ExampleFloatProvider>> EXAMPLE_FLOAT_PROVIDER_TYPE = FLOAT_PROVIDER_TYPES.register("example_float_provider",
            () -> () -> ExampleFloatProvider.CODEC);
    
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, MOD_ID);
    public static final DeferredHolder<FluidType, FluidType> EXAMPLE_FLUID_TYPE = FLUID_TYPES.register("example_fluid_type",
            () -> new FluidType(FluidType.Properties.create().density(1000).viscosity(1000).temperature(300)));
    
    //流体类型
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, MOD_ID);
    
    //树叶放置器
    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPES = DeferredRegister.create(BuiltInRegistries.FOLIAGE_PLACER_TYPE, MOD_ID);
    public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<ExampleFoliagePlacer>> EXAMPLE_FOLIAGE_PLACER_TYPE = FOLIAGE_PLACER_TYPES.register("example_foliage_placer",
            () -> new FoliagePlacerType<>(ExampleFoliagePlacer.CODEC));
    
    //游戏事件
    public static final DeferredRegister<GameEvent> GAME_EVENTS = DeferredRegister.create(BuiltInRegistries.GAME_EVENT, MOD_ID);
    public static final DeferredHolder<GameEvent, GameEvent> EXAMPLE_GAME_EVENT = GAME_EVENTS.register("example_game_event",
            () -> new GameEvent(16));
    
    //高度提供器：恒定/均匀/偏向底部/更加偏向底部/梯形分布/加权列表
    public static final DeferredRegister<HeightProviderType<?>> HEIGHT_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.HEIGHT_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<HeightProviderType<?>, HeightProviderType<ExampleHeightProvider>> EXAMPLE_HEIGHT_PROVIDER_TYPE = HEIGHT_PROVIDER_TYPES.register("example_height_provider",
            () -> () -> ExampleHeightProvider.CODEC);
    
    public static final DeferredRegister<IngredientType<?>> INGREDIENT_TYPES = DeferredRegister.create(NeoForgeRegistries.INGREDIENT_TYPES, MOD_ID);
    //对话框输入控件类型
    public static final DeferredRegister<MapCodec<? extends InputControl>> INPUT_CONTROL_TYPES = DeferredRegister.create(BuiltInRegistries.INPUT_CONTROL_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends InputControl>, MapCodec<ExampleInput>> EXAMPLE_INPUT_CONTROL_TYPE = INPUT_CONTROL_TYPES.register("example_input_control",
            () -> ExampleInput.MAP_CODEC);
    
    //整数提供器：常量/均匀分布/偏向最小值分布/钳制输入值/正态分布/加权列表
    public static final DeferredRegister<IntProviderType<?>> INT_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.INT_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<IntProviderType<?>, IntProviderType<ExampleIntProvider>>  EXAMPLE_INT_PROVIDER_TYPE = INT_PROVIDER_TYPES.register("example_int_provider",
            () -> () -> ExampleIntProvider.CODEC);
    
    //物品
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", new Item.Properties());
    public static final DeferredItem<EmergencyAidPlatformItem> EMERGENCY_AID_PLATFORM = ITEMS.registerItem("emergency_aid_platform", EmergencyAidPlatformItem::new);
    public static final DeferredItem<GoldenCompassItem> GOLDEN_COMPASS = ITEMS.registerItem("golden_compass", GoldenCompassItem::new);
    public static final DeferredItem<WolfSummonerItem> WOLF_SUMMONER_ITEM = ITEMS.registerItem("wolf_summoner", WolfSummonerItem::new);
    public static final DeferredItem<Item> LIMONITE_HELMET_ITEM = ITEMS.registerItem("limonite_helmet", properties -> new Item(properties.humanoidArmor(ExampleArmorMaterials.LIMONITE, ArmorType.HELMET)));
    public static final DeferredItem<Item> COPPER_SWORD = ITEMS.registerItem("copper_sword", props -> new Item(props.sword(COPPER_MATERIAL, 3, -2.4f)));
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block_item", EXAMPLE_BLOCK);
    
    //战利品表谓词类型
    public static final DeferredRegister<LootItemConditionType> LOOT_ITEM_CONDITION_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, MOD_ID);
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> EXAMPLE_LOOT_ITEM_CONDITION = LOOT_ITEM_CONDITION_TYPES.register("example_loot_item_condition",
            () -> new LootItemConditionType(ExampleLootItemCondition.CODEC));
    
    //物品修饰器类型
    public static final DeferredRegister<LootItemFunctionType<?>> LOOT_ITEM_FUNCTIONS_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_FUNCTION_TYPE, MOD_ID);
    public static final DeferredHolder<LootItemFunctionType<?>, LootItemFunctionType<ExampleLootFunction>> EXAMPLE_LOOT_ITEM_FUNCTION = LOOT_ITEM_FUNCTIONS_TYPES.register("example_loot_function",
            () -> new LootItemFunctionType<>(ExampleLootFunction.CODEC));
    
    //战利品表相关NBT源类型
    public static final DeferredRegister<LootNbtProviderType> LOOT_NBT_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_NBT_PROVIDER_TYPE, MOD_ID);
    public static final DeferredHolder<LootNbtProviderType, LootNbtProviderType> EXAMPLE_LOOT_NBT_PROVIDER = LOOT_NBT_PROVIDER_TYPES.register("example_loot_nbt_provider",
            () -> new LootNbtProviderType(ExampleLootNbtProvider.CODEC));
    
    //战利品表相关数值提供器类型
    public static final DeferredRegister<LootNumberProviderType> LOOT_NUMBER_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_NUMBER_PROVIDER_TYPE, MOD_ID);
    
    //战利品表分数提供器类型
    public static final DeferredRegister<LootScoreProviderType> LOOT_SCORE_PROVIDER_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_SCORE_PROVIDER_TYPE, MOD_ID);
    
    //战利品表抽取项类型
    public static final DeferredRegister<LootPoolEntryType> LOOT_POOL_ENTRY_TYPES = DeferredRegister.create(BuiltInRegistries.LOOT_POOL_ENTRY_TYPE, MOD_ID);
    
    //地图图标类型
    public static final DeferredRegister<MapDecorationType> MAP_DECORATION_TYPES = DeferredRegister.create(BuiltInRegistries.MAP_DECORATION_TYPE, MOD_ID);
    public static final DeferredHolder<MapDecorationType, MapDecorationType> EXAMPLE_MAP_DECORATION_TYPE = MAP_DECORATION_TYPES.register("example_map_decoration",
            () -> new MapDecorationType(ResourceLocation.withDefaultNamespace("example_map_decoration"), false, MapColor.COLOR_LIGHT_GRAY.col, false, true));
    
    //表面规则条件类型
    public static final DeferredRegister<MapCodec<? extends SurfaceRules.ConditionSource>> MATERIAL_CONDITIONS = DeferredRegister.create(BuiltInRegistries.MATERIAL_CONDITION, MOD_ID);
    
    //表面规则类型
    public static final DeferredRegister<MapCodec<? extends SurfaceRules.RuleSource>> MATERIAL_RULES = DeferredRegister.create(BuiltInRegistries.MATERIAL_RULE, MOD_ID);
    
    //生物记忆类型
    public static final DeferredRegister<MemoryModuleType<?>> MEMORY_MODULES_TYPES = DeferredRegister.create(BuiltInRegistries.MEMORY_MODULE_TYPE, MOD_ID);
    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Integer>> EXAMPLE_MEMORY_MODULE_TYPE = MEMORY_MODULES_TYPES.register("example_memory_module",
            () -> new MemoryModuleType<>(Optional.of(Codec.INT)));
    
    //菜单类型
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(BuiltInRegistries.MENU, MOD_ID);
    public static final DeferredHolder<MenuType<?>, MenuType<ExampleMenu>> EXAMPLE_MENU = MENU_TYPES.register("example_menu", () -> new MenuType<>(
            (i, inventory) -> new ExampleMenu(i, inventory, 7), FeatureFlags.DEFAULT_FLAGS));
    
    //状态效果类型
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, MOD_ID);
    public static final Holder<MobEffect> EXAMPLE_MOB_EFFECT = MOB_EFFECTS.register("example_mob_effect",
            () -> new ExampleMobEffect(MobEffectCategory.BENEFICIAL, 0xffffff)
                    .addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "effect.strength"), 2.0, AttributeModifier.Operation.ADD_VALUE));
    
    //记分板分数显示样式类型
    public static final DeferredRegister<NumberFormatType<?>> NUMBER_FORMAT_TYPES = DeferredRegister.create(BuiltInRegistries.NUMBER_FORMAT_TYPE, MOD_ID);
    public static final DeferredHolder<NumberFormatType<?>, NumberFormatType<ExampleFormat>> EXAMPLE_NUMBER_FORMAT = NUMBER_FORMAT_TYPES.register("example_number_format",
            () -> ExampleFormat.TYPE);
    
    //粒子效果类型
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, MOD_ID);
    public static final DeferredHolder<ParticleType<?>, ParticleType<SimpleParticleType>> EXAMPLE_PARTICLE = PARTICLE_TYPES.register("example_particle",
            () -> new SimpleParticleType(false) {});
    
    //地物放置修饰器
    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES = DeferredRegister.create(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, MOD_ID);
    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ExamplePlacementModifier>> EXAMPLE_PLACEMENT_MODIFIER = PLACEMENT_MODIFIER_TYPES.register("example_placement_modifier",
            () -> () -> ExamplePlacementModifier.CODEC);
    
    //村民兴趣点
    public static final DeferredRegister<PoiType> POI_TYPES = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, MOD_ID);
    public static final DeferredHolder<PoiType, PoiType> EXAMPLE_POI_TYPE = POI_TYPES.register("example_poi_type",
            () -> new PoiType(ImmutableSet.of(Blocks.STONE.defaultBlockState()), 1, 1));
    
    //拼图结构模板池元素类型
    public static final DeferredRegister<MapCodec<? extends PoolAliasBinding>> POOL_ALIAS_BINDING_TYPES = DeferredRegister.create(BuiltInRegistries.POOL_ALIAS_BINDING_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends PoolAliasBinding>, MapCodec<ExamplePoolAlias>> EXAMPLE_POOL_ALIAS = POOL_ALIAS_BINDING_TYPES.register("example_pool_alias",
            () -> ExamplePoolAlias.CODEC);
    
    //世界生成中的位置规则测试类型
    public static final DeferredRegister<PosRuleTestType<?>> POS_RULE_TESTS = DeferredRegister.create(BuiltInRegistries.POS_RULE_TEST, MOD_ID);
    public static final DeferredHolder<PosRuleTestType<?>, PosRuleTestType<ExamplePosTest>> EXAMPLE_POS_RULE_TEST = POS_RULE_TESTS.register("example_pos_rule_test",
            () -> () -> ExamplePosTest.CODEC);
    
    //游戏事件系统中的位置源类型
    public static final DeferredRegister<PositionSourceType<?>> POSITION_SOURCE_TYPES = DeferredRegister.create(BuiltInRegistries.POSITION_SOURCE_TYPE, MOD_ID);
    public static final DeferredHolder<PositionSourceType<?>, PositionSourceType<ExamplePositionSource>> EXAMPLE_POSITION_SOURCE_TYPE = POSITION_SOURCE_TYPES.register("example_position_source",
            ExamplePositionSource.Type::new);
    
    //药水效果类型
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(BuiltInRegistries.POTION, MOD_ID);
    public static final Holder<Potion> EXAMPLE_POTION = POTIONS.register("my_potion",
            () -> new Potion("my_potion", new MobEffectInstance(EXAMPLE_MOB_EFFECT, 3600)));
    public static final Holder<Potion> MY_POTION = POTIONS.register("my_potion2",
            registryName -> new Potion(registryName.getPath(), new MobEffectInstance(EXAMPLE_MOB_EFFECT, 3600)));
    
    //配方书分类标签
    public static final DeferredRegister<RecipeBookCategory> RECIPE_BOOK_CATEGORIES = DeferredRegister.create(BuiltInRegistries.RECIPE_BOOK_CATEGORY, MOD_ID);
    public static final DeferredHolder<RecipeBookCategory, RecipeBookCategory> EXAMPLE_RECIPE_BOOK_CATEGORY = RECIPE_BOOK_CATEGORIES.register("example_recipe_book_category", RecipeBookCategory::new);
    //预览配方类型
    public static final DeferredRegister<RecipeDisplay.Type<?>> RECIPE_DISPLAYS = DeferredRegister.create(BuiltInRegistries.RECIPE_DISPLAY, MOD_ID);
    public static final DeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<ExampleRecipeDisplay>> EXAMPLE_RECIPE_DISPLAY = RECIPE_DISPLAYS.register("example_recipe_display",
            () -> new RecipeDisplay.Type<>(ExampleRecipeDisplay.MAP_CODEC, ExampleRecipeDisplay.STREAM_CODEC));
    
    //配方序列化/反序列化器类型
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, MOD_ID);
    
    //配方类型
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, MOD_ID);
    
    //树根放置器
    public static final DeferredRegister<RootPlacerType<?>> ROOT_PLACER_TYPES = DeferredRegister.create(BuiltInRegistries.ROOT_PLACER_TYPE, MOD_ID);
    public static final DeferredHolder<RootPlacerType<?>, RootPlacerType<ExampleRootPlacer>> EXAMPLE_ROOT_PLACER = ROOT_PLACER_TYPES.register("example_root_placer",
            () -> new RootPlacerType<>(ExampleRootPlacer.CODEC));
    
    //世界生成中的方块实体数据修饰器类型
    public static final DeferredRegister<RuleBlockEntityModifierType<?>> RULE_BLOCK_ENTITY_MODIFIERS = DeferredRegister.create(BuiltInRegistries.RULE_BLOCK_ENTITY_MODIFIER, MOD_ID);
    public static final DeferredHolder<RuleBlockEntityModifierType<?>, RuleBlockEntityModifierType<ExampleRuleBlockEntityModifier>> EXAMPLE_RULE_BLOCK_ENTITY_MODIFIER = RULE_BLOCK_ENTITY_MODIFIERS.register("example_rule_block_entity_modifier",
            () -> () -> ExampleRuleBlockEntityModifier.CODEC);
    
    //世界生成中的规则测试类型
    public static final DeferredRegister<RuleTestType<?>> RULE_TEST_TYPES = DeferredRegister.create(BuiltInRegistries.RULE_TEST, MOD_ID);
    public static final DeferredHolder<RuleTestType<?>, RuleTestType<ExampleTest>> EXAMPLE_RULE_TEST = RULE_TEST_TYPES.register("example_rule_test",
            () -> () -> ExampleTest.CODEC);
    
    //生物AI日程表类型（只有村民）
    public static final DeferredRegister<Schedule> SCHEDULES = DeferredRegister.create(BuiltInRegistries.SCHEDULE, MOD_ID);
    
    //探测器
    public static final DeferredRegister<SensorType<?>> SENSOR_TYPES = DeferredRegister.create(BuiltInRegistries.SENSOR_TYPE, MOD_ID);
    public static final DeferredHolder<SensorType<?>, SensorType<ExampleSensor>> VILLAGER_HOSTILES_SENSOR = SENSOR_TYPES.register("example_sensor",
            () -> new SensorType<>(ExampleSensor::new));
    
    //预览槽位类型
    public static final DeferredRegister<SlotDisplay.Type<?>> SLOT_DISPLAYS = DeferredRegister.create(BuiltInRegistries.SLOT_DISPLAY, MOD_ID);
    public static final DeferredHolder<SlotDisplay.Type<?>, SlotDisplay.Type<ExampleSlotDisplay>> EXAMPLE_SLOT_DISPLAY = SLOT_DISPLAYS.register("example_slot_display",
            () -> new SlotDisplay.Type<>(ExampleSlotDisplay.MAP_CODEC, ExampleSlotDisplay.STREAM_CODEC));
    
    //声音事件类型
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MOD_ID);
    public static final DeferredHolder<SoundEvent, SoundEvent> EXAMPLE_SOUND = SOUND_EVENTS.register("example_sound",
            () -> SoundEvent.createFixedRangeEvent(ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_sound"), 1.0f));
    
    //通用变种选择器类型
    public static final DeferredRegister<MapCodec<? extends SpawnCondition>> SPAWN_CONDITION_TYPES = DeferredRegister.create(BuiltInRegistries.SPAWN_CONDITION_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends SpawnCondition>, MapCodec<ExampleSpawnCondition>> EXAMPLE_SPAWN_CONDITION = SPAWN_CONDITION_TYPES.register("example_spawn_condition",
            () -> ExampleSpawnCondition.CODEC);
    
    //统计类型
    public static final DeferredRegister<StatType<?>> STAT_TYPES = DeferredRegister.create(BuiltInRegistries.STAT_TYPE, MOD_ID);
    
    //结构片段类型
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECE_TYPES = DeferredRegister.create(BuiltInRegistries.STRUCTURE_PIECE, MOD_ID);
    
    //结构处理器类型
    public static final DeferredRegister<StructureProcessorType<?>> STRUCTURE_PROCESSORS = DeferredRegister.create(BuiltInRegistries.STRUCTURE_PROCESSOR, MOD_ID);
    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<ExampleStructureProcessor>> EXAMPLE_STRUCTURE_PROCESSOR = STRUCTURE_PROCESSORS.register("example_structure_processor",
            () -> () -> ExampleStructureProcessor.CODEC);
    
    //结构放置类型
    public static final DeferredRegister<StructurePlacementType<?>> STRUCTURE_PLACEMENTS = DeferredRegister.create(BuiltInRegistries.STRUCTURE_PLACEMENT, MOD_ID);
    public static final DeferredHolder<StructurePlacementType<?>, StructurePlacementType<ExampleStructurePlacement>> EXAMPLE_STRUCTURE_PLACEMENT = STRUCTURE_PLACEMENTS.register("example_structure_placement",
            () -> () -> ExampleStructurePlacement.CODEC);
    public static final DeferredHolder<StructurePlacementType<?>, StructurePlacementType<SingleStructurePlacement>> SINGLE_STRUCTURE_PLACEMENT = STRUCTURE_PLACEMENTS.register("single_structure",
            () -> () -> SingleStructurePlacement.CODEC);
    
    //结构池元素类型
    public static final DeferredRegister<StructurePoolElementType<?>> STRUCTURE_POOL_ELEMENTS = DeferredRegister.create(BuiltInRegistries.STRUCTURE_POOL_ELEMENT, MOD_ID);
    public static final DeferredHolder<StructurePoolElementType<?>, StructurePoolElementType<ExamplePoolElement>> EXAMPLE_POOL_ELEMENT = STRUCTURE_POOL_ELEMENTS.register("example_pool_element",
            () -> () -> ExamplePoolElement.CODEC);
    
    //结构类型
    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(BuiltInRegistries.STRUCTURE_TYPE, MOD_ID);
    public static final DeferredHolder<StructureType<?>, StructureType<ExampleStructure>> EXAMPLE_STRUCTURE_TYPE = STRUCTURE_TYPES.register("example_structure",
            () -> () -> ExampleStructure.DEFAULT_CODEC);
    
    //测试环境类型
    public static final DeferredRegister<MapCodec<? extends TestEnvironmentDefinition>> TEST_ENVIRONMENT_DEFINITION_TYPES = DeferredRegister.create(BuiltInRegistries.TEST_ENVIRONMENT_DEFINITION_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends TestEnvironmentDefinition>, MapCodec<ExampleTestEnvironment>> EXAMPLE_TEST_ENVIRONMENT_DEFINITION = TEST_ENVIRONMENT_DEFINITION_TYPES.register("example_test_environment_definition",
            () -> ExampleTestEnvironment.CODEC);
    
    //硬编码测试函数
    public static final DeferredRegister<Consumer<GameTestHelper>> TEST_FUNCTIONS = DeferredRegister.create(BuiltInRegistries.TEST_FUNCTION, MOD_ID);
    
    //测试实例类型
    public static final DeferredRegister<MapCodec<? extends GameTestInstance>> TEST_INSTANCE_TYPES = DeferredRegister.create(BuiltInRegistries.TEST_INSTANCE_TYPE, MOD_ID);
    public static final DeferredHolder<MapCodec<? extends GameTestInstance>, MapCodec<ExampleTestInstance>> EXAMPLE_TEST_INSTANCE_TYPE = TEST_INSTANCE_TYPES.register("example_test_instance",
            () -> ExampleTestInstance.CODEC);
    
    //加载标签及计算标签类型
    public static final DeferredRegister<TicketType> TICKET_TYPES = DeferredRegister.create(BuiltInRegistries.TICKET_TYPE, MOD_ID);
    public static final DeferredHolder<TicketType, TicketType> EXAMPLE_TICKET = TICKET_TYPES.register("example_ticket",
            () -> new TicketType(0L, false, TicketType.TicketUse.LOADING));
    
    //树地物中的额外装饰器类型
    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATOR_TYPES = DeferredRegister.create(BuiltInRegistries.TREE_DECORATOR_TYPE, MOD_ID);
    public static final DeferredHolder<TreeDecoratorType<?>, TreeDecoratorType<ExampleTreeDecorator>> EXAMPLE_TREE_DECORATOR = TREE_DECORATOR_TYPES.register("example_tree_decorator",
            () -> new TreeDecoratorType<>(ExampleTreeDecorator.CODEC));
    
    //进度准则
    public static final DeferredRegister<CriterionTrigger<?>> CRITERIONS = DeferredRegister.create(BuiltInRegistries.TRIGGER_TYPES, MOD_ID);
    public static final DeferredHolder<CriterionTrigger<?>, CriterionTrigger<ExampleTrigger.TriggerInstance>> EXAMPLE_CRITERION = CRITERIONS.register("example_criterion", ExampleTrigger::new);
    
    //树地物中的树干放置器类型
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACER_TYPES = DeferredRegister.create(BuiltInRegistries.TRUNK_PLACER_TYPE, MOD_ID);
    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<ExampleTrunkPlacer>> EXAMPLE_TRUNK_PLACER = TRUNK_PLACER_TYPES.register("example_trunk_placer",
            () -> new TrunkPlacerType<>(ExampleTrunkPlacer.CODEC));
    
    //村民职业类型
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS = DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, MOD_ID);
    public static final DeferredHolder<VillagerProfession, VillagerProfession> EXAMPLE_VILLAGER_PROFESSION = VILLAGER_PROFESSIONS.register("example_villager_profession",
            () -> new VillagerProfession(Component.empty(),
                    holder -> holder.value().equals(EXAMPLE_POI_TYPE.get()),
                    holder -> holder.value().equals(EXAMPLE_POI_TYPE.get()),
                    ImmutableSet.of(), ImmutableSet.of(), null));
    
    //村民类型
    public static final DeferredRegister<VillagerType> VILLAGER_TYPES = DeferredRegister.create(BuiltInRegistries.VILLAGER_TYPE, MOD_ID);
    public static final DeferredHolder<VillagerType, VillagerType> EXAMPLE_VILLAGER_TYPE = VILLAGER_TYPES.register("example_villager_type", VillagerType::new);
    
    //雕刻器类型
    public static final DeferredRegister<WorldCarver<?>> WORLD_CARVERS = DeferredRegister.create(BuiltInRegistries.CARVER, MOD_ID);
    public static final DeferredHolder<WorldCarver<?>, WorldCarver<ExampleWorldCarverConfiguration>> EXAMPLE_WORLD_CARVER = WORLD_CARVERS.register("canyon",
            () -> new ExampleWorldCarver(ExampleWorldCarverConfiguration.CODEC));
    
    //自定义注册表
    public static final ResourceKey<Registry<ExampleRegistry>> EXAMPLE_REGISTRY_KEY = ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(MOD_ID, "registry"));
    public static final Registry<ExampleRegistry> EXAMPLE_REGISTRY = new RegistryBuilder<>(EXAMPLE_REGISTRY_KEY)
            .sync(true)
            .defaultKey(ResourceLocation.fromNamespaceAndPath(MOD_ID, "empty"))
            .maxId(256)
            .create();
    public static final DeferredRegister<ExampleRegistry> REGISTRY = DeferredRegister.create(EXAMPLE_REGISTRY, MOD_ID);
    public static final DeferredHolder<ExampleRegistry, ExampleRegistry> EXAMPLE_CHARGER = REGISTRY.register("example_spell", ExampleRegistry::new);
    
    //创造模式物品栏
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.examplemod"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(EXAMPLE_ITEM.get());
                        output.accept(EXAMPLE_ITEM.get());
                    }).build());
    
    
    
    
    //生物群系
    public static final DeferredRegister<Biome> BIOMES = DeferredRegister.create(Registries.BIOME, MOD_ID);
    public static final ResourceKey<Biome> EXAMPLE_BIOME = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_biome").withPath("example_biome"));
    public static final ResourceKey<Biome> EXAMPLE_BIOME2 = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_biome2"));
    
    
    //旗帜图案
    public static final DeferredRegister<BannerPattern> BANNER_PATTERNS = DeferredRegister.create(Registries.BANNER_PATTERN, MOD_ID);
    public static final ResourceKey<BannerPattern> EXAMPLE_BANNER_PATTERN = ResourceKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_banner_pattern"));
    
    //猫品种
    public static final DeferredRegister<CatVariant> CAT_VARIANTS = DeferredRegister.create(Registries.CAT_VARIANT, MOD_ID);
    public static final ResourceKey<CatVariant> EXAMPLE_CAT_VARIANT = ResourceKey.create(Registries.CAT_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_cat_variant"));
    
    //聊天类型
    public static final DeferredRegister<ChatType> CHAT_TYPES = DeferredRegister.create(Registries.CHAT_TYPE, MOD_ID);
    public static final ResourceKey<ChatType> EXAMPLE_CHAT_TYPE = ResourceKey.create(Registries.CHAT_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_chat_type"));
    
    //鸡品种
    public static final DeferredRegister<ChickenVariant> CHICKEN_VARIANTS = DeferredRegister.create(Registries.CHICKEN_VARIANT, MOD_ID);
    public static final ResourceKey<ChickenVariant> EXAMPLE_CHICKEN_VARIANT = ResourceKey.create(Registries.CHICKEN_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_chicken_variant"));
    
    //已配置的雕刻器
    public static final DeferredRegister<ConfiguredWorldCarver<?>> CONFIGURED_CARVERS = DeferredRegister.create(Registries.CONFIGURED_CARVER, MOD_ID);
    public static final ResourceKey<ConfiguredWorldCarver<?>> EXAMPLE_CONFIGURED_CARVER = ResourceKey.create(Registries.CONFIGURED_CARVER, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_configured_world_carver"));
    
    //已配置的地物
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURES = DeferredRegister.create(Registries.CONFIGURED_FEATURE, MOD_ID);
    public static final ResourceKey<ConfiguredFeature<?, ?>> EXAMPLE_CONFIGURED_FEATURE = ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_configured_feature"));
    
    //牛品种
    public static final DeferredRegister<CowVariant> COW_VARIANTS = DeferredRegister.create(Registries.COW_VARIANT, MOD_ID);
    public static final ResourceKey<CowVariant> EXAMPLE_COW_VARIANT = ResourceKey.create(Registries.COW_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_cow_variant"));
    
    //伤害类型
    public static final DeferredRegister<DamageType> DAMAGE_TYPES = DeferredRegister.create(Registries.DAMAGE_TYPE, MOD_ID);
    public static final ResourceKey<DamageType> EXAMPLE_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_damage_type"));
    
    //密度函数
    public static final DeferredRegister<DensityFunction> DENSITY_FUNCTIONS = DeferredRegister.create(Registries.DENSITY_FUNCTION, MOD_ID);
    public static final ResourceKey<DensityFunction> EXAMPLE_DENSITY_FUNCTION = ResourceKey.create(Registries.DENSITY_FUNCTION, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_density_function"));
    
    //对话框
    public static final DeferredRegister<Dialog> DIALOGS = DeferredRegister.create(Registries.DIALOG, MOD_ID);
    public static final ResourceKey<Dialog> EXAMPLE_DIALOG = ResourceKey.create(Registries.DIALOG, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_dialog"));
    
    //附魔提供器
    public static final DeferredRegister<EnchantmentProvider> ENCHANTMENT_PROVIDERS = DeferredRegister.create(Registries.ENCHANTMENT_PROVIDER, MOD_ID);
    public static final ResourceKey<EnchantmentProvider> EXAMPLE_ENCHANTMENT_PROVIDER = ResourceKey.create(Registries.ENCHANTMENT_PROVIDER, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_enchantment_provider"));
    
    //附魔
    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(Registries.ENCHANTMENT, MOD_ID);
    public static final ResourceKey<Enchantment> EXAMPLE_ENCHANTMENT = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_enchantment"));
    
    //超平坦世界生成预设
    public static final DeferredRegister<FlatLevelGeneratorPreset> FLAT_LEVEL_GENERATOR_PRESETS = DeferredRegister.create(Registries.FLAT_LEVEL_GENERATOR_PRESET, MOD_ID);
    public static final ResourceKey<FlatLevelGeneratorPreset> EXAMPLE_FLAT_LEVEL_GENERATOR_PRESET = ResourceKey.create(Registries.FLAT_LEVEL_GENERATOR_PRESET, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_flat_level_generator_preset"));
    
    //青蛙品种
    public static final DeferredRegister<FrogVariant> FROG_VARIANTS = DeferredRegister.create(Registries.FROG_VARIANT, MOD_ID);
    public static final ResourceKey<FrogVariant> EXAMPLE_FROG_VARIANT = ResourceKey.create(Registries.FROG_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_frog_variant"));
    
    //乐器
    public static final DeferredRegister<Instrument> INSTRUMENTS = DeferredRegister.create(Registries.INSTRUMENT, MOD_ID);
    public static final ResourceKey<Instrument> EXAMPLE_INSTRUMENT = ResourceKey.create(Registries.INSTRUMENT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_instrument"));
    
    //音乐盒音乐
    public static final DeferredRegister<JukeboxSong> JUKEBOX_SONGS = DeferredRegister.create(Registries.JUKEBOX_SONG, MOD_ID);
    public static final ResourceKey<JukeboxSong> EXAMPLE_JUKEBOX_SONG = ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_jukebox_song"));
    
    //多噪声生物源参数列表
    public static final DeferredRegister<MultiNoiseBiomeSourceParameterList> MULTI_NOISE_BIOME_SOURCE_PARAMETER_LISTS = DeferredRegister.create(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, MOD_ID);
    public static final ResourceKey<MultiNoiseBiomeSourceParameterList> EXAMPLE_MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST = ResourceKey.create(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_multi_noise_biome_source_parameter_list"));
    
    //噪声设置
    public static final DeferredRegister<NoiseGeneratorSettings> NOISE_SETTINGS = DeferredRegister.create(Registries.NOISE_SETTINGS, MOD_ID);
    public static final ResourceKey<NoiseGeneratorSettings> EXAMPLE_NOISE_SETTINGS = ResourceKey.create(Registries.NOISE_SETTINGS, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_noise_settings"));
    
    //噪声
    public static final DeferredRegister<NormalNoise.NoiseParameters> NOISES = DeferredRegister.create(Registries.NOISE, MOD_ID);
    public static final ResourceKey<NormalNoise.NoiseParameters> EXAMPLE_NOISE = ResourceKey.create(Registries.NOISE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_noise_parameters"));
    
    //画种类
    public static final DeferredRegister<PaintingVariant> PAINTING_VARIANTS = DeferredRegister.create(Registries.PAINTING_VARIANT, MOD_ID);
    public static final ResourceKey<PaintingVariant> EXAMPLE_PAINTING_VARIANT = ResourceKey.create(Registries.PAINTING_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_painting_variant"));
    
    //猪品种
    public static final DeferredRegister<PigVariant> PIG_VARIANTS = DeferredRegister.create(Registries.PIG_VARIANT, MOD_ID);
    public static final ResourceKey<PigVariant> EXAMPLE_PIG_VARIANT = ResourceKey.create(Registries.PIG_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_pig_variant"));
    
    //已配置的地物
    public static final DeferredRegister<PlacedFeature> PLACED_FEATURES = DeferredRegister.create(Registries.PLACED_FEATURE, MOD_ID);
    public static final ResourceKey<PlacedFeature> EXAMPLE_PLACED_FEATURE = ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_placed"));
    
    //结构处理器列表
    public static final DeferredRegister<StructureProcessorList> PROCESSOR_LISTS = DeferredRegister.create(Registries.PROCESSOR_LIST, MOD_ID);
    public static final ResourceKey<StructureProcessorList> EXAMPLE_PROCESSOR_LIST = ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_processor_list"));
    
    //结构集
    public static final DeferredRegister<StructureSet> STRUCTURE_SETS = DeferredRegister.create(Registries.STRUCTURE_SET, MOD_ID);
    public static final ResourceKey<StructureSet> EXAMPLE_STRUCTURE_SET = ResourceKey.create(Registries.STRUCTURE_SET, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_structure_set"));
    
    //结构
    public static final DeferredRegister<Structure> STRUCTURES = DeferredRegister.create(Registries.STRUCTURE, MOD_ID);
    public static final ResourceKey<Structure> EXAMPLE_STRUCTURE = ResourceKey.create(Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_structure"));
    
    //结构模板池
    public static final DeferredRegister<StructureTemplatePool> STRUCTURE_TEMPLATE_POOLS = DeferredRegister.create(Registries.TEMPLATE_POOL, MOD_ID);
    public static final ResourceKey<StructureTemplatePool> EXAMPLE_STRUCTURE_TEMPLATE_POOL = ResourceKey.create(Registries.TEMPLATE_POOL, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_structure_template_pool"));
    
    //测试环境
    public static final DeferredRegister<TestEnvironmentDefinition> TEST_ENVIRONMENTS = DeferredRegister.create(Registries.TEST_ENVIRONMENT, MOD_ID);
    public static final ResourceKey<TestEnvironmentDefinition> EXAMPLE_TEST_ENVIRONMENT = ResourceKey.create(Registries.TEST_ENVIRONMENT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_test_environment"));
    
    //测试实例
    public static final DeferredRegister<GameTestInstance> TEST_INSTANCES = DeferredRegister.create(Registries.TEST_INSTANCE, MOD_ID);
    public static final ResourceKey<GameTestInstance> EXAMPLE_TEST_INSTANCE = ResourceKey.create(Registries.TEST_INSTANCE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_test_instance"));
    
    //试炼刷怪笼配置
    public static final DeferredRegister<TrialSpawnerConfig> TRIAL_SPAWNER_CONFIGS = DeferredRegister.create(Registries.TRIAL_SPAWNER_CONFIG, MOD_ID);
    public static final ResourceKey<TrialSpawnerConfig> EXAMPLE_TRIAL_SPAWNER_CONFIG = ResourceKey.create(Registries.TRIAL_SPAWNER_CONFIG, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_trial_spawner_config"));
    
    //触发器
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, MOD_ID);
    public static final ResourceKey<CriterionTrigger<?>> EXAMPLE_TRIGGER = ResourceKey.create(Registries.TRIGGER_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_trigger"));
    
    //旗帜模板材料
    public static final DeferredRegister<TrimMaterial> TRIM_MATERIALS = DeferredRegister.create(Registries.TRIM_MATERIAL, MOD_ID);
    public static final ResourceKey<TrimMaterial> EXAMPLE_TRIM_MATERIAL = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_trim_material"));
    
    //旗图案
    public static final DeferredRegister<TrimPattern> TRIM_PATTERNS = DeferredRegister.create(Registries.TRIM_PATTERN, MOD_ID);
    public static final ResourceKey<TrimPattern> EXAMPLE_TRIM_PATTERN = ResourceKey.create(Registries.TRIM_PATTERN, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_trim_pattern"));
    
    //狼品种
    public static final DeferredRegister<WolfVariant> WOLF_VARIANTS = DeferredRegister.create(Registries.WOLF_VARIANT, MOD_ID);
    public static final ResourceKey<WolfVariant> EXAMPLE_WOLF_VARIANT = ResourceKey.create(Registries.WOLF_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_wolf_variant"));
    
    //狼声音类型
    public static final DeferredRegister<WolfSoundVariant> WOLF_SOUND_VARIANTS = DeferredRegister.create(Registries.WOLF_SOUND_VARIANT, MOD_ID);
    public static final ResourceKey<WolfSoundVariant> EXAMPLE_WOLF_SOUND_VARIANT = ResourceKey.create(Registries.WOLF_SOUND_VARIANT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_wolf_sound_variant"));
    
    //世界预设
    public static final DeferredRegister<WorldPreset> WORLD_PRESETS = DeferredRegister.create(Registries.WORLD_PRESET, MOD_ID);
    public static final ResourceKey<WorldPreset> EXAMPLE_WORLD_PRESET = ResourceKey.create(Registries.WORLD_PRESET, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_world_preset"));
    
    //维度
    public static final DeferredRegister<Level> DIMENSIONS = DeferredRegister.create(Registries.DIMENSION, MOD_ID);
    public static final ResourceKey<Level> EXAMPLE_DIMENSION = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_level"));
    
    //维度模板
    public static final DeferredRegister<LevelStem> LEVEL_STEMS = DeferredRegister.create(Registries.LEVEL_STEM, MOD_ID);
    public static final ResourceKey<LevelStem> EXAMPLE_LEVEL_STEM = ResourceKey.create(Registries.LEVEL_STEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_level_stem"));
    
    //战利品表
    public static final DeferredRegister<LootTable> LOOT_TABLES = DeferredRegister.create(Registries.LOOT_TABLE, MOD_ID);
    public static final ResourceKey<LootTable> EXAMPLE_LOOT_TABLE = ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_loot_table"));
    
    //物品修饰器
    public static final DeferredRegister<LootItemFunction> ITEM_MODIFIERS = DeferredRegister.create(Registries.ITEM_MODIFIER, MOD_ID);
    public static final ResourceKey<LootItemFunction> EXAMPLE_ITEM_MODIFIER = ResourceKey.create(Registries.ITEM_MODIFIER, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_item_modifier"));
    
    //物品谓词
    public static final DeferredRegister<LootItemCondition> PREDICATES = DeferredRegister.create(Registries.PREDICATE, MOD_ID);
    public static final ResourceKey<LootItemCondition> EXAMPLE_PREDICATE = ResourceKey.create(Registries.PREDICATE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_predicate"));
    
    //进度
    public static final DeferredRegister<Advancement> ADVANCEMENTS = DeferredRegister.create(Registries.ADVANCEMENT, MOD_ID);
    public static final ResourceKey<Advancement> EXAMPLE_ADVANCEMENT = ResourceKey.create(Registries.ADVANCEMENT, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_advancement"));
    
    //合成表
    public static final DeferredRegister<Recipe<?>> RECIPES = DeferredRegister.create(Registries.RECIPE, MOD_ID);
    public static final ResourceKey<Recipe<?>> EXAMPLE_RECIPE = ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, "example_recipe"));
}

