/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class e {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static h a;
    public static l a;
    public boolean a = false;
    public static int e;
    public static long a;
    private boolean f;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public static boolean e;
    private int y = 2;
    public static String[] a;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    private static int z;
    private static boolean g;
    public static int[] d;
    public static int[] e;
    public static int[] f;
    public static int[] g;
    public static int[] h;
    public static int[] i;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    private static int[] j;
    private static int A;
    public static int s;
    public static int t;
    public static int u;
    private static int B;
    private int C = 0;
    private int D = 1;
    private int E = 2;
    private static int F;
    private static int[] k;
    private static int[] l;
    private static int[] m;
    private static int[] n;
    private static int[] o;
    private static int[] p;
    private static int G;
    private static String[] b;
    private static String[] c;
    private static int[] q;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private int L = 0;
    private static a a;
    private static a b;
    private static a c;
    private static a d;
    private static a e;
    private static a f;
    private static a g;
    private static a h;
    private static a i;
    private static a j;
    private static a k;
    private static a l;
    private static a m;
    private static a n;
    private static a o;
    private static int M;
    private static int N;
    private static int O;
    private int P = 18;
    private static int Q;
    private static int R;
    private int S = 0;
    public int v = 0;
    private int T = 10;
    private static int U;
    private static int V;
    private static String a;
    private int W = FlippysFlyingFrenzy.b.getHeight() + 10;
    private int X = 0;
    private int Y = 0;
    private int Z = 2;
    private int aa = 0;
    private int ab = 0;
    private int ac = 0;
    private static int[] r;
    private static int[] s;
    private static int[] t;
    private static int[] u;
    private static int[] v;
    public static int w;
    private static int ad;
    private static int ae;
    private static int af;
    public static int x;

    public e() {
        int n;
        e.a[18] = 0;
        e.a[3] = 0;
        e.a[5] = 0;
        e.a[6] = 0;
        e.a[13] = 1;
        e.a[10] = 2;
        e.a[11] = 3;
        e.a[9] = 4;
        e.a[15] = 5;
        e.a[21] = 6;
        e.a[1] = 7;
        e.a[7] = 8;
        e.a[2] = 9;
        e.a[4] = 10;
        e.a[20] = 11;
        e.a[14] = 12;
        e.a[17] = 13;
        e.a[16] = 14;
        e.a[12] = 15;
        e.a[8] = 16;
        e.a[19] = 17;
        e.b[1] = 13;
        e.b[2] = 10;
        e.b[3] = 11;
        e.b[4] = 9;
        e.b[5] = 15;
        e.b[6] = 21;
        e.b[7] = 1;
        e.b[8] = 7;
        e.b[9] = 2;
        e.b[10] = 4;
        e.b[11] = 20;
        e.b[12] = 14;
        e.b[13] = 17;
        e.b[14] = 16;
        e.b[15] = 12;
        e.b[16] = 8;
        e.b[17] = 19;
        e.c[0] = 5;
        e.c[1] = 6;
        e.c[2] = 18;
        e.c[3] = 3;
        e.c[4] = 13;
        e.c[5] = 10;
        e.c[6] = 11;
        e.c[7] = 9;
        e.c[8] = 15;
        e.c[9] = 21;
        e.c[10] = 1;
        e.c[11] = 7;
        e.c[12] = 2;
        e.c[13] = 4;
        e.c[14] = 20;
        e.c[15] = 14;
        e.c[16] = 17;
        e.c[17] = 16;
        e.c[18] = 12;
        e.c[19] = 8;
        e.c[20] = 19;
        a = e.b(176, FlippysFlyingFrenzy.a);
        b = e.b(208, FlippysFlyingFrenzy.b);
        for (n = 0; n < e.length; ++n) {
            e.e[n] = e.a(e[n], Math.max(a, b));
        }
        for (n = 0; n < h.length; ++n) {
            e.h[n] = e.a(h[n], Math.max(a, b));
        }
        a = k.a("arrow.kspr");
        b = k.a("loading.kspr");
        c = k.a("border_bot.kspr");
        d = k.a("border_left.kspr");
        e = k.a("border_right.kspr");
        f = k.a("button_back.kspr");
        g = k.a("button_close.kspr");
        h = k.a("button_ok.kspr");
        i = k.a("lock_Locked.kspr");
        j = k.a("unlock.kspr");
        k = k.a("megafon.kspr");
        l = k.a("highscore_erase.kspr");
        m = k.a("highscore_ok.kspr");
        e.n = k.a("jackhammer.kspr");
        o = k.a("menuCorner.kspr");
        K = j.b.length * FlippysFlyingFrenzy.b.getHeight() * 2;
        k = new int[]{F, F * 2 + FlippysFlyingFrenzy.c.getHeight(), FlippysFlyingFrenzy.a - 2 * F, FlippysFlyingFrenzy.b - 3 * F - FlippysFlyingFrenzy.c.getHeight()};
        p = k[0];
        q = k[1];
        r = FlippysFlyingFrenzy.b - k[1] - k[3];
        l = new int[]{F + G, F * 2 + FlippysFlyingFrenzy.c.getHeight() + G, FlippysFlyingFrenzy.a - 2 * F - G * 2, FlippysFlyingFrenzy.b - 4 * F - FlippysFlyingFrenzy.c.getHeight() - G * 2};
        int[] nArray = new int[]{F + G, F + FlippysFlyingFrenzy.c.getHeight(), FlippysFlyingFrenzy.a - 2 * F - 2 * G, k[3] / 2};
        m = new int[]{F + G, FlippysFlyingFrenzy.b / 2 - M - M / 4, FlippysFlyingFrenzy.a - 2 * F - 2 * G, 2 * M + M / 2};
        e.n = new int[]{m[0], m[1] - m[1] / 2, m[2], m[3]};
        p = new int[]{F + G, FlippysFlyingFrenzy.b / 2 - FlippysFlyingFrenzy.b.getHeight() / 2, FlippysFlyingFrenzy.a - 2 * F - 2 * G, FlippysFlyingFrenzy.b.getHeight()};
        o = new int[]{F + G, FlippysFlyingFrenzy.b / 2 - (70 + 3 * FlippysFlyingFrenzy.b.getHeight() + 3 * G) / 2, FlippysFlyingFrenzy.a - 2 * F - 2 * G, 70 + 3 * FlippysFlyingFrenzy.b.getHeight() + 3 * G};
        this.W = l[3] / 2 - 10;
        a = new l();
        e.a[0] = f.a("Start");
        e.a[1] = f.a("Practice");
        e.a[2] = f.a("Instructions");
        e.a[3] = f.a("About");
        e.a[4] = f.a("Items");
        e.a[5] = f.a("Highscore");
        e.a[6] = f.a("Options");
        e.a[7] = f.a("Exit");
        M = e.i.d - 5;
        for (n = 0; n < r.length; ++n) {
            e.r[n] = Math.abs(FlippysFlyingFrenzy.a.nextInt() % 40);
            e.s[n] = Math.abs(FlippysFlyingFrenzy.a.nextInt() % 40);
            int n2 = 2 + 2 * Math.abs(FlippysFlyingFrenzy.a.nextInt() % 50);
            e.t[n] = e.a((w >> 16 & 0xFF) - e.a(ad, n2), (w >> 8 & 0xFF) - e.a(ae, n2), (w & 0xFF) - e.a(af, n2));
            e.u[n] = 1;
            if (FlippysFlyingFrenzy.a.nextInt() > 0) {
                e.u[n] = -1;
            }
            e.v[n] = n2;
        }
    }

    private static int a(int n, int n2, int n3) {
        int n4 = 0;
        n4 = (n << 16) + (n2 << 8) + n3;
        return n4;
    }

    public final void a() {
        this.a = true;
        while (true) {
            this.g();
            try {
                Thread.sleep(a);
                FlippysFlyingFrenzy.a.b();
                continue;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
                continue;
            }
            break;
        }
    }

    public static void b() {
        if (--h.k > 0) {
            e.a(f.a("GetReadyLife"), FlippysFlyingFrenzy.b, m);
        } else if (j.a(h.i) && d == 0) {
            e.a(f.a("GameOverHS"), FlippysFlyingFrenzy.b, m);
            d = true;
        } else {
            e.a(f.a("GameOverText"), FlippysFlyingFrenzy.b, m);
        }
        m = 1;
    }

    public static void c() {
        if (!b) {
            b = true;
            if (d == 0) {
                if (c == 17) {
                    e.a(f.a("GameCompleted"), FlippysFlyingFrenzy.b, n);
                    d = true;
                    e.a(true);
                    return;
                }
                e.a(f.a("LevelCompletedText"), FlippysFlyingFrenzy.b, m);
                if (d.a("levellock" + ++c) == 0) {
                    c = true;
                }
                d.a("levellock" + c, 1);
                d.a("levellock" + c);
                m = 2;
                return;
            }
            if (d == 1) {
                e.a(f.a("LevelCompletedArcadeText"), FlippysFlyingFrenzy.b, m);
                m = 2;
            }
        }
    }

    private static void a(int n, boolean bl) {
        System.out.println("set menu pending: " + n);
        if (g) {
            return;
        }
        g = true;
        z = n;
        if (bl) {
            l.i = 0;
            l.a = 0L;
            l.a.a = 0;
            g.e = 100;
            j = e;
            return;
        }
        g.e = 2048;
        k = e;
    }

    private static void f() {
        if (j > k && j != -1) {
            if (e - j < l) {
                if (n <= 300) {
                    g.e += g.e;
                    n += 200 / l;
                    g.b += g.e >> 8;
                } else {
                    n = 300;
                }
            } else {
                m = z;
                g.b = g.c;
                g = false;
                n = 300;
            }
        }
        if (k > j && k != -1) {
            if (e - k < l) {
                if (n >= 100) {
                    g.e += g.e / 8;
                    n -= 200 / l;
                    g.b -= g.e >> 8;
                    g.b = Math.max(g.b, g.d);
                } else {
                    n = 100;
                }
            } else {
                m = z;
                g.b = g.d;
                g = false;
                n = 100;
            }
            if (n < 100) {
                n = 100;
            }
        }
        if (m == 110) {
            n = 100;
        }
        for (int i2 = 0; i2 < g.length; i2 += 2) {
            if (i2 % 4 != 0) continue;
            e.i[i2 / 2] = e.a(h[i2 / 2], n);
        }
    }

    private void g() {
        if (m == 200) {
            this.k();
            return;
        }
        A = 0;
        this.m();
        if (m == 0 || m == 1 || m == 2) {
            this.l();
        }
        if (m >= 100) {
            this.h();
        }
    }

    private void h() {
        e.d();
        e.f();
        if (m == 108) {
            this.i();
        }
        if (m == 102) {
            this.j();
        }
        if (m == 105) {
            e.n();
            e.n();
            e.n();
            e.n();
        }
    }

    private void i() {
        if (Q != O * M) {
            Q += N;
        }
        if ((N /= 2) == 0) {
            Q = O * M;
        }
        if (Q + M - R > q[3] && this.S == 1) {
            R = Q + M - q[3];
        }
        if (this.S == -1 && Q < R) {
            R = Q;
        }
        H = R;
    }

    private void j() {
        if (this.aa != this.Y * this.W) {
            this.aa += this.X;
        }
        this.X /= 2;
        if (this.X == 0) {
            this.aa = this.Y * this.W;
        }
        if (this.aa + this.W - this.ab > q[3] && this.ac == 1) {
            this.ab = this.aa + this.W - q[3];
        }
        if (this.ac == -1 && this.aa < this.ab) {
            this.ab = this.aa;
        }
        H = this.ab;
    }

    private void k() {
        b = false;
        this.v = 0;
        this.T = k.a[1].length + k.a[2].length;
        k.a(1);
        if (a == null) {
            a = new h(5, 30, 25, 104);
        } else {
            h.b();
            a.a(25, 104, 5);
        }
        l.a(c + 1);
        h.l = 0;
        if (d == 0 && c == 0) {
            h.i = 0;
            h.k = 5;
        }
        if (c) {
            m = 3;
            q = o;
            c = false;
            return;
        }
        if (c >= 1 && d == 0) {
            e.a("", FlippysFlyingFrenzy.b, p);
            h.k += this.y;
            m = 4;
            return;
        }
        q = m;
        e.a("", FlippysFlyingFrenzy.b, p);
        m = 5;
    }

    private void l() {
        if (!e) {
            if (!this.f && !l.a) {
                if (!b) {
                    if (this.h >> 8 < 10 && !i.a[0] || e.a.a) {
                        int n = Math.abs(this.h);
                        this.h = this.h + 100 + Math.abs(n / 16);
                    }
                    if (this.h >> 8 > 10) {
                        if (!e.a.a) {
                            this.h = 2560;
                        } else if (this.h >> 8 > 100) {
                            this.h = 25600;
                        }
                    }
                } else {
                    this.h = 0;
                    this.g = 0;
                }
                this.f = 4;
            }
            a.b();
            if (m != 1 && !l.a) {
                a.b(this.f, this.g, this.h);
            }
            a.d();
            if (e.a.h <= 1 && !e.a.b) {
                if (!this.f && !b) {
                    a.b(1024);
                    return;
                }
                a.b(0);
                return;
            }
            a.b(0);
            return;
        }
        this.i();
    }

    private void m() {
        if (m == 0) {
            if (!e.a.a) {
                int n = Math.abs(this.h);
                if (i.a[3]) {
                    if (this.f) {
                        this.f = -5;
                    }
                } else if (i.a[4]) {
                    if (this.f) {
                        this.f = 5;
                    }
                } else {
                    this.f = 0;
                }
                if (i.a[0]) {
                    if (!this.f && this.h >> 8 > -4) {
                        this.h = this.h - n / 2 - 100;
                    }
                } else if (i.a[5]) {
                    if (this.f) {
                        this.g = -5;
                    } else if (Math.abs(this.h >> 8) <= 2) {
                        this.h = this.h - n / 16 - 100;
                    }
                } else if (i.a[6]) {
                    if (this.f) {
                        this.g = 5;
                    } else if (Math.abs(this.h >> 8) <= 6) {
                        this.h = 100 + this.h + n / 8;
                    }
                } else {
                    this.g = 0;
                }
            }
            if (e) {
                if (i.b[6] && O < 1) {
                    this.S = 1;
                    ++O;
                    N += M / 2;
                }
                if (i.b[5]) {
                    this.S = -1;
                    if (O > 0) {
                        --O;
                        N -= M / 2;
                    }
                }
                if (i.b[0]) {
                    if (O == 0) {
                        e = false;
                    }
                    if (O == 1) {
                        h.l = 0;
                        h.i = 0;
                        h.k = 5;
                        c = 0;
                        e.o();
                        e = false;
                    }
                }
                i.c();
                return;
            }
            if (i.b[2]) {
                e.e();
            }
        } else if (m == 1) {
            if (i.b[1]) {
                this.h = 0;
                e.a.a.c = false;
                e.a.b.c = false;
                a.c();
                if (h.k > 0) {
                    System.out.println("LIFES: " + h.k);
                    m = 0;
                } else {
                    e.a(false);
                }
                i.c();
                return;
            }
        } else if (m == 110) {
            if (i.b[1]) {
                d = false;
                if (j.a(h.i) && d == 0) {
                    d = true;
                }
                e.a(false);
                i.c();
                return;
            }
        } else if (m == 3) {
            if (i.b[1]) {
                l.c();
                h.k += this.y;
                e.a("", FlippysFlyingFrenzy.b, p);
                m = 4;
            }
        } else if (m == 4) {
            if (i.b[1]) {
                q = m;
                e.a("", FlippysFlyingFrenzy.b, p);
                m = 5;
            }
        } else if (m == 5) {
            if (i.b[1]) {
                m = 0;
            }
        } else if (m == 106) {
            if (i.b[3]) {
                x = x > 0 ? --x : 2;
            }
            if (i.b[4]) {
                ++x;
                x %= 3;
            }
            if (i.b[1] || i.b[0]) {
                m = 200;
                z = 200;
            }
            if (i.b[2]) {
                e.a(100, false);
            }
        } else if (m == 2) {
            if (i.b[1]) {
                if (d == 0) {
                    this.h = 0;
                    e.a.a.c = false;
                    e.a.b.c = false;
                    a.c();
                    m = 200;
                } else if (d == 1) {
                    e.o();
                }
            }
        } else if (m == 100) {
            if (i.b[0]) {
                if (i == 0) {
                    System.out.println("FRAME: " + e);
                    d = 0;
                    e.a(106, true);
                }
                if (i == 3) {
                    e.a(f.a("AboutText") + " " + k.a.getAppProperty("MIDlet-Version"), FlippysFlyingFrenzy.b, l);
                    e.a(103, true);
                }
                if (i == 2) {
                    e.a(f.a("InstrText"), FlippysFlyingFrenzy.b, l);
                    e.a(104, true);
                }
                if (i == 5) {
                    J = K;
                    H = 0;
                    e.a(101, true);
                }
                if (i == 4) {
                    e.a(105, true);
                }
                if (i == 6) {
                    q = l;
                    e.a(102, true);
                }
                if (i == 1) {
                    q = l;
                    Q = 0;
                    O = 0;
                    J = this.P * M;
                    e.a(108, true);
                }
                if (i == 7) {
                    k.a.destroyApp(true);
                }
            }
            if (i.b[4]) {
                ++i;
                i %= a.length;
            }
            if (i.b[3] && --i < 0) {
                i = a.length - 1;
            }
        } else if (m == 103) {
            if (i.b[2]) {
                e.a(100, false);
            }
        } else if (m == 102) {
            if (i.b[2]) {
                e.a(100, false);
                d.a("sound");
                d.a("vibra");
            }
            if (i.b[6] && this.Y < this.Z - 1) {
                this.ac = 1;
                ++this.Y;
                this.X += this.W / 2;
            }
            if (i.b[5]) {
                this.ac = -1;
                if (this.Y > 0) {
                    --this.Y;
                    this.X -= this.W / 2;
                }
            }
            if (i.b[0]) {
                if (this.Y == 0) {
                    if (d.a("sound") == 1) {
                        d.a("sound", 0);
                    } else if (d.a("sound") == 0) {
                        d.a("sound", 1);
                    }
                    b.a(5);
                }
                if (this.Y == 1) {
                    if (d.a("vibra") == 1) {
                        d.a("vibra", 0);
                    } else if (d.a("vibra") == 0) {
                        d.a("vibra", 1);
                    }
                    k.a(100, e);
                }
            }
        } else if (m == 104) {
            if (i.b[2]) {
                e.a(100, false);
            }
        } else if (m == 101) {
            if (i.b[2]) {
                e.a(100, false);
            }
        } else if (m == 109) {
            if (i.b[4]) {
                ++U;
                U %= 7;
            }
            if (i.b[3] && --U < 0) {
                U = 6;
            }
            if (i.b[6]) {
                ++V;
                V %= 4;
            }
            if (i.b[5] && --V < 0) {
                V = 3;
            }
            if (i.b[0]) {
                if (U == 6 && V == 3) {
                    int n = h.i;
                    j.a(a, n);
                    FlippysFlyingFrenzy.a.a();
                    g = false;
                    e.a(100, false);
                } else if (U == 5 && V == 3) {
                    if (a.length() > 0) {
                        a = a.substring(0, a.length() - 1);
                    }
                } else if (a.length() < 8) {
                    a = a + (char)(65 + (V * 7 + U));
                }
            }
        } else if (m == 108) {
            if (i.b[2]) {
                e.a(100, false);
            }
            if (i.b[6] && O < this.P - 1) {
                this.S = 1;
                ++O;
                N += M / 2;
            }
            if (i.b[5]) {
                this.S = -1;
                if (O > 0) {
                    --O;
                    N -= M / 2;
                }
            }
            if ((i.b[1] || i.b[0]) && d.a("levellock" + O) == 1) {
                d = 1;
                c = O;
                O = 0;
                Q = 0;
                R = 0;
                m = 106;
                z = 106;
                g = false;
                h.k = 5;
            }
        } else if (m == 105) {
            if (i.b[2]) {
                e.a(100, false);
            }
            if (i.b[4]) {
                ++this.L;
                if (this.L > 20) {
                    this.L = 0;
                }
                l.c();
            }
            if (i.b[3]) {
                --this.L;
                if (this.L < 0) {
                    this.L = 20;
                }
                l.c();
            }
        }
        if (m > 100 && m != 108 && m != 102 || m == 1 || m == 2) {
            if (i.a[6] && Math.abs(H) < J - q[3]) {
                H -= 4;
            }
            if (i.a[5] && Math.abs(H) > 0) {
                H += 4;
            }
        }
        i.c();
    }

    public final void a(Graphics graphics) {
        if (!e) {
            ++e;
        }
        if (m >= 100) {
            if (m != 200) {
                if (m != 110) {
                    e.c(graphics);
                    e.a(graphics, true, 4);
                } else {
                    for (int i2 = g.length - 2; i2 >= 0; i2 -= 2) {
                        graphics.setColor(2177593);
                        if (i2 % 4 == 0) {
                            graphics.setColor(3827813);
                        }
                        graphics.fillArc(g[i2] - i[i2 / 2] / 2, g[i2 + 1] - i[i2 / 2] / 2, i[i2 / 2], i[i2 / 2], 0, 360);
                    }
                }
            }
            graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        }
        if (!g) {
            if (m == 0) {
                this.f(graphics);
            }
            if (m == 1) {
                this.f(graphics);
                e.g(graphics);
                this.d(graphics, this.E, s);
            }
            if (m == 2) {
                this.f(graphics);
                e.g(graphics);
                this.d(graphics, this.E, s);
            }
            if (m == 5) {
                this.f(graphics);
                e.g(graphics);
                graphics.setColor(255, 255, 255);
                graphics.setFont(FlippysFlyingFrenzy.b);
                e.a(graphics, f.a("GetReady"), FlippysFlyingFrenzy.b / 2 - FlippysFlyingFrenzy.b.getHeight() / 2, q[2]);
                this.d(graphics, this.E, s);
            }
            if (m == 3) {
                this.f(graphics);
                this.c(graphics, b[c]);
                this.d(graphics, this.E, s);
            }
            if (m == 4) {
                this.f(graphics);
                e.b(graphics, this.y);
                this.d(graphics, this.E, s);
            }
            if (m == 106) {
                this.d(graphics);
            }
            if (m == 100) {
                this.i(graphics);
            }
            if (m == 104) {
                this.m(graphics);
            }
            if (m == 103) {
                this.j(graphics);
            }
            if (m == 102) {
                this.k(graphics);
            }
            if (m == 101) {
                this.o(graphics);
            }
            if (m == 105) {
                this.n(graphics);
            }
            if (m == 108) {
                this.l(graphics);
            }
            if (m == 200) {
                this.e(graphics);
            }
            if (m == 109) {
                e.q(graphics);
            }
            if (m == 110) {
                this.p(graphics);
            }
        }
        if (g) {
            e.b(graphics);
        }
    }

    public static void b(Graphics graphics) {
        int n = 100;
        if (e.n < 100) {
            n = e.n;
        }
        d.a(-e.d.c + e.a(e.d.c, n), FlippysFlyingFrenzy.b - e.a(e.c.d, n) - e.d.d);
        d.a(graphics);
        e.a(FlippysFlyingFrenzy.a - e.a(e.e.c, n), FlippysFlyingFrenzy.b - e.a(e.c.d, n) - e.e.d);
        e.a(graphics);
        int n2 = 0;
        while (n2 * e.c.c < FlippysFlyingFrenzy.a) {
            c.a(n2 * e.c.c, FlippysFlyingFrenzy.b - e.a(e.c.d, n));
            c.a(graphics);
            ++n2;
        }
    }

    private void d(Graphics graphics) {
        e.a(graphics, f.a("SelectVictim"));
        int n = e.a(126, e.b(176, FlippysFlyingFrenzy.a));
        int n2 = l[1] + l[3] / 2 - 35;
        graphics.setColor(w);
        graphics.fillRoundRect(FlippysFlyingFrenzy.a / 2 - n / 2, n2, n, 70, 8, 8);
        graphics.setClip(FlippysFlyingFrenzy.a / 2 - n / 2, n2 + 8, n, 54);
        int n3 = n2 + 35;
        a a2 = l.B;
        String string = "Cuddles";
        if (x == 0) {
            a2 = l.C;
            string = "Giggles";
        }
        if (x == 2) {
            a2 = l.D;
            string = "Toothy";
        }
        a2.g = 0;
        a2.a(FlippysFlyingFrenzy.a / 2 - a2.c / 2, n3 - a2.d / a2.a / 2);
        a2.a(graphics);
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setColor(255, 255, 255);
        e.a(graphics, string, l[1] + l[3] / 2 - 35 - 2 * graphics.getFont().getHeight() - 7, l[2]);
        e.b(graphics);
        this.c(graphics, this.E, s);
        this.c(graphics, this.C, u);
        e.a.b = 0;
        a.a(k[0] + 2 - 0, n2 + 35 - e.a.d / 2);
        a.a(graphics);
        e.a.b = 2;
        e.a.e = k[0] + k[2] - 2 - e.a.c + 0;
        a.a(graphics);
    }

    private void e(Graphics graphics) {
        graphics.setColor(2177593);
        graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        b.a(FlippysFlyingFrenzy.a / 2 - e.b.c / 2, FlippysFlyingFrenzy.b / 2 - e.b.d / 2);
        int n = e.a(360, e.b(this.T, this.v));
        if (n > 360) {
            n = 360;
        }
        int[] nArray = new int[]{10, 0};
        nArray = e.a(e.b.e + 36, e.b.f + 33, nArray[0], nArray[1], n);
        graphics.setColor(0xF2F2F1);
        graphics.fillArc(e.b.e + 36 - 12, e.b.f + 33 - 12, 28, 28, 0, -360);
        graphics.setColor(255, 0, 0);
        graphics.fillArc(e.b.e + 36 - 12, e.b.f + 33 - 12, 24, 24, 0, -n);
        graphics.setColor(0, 0, 0);
        graphics.drawLine(e.b.e + 36, e.b.f + 33, nArray[0], nArray[1]);
        b.a(graphics);
        graphics.setColor(255, 255, 255);
        graphics.setFont(FlippysFlyingFrenzy.b);
        e.a(graphics, f.a("LoadingLevel") + " " + (c + 1), e.b.f + e.b.d + G, FlippysFlyingFrenzy.a);
    }

    private void f(Graphics graphics) {
        a.a(graphics);
        graphics.setColor(0);
        a.a(graphics);
        a.b(graphics);
        e.a(graphics, 2, FlippysFlyingFrenzy.b - 5, FlippysFlyingFrenzy.a - 4, 3, l.h, l.h, 0x325552, 8182218);
        int n = (l.i << 16) / ((l.h << 16) / (FlippysFlyingFrenzy.a - 4));
        graphics.setColor(0x325552);
        graphics.fillRect(1, FlippysFlyingFrenzy.b - 6, 4, 5);
        graphics.setColor(255, 255, 255);
        graphics.fillRect(2, FlippysFlyingFrenzy.b - 6 + 1, 2, 3);
        graphics.setColor(0x325552);
        graphics.fillRect(FlippysFlyingFrenzy.a - 5, FlippysFlyingFrenzy.b - 6, 4, 5);
        graphics.setColor(255, 255, 255);
        graphics.fillRect(FlippysFlyingFrenzy.a - 4, FlippysFlyingFrenzy.b - 6 + 1, 2, 3);
        graphics.setColor(0x325552);
        graphics.fillRect(1 + n, FlippysFlyingFrenzy.b - 6, 5, 5);
        graphics.setColor(255, 255, 255);
        graphics.fillRect(2 + n, FlippysFlyingFrenzy.b - 6 + 1, 3, 3);
        if (e) {
            e.h(graphics);
        }
    }

    private static void g(Graphics graphics) {
        graphics.setColor(2177593);
        graphics.fillRoundRect(q[0] - G - 6, q[1] - G - 6, q[2] + G * 2 + 12, q[3] + G * 2 + 12, 10, 10);
        graphics.setColor(3827813);
        graphics.fillRoundRect(q[0] - G, q[1] - G, q[2] + G * 2, q[3] + G * 2, 10, 10);
        e.b(graphics, FlippysFlyingFrenzy.a / 2 - e.a.c - 3, q[1] + q[3]);
        graphics.setColor(0xFFFFFF);
        e.s(graphics);
    }

    private static void b(Graphics graphics, int n) {
        q = p;
        e.g(graphics);
        int n2 = l.a.c + graphics.getFont().stringWidth("+" + n);
        l.a.a(q[0] + q[2] / 2 - n2 / 2, q[1] + q[3] / 2 - l.a.d / 2);
        l.a.a(graphics);
        if (e % 11 > 5) {
            graphics.drawString("+" + n, q[0] + q[2] / 2 - n2 / 2 + l.a.c, FlippysFlyingFrenzy.b / 2 - FlippysFlyingFrenzy.b.getHeight() / 2, 0);
        }
    }

    private void c(Graphics graphics, int n) {
        graphics.setColor(2177593);
        graphics.fillRoundRect(q[0] - G - 6, q[1] - G - 6, q[2] + G * 2 + 12, q[3] + G * 2 + 12, 10, 10);
        graphics.setColor(255, 255, 255);
        graphics.setFont(FlippysFlyingFrenzy.b);
        e.a(graphics, f.a("NewItem"), q[1] - 6, q[2]);
        graphics.setColor(3827813);
        graphics.fillRoundRect(q[0] - 6, q[1] - 6 + FlippysFlyingFrenzy.b.getHeight() + 6, q[2] + 12, q[3] + 12 - (FlippysFlyingFrenzy.b.getHeight() + 6), 10, 10);
        graphics.setColor(255, 255, 255);
        e.a(graphics, f.a("OBS" + n), q[1] + FlippysFlyingFrenzy.b.getHeight() + 6, q[2] - 2 * G);
        graphics.setColor(0x699996);
        graphics.fillRoundRect(q[0] - 6 + G, q[1] - 6 + 2 * FlippysFlyingFrenzy.b.getHeight() + 6 + 12, q[2] - G, 70, 10, 10);
        graphics.setClip(FlippysFlyingFrenzy.a / 2 - (q[2] - G) / 2, q[1] - 6 + 2 * FlippysFlyingFrenzy.b.getHeight() + 6 + 12 + 8, q[2] - G, 54);
        e.a(graphics, n, FlippysFlyingFrenzy.a / 2, q[1] - 6 + 2 * FlippysFlyingFrenzy.b.getHeight() + 6 + 12 + 27);
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        int n2 = l.b[c[this.L]];
        e.a(graphics, FlippysFlyingFrenzy.a / 2 - (q[2] - G * 3) / 2, q[1] - 6 + 2 * FlippysFlyingFrenzy.b.getHeight() + 6 + 12 + (76 + FlippysFlyingFrenzy.b.getHeight() / 2), q[2] - G * 3, 8, n2, 200, 2177593, 13639715);
    }

    private static void h(Graphics graphics) {
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setColor(255, 255, 255);
        q = m;
        graphics.setColor(2177593);
        graphics.fillRoundRect(q[0] - G - 6, q[1] - G - 6, q[2] + G * 2 + 12, q[3] + G * 2 + 12, 10, 10);
        graphics.setColor(3827813);
        graphics.fillRoundRect(q[0] - G, q[1] - G, q[2] + G * 2, q[3] + G * 2, 10, 10);
        graphics.setColor(2177593);
        graphics.fillRoundRect(q[0] - 5, q[1] + Q - R + M / 2 - graphics.getFont().getHeight() / 2 - M / 4, q[2] + 10, graphics.getFont().getHeight() + M / 4 * 2, 6, 6);
        graphics.setColor(255, 255, 255);
        e.a(graphics, f.a("Resume"), q[1] + 0 * M + M / 2 - graphics.getFont().getHeight() / 2, q[2]);
        e.a(graphics, f.a("ExitToMenu"), q[1] + 1 * M + M / 2 - graphics.getFont().getHeight() / 2, q[2]);
        e.b(graphics, FlippysFlyingFrenzy.a / 2 - e.a.c - 3, q[1] + q[3]);
    }

    private void i(Graphics graphics) {
        graphics.setColor(255, 255, 255);
        graphics.setFont(FlippysFlyingFrenzy.c);
        if (n >= 100) {
            e.a(graphics, a[i], FlippysFlyingFrenzy.a / 2 - Math.min(graphics.getFont().stringWidth(a[i]), FlippysFlyingFrenzy.a - 30) / 2, 10, Math.min(graphics.getFont().stringWidth(a[i]), FlippysFlyingFrenzy.a - 30));
            int n = 10 + (graphics.getFont().getHeight() / 2 - 1) - e.a.d / 2;
            e.a.b = 0;
            a.a(10, n);
            a.a(graphics);
            e.a.b = 2;
            a.a(FlippysFlyingFrenzy.a - 10 - e.a.c, n);
            a.a(graphics);
        }
        e.b(graphics);
        if (n >= 100) {
            graphics.drawImage(g.b, FlippysFlyingFrenzy.a / 2 - g.b.getWidth() / 2, k[1], 0);
        }
        this.c(graphics, this.E, t);
    }

    private void j(Graphics graphics) {
        e.a(graphics, a[3]);
        e.s(graphics);
        e.b(graphics);
        this.c(graphics, this.C, u);
        e.r(graphics);
    }

    private void k(Graphics graphics) {
        e.a(graphics, a[6]);
        e.b(graphics);
        graphics.setColor(2177593);
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.fillRoundRect(q[0] - 5, q[1] + this.aa - this.ab, q[2] + 10, graphics.getFont().getHeight() + this.W / 4 * 2, 6, 6);
        graphics.setColor(255, 255, 255);
        String string = f.a("On");
        k.a(q[0] + q[2] - e.k.c, q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4 + graphics.getFont().getHeight() - e.k.d / 2);
        k.a(graphics);
        e.a(graphics, f.a("Sound"), q[0], q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4, q[2] - e.k.c - 5);
        if (d.a("sound") == 0) {
            string = f.a("Off");
        }
        e.a(graphics, string, q[0], q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4 + graphics.getFont().getHeight(), q[2] - e.k.c - 5);
        n.a(q[0] + q[2] - e.n.c, this.W + q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4 + graphics.getFont().getHeight() - e.n.d / 2);
        n.a(graphics);
        e.a(graphics, f.a("Vibra"), q[0], this.W + q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4, q[2] - e.k.c - 5);
        string = f.a("On");
        if (d.a("vibra") == 0) {
            string = f.a("Off");
        }
        e.a(graphics, string, q[0], this.W + q[1] + this.W / 2 - graphics.getFont().getHeight() / 2 - this.W / 4 + graphics.getFont().getHeight(), q[2] - e.k.c - 5);
        this.c(graphics, this.C, u);
    }

    private void l(Graphics graphics) {
        e.a(graphics, f.a("Practice"));
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setColor(2177593);
        graphics.fillRoundRect(l[0] - 5, l[1] + Q - R + M / 2 - graphics.getFont().getHeight() / 2 - M / 4, l[2] + 10, graphics.getFont().getHeight() + M / 4 * 2, 6, 6);
        graphics.setClip(l[0], l[1], l[2], l[3]);
        graphics.setColor(255, 255, 255);
        for (int i2 = 0; i2 < this.P; ++i2) {
            graphics.drawString(f.a("Level") + " " + (i2 + 1), l[0], l[1] + i2 * M - R + M / 2 - graphics.getFont().getHeight() / 2, 0);
        }
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        if (N == 0) {
            a a2 = i;
            if (d.a("levellock" + O) == 1) {
                a2 = j;
            }
            a2.a(l[0] + l[2] - a2.c - 5, l[1] + O * M - R + M / 2 - a2.d / 2);
            a2.a(graphics);
        }
        e.b(graphics);
        this.c(graphics, this.C, u);
        this.c(graphics, this.E, s);
        e.r(graphics);
    }

    private void m(Graphics graphics) {
        e.a(graphics, a[2]);
        e.s(graphics);
        e.b(graphics);
        this.c(graphics, this.C, u);
        e.r(graphics);
    }

    private static void a(Graphics graphics, int n, int n2) {
        graphics.setFont(FlippysFlyingFrenzy.b);
        for (int i2 = 0; i2 < r.length; ++i2) {
            graphics.setColor(t[i2]);
            graphics.drawString("?", n + r[i2], n2 + s[i2], 0);
        }
    }

    private static void n() {
        for (int i2 = 0; i2 < r.length; ++i2) {
            int n = i2;
            v[n] = v[n] + u[i2] * 2;
            e.t[i2] = e.a((w >> 16 & 0xFF) - e.a(ad, v[i2]), (w >> 8 & 0xFF) - e.a(ae, v[i2]), (w & 0xFF) - e.a(af, v[i2]));
            if (u[i2] == -1 && v[i2] == 0) {
                e.u[i2] = 1;
                e.r[i2] = Math.abs(FlippysFlyingFrenzy.a.nextInt() % 40);
                e.s[i2] = Math.abs(FlippysFlyingFrenzy.a.nextInt() % 40);
            }
            if (u[i2] != 1 || v[i2] != 100) continue;
            e.u[i2] = -1;
        }
    }

    private void n(Graphics graphics) {
        e.a(graphics, a[4]);
        int n = e.a(126, e.b(176, FlippysFlyingFrenzy.a));
        int n2 = l[1] + l[3] / 2 - 35;
        graphics.setColor(0x699996);
        graphics.fillRoundRect(FlippysFlyingFrenzy.a / 2 - n / 2, n2, n, 70, 8, 8);
        graphics.setClip(FlippysFlyingFrenzy.a / 2 - n / 2, n2 + 8, n, 54);
        e.a(graphics, c[this.L], FlippysFlyingFrenzy.a / 2, n2 + 35 - Math.abs(l.l));
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        e.a.b = 0;
        a.a(k[0] + 2 - 0, n2 + 35 - e.a.d / 2);
        a.a(graphics);
        e.a.b = 2;
        e.a.e = k[0] + k[2] - 2 - e.a.c + 0;
        a.a(graphics);
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setColor(0xFFFFFF);
        boolean bl = d.a("levellock" + a[c[this.L]]) == 0;
        String string = f.a("Level") + " " + (a[c[this.L]] + 1);
        e.a(graphics, string, l[1] + l[3] / 2 - 35 - 2 * graphics.getFont().getHeight() - 7, l[2]);
        String string2 = f.a("OBS" + c[this.L]);
        if (bl) {
            string2 = "?";
        }
        e.a(graphics, string2, l[1] + l[3] / 2 - 35 - graphics.getFont().getHeight() - 7, l[2]);
        e.a(graphics, f.a("Damage"), l[1] + l[3] / 2 - 35 + 70 + 7, l[2]);
        int n3 = l.b[c[this.L]];
        if (bl) {
            n3 = 0;
        }
        e.a(graphics, FlippysFlyingFrenzy.a / 2 - n / 2 + 5, l[1] + l[3] / 2 - 35 + 70 + 20, n - 10, 8, n3, 200, 2177593, 13639715);
        e.b(graphics);
        this.c(graphics, this.C, u);
    }

    private static void a(Graphics graphics, int n, int n2, int n3) {
        if (d.a("levellock" + a[n]) == 0) {
            e.a(graphics, n2 - 20, n3 - 20);
            return;
        }
        switch (n) {
            case 10: {
                l.n(graphics, n2 + 10, n3);
                return;
            }
            case 12: {
                l.c(graphics, n2, n3);
                if (e % 8 == 0) {
                    l.a(101, n2 + 7, n3, true);
                }
                a.a(l.c);
                a.a(graphics, l.c);
                return;
            }
            case 11: {
                l.d(graphics, n2, n3);
                return;
            }
            case 20: {
                l.i(graphics, n2, n3);
                return;
            }
            case 6: {
                l.e(graphics, n2, n3);
                return;
            }
            case 5: {
                l.g(graphics, n2, n3);
                return;
            }
            case 18: {
                l.a(graphics, n2, n3);
                return;
            }
            case 19: {
                l.j(graphics, n2, n3);
                return;
            }
            case 17: {
                l.f(graphics, n2, n3);
                return;
            }
            case 15: {
                l.a(graphics, n2, n3, null, false);
                return;
            }
            case 16: {
                l.b(graphics, n2, n3);
                return;
            }
            case 13: {
                l.k(graphics, n2, n3);
                return;
            }
            case 1: {
                l.l(graphics, n2, n3 + 15);
                l.a();
                return;
            }
            case 4: {
                int n4 = n3 + k.a[e * 12 % (k.a.length / 2)] / 24;
                int n5 = n2 - Math.abs(k.a[e * 6 % k.a.length] / 5) + 25;
                l.a(graphics, n5, n4, 64, 20, n2, n3 - 50);
                return;
            }
            case 2: {
                l.a(graphics, n2, n3, 60);
                if (e % 5 == 0 && FlippysFlyingFrenzy.a.nextInt() > 0) {
                    l.a(3, n2 + FlippysFlyingFrenzy.a.nextInt() % 25, n3, true);
                }
                a.a(l.c);
                a.a(graphics, l.c);
                return;
            }
            case 7: {
                l.a(graphics, n2, n3, -1, false, -1, null);
                return;
            }
            case 3: {
                l.b(graphics, n2, n3 - 10, 60, 30, null, false);
                if (e % 30 < 8) {
                    l.a(graphics, n2 - 30, n3 - 10, n2 + 30, n3 + 10 - 10, false, 10, false);
                }
                if (e % 30 < 6 || e % 30 >= 11) break;
                l.a(graphics, n2, n3 + 23 - 10, n2 + 30, n3 + 10 - 10, false, 10, false);
                return;
            }
            case 9: {
                l.a(graphics, n2 - 15, n3 - 15, n2 + 20, n3 + 20, null, false);
                a.a(l.b);
                a.a(graphics, l.b);
                return;
            }
            case 21: {
                l.h(graphics, n2, n3);
                if (e % 5 == 0) {
                    l.a(1, n2, n3, true);
                }
                a.a(l.c);
                a.a(graphics, l.c);
                return;
            }
            case 14: {
                l.a(graphics, n2 -= 20, n3 += 10, n2 + 20, n3 - 20, null);
                return;
            }
            case 8: {
                l.m(graphics, n2 + 10, n3);
                l.a(6, n2 + 10, n3, false);
                l.a(6, n2 + 10, n3, false);
                a.a(l.b);
                a.a(graphics, l.b);
            }
        }
    }

    private static void b(Graphics graphics, int n, int n2) {
        if (Math.abs(H) > 0) {
            e.a.b = 5;
            a.a(n - 1, n2 - e / 5 % 2);
            a.a(graphics);
        }
        if (Math.abs(H) < J - q[3]) {
            e.a.b = 6;
            a.a(n + e.a.c + 2 + 1, n2 + e / 5 % 2);
            a.a(graphics);
        }
    }

    private void o(Graphics graphics) {
        e.a(graphics, a[5]);
        q = l;
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setClip(q[0], q[1], q[2], q[3]);
        for (int i2 = 0; i2 < j.b.length; ++i2) {
            graphics.drawString(j.a[i2], q[0], q[1] + i2 * 2 * graphics.getFont().getHeight() + H, 0);
            graphics.drawString(j.b[i2], q[0] + q[2] - graphics.getFont().stringWidth(j.b[i2]), q[1] + i2 * 2 * graphics.getFont().getHeight() + H, 0);
        }
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        e.b(graphics);
        e.r(graphics);
        this.c(graphics, this.C, u);
    }

    private void p(Graphics graphics) {
        g.b = g.d + 10;
        e.g(graphics);
        e.a(graphics, false, 0);
        this.c(graphics, this.E, s);
    }

    private static void q(Graphics graphics) {
        e.a(graphics, f.a("EnterHS"));
        Font font = FlippysFlyingFrenzy.c;
        int[] nArray = new int[]{l[2] / 7, font.getHeight() + 5};
        int n = l[3] / 2 - 2 * nArray[1] - nArray[1] / 2;
        graphics.setColor(2177593);
        graphics.fillRoundRect(l[0] + U * nArray[0] + nArray[0] / 2 - nArray[0] / 2, l[1] + V * nArray[1] + n - 2, nArray[0], font.getHeight() + 2, 6, 6);
        graphics.setColor(255, 255, 255);
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 7; ++i3) {
                if (i2 == 3 && i3 > 4) {
                    if (i3 == 5) {
                        l.a(l[0] + i3 * nArray[0] + nArray[0] / 2 - e.l.c / 2, l[1] + i2 * nArray[1] + n + (font.getHeight() / 2 - 1) - e.l.d / 2);
                        l.a(graphics);
                    }
                    if (i3 != 6) continue;
                    m.a(l[0] + i3 * nArray[0] + nArray[0] / 2 - e.m.c / 2, l[1] + i2 * nArray[1] + n + (font.getHeight() / 2 - 1) - e.m.d / 2);
                    m.a(graphics);
                    continue;
                }
                String string = "" + (char)(65 + (i2 * 7 + i3));
                graphics.drawString(string, l[0] + i3 * nArray[0] + nArray[0] / 2 - font.stringWidth(string) / 2, l[1] + i2 * nArray[1] + n, 0);
            }
        }
        e.a(graphics, "\"" + a + "\"", l[1] + 4 * nArray[1] + n, FlippysFlyingFrenzy.a - 30);
        e.b(graphics);
    }

    private static void r(Graphics graphics) {
        e.b(graphics, FlippysFlyingFrenzy.a / 2 - e.a.c, FlippysFlyingFrenzy.b - e.a.d - 3);
    }

    public static void a(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9 = (n5 << 16) / ((n6 << 16) / n3);
        graphics.setColor(n7);
        graphics.fillRect(n - 1, n2, n3 + 2, n4);
        graphics.setColor(n8);
        graphics.fillRect(n, n2 + 1, n9, n4 - 2);
    }

    public static void a(Graphics graphics, int n) {
        FlippysFlyingFrenzy.b.g = n;
        FlippysFlyingFrenzy.b.b = 0;
        if (n == 4 && e % 10 > 5) {
            FlippysFlyingFrenzy.b.b = 2;
        }
        FlippysFlyingFrenzy.b.a(FlippysFlyingFrenzy.d.e + FlippysFlyingFrenzy.d.c / 2 - FlippysFlyingFrenzy.b.a[n].getWidth() / 2, FlippysFlyingFrenzy.d.f + FlippysFlyingFrenzy.d.d / 2 - FlippysFlyingFrenzy.b.a[n].getHeight() / 2 + 10);
        FlippysFlyingFrenzy.b.a(graphics);
    }

    private static void a(Graphics graphics, String string) {
        graphics.setColor(255, 255, 255);
        graphics.setFont(FlippysFlyingFrenzy.c);
        e.a(graphics, string, FlippysFlyingFrenzy.a / 2 - Math.min(graphics.getFont().stringWidth(string), FlippysFlyingFrenzy.a - 30) / 2, 10, Math.min(graphics.getFont().stringWidth(string), FlippysFlyingFrenzy.a - 30));
    }

    public static void d() {
        if (j == -1 && k == -1) {
            if (n < 100) {
                if ((n += 8) > 100) {
                    n = 100;
                }
            } else {
                l.i = 0;
                l.a.a = 0;
                l.a = 0L;
                n = 100;
            }
        }
        if (m == 110) {
            n = 100;
        }
        if (n > 20) {
            o = o < 100 ? (o += 4) : 102;
        }
        for (int i2 = 0; i2 < g.length; i2 += 2) {
            if (j == -1 && k == -1) {
                e.i[i2 / 2] = e.a(h[i2 / 2], n);
                e.f[i2 / 2] = e.a(e[i2 / 2], n);
            }
            int[] nArray = e.a(d[0], d[1], f[i2], f[i2 + 1], (e + i2 / 2 * 11) * 8 % 360);
            e.g[i2] = nArray[0];
            e.g[i2 + 1] = nArray[1];
        }
    }

    public static int a(int n, int n2) {
        int n3 = (n <<= 8) / 100;
        int n4 = n3 * n2;
        return n4 >>= 8;
    }

    public static int b(int n, int n2) {
        int n3 = (n <<= 8) / 100;
        int n4 = (n2 <<= 8) / n3;
        return n4;
    }

    public static int[] a(int n, int n2, int n3, int n4, int n5) {
        int[] nArray = new int[2];
        int n6 = k.a[n5 % 360] << 8;
        int n7 = k.a[(n5 + 90) % 360] << 8;
        nArray[0] = (n3 * n7 - n4 * n6 >> 16) + n;
        nArray[1] = (n4 * n7 + n3 * n6 >> 16) + n2;
        return nArray;
    }

    public static void c(Graphics graphics) {
        graphics.setColor(2177593);
        graphics.fillRect(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
        if (n <= 100) {
            p = k[0] - e.a(k[0], n);
            q = k[1] - e.a(k[1], n);
            r = e.a(FlippysFlyingFrenzy.b - (k[1] + k[3]), n);
            if (n == 100) {
                p = 0;
                q = 0;
            }
        }
        graphics.setClip(k[0] - p, k[1] - q, k[2] + 2 * p, k[3] + 2 * q);
        if (n < 100) {
            a.a(graphics);
            a.b(graphics);
        }
        if (j > k && j != -1 && e - j >= l) {
            graphics.setColor(3827813);
            graphics.fillRect(k[0], k[1], k[2], k[3]);
        } else {
            for (int i2 = g.length - 2; i2 >= 0; i2 -= 2) {
                graphics.setColor(2177593);
                if (i2 % 4 == 0) {
                    graphics.setColor(3827813);
                }
                graphics.fillArc(g[i2] - i[i2 / 2] / 2, g[i2 + 1] - i[i2 / 2] / 2, i[i2 / 2], i[i2 / 2], 0, 360);
            }
        }
        e.o.b = 0;
        o.a(k[0] - p, k[1] - q);
        o.a(graphics);
        e.o.b = 5;
        o.a(1 + k[0] - p + k[2] + 2 * p - e.o.c, k[1] - q);
        o.a(graphics);
        e.o.b = 3;
        o.a(1 + k[0] - p + k[2] + 2 * p - e.o.c, k[1] - q + k[3] + 2 * q - e.o.d + 1);
        o.a(graphics);
        e.o.b = 6;
        o.a(k[0] - p, k[1] - q + k[3] + 2 * q - e.o.d + 1);
        o.a(graphics);
    }

    public static void a(Graphics graphics, boolean bl, int n) {
        int n2 = g.b;
        if (e.n > 0) {
            n2 = g.b - r;
        }
        if (bl) {
            FlippysFlyingFrenzy.c.b = 0;
            FlippysFlyingFrenzy.c.a(FlippysFlyingFrenzy.a / 2 - FlippysFlyingFrenzy.a.c - FlippysFlyingFrenzy.c.c + 15, 3 + FlippysFlyingFrenzy.b - FlippysFlyingFrenzy.c.d + g.c[e / 2 % g.c.length] + n2 - g.d);
            FlippysFlyingFrenzy.c.a(graphics);
            FlippysFlyingFrenzy.c.b = 2;
            FlippysFlyingFrenzy.c.a(FlippysFlyingFrenzy.a / 2 + FlippysFlyingFrenzy.a.c - 15, 3 + FlippysFlyingFrenzy.b - FlippysFlyingFrenzy.c.d - g.c[e / 2 % g.c.length] + n2 - g.d);
            FlippysFlyingFrenzy.c.a(graphics);
        }
        FlippysFlyingFrenzy.d.a(FlippysFlyingFrenzy.a / 2 - FlippysFlyingFrenzy.d.c / 2, n2 + g.g + 5);
        FlippysFlyingFrenzy.a.b = 0;
        FlippysFlyingFrenzy.a.a(FlippysFlyingFrenzy.a / 2 - FlippysFlyingFrenzy.a.c, FlippysFlyingFrenzy.d.f + FlippysFlyingFrenzy.d.d - 5 + g.h);
        FlippysFlyingFrenzy.a.a(graphics);
        FlippysFlyingFrenzy.a.e = FlippysFlyingFrenzy.a / 2;
        FlippysFlyingFrenzy.a.b = 2;
        FlippysFlyingFrenzy.a.a(graphics);
        FlippysFlyingFrenzy.d.a(graphics);
        e.a(graphics, n);
    }

    private static void a(Graphics graphics, String string, int n, int n2, int n3) {
        int n4 = graphics.getFont().stringWidth(string);
        if (n4 < n3 + 1) {
            graphics.drawString(string, n, n2, 0);
            return;
        }
        graphics.setClip(n, 0, n3, FlippysFlyingFrenzy.b);
        string = string + " ";
        graphics.drawString(string, -e.a() + n, n2, 0);
        graphics.drawString(string, -e.a() + (n4 += graphics.getFont().stringWidth(" ")) + n, n2, 0);
        e.a(n4);
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
    }

    private static void a(Graphics graphics, String string, int n, int n2) {
        int n3 = graphics.getFont().stringWidth(string);
        e.a(graphics, string, FlippysFlyingFrenzy.a / 2 - Math.min(n3, n2) / 2, n, Math.min(n3, n2));
    }

    private static void a(int n) {
        int n2 = A;
        j[n2] = j[n2] + 1;
        int n3 = A++;
        j[n3] = j[n3] % n;
    }

    private static int a() {
        return j[A];
    }

    public static void a(Graphics graphics, String string, int n) {
        graphics.setColor(0, 0, 0);
        graphics.setFont(FlippysFlyingFrenzy.a);
        int n2 = graphics.getFont().stringWidth(string);
        int n3 = graphics.getFont().getHeight();
        if (n == s) {
            e.a(graphics, string, 2, FlippysFlyingFrenzy.b - n3 + 1, Math.min(n2, B));
        }
        if (n == t) {
            e.a(graphics, string, FlippysFlyingFrenzy.a / 2 - Math.min(n2, B) / 2, FlippysFlyingFrenzy.b - n3 + 1, Math.min(n2, B));
        }
        if (n == u) {
            e.a(graphics, string, FlippysFlyingFrenzy.a - 2 - Math.min(n2, B), FlippysFlyingFrenzy.b - n3 + 1, Math.min(n2, B));
        }
    }

    private void c(Graphics graphics, int n, int n2) {
        a a2 = null;
        if (n == this.C) {
            a2 = f;
        }
        if (n == this.D) {
            a2 = g;
        }
        if (n == this.E) {
            a2 = h;
        }
        if (n2 == s) {
            a2.a(2, FlippysFlyingFrenzy.b - 2 - a2.d);
        }
        if (n2 == t) {
            a2.a(FlippysFlyingFrenzy.a / 2 - a2.c / 2, FlippysFlyingFrenzy.b - 2 - a2.d);
        }
        if (n2 == u) {
            a2.a(FlippysFlyingFrenzy.a - a2.c - 2, FlippysFlyingFrenzy.b - 2 - a2.d);
        }
        a2.a(graphics);
    }

    private void d(Graphics graphics, int n, int n2) {
        a a2 = null;
        if (n == this.C) {
            a2 = f;
        }
        if (n == this.D) {
            a2 = g;
        }
        if (n == this.E) {
            a2 = h;
        }
        if (n2 == s) {
            a2.a(q[0] - 2 * G + 6, q[1] + q[3] - a2.d / 2 + G - 6);
        }
        if (n2 == t) {
            a2.a(q[0] + q[2] / 2 - a2.c / 2, q[1] + q[3] - a2.d / 2 + G - 6);
        }
        if (n2 == u) {
            a2.a(q[0] + q[2] - a2.c / 2 + G - 6, q[1] + q[3] - a2.d / 2 + G - 6);
        }
        a2.a(graphics);
    }

    private static void a(String string, Font font, int[] nArray) {
        int n;
        q = nArray;
        H = 0;
        int n2 = 0;
        int n3 = 0;
        String string2 = "";
        for (n = 0; n < b.length; ++n) {
            e.b[n] = null;
        }
        for (n = 0; n < c.length; ++n) {
            e.c[n] = null;
        }
        for (n = 0; n < string.length(); ++n) {
            if (string.charAt(n) != ' ' && string.charAt(n) != '\n') {
                string2 = string2 + string.charAt(n);
                continue;
            }
            if (font.stringWidth(string2) > nArray[2]) {
                String[] stringArray = e.a(string2, nArray[2], font);
                for (int i2 = 0; i2 < stringArray.length - 1; ++i2) {
                    e.c[n2] = stringArray[i2];
                    ++n2;
                }
                string2 = stringArray[stringArray.length - 1];
            }
            e.c[n2] = string2;
            string2 = "";
            ++n2;
            if (string.charAt(n) != '\n') continue;
            e.c[n2] = "\n";
            ++n2;
        }
        e.c[n2] = string2;
        for (n = 0; n <= n2; ++n) {
            if (b[n3] == null) {
                e.b[n3] = "";
            }
            if (c[n].equals("\n")) {
                if (b[++n3] == null) {
                    e.b[n3] = "";
                }
            } else if (font.stringWidth(b[n3].toString() + c[n] + " ") < q[2]) {
                int n4 = n3;
                b[n4] = b[n4] + c[n] + " ";
            } else {
                if (b[++n3] == null) {
                    e.b[n3] = "";
                }
                int n5 = n3;
                b[n5] = b[n5] + c[n] + " ";
            }
            e.c[n] = null;
        }
        I = n3;
        J = (I + 1) * font.getHeight();
        for (n = 0; n < c.length; ++n) {
            e.c[n] = null;
        }
    }

    private static String[] a(String string, int n, Font font) {
        String[] stringArray = new String[e.c(font.stringWidth(string), n)];
        int n2 = string.length() / stringArray.length;
        if (font.stringWidth(string) % n != 0) {
            ++n2;
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = i2 == stringArray.length - 1 ? string.substring(i2 * n2, string.length()) + " " : string.substring(i2 * n2, i2 * n2 + n2) + " ";
        }
        return stringArray;
    }

    private static int c(int n, int n2) {
        if (n % n2 == 0) {
            return n / n2 + 1;
        }
        return n / n2 + 2;
    }

    private static void s(Graphics graphics) {
        graphics.setFont(FlippysFlyingFrenzy.b);
        graphics.setClip(q[0], q[1], q[2], q[3]);
        for (int i2 = 0; i2 < b.length; ++i2) {
            int n = q[1] + i2 * graphics.getFont().getHeight() + H;
            if (b[i2] == null) break;
            if (n + graphics.getFont().getHeight() <= q[1] || n >= q[1] + q[3]) continue;
            graphics.drawString(b[i2].toString(), q[0], q[1] + i2 * graphics.getFont().getHeight() + H, 0);
        }
        graphics.setClip(0, 0, FlippysFlyingFrenzy.a, FlippysFlyingFrenzy.b);
    }

    private static void a(boolean bl) {
        c = 0;
        if (d && d == 0) {
            U = 0;
            V = 0;
            n = 300;
            j = e - l - 1;
            k = e - l * 2 - 1;
            if (!bl && d) {
                m = 109;
                z = 109;
            } else {
                m = 110;
                z = 110;
            }
            d = false;
            return;
        }
        e.o();
    }

    private static void o() {
        c = 0;
        h.i = 0;
        j = -1;
        k = -1;
        R = 0;
        g.b = g.d;
        m = 100;
    }

    public static void e() {
        if (m == 0 && !e && !e.a.a) {
            Q = 0;
            R = 0;
            N = 0;
            O = 0;
            J = 2 * M;
            q = m;
            e = true;
        }
    }

    static {
        c = 0;
        d = 0;
        e = 1;
        a = 65L;
        b = false;
        c = false;
        d = false;
        a = new int[22];
        b = new int[22];
        c = new int[21];
        a = new String[8];
        i = 0;
        j = -1;
        k = -1;
        l = 7;
        m = 100;
        z = -1;
        g = false;
        d = new int[]{FlippysFlyingFrenzy.a / 2, FlippysFlyingFrenzy.b / 2};
        e = new int[]{5, 0, 10, 0, 10, 0, 10, 0, 10, 0, 10, 0};
        f = new int[]{5, 0, 10, 0, 10, 0, 10, 0, 10, 0, 10, 0};
        g = new int[e.length];
        h = new int[]{35, 60, 130, 180, 230, 300};
        i = new int[]{35, 60, 130, 180, 230, 300};
        n = 0;
        o = 0;
        p = 0;
        q = 0;
        r = 0;
        j = new int[10];
        A = 0;
        FlippysFlyingFrenzy.c.getHeight();
        FlippysFlyingFrenzy.b.getHeight();
        s = 0;
        t = 1;
        u = 2;
        B = FlippysFlyingFrenzy.a / 3 - 10;
        F = 10;
        k = new int[4];
        l = new int[4];
        m = new int[4];
        n = new int[4];
        o = new int[4];
        p = new int[4];
        G = 10;
        b = new String[80];
        c = new String[400];
        M = FlippysFlyingFrenzy.b.getHeight() + 10;
        N = 0;
        O = 0;
        Q = 0;
        R = 0;
        U = 0;
        V = 0;
        a = "";
        r = new int[5];
        s = new int[5];
        t = new int[5];
        u = new int[5];
        v = new int[5];
        w = 0x699996;
        ad = (w >> 16 & 0xFF) - 33;
        ae = (w >> 8 & 0xFF) - 58;
        af = (w & 0xFF) - 57;
        x = 1;
    }
}

