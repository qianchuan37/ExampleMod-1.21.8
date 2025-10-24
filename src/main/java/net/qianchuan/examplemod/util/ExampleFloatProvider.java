package net.qianchuan.examplemod.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import lombok.Getter;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviderType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleFloatProvider extends FloatProvider {
    public static final MapCodec<ExampleFloatProvider> CODEC = Codec.FLOAT
            .fieldOf("value")
            .xmap(ExampleFloatProvider::of, ExampleFloatProvider::getValue);
    public static final ExampleFloatProvider ZERO = new ExampleFloatProvider(0.0F);
    private final float value;
    
    public static ExampleFloatProvider of(float value) {
        return value == 0.0F ? ZERO : new ExampleFloatProvider(value);
    }
    
    private ExampleFloatProvider(float value) {
        this.value = value;
    }
    
    @Override
    public float getMinValue() {
        return this.value;
    }
    
    @Override
    public float getMaxValue() {
        return this.value;
    }
    
    @Override
    public @NotNull FloatProviderType<?> getType() {
        return ModRegistry.EXAMPLE_FLOAT_PROVIDER_TYPE.get();
    }
    
    @Override
    public float sample(@NotNull RandomSource randomSource) {
        return this.value;
    }
}
