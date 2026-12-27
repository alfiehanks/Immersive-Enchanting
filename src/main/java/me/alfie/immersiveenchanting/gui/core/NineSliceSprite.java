package me.alfie.immersiveenchanting.gui.core;

import me.alfie.alfinolib.util.ResourceId;
import me.alfie.immersiveenchanting.ImmersiveEnchanting;

public enum NineSliceSprite {
    TOOLTIP_DESCRIPTION("tooltip/tooltip_description", 52),
    TOOLTIP_OBTAINED("tooltip/tooltip_obtained", 0),
    TOOLTIP_UNOBTAINED("tooltip/tooltip_unobtained", 26);

    private final ResourceId id;
    private final int sheetOffset;
    private final me.alfie.alfinolib.gui.util.NineSliceSprite sprite;

    /**
     * @param sheetOffset y position in tooltip_widgets.png, which 1.20.1 uses instead of separate sprites
     */
    NineSliceSprite(String path, int sheetOffset) {
        this.id = new ResourceId(ImmersiveEnchanting.MODID, path);
        this.sheetOffset = sheetOffset;
        this.sprite = new me.alfie.alfinolib.gui.util.NineSliceSprite(id,
                new ResourceId(ImmersiveEnchanting.MODID, "textures/gui/sprites/tooltip/tooltip_widgets.png"),
                0, sheetOffset, 200, 26, 10);
    }

    public ResourceId id() {
        return id;
    }

    /** @return y position in tooltip_widgets.png, which 1.20.1 uses instead of separate sprites */
    public int sheetOffset() {
        return sheetOffset;
    }

    /** @return the sprite to draw with {@link me.alfie.alfinolib.gui.util.GuiGraphicsApi#blitNineSlice} */
    public me.alfie.alfinolib.gui.util.NineSliceSprite sprite() {
        return sprite;
    }
}
