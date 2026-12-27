package me.alfie.immersiveenchanting.gui.tab.enchanting.tooltip;

import me.alfie.alfinolib.gui.GuiGraphicsX;
import me.alfie.immersiveenchanting.gui.core.NineSliceSprite;
import me.alfie.alfinolib.gui.util.GuiGraphicsApi;

public class NineSliceBox {

    private NineSliceSprite sprite;
    private int x;
    private int y;
    private int width;
    private int height;

    public NineSliceBox(NineSliceSprite sprite) {
        this.sprite = sprite;

        //Fallback default dimensions
        this.width = 16;
        this.height = 16;
    }

    public void blitNineSliceSprite(GuiGraphicsX gx) {
        GuiGraphicsApi.blitNineSlice(gx, sprite.sprite(), x, y, width, height);
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setPos(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

}
