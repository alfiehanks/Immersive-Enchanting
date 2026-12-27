package me.alfie.immersiveenchanting.api;

import me.alfie.immersiveenchanting.api.description.RegisterDescriptionLayoutEvent;
import me.alfie.immersiveenchanting.api.description.TooltipDescriptionExtensions;
//? if >=1.21.1 {
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.ModLoader;
//?} else {
/*import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
*///?}

public class ApiPostEvents {
    public static void postRegisterTooltipDescriptionsEvent(FMLLoadCompleteEvent event) {
        //? if >=1.21.1 {
        ModLoader.postEvent(new RegisterDescriptionLayoutEvent(TooltipDescriptionExtensions::register));
        //?} else {
        /*ModLoader.get().postEvent(new RegisterDescriptionLayoutEvent(TooltipDescriptionExtensions::register));
        *///?}
    }
}
