package com.example.a20243006947_assignmenttwo;

import android.widget.ImageView;

/**
 * Represents one mole hole in the 3x3 game grid.
 * Each hole knows its own index, the ImageView that draws it, and whether a
 * mole is currently visible in it.
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    /**
     * Creates a mole hole.
     *
     * @param index     position of the hole in the 3x3 grid (0 to 8)
     * @param imageView the ImageView used to display this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}