package me.alfie.immersiveenchanting.config;

import me.alfie.alfinolib.config.ConfigBuilder;
import org.joml.Vector3i;

import java.util.function.Supplier;

public class ServerConfig {

    public enum EnchantedBookLootMode {
        REPLACE,
        REMOVE
    }

    public static final ConfigBuilder CONFIG = new ConfigBuilder();

    private static final Supplier<Boolean> DISABLE_ANCIENT_BOOK_REQUIREMENT;
    private static final Supplier<Integer> BOOKSHELF_SEARCH_X;
    private static final Supplier<Integer> BOOKSHELF_SEARCH_Y;
    private static final Supplier<Integer> BOOKSHELF_SEARCH_Z;
    private static final Supplier<Boolean> ALLOW_ENCHANTMENT_REMOVAL;
    private static final Supplier<Boolean> OBFUSCATE_LOCKED_ENCHANTMENTS;
    private static final Supplier<Boolean> DISABLE_ENCHANTED_BOOK_TRADES;
    private static final Supplier<EnchantedBookLootMode> ENCHANTED_BOOK_LOOT_MODE;

    static {
        CONFIG.push("bookshelves");
        BOOKSHELF_SEARCH_X = CONFIG.defineInRange("bookshelfSearchX", 2, 2, 8,
                "immersiveenchanting.config.bookshelf_search_x",
                "The number of blocks in the X-position that the enchanting table can detect chiseled bookshelves. Each 'row' can hold up to 96 books. If you have many enchantments, you may need to increase this value to provide more space.");
        BOOKSHELF_SEARCH_Y = CONFIG.defineInRange("bookshelfSearchY", 3, 1, 8,
                "immersiveenchanting.config.bookshelf_search_y",
                "The number of blocks in the Y-position that the enchanting table can detect chiseled bookshelves. Each 'row' can hold up to 96 books. If you have many enchantments, you may need to increase this value to provide more space.");
        BOOKSHELF_SEARCH_Z = CONFIG.defineInRange("bookshelfSearchZ", 2, 2, 8,
                "immersiveenchanting.config.bookshelf_search_z",
                "The number of blocks in the Z-position that the enchanting table can detect chiseled bookshelves. Each 'row' can hold up to 96 books. If you have many enchantments, you may need to increase this value to provide more space.");
        CONFIG.pop();

        CONFIG.push("enchantingtable");
        ALLOW_ENCHANTMENT_REMOVAL = CONFIG.define("allowEnchantmentRemoval", true,
                "immersiveenchanting.config.allow_enchantment_removal",
                "Allow enchantments to be removed in the enchanting table.");

        OBFUSCATE_LOCKED_ENCHANTMENTS = CONFIG.define("obfuscateLockedEnchantments", true,
                "immersiveenchanting.config.obfuscate_locked_enchantments",
                "If enabled, enchantments that have not been found will be obfuscated in the enchanting table.");

        DISABLE_ANCIENT_BOOK_REQUIREMENT = CONFIG.define("disableAncientBookRequirement", false,
                "immersiveenchanting.config.disable_ancient_book_requirement",
                "If enabled, Ancient Books are no longer required to unlock enchantments at the enchanting table. Enchantments still cost experience and materials as usual.");
        CONFIG.pop();

        CONFIG.push("enchantedbooks");
        ENCHANTED_BOOK_LOOT_MODE = CONFIG.defineEnum("enchantedBookLootMode", EnchantedBookLootMode.REPLACE,
                "immersiveenchanting.config.enchanted_book_loot_mode",
                "Choose whether enchanted books should be removed completely or replaced with ancient books. Ancient books still spawn as normal.");

        DISABLE_ENCHANTED_BOOK_TRADES = CONFIG.define("disableEnchantedBookTrades", true,
                "immersiveenchanting.config.disable_enchanted_book_trades",
                "If enabled, vanilla enchanted books will not appear in villager trades.");
    }

    public static boolean areAncientBooksRequired() {
        return !DISABLE_ANCIENT_BOOK_REQUIREMENT.get();
    }

    public static Vector3i getBookshelfSearchRadius() {
        return new Vector3i(BOOKSHELF_SEARCH_X.get(),
                BOOKSHELF_SEARCH_Y.get(),
                BOOKSHELF_SEARCH_Z.get());
    }

    public static boolean isEnchantmentRemovalAllowed() {
        return ALLOW_ENCHANTMENT_REMOVAL.get();
    }

    public static boolean isEnchantedBookLootMode(EnchantedBookLootMode mode) {
        return ENCHANTED_BOOK_LOOT_MODE.get() == mode;
    }

    public static boolean areEnchantedBookTradesDisabled() {
        return DISABLE_ENCHANTED_BOOK_TRADES.get();
    }

    public static boolean isObfuscateLockedEnchantments() {
        return OBFUSCATE_LOCKED_ENCHANTMENTS.get();
    }
}
