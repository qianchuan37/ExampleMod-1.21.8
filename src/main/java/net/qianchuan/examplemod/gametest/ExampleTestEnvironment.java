package net.qianchuan.examplemod.gametest;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record ExampleTestEnvironment(List<Holder<TestEnvironmentDefinition>> definitions) implements TestEnvironmentDefinition {
    public static final MapCodec<ExampleTestEnvironment> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(TestEnvironmentDefinition.CODEC.listOf().fieldOf("definitions").forGetter(ExampleTestEnvironment::definitions))
            .apply(builder, ExampleTestEnvironment::new));
    
    @Override
    public void setup(@NotNull ServerLevel serverLevel) {
    
    }
    
    @Override
    public @NotNull MapCodec<? extends TestEnvironmentDefinition> codec() {
        return CODEC;
    }
}
