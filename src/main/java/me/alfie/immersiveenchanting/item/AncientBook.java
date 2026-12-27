package me.alfie.immersiveenchanting.item;

//? if >=1.21.1 {
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
//?} else {
/*import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
*///?}
import org.jetbrains.annotations.NotNull;
//? if 1.20.1 {
/*import org.jetbrains.annotations.Nullable;
*///?}

//? if >=1.21.1 {
public class AncientBook extends Item {
//?} else {
/*import java.util.List;

public class AncientBook extends EnchantedBookItem {
*///?}

    public AncientBook(Properties properties) {
        super(properties
                .stacksTo(16)
                .rarity(Rarity.UNCOMMON));
    }

    @Override
    public boolean isFoil(@NotNull ItemStack itemStack) {
        return true;
    }

    //? if 1.20.1 {
    /*/^*Port info: 1.20.1 handles tooltips differently. Can hide tooltip parts.^/
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        //Mask enchantments
        ItemStack copy = stack.copy();
        if(copy.getOrCreateTag().contains(EnchantedBookItem.TAG_STORED_ENCHANTMENTS)) {
            copy.getTag().remove(EnchantedBookItem.TAG_STORED_ENCHANTMENTS);
        }

        super.appendHoverText(copy, level, tooltipComponents, tooltipFlag);

        if(level == null) return;
        AncientBookTooltip.addLines(stack, EnchantmentUtil.getStoredEnchantment(stack, level.registryAccess()), tooltipComponents::add);
    }
    *///?}
}
