package me.alfie.immersiveenchanting.datapack.mod_icons;

import me.alfie.alfinolib.item.ItemApi;
import com.mojang.serialization.Codec;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.ResourceIdCodec;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;

public record ModIconsMap(Map<String, ResourceId> map) {

    public static final Codec<ModIconsMap> CODEC =
            Codec.unboundedMap(Codec.STRING, ResourceIdCodec.CODEC)
                    .xmap(ModIconsMap::new, ModIconsMap::map);

    public static final StreamCodec<FriendlyByteBuf, ModIconsMap> STREAM_CODEC = new StreamCodec<FriendlyByteBuf, ModIconsMap>() {
        @Override
        public void encode(FriendlyByteBuf buf, ModIconsMap modIconsMap) {
            Map<String, ResourceId> map = modIconsMap.map();

            buf.writeVarInt(map.size());

            for (Map.Entry<String, ResourceId> entry : map.entrySet()) {
                buf.writeUtf(entry.getKey());
                buf.writeUtf(entry.getValue().toString());
            }
        }

        @Override
        public ModIconsMap decode(FriendlyByteBuf buf) {
            int size = buf.readVarInt();

            Map<String, ResourceId> map = new HashMap<>(size);

            for (int i = 0; i < size; i++) {
                String key = buf.readUtf();
                ResourceId value = ResourceId.parse(buf.readUtf());

                map.put(key, value);
            }

            return new ModIconsMap(map);
        }
    };

    /**
     * Returns the id as an item stack. If there is none defined, falls back to ancient book.
     * @param modid
     * @return
     */
    public ItemStack getAsItemStack(String modid) {
        ResourceId id = map().get(modid);
        if (id == null) return new ItemStack(ModItems.ANCIENT_BOOK.get());

        return ItemApi.getStack(id);
    }
}
