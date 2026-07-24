package net.rocketstrong.waterframescctcompat;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.slf4j.Logger;

import dan200.computercraft.api.peripheral.PeripheralCapability;
import me.srrapero720.waterframes.common.block.entity.DisplayTile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.rocketstrong.waterframescctcompat.blocks.peripherals.DisplayTilePeripheral;

@Mod(Watermediacccompat.MODID)
public class Watermediacccompat {

    public static final String MODID = "waterframescctcompat";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Watermediacccompat(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerCapabilities);

        NeoForge.EVENT_BUS.register(this);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        String[] tileNames = new String[]{"frame", "projector", "tv", "big_tv", "tv_box"};
        for (String name : tileNames) {
            ResourceLocation loc = ResourceLocation.fromNamespaceAndPath("waterframes", name);
            if (BuiltInRegistries.BLOCK_ENTITY_TYPE.containsKey(loc)) {
                BlockEntityType<?> type = BuiltInRegistries.BLOCK_ENTITY_TYPE.get(loc);
                event.registerBlockEntity(PeripheralCapability.get(), type, (be, side) -> {
                    if (be instanceof DisplayTile) {
                        return new DisplayTilePeripheral(be.getBlockPos(), be.getLevel());
                    }
                    return null;
                });
            }
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
    }
}
