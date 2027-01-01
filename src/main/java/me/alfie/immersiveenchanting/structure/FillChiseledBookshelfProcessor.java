package me.alfie.immersiveenchanting.structure;

import me.alfie.alfinolib.structure.ModStructureProcessor;
import me.alfie.alfinolib.util.NbtApi;
import me.alfie.alfinolib.item.ItemApi;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mojang.serialization.MapCodec;
import me.alfie.immersiveenchanting.datapack.enchantment_cost.CostRegistry;
import me.alfie.immersiveenchanting.item.ModItems;
import me.alfie.immersiveenchanting.util.EnchantmentUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChiseledBookShelfBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Structure processor that fills chiseled bookshelves with loot-defined items.
 *
 * <p>Each bookshelf slot is rolled independently using a weighted loot table.
 * Supports enchanted ancient book generation.
 */
public class FillChiseledBookshelfProcessor extends ModStructureProcessor {

    public static final MapCodec<FillChiseledBookshelfProcessor> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    ChiseledBookshelfLootEntry.CODEC.listOf().fieldOf("items").forGetter(e -> e.simpleLootTable)
            ).apply(instance, FillChiseledBookshelfProcessor::new));

    private final List<ChiseledBookshelfLootEntry> simpleLootTable;

    public FillChiseledBookshelfProcessor(List<ChiseledBookshelfLootEntry> simpleLootTable) {
        this.simpleLootTable = simpleLootTable;
    }

    @Override protected MapCodec<? extends StructureProcessor> processorCodec() {return CODEC;}

    /**
     * Post-processes structure generation by filling chiseled bookshelves with loot.
     *
     * <p>Each bookshelf block has its 6 slots independently rolled using the loot table.
     * Existing structure data is preserved and extended with generated items.</p>
     *
     * @param level world access during structure generation
     * @param position origin position of the structure
     * @param referencePos reference offset position
     * @param originalBlockInfoList original unmodified structure blocks
     * @param processedBlockInfoList blocks after initial structure processing
     * @param settings structure placement settings
     * @return modified block list with filled bookshelves
     */
    @Override
    public @NotNull List<StructureTemplate.StructureBlockInfo> finalizeProcessing(@NotNull ServerLevelAccessor level,
                                                                                  @NotNull BlockPos position,
                                                                                  @NotNull BlockPos referencePos,
                                                                                  @NotNull List<StructureTemplate.StructureBlockInfo> originalBlockInfoList,
                                                                                  @NotNull List<StructureTemplate.StructureBlockInfo> processedBlockInfoList,
                                                                                  @NotNull StructurePlaceSettings settings) {
        List<StructureTemplate.StructureBlockInfo> processedBlocks = new ArrayList<>();
        for(StructureTemplate.StructureBlockInfo block : processedBlockInfoList) {

            if(block.state().is(Blocks.CHISELED_BOOKSHELF)) {
                final int slots = 6;
                for (int slot = 0; slot < slots; slot++) {
                    ItemStack stack = rollLootForSlot(level.getRandom(), level.registryAccess());
                    block = setBookshelfItem(slot, stack, block, level.registryAccess());
                }
            }

            processedBlocks.add(block);
        }

        return super.finalizeProcessing(level, position, referencePos, originalBlockInfoList, processedBlocks, settings);
    }

    /**
     * Inserts an item into a specific slot of a chiseled bookshelf structure block.
     *
     * <p>Updates both the block entity NBT data and the visual slot occupancy state.</p>
     *
     * @param slot bookshelf slot index (0–5)
     * @param stack item to insert (empty = clears slot)
     * @param block structure block being modified
     * @param registryAccess registry access for encoding item data
     * @return updated structure block info
     */
    private StructureTemplate.StructureBlockInfo setBookshelfItem(int slot, ItemStack stack,
                                  StructureTemplate.StructureBlockInfo block, RegistryAccess registryAccess) {
        CompoundTag blockTag = block.nbt() != null ? block.nbt().copy() : new CompoundTag();

        final String itemTag = "Items";
        final String slotTag = "Slot";

        ListTag blockItemsTag = NbtApi.getCompoundList(blockTag, itemTag);

        if(!stack.isEmpty()) {
            CompoundTag stackTag = ItemApi.save(stack, registryAccess);
            stackTag.putByte(slotTag, (byte) slot);

            blockItemsTag.add(stackTag);
            blockTag.put(itemTag, blockItemsTag);
        }

        BlockState state = block.state();
        state = state.setValue(ChiseledBookShelfBlock.SLOT_OCCUPIED_PROPERTIES.get(slot), !stack.isEmpty());

        return new StructureTemplate.StructureBlockInfo(block.pos(), state, blockTag);
    }

    /**
     * Rolls a random item for a bookshelf slot based on the loot table.
     *
     * <p>Each entry is selected randomly, then tested against its per-slot chance.
     * Ancient books may receive a randomly assigned enchantment.</p>
     *
     * @param random random source for loot generation
     * @return generated item stack, or empty if roll fails
     */
    private ItemStack rollLootForSlot(RandomSource random, RegistryAccess registryAccess) {
        ChiseledBookshelfLootEntry lootEntry = simpleLootTable.get(random.nextInt(simpleLootTable.size()));

        float chance = lootEntry.chancePerSlot();
        float roll = random.nextFloat();

        if(roll < chance) {
            ItemStack stack = new ItemStack(lootEntry.item(), 1);
            if(stack.is(ModItems.ANCIENT_BOOK.get())) {
                List<Holder<Enchantment>> enabled = CostRegistry.server().getAllEnabledEnchantmentHolders();
                if(enabled.isEmpty()) return ItemStack.EMPTY;

                Optional<Holder<Enchantment>> resolved = EnchantmentUtil.resolveHolder(
                        enabled.get(random.nextInt(enabled.size())), registryAccess);
                if(resolved.isEmpty()) return ItemStack.EMPTY;

                EnchantmentUtil.setStoredEnchantment(stack, resolved.get());
            }

            return stack;
        }
        return ItemStack.EMPTY;
    }
}
