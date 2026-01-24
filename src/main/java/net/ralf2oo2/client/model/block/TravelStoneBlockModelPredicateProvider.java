package net.ralf2oo2.client.model.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.client.model.block.BlockModelPredicateProvider;
import net.ralf2oo2.travelstones.block.entity.TravelStoneBlockEntity;
import org.jetbrains.annotations.Nullable;

public class TravelStoneBlockModelPredicateProvider implements BlockModelPredicateProvider {
    @Override
    public float call(BlockState blockState, @Nullable BlockView blockView, @Nullable BlockPos blockPos, int i) {
        if(blockView == null || blockPos == null) {
            return 0;
        }
        if(blockView.getBlockEntity(blockPos.getX(), blockPos.getY(), blockPos.getZ()) instanceof TravelStoneBlockEntity blockEntity && blockEntity.hasDestination != null && blockEntity.hasDestination){
            return 1;
        }
        return 0;
    }
}
