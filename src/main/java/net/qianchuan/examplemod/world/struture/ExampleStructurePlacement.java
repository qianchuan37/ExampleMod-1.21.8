package net.qianchuan.examplemod.world.struture;

import com.mojang.datafixers.Products;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

@Getter
public class ExampleStructurePlacement extends StructurePlacement {
    public static final MapCodec<ExampleStructurePlacement> CODEC = RecordCodecBuilder.mapCodec(builder -> codec(builder)
                    .apply(builder, ExampleStructurePlacement::new));
    
    private static Products.P9<RecordCodecBuilder.Mu<ExampleStructurePlacement>,
            Vec3i, StructurePlacement.FrequencyReductionMethod,
            Float, Integer, Optional<StructurePlacement.ExclusionZone>,
            Integer, Integer, Integer, HolderSet<Biome>> codec(RecordCodecBuilder.Instance<ExampleStructurePlacement> instance) {
        Products.P5<RecordCodecBuilder.Mu<ExampleStructurePlacement>, Vec3i, StructurePlacement.FrequencyReductionMethod, Float, Integer, Optional<StructurePlacement.ExclusionZone>> p5 = placementCodec(instance);
        Products.P4<RecordCodecBuilder.Mu<ExampleStructurePlacement>, Integer, Integer, Integer, HolderSet<Biome>> p4 = instance
                .group(
                        Codec.intRange(0, 1023).fieldOf("distance").forGetter(ExampleStructurePlacement::getDistance),
                        Codec.intRange(0, 1023).fieldOf("spread").forGetter(ExampleStructurePlacement::getSpread),
                        Codec.intRange(1, 4095).fieldOf("count").forGetter(ExampleStructurePlacement::getCount),
                        RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("preferred_biomes").forGetter(ExampleStructurePlacement::getPreferredBiomes));
        return new Products.P9<>(p5.t1(), p5.t2(), p5.t3(), p5.t4(), p5.t5(), p4.t1(), p4.t2(), p4.t3(), p4.t4());
    }
    private final int distance;
    private final int spread;
    private final int count;
    private final HolderSet<Biome> preferredBiomes;
    
    public ExampleStructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone, int distance, int spread, int count, HolderSet<Biome> preferredBiomes) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
        this.count = count;
        this.distance = distance;
        this.spread = spread;
        this.preferredBiomes = preferredBiomes;
    }
    
    public ExampleStructurePlacement(int distance, int spread, int count, HolderSet<Biome> preferredBiomes) {
        this(Vec3i.ZERO, FrequencyReductionMethod.DEFAULT, 1.0F, 0, Optional.empty(), distance, spread, count, preferredBiomes);
    }
    
    @Override
    protected boolean isPlacementChunk(@NotNull ChunkGeneratorStructureState chunkGeneratorStructureState, int i, int i1) {
        return false;
    }
    
    @Override
    public @NotNull StructurePlacementType<?> type() {
        return ModRegistry.EXAMPLE_STRUCTURE_PLACEMENT.get();
    }
}
