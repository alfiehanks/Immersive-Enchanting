package me.alfie.immersiveenchanting.item;

//? if >=1.21.1 {
import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
//?} else {
/*import me.alfie.immersiveenchanting.sound.ModSounds;
*///?}
import net.minecraft.world.item.Rarity;
//? if 1.20.1 {
/*import net.minecraft.world.item.RecordItem;
*///?}

//? if >=1.21.1 {
public class BiblioclasmDisc extends Item {

    private static final ResourceKey<JukeboxSong> SONG = ResourceKey.create(Registries.JUKEBOX_SONG,
            new ResourceId(ImmersiveEnchanting.MODID, "biblioclasm").mc());
//?} else {
/*public class BiblioclasmDisc extends RecordItem {
*///?}

    public BiblioclasmDisc(Properties properties) {
        //? if >=1.21.1 {
        super(properties.jukeboxPlayable(SONG).stacksTo(1).rarity(Rarity.RARE));
        //?} else {
        /*super(15, ModSounds.BIBLIOCLASM,
                properties.stacksTo(1).rarity(Rarity.RARE), 127*20);
        *///?}
    }
}
