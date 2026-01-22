package net.ralf2oo2.travelstones.init;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.ralf2oo2.travelstones.TravelStones;
import net.ralf2oo2.travelstones.block.TravelStoneBlock;
import net.ralf2oo2.travelstones.block.entity.TravelStoneBlockEntity;

public class BlockEntityListener {
    @EventListener
    public void registerBlockEntities(BlockEntityRegisterEvent event){
        event.register(TravelStoneBlockEntity.class, TravelStones.NAMESPACE.id("travel_stone").toString());
    }
}
