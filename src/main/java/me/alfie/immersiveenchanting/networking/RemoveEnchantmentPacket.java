package me.alfie.immersiveenchanting.networking;

import me.alfie.alfinolib.enchantment.EnchantmentApi;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.immersiveenchanting.config.ServerConfig;
import me.alfie.immersiveenchanting.gui.EnchantingTableMenu;
import me.alfie.alfinolib.networking.NetworkPacket;
import me.alfie.alfinolib.networking.PacketContext;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import me.alfie.immersiveenchanting.util.FxHelper;
import net.minecraft.core.Holder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;

/**
 * Client-to-server packet requesting removal of an enchantment position.
 *
 * <p>If allowed by server configuration, reduces the specified enchantment by one position.
 * If the resulting position reaches zero, the enchantment is fully removed from the item.</p>
 *
 * <p>No action is taken if:
 * <ul>
 *     <li>Enchantment removal is disabled in config</li>
 *     <li>The item has no matching enchantment</li>
 *     <li>The enchantment position is already zero</li>
 * </ul>
 *
 * <p>On success, the item is updated server-side and feedback effects are triggered.</p>
 */
public record RemoveEnchantmentPacket(ResourceKey<Enchantment> enchantmentKey, int level) implements NetworkPacket<RemoveEnchantmentPacket> {

    public static final String NAME = "remove_enchantment";

    public static StreamCodec<FriendlyByteBuf, RemoveEnchantmentPacket> STREAM_CODEC = new StreamCodec<FriendlyByteBuf, RemoveEnchantmentPacket>() {
        @Override
        public void encode(FriendlyByteBuf buf, RemoveEnchantmentPacket packet) {
            ModPackets.ENCHANTMENT_CODEC.encode(buf, packet.enchantmentKey);
            buf.writeInt(packet.level);
        }

        @Override
        public RemoveEnchantmentPacket decode(FriendlyByteBuf buf) {
            return new RemoveEnchantmentPacket(ModPackets.ENCHANTMENT_CODEC.decode(buf), buf.readInt());
        }
    };

    @Override
    public void exec(PacketContext context) {
        Player player = context.player();
        if (!(player.containerMenu instanceof EnchantingTableMenu menu)) return;
        if(!ServerConfig.isEnchantmentRemovalAllowed()) return;

        Holder<Enchantment> enchantmentHolder = EnchantmentUtil.toHolder(enchantmentKey,
                player.level().registryAccess());

        ItemStack stack = menu.getToolSlot().getItem();
        int currentLevel = EnchantmentUtil.getEnchantmentLevel(stack, enchantmentHolder);
        if (currentLevel <= 0) return;

        //Level 0 removes the enchantment
        EnchantmentApi.setLevel(stack, enchantmentHolder, currentLevel - 1);

        menu.getToolSlot().set(EnchantmentUtil.tryConvertVanillaBook(stack));

        FxHelper.playEnchantmentRemove(player.level(), menu.getBlockPos());
    }
}
