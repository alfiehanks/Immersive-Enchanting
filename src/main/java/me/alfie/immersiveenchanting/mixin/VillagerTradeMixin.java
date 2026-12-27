package me.alfie.immersiveenchanting.mixin;

//? if <26.1 {
import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//?}
import me.alfie.immersiveenchanting.config.ServerConfig;
//? if <26.1 {
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.VillagerTrades;
//?}
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
//? if >=26.1 {
/*import net.minecraft.world.item.trading.VillagerTrade;
*///?} else {
import net.minecraft.world.item.trading.MerchantOffers;
//?}
import net.minecraft.world.level.storage.loot.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//? if <26.1 {
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?}
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=26.1 {
/*@Mixin(VillagerTrade.class)
*///?} else {
import java.util.ArrayList;

@Mixin(AbstractVillager.class)
//?}
public class VillagerTradeMixin {

    //? if >=26.1 {
    /*@ModifyVariable(
            method = "getOffer",
            at = @At("STORE"),
            name = "result")
    private ItemStack immersiveenchanting$removeEnchantedBookTrades(ItemStack result) {
    *///?} else {
    @WrapOperation(
            method = "addOffersFromItemListings",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/trading/MerchantOffers;add(Ljava/lang/Object;)Z"
            )
    )
    private boolean immersiveenchanting$removeEnchantedBookTrades(MerchantOffers offers, Object offerObj, Operation<Boolean> original) {
        MerchantOffer offer = (MerchantOffer) offerObj;
    //?}

        //? if >=26.1 {
        /*if (result.is(Items.ENCHANTED_BOOK) && ServerConfig.areEnchantedBookTradesDisabled()) {
            return ItemStack.EMPTY;
        *///?} else {
        if (ServerConfig.areEnchantedBookTradesDisabled() && offer.getResult().is(Items.ENCHANTED_BOOK)) {
            return false;
        //?}
        }

        //? if >=26.1 {
        /*return result;
        *///?} else {
        return original.call(offers, offerObj);
        //?}
    }
}
