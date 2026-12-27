package me.alfie.immersiveenchanting.datacomponent;
//? if >=1.21.1 {

/*import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ReplicatedDataComponent(boolean isReplicated) {

    static final Codec<ReplicatedDataComponent> CODEC =
            Codec.BOOL.xmap(
                    ReplicatedDataComponent::new,
                    ReplicatedDataComponent::isReplicated
            );

    static final StreamCodec<ByteBuf, ReplicatedDataComponent> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, ReplicatedDataComponent::isReplicated,
            ReplicatedDataComponent::new
    );
}
*///?}
