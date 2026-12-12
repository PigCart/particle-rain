//? if forge {
/*package pigcart.particlerain.loaders.forge;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import pigcart.particlerain.ParticleLoader;
import pigcart.particlerain.ParticleRain;
import pigcart.particlerain.config.ConfigManager;

@Mod(ParticleRain.MOD_ID)
public class ForgeEntrypoint {

    public static void onTick(TickEvent.ClientTickEvent event) {
        ParticleRain.onTick(Minecraft.getInstance());
    }

    public static void onRegisterCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(ParticleRain.getCommands());
    }

    public static void onRegisterClientReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(new SimplePreparableReloadListener<>() {
            @Override
            protected Object prepare(ResourceManager resourceManager, ProfilerFiller profilerFiller) {
                ParticleLoader.onResourceManagerReload(resourceManager); //yeah whatever
                return null;
            }

            @Override
            protected void apply(Object o, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
            }
        });
    }

    @SuppressWarnings("removal")
    public ForgeEntrypoint() {
        if (FMLEnvironment.dist.isDedicatedServer()) return;

        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        MinecraftForge.EVENT_BUS.addListener(ForgeEntrypoint::onTick);
        MinecraftForge.EVENT_BUS.addListener(ForgeEntrypoint::onRegisterCommands);
        //MinecraftForge.EVENT_BUS.addListener(ForgeEntrypoint::onRegisterReloadListeners);
        eventBus.addListener(ForgeEntrypoint::onRegisterClientReloadListeners);
        ModLoadingContext.get().registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (client, parent) -> ConfigManager.screenPlease(parent)
                )
        );
        ParticleRain.onInitializeClient();
    }
}
*///?}