/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class h {
    public int[][] a;
    public int[] a;
    public int[] b;
    public int a;
    public int b;
    public int c;
    private int o;
    private int p;
    public int d;
    private int q;
    private int r;
    private int s = 0;
    public int[] c;
    public int[] d;
    public int e;
    public static a[] a = new a[5];
    public static a[] b = new a[5];
    private static a a;
    private static a b;
    private static a c;
    private int t = 0;
    private int[] h;
    private int[] i;
    public c a;
    public c b;
    public int f;
    public int[] e = 10;
    private int[] j;
    private int[] k;
    private int u;
    public boolean a = false;
    public boolean b = false;
    public int g = -1;
    public int h = 0;
    public int[] f = 25;
    public boolean c;
    public c c = false;
    public c d = new int[2];
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int[] g;
    public static int m;
    public static boolean d;
    public static int n;

    public static void a() {
        d = true;
        n = m;
    }

    public h(int n, int n2, int n3, int n4) {
        this.h = new int[]{6, 0, -6, 0, 6, 1, -6, 1};
        this.i = new int[]{6, 0, -6, 0, 6, 1, -6, 1};
        this.a = new c();
        this.b = new c();
        this.e = new int[2];
        this.j = new int[]{18, 3, 23, 3, 24, 3};
        this.k = new int[]{4, 23, 4, 21, 4, 16};
        this.f = new int[2];
        this.c = new c(13, 13);
        this.d = new c(13, 13);
        try {
            h.b();
        }
        catch (Exception exception) {}
        this.f = h.a.c / 2;
        this.d.c = h.a.c;
        this.d.d = h.a.d / h.a.a;
        this.o = n2 / n;
        this.c = this.o << 8;
        this.p = (this.o << 8) / (h.a[0].a + 1);
        System.out.println("rotateTick: " + this.p);
        this.a(n3, n4, n);
    }

    public static void b() {
        a = k.a("chopper.kspr");
        h.a.a = 3;
        h.a.a = true;
        c = k.a("chopperHead.kspr");
        b = k.a("chopperFaces.kspr");
        h.b.a = 6;
        h.b.a = true;
        String string = "giggles";
        if (e.x == 0) {
            k.a(2);
        }
        if (e.x == 1) {
            k.a(3);
            string = "cuddles";
        }
        if (e.x == 2) {
            k.a(4);
            string = "toothy";
        }
        h.a[0] = k.a(string + "Heads01.kspr");
        h.a[0].a = 4;
        h.a[0].a = true;
        h.a[1] = k.a(string + "Heads02.kspr");
        h.a[1].a = 4;
        h.a[1].a = true;
        h.a[2] = k.a(string + "Heads03.kspr");
        h.a[2].a = 4;
        h.a[2].a = true;
        h.a[3] = k.a(string + "Heads04.kspr");
        h.a[3].a = 4;
        h.a[3].a = true;
        h.a[4] = k.a(string + "Heads05.kspr");
        h.a[4].a = 4;
        h.a[4].a = true;
        h.b[0] = k.a(string + "Body01.kspr");
        h.b[0].a = 4;
        h.b[0].a = true;
        h.b[1] = k.a(string + "Body02.kspr");
        h.b[1].a = 4;
        h.b[1].a = true;
        h.b[2] = k.a(string + "Body03.kspr");
        h.b[2].a = 4;
        h.b[2].a = true;
        h.b[3] = k.a(string + "Body04.kspr");
        h.b[3].a = 4;
        h.b[3].a = true;
        h.b[4] = k.a(string + "Body05.kspr");
        h.b[4].a = 4;
        h.b[4].a = true;
        l.T = k.a("gore.kspr");
    }

    public final void a(int n, int n2, int n3) {
        m = 0;
        this.a = false;
        this.h = 0;
        this.b = false;
        this.a = n = e.a(n, e.b(176, FlippysFlyingFrenzy.a));
        this.b = n2;
        this.a = new int[n3 + 1][2];
        this.a = new int[n3 + 1];
        this.b = new int[n3 + 1];
        for (int i2 = 0; i2 < n3 + 1; ++i2) {
            int[] nArray = new int[]{n << 8, n2 + i2 * this.o << 8};
            this.a[i2] = nArray;
        }
    }

    public final void c() {
        l.d();
        this.b = 104;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int[] nArray = new int[]{l.k + this.a << 8, this.b + i2 * this.o << 8};
            this.a[i2] = nArray;
        }
        this.a = false;
        this.h = 0;
        this.g = -1;
        this.b = false;
    }

    public final void d() {
        this.t += 36;
        this.t %= 361;
        int[] nArray = null;
        if (!this.a || this.a.a[3] > 0) {
            nArray = e.a(0, 0, this.h[0], this.h[1], this.t);
            this.i[0] = nArray[0];
            this.i[1] = nArray[1];
            nArray = e.a(0, 0, this.h[2], this.h[3], this.t);
            this.i[2] = nArray[0];
            this.i[3] = nArray[1];
            nArray = e.a(0, 0, this.h[4], this.h[5], this.t);
            this.i[4] = nArray[0];
            this.i[5] = nArray[1];
            nArray = e.a(0, 0, this.h[6], this.h[7], this.t);
            this.i[6] = nArray[0];
            this.i[7] = nArray[1];
        }
        this.g();
        for (int i2 = 1; i2 < this.a.length; ++i2) {
            this.b(i2);
        }
        this.c[0] = (this.a[this.a.length - 3][0] >> 8) + this.a;
        this.c[1] = (this.a[this.a.length - 3][1] >> 8) + 6;
        this.d[0] = (this.a[this.a.length - 1][0] >> 8) + this.a;
        this.d[1] = (this.a[this.a.length - 1][1] >> 8) + 4;
        if (d) {
            this.d[0] = this.c[0];
            this.d[1] = this.c[1];
        }
        this.c.a = this.d[0] - 7;
        this.c.b = this.d[1] - 7;
        this.c.e = this.d[0] - 7;
        this.c.f = this.d[1] - 7;
        this.e[0] = l.i + h.a.e + h.a.c / 2;
        this.e[1] = l.j + h.a.f + h.a.d / h.a.a / 2;
        this.d.a = this.e[0] - this.d.c / 2;
        this.d.b = this.e[1] - this.d.d / 2;
        this.d.e = this.e[0] - this.d.c / 2;
        this.d.f = this.e[1] - this.d.d / 2;
        if (this.g != -1) {
            l.a(this.a.a);
            l.a(this.b.a);
            this.a.a = this.a.a[0] >> 8;
            this.a.b = this.a.a[1] >> 8;
            this.b.a = this.b.a[0] >> 8;
            this.b.b = this.b.a[1] >> 8;
        }
    }

    private void g() {
        this.c = false;
    }

    public final void b(int n, int n2, int n3) {
        int[] nArray = this.a[0];
        nArray[0] = nArray[0] + (n << 8);
        int n4 = this.a[0][1] + (n2 << 8) + n3;
        this.s = 0;
        if (n4 >> 8 < l.n && n4 > l.l - 10) {
            this.a[0][1] = n4;
            this.s = (n2 << 8) + n3 >> 8;
            return;
        }
        if (n4 >> 8 > l.l - 20 && n4 > 0) {
            this.e();
            if (n4 >> 8 >= l.n) {
                int[] nArray2 = this.a[0];
                nArray2[0] = nArray2[0] - (n << 8);
                this.b = true;
            }
        }
    }

    public final void e() {
        if (e.m != 0) {
            return;
        }
        this.a = true;
        if (this.g == -1 || e.e - this.g > 25 && this.g != -1 && this.h < 2) {
            b.a(6);
            this.g = e.e;
            this.f[0] = this.e[0] + h.a.c / 2;
            this.f[1] = this.e[1] + h.a.d / h.a.a / 2;
            ++this.h;
            if (this.h == 1) {
                this.b.a = new int[]{this.b.a << 8, this.b.b << 8, Math.abs(this.a[4]) + Math.abs(FlippysFlyingFrenzy.a.nextInt() % 500) + 500, Math.abs(FlippysFlyingFrenzy.a.nextInt() % 1400), -1, 0, 0, -1, 0, 0};
                this.a.a = new int[]{this.a.a << 8, this.a.b << 8, Math.abs(this.a[4]) + Math.abs(FlippysFlyingFrenzy.a.nextInt() % 500) + 500, Math.abs(FlippysFlyingFrenzy.a.nextInt() % 2500), -1, 0, 0, -1, 0, 0};
            }
            this.a.c = true;
            this.a.m = e.e;
            this.b.c = true;
            this.b.m = e.e;
        }
        if (this.h == 2 && e.m == 0) {
            e.b();
        }
    }

    public final void a(Graphics graphics) {
        int n;
        int n2;
        int n3;
        int n4;
        if (e.a.c) {
            graphics.setClip(0, 0, FlippysFlyingFrenzy.a, l.n + l.l);
        }
        a.a(this.a - l.i + (this.a[0][0] >> 8) - h.a.c / 2 - 5, (this.a[0][1] >> 8) - l.j - h.a.d / h.a.a + 7);
        int n5 = 1;
        if (this.s > 3) {
            n5 = 2;
        }
        if (this.s < -3) {
            n5 = 0;
        }
        h.a.g = n5;
        a.a(graphics);
        boolean bl = false;
        if (!this.b.c || this.b.a[3] > 0) {
            this.u = Math.abs(k.a[e.e * 32 % k.a.length] / 6);
            if (this.b.c) {
                bl = true;
            }
        }
        int n6 = 0;
        if (h.a.g == 0) {
            n6 = -1;
        }
        if (h.a.g == 2) {
            n6 = 1;
        }
        if ((n4 = this.u / 12) == 0) {
            n4 = 1;
        }
        if (bl) {
            n6 = 1;
        }
        n6 *= n4;
        if (!this.a) {
            this.b.a = h.a.e + this.j[h.a.g * 2] + l.i;
            this.b.b = h.a.f + this.j[h.a.g * 2 + 1] + l.j;
            this.a.a = h.a.e + this.k[h.a.g * 2] + l.i;
            this.a.b = h.a.f + this.k[h.a.g * 2 + 1] + l.j;
        }
        graphics.drawLine(this.b.a - l.i - this.u / 2, this.b.b - l.j - n6, this.b.a - l.i + this.u / 2, this.b.b - l.j + n6);
        graphics.drawLine(this.b.a - l.i - this.u / 2, this.b.b - l.j + 1 - n6, this.b.a - l.i + this.u / 2, this.b.b - l.j + 1 + n6);
        graphics.drawLine(this.a.a - l.i + this.i[0], this.a.b - l.j + this.i[1], this.a.a - l.i + this.i[2], this.a.b - l.j + this.i[3]);
        graphics.drawLine(this.a.a - l.i + this.i[4], this.a.b - l.j + this.i[5], this.a.a - l.i + this.i[6], this.a.b - l.j + this.i[7]);
        h.c.g = h.a.g;
        c.a(h.a.e + 20, h.a.f + 6);
        c.a(graphics);
        if (h.c.g == 1) {
            h.b.g = 1;
            if (e.e - l.o < 6) {
                h.b.g = 0;
            }
            b.a(h.c.e + 5, h.c.f + 6);
            b.a(graphics);
        }
        for (n3 = 1; n3 < this.a.length - 2; ++n3) {
            n2 = this.a - l.i + (this.a[n3 - 1][0] >> 8);
            n = (this.a[n3 - 1][1] >> 8) - l.j;
            int n7 = this.a - l.i + (this.a[n3][0] >> 8);
            int n8 = (this.a[n3][1] >> 8) - l.j;
            graphics.drawLine(n2, n, n7, n8);
            graphics.drawLine(n2 + 1, n, n7 + 1, n8);
        }
        n3 = this.a.length - 1;
        graphics.setColor(0xFFFFFF);
        n2 = this.a[n3][1] - this.a[n3 - 1][1];
        if (n2 < 0) {
            n2 = 0;
        }
        if ((n = h.a[0].a - n2 / this.p) < 0) {
            n = 0;
        }
        if (m > b.length - 1) {
            m = b.length - 1;
        }
        h.b[h.m].g = n + 1;
        b[m].a(this.a - l.i + (this.a[n3 - 2][0] >> 8) - 14, (this.a[n3 - 2][1] >> 8) - l.j - 2);
        b[m].a(graphics);
        if (!d) {
            h.a[h.m].g = n;
            a[m].a(this.a - l.i + (this.a[n3][0] >> 8) - 18, (this.a[n3][1] >> 8) - l.j);
            a[m].a(graphics);
        }
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
    }

    private void b(int n) {
        this.q = this.a[n][0];
        this.r = this.a[n][1];
        int n2 = n;
        this.b[n2] = this.b[n2] + this.d;
        this.a[n] = this.a[n] * 192 >> 8;
        this.b[n] = this.b[n] * 160 >> 8;
        int[] nArray = this.a[n];
        nArray[0] = nArray[0] + this.a[n];
        int[] nArray2 = this.a[n];
        nArray2[1] = nArray2[1] + this.b[n];
        int n3 = this.a[n][0] - this.a[n - 1][0];
        int n4 = this.a[n][1] - this.a[n - 1][1];
        long l2 = n3 * n3;
        long l3 = n4 * n4;
        long l4 = k.a(l2 + l3);
        n3 *= this.c;
        n4 *= this.c;
        if (l4 != 0L) {
            n3 = (int)((long)n3 / l4);
            n4 = (int)((long)n4 / l4);
        }
        this.a[n][0] = this.a[n - 1][0] + n3;
        this.a[n][1] = this.a[n - 1][1] + n4;
        this.a[n] = this.a[n][0] - this.q;
        this.b[n] = this.a[n][1] - this.r;
        if (!e.a.c && this.a[n][1] >> 8 > l.n - 5) {
            this.a[n][1] = l.n - 5 << 8;
            if (this.a[n] >> 8 > 0) {
                this.c = true;
                if (l.w == -1 && !this.a) {
                    l.a(11, -1, -1, false);
                }
            }
            this.a[n] = 0;
            this.b[n] = 0;
        }
    }

    public final void f() {
        int n = 0;
        while (n < this.a.length) {
            int n2 = n;
            this.a[n2] = this.a[n2] * -1;
            int n3 = n++;
            this.b[n3] = this.b[n3] * -1;
        }
    }

    public final void a(int n) {
        k.a(100, e.e);
        int n2 = 0;
        while (n2 < this.a.length) {
            int n3 = n2++;
            this.a[n3] = this.a[n3] - n;
        }
    }

    static {
        i = 0;
        j = 0;
        k = 5;
        l = 0;
        g = new int[]{200, 700, 1333, 1833, 2666};
        d = false;
        n = -1;
    }
}

