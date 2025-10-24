package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleTreeDecorator extends TreeDecorator {
    public static final MapCodec<ExampleTreeDecorator> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(ExtraCodecs.POSITIVE_INT.fieldOf("tries").orElse(128).forGetter(ExampleTreeDecorator::getTries),
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("radius").orElse(2).forGetter(ExampleTreeDecorator::getRadius),
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("height").orElse(1).forGetter(ExampleTreeDecorator::getHeight),
                    BlockStateProvider.CODEC.fieldOf("block_state_provider").forGetter(ExampleTreeDecorator::getBlockStateProvider))
            .apply(builder, ExampleTreeDecorator::new));
    private final int tries;
    private final int radius;
    private final int height;
    private final BlockStateProvider blockStateProvider;
    
    public ExampleTreeDecorator(int tries, int radius, int height, BlockStateProvider blockStateProvider) {
        this.blockStateProvider = blockStateProvider;
        this.tries = tries;
        this.radius = radius;
        this.height = height;
    }
    
    @Override
    protected @NotNull TreeDecoratorType<?> type() {
        return ModRegistry.EXAMPLE_TREE_DECORATOR.get();
    }
    
    @Override
    public void place(@NotNull Context context) {
    
    }
}
