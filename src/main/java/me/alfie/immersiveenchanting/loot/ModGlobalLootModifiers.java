package me.alfie.immersiveenchanting.loot;

//? if >=1.21.1 {
/*import com.mojang.serialization.MapCodec;
*///?} else {
import com.mojang.serialization.Codec;
//?}
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
//? if >=1.21.1 {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;
*///?} else {
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
//?}

public class ModGlobalLootModifiers {
    //? if >=1.21.1 {
    /*public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ImmersiveEnchanting.MODID);
    *///?} else {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_REGISTER =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
                    ImmersiveEnchanting.MODID);
    //?}

    //? if >=1.21.1 {
    /*public static final Supplier<MapCodec<InjectAncientBookLootModifier>> ANCIENT_BOOK_LOOT_MODIFIER =
            GLOBAL_LOOT_MODIFIERS.register("ancient_book_loot_modifier", () -> InjectAncientBookLootModifier.CODEC);
    *///?} else {
    public static final RegistryObject<Codec<InjectAncientBookLootModifier>> ANCIENT_BOOK_LOOT_MODIFIER
            = GLOBAL_LOOT_MODIFIER_REGISTER.register("ancient_book_loot_modifier", () -> InjectAncientBookLootModifier.CODEC);
    //?}

    //? if >=1.21.1 {
    /*public static final Supplier<MapCodec<RemoveEnchantedBooksModifier>> REMOVE_ENCHANTED_BOOKS_MODIFIER =
            GLOBAL_LOOT_MODIFIERS.register("remove_enchanted_books", () -> RemoveEnchantedBooksModifier.CODEC);
    *///?} else {
    public static final RegistryObject<Codec<RemoveEnchantedBooksModifier>> REMOVE_ENCHANTED_BOOKS_MODIFIER =
            GLOBAL_LOOT_MODIFIER_REGISTER.register("remove_enchanted_books", () -> RemoveEnchantedBooksModifier.CODEC);
    //?}

    public static void register(IEventBus eventBus) {
        //? if >=1.21.1 {
        /*GLOBAL_LOOT_MODIFIERS.register(eventBus);
        *///?} else {
        GLOBAL_LOOT_MODIFIER_REGISTER.register(eventBus);
        //?}
    }
}
