package me.alfie.immersiveenchanting.compat.ench_desc;
//? if >=26.1 {

/*import net.darkhax.enchdesc.common.impl.Config;
import net.darkhax.enchdesc.common.impl.EnchantmentDescriptionsMod;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

/^*
 * Enchantment Descriptions' config, which the mod exposes on this version.
 ^/
public final class EnchDescConfig {

    private static Config config() {
        return EnchantmentDescriptionsMod.config;
    }

    public static boolean enabled() {
        return config().enabled;
    }

    public static boolean onlyOnBooks() {
        return config().only_on_books;
    }

    public static boolean onlyInEnchantingTable() {
        return config().only_in_enchanting_table;
    }

    public static Style style() {
        return config().style;
    }

    /^* @return the hint shown in place of the description until the keybind is held ^/
    public static Component activateText() {
        return config().activate_text;
    }

    public static boolean isKeybindConditionMet() {
        return EnchantmentDescriptionsMod.isKeybindConditionMet();
    }
}
*///?} elif 1.21.1 {

/*import me.alfie.immersiveenchanting.compat.ench_desc.mixin.EnchdescModAccessor;
import net.darkhax.enchdesc.common.impl.Config;
import net.darkhax.enchdesc.common.impl.EnchdescMod;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

/^*
 * Enchantment Descriptions' config. Its instance isn't exposed, so it's read through {@link EnchdescModAccessor}.
 ^/
public final class EnchDescConfig {

    private static Config config() {
        return ((EnchdescModAccessor) (Object) EnchdescMod.getInstance()).getConfig();
    }

    public static boolean enabled() {
        return config().enabled;
    }

    public static boolean onlyOnBooks() {
        return config().only_on_books;
    }

    public static boolean onlyInEnchantingTable() {
        return config().only_in_enchanting_table;
    }

    public static Style style() {
        return config().style;
    }

    /^* @return the hint shown in place of the description until the keybind is held ^/
    public static Component activateText() {
        return config().activate_text;
    }

    public static boolean isKeybindConditionMet() {
        return EnchdescMod.getInstance().isKeybindConditionMet();
    }
}
*///?} elif 1.20.1 {

import net.darkhax.enchdesc.ConfigSchema;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraftforge.fml.loading.FMLPaths;

/**
 * Enchantment Descriptions' config. The mod doesn't keep its instance anywhere, so the file is read again here.
 */
public final class EnchDescConfig {

    private static ConfigSchema config;

    private static ConfigSchema config() {
        if(config == null) config = ConfigSchema.load(FMLPaths.CONFIGDIR.get().resolve("enchdesc.json").toFile());
        return config;
    }

    public static boolean enabled() {
        return config().enableMod;
    }

    public static boolean onlyOnBooks() {
        return config().onlyDisplayOnBooks;
    }

    public static boolean onlyInEnchantingTable() {
        return config().onlyDisplayInEnchantingTable;
    }

    public static Style style() {
        return config().style;
    }

    /** @return the hint shown in place of the description until the keybind is held, as the mod shows it */
    public static Component activateText() {
        return Component.translatable("enchdesc.activate.message").withStyle(ChatFormatting.DARK_GRAY);
    }

    /** The mod uses shift as its keybind on this version */
    public static boolean isKeybindConditionMet() {
        return !config().requireKeybindPress || Screen.hasShiftDown();
    }
}
//?}
