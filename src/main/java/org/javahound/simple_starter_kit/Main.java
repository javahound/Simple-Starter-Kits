package org.javahound.simple_starter_kit;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import org.javahound.simple_starter_kit.client.ModConfigScreen;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

import java.util.function.Supplier;

@Mod(Main.MODID)
public class Main {
    public static final String MODID = "simple_starter_kit";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MODID);

    public static final Supplier<AttachmentType<Boolean>> FIRST_JOIN = ATTACHMENT_TYPES.register(
            "first_join",
            () -> AttachmentType.builder(() -> Boolean.TRUE)
                    .serialize(Codec.BOOL)
                    .copyOnDeath()
                    .build()
    );


    public Main(IEventBus modEventBus, ModContainer modContainer, Dist dist) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        ATTACHMENT_TYPES.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        if (dist.isClient()) {
            modContainer.registerExtensionPoint(
                    IConfigScreenFactory.class,
                    ModConfigScreen::new
            );
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info(MODID + " initialized");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @SubscribeEvent
    public void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        player.getData(Main.FIRST_JOIN);

        LOGGER.atDebug().log("first_join is set to '" + player.getData(Main.FIRST_JOIN) + "'");

        if (player.getData(FIRST_JOIN)) {
            GiveItems.addItems(player);
        }
        else LOGGER.atDebug().log("first_join is already '" + player.getData(Main.FIRST_JOIN) + "'");

    }
}
