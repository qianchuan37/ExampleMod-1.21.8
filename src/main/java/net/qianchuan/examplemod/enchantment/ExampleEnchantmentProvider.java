package net.qianchuan.examplemod.enchantment;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.providers.EnchantmentProvider;
import org.jetbrains.annotations.NotNull;

public record ExampleEnchantmentProvider(Holder<Enchantment> enchantment, IntProvider level) implements EnchantmentProvider {
    public static final MapCodec<ExampleEnchantmentProvider> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Enchantment.CODEC.fieldOf("enchantment").forGetter(ExampleEnchantmentProvider::enchantment),
                    IntProvider.CODEC.fieldOf("level").forGetter(ExampleEnchantmentProvider::level))
            .apply(builder, ExampleEnchantmentProvider::new));
    
    @Override
    public void enchant(@NotNull ItemStack itemStack, ItemEnchantments.@NotNull Mutable mutable, @NotNull RandomSource randomSource, @NotNull DifficultyInstance difficultyInstance) {
    
    }
    
    @Override
    public @NotNull MapCodec<? extends EnchantmentProvider> codec() {
        return CODEC;
    }
}
