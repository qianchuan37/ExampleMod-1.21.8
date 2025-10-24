package net.qianchuan.examplemod.advancement.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.*;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class ExampleTrigger extends SimpleCriterionTrigger<ExampleTrigger.TriggerInstance> {
    @Override
    public @NotNull Codec<TriggerInstance> codec() {
        return ExampleTrigger.TriggerInstance.CODEC;
    }
    
    public void trigger(ServerPlayer player) {}
    
    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<ItemPredicate> item, MinMaxBounds.Ints levels)
            implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<ExampleTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create(p_337356_ -> p_337356_
                        .group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(ExampleTrigger.TriggerInstance::player),
                                ItemPredicate.CODEC.optionalFieldOf("item").forGetter(ExampleTrigger.TriggerInstance::item),
                                MinMaxBounds.Ints.CODEC.optionalFieldOf("levels", MinMaxBounds.Ints.ANY).forGetter(ExampleTrigger.TriggerInstance::levels))
                        .apply(p_337356_, ExampleTrigger.TriggerInstance::new));
    }
    
    
}
