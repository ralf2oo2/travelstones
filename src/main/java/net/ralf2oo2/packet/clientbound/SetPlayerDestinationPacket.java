package net.ralf2oo2.packet.clientbound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.NetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.entity.player.PlayerHelper;
import net.modificationstation.stationapi.api.network.packet.ManagedPacket;
import net.modificationstation.stationapi.api.network.packet.PacketType;
import net.modificationstation.stationapi.api.util.SideUtil;
import net.modificationstation.stationapi.api.util.math.StationBlockPos;
import net.ralf2oo2.travelstones.block.entity.TravelStoneBlockEntity;
import org.jetbrains.annotations.NotNull;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class SetPlayerDestinationPacket extends Packet implements ManagedPacket<SetPlayerDestinationPacket> {
    public static final PacketType<SetPlayerDestinationPacket> TYPE = PacketType.builder(true, false, SetPlayerDestinationPacket::new).build();

    public BlockPos pos;
    public boolean hasDestination;

    public SetPlayerDestinationPacket(){}

    public SetPlayerDestinationPacket(int x, int y, int z, boolean hasDestination){
        this.pos = new BlockPos(x, y, z);
        this.hasDestination = hasDestination;
    }

    @Override
    public void read(DataInputStream stream) {
        try {
            pos = StationBlockPos.fromLong(stream.readLong());
            hasDestination = stream.readBoolean();
        } catch (IOException e){

        }
    }

    @Override
    public void write(DataOutputStream stream) {
        try {
            stream.writeLong(pos.asLong());
            stream.writeBoolean(hasDestination);
        } catch (IOException e){

        }
    }

    @Override
    public void apply(NetworkHandler networkHandler) {
        SideUtil.run(() -> handleClient(networkHandler), () -> {});
    }

    // This will run on client
    @Environment(EnvType.CLIENT)
    public void handleClient(NetworkHandler networkHandler) {
        PlayerEntity player = PlayerHelper.getPlayerFromPacketHandler(networkHandler);
        World world = player.world;

        if(world.getBlockEntity(pos.getX(), pos.getY(), pos.getZ()) instanceof TravelStoneBlockEntity blockEntity){
            blockEntity.setHasDestination(hasDestination);
        }
    }

    @Override
    public int size() {
        return Long.BYTES + Byte.BYTES;
    }

    @Override
    public @NotNull PacketType<SetPlayerDestinationPacket> getType() {
        return TYPE;
    }
}
