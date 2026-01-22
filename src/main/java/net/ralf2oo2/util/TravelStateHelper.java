package net.ralf2oo2.util;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.ralf2oo2.travelstones.block.TravelState;

public class TravelStateHelper {
    public static TravelState getOrCreateState(World world, PlayerEntity player){
        TravelState state = (TravelState) world.getOrCreateState(TravelState.class, getStateId(player));
        if(state == null){
            state = new TravelState(getStateId(player));
            world.setState(getStateId(player), state);
        }
        return state;
    }

    private static String getStateId(PlayerEntity player){
        return "travelstones_" + player.name;
    }
}
