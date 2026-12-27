package me.alfie.immersiveenchanting.networking;

import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.networking.NetworkRegisterEvent;
import me.alfie.alfinolib.networking.Networking;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModPackets {

    public static final StreamCodec<FriendlyByteBuf, ResourceKey<Enchantment>> ENCHANTMENT_CODEC = new StreamCodec<FriendlyByteBuf, ResourceKey<Enchantment>>() {
        @Override
        public void encode(FriendlyByteBuf buf, ResourceKey<Enchantment> enchantment) {
            buf.writeResourceKey(enchantment);
        }

        @Override
        public ResourceKey<Enchantment> decode(FriendlyByteBuf buf) {
            return buf.readResourceKey(Registries.ENCHANTMENT);
        }
    };

    private static ResourceId id(String name) {
        return new ResourceId(ImmersiveEnchanting.MODID, name);
    }

    public static void register(NetworkRegisterEvent event) {
        event.register(Networking.Side.CLIENT, id(AvailableEnchantmentsPacket.NAME), AvailableEnchantmentsPacket.class, AvailableEnchantmentsPacket.STREAM_CODEC);
        event.register(Networking.Side.SERVER, id(EnchantPacket.NAME), EnchantPacket.class, EnchantPacket.STREAM_CODEC);
        event.register(Networking.Side.SERVER, id(RemoveEnchantmentPacket.NAME), RemoveEnchantmentPacket.class, RemoveEnchantmentPacket.STREAM_CODEC);
        event.register(Networking.Side.SERVER, id(ReplicatePacket.NAME), ReplicatePacket.class, ReplicatePacket.STREAM_CODEC);
        event.register(Networking.Side.SERVER, id(TransmutePacket.NAME), TransmutePacket.class, TransmutePacket.STREAM_CODEC);
        event.register(Networking.Side.SERVER, id(UpdateToolSlotPacket.NAME), UpdateToolSlotPacket.class, UpdateToolSlotPacket.STREAM_CODEC);
    }
}
