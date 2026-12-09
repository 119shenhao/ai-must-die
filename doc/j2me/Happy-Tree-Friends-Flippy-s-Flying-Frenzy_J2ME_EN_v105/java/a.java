/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class a {
    public boolean a;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g = 0;
    private boolean b = true;
    public Image[] a = 0;

    public final void a(int n, int n2) {
        this.e = n;
        this.f = n2;
    }

    public final void a(Graphics graphics) {
        if (!this.b) {
            return;
        }
        if (!this.a) {
            if (this.b == 0) {
                graphics.drawImage(this.a[this.g], this.e, this.f, 0);
                return;
            }
            graphics.drawRegion(this.a[this.g], 0, 0, this.a[this.g].getWidth(), this.a[this.g].getHeight(), this.b, this.e, this.f, 0);
            return;
        }
        if (this.g > this.a - 1) {
            this.g = this.a - 1;
        }
        graphics.drawRegion(this.a[0], 0, this.g * this.a[0].getHeight() / this.a, this.c, this.a[0].getHeight() / this.a, this.b, this.e, this.f, 0);
    }

    static {
        new c();
        new c(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
    }
}

