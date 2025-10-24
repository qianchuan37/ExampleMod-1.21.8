package net.qianchuan.examplemod.util;

import com.mojang.serialization.MapCodec;
import lombok.Getter;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.heightproviders.HeightProviderType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleHeightProvider extends HeightProvider {
    public static final ExampleHeightProvider ZERO = new ExampleHeightProvider(VerticalAnchor.absolute(0));
    public static final MapCodec<ExampleHeightProvider> CODEC = VerticalAnchor.CODEC
            .fieldOf("value")
            .xmap(ExampleHeightProvider::new, ExampleHeightProvider::getValue);
    private final VerticalAnchor value;
    
    public static ExampleHeightProvider of(VerticalAnchor value) {
        return new ExampleHeightProvider(value);
    }
    
    private ExampleHeightProvider(VerticalAnchor value) {
        this.value = value;
    }

    @Override
    public int sample(@NotNull RandomSource randomSource, @NotNull WorldGenerationContext worldGenerationContext) {
        return this.value.resolveY(worldGenerationContext);
    }
    
    @Override
    public @NotNull HeightProviderType<?> getType() {
        return ModRegistry.EXAMPLE_HEIGHT_PROVIDER_TYPE.get();
    }
}
