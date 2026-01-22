package net.ralf2oo2.client.model.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.client.model.block.BlockModelPredicateProvider;
import org.jetbrains.annotations.Nullable;

public class TravelStoneBlockModelPredicateProvider implements BlockModelPredicateProvider {
    @Override
    public float call(BlockState blockState, @Nullable BlockView blockView, @Nullable BlockPos blockPos, int i) {
        return 0;
    }
}
