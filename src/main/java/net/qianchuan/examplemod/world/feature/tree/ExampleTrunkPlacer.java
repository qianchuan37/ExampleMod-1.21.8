package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.BiConsumer;

@Getter
public class ExampleTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<ExampleTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(builder -> trunkPlacerParts(builder).and(builder
            .group(ExtraCodecs.POSITIVE_INT.optionalFieldOf("min_height_for_leaves", 1).forGetter(ExampleTrunkPlacer::getMinHeightForLeaves),
                    IntProvider.codec(1, 64).fieldOf("bend_length").forGetter(ExampleTrunkPlacer::getBendLength)))
            .apply(builder, ExampleTrunkPlacer::new));
    private final int minHeightForLeaves;
    private final IntProvider bendLength;
    
    public ExampleTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, int minHeightForLeaves, IntProvider bendLength) {
        super(baseHeight, heightRandA, heightRandB);
        this.minHeightForLeaves = minHeightForLeaves;
        this.bendLength = bendLength;
    }
    
    @Override
    protected @NotNull TrunkPlacerType<?> type() {
        return ModRegistry.EXAMPLE_TRUNK_PLACER.get();
    }
    
    @Override
    public @NotNull List<FoliagePlacer.FoliageAttachment> placeTrunk(@NotNull LevelSimulatedReader levelSimulatedReader, @NotNull BiConsumer<BlockPos, BlockState> biConsumer, @NotNull RandomSource randomSource, int i, @NotNull BlockPos blockPos, @NotNull TreeConfiguration treeConfiguration) {
        return List.of();
    }
}
