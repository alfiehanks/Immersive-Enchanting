package me.alfie.immersiveenchanting.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
//? if >=1.21.1 {
/*import com.mojang.serialization.MapCodec;
*///?}
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
//? if >=1.21.1 {
/*import net.minecraft.core.Holder;
*///?} else {
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.item.enchantment.Enchantment;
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
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

public class InjectAncientBookLootModifier extends LootModifier {

    //? if >=1.21.1 {
    /*public static final MapCodec<InjectAncientBookLootModifier> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
    *///?} else {
    public static final Codec<InjectAncientBookLootModifier> CODEC =
            RecordCodecBuilder.create(instance ->
    //?}
                    LootModifier.codecStart(instance).and(
                            instance.group(
                                    //? if >=1.21.1 {
                                    /*Codec.STRING.fieldOf("mode")
                                            .forGetter(e -> e.mode),
                                    *///?} else {
                                    Codec.STRING.fieldOf("mode").forGetter(e -> e.mode),
                                    //?}

                                    //? if >=1.21.1 {
                                    /*Enchantment.CODEC
                                            .listOf()
                                    *///?} else {
                                    ResourceKey.codec(Registries.ENCHANTMENT).listOf()
                                    //?}
                                            .optionalFieldOf("enchantments")
                                            .forGetter(e -> Optional.ofNullable(e.enchantments)),

                                    Codec.INT.fieldOf("min_rolls")
                                            .forGetter(e -> e.minRolls),

                                    Codec.INT.fieldOf("max_rolls").
                                            forGetter(e -> e.maxRolls)
                            )
                    ).apply(instance, InjectAncientBookLootModifier::new)
            );

    //? if >=1.21.1 {
    /*@Override public MapCodec<? extends IGlobalLootModifier> codec() {
    *///?} else {
    @Override public Codec<? extends IGlobalLootModifier> codec() {
    //?}
        return CODEC;
    }

    private final String mode;
    //? if >=1.21.1 {
    /*private final List<Holder<Enchantment>> enchantments;
    *///?} else {
    private final List<ResourceKey<Enchantment>> enchantments;
    //?}
    private final int minRolls;
    private final int maxRolls;

    protected InjectAncientBookLootModifier(LootItemCondition[] conditionsIn,
                                            //? if 26.1.2 {
                                            /*int priority,
                                            *///?}
                                            String mode,
                                            //? if >=1.21.1 {
                                            /*Optional<List<Holder<Enchantment>>> enchantments,
                                            int minRolls,
                                            *///?} else {
                                            Optional<List<ResourceKey<Enchantment>>> enchantments,                                            int minRolls,
                                            //?}
                                            int maxRolls) {
        //? if 26.1.2 {
        /*super(conditionsIn, 0);
        *///?} else {
        super(conditionsIn);
        //?}
        this.mode = mode;
        this.enchantments = enchantments.orElse(List.of());
        this.minRolls = minRolls;
        this.maxRolls = maxRolls;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(@NotNull ObjectArrayList<ItemStack> generatedLoot, @NotNull LootContext context) {
        //? if >=1.21.1 {
        /*AncientBookLoot.addAncientBooks(generatedLoot, context.getRandom(), mode, enchantments, minRolls, maxRolls);
        *///?} else {
        AncientBookLoot.addAncientBooks(generatedLoot, context.getRandom(), mode, EnchantmentUtil.toHolders(enchantments, context.getLevel().registryAccess()), minRolls, maxRolls);
        //?}
        return generatedLoot;
    }

}
