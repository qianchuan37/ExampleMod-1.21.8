package net.qianchuan.examplemod.world.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

@Getter
public class ExamplePlacementModifier extends PlacementModifier {
    public static final MapCodec<ExamplePlacementModifier> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(HeightProvider.CODEC.fieldOf("height").forGetter(ExamplePlacementModifier::getHeight))
            .apply(builder, ExamplePlacementModifier::new));
    private final HeightProvider height;
    
    public ExamplePlacementModifier(HeightProvider height) {
        this.height = height;
    }
    
    @Override
    public @NotNull Stream<BlockPos> getPositions(@NotNull PlacementContext placementContext, @NotNull RandomSource randomSource, @NotNull BlockPos blockPos) {
        return Stream.empty();
    }
    
    @Override
    public @NotNull PlacementModifierType<?> type() {
        return ModRegistry.EXAMPLE_PLACEMENT_MODIFIER.get();
    }
}
