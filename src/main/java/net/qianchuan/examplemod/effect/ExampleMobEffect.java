package net.qianchuan.examplemod.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class ExampleMobEffect extends MobEffect {
    public ExampleMobEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
    
    public boolean applyEffectTick(@NotNull ServerLevel level, @NotNull LivingEntity entity, int amplifier) {
        return true;
    }
    
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return false;
    }
}