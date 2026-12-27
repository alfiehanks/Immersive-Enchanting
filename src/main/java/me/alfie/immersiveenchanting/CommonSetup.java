package me.alfie.immersiveenchanting;

import me.alfie.alfinolib.datapacks.DatapackRegistry;
import me.alfie.immersiveenchanting.block.ModBlocks;
import me.alfie.immersiveenchanting.creativetab.ModCreativeTab;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostDatapack;
import me.alfie.immersiveenchanting.datapack.mod_icons.ModIconsDatapack;
import me.alfie.immersiveenchanting.datapack.node_sounds.NodeSoundsDatapack;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.sound.ModSounds;
import me.alfie.immersiveenchanting.structure.ModStructureProcessors;

/** Setup that is the same on every loader. Called by the main class. */
public final class CommonSetup {

    /** Must run before ImmersiveEnchanting.REGISTRY.init, because that registers what is defined here. */
    public static void init() {
        ModBlocks.init();
        ModItems.init();
        ModSounds.init();
        ModCreativeTab.init();
        ModStructureProcessors.init();

        DatapackRegistry.register(CostDatapack.DEFINITION, CostDatapack::new);
        DatapackRegistry.register(NodeSoundsDatapack.DEFINITION, NodeSoundsDatapack::new);
        DatapackRegistry.register(ModIconsDatapack.DEFINITION, ModIconsDatapack::new);
    }
}
