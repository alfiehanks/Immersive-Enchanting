package me.alfie.immersiveenchanting.compat;

//? if >=1.21.1 {
/*import net.neoforged.fml.ModList;
*///?} else {
import net.minecraftforge.fml.ModList;
//?}

public final class ModCompat {

    public enum Mods {
        JEI("jei"),
        ENCHANTMENT_DESCRIPTIONS("enchdesc"),
        ENCHANT_LIMITER("enchant_limiter");

        private final String modid;

        Mods(String modid) {
            this.modid = modid;
        }

        public String modid() {
            return modid;
        }
    }

    public static boolean isModLoaded(String modid) {
        return ModList.get().isLoaded(modid);
    }

    public static boolean isModLoaded(Mods mod) {
        return isModLoaded(mod.modid());
    }
}
