package net.rocketstrong.waterframescctcompat.blocks.peripherals;

import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IComputerAccess;
import dan200.computercraft.api.peripheral.IPeripheral;
import me.srrapero720.waterframes.WaterFrames;
import me.srrapero720.waterframes.common.block.entity.DisplayTile;
import me.srrapero720.waterframes.common.network.DisplayNetwork;
import me.srrapero720.waterframes.common.network.packets.TimePacket;
import me.srrapero720.waterframes.common.network.packets.VolumePacket;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.URI;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class DisplayTilePeripheral implements IPeripheral {

    private final Set<IComputerAccess> computers = Collections.newSetFromMap(new ConcurrentHashMap());
    private final BlockPos blockPos;
    private final Level level;
    private final DisplayTile Tile;

    public DisplayTilePeripheral(@NotNull BlockPos blockPos, Level level) {
        this.blockPos = blockPos;
        this.level = level;
        this.Tile = (DisplayTile) level.getBlockEntity(blockPos);
    }

    @Override
    public String getType() {
        return "MediaDisplay";
    }

    @Override
    public Set<String> getAdditionalTypes() {
        return IPeripheral.super.getAdditionalTypes();
    }

    @Override
    public void attach(IComputerAccess computer) {
        this.computers.add(computer);
    }

    @Override
    public void detach(IComputerAccess computer) {
        this.computers.remove(computer);
    }

    @Nullable
    @Override
    public Object getTarget() {
        return IPeripheral.super.getTarget();
    }

    @Override
    public boolean equals(@Nullable IPeripheral iPeripheral) {
        return this == iPeripheral;
    }

    @LuaFunction
    public final String getUrl() {
        return Tile.data.hasUri() ? Tile.data.getUri().toString() : "";
    }

    @LuaFunction
    public final int getTick() {
        return Tile.data.tick;
    }

    @LuaFunction
    public final int getMaxTick() {
        return Tile.data.tickMax;
    }

    @LuaFunction
    public final float getVolume() {
        return Tile.data.volume;
    }

    @LuaFunction
    public final boolean getPaused() {
        return Tile.data.paused;
    }

    @LuaFunction
    public final int getTransparency() {
        return Tile.data.alpha;
    }

    @LuaFunction(mainThread = true)
    public final void setTick(int tick) {
        DisplayNetwork.sendClient(new TimePacket(Tile.getBlockPos(), Math.max(0, Math.min(Tile.data.tickMax, tick)), Tile.data.tickMax, true), Tile);
    }

    @LuaFunction(mainThread = true)
    public final void setVolume(int volume) {
        DisplayNetwork.sendClient(new VolumePacket(Tile.getBlockPos(), Tile.data.volume, true), Tile);
    }

    @LuaFunction(mainThread = true)
    public final boolean setUrl(String url) {

        URI uri = WaterFrames.createURI(url);

        if (uri != null) {
            Tile.data.uri = uri;
            Tile.setDirty();
            return true;
        } else {
            return false;
        }
    }

    @LuaFunction(mainThread = true)
    public final void play() {
        Tile.setPause(false, false);
    }

    @LuaFunction(mainThread = true)
    public final void pause() {
        Tile.setPause(false, true);
    }

    @LuaFunction(mainThread = true)
    public final void stop() {
        Tile.setStop(false);
    }

    @LuaFunction(mainThread = true)
    public final void loop(boolean enabled) {
        Tile.loop(false, enabled);
    }

    @LuaFunction(mainThread = true)
    public final void setTransparency(int alpha) {
        Tile.data.alpha = Math.max(0, Math.min(255, alpha));
        Tile.setDirty();
    }

    @LuaFunction
    public final float getWidth() {
        return Tile.data.getWidth();
    }

    @LuaFunction(mainThread = true)
    public final void setWidth(float width) {
        Tile.data.setWidth(width);
        Tile.setDirty();
    }

    @LuaFunction
    public final float getHeight() {
        return Tile.data.getHeight();
    }

    @LuaFunction(mainThread = true)
    public final void setHeight(float height) {
        Tile.data.setHeight(height);
        Tile.setDirty();
    }

    @LuaFunction
    public final float getRotation() {
        return Tile.data.rotation;
    }

    @LuaFunction(mainThread = true)
    public final void setRotation(float rotation) {
        Tile.data.rotation = rotation;
        Tile.setDirty();
    }

    @LuaFunction
    public final boolean isFlippedX() {
        return Tile.data.flipX;
    }

    @LuaFunction
    public final boolean isFlippedY() {
        return Tile.data.flipY;
    }

    @LuaFunction(mainThread = true)
    public final void setFlip(boolean x, boolean y) {
        Tile.data.flipX = x;
        Tile.data.flipY = y;
        Tile.setDirty();
    }

    @LuaFunction
    public final int getBrightness() {
        return Tile.data.brightness;
    }

    @LuaFunction(mainThread = true)
    public final void setBrightness(int brightness) {
        Tile.data.brightness = Math.max(0, Math.min(255, brightness));
        Tile.setDirty();
    }

    @LuaFunction
    public final boolean isLit() {
        return Tile.data.lit;
    }

    @LuaFunction(mainThread = true)
    public final void setLit(boolean lit) {
        Tile.data.lit = lit;
        Tile.setDirty();
    }

    @LuaFunction
    public final int getRenderDistance() {
        return Tile.data.renderDistance;
    }

    @LuaFunction(mainThread = true)
    public final void setRenderDistance(int distance) {
        Tile.data.renderDistance = distance;
        Tile.setDirty();
    }

    @LuaFunction
    public final boolean getRenderBothSides() {
        return Tile.data.renderBothSides;
    }

    @LuaFunction(mainThread = true)
    public final void setRenderBothSides(boolean bothSides) {
        Tile.data.renderBothSides = bothSides;
        Tile.setDirty();
    }

    @LuaFunction
    public final boolean isMuted() {
        return Tile.data.muted;
    }

    @LuaFunction(mainThread = true)
    public final void setMuted(boolean muted) {
        Tile.setMute(false, muted);
    }

    @LuaFunction
    public final int getVolumeMinDistance() {
        return Tile.data.minVolumeDistance;
    }

    @LuaFunction
    public final int getVolumeMaxDistance() {
        return Tile.data.maxVolumeDistance;
    }

    @LuaFunction(mainThread = true)
    public final void setVolumeRange(int min, int max) {
        Tile.data.minVolumeDistance = min;
        Tile.data.maxVolumeDistance = max;
        Tile.setDirty();
    }

    @LuaFunction(mainThread = true)
    public final void next() {
        Tile.nextUri(false);
    }

    @LuaFunction(mainThread = true)
    public final void previous() {
        Tile.prevUri(false);
    }

    @LuaFunction
    public final java.util.Map<Integer, String> getPlaylist() {
        java.util.Map<Integer, String> map = new java.util.HashMap<>();
        for (int i = 0; i < Tile.data.uris.size(); i++) {
            map.put(i + 1, Tile.data.uris.get(i).toString());
        }
        return map;
    }

    @LuaFunction(mainThread = true)
    public final boolean addUrl(String url) {
        URI uri = WaterFrames.createURI(url);
        if (uri != null) {
            Tile.data.uris.add(uri);
            Tile.setDirty();
            return true;
        }
        return false;
    }

    @LuaFunction(mainThread = true)
    public final void clearPlaylist() {
        Tile.data.uris.clear();
        Tile.setDirty();
    }

    @LuaFunction
    public final float getProjectionDistance() {
        return Tile.data.projectionDistance;
    }

    @LuaFunction(mainThread = true)
    public final void setProjectionDistance(float distance) {
        Tile.data.setProjectionDistance(distance);
        Tile.setDirty();
    }

}
