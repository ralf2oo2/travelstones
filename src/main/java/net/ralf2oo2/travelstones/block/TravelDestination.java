package net.ralf2oo2.travelstones.block;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.math.StationBlockPos;

import java.util.Objects;

public record TravelDestination(BlockPos blockPos, Identifier dimension) {

    public TravelDestination(long blockPos, Identifier dimension){
        this(StationBlockPos.fromLong(blockPos), dimension);
    }

    public NbtCompound writeNbt(NbtCompound nbt){
        nbt.putLong("BlockPos", blockPos.asLong());
        nbt.putString("Dimension", dimension.toString());
        return nbt;
    }

    public static TravelDestination fromNbt(NbtCompound nbt){
        long blockPos = nbt.getLong("BlockPos");
        Identifier dimension = Identifier.tryParse(nbt.getString("Dimension"));
        return new TravelDestination(blockPos, dimension);
    }
}
