package me.alfie.immersiveenchanting.loot;

//? if 1.20.1 {
import com.mojang.serialization.Codec;
//?}
import com.mojang.serialization.codecs.RecordCodecBuilder;
//? if >=1.21.1 {
/*import com.mojang.serialization.MapCodec;
*///?}
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
//? if >=1.21.1 {
/*import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
*///?} else {
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
//?}

/**
 * Loot modifier that removes enchanted books from loot when disabled in config.
 */
public class RemoveEnchantedBooksModifier extends LootModifier {

    //? if >=1.21.1 {
    /*public static final MapCodec<RemoveEnchantedBooksModifier> CODEC = RecordCodecBuilder
            .mapCodec(inst ->
    *///?} else {
    public static final Codec<RemoveEnchantedBooksModifier> CODEC = RecordCodecBuilder
            .create(inst ->
    //?}
                    LootModifier.codecStart(inst).apply(inst, RemoveEnchantedBooksModifier::new));

    //? if 26.1.2 {
    /*public RemoveEnchantedBooksModifier(LootItemCondition[] conditions, int priority) {
        super(conditions, 0);
    *///?} else {
    public RemoveEnchantedBooksModifier(LootItemCondition[] conditions) {
        super(conditions);
    //?}
    }

    @Override
    //? if >=1.21.1 {
    /*public MapCodec<? extends IGlobalLootModifier> codec() {
    *///?} else {
    public Codec<? extends IGlobalLootModifier> codec() {
    //?}
        return CODEC;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        AncientBookLoot.handleEnchantedBooks(generatedLoot, context.getLevel().registryAccess());
        return generatedLoot;
    }
}
