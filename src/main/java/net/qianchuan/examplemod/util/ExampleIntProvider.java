package net.qianchuan.examplemod.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import lombok.Getter;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviderType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleIntProvider extends IntProvider {
    public static final MapCodec<ExampleIntProvider> CODEC = Codec.INT
            .fieldOf("value")
            .xmap(ExampleIntProvider::of, ExampleIntProvider::getValue);
    public static final ExampleIntProvider ZERO = new ExampleIntProvider(0);
    private final int value;

    private ExampleIntProvider(int value) {
        this.value = value;
    }

    public static ExampleIntProvider of(int value) {
        return value == 0 ? ZERO : new ExampleIntProvider(value);
    }

    @Override
    public int sample(@NotNull RandomSource randomSource) {
        return 0;
    }

    @Override
    public int getMinValue() {
        return this.value;
    }

    @Override
    public int getMaxValue() {
        return this.value;
    }

    @Override
    public @NotNull IntProviderType<?> getType() {
        return ModRegistry.EXAMPLE_INT_PROVIDER_TYPE.get();
    }
}
