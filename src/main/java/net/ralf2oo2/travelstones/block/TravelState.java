package net.ralf2oo2.travelstones.block;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.PersistentState;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.block.BlockState;
import net.modificationstation.stationapi.api.registry.DimensionRegistry;
import net.modificationstation.stationapi.api.util.Identifier;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class TravelState extends PersistentState {
    private List<TravelDestination> destinations = new ArrayList<>();
    public TravelState(String id) {
        super(id);
    }

    public void addDestination(World world, int x, int y, int z){
        addDestination(world, new BlockPos(x, y, z));
    }
    public void addDestination(World world, BlockPos blockPos){
        Optional<Identifier> dimensionId = DimensionRegistry.INSTANCE.getIdByLegacyId(world.dimension.id);
        if(dimensionId.isEmpty()){
            return;
        }
        TravelDestination toAdd = new TravelDestination(blockPos, dimensionId.get());
        if(destinations.contains(toAdd)){
            return;
        }
        destinations.add(toAdd);
        markDirty();
    }

    public List<TravelDestination> getDestinations(@Nullable World world){

        removeInvalidDestinations(world);

        if (world == null) {
            return List.copyOf(destinations);
        }

        Optional<Identifier> dimensionId =
                DimensionRegistry.INSTANCE.getIdByLegacyId(world.dimension.id);

        if (dimensionId.isEmpty()) {
            return List.of();
        }

        Identifier id = dimensionId.get();

        return destinations.stream().filter(dest -> dest.dimension().equals(id)).toList();
    }

    private void removeInvalidDestinations(@Nullable World world){
        Identifier dimension = null;
        if(world != null){
            Optional<Identifier> dimensionId = DimensionRegistry.INSTANCE.getIdByLegacyId(world.dimension.id);
            if(dimensionId.isPresent()){
                dimension = dimensionId.get();
            }
        }
        Iterator<TravelDestination> iterator = destinations.iterator();
        while (iterator.hasNext()){
            TravelDestination dest = iterator.next();
            if(dimension != null){
                if(dimension != dest.dimension()) {
                    continue;
                }
                BlockState blockState = world.getBlockState(dest.blockPos());
                if(!blockState.contains(TravelStoneBlock.IS_TOP) || blockState.get(TravelStoneBlock.IS_TOP)){
                    destinations.remove(dest);
                }
                markDirty();
            }

        }
    }

    public boolean hasDestination(World world, int x, int y, int z){
        return hasDestination(world, new BlockPos(x, y, z));
    }

    public boolean hasDestination(World world, BlockPos pos){
        Identifier dimension = null;
        if(world != null){
            Optional<Identifier> dimensionId = DimensionRegistry.INSTANCE.getIdByLegacyId(world.dimension.id);
            if(dimensionId.isPresent()){
                dimension = dimensionId.get();
            }
        }
        if(dimension == null){
            return false;
        }

        for(TravelDestination destination : destinations){
            if(destination.blockPos().equals(pos) && destination.dimension().equals(dimension)){
                return true;
            }
        }
        return  false;
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        destinations.clear();
        NbtList destinationsNbt = nbt.getList("Destinations");
        for(int i = 0; i < destinationsNbt.size(); i++){
            NbtCompound destinationNbt = (NbtCompound) destinationsNbt.get(i);
            destinations.add(TravelDestination.fromNbt(destinationNbt));
        }
    }

    @Override
    public void writeNbt(NbtCompound nbt) {
        NbtList destinationsNbt = new NbtList();
        for(TravelDestination destination : destinations){
            NbtCompound destinationNbt = new NbtCompound();
            destination.writeNbt(destinationNbt);
            destinationsNbt.add(destinationNbt);
        }
        nbt.put("Destinations", destinationsNbt);
    }
}
