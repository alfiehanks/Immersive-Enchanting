package me.alfie.immersiveenchanting.compat;

//? if 1.21.1 {
/*import me.alfie.immersiveenchanting.compat.ench_desc.EnchDescCompat;
import net.darkhax.enchdesc.common.impl.EnchdescMod;
import net.enchant_limiter.api.LimitHelper;
*///?}
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
*///?}

import java.util.function.Consumer;

/** This version has no mod compat yet, so these do nothing. */
public final class CompatHooks {
    //? if >=26.1 {

    /*public static void registerEvents(IEventBus modEventBus) {
    }
    *///?} elif 1.21.1 {

    /*public static void registerEvents(IEventBus modEventBus) {
        ModCompat.registerCompatEvents(modEventBus);
    }
    *///?}

    public static final class EnchantmentDescriptions {
        /**
         * Adds an enchantment description to a tooltip
         */
        public static void addEnchantmentDescription(Holder<Enchantment> enchantmentHolder, int level, Consumer<Component> consumer) {
            //? if 1.21.1 {
            /*if(ModCompat.isModLoaded(ModCompat.Mods.ENCHANTMENT_DESCRIPTIONS)) {
                if(EnchDescCompat.config().only_in_enchanting_table) return;

                if(!EnchdescMod.getInstance().isKeybindConditionMet()) {
                    consumer.accept(EnchDescCompat.config().activate_text);
                } else {
                    consumer.accept(EnchDescCompat.getDescription(enchantmentHolder, level)
                            .withStyle(EnchDescCompat.config().style));
                }
            }
            *///?}
        }
    }

    public static final class EnchantLimiter {
        public static boolean canApplyEnchantment(ItemStack itemStack, Holder<Enchantment> enchantmentHolder) {
            //? if 1.20.1 || 26.1 || 26.1.2 {
            return true;
            //?} else {
            /*if(!ModCompat.isModLoaded(ModCompat.Mods.ENCHANTMENT_DESCRIPTIONS)) return true;

            int limit = LimitHelper.getLimitCount(itemStack);
            boolean isAtLimit = itemStack.getTagEnchantments().keySet().size() >= limit;
            //can apply if not at limit or item already has this enchantment
            return !isAtLimit || itemStack.getTagEnchantments().keySet().contains(enchantmentHolder);
            *///?}
        }
    }
}
