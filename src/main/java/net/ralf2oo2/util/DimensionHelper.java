package net.ralf2oo2.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.registry.DimensionRegistry;
import net.modificationstation.stationapi.api.util.Identifier;

import javax.annotation.Nullable;
import java.util.OptionalInt;

public class DimensionHelper {
    @Environment(EnvType.SERVER)
    @Nullable
    public static World getWorld(Identifier dimensionId){
        MinecraftServer minecraft = MinecraftServer.class.cast(FabricLoader.getInstance().getGameInstance());
        OptionalInt optional = DimensionRegistry.INSTANCE.getLegacyId(dimensionId);
        if(optional.isEmpty()){
            return null;
        }
        return minecraft.getWorld(optional.getAsInt());
    }
}
