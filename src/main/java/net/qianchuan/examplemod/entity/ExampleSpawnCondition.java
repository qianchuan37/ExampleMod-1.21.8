package net.qianchuan.examplemod.entity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.variant.SpawnCondition;
import net.minecraft.world.entity.variant.SpawnContext;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.NotNull;

public record ExampleSpawnCondition(HolderSet<Biome> requiredBiomes) implements SpawnCondition {
    public static final MapCodec<ExampleSpawnCondition> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomes").forGetter(ExampleSpawnCondition::requiredBiomes))
            .apply(builder, ExampleSpawnCondition::new));
    
    @Override
    public @NotNull MapCodec<? extends SpawnCondition> codec() {
        return CODEC;
    }
    
    @Override
    public boolean test(SpawnContext spawnContext) {
        return false;
    }
}
