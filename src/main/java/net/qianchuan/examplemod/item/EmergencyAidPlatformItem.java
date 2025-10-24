package net.qianchuan.examplemod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

import static net.minecraft.util.Mth.abs;
import static net.minecraft.world.level.block.Blocks.SLIME_BLOCK;

public class EmergencyAidPlatformItem extends Item {
    private static final int PLATFORM_SIZE = 3;
    private static final int SPAWN_HEIGHT = 4;
    private static final int COOLDOWN_TIME = 20;
    private static final int DURATION_TIME = 200;
    public EmergencyAidPlatformItem(Properties properties) {
        super(properties);
    }
    
    @Override
    public @NotNull InteractionResult use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (level.isClientSide() && player.isFallFlying() && level.getBlockState(player.getOnPos().below(SPAWN_HEIGHT)).isAir()){
            BlockPos blockPos = player.getOnPos().below(SPAWN_HEIGHT);
            List<BlockPos> placedBlockPos = generateSlimePlatform((ServerLevel) level,blockPos);
            if (!placedBlockPos.isEmpty()){
                player.getCooldowns().addCooldown(itemStack, COOLDOWN_TIME);
                itemStack.shrink(1);
                Executors.newSingleThreadExecutor().execute(() -> removeSlimePlatform(level,placedBlockPos));
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.FAIL;
    }

    private List<BlockPos> generateSlimePlatform(ServerLevel level, BlockPos centerBlockPos) {
        List<BlockPos> list = new ArrayList<>(2*PLATFORM_SIZE*PLATFORM_SIZE+2*PLATFORM_SIZE+1);
        BlockState blockstate = SLIME_BLOCK.defaultBlockState();
        for (int x = -PLATFORM_SIZE; x <= PLATFORM_SIZE; x++) {
            for (int z = -PLATFORM_SIZE; z <= PLATFORM_SIZE && abs(x) + abs(z) <= PLATFORM_SIZE; z++) {
                BlockPos targetBlockpos = centerBlockPos.offset(x,-PLATFORM_SIZE,z);
                BlockState targetState = level.getBlockState(targetBlockpos);
                if (targetState.isAir()) {
                    level.setBlock(targetBlockpos, blockstate, 3);
                    list.add(targetBlockpos);
                }
            }
        }
        return list;
    }

    private void removeSlimePlatform(Level level, List<BlockPos> placedBlockPos) {
        BlockState air = Blocks.AIR.defaultBlockState();
        for (BlockPos pos : placedBlockPos) {
            BlockState blockstate = level.getBlockState(pos);
            if (blockstate.is(SLIME_BLOCK)) {
                level.setBlock(pos, air,0);
            }
        }
    }
}
