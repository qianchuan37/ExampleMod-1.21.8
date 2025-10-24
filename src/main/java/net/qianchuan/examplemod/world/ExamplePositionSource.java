package net.qianchuan.examplemod.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.level.gameevent.PositionSourceType;
import net.minecraft.world.phys.Vec3;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public record ExamplePositionSource(BlockPos pos) implements PositionSource {
    public static final MapCodec<ExamplePositionSource> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(BlockPos.CODEC.fieldOf("pos").forGetter(ExamplePositionSource::pos))
            .apply(builder, ExamplePositionSource::new));
    public static final StreamCodec<ByteBuf, ExamplePositionSource> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, ExamplePositionSource::pos, ExamplePositionSource::new);
    
    @Override
    public @NotNull Optional<Vec3> getPosition(@NotNull Level level) {
        return Optional.of(Vec3.atCenterOf(this.pos));
    }
    
    @Override
    public @NotNull PositionSourceType<? extends PositionSource> getType() {
        return ModRegistry.EXAMPLE_POSITION_SOURCE_TYPE.get();
    }
    
    public static class Type implements PositionSourceType<ExamplePositionSource> {
        public @NotNull MapCodec<ExamplePositionSource> codec() {
            return ExamplePositionSource.CODEC;
        }
        
        public @NotNull StreamCodec<ByteBuf, ExamplePositionSource> streamCodec() {
            return ExamplePositionSource.STREAM_CODEC;
        }
    }
}
