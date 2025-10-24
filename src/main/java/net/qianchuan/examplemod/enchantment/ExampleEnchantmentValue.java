package net.qianchuan.examplemod.enchantment;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import org.jetbrains.annotations.NotNull;

public record ExampleEnchantmentValue(LevelBasedValue value) implements EnchantmentValueEffect {
    public static final MapCodec<ExampleEnchantmentValue> CODEC = RecordCodecBuilder.mapCodec(p_345952_ -> p_345952_
            .group(LevelBasedValue.CODEC.fieldOf("value").forGetter(ExampleEnchantmentValue::value))
            .apply(p_345952_, ExampleEnchantmentValue::new));
    
    @Override
    public float process(int i, @NotNull RandomSource randomSource, float v) {
        return 0;
    }
    
    @Override
    public @NotNull MapCodec<? extends EnchantmentValueEffect> codec() {
        return CODEC;
    }
}
