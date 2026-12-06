
package org.aaaa.mekacore.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DarrelBlock extends Block {

    public static final DirectionProperty FACING =
            BlockStateProperties.HORIZONTAL_FACING;

    private static final VoxelShape NORTH_SHAPE = Shapes.or(
            box(0, 0, 4, 16, 8, 12),
            box(-2, 1, 6, 0, 4, 10),
            box(16, 0, 6, 22, 6, 10)
    );

    public DarrelBlock() {
        super(BlockBehaviour.Properties.of()
                .sound(SoundType.WOOL));

        registerDefaultState(stateDefinition.any()
                .setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection()
                        .getOpposite()
                        .getCounterClockWise());
    }

    private VoxelShape rotateShape(Direction direction) {
        if (direction == Direction.NORTH) {
            return NORTH_SHAPE;
        }

        VoxelShape[] buffer = {Shapes.empty()};

        NORTH_SHAPE.forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) -> {
            double x1 = minX;
            double z1 = minZ;
            double x2 = maxX;
            double z2 = maxZ;

            int rotations = switch (direction) {
                case EAST -> 1;
                case SOUTH -> 2;
                case WEST -> 3;
                default -> 0;
            };

            for (int i = 0; i < rotations; i++) {
                double oldX1 = x1;
                double oldX2 = x2;

                x1 = 1.0 - z2;
                x2 = 1.0 - z1;
                z1 = oldX1;
                z2 = oldX2;
            }

            buffer[0] = Shapes.or(buffer[0], Shapes.box(
                    x1, minY, z1,
                    x2, maxY, z2
            ));
        });

        return buffer[0];
    }

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context) {
        return rotateShape(state.getValue(FACING));
    }

    @Override
    protected VoxelShape getCollisionShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context) {
        return rotateShape(state.getValue(FACING));
    }
}
