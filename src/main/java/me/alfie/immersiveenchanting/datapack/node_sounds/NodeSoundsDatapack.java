package me.alfie.immersiveenchanting.datapack.node_sounds;

import me.alfie.alfinolib.datapacks.ModDatapack;
import me.alfie.alfinolib.datapacks.DatapackDefinition;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;

import java.util.HashMap;
import java.util.Map;

public class NodeSoundsDatapack extends ModDatapack<NodeSoundMap, NodeSoundMap> {

    public static DatapackKey<NodeSoundMap> KEY = new DatapackKey<>(ImmersiveEnchanting.MODID, "sounds");
    public static DatapackDefinition<NodeSoundMap> DEFINITION = new DatapackDefinition<>(KEY, NodeSoundMap.STREAM_CODEC.cast());

    private NodeSoundMap DATA = new NodeSoundMap(new HashMap<>());

    public NodeSoundsDatapack(HolderLookup.Provider registries) {
        super(NodeSoundMap.CODEC, DEFINITION, registries);
    }

    @Override public NodeSoundMap getData() {
        return DATA;
    }

    @Override
    protected void load(Map<ResourceId, NodeSoundMap> files) {
        DATA = files.getOrDefault(new ResourceId(ImmersiveEnchanting.MODID, "node_sounds"), new NodeSoundMap(new HashMap<>()));

        ImmersiveEnchanting.LOGGER.debug("Found {}", String.valueOf(DATA));
    }
}
