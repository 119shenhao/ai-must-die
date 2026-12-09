/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
package com.nokia.mid.ui;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class DirectGraphicsImplemented
implements DirectGraphics {
    private Graphics my_g = null;

    protected DirectGraphicsImplemented(Graphics g2) {
        this.my_g = g2;
        g2.setStrokeStyle(0);
    }

    public void setARGBColor(int argbColor) {
        this.my_g.setColor(argbColor);
    }

    public void drawTriangle(int x1, int y1, int x2, int y2, int x3, int y3, int argbColor) {
        this.my_g.setColor(argbColor);
        this.my_g.drawLine(x1, y1, x2, y2);
        this.my_g.drawLine(x2, y2, x3, y3);
        this.my_g.drawLine(x3, y3, x1, y1);
    }

    public void fillTriangle(int x1, int y1, int x2, int y2, int x3, int y3, int argbColor) {
        int y_dif = y3 - y2;
        int y_dif2 = Math.abs(y_dif);
        int x_dif = x3 - x2;
        int x_dif2 = Math.abs(x_dif);
        this.my_g.setColor(argbColor);
        this.my_g.drawLine(x1, y1, x2, y2);
        if (x_dif2 > y_dif2) {
            int y_count = y_dif;
            int x_count = x2;
            if (x_dif > 0) {
                int i2 = 1;
                while (i2 < x_dif2) {
                    this.my_g.drawLine(x1, y1, ++x_count, y2 + y_count / x_dif2);
                    y_count += y_dif;
                    ++i2;
                }
            } else {
                int i2 = 1;
                while (i2 < x_dif2) {
                    this.my_g.drawLine(x1, y1, --x_count, y2 + y_count / x_dif2);
                    y_count += y_dif;
                    ++i2;
                }
            }
        } else if (y_dif2 > x_dif2) {
            int x_count = x_dif;
            int y_count = y2;
            if (y_dif > 0) {
                int i2 = 1;
                while (i2 < y_dif2) {
                    this.my_g.drawLine(x1, y1, x2 + x_count / y_dif2, ++y_count);
                    x_count += x_dif;
                    ++i2;
                }
            } else {
                int i2 = 1;
                while (i2 < y_dif2) {
                    this.my_g.drawLine(x1, y1, x2 + x_count / y_dif2, --y_count);
                    x_count += x_dif;
                    ++i2;
                }
            }
        } else {
            int x_count = x_dif;
            int y_count = y_dif;
            int i2 = 1;
            while (i2 < x_dif2) {
                this.my_g.drawLine(x1, y1, ++x_count, ++y_count);
                ++i2;
            }
        }
        this.my_g.drawLine(x1, y1, x3, y3);
    }

    public void drawPolygon(int[] xPoints, int xOffset, int[] yPoints, int yOffset, int nPoints, int argbColor) {
        this.my_g.setColor(argbColor);
        int i2 = 0;
        while (i2 < nPoints - 1) {
            this.my_g.drawLine(xPoints[xOffset + i2], yPoints[yOffset + i2], xPoints[xOffset + i2 + 1], yPoints[yOffset + i2 + 1]);
            ++i2;
        }
    }

    public void fillPolygon(int[] xPoints, int xOffset, int[] yPoints, int yOffset, int nPoints, int argbColor) {
        this.drawPolygon(xPoints, xOffset, yPoints, yOffset, nPoints, argbColor);
    }

    public int getNativePixelFormat() {
        return 888;
    }

    public int getAlphaComponent() {
        return 0;
    }

    public void drawImage(Image img, int x, int y, int anchor, int manipulation) {
        this.my_g.drawImage(img, x, y, anchor);
    }

    public void drawPixels(int[] pixels, boolean transparency, int offset, int scanlength, int x, int y, int width, int height, int manipulation, int format) {
        int i2 = x;
        while (i2 < x + width) {
            int j2 = y;
            while (j2 < y + height) {
                this.my_g.setColor(0);
                this.my_g.drawLine(i2, j2, i2, j2);
                ++j2;
            }
            ++i2;
        }
    }

    public void drawPixels(short[] pixels, boolean transparency, int offset, int scanlength, int x, int y, int width, int height, int manipulation, int format) {
        if (format == 4444) {
            int total_offset = offset;
            int x_limit = x + width;
            int y_limit = y + height;
            int j2 = y;
            while (j2 < y_limit) {
                int current_pixel_offset = total_offset;
                int i2 = x;
                while (i2 < x_limit) {
                    short current_pixel = pixels[current_pixel_offset++];
                    int line_begin = i2;
                    while (i2 < x_limit - 1 && pixels[current_pixel_offset] == current_pixel) {
                        ++i2;
                        ++current_pixel_offset;
                    }
                    if ((current_pixel & 0xF000) != 0) {
                        int pixel_888 = 0xF0 & current_pixel << 4;
                        pixel_888 |= 0xF000 & current_pixel << 8;
                        this.my_g.setColor(pixel_888 |= 0xF00000 & current_pixel << 12);
                        this.my_g.drawLine(line_begin, j2, i2, j2);
                    }
                    ++i2;
                }
                total_offset += scanlength;
                ++j2;
            }
        }
    }

    public void drawPixels(byte[] pixels, byte[] transparencyMask, int offset, int scanlength, int x, int y, int width, int height, int manipulation, int format) {
        this.my_g.drawLine(x, y, width, height);
    }

    public void getPixels(int[] pixels, int offset, int scanlength, int x, int y, int width, int height, int format) {
    }

    public void getPixels(byte[] pixels, byte[] transparencyMask, int offset, int scanlength, int x, int y, int width, int height, int format) {
    }

    public void getPixels(short[] pixels, int offset, int scanlength, int x, int y, int width, int height, int format) {
    }
}

