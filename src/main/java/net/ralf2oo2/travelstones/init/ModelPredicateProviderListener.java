package net.ralf2oo2.travelstones.init;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.render.model.BlockModelPredicateProviderRegistryEvent;
import net.ralf2oo2.client.model.block.TravelStoneBlockModelPredicateProvider;
import net.ralf2oo2.travelstones.TravelStones;

public class ModelPredicateProviderListener {
    @EventListener
    public void registerBlockModelPredicateProviders(BlockModelPredicateProviderRegistryEvent event){
        event.registry.register(BlockListener.stoneTravelStone, TravelStones.NAMESPACE.id("on_state"), new TravelStoneBlockModelPredicateProvider());
    }
}
