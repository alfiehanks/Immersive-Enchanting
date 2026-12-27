package me.alfie.immersiveenchanting.networking;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.immersiveenchanting.compat.CompatHooks;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.gui.EnchantingTableMenu;
import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.PacketContext;
import me.alfie.immersiveenchanting.util.CostHelper;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import me.alfie.immersiveenchanting.util.FxHelper;
import net.minecraft.core.Holder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;

/**
 * Client-to-server packet requesting an enchantment to be applied.
 *
 * <p>Validates the request against server-side rules before applying:
 * <ul>
 *     <li>Enchantment compatibility</li>
 *     <li>Level progression rules</li>
 *     <li>Bookshelf availability</li>
 *     <li>Cost and fuel requirements</li>
 * </ul>
 *
 * <p>If valid, the enchantment is applied to the item and resources are consumed.
 * On success, visual and audio feedback is triggered on the client.</p>
 */
public record EnchantPacket(ResourceKey<Enchantment> enchantmentKey, int level) implements NetworkPacket<EnchantPacket> {

    public static final String NAME = "enchant_item";

    public static StreamCodec<FriendlyByteBuf, EnchantPacket> STREAM_CODEC = new StreamCodec<FriendlyByteBuf, EnchantPacket>() {
        @Override
        public void encode(FriendlyByteBuf buf, EnchantPacket packet) {
            ModPackets.ENCHANTMENT_CODEC.encode(buf, packet.enchantmentKey);
            buf.writeInt(packet.level);
        }

        @Override
        public EnchantPacket decode(FriendlyByteBuf buf) {
            return new EnchantPacket(ModPackets.ENCHANTMENT_CODEC.decode(buf), buf.readInt());
        }
    };

    @Override
    public void exec(PacketContext context) {
        Player player = context.player();
        if(!(player.containerMenu instanceof EnchantingTableMenu menu)) return;

        Holder<Enchantment> enchantmentHolder = EnchantmentUtil.toHolder(enchantmentKey,
                player.level().registryAccess());

        ItemStack stack = menu.getToolSlot().getItem();

        if(!CompatHooks.EnchantLimiter.canApplyEnchantment(stack, enchantmentHolder)) return;

        if(CostHelper.canEnchant(menu, enchantmentHolder, level, player)) {
            EnchantmentApi.setLevel(stack, enchantmentHolder, level);
            menu.getToolSlot().setChanged();

            boolean isHighestTier = level == CostRegistry.server()
                    .get(enchantmentHolder)
                    .levelCosts()
                    .maxLevel();

            menu.getToolSlot().set(EnchantmentUtil.tryConvertVanillaBook(stack));

            FxHelper.playEnchantSuccess(player, menu.getBlockPos(), isHighestTier);
        }
    }
}
