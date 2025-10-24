package net.qianchuan.examplemod.world.struture.test;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public class ExampleTest extends RuleTest {
    public static final MapCodec<ExampleTest> CODEC = MapCodec.unit(ExampleTest::new);
    @Override
    public boolean test(@NotNull BlockState blockState, @NotNull RandomSource randomSource) {
        return false;
    }
    
    @Override
    protected @NotNull RuleTestType<?> getType() {
        return ModRegistry.EXAMPLE_RULE_TEST.get();
    }
}
