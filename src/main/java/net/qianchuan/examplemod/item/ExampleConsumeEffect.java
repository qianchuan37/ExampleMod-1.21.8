package net.qianchuan.examplemod.item;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.Level;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public record ExampleConsumeEffect(Holder<SoundEvent> sound) implements ConsumeEffect {
    public static final MapCodec<ExampleConsumeEffect> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(SoundEvent.CODEC.fieldOf("sound").forGetter(ExampleConsumeEffect::sound))
            .apply(builder, ExampleConsumeEffect::new));
    
    public static final StreamCodec<RegistryFriendlyByteBuf, ExampleConsumeEffect> STREAM_CODEC = StreamCodec.composite(SoundEvent.STREAM_CODEC, ExampleConsumeEffect::sound, ExampleConsumeEffect::new);
    
    @Override
    public @NotNull Type<? extends ConsumeEffect> getType() {
        return ModRegistry.EXAMPLE_CONSUME_EFFECT.get();
    }
    
    @Override
    public boolean apply(@NotNull Level level, @NotNull ItemStack itemStack, @NotNull LivingEntity livingEntity) {
        return false;
    }
}
