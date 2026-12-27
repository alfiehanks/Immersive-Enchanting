package me.alfie.immersiveenchanting.structure;

import me.alfie.alfinolib.structure.StructureApi;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;

public class ModStructureProcessors {

    /** Registers the structure processors. Must run before the registry is added to the game. */
    public static void init() {
        StructureApi.registerProcessor(ImmersiveEnchanting.REGISTRY, "fill_chiseled_bookshelf", FillChiseledBookshelfProcessor.CODEC);
    }
}
