package net.qianchuan.examplemod.entity.animal;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoAnimatable;

public abstract class AQAnimal extends Animal implements GeoAnimatable {
    protected AQAnimal(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }
}
