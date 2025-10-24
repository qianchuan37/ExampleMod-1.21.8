package net.qianchuan.examplemod.gametest;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

@Getter
public class ExampleTestInstance extends GameTestInstance {
    public static final MapCodec<ExampleTestInstance> CODEC = RecordCodecBuilder.mapCodec(p_400879_ -> p_400879_
            .group(ResourceKey.codec(Registries.TEST_FUNCTION).fieldOf("function").forGetter(ExampleTestInstance::getFunction),
                    TestData.CODEC.forGetter(b -> b.info()))
            .apply(p_400879_, ExampleTestInstance::new));
    private final ResourceKey<Consumer<GameTestHelper>> function;
    
    public ExampleTestInstance(ResourceKey<Consumer<GameTestHelper>> function, TestData<Holder<TestEnvironmentDefinition>> info) {
        super(info);
        this.function = function;
    }
    
    @Override
    public void run(@NotNull GameTestHelper gameTestHelper) {
    
    }
    
    @Override
    public @NotNull MapCodec<? extends GameTestInstance> codec() {
        return CODEC;
    }
    
    @Override
    protected @NotNull MutableComponent typeDescription() {
        return Component.empty();
    }
}
