package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.rootplacers.AboveRootPlacement;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacer;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacerType;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.BiConsumer;

@Getter
public class ExampleRootPlacer extends RootPlacer {
    public static final MapCodec<ExampleRootPlacer> CODEC = RecordCodecBuilder.mapCodec(builder -> rootPlacerParts(builder)
            .and(ExampleRootPlacement.CODEC.fieldOf("example_root_placement").forGetter(ExampleRootPlacer::getExampleRootPlacement))
            .apply(builder, ExampleRootPlacer::new));
    private final ExampleRootPlacement exampleRootPlacement;
    
    public ExampleRootPlacer(IntProvider trunkOffset, BlockStateProvider rootProvider, Optional<AboveRootPlacement> aboveRootPlacement, ExampleRootPlacement exampleRootPlacement) {
        super(trunkOffset, rootProvider, aboveRootPlacement);
        this.exampleRootPlacement = exampleRootPlacement;
    }
    
    @Override
    protected @NotNull RootPlacerType<?> type() {
        return ModRegistry.EXAMPLE_ROOT_PLACER.get();
    }
    
    @Override
    public boolean placeRoots(@NotNull LevelSimulatedReader levelSimulatedReader, @NotNull BiConsumer<BlockPos, BlockState> biConsumer, @NotNull RandomSource randomSource, @NotNull BlockPos blockPos, @NotNull BlockPos blockPos1, @NotNull TreeConfiguration treeConfiguration) {
        return false;
    }
}
