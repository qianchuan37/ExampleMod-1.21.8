package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasBinding;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public record ExamplePoolAlias(WeightedList<List<PoolAliasBinding>> groups) implements PoolAliasBinding {
    public static final MapCodec<ExamplePoolAlias> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(WeightedList.nonEmptyCodec(Codec.list(PoolAliasBinding.CODEC)).fieldOf("groups").forGetter(ExamplePoolAlias::groups))
            .apply(builder, ExamplePoolAlias::new));
    
    
    @Override
    public void forEachResolved(@NotNull RandomSource randomSource, @NotNull BiConsumer<ResourceKey<StructureTemplatePool>,
            ResourceKey<StructureTemplatePool>> biConsumer) {
        
    }
    
    @Override
    public @NotNull Stream<ResourceKey<StructureTemplatePool>> allTargets() {
        return Stream.empty();
    }
    
    @Override
    public @NotNull MapCodec<? extends PoolAliasBinding> codec() {
        return CODEC;
    }
}
