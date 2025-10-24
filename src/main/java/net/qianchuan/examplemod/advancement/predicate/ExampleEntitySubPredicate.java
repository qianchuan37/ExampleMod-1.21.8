package net.qianchuan.examplemod.advancement.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record ExampleEntitySubPredicate(boolean hasRaid, boolean isCaptain) implements EntitySubPredicate {
    public static final MapCodec<ExampleEntitySubPredicate> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
            .group(Codec.BOOL.optionalFieldOf("has_raid", false).forGetter(ExampleEntitySubPredicate::hasRaid),
                    Codec.BOOL.optionalFieldOf("is_captain", false).forGetter(ExampleEntitySubPredicate::isCaptain))
            .apply(builder, ExampleEntitySubPredicate::new));
    
    @Override
    public @NotNull MapCodec<? extends EntitySubPredicate> codec() {
        return CODEC;
    }
    
    @Override
    public boolean matches(@NotNull Entity entity, @NotNull ServerLevel serverLevel, @Nullable Vec3 vec3) {
        return false;
    }
}
