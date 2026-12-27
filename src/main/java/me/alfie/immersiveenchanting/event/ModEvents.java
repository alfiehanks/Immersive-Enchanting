package me.alfie.immersiveenchanting.event;

import me.alfie.alfinolib.event.EventApi;
import me.alfie.immersiveenchanting.api.ApiPostEvents;
import me.alfie.immersiveenchanting.api.description.TooltipDescriptionExtensions;
import me.alfie.immersiveenchanting.command.ModCommands;
//? if >=1.21.1 {
/*import me.alfie.immersiveenchanting.compat.CompatHooks;
*///?}
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostDatapack;
import me.alfie.immersiveenchanting.datapack.node_sounds.NodeSoundsDatapack;
//? if 1.20.1 {
import me.alfie.immersiveenchanting.gui.EnchantingTableMenu;
//?}
import me.alfie.immersiveenchanting.gui.ModMenus;
//? if >=1.21.1 {
/*import me.alfie.immersiveenchanting.ImmersiveEnchantingClient;
*///?}
import me.alfie.immersiveenchanting.networking.ModPackets;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
*///?} else {
import me.alfie.immersiveenchanting.util.BookshelfChecker;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.Level;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.NetworkHooks;
//?}

public class ModEvents {

    /**
     * Wires up all event listeners for the mod.
     * Registers the following on the NeoForge bus:
     * <ul>
     *   <li>Datapack reload listeners ({@link CostDatapack}, {@link NodeSoundsDatapack})</li>
     *   <li>Server lifecycle handlers (start, finished, reload, stop)</li>
     *   <li>Enchantment holder resolution on tag updates (client + server)</li>
     *   <li>Command registration ({@link ModCommands})</li>
     * </ul>
     * Registers the following on the mod event bus:
     * <ul>
     *   <li>Screen and packet registration ({@link me.alfie.immersiveenchanting.gui.ModMenus}, {@link me.alfie.immersiveenchanting.networking.ModPackets})</li>
     *   <li>Internal tooltip description extensions</li>
     *   <li>Creative tab population</li>
     * </ul>
     */
    public static void register(IEventBus modEventBus) {
        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(CostDatapack::resolveClientRegistry);
        NeoForge.EVENT_BUS.addListener(CostDatapack::resolveServerRegistry);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(CostDatapack::resolveClientRegistry);
        MinecraftForge.EVENT_BUS.addListener(CostDatapack::resolveServerRegistry);
        //?}

        EventApi.onBlockBreak((level, pos, state, player) -> EnchantingTableBreakHandler.onBlockBreak(level, pos));

        //? if >=1.21.1 {
        /*NeoForge.EVENT_BUS.addListener(ModEvents::registerCommands);

        modEventBus.addListener(ImmersiveEnchantingClient::registerBlockEntityRenderers);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(ModEvents::registerCommands);
        MinecraftForge.EVENT_BUS.addListener(ModEvents::onRightClickEnchantmentTable);
        //?}

        modEventBus.addListener(ModMenus::registerScreens);
        modEventBus.addListener(ModPackets::register);

        registerPostEvents(modEventBus);
        registerInternalApiEvents(modEventBus);
        //? if >=1.21.1 {
        /*CompatHooks.registerEvents(modEventBus);
        *///?}
    }

    private static void registerPostEvents(IEventBus modEventBus) {
        modEventBus.addListener(ApiPostEvents::postRegisterTooltipDescriptionsEvent);
    }

    private static void registerInternalApiEvents(IEventBus modEventBus) {
        modEventBus.addListener(TooltipDescriptionExtensions::registerInternalTooltipDescriptions);
    }

    //? if 1.20.1 {
    private static void onRightClickEnchantmentTable(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        Player player = event.getEntity();
        if(level.isClientSide) return;
        if(!(player instanceof ServerPlayer serverPlayer)) return;

        if (level.getBlockState(pos).getBlock() == Blocks.ENCHANTING_TABLE) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);

            NetworkHooks.openScreen(serverPlayer,
                    new SimpleMenuProvider(
                            (containerId, playerInventory, playerEntity) -> new EnchantingTableMenu(containerId, playerInventory, playerEntity.level(), pos),
                            Component.literal("Enchanting Table")
                    ),
                    buf -> buf.writeBlockPos(pos)
            );

            BookshelfChecker.checkBookshelves(pos, level, serverPlayer);
        }
    }

    //?}
    private static void registerCommands(RegisterCommandsEvent event) {
        ModCommands.register(event.getDispatcher());
    }
}
