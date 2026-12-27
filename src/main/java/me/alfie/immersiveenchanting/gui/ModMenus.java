package me.alfie.immersiveenchanting.gui;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
//? if 1.20.1 {
/*import net.minecraft.client.gui.screens.MenuScreens;
*///?}
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
//? if >=1.21.1 {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
//?} else {
/*import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
*///?}

import java.util.function.Supplier;

public class ModMenus {

    public static final DeferredRegister<MenuType<?>> REGISTER = DeferredRegister.create(Registries.MENU, ImmersiveEnchanting.MODID);
    //? if >=1.21.1 {
    public static final Supplier<MenuType<EnchantingTableMenu>> ENCHANTING_TABLE_MENU = REGISTER.register(
            "enchanting_table_menu", () -> new MenuType<>(
                    (containerId, playerInventory) ->
                            new EnchantingTableMenu(containerId, playerInventory, null, null),
                    FeatureFlags.DEFAULT_FLAGS
            )
    );
    //?} else {

    /*public static final RegistryObject<MenuType<EnchantingTableMenu>> ENCHANTING_TABLE_MENU =
            REGISTER.register("enchanting_table_menu",
                    () -> IForgeMenuType.create(EnchantingTableMenu::new));
    *///?}

    public static void register(IEventBus eventBus) {
        REGISTER.register(eventBus);
    }

    //? if >=1.21.1 {
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ENCHANTING_TABLE_MENU.get(), EnchantingTableScreen::new);
    //?} else {
    /*public static void registerScreens(FMLClientSetupEvent event) {
        event.enqueueWork(
                () -> MenuScreens.register(ModMenus.ENCHANTING_TABLE_MENU.get(), EnchantingTableScreen::new)
        );
    *///?}
    }
}
