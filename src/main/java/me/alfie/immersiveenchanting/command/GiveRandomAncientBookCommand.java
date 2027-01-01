package me.alfie.immersiveenchanting.command;

import com.mojang.brigadier.CommandDispatcher;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Collection;
import java.util.Optional;

public enum GiveRandomAncientBookCommand implements ModCommand {
    COMMAND;

    @Override
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                ModCommands.simpleEntityArgumentCommand(
                        "giveRandomAncientBook",
                        2,
                        EntityArgument.players(),
                        context -> {
                            Collection<ServerPlayer> players = EntityArgument.getPlayers(context, "target");
                            for(ServerPlayer player : players) {
                                if(CostRegistry.server().getAllEnabledEnchantmentHolders().isEmpty()) break;

                                Optional<Holder<Enchantment>> resolved = EnchantmentUtil.resolveHolder(
                                        CostRegistry.server().getRandomEnchantment(context.getSource().getLevel().getRandom()),
                                        context.getSource().getLevel().registryAccess());
                                if(resolved.isEmpty()) continue;

                                ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK.get(), 1);
                                EnchantmentUtil.setStoredEnchantment(ancientBook, resolved.get());
                                player.getInventory().add(ancientBook);
                            }

                            context.getSource().sendSuccess(
                                    () -> Component.translatable("immersiveenchanting.command.give_random_ancient_book"), false);

                            return 1;
                        }
                )
        );
    }
}
