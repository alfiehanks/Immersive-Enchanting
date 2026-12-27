package me.alfie.immersiveenchanting;

import me.alfie.alfinolib.registry.ModRegistry;
import me.alfie.alfinolib.util.TextApi;
import com.mojang.logging.LogUtils;
import me.alfie.immersiveenchanting.config.ClientConfig;
import me.alfie.immersiveenchanting.config.ServerConfig;
//? if >=1.21.1 {
/*import me.alfie.immersiveenchanting.datacomponent.ModDataComponents;
*///?}
import me.alfie.immersiveenchanting.event.ModEvents;
import me.alfie.immersiveenchanting.gui.ModMenus;
import me.alfie.immersiveenchanting.loot.ModGlobalLootModifiers;
import net.minecraft.network.chat.Component;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.moddiscovery.ModInfo;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
*///?} else {
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.moddiscovery.ModInfo;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
//?}
import org.slf4j.Logger;

@Mod(ImmersiveEnchanting.MODID)
public class ImmersiveEnchanting {
    public static final String MODID = "immersiveenchanting";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final ModRegistry REGISTRY = new ModRegistry(MODID);

    //? if >=1.21.1 {
    /*public ImmersiveEnchanting(IEventBus modEventBus, ModContainer modContainer) {
    *///?} else {
    public ImmersiveEnchanting(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

    //?}
        CommonSetup.init();
        REGISTRY.register(modEventBus);

        ModEvents.register(modEventBus);
        ModMenus.register(modEventBus);
        //? if >=1.21.1 {
        /*ModDataComponents.register(modEventBus);
        *///?}
        ModGlobalLootModifiers.register(modEventBus);

        //? if >=1.21.1 {
        /*modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.build());
        modContainer.registerConfig(ModConfig.Type.SERVER, ServerConfig.CONFIG.build());
        *///?} else {
        DistExecutor.unsafeRunWhenOn(

Dist.CLIENT,

() -> () -> ImmersiveEnchantingClient.init(modEventBus)
        );

        context.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.build());
        context.registerConfig(ModConfig.Type.SERVER, ServerConfig.CONFIG.build());
        //?}
    }

    /**
     * Returns a copy of the component styled with the galactic alphabet font.
     */
    public static Component styleWithAltFont(Component component) {
        return component.copy().withStyle(TextApi.altFont());
    }

    /**
     * Resolves a human-readable mod name from its namespace/mod ID.
     * Falls back to the raw namespace if the mod is not loaded or has no display name,
     * and capitalizes the first character of the result.
     */
    public static String getModName(String namespace) {
        ModInfo modInfo = (ModInfo) ModList.get().getModContainerById(namespace)
                .map(ModContainer::getModInfo)
                .orElse(null);

        String name = modInfo != null ? modInfo.getDisplayName() : namespace;

        if (name == null || name.isEmpty()) return name;
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
