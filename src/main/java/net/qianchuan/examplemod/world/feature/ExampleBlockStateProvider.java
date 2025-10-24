package net.qianchuan.examplemod.world.feature;

import com.mojang.serialization.MapCodec;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleBlockStateProvider extends BlockStateProvider {
    public static final MapCodec<ExampleBlockStateProvider> CODEC = BlockState.CODEC
            .fieldOf("state")
            .xmap(ExampleBlockStateProvider::new, ExampleBlockStateProvider::getState);
    private final BlockState state;
    
    protected ExampleBlockStateProvider(BlockState state) {
        this.state = state;
    }
    @Override
    protected @NotNull BlockStateProviderType<?> type() {
        return ModRegistry.EXAMPLE_BLOCK_STATE_PROVIDER.get();
    }
    
    @Override
    public @NotNull BlockState getState(@NotNull RandomSource randomSource, @NotNull BlockPos blockPos) {
        return this.state;
    }
}
