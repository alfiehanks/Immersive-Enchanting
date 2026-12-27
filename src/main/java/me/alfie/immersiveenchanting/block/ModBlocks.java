package me.alfie.immersiveenchanting.block;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class ModBlocks {

    public static final Supplier<Block> CREATIVE_BOOKSHELF_BLOCK =
            ImmersiveEnchanting.REGISTRY.block("creative_bookshelf", CreativeBookshelfBlock::new);

    /** Loads this class, so the fields above are added to the registry. */
    public static void init() {
    }
}
