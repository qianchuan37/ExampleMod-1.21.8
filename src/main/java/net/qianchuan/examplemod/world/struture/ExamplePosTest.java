package net.qianchuan.examplemod.world.struture;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType;
import net.qianchuan.examplemod.util.register.ModRegistry;
import org.jetbrains.annotations.NotNull;

public class ExamplePosTest extends PosRuleTest {
    public static final MapCodec<ExamplePosTest> CODEC = MapCodec.unit(ExamplePosTest::new);

    private ExamplePosTest() {
    }
    
    public boolean test(@NotNull BlockPos p_230301_, @NotNull BlockPos p_230302_, @NotNull BlockPos p_230303_, @NotNull RandomSource p_230304_) {
        return true;
    }
    
    protected @NotNull PosRuleTestType<?> getType() {
        return ModRegistry.EXAMPLE_POS_RULE_TEST.get();
    }
}
