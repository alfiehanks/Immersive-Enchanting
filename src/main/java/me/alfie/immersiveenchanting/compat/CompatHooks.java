package me.alfie.immersiveenchanting.compat;

//? if <26.1 {
import me.alfie.immersiveenchanting.compat.ench_desc.EnchDescCompat;
import me.alfie.immersiveenchanting.compat.ench_desc.EnchDescConfig;
//?}
//? if 1.21.1 {
/*import net.enchant_limiter.api.LimitHelper;
*///?}
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
*///?} else {
import net.minecraftforge.eventbus.api.IEventBus;
//?}

import java.util.function.Consumer;

/**
 * Calls into the compat code for other mods, only when they are loaded.
 * 26.1 and up have no mod compat yet, so these do nothing there.
 */
public final class CompatHooks {

    public static void registerEvents(IEventBus modEventBus) {
        //? if <26.1 {
        if(ModCompat.isModLoaded(ModCompat.Mods.ENCHANTMENT_DESCRIPTIONS)) modEventBus.addListener(EnchDescCompat::registerTooltipExtensions);
        //?}
    }

    public static final class EnchantmentDescriptions {
        /**
         * Adds an enchantment description to a tooltip
         */
        public static void addEnchantmentDescription(Holder<Enchantment> enchantmentHolder, int level, Consumer<Component> consumer) {
            //? if <26.1 {
            if(!ModCompat.isModLoaded(ModCompat.Mods.ENCHANTMENT_DESCRIPTIONS)) return;
            if(!EnchDescConfig.enabled() || EnchDescConfig.onlyInEnchantingTable()) return;

            if(!EnchDescConfig.isKeybindConditionMet()) {
                consumer.accept(EnchDescConfig.activateText());
            } else {
                consumer.accept(EnchDescCompat.getDescription(enchantmentHolder, level)
                        .withStyle(EnchDescConfig.style()));
            }
            //?}
        }
    }

    public static final class EnchantLimiter {
        public static boolean canApplyEnchantment(ItemStack itemStack, Holder<Enchantment> enchantmentHolder) {
            //? if 1.21.1 {
            /*if(!ModCompat.isModLoaded(ModCompat.Mods.ENCHANT_LIMITER)) return true;

            int limit = LimitHelper.getLimitCount(itemStack);
            boolean isAtLimit = itemStack.getTagEnchantments().keySet().size() >= limit;
            //can apply if not at limit or item already has this enchantment
            return !isAtLimit || itemStack.getTagEnchantments().keySet().contains(enchantmentHolder);
            *///?} else {
            return true;
            //?}
        }
    }
}
