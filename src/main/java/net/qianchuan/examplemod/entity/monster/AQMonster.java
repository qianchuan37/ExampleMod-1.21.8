package net.qianchuan.examplemod.entity.monster;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoAnimatable;

public abstract class AQMonster extends Monster implements GeoAnimatable {
    protected AQMonster(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }
}
