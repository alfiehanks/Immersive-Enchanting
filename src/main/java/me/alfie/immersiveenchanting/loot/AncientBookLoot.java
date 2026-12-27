package me.alfie.immersiveenchanting.loot;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.immersiveenchanting.config.ServerConfig;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/** What the global loot modifiers do. The modifiers themselves are in each loader's folder. */
public final class AncientBookLoot {

    public enum Mode {
        RANDOMLY_ENCHANT_FROM_ENABLED("random_enchantment_from_enabled"),
        RANDOMLY_ENCHANT_FROM_ENABLED_EXCEPT("random_enchantment_from_enabled_except"),
        RANDOMLY_ENCHANT_FROM_LIST("random_enchantment_from_list");

        private final String string;

        Mode(String string) {
            this.string = string;
        }

        public String getString() {
            return this.string;
        }
    }

    /**
     * Adds between minRolls and maxRolls ancient books to the loot.
     *
     * @param enchantments the list used by {@link Mode#RANDOMLY_ENCHANT_FROM_ENABLED_EXCEPT} and {@link Mode#RANDOMLY_ENCHANT_FROM_LIST}
     */
    public static void addAncientBooks(List<ItemStack> loot, RandomSource random, String mode,
                                       List<Holder<Enchantment>> enchantments, int minRolls, int maxRolls) {
        int rolls = random.nextIntBetweenInclusive(minRolls, maxRolls);

        for (int i = 0; i < rolls; i++) {
            ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK.get());

            if(mode.equals(Mode.RANDOMLY_ENCHANT_FROM_ENABLED.getString())) {
                EnchantmentUtil.setStoredEnchantment(ancientBook, CostRegistry.server().getRandomEnchantment(random));

            } else if(mode.equals(Mode.RANDOMLY_ENCHANT_FROM_ENABLED_EXCEPT.getString())) {
                List<Holder<Enchantment>> applicableEnchantments = CostRegistry.server().getAllEnabledEnchantmentHolders();
                applicableEnchantments.removeAll(enchantments);
                EnchantmentUtil.setStoredEnchantment(ancientBook,
                        applicableEnchantments.get(random.nextInt(applicableEnchantments.size())));

            } else if(mode.equals(Mode.RANDOMLY_ENCHANT_FROM_LIST.getString())) {
                EnchantmentUtil.setStoredEnchantment(ancientBook, enchantments.get(random.nextInt(enchantments.size())));
            }

            loot.add(ancientBook);
        }
    }

    /** Replaces or removes the enchanted books in the loot, depending on the server config. */
    public static void handleEnchantedBooks(List<ItemStack> loot, RegistryAccess registryAccess) {
        if(ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REPLACE)) {
            for(ItemStack stack : List.copyOf(loot)) {
                if(!stack.is(Items.ENCHANTED_BOOK)) continue;

                loot.remove(stack);
                for(Holder<Enchantment> enchantment : EnchantmentApi.getEnchantments(stack)) {
                    ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK.get());
                    EnchantmentUtil.setStoredEnchantment(ancientBook, enchantment);
                    loot.add(ancientBook);
                }
            }

        } else if(ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REMOVE)) {
            loot.removeIf(stack -> stack.is(Items.ENCHANTED_BOOK));
        }
    }
}
