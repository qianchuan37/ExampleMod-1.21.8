package net.qianchuan.examplemod.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public record ExampleRecipeDisplay(int width, int height, List<SlotDisplay> ingredients, SlotDisplay result, SlotDisplay craftingStation) implements RecipeDisplay {
    public static final MapCodec<ExampleRecipeDisplay> MAP_CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Codec.INT.fieldOf("width").forGetter(ExampleRecipeDisplay::width),
                    Codec.INT.fieldOf("height").forGetter(ExampleRecipeDisplay::height),
                    SlotDisplay.CODEC.listOf().fieldOf("ingredients").forGetter(ExampleRecipeDisplay::ingredients),
                    SlotDisplay.CODEC.fieldOf("result").forGetter(ExampleRecipeDisplay::result),
                    SlotDisplay.CODEC.fieldOf("crafting_station").forGetter(ExampleRecipeDisplay::craftingStation))
            .apply(builder, ExampleRecipeDisplay::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ExampleRecipeDisplay> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ExampleRecipeDisplay::width,
            ByteBufCodecs.VAR_INT, ExampleRecipeDisplay::height,
            SlotDisplay.STREAM_CODEC.apply(ByteBufCodecs.list()), ExampleRecipeDisplay::ingredients,
            SlotDisplay.STREAM_CODEC, ExampleRecipeDisplay::result,
            SlotDisplay.STREAM_CODEC, ExampleRecipeDisplay::craftingStation,
            ExampleRecipeDisplay::new);
    public static final RecipeDisplay.Type<ExampleRecipeDisplay> TYPE = new RecipeDisplay.Type<>(MAP_CODEC, STREAM_CODEC);
    
    public RecipeDisplay.@NotNull Type<ExampleRecipeDisplay> type() {
        return TYPE;
    }
    
    public boolean isEnabled(@NotNull FeatureFlagSet flagSet) {
        return false;
    }
}
