package me.alfie.immersiveenchanting.loot;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.config.ServerConfig;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
     * All enchantment holders are resolved against the active {@code registryAccess} so stored enchantments
     * always belong to the current server registry set.
     *
     * @param enchantments the list used by {@link Mode#RANDOMLY_ENCHANT_FROM_ENABLED_EXCEPT} and {@link Mode#RANDOMLY_ENCHANT_FROM_LIST}
     */
    public static void addAncientBooks(List<ItemStack> loot, RandomSource random, RegistryAccess registryAccess,
                                       String mode, List<ResourceKey<Enchantment>> enchantments, int minRolls, int maxRolls) {
        int rolls = random.nextIntBetweenInclusive(minRolls, maxRolls);
        if (rolls <= 0) return;

        List<Holder<Enchantment>> candidates;
        if (mode.equals(Mode.RANDOMLY_ENCHANT_FROM_ENABLED.getString())) {
            candidates = resolveHolders(CostRegistry.server().getAllEnabledEnchantmentHolders(), registryAccess);

        } else if (mode.equals(Mode.RANDOMLY_ENCHANT_FROM_ENABLED_EXCEPT.getString())) {
            Set<ResourceKey<Enchantment>> excluded = Set.copyOf(enchantments);
            candidates = resolveHolders(CostRegistry.server().getAllEnabledEnchantmentHolders(), registryAccess);
            candidates.removeIf(holder -> holder.unwrapKey().map(excluded::contains).orElse(false));

        } else if (mode.equals(Mode.RANDOMLY_ENCHANT_FROM_LIST.getString())) {
            candidates = resolveKeys(enchantments, registryAccess);

        } else {
            ImmersiveEnchanting.LOGGER.warn("Unknown ancient book loot modifier mode: {}", mode);
            return;
        }

        if (candidates.isEmpty()) return;

        for (int i = 0; i < rolls; i++) {
            ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK.get());
            EnchantmentUtil.setStoredEnchantment(ancientBook, candidates.get(random.nextInt(candidates.size())));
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
                    EnchantmentUtil.resolveHolder(enchantment, registryAccess).ifPresent(resolved -> {
                        ItemStack ancientBook = new ItemStack(ModItems.ANCIENT_BOOK.get());
                        EnchantmentUtil.setStoredEnchantment(ancientBook, resolved);
                        loot.add(ancientBook);
                    });
                }
            }

        } else if(ServerConfig.isEnchantedBookLootMode(ServerConfig.EnchantedBookLootMode.REMOVE)) {
            loot.removeIf(stack -> stack.is(Items.ENCHANTED_BOOK));
        }
    }

    private static List<Holder<Enchantment>> resolveHolders(List<Holder<Enchantment>> holders, RegistryAccess registryAccess) {
        List<Holder<Enchantment>> resolved = new ArrayList<>(holders.size());
        for (Holder<Enchantment> holder : holders) {
            EnchantmentUtil.resolveHolder(holder, registryAccess).ifPresent(resolved::add);
        }
        return resolved;
    }

    private static List<Holder<Enchantment>> resolveKeys(List<ResourceKey<Enchantment>> keys, RegistryAccess registryAccess) {
        List<Holder<Enchantment>> resolved = new ArrayList<>(keys.size());
        for (ResourceKey<Enchantment> key : keys) {
            EnchantmentUtil.resolveHolder(key, registryAccess).ifPresentOrElse(
                    resolved::add,
                    () -> ImmersiveEnchanting.LOGGER.warn("Skipping unknown enchantment {} in ancient book loot modifier.", ResourceId.of(key))
            );
        }
        return resolved;
    }
}
