package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

@Getter
public class ExampleFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<ExampleFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(builder ->
            foliagePlacerParts(builder).and(Codec.intRange(0, 16).fieldOf("height").forGetter(ExampleFoliagePlacer::getHeight))
                    .apply(builder, ExampleFoliagePlacer::new));
    private final int height;
    
    public ExampleFoliagePlacer(IntProvider radius, IntProvider offset, int height) {
        super(radius, offset);
        this.height = height;
    }
    
    @Override
    protected @NotNull FoliagePlacerType<?> type() {
        return ModRegistry.EXAMPLE_FOLIAGE_PLACER_TYPE.get();
    }
    
    @Override
    protected void createFoliage(@NotNull LevelSimulatedReader levelSimulatedReader, @NotNull FoliageSetter foliageSetter, @NotNull RandomSource randomSource, @NotNull TreeConfiguration treeConfiguration, int i, @NotNull FoliageAttachment foliageAttachment, int i1, int i2, int i3) {
    
    }
    
    @Override
    public int foliageHeight(@NotNull RandomSource randomSource, int i, @NotNull TreeConfiguration treeConfiguration) {
        return 0;
    }
    
    @Override
    protected boolean shouldSkipLocation(@NotNull RandomSource randomSource, int i, int i1, int i2, int i3, boolean b) {
        return false;
    }
}
