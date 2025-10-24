package net.qianchuan.examplemod.world.biome;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

@Getter
public class ExampleBiomeSource extends BiomeSource {
    public static final MapCodec<ExampleBiomeSource> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Biome.LIST_CODEC.fieldOf("biomes").forGetter(ExampleBiomeSource::getAllowedBiomes),
                    Codec.intRange(0, 62).fieldOf("scale").orElse(2).forGetter(ExampleBiomeSource::getSize))
            .apply(builder, ExampleBiomeSource::new));
    private final HolderSet<Biome> allowedBiomes;
    private final int bitShift;
    private final int size;
    
    public ExampleBiomeSource(HolderSet<Biome> allowedBiomes, int size) {
        this.allowedBiomes = allowedBiomes;
        this.bitShift = size + 2;
        this.size = size;
    }
    
    @Override
    protected @NotNull MapCodec<? extends BiomeSource> codec() {
        return CODEC;
    }
    
    @Override
    protected @NotNull Stream<Holder<Biome>> collectPossibleBiomes() {
        return this.allowedBiomes.stream();
    }
    
    @Override
    public @NotNull Holder<Biome> getNoiseBiome(int i, int i1, int i2, Climate.@NotNull Sampler sampler) {
        return this.allowedBiomes.get(Math.floorMod((i >> this.bitShift) + (i2 >> this.bitShift), this.allowedBiomes.size()));
    }
}
