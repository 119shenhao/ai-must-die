/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import com.nokia.mid.ui.DirectGraphics;
import com.nokia.mid.ui.DirectUtils;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class g {
    private boolean d;
    private int j;
    private static int k = 0;
    public static Image a;
    public static Image b;
    private Image c;
    private Image d;
    private Image e;
    private Image f;
    private boolean e;
    private boolean f;
    public boolean a;
    public boolean b = false;
    public boolean c = true;
    private boolean g = false;
    private int l = 0;
    public int a = 0;
    private int m = 0;
    public static int[] a;
    public static int[] b;
    private boolean h = false;
    private static int n;
    private boolean i;
    private int o = 20;
    private int p = 60;
    private boolean j = false;
    private int q = 60;
    private int r = 512;
    private boolean k = false;
    private int s = 220;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    private static int t;
    private static int u;
    private static int v;
    private int w = 28;
    private int x = 12;
    private int y = 47;
    public static int[] c;
    public static int g;
    public static int h;
    public int[] d = new int[]{2, 2, 3, 3, 1, 1, 0, 0};
    public int[] e = new int[]{3, 3, 1, 1, 1, 1, 0, 0};
    public int i = -1;
    public int[] f = new int[]{-2, -2, -5, -5, 2, 2};

    public static void a() {
        f = k + 10;
        t = k + 36 + 10;
        u = k + 38 + 10;
        v = k + 40 + 10;
        n = k + 40 + 10;
    }

    public g() {
        try {
            a = Image.createImage((String)"/res/htflogo.png");
            b = Image.createImage((String)"/res/logo.png");
            this.c = Image.createImage((String)"/res/splash1.png");
            this.d = Image.createImage((String)"/res/splash2.png");
            this.e = Image.createImage((String)"/res/splash3.png");
            this.f = this.c;
        }
        catch (Exception exception) {}
        this.m = k.a[0].length;
    }

    public final void b() {
        while (this.e) {
            try {
                Thread.sleep(50L);
                FlippysFlyingFrenzy.a.b();
            }
            catch (Exception exception) {}
        }
        if (!this.f && k == 0) {
            this.f = true;
        }
        if (this.f) {
            FlippysFlyingFrenzy.a.b();
            try {
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
                Thread.sleep(500L);
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
            }
            catch (Exception exception) {}
            this.f = this.d;
            FlippysFlyingFrenzy.a.b();
            try {
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
                Thread.sleep(500L);
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
            }
            catch (Exception exception) {}
            this.f = this.e;
            FlippysFlyingFrenzy.a.b();
            try {
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
                Thread.sleep(500L);
                k = 1;
                this.g = true;
                while (this.g) {
                    Thread.sleep(40L);
                    FlippysFlyingFrenzy.a.b();
                }
            }
            catch (Exception exception) {}
            this.f = false;
            this.c = null;
            this.d = null;
            this.e = null;
            System.gc();
        }
        if (this.a) {
            FlippysFlyingFrenzy.a = k.a("flippyBody.kspr");
            FlippysFlyingFrenzy.b = k.a("flippyFace.kspr");
            FlippysFlyingFrenzy.c = k.a("flippyHand.kspr");
            FlippysFlyingFrenzy.d = k.a("flippyHead.kspr");
            d = FlippysFlyingFrenzy.b - (FlippysFlyingFrenzy.d.d + (FlippysFlyingFrenzy.a.d - 7));
            while (this.c) {
                if (e.n == 100) {
                    FlippysFlyingFrenzy.b();
                }
                if (this.h) {
                    e.d();
                }
                if (this.j) {
                    this.r -= this.r / 64;
                    if (this.r < 100) {
                        this.r = 0;
                    }
                }
                if (this.k) {
                    if (FlippysFlyingFrenzy.b - b < FlippysFlyingFrenzy.d.d + (FlippysFlyingFrenzy.a.d - 7)) {
                        e += e / 4;
                        b -= e >> 8;
                    }
                    if (FlippysFlyingFrenzy.b - b >= FlippysFlyingFrenzy.d.d + (FlippysFlyingFrenzy.a.d - 7) && this.i == -1) {
                        b = FlippysFlyingFrenzy.b - (FlippysFlyingFrenzy.d.d + (FlippysFlyingFrenzy.a.d - 7));
                        this.i = k;
                    }
                }
                e.a.b(this.r);
                e.a.b();
                if (e.e == this.w) {
                    l.a[1].m = e.e;
                }
                if (e.e == this.x) {
                    l.a[0].m = e.e;
                }
                if (e.e == this.y) {
                    l.a[2].m = e.e;
                }
                if (e.e == this.w + 10) {
                    l.a(60, l.a[1].a + 1, l.a[1].b - 5, true);
                    this.w += 80 + Math.abs(FlippysFlyingFrenzy.a.nextInt() % 50);
                }
                if (e.e == this.x + 10) {
                    l.a(10, l.a[0].a + 3, l.a[0].b - 11, true);
                    this.x += 80 + Math.abs(FlippysFlyingFrenzy.a.nextInt() % 50);
                }
                if (e.e == this.y + 10) {
                    l.a(110, l.a[2].a - 1, l.a[2].b - 13, true);
                    this.y += 80 + Math.abs(FlippysFlyingFrenzy.a.nextInt() % 50);
                }
                FlippysFlyingFrenzy.a.b();
                try {
                    Thread.sleep(60L);
                }
                catch (Exception exception) {}
                if (k == n) {
                    this.h = true;
                }
                if (k == this.o) {
                    this.i = true;
                }
                if (k == this.q) {
                    this.j = true;
                }
                if (k == this.s) {
                    this.k = true;
                }
                if (k != this.s + 40) continue;
                e.a.b = true;
            }
        }
    }

    public final void a(Graphics graphics) {
        this.d = true;
        try {
            DirectGraphics directGraphics = DirectUtils.getDirectGraphics(graphics);
            if (this.e) {
                graphics.setColor(255, 255, 255);
                graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
                graphics.setFont(FlippysFlyingFrenzy.b);
                graphics.setColor(220, 220, 220);
                graphics.drawString(f.a("Sound") + "?", 1 + FlippysFlyingFrenzy.a / 2 - FlippysFlyingFrenzy.b.stringWidth(f.a("Sound") + "?") / 2, 1 + FlippysFlyingFrenzy.b / 2 - FlippysFlyingFrenzy.b.getHeight() / 2, 0);
                graphics.setColor(2177593);
                graphics.drawString(f.a("Sound") + "?", FlippysFlyingFrenzy.a / 2 - FlippysFlyingFrenzy.b.stringWidth(f.a("Sound") + "?") / 2, FlippysFlyingFrenzy.b / 2 - FlippysFlyingFrenzy.b.getHeight() / 2, 0);
                e.a(graphics, f.a("On"), e.s);
                e.a(graphics, f.a("Off"), e.u);
            }
            if (this.f) {
                graphics.setColor(255, 255, 255);
                graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
                graphics.drawImage(this.f, (FlippysFlyingFrenzy.a - this.f.getWidth()) / 2, (FlippysFlyingFrenzy.b - this.f.getHeight()) / 2, 20);
                if (this.g) {
                    int n;
                    if (this.j == 1) {
                        n = this.l * 26;
                        if (n > 255) {
                            n = 255;
                        }
                    } else {
                        n = 255 - this.l * 26;
                        if (n < 0) {
                            n = 0;
                        }
                    }
                    directGraphics.fillPolygon(a, 0, b, 0, 4, 0xFFFFFF + (n << 24));
                    ++this.l;
                    if (this.l > 13) {
                        this.l = 0;
                        this.g = false;
                        this.j *= -1;
                    }
                }
                return;
            }
            if (this.b) {
                graphics.setColor(255, 255, 255);
                graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
                graphics.drawImage(a, FlippysFlyingFrenzy.a / 2 - a.getWidth() / 2, 30, 0);
                e.a(graphics, FlippysFlyingFrenzy.a / 2 - (FlippysFlyingFrenzy.a - 70) / 2, FlippysFlyingFrenzy.b - 30, FlippysFlyingFrenzy.a - 70, 8, this.a, this.m, 0xDDDDDD, 2177593);
            }
            if (this.a) {
                ++e.e;
                e.a.a(graphics);
                e.a.b(graphics);
                if (this.i && ++k < this.p) {
                    graphics.drawImage(b, FlippysFlyingFrenzy.a / 2 - b.getWidth() / 2, FlippysFlyingFrenzy.b / 2 - b.getHeight() / 2, 0);
                }
                if (this.h) {
                    e.c(graphics);
                }
                if (this.k) {
                    if (this.i != -1) {
                        g = this.d[Math.min(k - this.i, this.d.length - 1)];
                        h = this.e[Math.min(k - this.i, this.e.length - 1)];
                    }
                    if (k >= t) {
                        g = this.f[Math.min(k - t, this.f.length - 1)];
                    }
                    if (k >= v) {
                        e.a(graphics, true, 0);
                    } else {
                        e.a(graphics, false, 0);
                    }
                    FlippysFlyingFrenzy.d.a(graphics);
                    if (k < f) {
                        e.a(graphics, 0);
                    } else if (k < t) {
                        e.a(graphics, 1);
                    } else if (k < u) {
                        e.a(graphics, 2);
                    } else if (k < v) {
                        e.a(graphics, 3);
                    } else {
                        e.a(graphics, 4);
                    }
                }
                graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
                e.b(graphics);
            }
        }
        catch (Exception exception) {
            this.d = false;
            exception.printStackTrace();
        }
        this.d = false;
    }

    public final void a(int n) {
        if (this.e) {
            if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.f)) {
                d.a("sound", 1);
                d.a("sound");
                this.e = false;
            }
            if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.g)) {
                d.a("sound", 0);
                d.a("sound");
                this.e = false;
            }
        }
        if (FlippysFlyingFrenzy.a(n, FlippysFlyingFrenzy.e) && this.m == this.a) {
            this.c();
            FlippysFlyingFrenzy.b();
        }
        i.c();
    }

    public final void c() {
        this.f = null;
        FlippysFlyingFrenzy.b.a[1] = null;
        FlippysFlyingFrenzy.b.a[2] = null;
        FlippysFlyingFrenzy.b.a[3] = null;
        a = null;
        System.gc();
        b = FlippysFlyingFrenzy.b - (FlippysFlyingFrenzy.d.d + (FlippysFlyingFrenzy.a.d - 7));
        this.c = false;
    }

    static {
        n = Integer.MAX_VALUE;
        b = FlippysFlyingFrenzy.b - 1;
        c = FlippysFlyingFrenzy.b - 1;
        d = FlippysFlyingFrenzy.b - 1;
        e = 2048;
        f = Integer.MAX_VALUE;
        t = Integer.MAX_VALUE;
        u = Integer.MAX_VALUE;
        v = Integer.MAX_VALUE;
        c = new int[]{-3, -1, 0, 1, 3, 1, 0, -1};
        g = 0;
        h = 0;
    }
}

