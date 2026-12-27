package me.alfie.immersiveenchanting;

import me.alfie.immersiveenchanting.client.EnchantingTableItemRenderer;
// Ponder isn't used on 26.1, see EnchantingTablePonder
//? if <26.1 {
import me.alfie.immersiveenchanting.compat.ponder.EnchantingTablePonder;
import net.createmod.ponder.foundation.PonderIndex;
//?}
import net.minecraft.world.level.block.entity.BlockEntityType;
//? if >=1.21.1 {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
*///?} else {
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLLoader;
//?}

//? if >=1.21.1 {
/*@Mod(value = ImmersiveEnchanting.MODID, dist = Dist.CLIENT)
*///?} else {
@OnlyIn(Dist.CLIENT)
//?}
public class ImmersiveEnchantingClient {

    //? if >=26.1 {
    /*public ImmersiveEnchantingClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    *///?} elif 1.21.1 {
    /*public ImmersiveEnchantingClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        PonderIndex.addPlugin(new EnchantingTablePonder());
    *///?} else {
    protected static void init(IEventBus modEventBus) {
        modEventBus.addListener(ImmersiveEnchantingClient::registerBlockEntityRenderers);
        PonderIndex.addPlugin(new EnchantingTablePonder());
    //?}
    }

    public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(BlockEntityType.ENCHANTING_TABLE, EnchantingTableItemRenderer::new);
    }
}
