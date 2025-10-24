package net.qianchuan.examplemod.enchantment;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public record ExampleEnchantmentEntityEffect(LevelBasedValue minDamage, LevelBasedValue maxDamage, Holder<DamageType> damageType) implements EnchantmentEntityEffect {
    public static final MapCodec<ExampleEnchantmentEntityEffect> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(LevelBasedValue.CODEC.fieldOf("min_damage").forGetter(ExampleEnchantmentEntityEffect::minDamage),
                    LevelBasedValue.CODEC.fieldOf("max_damage").forGetter(ExampleEnchantmentEntityEffect::maxDamage),
                    DamageType.CODEC.fieldOf("damage_type").forGetter(ExampleEnchantmentEntityEffect::damageType))
            .apply(builder, ExampleEnchantmentEntityEffect::new));
    
    @Override
    public void apply(@NotNull ServerLevel serverLevel, int i, @NotNull EnchantedItemInUse enchantedItemInUse, @NotNull Entity entity, @NotNull Vec3 vec3) {
    }
    
    @Override
    public @NotNull MapCodec<? extends EnchantmentEntityEffect> codec() {
        return CODEC;
    }
}
