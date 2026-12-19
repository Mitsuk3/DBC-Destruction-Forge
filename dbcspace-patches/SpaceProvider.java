package dbcspace;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.client.IRenderHandler;

public class SpaceProvider extends WorldProvider {
    @Override
    protected void registerWorldChunkManager() {
        worldChunkMgr = new WorldChunkManagerHell(BiomeGenBase.sky, 0.0F);
    }

    @Override
    public String getDimensionName() {
        return "Space";
    }

    @Override
    public IChunkProvider createChunkGenerator() {
        return new EmptyChunkProvider(worldObj);
    }

    @Override public boolean isSurfaceWorld() { return false; }
    @Override public boolean canRespawnHere() { return false; }
    @Override public int getRespawnDimension(EntityPlayerMP p) { return 0; }
    @Override public float calculateCelestialAngle(long t, float pt) { return 0.5F; }
    @Override public float[] calcSunriseSunsetColors(float a, float b) { return null; }
    @Override public int getAverageGroundLevel() { return 128; }
    @Override public boolean getWorldHasVoidParticles() { return false; }

    @Override
    @SideOnly(Side.CLIENT)
    public Vec3 getFogColor(float a, float b) {
        return Vec3.createVectorHelper(0, 0, 0);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public Vec3 getSkyColor(Entity e, float pt) {
        return Vec3.createVectorHelper(0, 0, 0);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IRenderHandler getSkyRenderer() {
        return SpaceSky.INSTANCE;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IRenderHandler getCloudRenderer() {
        return SpaceSky.EMPTY;
    }
}
