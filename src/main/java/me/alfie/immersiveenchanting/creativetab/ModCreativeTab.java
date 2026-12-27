package me.alfie.immersiveenchanting.creativetab;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final Supplier<CreativeModeTab> ENCHANTING_TAB =
            ImmersiveEnchanting.REGISTRY.register(Registries.CREATIVE_MODE_TAB, "enchanting", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.immersiveenchanting.enchanting"))
                    .icon(() -> new ItemStack(Items.ENCHANTING_TABLE))
                    .displayItems((parameters, output) -> addItems(parameters.holders(), output))
                    .build());

    private static void addItems(HolderLookup.Provider registries, CreativeModeTab.Output output) {
        output.accept(new ItemStack(Items.ENCHANTING_TABLE));
        output.accept(new ItemStack(Items.CHISELED_BOOKSHELF));
        output.accept(new ItemStack(ModItems.CREATIVE_BOOKSHELF_ITEM.get()));
        output.accept(new ItemStack(Items.LAPIS_LAZULI));

        for(Holder<Enchantment> enchantmentHolder : EnchantmentUtil.getAllEnchantmentsInRegistry(registries)) {
            ItemStack stack = new ItemStack(ModItems.ANCIENT_BOOK.get());
            EnchantmentUtil.setStoredEnchantment(stack, enchantmentHolder);
            output.accept(stack);
        }

        output.accept(new ItemStack(ModItems.ARCANE_MEMORIES_MUSIC_DISC.get()));
        output.accept(new ItemStack(ModItems.BIBLIOCLASM_MUSIC_DISC.get()));
    }

    /** Loads this class, so the field above is added to the registry. */
    public static void init() {
    }
}
