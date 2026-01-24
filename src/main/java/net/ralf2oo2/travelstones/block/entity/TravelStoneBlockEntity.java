package net.ralf2oo2.travelstones.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.entity.BlockEntity;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.network.packet.PacketHelper;
import net.ralf2oo2.packet.serverbound.CheckPlayerDestinationPacket;
import net.ralf2oo2.travelstones.block.TravelStoneBlock;

public class TravelStoneBlockEntity extends BlockEntity {
    Boolean isTop;
    boolean playerOwned;
    public Boolean hasDestination;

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
        if(hasDestination == null && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT){
            PacketHelper.send(new CheckPlayerDestinationPacket(x, y, z));
        }

    }

    public void setHasDestination(boolean hasDestination){
        this.hasDestination = hasDestination;
        if(hasDestination){
            world.setBlockDirty(x, y, z);
        }
    }
}
