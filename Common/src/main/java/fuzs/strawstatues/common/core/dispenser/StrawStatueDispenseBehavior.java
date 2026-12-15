package fuzs.strawstatues.common.core.dispenser;

import com.mojang.serialization.MapCodec;
import fuzs.statuemenus.common.api.v1.world.inventory.data.StatuePose;
import fuzs.strawstatues.common.init.ModRegistry;
import fuzs.strawstatues.common.world.entity.decoration.StrawStatue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PostSpawnProcessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

public class StrawStatueDispenseBehavior implements DispenseBehavior {
    public static final StrawStatueDispenseBehavior INSTANCE = new StrawStatueDispenseBehavior();
    public static final MapCodec<StrawStatueDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private StrawStatueDispenseBehavior() {
        // NO-OP
    }

    @Override
    public DispenseBehavior.DispenseResult execute(BlockSource blockSource, ItemStack itemStack) {
        Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
        BlockPos blockPos = blockSource.pos().relative(direction);
        ServerLevel serverLevel = blockSource.level();
        PostSpawnProcessor<StrawStatue> postSpawnConfig = EntityType.appendDefaultStackConfig((StrawStatue strawStatue) -> {
            strawStatue.setYRot(direction.toYRot());
            StatuePose.randomValue().applyToEntity(strawStatue);
        }, serverLevel, itemStack, null);
        StrawStatue strawStatue = ModRegistry.STRAW_STATUE_ENTITY_TYPE.value()
                .spawn(serverLevel, postSpawnConfig, blockPos, EntitySpawnReason.DISPENSER, false, false);
        if (strawStatue != null) {
            itemStack.shrink(1);
        }

        return DispenseBehavior.DispenseResult.success(itemStack);
    }

    @Override
    public MapCodec<StrawStatueDispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
