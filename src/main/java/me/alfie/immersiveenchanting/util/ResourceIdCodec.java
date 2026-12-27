package me.alfie.immersiveenchanting.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import me.alfie.alfinolib.util.ResourceId;

public final class ResourceIdCodec {

    public static final Codec<ResourceId> CODEC = Codec.STRING.comapFlatMap(ResourceIdCodec::read, ResourceId::toString);

    private static DataResult<ResourceId> read(String text) {
        try {
            ResourceId id = ResourceId.parse(text.contains(":") ? text : "minecraft:" + text);
            id.mc(); //Throws if the id has invalid characters
            return DataResult.success(id);
        } catch (RuntimeException e) {
            return DataResult.error(() -> "Not a valid id: " + text + " " + e.getMessage());
        }
    }
}
