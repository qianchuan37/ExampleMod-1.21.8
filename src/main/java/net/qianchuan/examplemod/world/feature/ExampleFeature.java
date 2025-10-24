package net.qianchuan.examplemod.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jetbrains.annotations.NotNull;

public class ExampleFeature extends Feature<ExampleFeatureConfiguration> {
    public ExampleFeature(Codec<ExampleFeatureConfiguration> codec) {
        super(codec);
    }
    
    @Override
    public boolean place(@NotNull FeaturePlaceContext featurePlaceContext) {
        return true;
    }
}
