package net.qianchuan.examplemod.item;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.crafting.display.DisplayContentsFactory;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.material.Fluid;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Stream;

public record ExampleSlotDisplay(Holder<Fluid> fluid) implements SlotDisplay {
    public static final MapCodec<ExampleSlotDisplay> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(RegistryFixedCodec.create(Registries.FLUID).fieldOf("fluid").forGetter(ExampleSlotDisplay::fluid))
            .apply(builder, ExampleSlotDisplay::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ExampleSlotDisplay> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.holderRegistry(Registries.FLUID), ExampleSlotDisplay::fluid, ExampleSlotDisplay::new);
    
    public SlotDisplay.@NotNull Type<ExampleSlotDisplay> type() {
        return ModRegistry.EXAMPLE_SLOT_DISPLAY.get();
    }
    
    public <T> @NotNull Stream<T> resolve(@NotNull ContextMap context, @NotNull DisplayContentsFactory<T> factory) {
        return null;
    }
}
