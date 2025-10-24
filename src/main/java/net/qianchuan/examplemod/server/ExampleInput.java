package net.qianchuan.examplemod.server;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.dialog.input.InputControl;
import org.jetbrains.annotations.NotNull;

public record ExampleInput(Component label, boolean initial, String onTrue, String onFalse) implements InputControl {
    public static final MapCodec<ExampleInput> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(ComponentSerialization.CODEC.fieldOf("label").forGetter(ExampleInput::label),
                    Codec.BOOL.optionalFieldOf("initial", false).forGetter(ExampleInput::initial),
                    Codec.STRING.optionalFieldOf("on_true", "true").forGetter(ExampleInput::onTrue),
                    Codec.STRING.optionalFieldOf("on_false", "false").forGetter(ExampleInput::onFalse))
            .apply(builder, ExampleInput::new));
    
    @Override
    public @NotNull MapCodec<? extends InputControl> mapCodec() {
        return MAP_CODEC;
    }
}
