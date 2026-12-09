/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.game.GameCanvas
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.game.GameCanvas;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class i
extends GameCanvas {
    public static boolean[] a = new boolean[]{false, false, false, false, false, false, false, false, false, false};
    public static boolean[] b = new boolean[]{false, false, false, false, false, false, false, false, false, false};
    public boolean a = false;

    public i() {
        super(false);
        this.setFullScreenMode(true);
    }

    public final void hideNotify() {
        if (FlippysFlyingFrenzy.a != null) {
            e.e();
        }
    }

    public final void a() {
        try {
            FlippysFlyingFrenzy.a = this.getWidth();
            FlippysFlyingFrenzy.b = this.getHeight();
            g.a = new int[]{15, FlippysFlyingFrenzy.a - 15, FlippysFlyingFrenzy.a - 15, 15};
            g.b = new int[]{47, 47, FlippysFlyingFrenzy.b - 47, FlippysFlyingFrenzy.b - 47};
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void paint(Graphics graphics) {
        if (!this.a) {
            return;
        }
        try {
            if (FlippysFlyingFrenzy.a != null) {
                FlippysFlyingFrenzy.a.a(graphics);
                this.a = false;
                return;
            }
            if (FlippysFlyingFrenzy.a != null && FlippysFlyingFrenzy.a.a) {
                FlippysFlyingFrenzy.a.a(graphics);
                this.a = false;
                return;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void b() {
        this.a = true;
        this.repaint();
    }

    public final void keyPressed(int n) {
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.e)) {
            i.a[0] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.f)) {
            i.a[1] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.g)) {
            i.a[2] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.a)) {
            i.a[3] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.b)) {
            i.a[4] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.c)) {
            i.a[5] = true;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.d)) {
            i.a[6] = true;
        }
        for (int i2 = 0; i2 < a.length; ++i2) {
            i.b[i2] = a[i2];
        }
        if (FlippysFlyingFrenzy.a != null) {
            FlippysFlyingFrenzy.a.a(n);
            return;
        }
    }

    public final void keyReleased(int n) {
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.e)) {
            i.a[0] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.f)) {
            i.a[1] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.g)) {
            i.a[2] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.a)) {
            i.a[3] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.b)) {
            i.a[4] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.c)) {
            i.a[5] = false;
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.d)) {
            i.a[6] = false;
        }
    }

    public static void c() {
        for (int i2 = 0; i2 < b.length; ++i2) {
            i.b[i2] = false;
        }
    }
}

