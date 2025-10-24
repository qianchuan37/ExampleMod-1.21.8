package net.qianchuan.examplemod.world.carver;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public class ExampleWorldCarver extends WorldCarver<ExampleWorldCarverConfiguration> {
    public ExampleWorldCarver(Codec<ExampleWorldCarverConfiguration> codec) {
        super(codec);
    }
    
    @Override
    public boolean carve(@NotNull CarvingContext carvingContext, @NotNull ExampleWorldCarverConfiguration exampleWorldCarverConfiguration, @NotNull ChunkAccess chunkAccess, @NotNull Function<BlockPos, Holder<Biome>> function, @NotNull RandomSource randomSource, @NotNull Aquifer aquifer, @NotNull ChunkPos chunkPos, @NotNull CarvingMask carvingMask) {
        return false;
    }
    
    @Override
    public boolean isStartChunk(@NotNull ExampleWorldCarverConfiguration exampleWorldCarverConfiguration, @NotNull RandomSource randomSource) {
        return false;
    }
}
