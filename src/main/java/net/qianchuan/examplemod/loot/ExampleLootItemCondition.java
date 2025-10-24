package net.qianchuan.examplemod.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public record ExampleLootItemCondition(boolean active) implements LootItemCondition {
    public static final MapCodec<ExampleLootItemCondition> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Codec.BOOL.fieldOf("active").forGetter(ExampleLootItemCondition::active))
            .apply(builder, ExampleLootItemCondition::new));
    
    @Override
    public @NotNull LootItemConditionType getType() {
        return ModRegistry.EXAMPLE_LOOT_ITEM_CONDITION.get();
    }
    
    @Override
    public boolean test(LootContext lootContext) {
        return false;
    }
}
