package net.qianchuan.examplemod.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import org.jetbrains.annotations.NotNull;

public record ExampleDataComponentPredicate(MinMaxBounds.Ints durability, MinMaxBounds.Ints damage) implements DataComponentPredicate {
    public static final Codec<ExampleDataComponentPredicate> CODEC = RecordCodecBuilder.create(builder -> builder
            .group(MinMaxBounds.Ints.CODEC.optionalFieldOf("durability", MinMaxBounds.Ints.ANY).forGetter(ExampleDataComponentPredicate::durability),
                    MinMaxBounds.Ints.CODEC.optionalFieldOf("damage", MinMaxBounds.Ints.ANY).forGetter(ExampleDataComponentPredicate::damage))
            .apply(builder, ExampleDataComponentPredicate::new));
    
    @Override
    public boolean matches(@NotNull DataComponentGetter dataComponentGetter) {
        return false;
    }
}