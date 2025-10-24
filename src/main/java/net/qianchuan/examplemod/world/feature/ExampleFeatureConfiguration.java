package net.qianchuan.examplemod.world.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record ExampleFeatureConfiguration(BlockStateProvider fluid, BlockStateProvider barrier, IntProvider maxWidth, IntProvider maxFluidDepth, IntProvider sampleBlobCount, FloatProvider sampleBlobWidth, FloatProvider sampleBlobHeight) implements FeatureConfiguration {
    public ExampleFeatureConfiguration(BlockStateProvider fluid, BlockStateProvider barrier) {
        this(fluid, barrier, ConstantInt.of(16), ConstantInt.of(4), UniformInt.of(4, 8), UniformFloat.of(3, 9), UniformFloat.of(2, 6));
    }
    
    public static final Codec<ExampleFeatureConfiguration> CODEC = RecordCodecBuilder.create(builder -> builder
            .group(BlockStateProvider.CODEC.fieldOf("fluid").forGetter(ExampleFeatureConfiguration::fluid),
                    BlockStateProvider.CODEC.fieldOf("barrier").forGetter(ExampleFeatureConfiguration::barrier),
                    IntProvider.CODEC.optionalFieldOf("max_width", ConstantInt.of(16)).forGetter(ExampleFeatureConfiguration::maxWidth),
                    IntProvider.CODEC.optionalFieldOf("max_fluid_depth", ConstantInt.of(4)).forGetter(ExampleFeatureConfiguration::maxFluidDepth),
                    IntProvider.CODEC.optionalFieldOf("sample_blob_count", UniformInt.of(4, 8)).forGetter(ExampleFeatureConfiguration::sampleBlobCount),
                    FloatProvider.CODEC.optionalFieldOf("sample_blob_width", UniformFloat.of(3, 9)).forGetter(ExampleFeatureConfiguration::sampleBlobWidth),
                    FloatProvider.CODEC.optionalFieldOf("sample_blob_height", UniformFloat.of(2, 6)).forGetter(ExampleFeatureConfiguration::sampleBlobHeight))
            .apply(builder, ExampleFeatureConfiguration::new));
}