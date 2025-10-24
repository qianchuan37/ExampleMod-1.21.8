package net.qianchuan.examplemod.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public record ExampleBlockPredicate(BlockPredicate predicate) implements BlockPredicate {
    public static final MapCodec<ExampleBlockPredicate> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(BlockPredicate.CODEC.fieldOf("predicate").forGetter(ExampleBlockPredicate::predicate))
            .apply(builder, ExampleBlockPredicate::new));
    
    @Override
    public @NotNull BlockPredicateType<?> type() {
        return ModRegistry.EXAMPLE_BLOCK_PREDICATE.get();
    }
    
    @Override
    public boolean test(WorldGenLevel level, BlockPos pos) {
        return !this.predicate.test(level, pos);
    }
}
