/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package com.nokia.mid.ui;

import com.nokia.mid.ui.DirectGraphics;
import com.nokia.mid.ui.DirectGraphicsImplemented;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class DirectUtils {
    public static DirectGraphics getDirectGraphics(Graphics g2) {
        return new DirectGraphicsImplemented(g2);
    }

    public static Image createImage(byte[] imageData, int imageOffset, int imageLength) {
        return Image.createImage((byte[])imageData, (int)imageOffset, (int)imageLength);
    }

    public static Image createImage(int width, int height, int ARGBcolor) {
        Image my_image = Image.createImage((int)width, (int)height);
        Graphics my_graphics = my_image.getGraphics();
        int old_color = my_graphics.getColor();
        my_graphics.setColor(ARGBcolor);
        my_graphics.fillRect(0, 0, width - 1, height - 1);
        my_graphics.setColor(old_color);
        return my_image;
    }
}

