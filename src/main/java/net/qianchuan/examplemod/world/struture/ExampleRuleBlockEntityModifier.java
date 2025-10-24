package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.templatesystem.rule.blockentity.RuleBlockEntityModifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.rule.blockentity.RuleBlockEntityModifierType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ExampleRuleBlockEntityModifier implements RuleBlockEntityModifier {
    public static final MapCodec<ExampleRuleBlockEntityModifier> CODEC = MapCodec.unit(new ExampleRuleBlockEntityModifier());
    
    @Override
    public @Nullable CompoundTag apply(@NotNull RandomSource randomSource, @Nullable CompoundTag compoundTag) {
        return null;
    }
    
    @Override
    public @NotNull RuleBlockEntityModifierType<?> getType() {
        return ModRegistry.EXAMPLE_RULE_BLOCK_ENTITY_MODIFIER.get();
    }
}
