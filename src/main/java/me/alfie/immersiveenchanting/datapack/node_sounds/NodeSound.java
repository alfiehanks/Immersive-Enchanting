package me.alfie.immersiveenchanting.datapack.node_sounds;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.alfie.alfinolib.networking.codec.StreamCodec;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.util.ResourceIdCodec;
import net.minecraft.network.FriendlyByteBuf;

public record NodeSound(ResourceId sound, float volume, float pitch) {

    public static final Codec<NodeSound> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    ResourceIdCodec.CODEC.fieldOf("sound").forGetter(NodeSound::sound),
                    Codec.FLOAT.fieldOf("volume").forGetter(NodeSound::volume),
                    Codec.FLOAT.fieldOf("pitch").forGetter(NodeSound::pitch)
            ).apply(instance, NodeSound::new));

    public static final StreamCodec<FriendlyByteBuf, NodeSound> STREAM_CODEC =
            StreamCodec.of(NodeSound::encode, NodeSound::decode);

    private static void encode(FriendlyByteBuf buf, NodeSound sound) {
        buf.writeUtf(sound.sound().toString());
        buf.writeFloat(sound.volume());
        buf.writeFloat(sound.pitch());
    }

    private static NodeSound decode(FriendlyByteBuf buf) {
        return new NodeSound(
                ResourceId.parse(buf.readUtf()),
                buf.readFloat(),
                buf.readFloat()
        );
    }
}
