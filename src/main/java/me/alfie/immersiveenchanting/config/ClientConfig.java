package me.alfie.immersiveenchanting.config;

import me.alfie.alfinolib.config.ConfigBuilder;

import java.util.function.Supplier;

public class ClientConfig {

    public static final ConfigBuilder CONFIG = new ConfigBuilder();

    private static final Supplier<Boolean> SHOW_ADDED_BY_TOOLTIP;
    private static final Supplier<Integer> ITEM_CAROUSEL_SPEED;
    private static final Supplier<Boolean> PLAY_NODE_HOVER_SOUNDS;

    static {
        CONFIG.push("general");

        SHOW_ADDED_BY_TOOLTIP = CONFIG.define("showAddedByTooltip", false,
                "immersiveenchanting.config.show_added_by_tooltip",
                "Display which mod adds the enchantment on ancient books.");

        ITEM_CAROUSEL_SPEED = CONFIG.define("itemCarouselSpeed", 700,
                "immersiveenchanting.config.item_carousel_speed",
                "How fast items will switch in the enchanting table tooltip (in milliseconds).");

        PLAY_NODE_HOVER_SOUNDS = CONFIG.define("playNodeHoverSounds", true,
                "immersiveenchanting.config.play_node_hover_sounds",
                "Play node hover sounds in the enchanting table GUI.");

        CONFIG.pop();
    }

    public static boolean isShowAddedByTooltipEnabled() {
        return SHOW_ADDED_BY_TOOLTIP.get();
    }

    public static boolean areNodeHoverSoundsEnabled() {return PLAY_NODE_HOVER_SOUNDS.get();}

    public static int getItemCarouselSpeed() {
        return ITEM_CAROUSEL_SPEED.get();
    }
}
