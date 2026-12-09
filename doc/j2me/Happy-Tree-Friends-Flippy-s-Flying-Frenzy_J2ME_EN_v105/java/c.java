/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public byte a;
    public boolean a;
    public byte b;
    public boolean b = false;
    public boolean c = false;
    public int[] a = true;
    public int m;
    public int n = -1;
    public int o = -1;
    public int p = -100;
    public int q = 0;
    public int r = 0;

    public c() {
        this(0, 0, 0, 0);
    }

    public c(int n, int n2, int n3, int n4) {
        this.a = n;
        this.b = n2;
        this.c = n3;
        this.d = n4;
        this.e = n;
        this.f = n2;
        this.i = n3;
        this.j = n4;
        this.g = n;
        this.h = n2;
        this.a = true;
    }

    public c(int n, int n2) {
        this(0, 0, n, n2);
    }

    public final boolean a(int n, int n2) {
        return this.b(n, n2);
    }

    private boolean b(int n, int n2) {
        return n >= this.a && n - this.a < this.c && n2 >= this.b && n2 - this.b < this.d;
    }

    public final boolean a(c c2) {
        return c2.a + c2.c > this.a && c2.b + c2.d > this.b && c2.a < this.a + this.c && c2.b < this.b + this.d;
    }

    public final boolean b(c c2) {
        return c2.a + c2.c > this.e && c2.b + c2.d > this.f && c2.a < this.e + this.i && c2.b < this.f + this.j;
    }
}

