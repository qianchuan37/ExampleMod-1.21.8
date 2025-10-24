package net.qianchuan.examplemod.entity.monster;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

@Getter @Setter
public class ExampleMonster extends AQMonster {
    private static final EntityDataAccessor<Boolean> DATA_1 = SynchedEntityData.defineId(ExampleMonster.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_2 = SynchedEntityData.defineId(ExampleMonster.class, EntityDataSerializers.INT);
    private int DATA_3;
    private boolean DATA_4;
    
    public ExampleMonster(EntityType<? extends ExampleMonster> entityType, Level level) {
        super(entityType, level);
        this.DATA_3 = 0;
        this.DATA_4 = false;
    }
    
    public static AttributeSupplier.@NotNull Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.23).add(Attributes.MAX_HEALTH, 20.0);
    }
    
    public void registerGoals() {
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }
    
    public void tick() {
        super.tick();
    }
    
    public void aiStep() {
        super.aiStep();
    }
    
    public boolean hurtServer(@NotNull ServerLevel serverLevel, @NotNull DamageSource damageSource, float v) {
        super.hurtServer(serverLevel, damageSource, v);
        return true;
    }
    
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_1, false);
        builder.define(DATA_2, 0);
    }
    
    protected void readAdditionalSaveData(@NotNull ValueInput valueInput) {
        super.readAdditionalSaveData(valueInput);
        this.setData_1(DATA_1, valueInput.getBooleanOr("data_1", false));
        this.setData_2(DATA_2, valueInput.getIntOr("data_2", 0));
    }

    protected void addAdditionalSaveData(@NotNull ValueOutput valueOutput) {
        super.addAdditionalSaveData(valueOutput);
        valueOutput.putBoolean("data_1", entityData.get(DATA_1));
        valueOutput.putInt("data_2", entityData.get(DATA_2));
        valueOutput.putInt("data_3", this.DATA_3);
        valueOutput.putBoolean("data_4", this.DATA_4);
    }
    
    public void setData_1(EntityDataAccessor<Boolean> data, boolean value) {
        this.entityData.set(data, value);
    }
    
    public void setData_2(EntityDataAccessor<Integer> data, int value) {
        this.entityData.set(data, value);
    }
    
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }
    
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
        return SoundEvents.ZOMBIE_HURT;
    }
    
    protected @NotNull SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }
    
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState block) {
        this.playSound(SoundEvents.ZOMBIE_STEP, 0.15F, 1.0F);
    }
    
    public @NotNull EntityType<?> getType() {
        return super.getType();
    }
    
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }
    
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return GeckoLibUtil.createInstanceCache(this);
    }
    
    public double getTick(@Nullable Object object) {
        return 0;
    }
}
