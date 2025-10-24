package net.qianchuan.examplemod;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.qianchuan.examplemod.client.render.ExampleMonsterRenderer;
import net.qianchuan.examplemod.config.Config;
import net.qianchuan.examplemod.entity.animal.ExampleAnimal;
import net.qianchuan.examplemod.entity.monster.ExampleMonster;
import net.qianchuan.examplemod.listener.ExampleListener;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.slf4j.Logger;

import static net.qianchuan.examplemod.config.Config.BUILDER;
import static net.qianchuan.examplemod.util.register.ModRegistry.*;

@Mod(ExampleMod.MOD_ID)
public class ExampleMod {
    public static final String MOD_ID = "examplemod";
    
    private static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        ACTIVITIES.register(modEventBus);
        ATTACHMENT_TYPES.register(modEventBus);
        ATTRIBUTES.register(modEventBus);
        BIOME_SOURCES.register(modEventBus);
        BLOCKS.register(modEventBus);
        BLOCK_ENTITY_TYPES.register(modEventBus);
        BLOCK_PREDICATE_TYPES.register(modEventBus);
        BLOCK_STATE_PROVIDER_TYPES.register(modEventBus);
        BLOCK_TYPES.register(modEventBus);
        MEMORY_MODULES_TYPES.register(modEventBus);
        SENSOR_TYPES.register(modEventBus);
        CHUNK_GENERATORS.register(modEventBus);
        CHUNK_STATUSES.register(modEventBus);
        COMMAND_ARGUMENT_TYPES.register(modEventBus);
        CONSUME_EFFECT_TYPES.register(modEventBus);
        DATA_COMPONENTS.register(modEventBus);
        DATA_COMPONENT_PREDICATE_TYPES.register(modEventBus);
        DECORATED_POT_PATTERNS.register(modEventBus);
        DENSITY_FUNCTION_TYPES.register(modEventBus);
        DIALOG_ACTION_TYPES.register(modEventBus);
        DIALOG_BODY_TYPES.register(modEventBus);
        DIALOG_TYPES.register(modEventBus);
        ENCHANTMENT_EFFECT_COMPONENT_TYPES.register(modEventBus);
        ENCHANTMENT_ENTITY_EFFECT_TYPES.register(modEventBus);
        ENCHANTMENT_LEVEL_BASED_VALUE_TYPES.register(modEventBus);
        ENCHANTMENT_LOCATION_BASED_EFFECT_TYPES.register(modEventBus);
        ENCHANTMENT_PROVIDER_TYPES.register(modEventBus);
        ENCHANTMENT_VALUE_EFFECT_TYPES.register(modEventBus);
        ENTITIES.register(modEventBus);
        ENTITY_SUB_PREDICATE_TYPES.register(modEventBus);
        FEATURES.register(modEventBus);
        FEATURE_SIZE_TYPES.register(modEventBus);
        FLOAT_PROVIDER_TYPES.register(modEventBus);
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
        FOLIAGE_PLACER_TYPES.register(modEventBus);
        GAME_EVENTS.register(modEventBus);
        HEIGHT_PROVIDER_TYPES.register(modEventBus);
        INGREDIENT_TYPES.register(modEventBus);
        INPUT_CONTROL_TYPES.register(modEventBus);
        INT_PROVIDER_TYPES.register(modEventBus);
        ITEMS.register(modEventBus);
        LOOT_ITEM_CONDITION_TYPES.register(modEventBus);
        LOOT_ITEM_FUNCTIONS_TYPES.register(modEventBus);
        LOOT_NBT_PROVIDER_TYPES.register(modEventBus);
        LOOT_NUMBER_PROVIDER_TYPES.register(modEventBus);
        LOOT_POOL_ENTRY_TYPES.register(modEventBus);
        LOOT_SCORE_PROVIDER_TYPES.register(modEventBus);
        MAP_DECORATION_TYPES.register(modEventBus);
        MATERIAL_CONDITIONS.register(modEventBus);
        MATERIAL_RULES.register(modEventBus);
        MENU_TYPES.register(modEventBus);
        MOB_EFFECTS.register(modEventBus);
        NUMBER_FORMAT_TYPES.register(modEventBus);
        PARTICLE_TYPES.register(modEventBus);
        PLACEMENT_MODIFIER_TYPES.register(modEventBus);
        POI_TYPES.register(modEventBus);
        POOL_ALIAS_BINDING_TYPES.register(modEventBus);
        POS_RULE_TESTS.register(modEventBus);
        POSITION_SOURCE_TYPES.register(modEventBus);
        POTIONS.register(modEventBus);
        RECIPE_BOOK_CATEGORIES.register(modEventBus);
        RECIPE_DISPLAYS.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
        ROOT_PLACER_TYPES.register(modEventBus);
        RULE_BLOCK_ENTITY_MODIFIERS.register(modEventBus);
        RULE_TEST_TYPES.register(modEventBus);
        SCHEDULES.register(modEventBus);
        SOUND_EVENTS.register(modEventBus);
        SPAWN_CONDITION_TYPES.register(modEventBus);
        SLOT_DISPLAYS.register(modEventBus);
        STAT_TYPES.register(modEventBus);
        STRUCTURE_PIECE_TYPES.register(modEventBus);
        STRUCTURE_PLACEMENTS.register(modEventBus);
        STRUCTURE_POOL_ELEMENTS.register(modEventBus);
        STRUCTURE_PROCESSORS.register(modEventBus);
        STRUCTURE_TYPES.register(modEventBus);
        TEST_ENVIRONMENT_DEFINITION_TYPES.register(modEventBus);
        TEST_FUNCTIONS.register(modEventBus);
        TEST_INSTANCE_TYPES.register(modEventBus);
        TICKET_TYPES.register(modEventBus);
        TREE_DECORATOR_TYPES.register(modEventBus);
        CRITERIONS.register(modEventBus);
        TRUNK_PLACER_TYPES.register(modEventBus);
        VILLAGER_PROFESSIONS.register(modEventBus);
        VILLAGER_TYPES.register(modEventBus);
        WORLD_CARVERS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(ExampleMod::registerRegistries);
        modEventBus.addListener(ExampleMod::registerRenderer);
        modEventBus.addListener(ExampleMod::registerAttributes);
        NeoForge.EVENT_BUS.register(new ExampleListener());
    
        REGISTRY.register(modEventBus);
        
        BIOMES.register(modEventBus);
        BANNER_PATTERNS.register(modEventBus);
        CAT_VARIANTS.register(modEventBus);
        CHAT_TYPES.register(modEventBus);
        CHICKEN_VARIANTS.register(modEventBus);
        CONFIGURED_CARVERS.register(modEventBus);
        CONFIGURED_FEATURES.register(modEventBus);
        COW_VARIANTS.register(modEventBus);
        DAMAGE_TYPES.register(modEventBus);
        DENSITY_FUNCTIONS.register(modEventBus);
        DIALOGS.register(modEventBus);
        ENCHANTMENT_PROVIDERS.register(modEventBus);
        ENCHANTMENTS.register(modEventBus);
        FLAT_LEVEL_GENERATOR_PRESETS.register(modEventBus);
        FROG_VARIANTS.register(modEventBus);
        INSTRUMENTS.register(modEventBus);
        JUKEBOX_SONGS.register(modEventBus);
        MULTI_NOISE_BIOME_SOURCE_PARAMETER_LISTS.register(modEventBus);
        NOISE_SETTINGS.register(modEventBus);
        NOISES.register(modEventBus);
        PAINTING_VARIANTS.register(modEventBus);
        PIG_VARIANTS.register(modEventBus);
        PLACED_FEATURES.register(modEventBus);
        PROCESSOR_LISTS.register(modEventBus);
        STRUCTURE_SETS.register(modEventBus);
        STRUCTURES.register(modEventBus);
        STRUCTURE_TEMPLATE_POOLS.register(modEventBus);
        TEST_ENVIRONMENTS.register(modEventBus);
        TEST_INSTANCES.register(modEventBus);
        TRIAL_SPAWNER_CONFIGS.register(modEventBus);
        TRIGGERS.register(modEventBus);
        TRIM_MATERIALS.register(modEventBus);
        TRIM_PATTERNS.register(modEventBus);
        WOLF_VARIANTS.register(modEventBus);
        WOLF_SOUND_VARIANTS.register(modEventBus);
        WORLD_PRESETS.register(modEventBus);
        DIMENSIONS.register(modEventBus);
        LEVEL_STEMS.register(modEventBus);
        LOOT_TABLES.register(modEventBus);
        ITEM_MODIFIERS.register(modEventBus);
        PREDICATES.register(modEventBus);
        ADVANCEMENTS.register(modEventBus);
        RECIPES.register(modEventBus);

    modEventBus.addListener(this::addCreative);

    modContainer.registerConfig(ModConfig.Type.COMMON, BUILDER.build());
    }
    
    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
        if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        LOGGER.info("{}{}", Config.magicNumberIntroduction, Config.magicNumber);
        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }
    
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) event.accept(EXAMPLE_BLOCK_ITEM);
    }
    
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }
    
    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
    
    public static void registerRegistries(NewRegistryEvent event) {
        event.register(EXAMPLE_REGISTRY);
    }
    
    public static void registerRenderer(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(ModRegistry.EXAMPLE_MOB.get(), ExampleMonsterRenderer::new);
    }
    
    public static void registerAttributes(EntityAttributeCreationEvent event){
        event.put(EXAMPLE_MOB.get(), ExampleMonster.createAttributes().build());
        event.put(EXAMPLE_ANIMAL.get(), ExampleAnimal.createAttributes().build());
    }
}
