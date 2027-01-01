package me.alfie.immersiveenchanting.util;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.item.AncientBook;
//? if >=1.21.1 {
import me.alfie.immersiveenchanting.datacomponent.ModDataComponents;
import me.alfie.immersiveenchanting.datacomponent.ReplicatedDataComponent;
//?} else {
/*import net.minecraft.nbt.CompoundTag;
*///?}
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;

public final class EnchantmentUtil {

    //? if <1.21.1 {
    /*private static final String REPLICATED_NBT_TAG = "replicated";
    *///?}

    public static Holder<Enchantment> toHolder(ResourceId id, RegistryAccess access) {
        return access.lookupOrThrow(Registries.ENCHANTMENT)
                .get(ResourceKey.create(Registries.ENCHANTMENT, id.mc()))
                .orElseThrow();
    }

    public static Holder<Enchantment> toHolder(ResourceKey<Enchantment> enchantmentKey, RegistryAccess access) {
        return toHolder(ResourceId.of(enchantmentKey), access);
    }

    public static Optional<Holder<Enchantment>> resolveHolder(ResourceKey<Enchantment> enchantmentKey, RegistryAccess access) {
        return access.lookupOrThrow(Registries.ENCHANTMENT)
                .get(enchantmentKey)
                .<Holder<Enchantment>>map(holder -> holder);
    }

    public static Optional<Holder<Enchantment>> resolveHolder(Holder<Enchantment> enchantmentHolder, RegistryAccess access) {
        return enchantmentHolder.unwrapKey()
                .flatMap(key -> resolveHolder(key, access));
    }

    public static ResourceId toId(Holder<Enchantment> enchantmentHolder) {
        return ResourceId.of(enchantmentHolder.unwrapKey().orElseThrow());
    }

    public static List<ResourceKey<Enchantment>> toResourceKeys(List<Holder<Enchantment>> enchantmentHolders) {
        List<ResourceKey<Enchantment>> result = new ArrayList<>(enchantmentHolders.size());
        for(Holder<Enchantment> enchantmentHolder : enchantmentHolders) {
            result.add(enchantmentHolder.unwrapKey().orElseThrow());
        }
        return result;
    }

    public static List<Holder<Enchantment>> toHolders(List<ResourceKey<Enchantment>> enchantmentKeys, RegistryAccess registryAccess) {
        List<Holder<Enchantment>> result = new ArrayList<>(enchantmentKeys.size());
        for(ResourceKey<Enchantment> enchantmentKey : enchantmentKeys) {
            result.add(toHolder(enchantmentKey, registryAccess));
        }
        return result;
    }

    public static void setStoredEnchantment(ItemStack ancientBook, Holder<Enchantment> enchantmentHolder) {
        EnchantmentApi.setStoredEnchantment(ancientBook, enchantmentHolder, 1);
    }

    public static @Nullable Holder<Enchantment> getStoredEnchantment(ItemStack ancientBook, RegistryAccess registryAccess) {
        //? if <1.21.1 {
        /*if(!(ancientBook.getItem() instanceof AncientBook)) return null;
        *///?}
        return EnchantmentApi.getStoredEnchantment(ancientBook);
    }

    /**
     * Universal enchantment level accessor for stored_enchantments and enchantments.
     */
    public static int getEnchantmentLevel(ItemStack stack, Holder<Enchantment> enchantmentHolder) {
        return EnchantmentApi.getLevel(stack, enchantmentHolder);
    }

    public static void setReplicated(ItemStack ancientBook) {
        //? if >=1.21.1 {
        ancientBook.set(ModDataComponents.REPLICATED, new ReplicatedDataComponent(true));
        //?} else {
        /*ancientBook.getOrCreateTag().putBoolean(REPLICATED_NBT_TAG, true);
        *///?}
    }

    public static boolean isReplicated(ItemStack ancientBook) {
        //? if >=1.21.1 {
        ReplicatedDataComponent replicated = ancientBook.get(ModDataComponents.REPLICATED);
        return replicated != null && replicated.isReplicated();
        //?} else {
        /*CompoundTag tag = ancientBook.getTag();
        return tag != null && tag.getBoolean(REPLICATED_NBT_TAG);
        *///?}
    }

    public static List<Holder<Enchantment>> getAllEnchantmentsInRegistry(HolderLookup.Provider lookup) {
        return lookup.lookupOrThrow(Registries.ENCHANTMENT).listElements().map(holder -> (Holder<Enchantment>) holder).toList();
    }

    public static ItemStack tryConvertVanillaBook(ItemStack book) {
        boolean hasEnchantments = EnchantmentApi.hasEnchantments(book);

        if(book.is(Items.ENCHANTED_BOOK) && !hasEnchantments) {
            return new ItemStack(Items.BOOK);
        } else if(book.is(Items.BOOK) && hasEnchantments) {
            ItemStack enchantedBook = new ItemStack(Items.ENCHANTED_BOOK);
            EnchantmentApi.copyEnchantments(book, enchantedBook);
            return enchantedBook;
        }

        return book;
    }
}
