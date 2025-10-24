package net.qianchuan.examplemod.world.feature.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record ExampleRootPlacement(HolderSet<Block> canGrowThrough, HolderSet<Block> muddyRootsIn, BlockStateProvider muddyRootsProvider, int maxRootWidth, int maxRootLength, float randomSkewChance) {
    public static final Codec<ExampleRootPlacement> CODEC = RecordCodecBuilder.create(builder -> builder
            .group(RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("can_grow_through").forGetter(ExampleRootPlacement::canGrowThrough),
                    RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("muddy_roots_in").forGetter(ExampleRootPlacement::muddyRootsIn),
                    BlockStateProvider.CODEC.fieldOf("muddy_roots_provider").forGetter(ExampleRootPlacement::muddyRootsProvider),
                    Codec.intRange(1, 12).fieldOf("max_root_width").forGetter(ExampleRootPlacement::maxRootWidth),
                    Codec.intRange(1, 64).fieldOf("max_root_length").forGetter(ExampleRootPlacement::maxRootLength),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("random_skew_chance").forGetter(ExampleRootPlacement::randomSkewChance))
            .apply(builder, ExampleRootPlacement::new));
    
}
