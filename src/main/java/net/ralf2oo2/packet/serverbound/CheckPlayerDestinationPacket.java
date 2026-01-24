package net.ralf2oo2.packet.serverbound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.NetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.entity.player.PlayerHelper;
import net.modificationstation.stationapi.api.network.packet.ManagedPacket;
import net.modificationstation.stationapi.api.network.packet.PacketHelper;
import net.modificationstation.stationapi.api.network.packet.PacketType;
import net.modificationstation.stationapi.api.util.SideUtil;
import net.modificationstation.stationapi.api.util.math.StationBlockPos;
import net.ralf2oo2.packet.clientbound.SetPlayerDestinationPacket;
import net.ralf2oo2.travelstones.block.TravelState;
import net.ralf2oo2.travelstones.block.entity.TravelStoneBlockEntity;
import net.ralf2oo2.util.TravelStateHelper;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class CheckPlayerDestinationPacket extends Packet implements ManagedPacket<CheckPlayerDestinationPacket> {
    public static final PacketType<CheckPlayerDestinationPacket> TYPE = PacketType.builder(false, true, CheckPlayerDestinationPacket::new).build();

    public BlockPos pos;

    public CheckPlayerDestinationPacket(){}

    public CheckPlayerDestinationPacket(int x, int y, int z){
        pos = new BlockPos(x, y, z);
    }

    @Override
    public void read(DataInputStream stream) {
        try {
            pos = StationBlockPos.fromLong(stream.readLong());
        } catch (IOException e){

        }
    }

    @Override
    public void write(DataOutputStream stream) {
        try {
            stream.writeLong(pos.asLong());
        } catch (IOException e){

        }
    }

    @Override
    public void apply(NetworkHandler networkHandler) {
        SideUtil.run(() -> handleClient(networkHandler), () -> handleServer(networkHandler));
    }

    // This will run on client
    @Environment(EnvType.CLIENT)
    public void handleClient(NetworkHandler networkHandler) {
        PlayerEntity player = PlayerHelper.getPlayerFromPacketHandler(networkHandler);
        World world = player.world;

        TravelState state = TravelStateHelper.getOrCreateState(world, player);
        if(world.getBlockEntity(pos.getX(), pos.getY(), pos.getZ()) instanceof TravelStoneBlockEntity blockEntity){
            if(state.hasDestination(world, pos)){
                blockEntity.setHasDestination(true);
                return;
            }
            blockEntity.setHasDestination(false);
        }
    }

    // This will run on server
    @Environment(EnvType.SERVER)
    public void handleServer(NetworkHandler networkHandler) {
        PlayerEntity player = PlayerHelper.getPlayerFromPacketHandler(networkHandler);
        World world = player.world;

        TravelState state = TravelStateHelper.getOrCreateState(world, player);
        if(world.getBlockEntity(pos.getX(), pos.getY(), pos.getZ()) instanceof TravelStoneBlockEntity blockEntity){
            if(state.hasDestination(world, pos)){
                PacketHelper.sendTo(player, new SetPlayerDestinationPacket(pos.getX(), pos.getY(), pos.getZ(), true));
                return;
            }
            PacketHelper.sendTo(player, new SetPlayerDestinationPacket(pos.getX(), pos.getY(), pos.getZ(), false));
            blockEntity.setHasDestination(false);
        }
    }

    @Override
    public int size() {
        return Long.BYTES;
    }

    @Override
    public @NotNull PacketType<CheckPlayerDestinationPacket> getType() {
        return TYPE;
    }
}
