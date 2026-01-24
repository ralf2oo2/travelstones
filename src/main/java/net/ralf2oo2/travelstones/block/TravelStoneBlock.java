package net.ralf2oo2.travelstones.block;

import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.material.Material;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.state.StateManager;
import net.modificationstation.stationapi.api.state.property.BooleanProperty;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.template.block.TemplateBlockWithEntity;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.world.BlockStateView;
import net.ralf2oo2.travelstones.block.entity.TravelStoneBlockEntity;
import net.ralf2oo2.travelstones.init.BlockListener;
import net.ralf2oo2.util.TravelStateHelper;

import java.util.ArrayList;
import java.util.List;

public class TravelStoneBlock extends TemplateBlockWithEntity {

    public static BooleanProperty IS_TOP = BooleanProperty.of("is_top");

    private static final float  WIDTH = 1f / 16f * 12;
    private static final float  WIDTH_OFFSET = (1f - (1f / 16f * 12)) * 0.5f;
    private static final float  TOP_HEIGHT = 1f / 16f * 2;
    private static final float  BASE_HEIGHT = 1f / 16f * 4;

    public TravelStoneBlock(Identifier identifier, Material material) {
        super(identifier, material);
        setDefaultState(getDefaultState().with(IS_TOP, false));
    }

    @Override
    public void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(IS_TOP);
    }

    @Override
    public boolean isOpaque() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void neighborUpdate(World world, int x, int y, int z, int id) {
        BlockState blockState = world.getBlockState(x, y, z);
        if(blockState.contains(IS_TOP)){
            boolean isTop = blockState.get(IS_TOP);
            BlockState other = world.getBlockState(x, isTop ? y - 1 : y + 1, z);
            if(isTop && (!other.contains(IS_TOP) || other.get(IS_TOP))){
                world.setBlock(x, y, z, 0);
            }
            if(!isTop && (!other.contains(IS_TOP) || !other.get(IS_TOP))){
                this.dropStacks(world, x, y, z, 0);
                world.setBlock(x, y, z, 0);
            }
        }
    }

    public BlockPos getBottomBlock(World world, int x, int y, int z){
        BlockState blockState = world.getBlockState(x, y, z);
        if(blockState.contains(IS_TOP) && blockState.get(IS_TOP)){
            return new BlockPos(x, y - 1, z);
        }
        return new BlockPos(x, y, z);
    }

    @Override
    public void updateBoundingBox(BlockView blockView, int x, int y, int z) {
        if(blockView instanceof BlockStateView blockStateView){
            BlockState blockState = blockStateView.getBlockState(x, y, z);
            boolean isTop = blockState.get(IS_TOP);
            if(isTop){
                setBoundingBox(WIDTH_OFFSET, 0, WIDTH_OFFSET, WIDTH_OFFSET + WIDTH, 1f - TOP_HEIGHT, WIDTH_OFFSET + WIDTH);
            } else {
                setBoundingBox(WIDTH_OFFSET, 0, WIDTH_OFFSET, WIDTH_OFFSET + WIDTH, 1f, WIDTH_OFFSET + WIDTH);
            }
        }
    }

    @Override
    public void addIntersectingBoundingBox(World world, int x, int y, int z, Box box, ArrayList boxes) {
        BlockState blockState = world.getBlockState(x, y, z);
        boolean isTop = blockState.get(IS_TOP);
        if(isTop){
            setBoundingBox(WIDTH_OFFSET, 0, WIDTH_OFFSET, WIDTH_OFFSET + WIDTH, 1f - TOP_HEIGHT, WIDTH_OFFSET + WIDTH);
            super.addIntersectingBoundingBox(world, x, y, z, box, boxes);
        } else {
            setBoundingBox(WIDTH_OFFSET, 0, WIDTH_OFFSET, WIDTH_OFFSET + WIDTH, 1f, WIDTH_OFFSET + WIDTH);
            super.addIntersectingBoundingBox(world, x, y, z, box, boxes);
            setBoundingBox(0f, 0f, 0f, 1f, BASE_HEIGHT, 1f);
            super.addIntersectingBoundingBox(world, x, y, z, box, boxes);
        }
        this.setBoundingBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void onPlaced(World world, int x, int y, int z, LivingEntity placer) {
        world.setBlockStateWithNotify(x, y + 1, z, getDefaultState().with(IS_TOP, true));
    }

    @Override
    protected BlockEntity createBlockEntity() {
        return new TravelStoneBlockEntity();
    }

    @Override
    public List<ItemStack> getDropList(World world, int x, int y, int z, BlockState state, int meta) {
        if(state.get(IS_TOP)){
            return List.of();
        }
        return List.of(new ItemStack(this));
    }

    @Override
    public boolean onUse(World world, int x, int y, int z, PlayerEntity player) {
        TravelState travelState = TravelStateHelper.getOrCreateState(world, player);

        BlockPos bottom = getBottomBlock(world, x, y, z);
        if(world.getBlockEntity(bottom.getX(), bottom.getY(), bottom.getZ()) instanceof TravelStoneBlockEntity blockEntity){
            blockEntity.setHasDestination(true);
        }
        if(world.isRemote){
            return true;
        }
        travelState.addDestination(world, bottom);
        return true;
    }
}
