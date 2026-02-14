package net.acoyt.carrion.impl.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;

public class CarrionLanternBlock extends FacingBlock implements Waterloggable {
    public static final MapCodec<CarrionLanternBlock> CODEC = createCodec(CarrionLanternBlock::new);

    public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;

    public static final VoxelShape DOWN_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);
    public static final VoxelShape UP_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);
    public static final VoxelShape NORTH_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);
    public static final VoxelShape SOUTH_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);
    public static final VoxelShape WEST_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);
    public static final VoxelShape EAST_SHAPE = createCuboidShape(3, 0, 3, 13, 10, 13);

    public MapCodec<? extends FacingBlock> getCodec() {
        return CODEC;
    }

    public CarrionLanternBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getDefaultState().with(FACING, Direction.DOWN).with(WATERLOGGED, false));
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return switch (state.get(FACING)) {
            case DOWN -> DOWN_SHAPE;
            case UP -> UP_SHAPE;
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case WEST -> WEST_SHAPE;
            case EAST -> EAST_SHAPE;
        };
    }

    public BlockState getPlacementState(@NotNull ItemPlacementContext ctx) {
        FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
        return this.getDefaultState().with(FACING, ctx.getSide().getOpposite()).with(WATERLOGGED, fluidState.isOf(Fluids.WATER));
    }

    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    public void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED);
    }

    public boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }
}
