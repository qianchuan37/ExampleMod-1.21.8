package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSizeType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.OptionalInt;

@Getter
public class ExampleFeatureSize extends FeatureSize {
    public static final MapCodec<ExampleFeatureSize> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Codec.intRange(0, 81).fieldOf("limit").orElse(1).forGetter(ExampleFeatureSize::getLimit),
                    Codec.intRange(0, 16).fieldOf("lower_size").orElse(0).forGetter(ExampleFeatureSize::getLowerSize),
                    Codec.intRange(0, 16).fieldOf("upper_size").orElse(1).forGetter(ExampleFeatureSize::getUpperSize),
                    minClippedHeightCodec())
            .apply(builder, ExampleFeatureSize::new));
    private final int limit;
    private final int lowerSize;
    private final int upperSize;
    
    public ExampleFeatureSize(int limit, int lowerSize, int upperSize) {
        this(limit, lowerSize, upperSize, OptionalInt.empty());
    }
    
    public ExampleFeatureSize(int limit, int lowerSize, int upperSize, OptionalInt minClippedHeight) {
        super(minClippedHeight);
        this.limit = limit;
        this.lowerSize = lowerSize;
        this.upperSize = upperSize;
    }
    
    protected @NotNull FeatureSizeType<?> type() {
        return ModRegistry.EXAMPLE_FEATURE_SIZE_TYPE.get();
    }
    
    public int getSizeAtHeight(int p_68351_, int p_68352_) {
        return p_68352_ < this.limit ? this.lowerSize : this.upperSize;
    }
}
