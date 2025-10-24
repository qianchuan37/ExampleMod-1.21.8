package net.qianchuan.examplemod.block;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ExampleSensor extends Sensor<LivingEntity> {
    @Override
    protected void doTick(@NotNull ServerLevel serverLevel, @NotNull LivingEntity livingEntity) {
    
    }
    
    @Override
    public @NotNull Set<MemoryModuleType<?>> requires() {
        return Set.of();
    }
}
