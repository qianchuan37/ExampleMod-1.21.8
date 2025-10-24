package net.qianchuan.examplemod.block.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.qianchuan.examplemod.util.register.ModRegistry;

public class ExampleBlockEntity extends BlockEntity {
    public ExampleBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModRegistry.EXAMPLE_BLOCK_ENTITY.get(), pos, blockState);
    }
}
