package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;

public class ExamplePoolElement extends StructurePoolElement {
    public static final MapCodec<ExamplePoolElement> CODEC = MapCodec.unit(ExamplePoolElement::new);
    
    private ExamplePoolElement() {
        super(StructureTemplatePool.Projection.TERRAIN_MATCHING);
    }
    
    public @NotNull Vec3i getSize(@NotNull StructureTemplateManager p_227169_, @NotNull Rotation p_227170_) {
        return Vec3i.ZERO;
    }
    
    public @NotNull List<StructureTemplate.JigsawBlockInfo> getShuffledJigsawBlocks(@NotNull StructureTemplateManager p_227176_,
                                                                                    @NotNull BlockPos p_227177_,
                                                                                    @NotNull Rotation p_227178_,
                                                                                    @NotNull RandomSource p_227179_) {
        return Collections.emptyList();
    }
    
    public @NotNull BoundingBox getBoundingBox(@NotNull StructureTemplateManager p_227172_, @NotNull BlockPos p_227173_, @NotNull Rotation p_227174_) {
        throw new IllegalStateException("error");
    }
    
    public boolean place(@NotNull StructureTemplateManager p_227158_, @NotNull WorldGenLevel p_227159_, @NotNull StructureManager p_227160_,
                         @NotNull ChunkGenerator p_227161_, @NotNull BlockPos p_227162_, @NotNull BlockPos p_227163_,
                         @NotNull Rotation p_227164_, @NotNull BoundingBox p_227165_, @NotNull RandomSource p_227166_,
                         @NotNull LiquidSettings p_352245_, boolean p_227167_) {
        return true;
    }
    
    public @NotNull StructurePoolElementType<?> getType() {
        return ModRegistry.EXAMPLE_POOL_ELEMENT.get();
    }
}
