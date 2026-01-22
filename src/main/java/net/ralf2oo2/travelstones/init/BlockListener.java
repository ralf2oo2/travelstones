package net.ralf2oo2.travelstones.init;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;
import net.ralf2oo2.travelstones.TravelStones;
import net.ralf2oo2.travelstones.block.TravelStoneBlock;

public class BlockListener {
    public static Block stoneTravelStone;
    @EventListener
    public void registerBlocks(BlockRegistryEvent event){
        stoneTravelStone = new TravelStoneBlock(TravelStones.NAMESPACE.id("stone_travel_stone"), Material.STONE).setTranslationKey(TravelStones.NAMESPACE, "stone_travel_stone").setHardness(1.5F);
    }
}
