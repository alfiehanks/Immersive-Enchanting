package me.alfie.immersiveenchanting.datapack.mod_icons;

import me.alfie.alfinolib.datapacks.ModDatapack;
import me.alfie.alfinolib.datapacks.DatapackDefinition;
import me.alfie.alfinolib.datapacks.DatapackKey;
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;

import java.util.HashMap;
import java.util.Map;

public class ModIconsDatapack extends ModDatapack<ModIconsMap, ModIconsMap> {

    public static final DatapackKey<ModIconsMap> KEY = new DatapackKey<>(ImmersiveEnchanting.MODID, "mod_icons");
    public static final DatapackDefinition<ModIconsMap> DEFINITION = new DatapackDefinition<>(KEY, ModIconsMap.STREAM_CODEC.cast());
    private ModIconsMap DATA = new ModIconsMap(new HashMap<>());

    public ModIconsDatapack(HolderLookup.Provider registries) {
        super(ModIconsMap.CODEC, DEFINITION, registries);
    }

    @Override public ModIconsMap getData() {
        return DATA;
    }

    @Override
    protected void load(Map<ResourceId, ModIconsMap> files) {
        DATA = files.getOrDefault(KEY.id(), new ModIconsMap(new HashMap<>()));

        ImmersiveEnchanting.LOGGER.debug("Found {}", DATA);
    }
}
