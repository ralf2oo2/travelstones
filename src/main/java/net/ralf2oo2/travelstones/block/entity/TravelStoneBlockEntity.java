package net.ralf2oo2.travelstones.block.entity;

import net.minecraft.block.entity.BlockEntity;
import net.modificationstation.stationapi.api.block.BlockState;
import net.ralf2oo2.travelstones.block.TravelStoneBlock;

public class TravelStoneBlockEntity extends BlockEntity {
    Boolean isTop;
    boolean playerOwned;

    @Override
    public void tick() {
        if(isTop == null){
            BlockState blockState = world.getBlockState(x, y, z);
            if(!blockState.contains(TravelStoneBlock.IS_TOP)){
                markRemoved();
                return;
            }
            isTop = blockState.get(TravelStoneBlock.IS_TOP);
        }
        if(isTop){
            return;
        }

    }
}
