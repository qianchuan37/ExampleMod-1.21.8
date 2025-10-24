package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

@Getter
public class SingleStructurePlacement extends StructurePlacement {
    public static final MapCodec<SingleStructurePlacement> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Codec.INT.fieldOf("salt").forGetter(SingleStructurePlacement::salt),
                    BlockPos.CODEC.fieldOf("pos").forGetter(SingleStructurePlacement::getPos))
            .apply(builder, SingleStructurePlacement::new));
    private final BlockPos pos;
    private final ChunkPos chunkPos;
    public SingleStructurePlacement(int salt, BlockPos pos) {
        super(Vec3i.ZERO, FrequencyReductionMethod.DEFAULT, 1, salt, Optional.empty());
        this.pos = pos;
        this.chunkPos = new ChunkPos(pos);
    }
    
    @Override
    protected boolean isPlacementChunk(@NotNull ChunkGeneratorStructureState chunkGeneratorStructureState, int chunkX, int chunkZ) {
        return chunkPos.x == chunkX && chunkPos.z == chunkZ;
    }
    
    @Override
    public @NotNull StructurePlacementType<?> type() {
        return ModRegistry.SINGLE_STRUCTURE_PLACEMENT.get();
    }
}
