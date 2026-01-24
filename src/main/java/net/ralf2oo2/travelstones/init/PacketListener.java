package net.ralf2oo2.travelstones.init;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.network.packet.PacketRegisterEvent;
import net.modificationstation.stationapi.api.registry.PacketTypeRegistry;
import net.modificationstation.stationapi.api.registry.Registry;
import net.ralf2oo2.packet.clientbound.SetPlayerDestinationPacket;
import net.ralf2oo2.packet.serverbound.CheckPlayerDestinationPacket;
import net.ralf2oo2.travelstones.TravelStones;

public class PacketListener {
    @EventListener
    public void registerPackets(PacketRegisterEvent event) {
        Registry.register(PacketTypeRegistry.INSTANCE, TravelStones.NAMESPACE.id("check_player_destination"), CheckPlayerDestinationPacket.TYPE);
        Registry.register(PacketTypeRegistry.INSTANCE, TravelStones.NAMESPACE.id("set_player_destination"), SetPlayerDestinationPacket.TYPE);
    }
}
