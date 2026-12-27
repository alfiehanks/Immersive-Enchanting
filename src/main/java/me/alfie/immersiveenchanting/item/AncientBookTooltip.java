package me.alfie.immersiveenchanting.item;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.immersiveenchanting.compat.CompatHooks;
import me.alfie.immersiveenchanting.config.ClientConfig;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;
import javax.annotation.Nullable;

public final class AncientBookTooltip {

    /**
     * Adds the enchantment, the mod it comes from (if enabled in the client config) and the replication status.
     *
     * @param enchantment the stored enchantment, or null if the book has none
     */
    public static void addLines(ItemStack ancientBook, @Nullable Holder<Enchantment> enchantment, Consumer<Component> lines) {
        if(enchantment != null) {
            lines.accept(Component.translatable("item.immersiveenchanting.ancient_book.desc.enchantment")
                    .append(" ")
                    .append(EnchantmentApi.getName(enchantment))
                    .withStyle(ChatFormatting.GOLD));

            if(ClientConfig.isShowAddedByTooltipEnabled()) {
                String modName = ImmersiveEnchanting.getModName(EnchantmentUtil.toId(enchantment).namespace());
                lines.accept(Component.translatable("item.immersiveenchanting.ancient_book.desc.enchantment_added_by", modName)
                        .withStyle(ChatFormatting.BLUE));
            }

            CompatHooks.EnchantmentDescriptions.addEnchantmentDescription(
                    enchantment, EnchantmentUtil.getEnchantmentLevel(ancientBook, enchantment), lines);
        }

        if(EnchantmentUtil.isReplicated(ancientBook)) {
            lines.accept(Component.translatable("item.immersiveenchanting.ancient_book.desc.replicated")
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
