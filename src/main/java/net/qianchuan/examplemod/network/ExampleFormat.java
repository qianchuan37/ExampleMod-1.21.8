package net.qianchuan.examplemod.network;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.numbers.NumberFormat;
import net.minecraft.network.chat.numbers.NumberFormatType;
import net.minecraft.network.codec.StreamCodec;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public class ExampleFormat implements NumberFormat {
    public static final NumberFormatType<ExampleFormat> TYPE = new NumberFormatType<>() {
        private static final MapCodec<ExampleFormat> CODEC = MapCodec.unit(ExampleFormat::new);
        private static final StreamCodec<RegistryFriendlyByteBuf, ExampleFormat> STREAM_CODEC = StreamCodec.unit(new ExampleFormat());
        
        public @NotNull MapCodec<ExampleFormat> mapCodec() {
            return CODEC;
        }
        
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, ExampleFormat> streamCodec() {
            return STREAM_CODEC;
        }
    };
    
    @Override
    public @NotNull NumberFormatType<ExampleFormat> type() {
        return ModRegistry.EXAMPLE_NUMBER_FORMAT.get();
    }

    @Override
    public @NotNull MutableComponent format(int i) {
        return Component.empty();
    }
}