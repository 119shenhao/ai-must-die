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
public final class l {
    private static a V;
    public static a a;
    private static a W;
    private static a X;
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static boolean a;
    public static long a;
    public static int l;
    public static int m;
    public static c a;
    public static int n;
    public static int o;
    public static c[] a;
    private c[] b;
    private static c[] c;
    public static int p;
    public static int q;
    public static final int[][] a;
    public static int r;
    public static a b;
    public static a c;
    public static a d;
    public static a e;
    public static a f;
    public static a g;
    public static a h;
    public static a i;
    public static a j;
    public static a k;
    public static a l;
    public static a m;
    public static a n;
    public static a o;
    public static a p;
    public static a q;
    public static a r;
    public static a s;
    public static a t;
    public static a u;
    public static a v;
    public static a w;
    public static a x;
    public static a y;
    public static a z;
    public static a A;
    public static a B;
    public static a C;
    public static a D;
    public static final byte[] a;
    public static final byte[] b;
    public static final int[] a;
    public static final int[] b;
    public static a E;
    public static a F;
    private static int x;
    private static int y;
    private static int z;
    private int A = 5;
    public a[] a;
    public static int s;
    public static int t;
    public static int u;
    public a G;
    public int[] c;
    public a H;
    public static int v;
    public a[] b;
    public static short a;
    public static short b;
    public a[] c;
    public static short c;
    public static final short[] a;
    public a I;
    public int[] d;
    public static a[] d;
    public static short d;
    public static short e;
    public static short f;
    public a[] e;
    public int[] e;
    public a J;
    public int[] f;
    private static int B;
    public static int[][] b;
    public static int[][] c;
    private static int C;
    private static int D;
    public static int[][] d;
    public c b;
    public static a K;
    public static a L;
    public static a M;
    public static a N;
    public static a O;
    public static a P;
    public static a Q;
    public static a R;
    public static a S;
    public static a T;
    public static a U;
    public boolean b = false;
    public boolean c = false;
    public static c c;
    public static c d;
    public static c e;
    public static c f;
    public static c g;
    private int E = 1;
    public static int w;
    private static boolean d;
    private static boolean e;
    private static int[] g;
    private static int F;
    private int G;
    private int H;
    private int I;
    private static int[] h;
    private static int J;
    private int K;
    private static int L;
    private static int M;
    private static boolean f;
    private static int N;
    private static int O;

    public l() {
        int n;
        this.a = new a[3];
        this.c = new int[]{0, 10, 0, 1, 1, FlippysFlyingFrenzy.a / 2, 0, 1, 2, FlippysFlyingFrenzy.a - 30, 0, 1};
        this.b = new a[2];
        this.c = new a[3];
        this.d = new int[]{0, 0, 1, 2, 90, 120, 2, 1, 30, 0, 1, 2, 90, 50, 2, 1, 89, 90, 1, 2, 190, 20, 2, 1};
        this.e = new a[2];
        this.e = new int[]{0, 10, 0, 1, 20, 0, 0, FlippysFlyingFrenzy.a - 30, 0, 1, FlippysFlyingFrenzy.a / 2, 0, 1, 110, 0, 0, 60, 0};
        this.f = new int[]{0, 60, 1, 137, 0, 237};
        this.b = new c();
        M = h.g[h.g.length - 1] + 833;
        for (n = 0; n < g.length; ++n) {
            l.g[n] = FlippysFlyingFrenzy.a.nextInt();
        }
        this.H = k.a("Sky.kspr");
        X = k.a("combo_off.kspr");
        W = k.a("combo_on.kspr");
        a = k.a("life.kspr");
        V = k.a("font.kspr");
        l.V.a = true;
        l.V.a = 10;
        v = (FlippysFlyingFrenzy.b >> 1) - (this.H.d >> 1);
        if (FlippysFlyingFrenzy.b < 208) {
            j = Math.abs(l);
        } else {
            j = -Math.abs(l);
            l.n = 188;
            a = (short)128;
            b = (short)148;
            d = (short)(a - 65);
            e = (short)(a - 88);
            f = (short)(a - 115);
            v = 104 - (this.H.d >> 1);
        }
        c = (short)(a - 28);
        System.out.println("OFFSET TOP: " + l);
        System.out.println("OFFSET BOTTOM: " + m);
        System.out.println("realY: " + j);
        b = k.a("spikes.kspr");
        c = k.a("rock.kspr");
        d = k.a("powerline.kspr");
        e = k.a("Grenade.kspr");
        f = k.a("numbers.kspr");
        l.f.a = true;
        l.f.a = 5;
        g = k.a("lake.kspr");
        h = k.a("sign.kspr");
        i = k.a("log.kspr");
        j = k.a("logs.kspr");
        k = k.a("torch.kspr");
        l = k.a("trap.kspr");
        l.l.a = true;
        l.l.a = 4;
        m = k.a("saw.kspr");
        l.m.a = true;
        l.m.a = 3;
        l.n = k.a("birdie.kspr");
        l.n.a = true;
        l.n.a = 4;
        o = k.a("laserGadget.kspr");
        l.o.a = true;
        l.o.a = 4;
        U = k.a("feather.kspr");
        l.U.a = true;
        l.U.a = 6;
        p = k.a("tripwire.kspr");
        q = k.a("dynamite.kspr");
        r = k.a("battery.kspr");
        s = k.a("barbwire.kspr");
        t = k.a("fireworks.kspr");
        u = k.a("knife.kspr");
        v = k.a("talisman.kspr");
        w = k.a("fan.kspr");
        x = k.a("fanblade.kspr");
        l.x.a = true;
        l.x.a = 3;
        y = k.a("iron.kspr");
        z = k.a("flamethrower.kspr");
        A = k.a("thundercloud.kspr");
        B = k.a("cuddlesIntro.kspr");
        l.B.a = true;
        l.B.a = 3;
        C = k.a("gigglesIntro.kspr");
        l.C.a = true;
        l.C.a = 3;
        D = k.a("toothyIntro.kspr");
        l.D.a = true;
        l.D.a = 3;
        this.a[0] = k.a("TreeTopBack.kspr");
        this.a[1] = k.a("TreeTopMid.kspr");
        this.a[2] = k.a("TreeTopFront.kspr");
        this.b[0] = k.a("GroundBag.kspr");
        this.b[1] = k.a("GroundFront.kspr");
        this.G = k.a("clouds.kspr");
        F = k.a("leafClusters.kspr");
        E = k.a("branches.kspr");
        this.c[0] = k.a("TreesFarBack01.kspr");
        this.c[1] = k.a("TreesFarBack02.kspr");
        this.c[2] = k.a("TreesFarBack03.kspr");
        this.I = k.a("leaves.kspr");
        this.I.a = true;
        this.I.a = 5;
        l.d[2] = k.a("Tree03.kspr");
        l.d[1] = k.a("Tree02.kspr");
        l.d[0] = k.a("Tree01.kspr");
        this.e[0] = k.a("Flower.kspr");
        this.e[1] = k.a("FlowerCluster.kspr");
        this.J = k.a("Bush.kspr");
        K = k.a("fire.kspr");
        l.K.a = true;
        l.K.a = 3;
        L = k.a("firespark.kspr");
        l.L.a = true;
        l.L.a = 4;
        M = k.a("dust.kspr");
        l.M.a = true;
        l.M.a = 6;
        N = k.a("smoke.kspr");
        l.N.a = true;
        l.N.a = 6;
        O = k.a("baloonBlue.kspr");
        l.O.a = true;
        l.O.a = 4;
        P = k.a("baloonRed.kspr");
        l.P.a = true;
        l.P.a = 4;
        Q = k.a("baloonYellow.kspr");
        l.Q.a = true;
        l.Q.a = 4;
        R = k.a("baloonPop.kspr");
        l.R.a = true;
        l.R.a = 4;
        S = k.a("bubble.kspr");
        l.S.a = true;
        l.S.a = 4;
        T = k.a("gore.kspr");
        for (n = 0; n < a.length; ++n) {
            l.a(2, 0, l.n, false);
        }
        l.e();
    }

    private static void e() {
        int n;
        for (n = 0; n < a.length; ++n) {
            l.a[n] = null;
        }
        x = 0;
        p = 0;
        z = 0;
        l.a((byte)32, -1, -1, -1, -1);
        l.a((byte)31, -1, -1, -1, -1);
        l.a((byte)33, -1, -1, -1, -1);
        for (n = 0; n < c.length; ++n) {
            l.c[n] = new c(n * 200, 0, 30, 100);
            l.c[n].a = (byte)101;
        }
    }

    private static void a(Graphics graphics, String string, int n, int n2, int n3) {
        while (string.length() < n3) {
            string = 0 + string;
        }
        for (int i2 = 0; i2 < string.length(); ++i2) {
            l.V.g = string.charAt(i2) - 48;
            V.a(n + (l.V.c - 4) * i2, n2);
            V.a(graphics);
        }
    }

    public static void a(int n) {
        int n2;
        int n3;
        N = -1;
        f = false;
        O = -1;
        l.c();
        a = 2;
        b = 2;
        c = 2;
        d = 1;
        e = 1;
        f = 1;
        g = 1;
        h.l = 0;
        h.d = false;
        h.n = -1;
        i = 0;
        a = 0L;
        k = 0;
        l.a.a = 0;
        z = 0;
        x = 0;
        for (n3 = 0; n3 < c.length; ++n3) {
            l.c[n3] = null;
        }
        for (n3 = 0; n3 < a.length; ++n3) {
            l.a[n3] = null;
        }
        q = 0;
        p = 0;
        try {
            k.b(n);
        }
        catch (Exception exception) {
            System.out.println("Error during loading level");
            exception.printStackTrace();
        }
        for (n2 = 0; n2 < a.length; ++n2) {
            l.d(n2);
        }
        for (n2 = 0; n2 < b.length; ++n2) {
            l.b[n2][9] = 0;
        }
        for (n2 = 0; n2 < c.length; ++n2) {
            l.c[n2][9] = 0;
        }
        r = 0;
        for (n2 = 0; n2 < a.length; ++n2) {
            l.a(2, 0, l.n, false);
        }
        w = -1;
        a = false;
        L = -1;
        J = 0;
        l.h[0] = -2;
        l.h[1] = -2;
    }

    public static void a(byte by, int n, int n2, int n3, int n4) {
        l.a[l.p] = new c(n, n2, 20, 20);
        l.a[l.p].a = by;
        switch (by) {
            case 1: {
                l.a[l.p].a = 1;
                l.a[l.p].b = l.n - 10;
                l.a[l.p].f = l.n - 20;
                l.a[l.p].i = 35;
                l.a[l.p].j = 35;
                l.a[l.p].a = false;
                break;
            }
            case 2: {
                l.a[l.p].b = 1;
                l.a[l.p].a = (byte)2;
                l.a[l.p].b = l.n;
                l.a[l.p].f = l.a[l.p].b + 15;
                l.a[l.p].c = 60;
                l.a[l.p].i = 70;
                l.a[l.p].j = 50;
                l.a[l.p].f -= l.a[l.p].j / 2;
                l.a[l.p].e -= l.a[l.p].i / 2;
                l.a[l.p].a = false;
                break;
            }
            case 3: {
                l.a[l.p].b = 1;
                l.a[l.p].a = (byte)3;
                l.a[l.p].b = 0;
                l.a[l.p].f = 0;
                l.a[l.p].c = 100;
                l.a[l.p].i = 100;
                l.a[l.p].e = l.a[l.p].a - l.a[l.p].i / 2;
                l.a[l.p].a = false;
                break;
            }
            case 4: {
                l.a(l.i.c, l.i.d);
                l.a[l.p].h = 20;
                l.a[l.p].b = 20;
                l.a[l.p].b = 1;
                l.a[l.p].c = 60;
                l.a[l.p].i = 60;
                l.a[l.p].f = 20 - l.a[l.p].j / 2;
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].a += 90;
                l.a[l.p].e = l.a[l.p].a - l.a[l.p].i / 2;
                break;
            }
            case 5: {
                l.a(l.c.c, l.c.d);
                l.a[l.p].c = l.c.c;
                l.a[l.p].d = l.c.d;
                l.a[l.p].i = l.c.c - 5;
                l.a[l.p].j = l.c.c - 5;
                l.a[l.p].b = l.n;
                l.a[l.p].h = l.n;
                l.a[l.p].f = l.n;
                break;
            }
            case 7: {
                l.a(l.e.c, l.e.d);
                l.a[l.p].c = l.e.c;
                l.a[l.p].d = l.e.d;
                l.a[l.p].i = l.e.c;
                l.a[l.p].j = l.e.c;
                break;
            }
            case 6: {
                l.a(l.b.c, l.b.d);
                l.a[l.p].c = l.b.c;
                l.a[l.p].d = l.b.d;
                l.a[l.p].i = 10;
                l.a[l.p].j = 10;
                l.a[l.p].b = l.n;
                l.a[l.p].h = l.n;
                l.a[l.p].f = l.n;
                break;
            }
            case 8: {
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].e = l.a[l.p].a - 25;
                l.a[l.p].f = l.a[l.p].b - 10;
                l.a[l.p].i = 25;
                l.a[l.p].j = 25;
                break;
            }
            case 9: {
                l.a(l.o.c, l.o.d / l.o.a);
                l.a[l.p].l = n4;
                l.a[l.p].k = n3;
                l.a[l.p].b = (byte)2;
                break;
            }
            case 10: {
                l.a(l.k.c, l.k.d);
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].e = l.a[l.p].a - 15;
                l.a[l.p].f -= 10;
                break;
            }
            case 11: {
                l.a[l.p].b = l.n;
                l.a[l.p].h = l.n;
                l.a[l.p].f = l.n;
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].e = l.a[l.p].a;
                break;
            }
            case 12: {
                l.a(l.m.c, l.m.d / l.m.a);
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].e = l.a[l.p].a;
                break;
            }
            case 13: {
                l.a(l.n.c, l.n.d / l.n.a);
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].e = l.a[l.p].a;
                l.a[l.p].c = l.n.c;
                l.a[l.p].d = l.n.d / l.n.a;
                l.a[l.p].i = l.n.c;
                l.a[l.p].j = l.n.d / l.n.a;
                break;
            }
            case 14: {
                l.a(l.p.c, l.p.d);
                l.a[l.p].l = n4;
                l.a[l.p].k = n3;
                l.a[l.p].b = (byte)2;
                l.a[l.p].e = l.a[l.p].k + 10;
                l.a[l.p].f = l.a[l.p].l;
                break;
            }
            case 15: {
                l.a(l.r.c, l.r.d);
                l.a[l.p].c = l.r.c / 2;
                l.a[l.p].d = l.r.c / 2;
                l.a[l.p].i = l.r.c / 2;
                l.a[l.p].j = l.r.c / 2;
                l.a[l.p].b = l.n;
                l.a[l.p].h = l.n;
                l.a[l.p].f = l.n;
                break;
            }
            case 16: {
                l.a(l.t.c, l.t.d);
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].c = l.t.c;
                l.a[l.p].d = l.t.d;
                l.a[l.p].i = l.t.c;
                l.a[l.p].j = l.t.d;
                l.a[l.p].e = l.a[l.p].a - l.a[l.p].i / 2;
                l.a[l.p].f = l.a[l.p].b - l.a[l.p].j / 2;
                l.a[l.p].b = 1;
                break;
            }
            case 17: {
                l.a(l.s.c, l.s.d);
                l.a[l.p].b = l.n - l.s.d / 2;
                l.a[l.p].g = l.a[l.p].a;
                l.a[l.p].c = l.s.c;
                l.a[l.p].d = l.s.d;
                l.a[l.p].i = l.s.c;
                l.a[l.p].j = l.s.d;
                l.a[l.p].e = l.a[l.p].a - l.a[l.p].i / 2;
                l.a[l.p].f = l.a[l.p].b - l.a[l.p].j / 2;
                l.a[l.p].b = 1;
                break;
            }
            case 18: {
                l.a(l.u.c, l.u.d);
                l.a[l.p].c = l.u.c;
                l.a[l.p].d = l.u.d;
                l.a[l.p].i = l.u.c;
                l.a[l.p].j = l.u.c;
                break;
            }
            case 19: {
                l.a(l.v.c, l.v.d);
                l.a[l.p].c = l.v.c;
                l.a[l.p].d = l.v.d;
                l.a[l.p].i = 10;
                l.a[l.p].j = 10;
                l.a[l.p].b = l.n;
                l.a[l.p].h = l.n;
                l.a[l.p].f = l.n;
                break;
            }
            case 20: {
                l.a(l.w.c, l.w.d);
                l.a[l.p].c = l.w.c;
                l.a[l.p].d = l.w.d;
                l.a[l.p].i = l.w.c - 5;
                l.a[l.p].j = l.w.c - 5;
                l.a[l.p].e -= 5;
                l.a[l.p].f -= 5;
                break;
            }
            case 21: {
                l.a(l.y.c, l.y.d);
                l.a[l.p].c = l.y.c;
                l.a[l.p].d = l.y.d;
                l.a[l.p].i = l.y.c;
                l.a[l.p].j = l.y.c;
                break;
            }
            case 31: {
                l.a[l.p].a = 320 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].g = 320 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].b = l.n - l.B.d / l.B.a / 2;
                break;
            }
            case 32: {
                l.a[l.p].a = 280 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].g = 280 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].b = l.n - l.B.d / l.B.a / 2 + 8;
                break;
            }
            case 33: {
                l.a[l.p].a = 360 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].g = 360 + (FlippysFlyingFrenzy.a - 176) / 2;
                l.a[l.p].b = l.n - l.B.d / l.B.a / 2 + 8;
            }
        }
        ++p;
    }

    private static void a(int n, int n2) {
        l.a[l.p].a += n / 2;
        l.a[l.p].b += n2 / 2;
        l.a[l.p].e = l.a[l.p].a;
        l.a[l.p].f = l.a[l.p].b;
    }

    private static void d(int n) {
        c c2;
        if (a[n] != null && (l.a[n].a == 9 || l.a[n].a == 12 || l.a[n].a == 18 || l.a[n].a == 21 || l.a[n].a == 20 || l.a[n].a == 10) && (c2 = l.a(l.a[n].a, 90)) != null) {
            int n2 = c2.a - l.a[n].a;
            int n3 = 188 - l.a[n].b;
            if (n3 > 35) {
                if (n2 > -20 && n2 < 30) {
                    l.a[n].p = -1;
                    l.a[n].q = l.a[n].a;
                    l.a[n].r = l.a[n].b;
                }
                if (n2 < -50) {
                    l.a[n].p = 1;
                    l.a[n].q = l.a[n].a - l.E.a[2].getWidth();
                    l.a[n].r = l.a[n].b;
                }
                if (n2 >= -50 && n2 <= -20) {
                    l.a[n].p = 0;
                    l.a[n].q = l.a[n].a - l.E.a[1].getWidth() / 2;
                    l.a[n].r = l.a[n].b;
                }
                if (l.a[n].a == 9) {
                    l.a[n].r += l.o.d / l.o.a - 10;
                }
            }
        }
    }

    public static void a(int n, int n2, int n3, boolean bl) {
        if (!a.a(n2, n3) && n2 != -1 && FlippysFlyingFrenzy.a == null) {
            return;
        }
        if (n == 163 && a > 0) {
            --a;
        } else if (n == 163 && a == 0) {
            return;
        }
        if (n == 113 && b > 0) {
            --b;
        } else if (n == 113 && b == 0) {
            return;
        }
        if (n == 63 && e > 0) {
            --e;
        } else if (n == 63 && e == 0) {
            return;
        }
        if (n == 213 && f > 0) {
            --f;
        } else if (n == 213 && f == 0) {
            return;
        }
        if (n == 263 && d > 0) {
            --d;
        } else if (n == 263 && d == 0) {
            return;
        }
        if (n == 13 && c > 0) {
            --c;
        } else if (n == 13 && c == 0) {
            return;
        }
        if (n == 413 && g > 0) {
            --g;
        } else if (n == 413 && g == 0) {
            return;
        }
        int n4 = 0;
        if (n != 2) {
            if (!bl) {
                d = b;
                n4 = C++;
                C %= B;
            } else {
                d = c;
                n4 = D++;
                D %= 50;
            }
        } else {
            d = a;
            n4 = r++;
        }
        switch (n % 50) {
            case 0: {
                l.d[n4][0] = e.a.d[0] << 8;
                l.d[n4][1] = e.a.d[1] << 8;
                if (!d) {
                    l.d[n4][2] = 10 + Math.abs(e.a.a[4]);
                    l.d[n4][3] = 10 + Math.abs(e.a.b[4]);
                } else {
                    l.d[n4][2] = 1000 + Math.abs(l.a() % 3500);
                    l.d[n4][3] = Math.abs(l.a() % 1500);
                    d = false;
                }
                l.d[n4][4] = -1;
                if (e.a.a[4] < 0) {
                    l.d[n4][4] = 1;
                }
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = -1;
                break;
            }
            case 13: {
                l.d[n4][0] = e.a.d[0] << 8;
                l.d[n4][1] = e.a.d[1] << 8;
                if (!d) {
                    l.d[n4][2] = 10 + Math.abs(e.a.a[4]);
                    l.d[n4][3] = 10 + Math.abs(e.a.b[4]);
                } else {
                    l.d[n4][2] = 700 + Math.abs(l.a() % 3500);
                    l.d[n4][3] = Math.abs(l.a() % 1500);
                    d = false;
                }
                l.d[n4][4] = -1;
                if (e.a.a[4] < 0) {
                    l.d[n4][4] = 1;
                }
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = -1;
                if (!e) break;
                l.d[n4][2] = 0;
                l.d[n4][3] = 0;
                e = false;
                break;
            }
            case 17: {
                l.d[n4][0] = n2 << 8;
                l.d[n4][1] = n3 << 8;
                l.d[n4][2] = Math.abs(l.a() % 250);
                l.d[n4][3] = 500 + Math.abs(l.a() % 50);
                l.d[n4][4] = l.a() % 2;
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = l.a() % 2;
                break;
            }
            case 9: {
                l.d[n4][0] = n2 << 8;
                l.d[n4][1] = n3 << 8;
                l.d[n4][2] = 300 + Math.abs(l.a() % 1500);
                l.d[n4][3] = 3000 + Math.abs(l.a() % 3500);
                l.d[n4][4] = l.a() % 2;
                l.d[n4][6] = 3 + l.a() % 2;
                l.d[n4][7] = -1;
                break;
            }
            case 7: {
                int n5;
                l.d[n4][0] = n2 << 8;
                l.d[n4][1] = n3 << 8;
                int n6 = 10;
                if (n4 % 72 < 18) {
                    n6 = 7;
                } else if (n4 % 72 >= 18 && n4 % 72 < 36) {
                    n6 = 4;
                } else if (n4 % 72 >= 36 && n4 % 72 < 54) {
                    n6 = 2;
                }
                short s = k.a[n4 % 18 * 20];
                short s2 = k.a[(n4 % 18 * 20 + 90) % 360];
                if (s == 0) {
                    s = 1;
                }
                if (s2 == 0) {
                    s2 = 1;
                }
                l.d[n4][2] = Math.abs(s * n6);
                l.d[n4][3] = Math.abs(s2 * n6);
                l.d[n4][4] = n5 = s / Math.abs(s);
                l.d[n4][7] = n5 = s2 / Math.abs(s2);
                break;
            }
            case 6: {
                l.d[n4][0] = n2 << 8;
                l.d[n4][1] = n3 << 8;
                l.d[n4][2] = 700 + Math.abs(l.a() % 450);
                l.d[n4][3] = 300 + Math.abs(l.a() % 350);
                l.d[n4][4] = 1;
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = -1;
                break;
            }
            case 19: {
                l.d[n4][0] = l.a() % 7 - 5;
                l.d[n4][1] = l.a() % 7 - 5;
                l.d[n4][2] = 0;
                l.d[n4][3] = 0;
                l.d[n4][4] = 0;
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = -1;
                break;
            }
            case 1: {
                l.d[n4][0] = n2 == -1 ? e.a.d[0] << 8 : n2 << 8;
                l.d[n4][1] = n3 == -1 ? l.n << 8 : n3 << 8;
                l.d[n4][2] = Math.abs(l.a() % 100);
                l.d[n4][3] = 202 + Math.abs(l.a() % 50);
                l.d[n4][4] = l.a() % 2;
                l.d[n4][6] = 8 + l.a() % 6;
                l.d[n4][7] = -1;
                break;
            }
            case 2: {
                l.d[n4][1] = n3 - Math.abs(l.a() % 120) << 8;
                l.a(n2, d[n4]);
                l.d[n4][6] = 4 + l.a() % 3;
                l.d[n4][7] = -1;
                break;
            }
            case 3: {
                l.d[n4][0] = n2 == -1 ? e.a.d[0] << 8 : n2 << 8;
                l.d[n4][1] = n3 == -1 ? l.n - 4 << 8 : n3 << 8;
                l.d[n4][2] = 20 + Math.abs(l.a() % 64);
                l.d[n4][3] = 20 + Math.abs(l.a() % 64);
                l.d[n4][4] = l.a() % 2;
                l.d[n4][7] = l.a() % 2;
                break;
            }
            case 10: {
                l.d[n4][0] = n2 << 8;
                l.d[n4][1] = n3 << 8;
                l.d[n4][2] = Math.abs(l.a() % 100);
                l.d[n4][3] = 202 + Math.abs(l.a() % 50);
                l.d[n4][4] = l.a() % 2;
                l.d[n4][6] = 18 + l.a() % 6;
                l.d[n4][7] = -1;
                break;
            }
            case 11: {
                if (w != -1 || h.l <= 200) break;
                w = n4;
                l.d[n4][0] = e.a.d[0] + 6 << 8;
                l.d[n4][1] = l.n << 8;
                l.d[n4][6] = 0;
            }
        }
        l.d[n4][5] = n;
        l.d[n4][9] = 1;
        if (FlippysFlyingFrenzy.a != null) {
            l.d[n4][8] = e.e;
            if (n == 1 || n == 51 || n == 7) {
                int[] nArray = d[n4];
                nArray[8] = nArray[8] - Math.abs(l.a() % 30);
            }
            if (n == 101) {
                int[] nArray = d[n4];
                nArray[8] = nArray[8] - (15 + Math.abs(l.a() % 15));
                return;
            }
        } else {
            l.d[n4][8] = 0;
        }
    }

    private static void a(int n, int[] nArray) {
        nArray[0] = n + l.a() % 10 << 8;
        nArray[1] = l.n << 8;
        nArray[2] = Math.abs(n - nArray[0] >> 8) * 10;
        nArray[3] = 250 + Math.abs(l.a() % 120);
        nArray[4] = -1;
        if (nArray[0] > n) {
            nArray[4] = 1;
        }
    }

    public final void a(Graphics graphics) {
        this.d(graphics);
        this.a(graphics, b);
        this.a(graphics, a, x, y);
        if (f) {
            if (e.e - N > 30 && e.e % 20 < 7) {
                l.a(graphics, O, e.a.e[1], e.a.d[0], e.a.d[1], true, 10, true);
            }
            A.a(O - i - l.A.c / 2, e.a.e[1] - j - l.A.d / 2 + b[e.e % b.length]);
            A.a(graphics);
        }
    }

    public final void b(Graphics graphics) {
        if (e.a != null && e.a.a) {
            l.a(graphics, 75, null, e.a.f[0], e.a.f[1], e.a.g);
        }
        this.a(graphics, this.b, 0, this.b.length);
        this.a(graphics, c);
        if (FlippysFlyingFrenzy.a == null && e.n >= 100) {
            a.a(2, 2);
            a.a(graphics);
            l.a(graphics, "" + h.k, 2 + l.a.c - 4, 2, 1);
            l.b(graphics, 5, J, 5);
            l.a(graphics, "" + h.i, FlippysFlyingFrenzy.a - 6 * (l.V.c - 4) - 4, 2, 6);
        }
        this.c(graphics);
    }

    private static void b(Graphics graphics, int n, int n2, int n3) {
        int n4;
        int n5 = graphics.getClipX();
        int n6 = graphics.getClipY();
        int n7 = graphics.getClipWidth();
        int n8 = graphics.getClipHeight();
        int n9 = FlippysFlyingFrenzy.a / 2 - n * l.X.c / 2;
        for (n4 = 0; n4 < n; ++n4) {
            X.a(n9 + n4 * l.X.c, 2);
            X.a(graphics);
        }
        graphics.clipRect(n9, 2, e.a(n * l.W.c, e.b(n3, n2)), l.W.d);
        if (e.e - L >= 20 || e.e - L < 20 && e.e % 2 == 0) {
            for (n4 = 0; n4 < n; ++n4) {
                W.a(n9 + n4 * (l.W.c + 1), 2);
                W.a(graphics);
            }
        }
        graphics.setClip(n5, n6, n7, n8);
    }

    private void c(Graphics graphics) {
        for (int i2 = 0; i2 < this.f.length; i2 += 2) {
            this.J.g = this.f[i2];
            if (this.f[i2 + 1] - i * 2 < -this.J.a[this.f[i2]].getWidth()) {
                this.f[i2 + 1] = i * 2 + FlippysFlyingFrenzy.a + Math.abs(l.a() % FlippysFlyingFrenzy.a);
                this.f[i2] = Math.abs(l.a() % 2);
            }
            this.J.g = this.f[i2];
            this.J.a(this.f[i2 + 1] - i * 2, FlippysFlyingFrenzy.b - this.J.a[this.f[i2]].getHeight());
            this.J.a(graphics);
        }
    }

    private void a(Graphics graphics, c[] cArray, int n, int n2) {
        block28: for (int i2 = n; i2 < n + n2; ++i2) {
            if (cArray[i2] == null) continue;
            this.b.a = cArray[i2].a - (cArray[i2].c >> 1);
            this.b.b = cArray[i2].b - (cArray[i2].d >> 1);
            this.b.c = cArray[i2].c;
            this.b.d = cArray[i2].d;
            if (!cArray[i2].a(this.b)) continue;
            if (cArray[i2].p != -100) {
                if (cArray[i2].p == -1) {
                    l.E.g = 0;
                    E.a(cArray[i2].q - i, cArray[i2].r - j);
                    E.a(graphics);
                    l.F.g = 1;
                    F.a(l.E.e - l.F.a[l.F.g].getWidth() / 2, l.E.f - l.F.a[l.F.g].getHeight() / 2);
                    F.a(graphics);
                }
                if (cArray[i2].p == 1) {
                    l.E.g = 2;
                    E.a(cArray[i2].q - i, cArray[i2].r - j);
                    E.a(graphics);
                    l.F.g = 1;
                    F.a(l.E.e - l.F.a[l.F.g].getWidth() / 2 + l.E.a[2].getWidth(), l.E.f - l.F.a[l.F.g].getHeight() / 2);
                    F.a(graphics);
                }
                if (cArray[i2].p == 0) {
                    l.E.g = 1;
                    E.a(cArray[i2].q - i, cArray[i2].r - j);
                    E.a(graphics);
                    l.F.g = 1;
                    F.a(l.E.e - l.F.a[l.F.g].getWidth() / 2 + l.E.a[1].getWidth() / 2, l.E.f - l.F.a[l.F.g].getHeight() / 2);
                    F.a(graphics);
                }
            }
            int n3 = e.e - cArray[i2].m;
            switch (cArray[i2].a) {
                case 0: {
                    graphics.setColor(0);
                    graphics.fillArc(cArray[i2].a - i - cArray[i2].c / 2, cArray[i2].b - j - cArray[i2].d / 2, cArray[i2].c, cArray[i2].d, 0, 360);
                    continue block28;
                }
                case 101: {
                    l.r(graphics, cArray[i2].a - i, f - j);
                    continue block28;
                }
                case 1: {
                    l.l(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 2: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].c);
                    continue block28;
                }
                case 3: {
                    l.b(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].c, cArray[i2].d, cArray[i2], true);
                    continue block28;
                }
                case 15: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2], true);
                    continue block28;
                }
                case 4: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].c, cArray[i2].d, cArray[i2].g, 0);
                    continue block28;
                }
                case 5: {
                    l.g(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 19: {
                    l.j(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 16: {
                    if (cArray[i2].c) continue block28;
                    l.b(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 6: {
                    l.e(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 7: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].n, cArray[i2].c, cArray[i2].m, cArray[i2]);
                    continue block28;
                }
                case 13: {
                    if (!cArray[i2].a) continue block28;
                    l.k(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 8: {
                    l.m(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 9: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].k, cArray[i2].l, cArray[i2], true);
                    continue block28;
                }
                case 14: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b, cArray[i2].k, cArray[i2].l, cArray[i2]);
                    continue block28;
                }
                case 10: {
                    l.n(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 11: {
                    int n4 = 0;
                    if (cArray[i2].c && (n4 = e.e - cArray[i2].a[8]) > l.l.a - 1) {
                        n4 = l.l.a - 1;
                    }
                    l.l.g = n4;
                    l.d(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 12: {
                    l.c(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 18: {
                    l.a(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 17: {
                    l.f(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 20: {
                    l.i(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 21: {
                    l.h(graphics, cArray[i2].a, cArray[i2].b);
                    continue block28;
                }
                case 31: {
                    l.B.g = e.e - cArray[i2].m > 79 || e.m == 106 ? 0 : 1 + n3 / 10 % 2;
                    B.a(cArray[i2].a - i - l.B.c / 2, cArray[i2].b - j - l.B.d / l.B.a / 2);
                    B.a(graphics);
                    continue block28;
                }
                case 32: {
                    l.C.g = e.e - cArray[i2].m > 79 || e.m == 106 ? 0 : 1 + n3 / 10 % 2;
                    C.a(cArray[i2].a - i - l.C.c / 2, cArray[i2].b - j - l.C.d / l.C.a / 2);
                    C.a(graphics);
                    continue block28;
                }
                case 33: {
                    l.D.g = e.e - cArray[i2].m > 79 || e.m == 106 ? 0 : 1 + n3 / 10 % 2;
                    D.a(cArray[i2].a - i - l.D.c / 2, cArray[i2].b - j - l.D.d / l.D.a / 2);
                    D.a(graphics);
                }
            }
        }
    }

    public static void a(Graphics graphics, int n, int n2) {
        u.a(n - i - l.u.c / 2, n2 - j - l.u.d / 2);
        u.a(graphics);
    }

    private static c a(int n, int n2) {
        for (int i2 = 0; i2 < c.length; ++i2) {
            if (c[i2] == null || Math.abs(n - l.c[i2].a) >= n2) continue;
            return c[i2];
        }
        return null;
    }

    public static void b(Graphics graphics, int n, int n2) {
        int n3 = l.a() % 3;
        int n4 = 20 + n3;
        int n5 = 8 + n3;
        t.a(n - i - l.t.c / 2, n2 - j - l.t.d / 2);
        graphics.setColor(16753152);
        graphics.fillArc(n + l.t.c / 2 - i - 15, n2 - n5 / 2 - j + 3, n4, n5, 0, 360);
        graphics.setColor(16772433);
        graphics.fillArc(n + l.t.c / 2 - i - 15, n2 - n5 / 4 - j + 3, n4 / 2 + 3, n5 / 2, 0, 360);
        t.a(graphics);
    }

    public static void a(Graphics graphics, int n, int n2, c c2, boolean bl) {
        r.a(n - i - l.r.c / 2, n2 - j - l.r.d / 2);
        r.a(graphics);
        int n3 = l.r.c;
        int n4 = l.r.d;
        if (c2 != null) {
            n3 = c2.c;
            n4 = c2.d;
        }
        if (bl) {
            if (e == c2) {
                l.a(graphics, n, n2 + n4 / 2, e.a.c[0], e.a.c[1], true, 10, false);
                l.a(graphics, n - n3 / 2, n2, e.a.c[0], e.a.c[1], false, 10, false);
                l.a(graphics, n + n3 / 2, n2, e.a.c[0], e.a.c[1], false, 10, false);
            }
            if (f == c2) {
                l.a(graphics, n, n2 + n4 / 2, e.a.e[0], e.a.e[1], true, 10, false);
                l.a(graphics, n - n3 / 2, n2, e.a.e[0], e.a.e[1], false, 10, false);
                l.a(graphics, n + n3 / 2, n2, e.a.e[0], e.a.e[1], false, 10, false);
            }
        }
        if (e.e % 30 < 8) {
            l.a(graphics, n - 10, n2 - 5 - 5, n + 10, n2 - 5, false, 10, false);
        }
        if (e.e % 30 >= 6 && e.e % 30 < 11) {
            l.a(graphics, n, n2 + 8 - 5 - 5, n + 10, n2 - 5, false, 10, false);
        }
    }

    public static void c(Graphics graphics, int n, int n2) {
        l.m.g = e.e % l.m.a;
        m.a(n - i - l.m.c / 2, n2 - j - l.m.d / l.m.a / 2);
        m.a(graphics);
    }

    public static void d(Graphics graphics, int n, int n2) {
        l.a(n - i - l.l.c / 2, n2 - j - l.l.d / l.l.a / 2);
        l.a(graphics);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int n4, c c2, boolean bl) {
        o.a(n - 5 - i, n2 - 5 - j);
        l.o.g = e.e / 2 % l.o.a;
        o.a(graphics);
        int n5 = n3;
        int n6 = n4;
        if (g == c2 && bl && e.e % 2 == 0) {
            l.a(51, e.a.d[0], e.a.d[1], false);
        }
        graphics.setColor(255, 150 + Math.abs(l.a() % 105), 0);
        graphics.setStrokeStyle(0);
        if (l.a() > 0) {
            graphics.setStrokeStyle(1);
        }
        graphics.drawLine(n - i, n2 - j, n5 - i, n6 - j);
        graphics.drawLine(n - i + 1, n2 - j, n5 - i + 1, n6 - j);
        if (l.a() > 0) {
            graphics.setStrokeStyle(0);
            if (l.a() > 0) {
                graphics.setStrokeStyle(1);
            }
            graphics.setColor(255, 125 + Math.abs(l.a() % 55), 0);
            graphics.drawLine(n - i + 2, n2 - j, n5 - i + 2, n6 - j);
            graphics.drawLine(n - i - 1, n2 - j, n5 - i - 1, n6 - j);
        }
        graphics.setStrokeStyle(0);
        l.a(17, n5, n6, false);
        l.a(17, n5, n6, false);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int n4, c c2) {
        if (c2 == null || c2.n == -1) {
            q.a(n3 + l.p.c / 2 - i, n4 - 5 - 10 - j);
            q.a(graphics);
        }
        p.a(n3 - 5 - i, n4 - 5 - j);
        p.a(graphics);
        int n5 = n3;
        int n6 = n4;
        if (c2 == null || c2.n == -1) {
            graphics.setColor(4741120);
            graphics.drawLine(n - i, n2 - j, n5 - i, n6 - j);
            graphics.drawLine(n - i + 1, n2 - j, n5 - i + 1, n6 - j);
            p.a(n - 5 - i, n2 - 5 - j);
            p.a(graphics);
            return;
        }
        l.a(graphics, 100, c2, n3 + l.p.c, n4, -1);
        p.a(n - 5 - i, n2 - 5 - j);
        p.a(graphics);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, boolean bl, int n4, c c2) {
        if (n3 == -1) {
            e.a(n - i - l.e.c / 2, n2 - j - l.e.d / 2);
            e.a(graphics);
        }
        if (bl) {
            int n5 = 1 + (e.e - n4) / 16;
            if (n5 < 5) {
                l.f.g = n5;
                f.a(2 + n - i - l.e.c / 2, n2 - j - l.e.d / 2 - 10);
                f.a(graphics);
                return;
            }
            if (c2 != null) {
                if (c2.n == -1) {
                    b.a(6);
                    c2.n = e.e;
                }
                l.a(graphics, 75, c2, c2.a, c2.b, -1);
            }
        }
    }

    public static void e(Graphics graphics, int n, int n2) {
        b.a(n - i - l.b.c / 2, n2 - j - l.b.d / 2);
        b.a(graphics);
    }

    public static void f(Graphics graphics, int n, int n2) {
        graphics.setColor(0, 0, 0);
        s.a(n - i - l.s.c / 2, n2 - j - l.s.d / 2);
        s.a(graphics);
    }

    public static void g(Graphics graphics, int n, int n2) {
        c.a(n - i - l.c.c / 2, n2 - j - l.c.d / 2);
        c.a(graphics);
    }

    public static void h(Graphics graphics, int n, int n2) {
        y.a(n - i - l.y.c / 2, n2 - j - l.y.d / 2);
        y.a(graphics);
    }

    public static void i(Graphics graphics, int n, int n2) {
        w.a(n - i - l.w.c / 2, n2 - j - l.w.d / 2);
        x.a(l.w.e + 1, l.w.f + 3);
        l.x.g = e.e % l.x.a;
        x.a(graphics);
        w.a(graphics);
    }

    public static void j(Graphics graphics, int n, int n2) {
        v.a(n - i - l.v.c / 2, n2 - j - l.v.d / 2);
        v.a(graphics);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6) {
        graphics.setColor(255);
        i.a(n - i - n3 / 2, n2 - j - n4 / 2);
        i.a(graphics);
        graphics.setColor(4741120);
        l.a(graphics, n5 - (n3 >> 1) - i + 20, n6 - j, n - (n3 >> 1) - i + 20, n2 - (n4 >> 1) - j);
        l.a(graphics, n5 + (n3 >> 1) - i - 10, n6 - j, n + (n3 >> 1) - i - 10, n2 - (n4 >> 1) - j);
    }

    public static void b(Graphics graphics, int n, int n2, int n3, int n4, c c2, boolean bl) {
        graphics.setColor(0);
        graphics.setClip(0, n2 - j - n4 / 2 + n4 / 2, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        graphics.drawArc(n - i - n3 / 2, n2 - j - n4 / 2, n3, n4, 0, 360);
        graphics.drawArc(n - i - n3 / 2, n2 - j - n4 / 2 - 1, n3, n4, 0, 360);
        graphics.setClip(0, n2 - j - n4 / 2 + 9 + n4 / 2, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        graphics.drawArc(n - i - n3 / 2, n2 - j - n4 / 2 + 9, n3, n4, 0, 360);
        graphics.drawArc(n - i - n3 / 2, n2 - j - n4 / 2 - 1 + 9, n3, n4, 0, 360);
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        d.a(n - i - n3 / 2 - 31, n2 - j - n4 / 2 + l.d.d / 2 - 8);
        d.a(graphics);
        d.a(n - i + n3 / 2 - 4, n2 - j - n4 / 2 + l.d.d / 2 - 8);
        d.a(graphics);
        if (c == c2 && bl) {
            l.a(graphics, n, n2 + n4 / 2, e.a.c[0], e.a.c[1], true, 10, false);
            l.a(graphics, n - n3 / 2, n2, e.a.c[0], e.a.c[1], false, 10, false);
            l.a(graphics, n + n3 / 2, n2, e.a.c[0], e.a.c[1], false, 10, false);
        }
        if (d == c2 && bl) {
            l.a(graphics, n, n2 + n4 / 2, e.a.e[0], e.a.e[1], true, 10, false);
            l.a(graphics, n - n3 / 2, n2, e.a.e[0], e.a.e[1], false, 10, false);
            l.a(graphics, n + n3 / 2, n2, e.a.e[0], e.a.e[1], false, 10, false);
        }
    }

    public static void a(Graphics graphics, int n, int n2, int n3) {
        graphics.setColor(9620790);
        graphics.fillRect(n - i - n3 / 2 + l.g.c / 3, n2 - j - l.g.d / 2, n3 - l.g.c / 3 * 2, l.g.d);
        graphics.setColor(6713889);
        graphics.fillRect(n - i - n3 / 2 + l.g.c / 3, n2 - j - l.g.d / 2, n3 - l.g.c / 3 * 2, 5);
        l.g.g = 0;
        g.a(n - i - n3 / 2 - l.g.c + l.g.c / 3, n2 - j - l.g.d / 2);
        g.a(graphics);
        l.g.g = 1;
        g.a(n - i + n3 / 2 - l.g.c / 3, n2 - j - l.g.d / 2);
        g.a(graphics);
        h.a(l.g.e - 5, l.g.f - 17);
        h.a(graphics);
    }

    public static void k(Graphics graphics, int n, int n2) {
        l.n.g = a[e.e / 2 % a.length];
        l.n.a(n - i - l.n.c / 2, n2 - j - l.n.d / l.n.a / 2);
        l.n.a(graphics);
    }

    public static void l(Graphics graphics, int n, int n2) {
        j.a(n - i - l.j.c / 2, n2 - j + 5);
        j.a(graphics);
        for (int i2 = 0; i2 < 3; ++i2) {
            l.K.g = e.e / 2 % 3;
            l.K.b = i2 == 1 ? 2 : 0;
            K.a(n - i - i2 * l.K.c / 2, n2 - j);
            K.a(graphics);
        }
        l.o(graphics, n, n2);
    }

    public static void m(Graphics graphics, int n, int n2) {
        z.a(n - i, n2 - j + 3);
        z.a(graphics);
    }

    public static void n(Graphics graphics, int n, int n2) {
        k.a(n - i - l.k.c / 2, n2 - j - l.k.d / 2);
        int n3 = l.a() % 3;
        int n4 = 20 + n3;
        int n5 = 8 + n3;
        graphics.setColor(16753152);
        graphics.fillArc(l.k.e - n4 + 2, l.k.f - n5 / 2 + 3, n4, n5, 0, 360);
        graphics.setColor(16772433);
        graphics.fillArc(l.k.e - n4 / 2 - 3 + 2, l.k.f - n5 / 4 + 3, n4 / 2 + 3, n5 / 2, 0, 360);
        k.a(graphics);
    }

    private static void a(Graphics graphics, int n, c c2, int n2, int n3, int n4) {
        int n5 = c2 != null ? e.e - c2.n : e.e - n4;
        if (n5 == 1) {
            graphics.setColor(255, 255, 255);
            graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
            for (int i2 = 0; i2 < n / 3; ++i2) {
                l.a(51, n2 + l.a() % (n / 4), n3 + l.a() % (n / 5), true);
            }
            l.a(9, n2, n3, false);
            l.a(9, n2, n3, false);
            l.a(9, n2, n3, false);
            l.a(9, n2, n3, false);
        }
        if (n > n5 * 8) {
            graphics.setColor(255, 255, 0);
            graphics.fillTriangle(n2 - i, n3 - j - (n -= n5 * 8) / 6, n2 - i + n, n3 - j, n2 - i, n3 - j + n / 6);
            graphics.fillTriangle(n2 - i, n3 - j - n / 6, n2 - i - n, n3 - j, n2 - i, n3 - j + n / 6);
            graphics.fillTriangle(n2 - i - n / 6, n3 - j, n2 - i, n3 - j - n, n2 - i + n / 6, n3 - j);
        }
    }

    private static void a(Graphics graphics, int n, int n2, int n3, int n4) {
        graphics.drawLine(n - 1, n2 - 1, n3 - 1, n4 - 1);
        graphics.drawLine(n, n2, n3, n4);
        graphics.drawLine(n + 1, n2 - 1, n3 + 1, n4 - 1);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int n4, boolean bl, int n5, boolean bl2) {
        if (bl) {
            graphics.setColor(255, 255, 255);
            if (e.e % 2 == 0) {
                graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
            }
        }
        int n6 = n + (n3 - n) / 3 + FlippysFlyingFrenzy.a.nextInt() % n5;
        int n7 = n2 + (n4 - n2) / 3 + FlippysFlyingFrenzy.a.nextInt() % n5;
        int n8 = n3 - (n3 - n) / 3 + FlippysFlyingFrenzy.a.nextInt() % n5;
        int n9 = n4 - (n4 - n2) / 3 + FlippysFlyingFrenzy.a.nextInt() % n5;
        int n10 = l.a() % 255;
        int n11 = l.a() % 255;
        int n12 = l.a() % 255;
        graphics.setColor(0xFFFF00 + n10);
        graphics.drawLine(n - i + 1, n2 - j, n6 - i + 1, n7 - j);
        graphics.setColor(0xFFFF00 + n11);
        graphics.drawLine(n - i, n2 - j, n6 - i, n7 - j);
        graphics.setColor(0xFFFF00 + n12);
        graphics.drawLine(n - i - 1, n2 - j, n6 - i, n7 - j);
        graphics.setColor(0xFFFF00 + n12);
        graphics.drawLine(n6 - i + 1, n7 - j, n8 - i + 1, n9 - j);
        graphics.setColor(0xFFFF00 + n11);
        graphics.drawLine(n6 - i, n7 - j, n8 - i, n9 - j);
        graphics.setColor(0xFFFF00 + n10);
        graphics.drawLine(n6 - i - 1, n7 - j, n8 - i - 1, n9 - j);
        graphics.setColor(0xFFFF00 + n11);
        graphics.drawLine(n8 - i + 1, n9 - j, n3 - i + 1, n4 - j);
        graphics.setColor(0xFFFF00 + n10);
        graphics.drawLine(n8 - i, n9 - j, n3 - i, n4 - j);
        graphics.setColor(0xFFFF00 + n12);
        graphics.drawLine(n8 - i - 1, n9 - j, n3 - i - 1, n4 - j);
        if (bl2) {
            l.a(graphics, n6, n7, n6 + 10, n7 + 10, false, n5, false);
            l.a(graphics, n8, n9, n8 - 10, n9 + 10, false, n5, false);
        }
    }

    private c a(int n, int n2, int n3, int n4, c c2) {
        for (int i2 = x; i2 < x + y; ++i2) {
            if (a[i2] == null || l.a[i2].a != n4 && (n4 != -1 || !l.a[i2].a || c2 == a[i2])) continue;
            int n5 = Math.abs(l.a[i2].a - n);
            int n6 = Math.abs(l.a[i2].b - n2);
            int n7 = l.a[i2].c / 2 + n3;
            if (l.a(n5, n6) >= n7 * n7) continue;
            return a[i2];
        }
        return null;
    }

    public final void a(int[][] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int[] nArray2 = nArray[i2];
            if (nArray2[9] == 0) continue;
            switch (nArray2[5] % 50) {
                case 0: {
                    this.b.a = (nArray2[0] >> 8) - (nArray2[6] >> 1);
                    this.b.b = (nArray2[1] >> 8) - (nArray2[6] >> 1);
                    this.b.c = nArray2[6];
                    this.b.d = nArray2[6];
                    if (this.a(this.b)) {
                        nArray2[4] = -100;
                        nArray2[2] = 0;
                        nArray2[3] = 0;
                        if (nArray2[6] < 15) {
                            nArray2[6] = nArray2[6] + 1;
                            nArray2[1] = nArray2[1] + 256;
                        }
                    }
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] - nArray2[3] / 4;
                        break;
                    }
                    if (nArray2[3] < 200 && nArray2[7] == -1) {
                        nArray2[7] = 1;
                        break;
                    }
                    if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 4;
                        break;
                    }
                    if (nArray2[3] != 0) {
                        nArray2[6] = nArray2[6] * 2;
                    }
                    nArray2[2] = 0;
                    nArray2[3] = 0;
                    if (nArray2[6] >= 30) break;
                    nArray2[6] = nArray2[6] + 1;
                    break;
                }
                case 13: {
                    this.b.a = (nArray2[0] >> 8) - (nArray2[6] >> 1);
                    this.b.b = (nArray2[1] >> 8) - (nArray2[6] >> 1);
                    this.b.c = nArray2[6];
                    this.b.d = nArray2[6];
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] - nArray2[3] / 4;
                        break;
                    }
                    if (nArray2[3] < 200 && nArray2[7] == -1) {
                        nArray2[7] = 1;
                        break;
                    }
                    if (this.a(this.b)) {
                        nArray2[4] = -100;
                        nArray2[2] = 0;
                        nArray2[3] = 0;
                        if (nArray2[6] >= 30) break;
                        nArray2[6] = nArray2[6] + 1;
                        nArray2[1] = nArray2[1] + 256;
                        break;
                    }
                    if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 4;
                        break;
                    }
                    if (nArray2[1] >> 8 >= n) {
                        nArray2[2] = 0;
                        nArray2[3] = 0;
                        break;
                    }
                    if (nArray2[3] != 0) {
                        nArray2[6] = nArray2[6] * 2;
                    }
                    nArray2[2] = 0;
                    nArray2[3] = 0;
                    if (nArray2[6] >= 30) break;
                    nArray2[6] = nArray2[6] + 1;
                    break;
                }
                case 1: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (e.e - nArray2[8] > 35) {
                        nArray[i2][9] = 0;
                        break;
                    }
                    if (nArray2[3] < 200 || nArray2[7] != -1) break;
                    nArray2[1] = nArray2[1] - nArray2[3];
                    nArray2[3] = nArray2[3] + nArray2[3] / 64;
                    break;
                }
                case 10: {
                    if (e.e - nArray2[8] >= 149 && this.b) {
                        if (g.f == Integer.MAX_VALUE) {
                            g.a();
                        }
                        b.a(2);
                    }
                    if (e.e - nArray2[8] > 155 && this.b || nArray2[1] >> 8 < -l) {
                        nArray[i2][9] = 0;
                        break;
                    }
                    if (e.e - nArray2[8] <= 65 || e.e - nArray2[8] >= 149 && this.b) break;
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] < 200 || nArray2[7] != -1) break;
                    nArray2[1] = nArray2[1] - nArray2[3];
                    nArray2[3] = nArray2[3] + nArray2[3] / 64;
                    break;
                }
                case 3: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (e.e - nArray2[8] > 25) {
                        nArray[i2][9] = 0;
                        break;
                    }
                    nArray2[1] = nArray2[1] - nArray2[3] * nArray2[7];
                    break;
                }
                case 17: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] - nArray2[3] / 4;
                    } else if (nArray2[3] < 200 && nArray2[7] == -1) {
                        nArray2[7] = 1;
                    } else if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 16;
                    }
                    if (e.e - nArray2[8] <= 15) break;
                    nArray[i2][9] = 0;
                    break;
                }
                case 7: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                        nArray2[2] = nArray2[2] - nArray2[2] / 32;
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] - nArray2[3] / 12;
                        break;
                    }
                    if (nArray2[3] < 200 && nArray2[7] == -1) {
                        nArray2[7] = 1;
                        break;
                    }
                    if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 32;
                        break;
                    }
                    if (nArray2[1] >> 8 < n) break;
                    nArray[i2][9] = 0;
                    break;
                }
                case 6: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 64;
                    } else if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 4;
                    }
                    if (e.e - nArray2[8] <= 10) break;
                    l.a(51, nArray2[0] >> 8, nArray2[1] >> 8, false);
                    nArray[i2][9] = 0;
                    break;
                }
                case 19: {
                    if (nArray[i2][5] == 69 || e.e - nArray2[8] <= 15) break;
                    if (nArray[i2][5] == 19) {
                        l.a(51, e.a.d[0] + nArray2[0], e.a.d[1] + nArray2[1], true);
                    }
                    nArray[i2][9] = 0;
                    break;
                }
                case 11: {
                    if (w != i2 || w == -1) break;
                    if (e.a.c) {
                        int[] nArray3 = nArray[w];
                        nArray3[6] = nArray3[6] + 4;
                        break;
                    }
                    w = -1;
                    break;
                }
                case 9: {
                    if (nArray2[2] != 0) {
                        nArray2[0] = nArray2[4] > 0 ? nArray2[0] - nArray2[2] : nArray2[0] + nArray2[2];
                    }
                    if (nArray2[3] >= 200 && nArray2[7] == -1) {
                        nArray2[1] = nArray2[1] - nArray2[3];
                        nArray2[3] = nArray2[3] - nArray2[3] / 4;
                    } else if (nArray2[3] < 200 && nArray2[7] == -1) {
                        nArray2[7] = 1;
                    } else if (nArray2[1] >> 8 < n) {
                        nArray2[1] = nArray2[1] + nArray2[3];
                        nArray2[3] = nArray2[3] + nArray2[3] / 4;
                    }
                    if (e.e - nArray2[8] > 35) {
                        nArray[i2][9] = 0;
                        break;
                    }
                    if (e.e % 2 != 0) break;
                    l.a(101, nArray2[0] >> 8, nArray2[1] >> 8, false);
                }
            }
            if ((nArray2[0] >> 8) + nArray2[6] < l.a.a && nArray2[5] != 19 && nArray2[5] != 69 && nArray2[5] != 11) {
                nArray[i2][9] = 0;
            }
            if (nArray2[5] != 11 || (nArray2[0] >> 8) + nArray2[6] >= l.a.a) continue;
            nArray[i2][9] = 0;
        }
    }

    public static void a() {
        for (int i2 = 0; i2 < a.length; ++i2) {
            int[] nArray = a[i2];
            if (nArray[2] != 0) {
                nArray[0] = nArray[4] > 0 ? nArray[0] - nArray[2] : nArray[0] + nArray[2];
                nArray[2] = nArray[2] - nArray[2] / 32;
            }
            if (nArray[1] >> 8 <= 130) {
                nArray[1] = FlippysFlyingFrenzy.b - 20 << 8;
                l.a(nArray[0] >> 8, nArray);
                nArray[8] = e.e;
                nArray[6] = 5 + l.a() % 3;
                continue;
            }
            if (nArray[3] < 200 || nArray[7] != -1) continue;
            nArray[1] = nArray[1] - nArray[3];
            nArray[3] = nArray[3] + nArray[3] / 8;
        }
    }

    public final void a(Graphics graphics, int[][] nArray) {
        block19: for (int i2 = 0; i2 < nArray.length; ++i2) {
            int[] nArray2 = nArray[i2];
            if (nArray2[9] == 0) continue;
            this.b.a = (nArray2[0] >> 8) - (nArray2[6] >> 1);
            this.b.b = (nArray2[1] >> 8) - (nArray2[6] >> 1);
            this.b.c = nArray2[6];
            this.b.d = nArray2[6];
            if (!this.b.a(a) && nArray2[5] != 19 && nArray2[5] != 69 && nArray2[5] != 11) continue;
            int n = e.e - nArray2[8];
            switch (nArray2[5]) {
                case 0: {
                    graphics.setColor(0xFF0000);
                    int n2 = nArray2[6];
                    if (nArray2[6] > 6) {
                        n2 >>= 1;
                    }
                    if (nArray2[4] == -100) {
                        graphics.fillArc((nArray2[0] >> 8) - i - (n2 >> 1), (nArray2[1] >> 8) - j - (nArray2[6] >> 1), n2, nArray2[6], 0, 360);
                        continue block19;
                    }
                    graphics.fillArc((nArray2[0] >> 8) - i - (nArray2[6] >> 1), (nArray2[1] >> 8) - j - (n2 >> 1), nArray2[6], n2, 0, 360);
                    continue block19;
                }
                case 13: 
                case 63: 
                case 113: 
                case 163: 
                case 213: 
                case 263: 
                case 313: 
                case 363: 
                case 463: {
                    l.T.g = (nArray2[5] - 13) / 50;
                    if (nArray2[5] == 463) {
                        l.T.g += nArray2[8] % 3;
                    }
                    graphics.setColor(0xFF0000);
                    if (nArray2[4] == -100) {
                        graphics.fillArc((nArray2[0] >> 8) - i - (l.T.a[l.T.g].getWidth() >> 1), (nArray2[1] >> 8) - j - (nArray2[6] >> 1), l.T.a[l.T.g].getWidth(), nArray2[6], 0, 360);
                    }
                    T.a((nArray2[0] >> 8) - i - l.T.a[l.T.g].getWidth() / 2, (nArray2[1] >> 8) - j - l.T.a[l.T.g].getHeight() / 2 + (nArray2[6] >> 1));
                    T.a(graphics);
                    continue block19;
                }
                case 413: {
                    h.a[h.n].a((nArray2[0] >> 8) - i - h.a[h.n].c / 2, (nArray2[1] >> 8) - j - h.a[h.n].d / h.a[h.n].a / 2 + (nArray2[6] >> 1));
                    h.a[h.n].a(graphics);
                    continue block19;
                }
                case 9: {
                    graphics.setColor(0xFFFF00);
                    int n3 = nArray2[6];
                    if (nArray2[6] > 6) {
                        n3 >>= 1;
                    }
                    graphics.fillRect((nArray2[0] >> 8) - i - (nArray2[6] >> 1), (nArray2[1] >> 8) - j - (n3 >> 1), nArray2[6], n3);
                    continue block19;
                }
                case 10: {
                    if (n < 149 || !this.b) {
                        l.O.g = (e.e - nArray2[8]) / 20;
                        O.a((nArray2[0] >> 8) - i - (l.O.c >> 1), (nArray2[1] >> 8) - j - (l.O.d / 4 >> 1));
                        O.a(graphics);
                        continue block19;
                    }
                    l.R.g = (n - 149) / 2;
                    R.a((nArray2[0] >> 8) - i - (l.R.c >> 1), (nArray2[1] >> 8) - j - (l.R.d / 4 >> 1));
                    R.a(graphics);
                    continue block19;
                }
                case 60: {
                    if (n < 149 || !this.b) {
                        l.P.g = (e.e - nArray2[8]) / 20;
                        P.a((nArray2[0] >> 8) - i - (l.P.c >> 1), (nArray2[1] >> 8) - j - (l.P.d / 4 >> 1));
                        P.a(graphics);
                        continue block19;
                    }
                    l.R.g = (n - 149) / 2;
                    R.a((nArray2[0] >> 8) - i - (l.R.c >> 1), (nArray2[1] >> 8) - j - (l.R.d / 4 >> 1));
                    R.a(graphics);
                    continue block19;
                }
                case 110: {
                    if (n < 149 || !this.b) {
                        l.Q.g = (e.e - nArray2[8]) / 20;
                        Q.a((nArray2[0] >> 8) - i - (l.Q.c >> 1), (nArray2[1] >> 8) - j - (l.Q.d / 4 >> 1));
                        Q.a(graphics);
                        continue block19;
                    }
                    l.R.g = (n - 149) / 2;
                    R.a((nArray2[0] >> 8) - i - (l.R.c >> 1), (nArray2[1] >> 8) - j - (l.R.d / 4 >> 1));
                    R.a(graphics);
                    continue block19;
                }
                case 1: {
                    l.M.g = (e.e - nArray2[8]) / 10;
                    M.a((nArray2[0] >> 8) - i - (l.M.c >> 1), (nArray2[1] >> 8) - j - 10);
                    M.a(graphics);
                    continue block19;
                }
                case 67: {
                    int n4 = (e.e - nArray2[8]) / 2 % l.U.a * 2;
                    if (n4 > l.U.a) {
                        n4 = l.U.a * 2 - n4;
                    }
                    l.U.g = n4;
                    U.a((nArray2[0] >> 8) - i - (l.M.c >> 1), (nArray2[1] >> 8) - j - 10);
                    U.a(graphics);
                    continue block19;
                }
                case 51: {
                    l.N.g = (e.e - nArray2[8]) / 10;
                    N.a((nArray2[0] >> 8) - i - (l.N.c >> 1), (nArray2[1] >> 8) - j - 10);
                    N.a(graphics);
                    continue block19;
                }
                case 101: {
                    l.N.g = (e.e - nArray2[8]) / 10;
                    N.a((nArray2[0] >> 8) - i - (l.N.c >> 1), (nArray2[1] >> 8) - j - 10);
                    N.a(graphics);
                    continue block19;
                }
                case 3: {
                    if (n < 22) {
                        l.S.g = n / 12;
                    } else {
                        if (n == 22 || n == 23) {
                            l.S.g = 2;
                        }
                        if (n == 24 || n == 25) {
                            l.S.g = 3;
                        }
                    }
                    S.a((nArray2[0] >> 8) - i - (l.S.c >> 1), (nArray2[1] >> 8) - j - 10);
                    S.a(graphics);
                    continue block19;
                }
                case 11: {
                    graphics.setColor(255, 0, 0);
                    graphics.fillRoundRect((nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j, nArray2[6], 5, 6, 6);
                    continue block19;
                }
                case 6: {
                    l.L.g = l.L.a - (e.e - nArray2[8]) / 3;
                    L.a((nArray2[0] >> 8) - i - (nArray2[6] >> 1), (nArray2[1] >> 8) - j - (nArray2[6] >> 1));
                    L.a(graphics);
                    continue block19;
                }
                case 17: {
                    graphics.setColor(255, 255 - n * 3, 0);
                    if (l.a() > 0) {
                        l.a(graphics, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j + 2);
                        continue block19;
                    }
                    graphics.drawLine((nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j + 2);
                    continue block19;
                }
                case 7: {
                    graphics.setColor(150 + n * 15 % 105, 150 + n * 15 % 105, 255);
                    if (l.a() > 0) {
                        l.a(graphics, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j + 2);
                        continue block19;
                    }
                    graphics.drawLine((nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j, (nArray2[0] >> 8) - i, (nArray2[1] >> 8) - j + 2);
                    continue block19;
                }
                case 19: {
                    l.L.b = 3;
                    l.L.g = (e.e - nArray2[8]) / 2 % 3;
                    L.a(e.a.d[0] + nArray2[0] - i - (nArray2[6] >> 1), e.a.d[1] + nArray2[1] - j - (nArray2[6] >> 1));
                    L.a(graphics);
                    l.L.b = 0;
                }
            }
        }
    }

    private static void o(Graphics graphics, int n, int n2) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            int[] nArray = a[i2];
            l.L.g = (e.e - nArray[8]) / 7;
            L.a(n + (nArray[0] >> 8) - i - (nArray[6] >> 1), (nArray[1] >> 8) - j - (nArray[6] >> 1) - (l.n - n2));
            L.a(graphics);
        }
    }

    private void d(Graphics graphics) {
        int n = 0;
        while (n * this.H.c < FlippysFlyingFrenzy.a) {
            this.H.a(n * this.H.c, v - j);
            this.H.a(graphics);
            ++n;
        }
        for (n = 0; n < this.c.length; n += 4) {
            this.G.g = this.c[n];
            this.G.a(this.c[n + 1] - this.I, this.c[n + 2] + 104 - j);
            this.G.a(graphics);
        }
        for (n = 0; n < this.c.length; ++n) {
            this.c[n].a((a[n] - this.I) % (FlippysFlyingFrenzy.a + 100), c - j);
            this.c[n].a(graphics);
            this.c[n].e += FlippysFlyingFrenzy.a + 100;
            this.c[n].a(graphics);
        }
        this.b[0].a(-this.H % this.b[0].c, a - j);
        this.b[0].a(graphics);
        this.b[0].e += this.b[0].c;
        this.b[0].a(graphics);
        graphics.setColor(6607805);
        graphics.fillRect(0, a + this.b[0].d - j, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b - a + j);
        l.p(graphics, (a[0] - this.H) % (FlippysFlyingFrenzy.a + 100), d - j);
        l.p(graphics, (a[0] - this.H) % (FlippysFlyingFrenzy.a + 100) + FlippysFlyingFrenzy.a + 100, d - j);
        l.p(graphics, (a[1] + 40 - this.H) % (FlippysFlyingFrenzy.a + 100), d - j);
        l.p(graphics, (a[1] + 40 - this.H) % (FlippysFlyingFrenzy.a + 100) + FlippysFlyingFrenzy.a + 100, d - j);
        graphics.setColor(13218772);
        graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, s - j);
        this.a[0].a(-this.H % this.a[0].c, s - j);
        this.a[0].a(graphics);
        this.a[0].e += this.a[0].c;
        this.a[0].a(graphics);
        l.q(graphics, (a[0] + 50 - this.G) % (FlippysFlyingFrenzy.a + 100), e - j);
        l.q(graphics, (a[0] + 50 - this.G) % (FlippysFlyingFrenzy.a + 100) + FlippysFlyingFrenzy.a + 100, e - j);
        l.q(graphics, (a[1] + 40 + 50 - this.G) % (FlippysFlyingFrenzy.a + 100), e - j);
        l.q(graphics, (a[1] + 40 + 50 - this.G) % (FlippysFlyingFrenzy.a + 100) + FlippysFlyingFrenzy.a + 100, e - j);
        for (n = 0; n < this.d.length; n += 4) {
            this.I.g = e.e % 5;
            this.I.a(this.d[n] - i, this.d[n + 1] - j);
            this.I.a(graphics);
        }
        graphics.setColor(7644857);
        graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, t - j);
        this.a[1].a(-this.G % this.a[1].c, t - j);
        this.a[1].a(graphics);
        this.a[1].e += this.a[1].c;
        this.a[1].a(graphics);
        this.b[1].a(-this.G % this.b[1].c, b - j);
        this.b[1].a(graphics);
        this.b[1].e += this.b[1].c;
        this.b[1].a(graphics);
        graphics.setColor(8182218);
        graphics.fillRect(0, b + this.b[1].d - j, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b - b + j);
        this.a(graphics, c, z, this.A);
        graphics.setColor(0x337973);
        graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, u - j);
        this.a[2].a(-i % this.a[2].c, u - j);
        this.a[2].a(graphics);
        this.a[2].e += this.a[2].c;
        this.a[2].a(graphics);
        for (n = 0; n < this.e.length; n += 3) {
            if (this.e[n + 1] - i < -this.e[this.e[n]].c) {
                this.e[n + 1] = i + FlippysFlyingFrenzy.a + Math.abs(l.a() % FlippysFlyingFrenzy.a);
                this.e[n + 2] = l.a() % 10;
                this.e[n] = Math.abs(l.a() % 2);
            }
            this.e[this.e[n]].a(this.e[n + 1] - i, this.e[n + 2] + 208 - 20 - j);
            this.e[this.e[n]].a(graphics);
        }
    }

    public final void b(int n) {
        if (k < i && a) {
            this.K = i;
            this.K -= (i - k) / 4;
            a = this.K << 8;
            if (i - k < 4) {
                i = k;
            }
            if (k == i) {
                a = false;
            }
        }
        i = this.K;
        if (!a) {
            a += (long)n;
        }
        l.a.a = i = (int)(a >> 8);
        l.a.b = j;
        this.K = i;
        if (e.a != null && e.a.a && e.e - e.a.g < 10) {
            int n2 = k.a[k.a.length / 4 + (e.e - e.a.g) * 4 + 50] / 50;
            if (e.e % 2 == 0) {
                i -= n2;
                return;
            }
            i += n2;
        }
    }

    public final void b() {
        int n;
        if (h.j > 2) {
            h.i += h.j / 3;
            h.j -= h.j / 3;
        } else {
            h.i += h.j;
            h.j = 0;
        }
        if (i > h) {
            h.i += h.j;
            h.j = 0;
            e.c();
        }
        if (f) {
            if (O > e.a.e[0] + 20 + l.A.c) {
                O -= (O - (e.a.e[0] + 20 + l.A.c)) / 8;
            } else {
                O = e.a.e[0] + 20 + l.A.c;
                if (e.e - N > 30 && e.m == 0 && e.e % 20 < 7) {
                    if (e.e % 20 == 0) {
                        h.j += 200;
                    }
                    k.a(100, e.e);
                    b.a(8);
                }
            }
        }
        this.G = i >> 1;
        this.H = i >> 2;
        this.I = i >> 3;
        for (n = 0; n < this.c.length; n += 4) {
            if (this.c[n + 1] - this.I < -this.G.a[this.c[n]].getWidth()) {
                this.c[n + 1] = this.I + FlippysFlyingFrenzy.a;
                this.c[n + 2] = l.a() % 10;
                this.c[n] = Math.abs(l.a() % 3);
                continue;
            }
            int n2 = n + 1;
            this.c[n2] = this.c[n2] - this.c[n + 3];
        }
        for (n = 0; n < this.d.length; n += 4) {
            if (this.d[n] - i < 0 || this.d[n] - i > FlippysFlyingFrenzy.a || this.d[n + 1] > l.n) {
                this.d[n] = i + Math.abs(l.a() % FlippysFlyingFrenzy.a);
                this.d[n + 2] = l.a() % 4;
                this.d[n + 1] = Math.abs(l.a() % 40);
                this.d[n + 3] = 1 + Math.abs(l.a() % 3);
            }
            int n3 = n;
            this.d[n3] = this.d[n3] + this.d[n + 2];
            int n4 = n + 1;
            this.d[n4] = this.d[n4] + this.d[n + 3];
        }
        if (c[z] != null && l.c[l.z].a < i - 100) {
            ++z;
        }
        this.h();
        if (!e.b && e.m == 0) {
            this.g();
        }
        this.f();
        this.a(b);
        this.a(c);
        l.a();
        if (e.a != null && e.a.c && e.e % 2 == 0) {
            l.a(1, -1, -1, false);
        }
        if (l < 0 && (j >= Math.abs(m) + Math.abs(l) || j == 0)) {
            this.E *= -1;
        }
        if (h.l > 200 && e.e % 20 == 0) {
            l.a(0, -1, -1, false);
        }
    }

    private void f() {
        if (a) {
            return;
        }
        int n = x;
        while (n < x + y) {
            if (a[n] != null) {
                switch (l.a[n].a) {
                    case 4: {
                        if (l.a[n].a <= i - 100 || l.a[n].a >= i + 176 + 50) break;
                        l.c(a[n]);
                        break;
                    }
                    case 7: {
                        if (l.a[n].a < i - 50) break;
                        this.d(a[n]);
                        break;
                    }
                    case 16: {
                        if (l.a[n].a < i - 50 || !a[n].a(a)) break;
                        l.a(a[n]);
                        break;
                    }
                    case 11: {
                        if (l.a[n].a < i - 50) break;
                        l.f(a[n]);
                        break;
                    }
                    case 13: {
                        if (l.a[n].a < i - 50 || !a[n].a(a)) break;
                        l.b(a[n]);
                        break;
                    }
                    case 2: {
                        if (Math.abs(FlippysFlyingFrenzy.a.nextInt() % 100) >= 5) break;
                        l.a(3, l.a[n].a + FlippysFlyingFrenzy.a.nextInt() % 25, l.a[n].b, true);
                        break;
                    }
                    case 21: {
                        if (e.e % 6 != 0) break;
                        l.a(1, l.a[n].a, l.a[n].b, true);
                        break;
                    }
                    case 12: {
                        if (e.e % 8 != 0) break;
                        l.a(51, l.a[n].a + 7, l.a[n].b, true);
                        break;
                    }
                    case 8: {
                        l.a(6, l.a[n].a, l.a[n].b, false);
                    }
                }
                if (l.a[n].a + l.a[n].c < l.a.a - 45 && n == h[1]) {
                    J = 0;
                }
                if ((l.a[n].g + l.a[n].c < l.a.a - 100 && l.a[n].a != 7 || l.a[n].g + l.a[n].c < l.a.a - 250 && l.a[n].a == 7) && n == x) {
                    ++x;
                }
            }
            ++n;
        }
    }

    private static void a(c c2) {
        if (c2.a < i + FlippysFlyingFrenzy.a + 10 && !c2.b) {
            c2.b = true;
            c2.m = e.e;
        }
        if (c2.b) {
            c2.a -= 4;
            c2.e -= 4;
        }
    }

    private static void b(c c2) {
        if (c2.m == 0) {
            c2.m = Math.abs(FlippysFlyingFrenzy.a.nextInt());
        }
        byte by = b[(e.e + c2.m) % b.length];
        c2.a -= 2;
        c2.b -= by;
        c2.e -= 2;
        c2.f -= by;
    }

    private boolean a(c c2) {
        for (int i2 = z; i2 < z + this.A; ++i2) {
            if (c[i2] == null || !c[i2].b(c2)) continue;
            return true;
        }
        return false;
    }

    private static void e(int n) {
        k.a(100, e.e);
        if (!e.a.a) {
            o = e.e;
            h.j += a[l.a[n].a] / 6;
            if ((h.l += b[l.a[n].a] / 6) > h.g[h.m] && h.m < h.g.length - 2) {
                ++h.m;
            }
            if (h[h.length - 1] != n) {
                l.h[0] = h[1];
                l.h[1] = n;
                if (++J > 2) {
                    L = e.e;
                    h.j += J * 20;
                }
            }
            if (h.m > 0 && h.l < h.g[h.g.length - 1] && Math.abs(FlippysFlyingFrenzy.a.nextInt() % 100) < 5) {
                d = true;
                l.a(463, -1, -1, false);
            }
            if (h.l > h.g[0]) {
                if (h.l < h.g[1]) {
                    d = true;
                    l.a(113, -1, -1, false);
                    if (c > 1) {
                        d = true;
                        l.a(13, -1, -1, false);
                    }
                }
                if (h.l < h.g[1]) {
                    Math.abs(FlippysFlyingFrenzy.a.nextInt() % 100);
                }
                if (h.l > M) {
                    h.a();
                    l.a(413, -1, -1, true);
                }
            }
        }
    }

    public static void c() {
        int n;
        for (n = 0; n < b.length; ++n) {
            if (b[n] != null) {
                l.b[n][9] = 0;
                l.b[n][8] = 0;
                l.b[n][7] = 0;
                l.b[n][6] = 0;
                l.b[n][5] = 0;
                l.b[n][4] = 0;
                l.b[n][3] = 0;
                l.b[n][2] = 0;
                l.b[n][1] = 0;
                l.b[n][0] = 0;
                continue;
            }
            System.out.println("PARTICLE NULL");
        }
        for (n = 0; n < c.length; ++n) {
            if (c[n] != null) {
                l.c[n][9] = 0;
                l.c[n][8] = 0;
                l.c[n][7] = 0;
                l.c[n][6] = 0;
                l.c[n][5] = 0;
                l.c[n][4] = 0;
                l.c[n][3] = 0;
                l.c[n][2] = 0;
                l.c[n][1] = 0;
                l.c[n][0] = 0;
                continue;
            }
            System.out.println("PARTICLE NULL");
        }
    }

    public static void d() {
        N = -1;
        f = false;
        O = -1;
        w = -1;
        l.c();
        z = 0;
        int n = x;
        while (n < x + y) {
            if (a[n] != null && l.a[n].a == 4 && l.a[n].b) {
                l.a[n].b = false;
                l.a[n].b = 20;
                l.a[n].a = l.a[n].g + 80;
                l.a[n].f = l.a[n].b;
                l.a[n].e = l.a[n].a;
                l.a[n].m = 0;
            } else if (a[n] != null && l.a[n].a == 13) {
                l.a[n].b = l.a[n].h;
                l.a[n].a = l.a[n].g;
                l.a[n].f = l.a[n].h;
                l.a[n].e = l.a[n].g;
            } else if (a[n] != null && l.a[n].a + l.a[n].c < l.a.a && n == x) {
                ++x;
            }
            ++n;
        }
        k = i - 300;
        if (k < 0) {
            k = 0;
        }
        while (c[z] != null && l.c[l.z].a < k - 50) {
            ++z;
        }
        a = true;
        L = -1;
        J = 0;
        l.h[0] = -2;
        l.h[1] = -2;
    }

    private void g() {
        if (FlippysFlyingFrenzy.a != null || a) {
            return;
        }
        block29: for (int i2 = x; i2 < x + y; ++i2) {
            int n;
            int n2;
            int n3;
            if (a[i2] == null || !a[i2].a(a) && l.a[i2].a != 9) continue;
            if (l.a[i2].b == 0) {
                boolean bl;
                n3 = Math.abs(l.a[i2].e - e.a.d[0]);
                n2 = Math.abs(l.a[i2].f - e.a.d[1]);
                n = l.a[i2].i / 2 + e.a.e;
                boolean bl2 = l.a(n3, n2) < n * n;
                n3 = Math.abs(l.a[i2].e - e.a.e[0]);
                n2 = Math.abs(l.a[i2].f - e.a.e[1]);
                n = l.a[i2].i / 2 + e.a.f;
                boolean bl3 = bl = l.a(n3, n2) < n * n;
                if (!bl2 && !bl) continue;
                switch (l.a[i2].a) {
                    case 0: {
                        if (!bl2) break;
                        l.e(i2);
                        l.a(0, -1, -1, false);
                        e.a.f();
                        break;
                    }
                    case 1: {
                        if (bl2) {
                            l.e(i2);
                            if (e.e % 2 == 0) {
                                l.a(19, e.a.d[0], e.a.d[1], true);
                            }
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 5: {
                        if (bl2) {
                            b.a(3);
                            l.e(i2);
                            if (e.e % 2 == 0) {
                                l.a(0, -1, -1, false);
                            }
                            e.a.f();
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 13: {
                        if (!l.a[i2].a) break;
                        if (bl2) {
                            b.a(3);
                            l.e(i2);
                            e.a.f();
                        }
                        if (!bl) break;
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        l.a(67, l.a[i2].a, l.a[i2].b, false);
                        e.a.e();
                        l.a[i2].a = false;
                        break;
                    }
                    case 6: {
                        if (bl2) {
                            b.a(3);
                            l.e(i2);
                            l.a(0, -1, -1, false);
                            l.a(0, -1, -1, false);
                            e.a.f();
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 7: {
                        int n4;
                        if (!bl2 && !bl) break;
                        if (!l.a[i2].c) {
                            b.a(7);
                        }
                        l.a(a[i2], -1, -1);
                        if (!l.a[i2].c || !bl2 || (n4 = (int)((long)(e.e - l.a[i2].m) / (1000L / e.a))) != 4) break;
                        l.e(i2);
                        l.a(19, e.a.d[0], e.a.d[1], true);
                        l.a(0, -1, -1, false);
                        l.a(0, -1, -1, false);
                        break;
                    }
                    case 14: {
                        if (bl2 && e.e - l.a[i2].n < 10 && l.a[i2].n != -1) {
                            l.e(i2);
                            b.a(6);
                            l.a(19, e.a.d[0], e.a.d[1], true);
                            l.a(0, -1, -1, false);
                            l.a(0, -1, -1, false);
                        }
                        if (!bl || e.e - l.a[i2].n >= 10 || l.a[i2].n == -1) break;
                        e.a.e();
                        break;
                    }
                    case 10: {
                        if (bl2) {
                            l.e(i2);
                            if (e.e % 2 == 0) {
                                l.a(19, e.a.d[0], e.a.d[1], true);
                            }
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 11: {
                        if (!bl2) break;
                        l.e(i2);
                        if (!l.a[i2].c) {
                            b.a(0);
                            l.e(a[i2]);
                        }
                        l.a(0, -1, -1, false);
                        l.a(0, -1, -1, false);
                        e.a.f();
                        break;
                    }
                    case 12: {
                        if (bl2) {
                            l.e(i2);
                            if (e.e % 3 == 0) {
                                d = true;
                                l.a(313, -1, -1, false);
                            }
                            if (e.e % 7 == 0) {
                                d = true;
                                l.a(213, -1, -1, false);
                            }
                            d = true;
                            l.a(0, -1, -1, false);
                            d = true;
                            l.a(0, -1, -1, false);
                            l.a(0, -1, -1, false);
                            e.a.f();
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 8: {
                        if (bl2) {
                            l.e(i2);
                            if (e.e % 2 == 0) {
                                l.a(19, e.a.d[0], e.a.d[1], true);
                            }
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 15: {
                        if (bl2) {
                            k.a(100, e.e);
                            b.a(8);
                            l.e(i2);
                            if (e.e % 2 == 0) {
                                l.a(19, e.a.d[0], e.a.d[1], true);
                            }
                            e = a[i2];
                        }
                        if (!bl) break;
                        k.a(100, e.e);
                        f = a[i2];
                        e.a.e();
                        break;
                    }
                    case 18: {
                        if (bl2) {
                            b.a(3);
                            l.e(i2);
                            l.a(0, -1, -1, false);
                            l.a(0, -1, -1, false);
                            if (e.e % 5 == 0) {
                                e.a.f();
                            }
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 19: {
                        if (!bl2) break;
                        b.a(7);
                        if (!f) {
                            N = e.e;
                            f = true;
                            O = e.a.e[0] = e.a.e[0] + 300;
                        }
                        e.a.f();
                        break;
                    }
                    case 20: {
                        if (bl2) {
                            b.a(1);
                            l.e(i2);
                            d = true;
                            l.a(0, -1, -1, false);
                            d = true;
                            l.a(0, -1, -1, false);
                            d = true;
                            l.a(0, -1, -1, false);
                            if (e.e % 5 == 0) {
                                l.a(313, -1, -1, false);
                                l.a(363, -1, -1, false);
                            }
                            if (e.e % 5 == 0) {
                                e.a.f();
                            }
                        }
                        if (!bl) break;
                        e.a.e();
                        break;
                    }
                    case 21: {
                        if (bl2) {
                            b.a(1);
                            l.e(i2);
                            l.a(0, -1, -1, false);
                            l.a(0, -1, -1, false);
                            e.a.f();
                        }
                        if (!bl) break;
                        e.a.e();
                    }
                }
                continue;
            }
            if (l.a[i2].b == 2) {
                n3 = this.a((long)e.a.d[0], (long)e.a.d[1], a[i2], 10, true) ? 1 : 0;
                n2 = this.a((long)e.a.e[0], (long)e.a.e[1], a[i2], e.a.f, false) ? 1 : 0;
                switch (l.a[i2].a) {
                    case 9: {
                        if (n3 != 0) {
                            b.a(8);
                            l.e(i2);
                            g = a[i2];
                            if (e.e % 2 == 0) {
                                l.a(19, e.a.d[0], e.a.d[1], true);
                            }
                        }
                        if (n2 == 0) break;
                        e.a.e();
                        break;
                    }
                    case 14: {
                        if (n3 == 0) break;
                        l.e(i2);
                        if (l.a[i2].n != -1) break;
                        l.a[i2].n = e.e;
                        l.a[i2].b = 0;
                    }
                }
                continue;
            }
            if (l.a[i2].b != 1) continue;
            n3 = a[i2].b(e.a.c) ? 1 : 0;
            n2 = a[i2].b(e.a.d) ? 1 : 0;
            if (n3 == 0 && n2 == 0) continue;
            switch (l.a[i2].a) {
                case 4: {
                    if (n3 != 0) {
                        b.a(3);
                        l.e(i2);
                        l.a(0, -1, -1, false);
                        e.a.a(6000);
                    }
                    if (n2 == 0) continue block29;
                    e.a.e();
                    continue block29;
                }
                case 2: {
                    if (n3 == 0) continue block29;
                    this.c = true;
                    l.e(i2);
                    l.a(3, -1, -1, true);
                    continue block29;
                }
                case 16: {
                    if (n3 != 0 && !l.a[i2].c) {
                        b.a(6);
                        l.e(i2);
                        l.a[i2].c = true;
                        for (n = 0; n < 72; ++n) {
                            l.a(7, l.a[i2].a, l.a[i2].b, false);
                        }
                        l.a(19, -1, -1, true);
                        l.a(19, -1, -1, true);
                        l.a(19, -1, -1, true);
                        l.a(19, -1, -1, true);
                        l.a(19, -1, -1, true);
                        for (n = 0; n < 10; ++n) {
                            d = true;
                            l.a(0, -1, -1, false);
                            l.a(101, l.a[i2].a, l.a[i2].b, false);
                        }
                        e.a.a(2000);
                    }
                    if (n2 == 0 || l.a[i2].c) continue block29;
                    l.a[i2].c = true;
                    e.a.e();
                    continue block29;
                }
                case 3: {
                    b.a(8);
                    if (n3 != 0) {
                        k.a(100, e.e);
                        l.e(i2);
                        if (e.e % 2 == 0) {
                            l.a(19, e.a.d[0], e.a.d[1], true);
                        }
                        c = a[i2];
                    }
                    if (n2 == 0) continue block29;
                    k.a(100, e.e);
                    d = a[i2];
                    e.a.e();
                    continue block29;
                }
                case 17: {
                    if (n3 == 0) continue block29;
                    l.e(i2);
                    if (e.e % 2 == 0) {
                        e.a.f();
                    }
                    if (Math.abs(FlippysFlyingFrenzy.a.nextInt() % 100) < 10) {
                        e = true;
                        l.a(463, -1, -1, true);
                    }
                    l.a(0, -1, -1, false);
                    l.a(0, -1, -1, false);
                    l.a(0, -1, -1, false);
                    l.a(0, -1, -1, false);
                    l.a(0, -1, -1, false);
                }
            }
        }
    }

    private boolean a(long l2, long l3, c c2, int n, boolean bl) {
        int n2 = 0;
        l2 -= (long)Math.min(c2.a, c2.k);
        l3 = c2.k < c2.a ? (l3 -= (long)(-c2.l)) : (l3 -= (long)c2.b);
        if (l3 > 0L) {
            l3 *= -1L;
        }
        long l4 = Math.abs(c2.k - c2.a);
        long l5 = Math.abs(c2.l - c2.b);
        c c3 = bl ? new c(Math.min(c2.a, c2.k), Math.min(c2.b, c2.l), (int)l4, (int)l5) : new c(Math.min(c2.a, c2.k) - e.a.f / 2, Math.min(c2.b, c2.l) - e.a.f / 2, (int)l4 + e.a.f / 2, (int)l5 + e.a.f / 2);
        long l6 = (l5 << 16) / l4;
        long l7 = Math.abs((l6 *= -1L) * l2 + 0L - (l3 << 16));
        long l8 = k.b((l6 >> 16) * (l6 >> 16) + 1L);
        n2 = (int)((l7 >>= 16) / l8);
        if (n2 <= n && e.a.c.a(c3) && bl) {
            return true;
        }
        return n2 <= n && c3.a(e.a.e[0], e.a.e[1]) && !bl;
    }

    private void h() {
        this.c = false;
        c = null;
        d = null;
        e = null;
        f = null;
        g = null;
        this.b[0] = null;
    }

    private static int a(int n, int n2) {
        int n3 = n * n;
        int n4 = n2 * n2;
        return n3 + n4;
    }

    private static void p(Graphics graphics, int n, int n2) {
        l.d[2].g = 1;
        l.d[2].e = n - 12;
        l.d[2].f = n2;
        d[2].a(graphics);
        l.d[2].g = 2;
        l.d[2].e = n + 25;
        l.d[2].f = n2 + 15;
        d[2].a(graphics);
        l.d[2].g = 0;
        d[2].a(n, n2);
        d[2].a(graphics);
    }

    private static void q(Graphics graphics, int n, int n2) {
        l.d[1].g = 1;
        l.d[1].e = n - 16;
        l.d[1].f = n2 + 15;
        d[1].a(graphics);
        l.d[1].g = 2;
        l.d[1].e = n + 35;
        l.d[1].f = n2 + 10;
        d[1].a(graphics);
        l.d[1].g = 0;
        d[1].a(n, n2);
        d[1].a(graphics);
    }

    private static void r(Graphics graphics, int n, int n2) {
        l.d[0].g = 1;
        l.d[0].e = n - 24;
        l.d[0].f = n2 + 10;
        d[0].a(graphics);
        l.d[0].g = 2;
        l.d[0].e = n + 51;
        l.d[0].f = n2 + 20;
        d[0].a(graphics);
        l.d[0].g = 0;
        d[0].a(n, n2);
        d[0].a(graphics);
    }

    private static void c(c c2) {
        if (!c2.b) {
            c2.b = true;
            c2.m = e.e;
            c2.a = c2.g + 80;
        }
        if (c2.b) {
            int n = e.e - c2.m;
            int n2 = n / 2;
            c2.a -= n2;
            c2.b = c2.h + k.a[(c2.g + 80 - c2.a) % k.a.length] / 5;
            c2.e = c2.a - c2.i / 2;
            c2.f = c2.b - c2.j / 2;
        }
    }

    private void d(c c2) {
        if (!c2.b) {
            c2.b = true;
        }
        if (c2.c) {
            c c3 = this.a(c2.e, c2.f, c2.c / 2, -1, c2);
            if (c3 != null && e.e - c2.o > 3) {
                if (c2.a < c3.a && c2.a[4] == -1) {
                    c2.a[4] = 1;
                    if (c2.b > c3.b && c2.a[7] == -1) {
                        c2.a[7] = 1;
                    }
                }
                if (c2.a > c3.a && c2.a[4] == 1) {
                    c2.a[4] = -1;
                    if (c2.b > c3.b && c2.a[7] == -1) {
                        c2.a[7] = 1;
                    }
                }
                c2.o = e.e;
                if (c3.a == 7 && !c3.c) {
                    l.a(c3, c2.a[2], c2.a[3]);
                }
            }
            l.a(c2.a);
            int n = (int)((long)(e.e - c2.m) / (1000L / e.a));
            if (n == 4) {
                c2.i = 50;
                c2.j = 50;
            }
            if (n > 4) {
                c2.i = 0;
                c2.j = 0;
            }
            c2.a = c2.a[0] >> 8;
            c2.b = c2.a[1] >> 8;
            c2.e = c2.a;
            c2.f = c2.b;
        }
    }

    private static void e(c c2) {
        c2.c = true;
        c2.m = e.e;
        c2.a = new int[10];
        c2.a[0] = c2.a << 8;
        c2.a[1] = c2.b << 8;
        c2.a[2] = Math.abs(e.a.a[4] >> 1);
        c2.a[3] = 1600;
        c2.a[4] = -1;
        c2.a[6] = 4 + l.a() % 3;
        c2.a[7] = -1;
        c2.a[8] = e.e;
    }

    private static void f(c c2) {
        if (!c2.b) {
            c2.b = true;
        }
        if (c2.c) {
            l.a(c2.a);
            c2.a = c2.a[0] >> 8;
            c2.b = c2.a[1] >> 8;
            c2.e = c2.a;
            c2.f = c2.b;
        }
    }

    private static void a(c c2, int n, int n2) {
        if (!c2.c) {
            c2.c = true;
            c2.m = e.e;
            c2.a = new int[10];
            c2.a[0] = c2.a << 8;
            c2.a[1] = c2.b << 8;
            c2.a[2] = n == -1 ? 1200 + Math.abs(e.a.a[4]) : n;
            c2.a[3] = n2 == -1 ? 10 + Math.abs(e.a.b[4]) : n2;
            c2.a[4] = -1;
            if (e.a.a[4] < 0) {
                c2.a[4] = 1;
            }
            c2.a[6] = 4 + l.a() % 3;
            c2.a[7] = -1;
        }
    }

    public static void a(int[] nArray) {
        if (nArray == null) {
            return;
        }
        if (nArray[2] != 0) {
            nArray[0] = nArray[4] > 0 ? nArray[0] - nArray[2] : nArray[0] + nArray[2];
        }
        if (nArray[3] >= 200 && nArray[7] == -1) {
            nArray[1] = nArray[1] - nArray[3];
            nArray[3] = nArray[3] - nArray[3] / 4;
        } else if (nArray[3] < 200 && nArray[7] == -1) {
            nArray[7] = 1;
        } else if (nArray[1] >> 8 < n) {
            nArray[1] = nArray[1] + nArray[3];
            nArray[3] = nArray[3] + nArray[3] / 4;
        }
        if (nArray[1] >> 8 >= n) {
            nArray[1] = n << 8;
            nArray[7] = -1;
            nArray[2] = nArray[2] / 3;
            nArray[3] = nArray[3] / 3;
        }
    }

    private static int a() {
        if (F > g.length - 1) {
            F = 0;
        }
        return g[F++];
    }

    public static void c(int n) {
        l.c[l.q] = new c(n, f + 40, 20, l.d[0].a[0].getHeight() - 60);
        l.c[l.q].a = (byte)101;
        l.c[l.q].e += 15;
        ++q;
    }

    static {
        a = 2;
        b = 2;
        c = 2;
        d = 1;
        e = 1;
        f = 1;
        g = 1;
        h = 10000;
        a = false;
        l = (FlippysFlyingFrenzy.b - 208) / 2;
        m = (FlippysFlyingFrenzy.b - 208 - l) * -1;
        a = new c(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        n = FlippysFlyingFrenzy.b + Math.abs(m) + Math.abs(l) - 20;
        o = -1;
        a = new c[200];
        c = new c[100];
        a = new int[10][10];
        r = 0;
        a = new byte[]{0, 1, 2, 3, 2, 1};
        b = new byte[]{0, 1, 2, 3, 2, 1, 0, -1, -2, -3, -2, -1};
        a = new int[]{40, 90, 120, 110, 140, 10, 50, 170, 100, 60, 130, 30, 160, 30, 180, 80, 150, 70, 20, 200, 85, 35};
        b = new int[]{40, 90, 120, 110, 140, 10, 50, 170, 100, 60, 130, 30, 160, 30, 180, 80, 150, 70, 20, 200, 85, 35};
        x = 0;
        y = 15;
        z = 0;
        s = 70;
        t = 56;
        u = 32;
        a = (short)(FlippysFlyingFrenzy.b + Math.abs(m) + Math.abs(l) - 80);
        b = (short)(FlippysFlyingFrenzy.b + Math.abs(m) + Math.abs(l) - 60);
        c = (short)(a - 28);
        a = new short[]{15, 100, 200};
        d = new a[3];
        d = (short)(a - 65);
        e = (short)(a - 85);
        f = (short)(a - 115);
        B = 400;
        b = new int[B][10];
        c = new int[50][10];
        C = 0;
        D = 0;
        c = null;
        d = null;
        e = null;
        f = null;
        g = null;
        w = -1;
        d = false;
        e = false;
        g = new int[20];
        F = 0;
        h = new int[]{-2, -2};
        J = 0;
        L = -1;
        M = 1200;
        f = false;
        N = -1;
        O = -1;
    }
}

