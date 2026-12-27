package me.alfie.immersiveenchanting.item;

import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import me.alfie.immersiveenchanting.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Supplier;

public class ModItems {

    public static final Supplier<Item> ANCIENT_BOOK =
            ImmersiveEnchanting.REGISTRY.item("ancient_book", AncientBook::new);

    public static final Supplier<Item> BIBLIOCLASM_MUSIC_DISC =
            ImmersiveEnchanting.REGISTRY.item("music_disc_biblioclasm", BiblioclasmDisc::new);

    public static final Supplier<Item> ARCANE_MEMORIES_MUSIC_DISC =
            ImmersiveEnchanting.REGISTRY.item("music_disc_arcane_memories", ArcaneMemoriesDisc::new);

    public static final Supplier<BlockItem> CREATIVE_BOOKSHELF_ITEM =
            ImmersiveEnchanting.REGISTRY.blockItem("creative_bookshelf", ModBlocks.CREATIVE_BOOKSHELF_BLOCK,
                    properties -> properties.rarity(Rarity.EPIC));

    /** Loads this class, so the fields above are added to the registry. */
    public static void init() {
    }
}
