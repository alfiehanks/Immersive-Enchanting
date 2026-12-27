package me.alfie.immersiveenchanting.datapack.node_sounds;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.alfie.alfinolib.datapacks.client.ClientDatapackManager;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.util.ResourceIdCodec;
import net.minecraft.network.FriendlyByteBuf;

import java.util.HashMap;
import java.util.Map;

public record NodeSoundMap(Map<ResourceId, NodeSound> enchantments) {

    public static NodeSoundMap client() {
        return ClientDatapackManager.get(NodeSoundsDatapack.KEY);
    }

    public static final Codec<NodeSoundMap> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(ResourceIdCodec.CODEC, NodeSound.CODEC).fieldOf("enchantments").forGetter(NodeSoundMap::enchantments)
    ).apply(instance, NodeSoundMap::new));

    public static final StreamCodec<FriendlyByteBuf, NodeSoundMap> STREAM_CODEC = new StreamCodec<FriendlyByteBuf, NodeSoundMap>() {
        @Override
        public void encode(FriendlyByteBuf buf, NodeSoundMap nodeSoundMap) {
            buf.writeInt(nodeSoundMap.enchantments.size());

            for (var entry : nodeSoundMap.enchantments.entrySet()) {
                buf.writeUtf(entry.getKey().toString());
                NodeSound.STREAM_CODEC.encode(buf, entry.getValue());
            }
        }

        @Override
        public NodeSoundMap decode(FriendlyByteBuf buf) {
            int size = buf.readInt();
            Map<ResourceId, NodeSound> map = new HashMap<>();

            for (int i = 0; i < size; i++) {
                ResourceId id = ResourceId.parse(buf.readUtf());
                NodeSound sound = NodeSound.STREAM_CODEC.decode(buf);
                map.put(id, sound);
            }

            return new NodeSoundMap(map);
        }
    };

    public boolean containsKey(ResourceId id) {
        return enchantments().containsKey(id);
    }

    public NodeSound get(ResourceId id) {
        return enchantments.get(id);
    }
}
