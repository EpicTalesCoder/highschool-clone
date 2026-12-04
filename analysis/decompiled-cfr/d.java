/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class d
implements l {
    static h[] a = null;
    static boolean[] a = null;
    static h[] b = null;
    static boolean[][] a = null;
    static boolean[][] b = null;
    static h[] c = null;
    public static int a;
    static int b;
    static int c;
    static int d;
    static int e;
    static int f;
    static int g;
    static int[] a;
    static int h;
    static boolean a;
    static int i;
    static boolean b;
    static int[][] a;
    static int[][] b;
    static Image[][] a;
    static Image[][] b;
    static d[] a;
    static int[][] c;
    static int j;
    public d a;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    static int[] b;
    public int p;
    public int q;
    public int r;
    public int s;
    static int t;
    static int u;
    static int v;
    static int w;
    static int x;
    static int y;
    static int z;
    static boolean c;
    static boolean d;
    static boolean e;
    static boolean f;
    public d[] b;
    public static int A;
    public static int B;
    public static int C;
    static int D;
    static int E;
    d b;
    d c;
    int F = -1;
    int G;
    int H;
    boolean g;
    public static int[] c;
    public static int[] d;
    public static int I;
    public static int J;
    public static int K;
    int L;
    int M;
    int N;
    int O;
    int P;
    int Q;
    int R;
    int S;
    int T;
    int U;
    int V;
    int W;
    int[] e;
    public static int X;
    public static int Y;
    public static int Z;
    public static int[] f;
    public static int[][] d;
    public static int aa;
    public static int ab;
    public static int ac;
    public static int ad;
    g a = null;
    g b;
    public static int[] g;
    public static boolean h;

    d() {
    }

    static void a() {
        a = new h[21];
        a = new boolean[21];
        b = new h[7];
        c = new h[7];
        a = new boolean[7][55];
        b = new boolean[14][8];
    }

    static void b() {
        a = new boolean[21];
        if (b == null) {
            b = new h[7];
        }
        a = new boolean[7][55];
        b = new boolean[14][8];
    }

    static void c() {
        a = null;
        a = null;
        b = null;
        a = null;
        b = null;
        c = null;
    }

    static boolean a(int n2) {
        if (a[n2] && a[n2] == null) {
            int n3 = 0;
            if (n2 == 6) {
                n3 = f.cm;
            }
            d.a[n2] = f.a(n2, 1 << n3, true, true);
            if (a[n2] != null) {
                a[n2].c(n3);
            }
            return false;
        }
        return true;
    }

    static void a(int n2) {
        if (a[n2] != null && n2 < 21) {
            a[n2].a(0, f.a(0 + n2 * 2));
            a[n2].a(1, f.a(1 + n2 * 2));
            d.a[n2].o = 0;
        }
    }

    static void d() {
        for (int i2 = 0; i2 < 21; ++i2) {
            if (a[i2] && i2 != 6) continue;
            d.a[i2] = null;
        }
    }

    static boolean b(int n2) {
        for (int i2 = 0; i2 < 55; ++i2) {
            if (!a[n2][i2]) continue;
            if (b[n2] == null) {
                d.b[n2] = new h();
                d.b[n2] = f.a(n2, d.d(n2), false, false);
            } else {
                d.c[n2] = new h();
                d.c[n2] = f.a(n2, d.d(n2), false, false);
                c[n2].a(b[n2]);
            }
            return false;
        }
        return true;
    }

    static boolean a(int n2, boolean bl, boolean bl2) {
        if (b[n2] != null) {
            f.d();
            f.a(f.a[n2]);
            int n3 = 0;
            while (true) {
                h h2 = b[n2];
                if (n3 >= h2.q) break;
                if (c[n2] == null) {
                    b[n2].b();
                } else {
                    c[n2].b();
                }
                for (int i2 = 0; i2 < f.R[n2]; ++i2) {
                    if (d.c(n2, i2) != n3 || !a[n2][i2]) continue;
                    if (c[n2] == null) {
                        b[n2].c(d.c(n2, i2));
                        b[n2].a(i2, f.a(i2));
                    } else {
                        b[n2].c(d.c(n2, i2));
                        b[n2].a(i2, f.a(i2));
                        c[n2].c(d.c(n2, i2));
                        c[n2].a(i2, f.a(i2));
                    }
                    if (!bl) continue;
                    if (c[n2] == null) {
                        d.b[n2].o = i2;
                        b[n2].b(0, -1);
                        continue;
                    }
                    d.c[n2].o = i2;
                    c[n2].b(0, -1);
                }
                if (c[n2] == null) {
                    b[n2].b(n3);
                    b[n2].a(n3);
                    b[n2].c();
                } else {
                    c[n2].b(n3);
                    c[n2].a(n3);
                    c[n2].c();
                    b[n2].a(c[n2]);
                }
                ++n3;
            }
            if (bl && bl2) {
                if (c[n2] != null) {
                    h h3 = c[n2];
                    h3.a(true);
                }
                h h4 = b[n2];
                h4.a(true);
            }
            d.c[n2] = null;
            return false;
        }
        return true;
    }

    public static void e() {
        int n2;
        a = new Image[a.length][];
        for (n2 = 0; n2 < a.length; ++n2) {
            d.a[n2] = new Image[a[n2].length];
        }
        b = new Image[b.length][];
        for (n2 = 0; n2 < b.length; ++n2) {
            d.b[n2] = new Image[b[n2].length];
        }
    }

    private void C() {
        this.k();
        switch (this.G) {
            case 10: {
                return;
            }
            case 15: {
                if (this.a == null) {
                    this.a = new g(b[this.L], this.S, this.T);
                    this.a.a(this.M, -1);
                }
                d.a(0, this);
                e = false;
                f = false;
                if (f.P == this.e[1] || f.cj != 16 || f.ck != 5 && f.ck != 3) break;
                this.e[1] = f.P;
                this.e[4] = f.Q;
                return;
            }
            case 4: {
                if (this.a != null) break;
                this.a = new g(b[this.L], this.S, this.T);
                this.a.a(this.M, -1);
                return;
            }
            case 16: {
                if (this.a == null) {
                    if (a[this.L] == null) {
                        return;
                    }
                    this.a = new g(a[this.L], this.S, this.T);
                }
                if (this.e[5] == 1) {
                    this.g = true;
                }
                if (this.g) break;
                f.b(this);
                return;
            }
            case 6: {
                this.e[5] = 0;
                this.e[6] = 0;
                if (this.a == null) {
                    this.a = new g(a[this.L], this.S, this.T);
                    this.a.a(this.M, 1);
                    this.a.a(this.a.b() - 1);
                }
                f.b(this);
                return;
            }
            case 17: {
                if (this.a == null) {
                    if (a[this.L] == null) {
                        return;
                    }
                    if (this.e[5] != -1) {
                        this.M = this.e[5];
                    }
                    this.a = new g(a[this.L], this.S, this.T);
                    this.a.a(this.M, -1);
                }
                f.b(this);
                return;
            }
            case 26: {
                if (this.a != null) break;
                this.a = new g(a[this.L], this.S, this.T);
                this.a.a(this.M, -1);
                return;
            }
            case 51: {
                if (this.a != null) break;
                this.a = new g(f.a[6], f.a(this.R), f.a(this.Q));
                return;
            }
            case 18: {
                if (this.a != null) break;
                this.a = new g(f.a[9], 0, 0);
                return;
            }
            case 53: {
                this.e[4] = 1;
            }
        }
    }

    static void f() {
        for (int i2 = 0; i2 < 5; ++i2) {
            d.f(i2);
        }
    }

    private static void f(int n2) {
        d d2 = a[n2];
        d d3 = null;
        while (d2 != null) {
            block4: {
                block3: {
                    d3 = d2.b;
                    if (d2.G != 16 && d2.G != 4 && d2.G != 6 && d2.G != 17 && d2.G != 25 && d2.G != 26 && d2.G != 27 && d2.G != 14 && d2.G != 5 && d2.G != 19 && d2.G != 22 && d2.G != 23 && d2.G != 2) break block3;
                    d2.k();
                    if (!d2.c()) break block4;
                }
                d2.j();
            }
            d2 = d3;
        }
    }

    static d a(int n2) {
        if (n2 == -2) {
            return f.d;
        }
        for (int i2 = 0; i2 < 5; ++i2) {
            d d2 = d.a(n2, i2);
            if (d2 == null) continue;
            return d2;
        }
        return null;
    }

    static d a(int n2, int n3) {
        if (n2 == -2) {
            return f.d;
        }
        d d2 = a[n3];
        while (d2 != null) {
            if (d2.H == n2) {
                return d2;
            }
            d2 = d2.b;
        }
        return null;
    }

    static void g() {
        for (int i2 = 0; i2 < 5; ++i2) {
            d.g(i2);
        }
    }

    private static void g(int n2) {
        int n3;
        d d2 = a[n2];
        if (f.af) {
            j = 0;
            while (d2 != null) {
                if (d2.G == 10) {
                    for (n3 = 0; n3 < f.T[f.ck]; ++n3) {
                        g.a(null, 0, 30, n3);
                    }
                }
                if (d2.G == 16 && d2.e[6] == 0) {
                    d2.W |= 4;
                    d2.E();
                    d2.W &= 0xFFFFFFFB;
                }
                d2 = d2.b;
            }
        }
        d2 = a[n2];
        while (d2 != null) {
            if (d2.G == 10) {
                for (n3 = 0; n3 < f.T[f.ck]; ++n3) {
                    g.a(null, 0, 30, n3);
                }
            }
            d2.E();
            d2 = d2.b;
        }
    }

    static void h() {
        for (int i2 = 0; i2 < 5; ++i2) {
            d.h(i2);
        }
    }

    private static void h(int n2) {
        while (a[n2] != null) {
            d.a[n2].a = null;
            a[n2].D();
        }
        d.a[n2] = null;
    }

    private static void a(d d2, int n2) {
        d2.F = n2;
        d d3 = null;
        d d4 = a[n2];
        while (d4 != null && d2.c() > d4.c()) {
            d3 = d4;
            d4 = d4.b;
        }
        d2.c = d3;
        d2.b = d4;
        if (d3 == null) {
            d.a[n2] = d2;
        } else {
            d3.b = d2;
        }
        if (d4 != null) {
            d4.c = d2;
        }
    }

    static void b(int n2) {
        d d2 = a[n2];
        while (d2 != null) {
            if ((d2.W & 1) != 0) {
                d.a(d2);
                d2.W &= 0xFFFFFFFE;
            }
            d2 = d2.b;
        }
    }

    static void a(d d2) {
        if (d2.b != null && d2.c() > d2.b.c() || d2.c != null && d2.c() < d2.c.c()) {
            int n2 = d2.F;
            d2.D();
            d.a(d2, n2);
        }
    }

    private void D() {
        if (this.c != null) {
            this.c.b = this.b;
        } else {
            d.a[this.F] = this.b;
        }
        if (this.b != null) {
            this.b.c = this.c;
        }
        this.F = -1;
        this.b = null;
        this.c = null;
    }

    static void i() {
        for (int i2 = 0; i2 < 5; ++i2) {
            d.i(i2);
        }
    }

    private static void i(int n2) {
        d d2 = a[n2];
        while (d2 != null) {
            d2.C();
            d2 = d2.b;
        }
    }

    private void a(int[] nArray) {
        this.G = nArray[0];
        this.H = nArray[1];
        int n2 = nArray[2];
        this.R = n2 << 8;
        int n3 = nArray[3];
        this.Q = n3 << 8;
        this.L = -1;
        this.N = -1;
        switch (this.G) {
            case 10: {
                this.P = 0;
                for (int i2 = 0; i2 < f.T[f.ck]; ++i2) {
                    g.a(i2, f.a(this.R), f.a(this.Q));
                }
                break;
            }
            case 6: {
                this.P = 100;
                this.L = nArray[4];
                this.g = false;
                this.e = new int[7];
                this.e[0] = nArray[5];
                this.e[1] = nArray[6];
                this.e[2] = nArray[7];
                this.e[3] = nArray[8];
                this.e[4] = nArray[9];
                this.e[5] = 0;
                this.M = this.e[1];
                break;
            }
            case 13: {
                this.P = 100;
                b = new int[4];
                this.b(f.d);
                break;
            }
            case 15: {
                this.e = new int[7];
                this.P = 100;
                this.M = 0;
                this.O = 0;
                this.g = false;
                if (g == 0) {
                    this.e[1] = nArray[5];
                    this.e[2] = nArray[6];
                    this.e[3] = nArray[7];
                    this.e[4] = nArray[8];
                    this.L = nArray[4];
                } else if (g == 1) {
                    this.e[1] = nArray[10];
                    this.e[2] = nArray[11];
                    this.e[3] = nArray[12];
                    this.e[4] = nArray[13];
                    this.L = nArray[9];
                }
                this.N = this.e[2];
                this.b = new d[8];
                break;
            }
            case 4: {
                this.e = new int[27];
                this.e[13] = 0;
                if (g == 0 && nArray[6] != -1) {
                    this.e[1] = nArray[6];
                    this.e[2] = nArray[7];
                    this.e[3] = nArray[8];
                    this.e[0] = nArray[5];
                    this.e[4] = nArray[24];
                    this.L = nArray[4];
                } else if (g == 1 && nArray[11] != -1) {
                    this.e[1] = nArray[11];
                    this.e[2] = nArray[12];
                    this.e[3] = nArray[13];
                    this.e[0] = nArray[10];
                    this.e[4] = nArray[25];
                    this.L = nArray[9];
                }
                this.e[24] = nArray[22];
                this.e[5] = nArray[19];
                this.e[6] = nArray[14];
                this.e[7] = nArray[15];
                this.e[8] = nArray[16];
                this.e[15] = nArray[17];
                this.e[17] = nArray[18];
                this.M = this.e[0];
                this.N = this.e[2];
                this.e[18] = 0;
                if (this.e[24] == 1) {
                    this.e[18] = 1;
                }
                this.e[12] = this.e[0] % 4;
                this.P = 100;
                this.O = 0;
                this.g = false;
                this.e[20] = -1;
                this.e[21] = nArray[20];
                this.e[22] = nArray[21];
                this.e[25] = nArray[23] - 1;
                if (this.e[25] >= 0) {
                    if (f.a(4, this.e[25])) {
                        this.g = true;
                    } else {
                        this.e[17] = 1;
                    }
                }
                if (this.e[25] >= 0 || this.e[7] <= 0) break;
                d.j(this.H);
                break;
            }
            case 16: {
                if (nArray[13] == 1) {
                    this.G = -1;
                    return;
                }
                this.L = nArray[5];
                this.P = nArray[8];
                this.g = nArray[4] == 0;
                this.e = new int[7];
                this.e[0] = nArray[6];
                this.e[1] = nArray[7];
                this.e[2] = nArray[9] + (this.H > 10000 ? 10000 : 0);
                this.e[3] = nArray[10];
                this.e[4] = nArray[11];
                this.e[5] = nArray[12];
                this.e[6] = nArray[14];
                if (this.P > 100) {
                    this.e[6] = 1;
                }
                int n4 = this.e[4];
                this.Q += n4 << 8;
                break;
            }
            case 17: {
                if (nArray[13] == 1) {
                    this.G = -1;
                    return;
                }
                this.P = nArray[8];
                this.L = nArray[5];
                this.M = nArray[6];
                this.g = nArray[4] == 0;
                this.e = new int[7];
                this.e[0] = nArray[7];
                this.e[2] = nArray[10] + (this.H > 10000 ? 10000 : 0);
                this.e[3] = nArray[11];
                this.e[1] = nArray[9] + 10000;
                this.e[4] = nArray[12];
                this.e[5] = -1;
                int n5 = this.e[4];
                this.Q += n5 << 8;
                break;
            }
            case 26: {
                this.P = nArray[11];
                this.L = nArray[5];
                this.M = nArray[8];
                this.g = nArray[4] == 0;
                this.e = new int[8];
                this.e[0] = nArray[6];
                this.e[1] = nArray[7] - 1;
                this.e[2] = nArray[8];
                this.e[3] = nArray[9];
                this.e[4] = nArray[10];
                this.e[5] = nArray[12];
                this.e[6] = nArray[13];
                if (!f.a(this.e[0], this.e[1])) break;
                if (f.h[this.e[0]][8] == 1) {
                    this.e[7] = 1;
                    this.M = this.e[3];
                    break;
                }
                this.G = -1;
                this.g = true;
                break;
            }
            case 51: {
                this.e = new int[2];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.g = false;
                this.P = 100;
                break;
            }
            case 52: {
                this.e = new int[11];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                this.e[6] = nArray[10];
                this.e[7] = nArray[11];
                this.e[8] = nArray[12];
                this.e[9] = nArray[13];
                this.e[10] = nArray[14];
                break;
            }
            case 53: {
                if (nArray[8] == 1) {
                    this.G = -1;
                    return;
                }
                this.e = new int[5];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                break;
            }
            case 54: {
                this.e = new int[5];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                break;
            }
            case 55: {
                this.e = new int[6];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                break;
            }
            case 56: {
                this.e = new int[10];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                this.e[6] = nArray[10];
                this.e[7] = nArray[11];
                this.e[8] = nArray[12];
                break;
            }
            case 3: {
                this.e = new int[13];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                this.e[6] = nArray[10];
                this.e[7] = nArray[11];
                this.e[8] = nArray[12];
                this.e[9] = nArray[13];
                this.e[10] = nArray[14];
                this.e[11] = nArray[15];
                this.e[12] = nArray[16];
                break;
            }
            case 5: {
                this.e = new int[6];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                break;
            }
            case 18: {
                this.P = 100;
                this.e = new int[6];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.g = false;
                i = 150;
                b = true;
                break;
            }
            case 19: {
                this.e = new int[2];
                this.e[1] = nArray[5];
                this.e[0] = nArray[4];
                break;
            }
            case 20: {
                this.e = new int[17];
                this.e[0] = nArray[4];
                this.e[1] = nArray[5];
                this.e[2] = nArray[6];
                this.e[3] = nArray[7];
                this.e[4] = nArray[8];
                this.e[5] = nArray[9];
                this.e[6] = nArray[10];
                this.e[7] = nArray[11];
                this.e[8] = nArray[12];
                this.e[9] = nArray[13];
                this.e[10] = nArray[14];
                this.e[11] = nArray[15];
                this.e[12] = nArray[16];
                this.e[13] = nArray[17];
                this.e[14] = nArray[18];
                this.e[15] = nArray[19];
                this.e[16] = nArray[20];
                break;
            }
            case 1: {
                break;
            }
            case 21: {
                break;
            }
            case 23: {
                this.e = new int[1];
                this.e[0] = nArray[4];
                this.P = 1000;
                break;
            }
            default: {
                this.G = -1;
            }
        }
        if (this.L > -1 && this.G != 15 && this.G != 4 && this.L < 21) {
            d.a[this.L] = true;
        }
        this.W |= 1;
    }

    /*
     * Unable to fully structure code
     */
    final void j() {
        if (this.a != null) {
            if (this.G == 15) {
                this.a.b(f.cz * d.J / 100);
            } else {
                this.a.b(f.cz);
            }
        }
        if (!(this.U == this.R && this.V == this.Q || this.b())) {
            this.W |= 1;
        }
        this.U = this.R;
        this.V = this.Q;
        switch (this.G) {
            case 10: {
                return;
            }
            case 13: {
                return;
            }
            case 15: {
                v0 = d.c = (d.c -= f.cz) > 0 ? d.c : 0;
                if (f.aK) {
                    return;
                }
                if (f.av != 0 && !f.ad) {
                    return;
                }
                if (f.bO != 0) {
                    return;
                }
                if (f.ad && d.C != this.H && d.C != -2) {
                    return;
                }
                d.g(this);
                d.f(this);
                return;
            }
            case 6: {
                this.N();
                return;
            }
            case 17: {
                this.e[5] = this.M;
                return;
            }
            case 56: {
                if (this.e[0] != 1) break;
                d.d(this);
                return;
            }
            case 4: {
                if (f.bL == 0) {
                    f.a(this, 1);
                }
                if (f.bL != 1 || f.aF != this.H) {
                    this.J();
                }
                if (f.bL != 0 || this.g) break;
                f.a(this, 0);
                return;
            }
            case 18: {
                this.g = f.bL != 0 ? true : (f.ax < 0 ? true : f.f[f.ax][5] == 1);
                if (f.ae) {
                    this.g = false;
                }
                if (this.g) {
                    return;
                }
                if ((this.S - f.d.S < 0 ? -(this.S - f.d.S) : this.S - f.d.S) >= 40 || (this.T - f.d.T < 0 ? -(this.T - f.d.T) : this.T - f.d.T) >= 40) ** GOTO lbl59
                if (!d.b) ** GOTO lbl58
                if ((d.i -= f.cz) < 0) {
                    d.i = 0;
                    d.b = false;
                }
                ** GOTO lbl61
lbl58:
                // 1 sources

                if ((d.i += f.cz) <= 150) ** GOTO lbl61
lbl59:
                // 2 sources

                d.i = 150;
                d.b = true;
lbl61:
                // 3 sources

                if (f.ae) {
                    this.R = f.bv;
                    this.Q = f.bw;
                } else {
                    for (var1_1 = 0; var1_1 < 5; ++var1_1) {
                        var2_2 = 2;
                        if (var1_1 > 0) {
                            var2_2 = 6 + 3 * (var1_1 - 1);
                        }
                        if (f.f[f.ax][var2_2] < 0) continue;
                        var3_3 = f.f[f.ax][18 + (var1_1 << 1) + 0];
                        this.R = var3_3 << 8;
                        var4_4 = f.f[f.ax][18 + (var1_1 << 1) + 1];
                        this.Q = var4_4 << 8;
                        break;
                    }
                }
                this.k();
                if (this.c()) {
                    this.a.a(28, -1);
                    if (this.F != 1) {
                        this.D();
                        d.a(this, 1);
                    }
                } else if (f.d != null) {
                    if (this.S > 10 && this.S < 166) {
                        if (this.T < f.d.T) {
                            this.a.a(29, -1);
                        } else {
                            this.a.a(33, -1);
                        }
                    } else if (this.T > 70 && this.T < 200) {
                        if (this.S > f.d.S) {
                            this.a.a(31, -1);
                        } else {
                            this.a.a(35, -1);
                        }
                    } else if (this.S > f.d.S) {
                        if (this.T < f.d.T) {
                            this.a.a(30, -1);
                        } else {
                            this.a.a(32, -1);
                        }
                    } else if (this.T < f.d.T) {
                        this.a.a(36, -1);
                    } else {
                        this.a.a(34, -1);
                    }
                    if (this.S < 10) {
                        this.S = 10;
                    } else if (this.S > 166) {
                        this.S = 166;
                    }
                    if (this.T < 70) {
                        this.T = 70;
                    } else if (this.T > 200) {
                        this.T = 200;
                    }
                    if (this.S < 53 && this.T > 168) {
                        this.T = 168;
                    }
                    if (this.F != 2) {
                        this.D();
                        d.a(this, 2);
                    }
                }
                var8_5 = this.T;
                var7_6 = this.S;
                var6_7 = this.a;
                this.a.a = var7_6;
                var6_7.b = var8_5;
                return;
            }
            case 16: {
                if (this.e[5] != 1 || d.a(this.R, this.Q, f.d.R, f.d.Q) > 7680) break;
                this.g = false;
                this.e[5] = 0;
                return;
            }
            case -1: {
                this.D();
            }
        }
    }

    private boolean b() {
        return this.G == 27 || this.G == 102;
    }

    /*
     * Unable to fully structure code
     */
    private void E() {
        block43: {
            if (this.G == 52 || this.G == 13 || this.G == 55 || this.G == 53 || this.G == 54 || this.G == 5 || this.G == 3 || this.G == 20 || this.G == 1 || this.G == -1 || this.G == 24 && this.e[0] != 0 || this.G == 23 || this.G == 25 || this.G == 100 || this.G == 101 || this.G == 102 || this.G == 200 || this.G == 201 || this.G == 2 || this.G == 7 || this.G == 27 || this.G == 19) {
                return;
            }
            if (this.G != 18) {
                this.k();
            }
            if (this.G != 18) break block43;
            this.k();
            if (this.a == null) ** GOTO lbl-1000
            var51_1 = this.a;
            if (var51_1.d == 28) {
                var23_2 = this.T;
                var22_3 = this.S;
                var21_4 = this.a;
                this.a.a = var22_3;
                var21_4.b = var23_2;
            } else lbl-1000:
            // 2 sources

            {
                if (this.S < 10) {
                    this.S = 10;
                } else if (this.S > 166) {
                    this.S = 166;
                }
                if (this.T < 70) {
                    this.T = 70;
                } else if (this.T > 200) {
                    this.T = 200;
                }
                if (this.S < 53 && this.T > 168) {
                    this.T = 168;
                }
                var26_5 = this.T;
                var25_6 = this.S;
                var24_7 = this.a;
                this.a.a = var25_6;
                var24_7.b = var26_5;
            }
        }
        if (this.G != 10 && this.G != 18 && this.G != 100 && !this.c() || this.g) {
            return;
        }
        switch (this.G) {
            case 56: {
                return;
            }
            case 10: {
                g.a(f.b, 0, 30, 0);
                if (!f.am) break;
                return;
            }
            case 19: {
                return;
            }
            case 15: {
                if (this.a == null) {
                    this.a = new g(d.b[this.L], this.S, this.T);
                    d.a(this.a);
                    d.a(0, this);
                }
                if (this.a == null) break;
                var1_8 = this.e[1];
                var2_9 = this.L;
                if (!d.e) ** GOTO lbl68
                var3_10 = 0;
                var4_11 = 5;
                if (d.g == 0) {
                    var3_10 += 5;
                    var4_11 += 5;
                }
                for (var5_12 = var3_10; var5_12 < var4_11; ++var5_12) {
                    var6_13 = d.d[var5_12][0];
                    var7_14 = d.d[var5_12][1];
                    var6_13 = d.b(var2_9, var6_13);
                    var7_14 = d.b(var2_9, var7_14);
                    if (var6_13 != var1_8) continue;
                    var1_8 = var7_14;
                    ** GOTO lbl72
                }
                ** GOTO lbl72
lbl68:
                // 1 sources

                if (d.f) {
                    var2_9 = 2;
                    var1_8 = d.g == 0 ? 26 : 25;
                    var1_8 = d.b(2, var1_8);
                }
lbl72:
                // 5 sources

                var39_15 = this.a;
                var39_15.a.c(d.c(var2_9, var1_8));
                var40_16 = this.a;
                this.a.a.o = var1_8;
                var29_17 = this.T;
                var28_18 = this.S;
                var27_19 = this.a;
                this.a.a = var28_18;
                var27_19.b = var29_17;
                d.g[0] = this.S - 10;
                d.g[1] = this.T - 50;
                d.g[2] = this.S + 10;
                d.g[3] = this.T + 2;
                this.a.b();
                var3_10 = 0;
                if (f.a(d.g, false)) {
                    var3_10 = 1;
                }
                if (f.a(d.g, true)) {
                    var3_10 = 1;
                }
                if (var3_10 != 0) {
                    d.g[0] = d.g[0] - 17;
                    d.g[1] = d.g[1] - 17;
                    d.g[2] = d.g[2] + 17;
                    d.g[3] = d.g[3] + 17;
                }
                if (!f.af) break;
                d.b(d.g);
                return;
            }
            case 4: {
                if (f.bL == 24 && this.Q > f.d.Q && this.H > 0) {
                    return;
                }
                if (this.a == null) break;
                if (this.e[9] != 6) {
                    var41_20 = this.a;
                    var41_20.a.c(d.c(this.L, this.e[1]));
                    var42_21 = this.a;
                    this.a.a.o = this.e[1];
                } else {
                    var43_22 = this.a;
                    var54_23 = this.a;
                    var43_22.a.c(var54_23.e);
                }
                var32_24 = this.T;
                var31_25 = this.S;
                var30_26 = this.a;
                this.a.a = var31_25;
                var30_26.b = var32_24;
                if (f.bL == 2) {
                    d.g[0] = this.S - 10;
                    d.g[1] = this.T - 50;
                    d.g[2] = this.S + 12;
                    d.g[3] = this.T + 5;
                    f.a(d.g, false);
                }
                if (f.bL == 2) {
                    this.a.b();
                } else {
                    var44_27 = this.a;
                    var52_28 = this.a;
                    var14_29 = this.a.c;
                    var13_30 = this.a.b;
                    var12_31 = this.a.a;
                    var10_32 = var52_28.d;
                    var9_33 = f.b;
                    var8_34 = var44_27.a;
                    var8_34.a(var9_33, var10_32, 0, var12_31, var13_30, var14_29, 0, 0);
                }
                if (f.bL != 2) break;
                if (f.a(d.g, false) || f.a(d.g, true)) {
                    d.g[0] = d.g[0] - 11;
                    d.g[1] = d.g[1] - 11;
                    d.g[2] = d.g[2] + 11;
                    d.g[3] = d.g[3] + 11;
                }
                if (!f.af) break;
                d.b(d.g);
                return;
            }
            case 16: {
                if (f.af && this.e[6] == 0) {
                    if ((this.W & 4) != 0) {
                        var45_35 = this.a;
                        this.a.a.o = 0;
                        var46_36 = this.a;
                        g.a(0, var46_36.a, this.e[0], f.a(this.R), f.a(this.Q) - this.e[4], 0);
                    }
                } else if (this.a != null) {
                    var47_37 = this.a;
                    this.a.a.o = 0;
                    var48_38 = this.a;
                    var19_39 = this.T - this.e[4];
                    var18_40 = this.S;
                    var17_41 = this.e[0];
                    var16_42 = f.b;
                    var15_43 = var48_38.a;
                    var15_43.a(var16_42, var17_41, var18_40, var19_39, 0, 0, 0);
                }
                if (!f.af || this.e[6] != 1) break;
                var49_44 = this.a;
                var49_44.a.a(d.g, this.e[0], this.S, this.T, 0);
                d.b(d.g);
                return;
            }
            case 17: {
                return;
            }
            case 26: {
                if (this.a == null) break;
                var35_45 = this.T - this.e[5];
                var34_46 = this.S;
                var33_47 = this.a;
                this.a.a = var34_46;
                var33_47.b = var35_45;
                this.a.b();
                if (!f.af) break;
                var50_48 = this.a;
                var53_49 = this.a;
                var55_50 = this.a;
                var50_48.a.a(d.g, var53_49.d, var55_50.e, this.S, this.T, 0);
                d.b(d.g);
                return;
            }
            case 51: {
                if (this.e[0] != 1) break;
                var38_51 = this.T;
                var37_52 = this.S;
                var36_53 = this.a;
                this.a.a = var37_52;
                var36_53.b = var38_51;
                this.a.b();
                return;
            }
            case 18: {
                if (f.at) {
                    return;
                }
                if (this.a == null || f.d <= 1) break;
                this.a.b();
            }
        }
    }

    private boolean c() {
        block10: {
            block9: {
                if (this.G == 56 || this.G == 27 || this.G == 102) {
                    return true;
                }
                if (this.a == null) break block9;
                g g2 = this.a;
                if (g2.a != null) break block10;
            }
            return false;
        }
        if (this.G != 16 && (this.G == 4 || this.G == 15 ? this.T < 30 || this.T - 50 > f.cf || this.S + 15 < 0 || this.S - 15 > f.ce : this.T + 0 < 30 || this.T - 0 > f.cf || this.S + 0 < 0 || this.S - 0 > f.ce)) {
            return false;
        }
        if (this.G == 16) {
            d.g[0] = this.S - 40;
            d.g[1] = this.T - 50;
            d.g[2] = this.S + 40;
            d.g[3] = this.T + 50;
        } else if (this.G == 18) {
            d.g[0] = this.S - 27;
            d.g[1] = this.T - 27;
            d.g[2] = this.S + 27;
            d.g[3] = this.T + 27;
        } else {
            return true;
        }
        return g[3] >= 18 && g[1] <= f.cf + 12 && g[2] >= -12 && g[0] <= f.ce + 12;
    }

    private static void b(int[] nArray) {
        if (nArray[0] > f.cw || nArray[2] < 0) {
            return;
        }
        if (nArray[1] > f.cx || nArray[3] < 0) {
            return;
        }
        if (nArray[0] < 0) {
            nArray[0] = 0;
        }
        if (nArray[2] > f.cw) {
            nArray[2] = f.cw;
        }
        if (nArray[1] < 0) {
            nArray[1] = 0;
        }
        if (nArray[3] > f.cf) {
            nArray[3] = f.cf;
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            d.c[d.j][i2] = nArray[i2];
        }
        ++j;
    }

    final void k() {
        this.S = f.a(this.R) - g.a[0][12];
        this.T = f.a(this.Q) - g.b(0) + 30;
    }

    private int c() {
        return (this.P << 20) + (f.a(this.Q) << 10) + f.a(this.R);
    }

    final void a(int n2, int n3) {
        switch (n2) {
            case 20: {
                this.g = false;
                return;
            }
            case 21: {
                this.g = true;
                f.c(this);
                return;
            }
            case 22: {
                return;
            }
            case 23: {
                return;
            }
            case 24: {
                this.G = -1;
                return;
            }
            case 25: {
                this.P = n3;
                this.W |= 1;
            }
        }
    }

    private static void F() {
        D = f.b() != -1 ? d.c(f.b()) : 0;
        if (f.c() != -1) {
            E = d.c(f.c());
            return;
        }
        E = 0;
    }

    private static int c(int n2) {
        switch (n2) {
            case 6: {
                return 1;
            }
            case 7: {
                return 2;
            }
            case 9: {
                return 8;
            }
            case 11: {
                return 32;
            }
            case 13: {
                return 128;
            }
            case 15: {
                return 512;
            }
            case 16: {
                return 262144;
            }
            case 17: {
                return 524288;
            }
            case 1: 
            case 8: {
                return 1024;
            }
            case 2: 
            case 14: {
                return 2048;
            }
            case 3: 
            case 10: {
                return 4096;
            }
            case 4: 
            case 12: {
                return 8192;
            }
            case 5: {
                return 16384;
            }
            case 19: {
                return 32768;
            }
            case 18: {
                return 65536;
            }
        }
        return 0;
    }

    private static int a(int n2, int n3, int n4, int n5) {
        int n6 = n2 - n4;
        int n7 = n3 - n5;
        if (n6 < 0) {
            n6 = -n6;
        }
        if (n7 < 0) {
            n7 = -n7;
        }
        if (n7 >= n6) {
            if (n7 == 0) {
                return 0;
            }
            return n7 + (n6 * n6 * 110 / n7 >> 8);
        }
        if (n6 == 0) {
            return 0;
        }
        return n6 + (n7 * n7 * 110 / n6 >> 8);
    }

    public static void l() {
        int n2;
        c = new int[15];
        d = new int[7];
        for (n2 = 0; n2 < 15; ++n2) {
            d.c[n2] = -1;
        }
        for (n2 = 0; n2 < 7; ++n2) {
            d.d[n2] = -1;
        }
    }

    public static void c(int n2) {
        int n3 = 0;
        while (c[n3] > -1) {
            if (c[n3] == n2) {
                I = n3;
                d.G();
                return;
            }
            if (++n3 < 15) continue;
            return;
        }
        d.c[n3] = n2;
        I = n3;
        d.G();
    }

    public static void d(int n2) {
        for (int i2 = 0; i2 < 15 && c[i2] != n2; ++i2) {
        }
        for (int i3 = i2; i3 < 14; ++i3) {
            d.c[i3] = c[i3 + 1];
        }
        I = 0;
        d.G();
    }

    public static boolean c(int n2) {
        for (int i2 = 0; i2 < 15; ++i2) {
            if (c[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public static boolean a() {
        for (int i2 = 0; i2 < 15; ++i2) {
            if (c[i2] <= -1) continue;
            return false;
        }
        return true;
    }

    public static int a() {
        for (int i2 = 0; i2 < 14; ++i2) {
            if (c[i2] != -1) continue;
            return i2;
        }
        return 15;
    }

    private static void G() {
        int n2;
        for (n2 = 0; n2 < 7; ++n2) {
            d.d[n2] = -1;
        }
        n2 = d.a();
        if (n2 == 0) {
            return;
        }
        d.d[0] = c[I];
        if (n2 == 1) {
            return;
        }
        d.d[1] = c[(I + 1) % n2];
        if (n2 == 2) {
            return;
        }
        d.d[6] = c[(I + (n2 - 1)) % n2];
        if (n2 == 3) {
            return;
        }
        d.d[2] = c[(I + 2) % n2];
        if (n2 == 4) {
            return;
        }
        d.d[5] = c[(I + (n2 - 2)) % n2];
        if (n2 == 5) {
            return;
        }
        d.d[3] = c[(I + 3) % n2];
        if (n2 == 6) {
            return;
        }
        d.d[4] = c[(I + (n2 - 3)) % n2];
    }

    public static void m() {
        int n2 = f.a();
        if (n2 == 152 || n2 == 155) {
            return;
        }
        if (f.bL == 9) {
            return;
        }
        if (!f.aM) {
            return;
        }
        if (f.aL) {
            f.aL = false;
            f.b(14);
        }
        if (Y < X && (Y += 2) > f[19]) {
            Y = f[19];
            X = f[19];
        }
        if (Y > X) {
            Y = X;
        }
        if (Y >= f[Z] && Z < 20) {
            Y = f[Z];
            f.c(9);
        }
    }

    public static void n() {
        aa = 0;
        ab = 0;
        ac = 100;
        if (aa >= ad) {
            ad = 0;
        }
    }

    public static void o() {
        if (ab < aa) {
            if ((ab += 40 * f.cz >> 10) > aa) {
                ab = aa;
            }
            return;
        }
        if (ab > aa && (ab -= 40 * f.cz >> 10) < aa) {
            ab = aa;
        }
    }

    public static void p() {
        if (ab < ad) {
            if (!f.ao) {
                return;
            }
            if ((f.bK -= f.cz * 75 >> 10) < 0) {
                f.bK = 0;
                f.ao = false;
                return;
            }
        } else {
            f.ao = true;
            int n2 = ac - ad;
            int n3 = 50 + (100 * (ab - ad) / Math.max(1, n2) >> 1);
            if ((f.bK += f.cz * 75 >> 10) > n3) {
                f.bK = n3;
            }
        }
    }

    private static void j(int n2) {
        if (h < 30) {
            d.a[d.h++] = n2;
        }
    }

    public static void q() {
        if (a == null) {
            a = new int[30];
        }
        for (int i2 = 0; i2 < 30; ++i2) {
            d.a[i2] = 0;
        }
        h = 0;
    }

    public static void r() {
        int n2 = h / 5;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = f.a(0, h);
            d d2 = d.a(a[n3]);
            if (d2.G != 4) {
                --i2;
                continue;
            }
            if (d2.e[18] == 1) {
                --i2;
                continue;
            }
            d d3 = d.a(d2.e[18]);
            if ((d3 == null || d3.G != 3 && d3.G != 5) && !f.a(d2.e[18])) continue;
            d2.e[18] = 1;
        }
        a = null;
        h = 0;
    }

    public static void s() {
        K = -1;
    }

    public final void t() {
        if (K >= 0 && f.ax >= 0 && (K -= f.cz) >= 0) {
            f.a(f.f[f.ax][0] + 1, this.S, this.T - 70, false, false, 0, true);
        }
    }

    public static int a(boolean bl) {
        int n2 = 0;
        for (int i2 = 0; i2 < 15; ++i2) {
            if (c[i2] == -1 || !(bl ? c[i2] < 100 : c[i2] >= 100)) continue;
            n2 |= 1 << (bl ? c[i2] : c[i2] % 100);
        }
        return n2;
    }

    public static void a(int n2, boolean bl) {
        for (int i2 = 0; i2 < 30; ++i2) {
            if ((n2 >> i2 & 1) != 1) continue;
            d.c(bl ? i2 : i2 + 100 * (f.cj - 11 + 1));
        }
    }

    public static void u() {
        for (int i2 = 0; i2 < 5; ++i2) {
            f.Q[i2] = -1;
        }
    }

    public static int a(int n2, int n3) {
        switch (n2) {
            case 0: {
                switch (n3) {
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 1: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 2: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                }
                return n3;
            }
            case 3: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 4: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 5: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                }
                return n3;
            }
            case 6: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                }
                return n3;
            }
            case 7: {
                switch (n3) {
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 8: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                }
                return n3;
            }
            case 9: {
                return n3;
            }
            case 10: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                }
                return n3;
            }
            case 11: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 12: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
            case 13: {
                return n3;
            }
        }
        return n3;
    }

    public static int b(int n2, int n3) {
        switch (n2) {
            case 2: {
                switch (n3) {
                    case 8: {
                        return 3;
                    }
                    case 22: {
                        return 17;
                    }
                    case 23: {
                        return 20;
                    }
                    case 26: {
                        return 25;
                    }
                    case 27: {
                        return 0;
                    }
                    case 28: {
                        return 1;
                    }
                    case 29: {
                        return 2;
                    }
                    case 30: {
                        return 3;
                    }
                    case 31: {
                        return 4;
                    }
                    case 32: {
                        return 5;
                    }
                    case 33: {
                        return 6;
                    }
                    case 34: {
                        return 7;
                    }
                    case 35: {
                        return 3;
                    }
                    case 36: {
                        return 9;
                    }
                    case 37: {
                        return 10;
                    }
                    case 38: {
                        return 11;
                    }
                    case 45: {
                        return 41;
                    }
                    case 46: {
                        return 42;
                    }
                    case 47: {
                        return 0;
                    }
                    case 48: {
                        return 0;
                    }
                    case 49: {
                        return 12;
                    }
                }
                return n3;
            }
            case 3: {
                switch (n3) {
                    case 27: {
                        return 0;
                    }
                    case 28: {
                        return 12;
                    }
                    case 29: {
                        return 1;
                    }
                    case 30: {
                        return 2;
                    }
                    case 31: {
                        return 3;
                    }
                    case 32: {
                        return 4;
                    }
                    case 33: {
                        return 5;
                    }
                    case 34: {
                        return 6;
                    }
                    case 35: {
                        return 7;
                    }
                    case 36: {
                        return 8;
                    }
                    case 37: {
                        return 9;
                    }
                    case 38: {
                        return 10;
                    }
                    case 39: {
                        return 11;
                    }
                    case 47: {
                        return 45;
                    }
                    case 48: {
                        return 46;
                    }
                    case 49: {
                        return 45;
                    }
                    case 50: {
                        return 8;
                    }
                    case 51: {
                        return 10;
                    }
                    case 52: {
                        return 13;
                    }
                    case 53: {
                        return 14;
                    }
                }
                return n3;
            }
            case 4: {
                switch (n3) {
                    case 7: {
                        return 1;
                    }
                    case 8: {
                        return 1;
                    }
                }
                return n3;
            }
            case 5: {
                switch (n3) {
                    case 21: {
                        return 0;
                    }
                    case 22: {
                        return 1;
                    }
                    case 23: {
                        return 2;
                    }
                    case 24: {
                        return 3;
                    }
                    case 25: {
                        return 4;
                    }
                    case 26: {
                        return 5;
                    }
                    case 27: {
                        return 6;
                    }
                    case 28: {
                        return 7;
                    }
                    case 29: {
                        return 8;
                    }
                    case 30: {
                        return 9;
                    }
                    case 31: {
                        return 10;
                    }
                    case 32: {
                        return 11;
                    }
                    case 33: {
                        return 19;
                    }
                }
                return n3;
            }
            case 6: {
                switch (n3) {
                    case 2: {
                        return 0;
                    }
                }
                return n3;
            }
        }
        return n3;
    }

    public static int c(int n2, int n3) {
        switch (n2) {
            case 2: {
                switch (n3) {
                    case 0: 
                    case 27: 
                    case 39: 
                    case 40: 
                    case 41: 
                    case 45: 
                    case 47: 
                    case 48: {
                        return 0;
                    }
                    case 1: 
                    case 14: 
                    case 28: {
                        return 1;
                    }
                    case 2: 
                    case 15: 
                    case 16: 
                    case 29: {
                        return 2;
                    }
                    case 11: 
                    case 38: 
                    case 42: 
                    case 46: {
                        return 3;
                    }
                    case 12: 
                    case 13: 
                    case 43: 
                    case 44: 
                    case 49: {
                        return 4;
                    }
                    case 3: 
                    case 5: 
                    case 9: 
                    case 17: 
                    case 19: 
                    case 21: 
                    case 23: 
                    case 25: 
                    case 30: 
                    case 32: 
                    case 34: 
                    case 36: {
                        return 5;
                    }
                    case 4: 
                    case 6: 
                    case 7: 
                    case 8: 
                    case 10: 
                    case 18: 
                    case 20: 
                    case 22: 
                    case 24: 
                    case 26: 
                    case 31: 
                    case 33: 
                    case 35: 
                    case 37: {
                        return 6;
                    }
                }
                return 0;
            }
            case 3: {
                switch (n3) {
                    case 1: 
                    case 15: 
                    case 29: {
                        return 0;
                    }
                    case 2: 
                    case 16: 
                    case 17: 
                    case 30: {
                        return 1;
                    }
                    case 3: 
                    case 18: 
                    case 31: {
                        return 2;
                    }
                    case 4: 
                    case 19: 
                    case 32: {
                        return 3;
                    }
                    case 5: 
                    case 7: 
                    case 9: 
                    case 11: 
                    case 20: 
                    case 22: 
                    case 24: 
                    case 26: 
                    case 33: 
                    case 35: 
                    case 37: 
                    case 39: 
                    case 50: {
                        return 4;
                    }
                    case 6: 
                    case 8: 
                    case 10: 
                    case 21: 
                    case 23: 
                    case 25: 
                    case 34: 
                    case 36: 
                    case 38: 
                    case 51: {
                        return 5;
                    }
                    case 13: 
                    case 14: 
                    case 40: 
                    case 41: 
                    case 42: 
                    case 43: 
                    case 44: 
                    case 52: 
                    case 53: {
                        return 6;
                    }
                    case 12: 
                    case 28: 
                    case 46: 
                    case 48: {
                        return 7;
                    }
                    case 0: 
                    case 27: 
                    case 45: 
                    case 47: 
                    case 49: {
                        return 8;
                    }
                }
                return 0;
            }
            case 4: {
                switch (n3) {
                    case 0: 
                    case 4: {
                        return 0;
                    }
                    case 1: 
                    case 2: 
                    case 3: 
                    case 5: 
                    case 6: 
                    case 7: 
                    case 8: {
                        return 1;
                    }
                }
                return 0;
            }
            case 5: {
                switch (n3) {
                    case 0: 
                    case 14: 
                    case 21: {
                        return 1;
                    }
                    case 1: 
                    case 15: 
                    case 22: {
                        return 2;
                    }
                }
                return 0;
            }
            case 6: {
                switch (n3) {
                    case 1: {
                        return 0;
                    }
                    case 0: 
                    case 2: {
                        return 1;
                    }
                }
                return 0;
            }
        }
        return 0;
    }

    private static int d(int n2) {
        switch (n2) {
            case 2: {
                return 63;
            }
            case 3: {
                return 255;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 7;
            }
            case 6: {
                return 3;
            }
        }
        return 1;
    }

    public final void b(d d2) {
        if (d2 != null) {
            this.a = d2;
            this.k = 1;
        }
    }

    public final void v() {
        int n2;
        if (h) {
            return;
        }
        if (this.a != null) {
            int n3;
            int n4;
            int n5;
            int n6;
            if (f.bL == 2) {
                if (f.aq || this.a.H != -1) {
                    int n7 = f.cw >> 1;
                    this.R = this.a.R - (n7 << 8);
                    int n8 = f.cx >> 1;
                    this.Q = this.a.Q - (n8 << 8);
                    if (this.a.H == f.d.H) {
                        this.Q -= 0;
                    }
                } else {
                    int n9 = f.cw >> 1;
                    this.R = this.a.R - (n9 << 8);
                    int n10 = f.cx >> 1;
                    this.Q = this.a.Q - (n10 << 8);
                }
                if (this.R < 0 || this.Q < 0) {
                    return;
                }
                for (int i2 = 0; i2 < f.T[f.ck]; ++i2) {
                    if (f.X) continue;
                    g.a(i2, f.a(this.R), f.a(this.Q));
                }
                return;
            }
            n2 = 0;
            int n11 = 0;
            int n12 = f.a(this.R) + (this.l + this.n);
            int n13 = f.a(this.Q) + (this.m + this.o);
            int n14 = f.cw >> 1;
            this.R = this.a.R - (n14 << 8);
            int n15 = f.cx - 30 >> 1;
            this.Q = this.a.Q - (n15 << 8);
            if (this.a == f.d) {
                this.Q -= 0;
            }
            int n16 = this.n;
            this.R -= n16 << 8;
            int n17 = this.o;
            this.Q -= n17 << 8;
            this.H();
            int n18 = this.n;
            this.R += n18 << 8;
            int n19 = this.o;
            this.Q += n19 << 8;
            int n20 = f.cz;
            switch (this.k) {
                case 0: {
                    this.l += f.a(this.R) - n12;
                    this.m += f.a(this.Q) - n13;
                    if (this.p >= 0 && this.p < this.q) {
                        int n21 = this.q - this.p > 0 ? this.q - this.p : 1;
                        int n22 = this.r - f.a(this.R) + this.n;
                        n2 = Math.abs(n22) * n20 / n21;
                        int n23 = this.s - f.a(this.Q) + this.o;
                        n11 = Math.abs(n23) * n20 / n21;
                    } else {
                        int n24 = this.l;
                        n2 = Math.abs(n24);
                        int n25 = this.m;
                        n11 = Math.abs(n25);
                    }
                    this.p += n20;
                    if ((this.l != 0 || this.m != 0) && this.p < this.q) break;
                    this.k = 1;
                    break;
                }
                case 1: {
                    n2 = 3 * n20 / 70;
                    n11 = 4 * n20 / 70;
                }
            }
            if (this.m > 0) {
                int n26 = this.m = this.m - n11 > 0 ? this.m - n11 : 0;
            }
            if (this.m < 0) {
                int n27 = this.m = this.m + n11 < 0 ? this.m + n11 : 0;
            }
            if (this.l > 0) {
                int n28 = this.l = this.l - n2 > 0 ? this.l - n2 : 0;
            }
            if (this.l < 0) {
                this.l = this.l + n2 < 0 ? this.l + n2 : 0;
            }
            int n29 = this.l + this.n;
            this.R -= n29 << 8;
            int n30 = this.m + this.o;
            this.Q -= n30 << 8;
            if (f.bT > 0) {
                --f.bT;
                int n31 = f.a(0, f.bW * 2) - f.bW;
                f.bU = n31 << 8;
                int n32 = f.a(0, f.bW * 2) - f.bW;
                f.bV = n32 << 8;
            } else {
                f.bU = 0;
                f.bV = 0;
            }
            this.R += f.bU;
            this.Q += f.bV;
            if (this.k == 1) {
                this.H();
            }
            if (this.R < 0) {
                this.R = 0;
            }
            if (this.R + ((n6 = f.cw) << 8) > (n5 = g.a[0][4]) << 8) {
                int n33 = g.a[0][4] - f.cw;
                this.R = n33 << 8;
            }
            if (this.Q < 0) {
                this.Q = 0;
            }
            if (this.Q + ((n4 = f.cx) << 8) > (n3 = g.a[0][5]) << 8) {
                int n34 = g.a[0][5] - f.cx + 30;
                this.Q = n34 << 8;
            }
        }
        for (n2 = 0; n2 < f.T[f.ck]; ++n2) {
            try {
                if (f.X) continue;
                g.a(n2, f.a(this.R), f.a(this.Q));
                continue;
            }
            catch (Exception exception) {
                f.g = f.g + " " + exception;
            }
        }
    }

    public static void a(int n2, int n3, int n4, int n5) {
        d.b[0] = n2;
        d.b[1] = n3;
        d.b[2] = n4;
        d.b[3] = n5;
    }

    private void H() {
        if (f.at != -1) {
            if (f.e[f.at].e[10] == 0 && (f.at = f.au) == -1) {
                return;
            }
            int n2 = f.a(f.e[f.at].R) + f.e[f.at].e[2];
            int n3 = f.a(f.e[f.at].Q) + f.e[f.at].e[3] - b[1];
            int n4 = f.e[f.at].e[0];
            int n5 = f.e[f.at].e[1] + b[1];
            int n6 = f.cw - b[2];
            int n7 = f.cx - b[3];
            if (n7 >= n5) {
                int n8 = n3 + (n5 - n7 >> 1);
                this.Q = n8 << 8;
            } else {
                int n9 = n3;
                if (this.Q < n9 << 8) {
                    int n10 = n3;
                    this.Q = n10 << 8;
                } else {
                    int n11 = n7;
                    int n12 = n3 + n5;
                    if (this.Q + (n11 << 8) > n12 << 8) {
                        int n13 = n3 + n5 - n7;
                        this.Q = n13 << 8;
                    }
                }
            }
            if (n6 >= n4) {
                int n14 = n2 + (n4 - n6 >> 1);
                this.R = n14 << 8;
                return;
            }
            int n15 = n2;
            if (this.R < n15 << 8) {
                int n16 = n2;
                this.R = n16 << 8;
                return;
            }
            int n17 = n6;
            int n18 = n2 + n4;
            if (this.R + (n17 << 8) > n18 << 8) {
                int n19 = n2 + n4 - n6;
                this.R = n19 << 8;
            }
        }
    }

    private static int e(int n2) {
        if ((n2 & u) != 0) {
            n2 &= u;
        } else if ((n2 & 0x404) != 0) {
            n2 = 1028;
        } else if ((n2 & 0x900) != 0) {
            n2 = 2304;
        } else if ((n2 & 0x1092) != 0) {
            n2 = 4242;
        } else if ((n2 & 0x2248) != 0) {
            n2 = 8776;
        }
        return n2;
    }

    private static void f(d d2) {
        int n2;
        J = 110;
        g g2 = d2.a;
        d.F();
        int n3 = d.e(D & 0x3FDE);
        switch (t) {
            case 0: {
                if (f.au) break;
                if (n3 != 0) {
                    if ((u & n3) == 0) {
                        d.k(n3);
                    }
                    d.a(1, d2);
                    break;
                }
                if (f.c(5) || f.c(11)) {
                    d.h(d2);
                    break;
                }
                if ((E & 0x10000) != 0 && !d.a()) {
                    f.a(21);
                    break;
                }
                d.I();
                break;
            }
            case 1: {
                if (n3 == 0) {
                    y = 0;
                    A = 0;
                    d.a(0, d2);
                    break;
                }
                if ((u & n3) == 0) {
                    d.k(n3);
                    y = 0;
                } else {
                    x += f.cz;
                    y += f.cz;
                }
                if (y >= 100) {
                    d.a(1, d2);
                    break;
                }
                d.a(1, d2);
                break;
            }
            case 3: {
                y = 0;
                if (n3 != 0 && (u & v) != 0) {
                    if ((u & n3) == 0) {
                        if (((n3 | u) ^ 0xD04) != 0 && ((n3 | u) ^ 0x32DA) != 0) {
                            d.k(n3);
                            break;
                        }
                    } else if ((u & n3) != 0) {
                        if (d > 150) {
                            d.a(1, d2);
                            d = 0;
                            break;
                        }
                        d += f.cz;
                    }
                } else if ((u & n3) != 0) {
                    if (d > 150) {
                        d.a(1, d2);
                        d = 0;
                        break;
                    }
                    d += f.cz;
                }
                d.a(3, d2);
                if (w != 0) break;
                d.a(0, d2);
                break;
            }
            case 4: {
                g g3 = g2;
                n2 = g3.d;
                if (n2 != 12 && n2 != 13 && n2 != 14 && n2 != 15) {
                    d.a(0, d2);
                }
                if (g2.a()) {
                    d.a(0, d2);
                    break;
                }
                d.a(4, d2);
                break;
            }
            case 6: {
                if (!d2.d()) break;
                return;
            }
        }
        n2 = w;
        int n4 = u;
        switch (t) {
            case 4: {
                n2 = -n2;
            }
        }
        d.a(d2, n4, n2);
    }

    private static void g(d d2) {
        if (f.ap) {
            return;
        }
        z = 0;
        for (int i2 = 0; i2 < 8; ++i2) {
            d2.b[i2] = null;
        }
        d d3 = a[1];
        while (d3 != null) {
            int n2 = d.f(d3.G);
            if (n2 < 0 || d3.g) {
                d3 = d3.b;
                continue;
            }
            switch (d3.G) {
                case 55: {
                    if (d3.e[0] == 0) break;
                    int n3 = f.a(d3.R);
                    int n4 = f.a(d3.Q);
                    int n5 = n3 + d3.e[3];
                    int n6 = n4 + d3.e[4];
                    if (f.a(d2.Q) < n4 || n6 <= f.a(d2.Q) || f.a(d2.R) < n3 || n5 <= f.a(d2.R)) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 4: {
                    int n6;
                    int n4;
                    if (d3.e[5] <= 0 && d3.e[6] <= 0) break;
                    int n3 = d2.R - d3.R < 0 ? -(d2.R - d3.R) : d2.R - d3.R;
                    int n7 = n4 = d2.Q - d3.Q < 0 ? -(d2.Q - d3.Q) : d2.Q - d3.Q;
                    if (n3 > 11520 || n4 > 11520 || !d.a(f.d, d3)) break;
                    int n5 = d.a(d2.R, d2.Q, d3.R, d3.Q);
                    if (d2.b[n2] != null && (n6 = d.a(d2.R, d2.Q, d2.b[n2].R, d2.b[n2].Q)) < n5) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 26: {
                    if (d3.e[7] == 1 || d.a(d2.R, d2.Q, d3.R, d3.Q) > 11520) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 17: {
                    if (d3.e[3] <= 0 && (d3.e[2] <= 0 && d3.H < 10000 || d3.e[2] <= 10000 && d3.H >= 10000) || d.a(d2.R, d2.Q, d3.R, d3.Q) > 11520) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 16: {
                    int n4;
                    int n3;
                    if (d3.e[3] <= 0 && (d3.e[2] <= 0 && d3.H < 10000 || d3.e[2] <= 10000 && d3.H >= 10000) || (n3 = d.a(d2.R, d2.Q, d3.R, d3.Q)) > 11520 || d3.L == 12 && d2.Q < d3.Q || d2.b[n2] != null && (n4 = d.a(d2.R, d2.Q, d2.b[n2].R, d2.b[n2].Q)) < n3) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 56: {
                    if (!d3.f() || d3.G == 56 && d3.e[3] == -1) break;
                    d2.b[n2] = d3;
                    break;
                }
                case 6: {
                    if (!d3.e() || d3.e[2] == 0 && d3.e[4] <= Z) break;
                    d2.b[n2] = d3;
                }
            }
            if (z < n2) {
                z = n2;
            }
            d3 = d3.b;
        }
    }

    private static int f(int n2) {
        switch (n2) {
            case 55: {
                return 0;
            }
            case 26: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 17: {
                return 4;
            }
            case 16: {
                return 5;
            }
            case 56: {
                return 6;
            }
            case 6: {
                return 7;
            }
        }
        return -1;
    }

    public static final int a(int n2) {
        switch (n2) {
            case 0: {
                return 55;
            }
            case 1: {
                return 22;
            }
            case 2: {
                return 26;
            }
            case 3: {
                return 4;
            }
            case 4: {
                return 17;
            }
            case 5: {
                return 16;
            }
            case 6: {
                return 56;
            }
            case 7: {
                return 6;
            }
        }
        return -1;
    }

    static void a(int n2, d d2) {
        if (t != n2 || (v & u) == 0) {
            t = n2;
            if (n2 != 3) {
                v = u;
            }
            if (d2.a != null) {
                d.a(d2.a);
            }
        }
        int n3 = f.cz;
        int n4 = Math.min(75, n3);
        switch (t) {
            case 0: {
                y = 0;
                w = 0;
                return;
            }
            case 1: {
                int n5 = 3 * n4;
                if ((w += (n5 << 8) / 4900) <= 43) break;
                w = 43;
                return;
            }
            case 6: {
                y = 0;
                w = 0;
                return;
            }
            case 3: 
            case 4: {
                y = 0;
                int n6 = 3 * n4;
                if ((w -= (n6 << 8) / 4900) >= 0) break;
                w = 0;
            }
        }
    }

    private static void k(int n2) {
        u = n2;
    }

    static void a(g g2) {
        block17: {
            int n2;
            int n3;
            block18: {
                n3 = 0;
                n2 = -1;
                if (t != 3) {
                    v = u;
                }
                switch (u) {
                    case 1028: {
                        n3 = 0;
                        break;
                    }
                    case 2304: {
                        n3 = 1;
                        break;
                    }
                    case 4242: {
                        n3 = 2;
                        break;
                    }
                    case 8776: {
                        n3 = 3;
                    }
                }
                switch (t) {
                    case 0: {
                        break;
                    }
                    case 1: 
                    case 6: {
                        n3 += 4;
                        break;
                    }
                    case 3: {
                        n3 += 16;
                        break;
                    }
                    case 4: {
                        n2 = 1;
                        n3 += 12;
                    }
                }
                g g3 = g2;
                if (n3 == g3.d) break block17;
                g g4 = g2;
                if (g4.a == null) break block18;
                g g5 = g2;
                if (n3 >= g5.a.a()) break block17;
            }
            if (!f.aK) {
                g2.a(n3, n2);
            }
        }
    }

    private static boolean a(d d2, int n2, int n3) {
        int n4;
        int n5 = f.cz;
        int n6 = Math.min(75, n5);
        if (t == 3 && (u & v) == 0) {
            n3 >>= 1;
        }
        d = false;
        boolean bl = true;
        for (int i2 = n3 * n6 * J / 100; i2 > 0; i2 -= n4) {
            boolean bl2 = false;
            boolean bl3 = false;
            int n7 = f.a(d2.R);
            int n8 = f.a(d2.Q);
            n4 = i2 > 2048 ? 2048 : i2;
            int n9 = n4 * 71 / 100;
            switch (n2) {
                case 1028: {
                    if (f.b(7) || f.b(3) || f.b(10)) {
                        int n10;
                        int n11;
                        int n12;
                        int n13;
                        int n14;
                        d = true;
                        int n15 = f.a(d2.R);
                        if (!f.b(n15 / 12, (n14 = f.a(d2.Q - (n9 + ((n13 = B) << 8)))) / 12)) {
                            d2.Q -= n9;
                        }
                        if (f.b((n12 = f.a(d2.R - (n9 + ((n11 = B) << 8)))) / 12, (n10 = f.a(d2.Q)) / 12)) break;
                        d2.R -= n9;
                        break;
                    }
                    if (f.b(9) || f.b(4) || f.b(12)) {
                        int n16;
                        int n17;
                        int n18;
                        int n19;
                        int n20;
                        d = true;
                        int n21 = f.a(d2.R);
                        if (!f.b(n21 / 12, (n20 = f.a(d2.Q - (n9 + ((n19 = B) << 8)))) / 12)) {
                            d2.Q -= n9;
                        }
                        if (f.b((n18 = f.a(d2.R + (n9 + ((n17 = B) << 8)))) / 12, (n16 = f.a(d2.Q)) / 12)) break;
                        d2.R += n9;
                        break;
                    }
                    d2.Q -= n4;
                    int n22 = n8;
                    int n23 = n22 / 12;
                    n8 = n23 * 12 + B + 1;
                    bl3 = true;
                    break;
                }
                case 2304: {
                    if (f.b(15) || f.b(4) || f.b(12)) {
                        int n24;
                        int n25;
                        int n26;
                        int n27;
                        int n28;
                        d = true;
                        int n29 = f.a(d2.R);
                        if (!f.b(n29 / 12, (n28 = f.a(d2.Q + (n9 + ((n27 = B) << 8)))) / 12)) {
                            d2.Q += n9;
                        }
                        if (f.b((n26 = f.a(d2.R + (n9 + ((n25 = B) << 8)))) / 12, (n24 = f.a(d2.Q)) / 12)) break;
                        d2.R += n9;
                        break;
                    }
                    if (f.b(13) || f.b(3) || f.b(10)) {
                        int n30;
                        int n31;
                        int n32;
                        int n33;
                        int n34;
                        d = true;
                        int n35 = f.a(d2.R);
                        if (!f.b(n35 / 12, (n34 = f.a(d2.Q + (n9 + ((n33 = B) << 8)))) / 12)) {
                            d2.Q += n9;
                        }
                        if (f.b((n32 = f.a(d2.R - (n9 + ((n31 = B) << 8)))) / 12, (n30 = f.a(d2.Q)) / 12)) break;
                        d2.R -= n9;
                        break;
                    }
                    d2.Q += n4;
                    int n36 = n8;
                    int n37 = n36 / 12;
                    n8 = n37 * 12 + B + 1;
                    bl3 = true;
                    break;
                }
                case 4242: {
                    if (f.b(7) || f.b(1) || f.b(8)) {
                        int n38;
                        int n39;
                        int n40;
                        int n41;
                        int n42;
                        d = true;
                        int n43 = f.a(d2.R);
                        if (!f.b(n43 / 12, (n42 = f.a(d2.Q - (n9 + ((n41 = B) << 8)))) / 12)) {
                            d2.Q -= n9;
                        }
                        if (!f.b((n40 = f.a(d2.R - (n9 + ((n39 = B) << 8)))) / 12, (n38 = f.a(d2.Q)) / 12)) {
                            d2.R -= n9;
                        }
                    } else if (f.b(13) || f.b(2) || f.b(14)) {
                        int n44;
                        int n45;
                        int n46;
                        int n47;
                        int n48;
                        d = true;
                        int n49 = f.a(d2.R);
                        if (!f.b(n49 / 12, (n48 = f.a(d2.Q + (n9 + ((n47 = B) << 8)))) / 12)) {
                            d2.Q += n9;
                        }
                        if (!f.b((n46 = f.a(d2.R - (n9 + ((n45 = B) << 8)))) / 12, (n44 = f.a(d2.Q)) / 12)) {
                            d2.R -= n9;
                        }
                    } else {
                        d2.R -= n4;
                        bl2 = true;
                    }
                    if ((u & 0xD04) != 0) break;
                    int n50 = n7;
                    int n51 = n50 / 12;
                    n7 = n51 * 12 + B + 1;
                    break;
                }
                case 8776: {
                    if (f.b(9) || f.b(1) || f.b(8)) {
                        int n52;
                        int n53;
                        int n54;
                        int n55;
                        int n56;
                        d = true;
                        int n57 = f.a(d2.R);
                        if (!f.b(n57 / 12, (n56 = f.a(d2.Q - (n9 + ((n55 = B) << 8)))) / 12)) {
                            d2.Q -= n9;
                        }
                        if (!f.b((n54 = f.a(d2.R + (n9 + ((n53 = B) << 8)))) / 12, (n52 = f.a(d2.Q)) / 12)) {
                            d2.R += n9;
                        }
                    } else if (f.b(15) || f.b(2) || f.b(14)) {
                        int n58;
                        int n59;
                        int n60;
                        int n61;
                        int n62;
                        d = true;
                        int n63 = f.a(d2.R);
                        if (!f.b(n63 / 12, (n62 = f.a(d2.Q + (n9 + ((n61 = B) << 8)))) / 12)) {
                            d2.Q += n9;
                        }
                        if (!f.b((n60 = f.a(d2.R + (n9 + ((n59 = B) << 8)))) / 12, (n58 = f.a(d2.Q)) / 12)) {
                            d2.R += n9;
                        }
                    } else {
                        d2.R += n4;
                        bl2 = true;
                    }
                    if ((u & 0xD04) != 0) break;
                    int n64 = n7;
                    int n65 = n64 / 12;
                    n7 = n65 * 12 + B + 1;
                }
            }
            if (t == 3) {
                int n66 = d2.R;
                int n67 = d2.Q;
                switch (n2) {
                    case 1028: 
                    case 2304: {
                        if ((v & 0x2248) != 0) {
                            d2.R += n4;
                        }
                        if ((v & 0x1092) == 0) break;
                        d2.R -= n4;
                        break;
                    }
                    case 4242: 
                    case 8776: {
                        if ((v & 0x404) != 0) {
                            d2.Q -= n4;
                        }
                        if ((v & 0x900) == 0) break;
                        d2.Q += n4;
                    }
                }
                if (d.b(d2, v, false, B, false)) {
                    d2.R = n66;
                    d2.Q = n67;
                }
            }
            if (d.a(d2, n2, false, bl)) {
                if (bl2) {
                    int n68 = n7;
                    d2.R = n68 << 8;
                }
                if (bl3) {
                    int n69 = n8;
                    d2.Q = n69 << 8;
                }
                return false;
            }
            bl = false;
        }
        return true;
    }

    private static boolean a(d d2, int n2, boolean bl, int n3, boolean bl2) {
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14 = 0;
        int n15 = f.a(d2.R);
        int n16 = f.a(d2.Q);
        int n17 = n3;
        if (bl2) {
            c = false;
        }
        if (bl) {
            int n18 = f.cz;
            int n19 = Math.min(75, n18);
            n17 += f.a(w * n19);
        }
        if ((n2 & 0xD04) != 0) {
            n14 = B - f.a(k.a);
            n16 = (n2 & 0x404) != 0 ? (n16 -= n17) : (n16 += n17 - 1);
            if (bl2) {
                int n20;
                int n21;
                int n22;
                int n23;
                int n24 = n15 + B;
                int n25 = n16;
                if (!(!f.b(n24 / 12, n25 / 12) || f.b((n23 = n15 - 12) / 12, (n22 = n16) / 12) && f.b((n21 = n15 - n14) / 12, (n20 = n16) / 12))) {
                    int n26 = n15 - 12;
                    int n27 = f.a(f.d.Q);
                    if (!f.b(n26 / 12, n27 / 12)) {
                        d2.R -= k.a;
                        int n28 = d2.R;
                        n15 = n28 << 8;
                    } else {
                        int n29 = n15;
                        int n30 = n29 / 12;
                        int n31 = n30 * 12 + B;
                        d2.R = n31 << 8;
                        n14 = 0;
                    }
                    c = true;
                } else {
                    int n32;
                    int n33;
                    int n34;
                    int n35;
                    int n36 = n15 + 12;
                    int n37 = n16;
                    if (!(f.b(n36 / 12, n37 / 12) && f.b((n35 = n15 + n14) / 12, (n34 = n16) / 12) || !f.b((n33 = n15 - B) / 12, (n32 = n16) / 12))) {
                        int n38 = n15 + 12;
                        int n39 = f.a(f.d.Q);
                        if (!f.b(n38 / 12, n39 / 12)) {
                            d2.R += k.a;
                            n15 = f.a(d2.R);
                        } else {
                            int n40 = n15;
                            int n41 = n40 / 12;
                            int n42 = n41 * 12 + B;
                            d2.R = n42 << 8;
                            n14 = 0;
                        }
                        c = true;
                    } else {
                        int n43 = n15 - B;
                        int n44 = n16;
                        if (f.b(n43 / 12, n44 / 12) && !d) {
                            int n45;
                            int n46;
                            int n47;
                            int n48;
                            if (A == 3 && !f.b((n48 = f.a(d2.R - k.b)) / 12, (n47 = f.a(d2.Q)) / 12)) {
                                d2.R -= k.a;
                            } else if (A == 4 && !f.b((n46 = f.a(d2.R + k.b)) / 12, (n45 = f.a(d2.Q)) / 12)) {
                                d2.R += k.a;
                            } else {
                                int n49;
                                int n50;
                                int n51 = f.a(d2.R);
                                if (n51 / 12 > g.a[0][2] >> 1 && !f.b((n50 = f.a(d2.R - k.b)) / 12, (n49 = f.a(d2.Q)) / 12)) {
                                    A = 3;
                                    d2.R -= k.a;
                                } else {
                                    int n52;
                                    int n53 = f.a(d2.R + k.b);
                                    if (!f.b(n53 / 12, (n52 = f.a(d2.Q)) / 12)) {
                                        A = 4;
                                        d2.R += k.a;
                                    } else {
                                        A = 0;
                                    }
                                }
                            }
                            n15 = f.a(d2.R);
                        }
                    }
                }
            }
        } else if ((n2 & 0x32DA) != 0) {
            n15 = (n2 & 0x2248) != 0 ? (n15 += n17 - 1) : (n15 -= n17);
            if (bl2) {
                int n54;
                int n55;
                int n56;
                int n57;
                int n58 = n15;
                int n59 = n16;
                if (!(!f.b(n58 / 12, n59 / 12) || f.b((n57 = n15) / 12, (n56 = n16 - 8) / 12) && f.b((n55 = n15) / 12, (n54 = n16 - 0) / 12))) {
                    int n60;
                    int n61 = f.a(f.d.R);
                    if (!f.b(n61 / 12, (n60 = n16 - 8) / 12)) {
                        d2.Q -= k.a;
                        n16 = f.a(d2.Q);
                    } else {
                        int n62 = n16;
                        int n63 = n62 / 12;
                        int n64 = n63 * 12 + B;
                        d2.Q = (n64 << 8) + 1;
                    }
                    c = true;
                } else {
                    int n65;
                    int n66;
                    int n67;
                    int n68;
                    int n69 = n15;
                    int n70 = n16;
                    if (!(f.b(n69 / 12, n70 / 12) && f.b((n68 = n15) / 12, (n67 = n16 + 0) / 12) || !f.b((n66 = n15) / 12, (n65 = n16 - B) / 12))) {
                        int n71;
                        int n72 = f.a(f.d.R);
                        if (!f.b(n72 / 12, (n71 = n16 + 12) / 12)) {
                            d2.Q += k.a;
                            n16 = f.a(d2.Q);
                        } else {
                            int n73 = n16;
                            int n74 = n73 / 12;
                            int n75 = n74 * 12 + B;
                            d2.Q = n75 << 8;
                        }
                        c = true;
                    } else {
                        int n76 = n15;
                        int n77 = n16 - B;
                        if (f.b(n76 / 12, n77 / 12) && !d) {
                            int n78;
                            int n79;
                            int n80;
                            int n81;
                            if (A == 1 && !f.b((n81 = f.a(d2.R)) / 12, (n80 = f.a(d2.Q - k.b)) / 12)) {
                                d2.Q -= k.a;
                            } else if (A == 2 && !f.b((n79 = f.a(d2.R)) / 12, (n78 = f.a(d2.Q + k.b)) / 12)) {
                                d2.Q += k.a;
                            } else {
                                int n82;
                                int n83;
                                int n84 = f.a(d2.Q);
                                if (n84 / 12 > g.a[0][3] >> 1 && !f.b((n83 = f.a(d2.R)) / 12, (n82 = f.a(d2.Q - k.b)) / 12)) {
                                    A = 1;
                                    d2.Q -= k.a;
                                } else {
                                    int n85;
                                    int n86 = f.a(d2.R);
                                    if (!f.b(n86 / 12, (n85 = f.a(d2.Q + k.b)) / 12)) {
                                        A = 2;
                                        d2.Q += k.a;
                                    } else {
                                        A = 0;
                                    }
                                }
                            }
                            n16 = f.a(d2.Q);
                        }
                    }
                }
            }
        }
        return f.b((n13 = n15) / 12, (n12 = n16) / 12) || f.b((n11 = n15 + n14) / 12, (n10 = n16 + 0) / 12) || f.b((n9 = n15 - n14) / 12, (n8 = n16 - 0) / 12) || f.b((n7 = n15 + n14) / 12, (n6 = n16 - 0) / 12) || f.b((n5 = n15 - n14) / 12, (n4 = n16 - 0) / 12);
    }

    private static boolean b(d d2, int n2, boolean bl, int n3, boolean bl2) {
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14 = 0;
        int n15 = 0;
        int n16 = f.a(d2.R);
        int n17 = f.a(d2.Q);
        int n18 = n3;
        if (bl2) {
            c = false;
        }
        if (bl) {
            int n19 = f.cz;
            int n20 = Math.min(75, n19);
            n18 += f.a(w * n20);
        }
        if ((n2 & 0xD04) != 0) {
            n14 = B - f.a(k.a);
            n17 = (n2 & 0x404) != 0 ? (n17 -= n18) : (n17 += n18 - 1);
            if (bl2) {
                int n21;
                int n22;
                int n23;
                int n24;
                int n25 = n16 + B;
                int n26 = n17;
                if (!(!f.b(n25 / 12, n26 / 12) || f.b((n24 = n16 - 12) / 12, (n23 = n17) / 12) && f.b((n22 = n16 - n14) / 12, (n21 = n17) / 12))) {
                    int n27 = n16 - 12;
                    int n28 = n17;
                    if (!f.b(n27 / 12, n28 / 12)) {
                        d2.R -= k.a;
                        int n29 = d2.R;
                        n16 = n29 << 8;
                    } else {
                        int n30 = n16;
                        int n31 = n30 / 12;
                        int n32 = n31 * 12 + B;
                        d2.R = n32 << 8;
                        n14 = 0;
                    }
                    c = true;
                } else {
                    int n33;
                    int n34;
                    int n35;
                    int n36;
                    int n37 = n16 + 12;
                    int n38 = n17;
                    if (!(f.b(n37 / 12, n38 / 12) && f.b((n36 = n16 + n14) / 12, (n35 = n17) / 12) || !f.b((n34 = n16 - B) / 12, (n33 = n17) / 12))) {
                        int n39 = n16 + 12;
                        int n40 = n17;
                        if (!f.b(n39 / 12, n40 / 12)) {
                            d2.R += k.a;
                            n16 = f.a(d2.R);
                        } else {
                            int n41 = n16;
                            int n42 = n41 / 12;
                            int n43 = n42 * 12 + B;
                            d2.R = n43 << 8;
                            n14 = 0;
                        }
                        c = true;
                    }
                }
            }
        } else if ((n2 & 0x32DA) != 0) {
            n15 = B - f.a(k.a);
            n16 = (n2 & 0x2248) != 0 ? (n16 += n18 - 1) : (n16 -= n18);
            if (bl2) {
                int n44;
                int n45;
                int n46;
                int n47;
                int n48 = n16;
                int n49 = n17 + B;
                if (!(!f.b(n48 / 12, n49 / 12) || f.b((n47 = n16) / 12, (n46 = n17 - 12) / 12) && f.b((n45 = n16) / 12, (n44 = n17 - n15) / 12))) {
                    int n50 = n16;
                    int n51 = n17 - 12;
                    if (!f.b(n50 / 12, n51 / 12)) {
                        d2.Q -= k.a;
                        n17 = f.a(d2.Q);
                    } else {
                        int n52 = n17;
                        int n53 = n52 / 12;
                        int n54 = n53 * 12 + B;
                        d2.Q = n54 << 8;
                        n15 = 0;
                    }
                    c = true;
                } else {
                    int n55;
                    int n56;
                    int n57;
                    int n58;
                    int n59 = n16;
                    int n60 = n17 + 12;
                    if (!(f.b(n59 / 12, n60 / 12) && f.b((n58 = n16) / 12, (n57 = n17 + n15) / 12) || !f.b((n56 = n16) / 12, (n55 = n17 - B) / 12))) {
                        int n61 = n16;
                        int n62 = n17 + 12;
                        if (!f.b(n61 / 12, n62 / 12)) {
                            d2.Q += k.a;
                            n17 = f.a(d2.Q);
                        } else {
                            int n63 = n17;
                            int n64 = n63 / 12;
                            int n65 = n64 * 12 + B;
                            d2.Q = n65 << 8;
                            n15 = 0;
                        }
                        c = true;
                    }
                }
            }
        }
        return f.b((n13 = n16) / 12, (n12 = n17) / 12) || f.b((n11 = n16 + n14) / 12, (n10 = n17 + n15) / 12) || f.b((n9 = n16 - n14) / 12, (n8 = n17 - n15) / 12) || f.b((n7 = n16 + n14) / 12, (n6 = n17 - n15) / 12) || f.b((n5 = n16 - n14) / 12, (n4 = n17 - n15) / 12);
    }

    private static boolean a(d d2, int n2, boolean bl, boolean bl2) {
        boolean bl3 = false;
        int n3 = B;
        switch (t) {
            case 4: {
                n3 = -n3;
            }
        }
        bl3 = d.a(d2, n2, bl, n3, bl2);
        return bl3;
    }

    private static void h(d d2) {
        if (f.ap) {
            return;
        }
        block9: for (int i2 = 0; i2 < 8; ++i2) {
            if (d2.b[i2] == null) continue;
            int n2 = d.a(i2);
            d d3 = d2.b[i2];
            if (d3.G == 26 && d3.e[7] == 1) {
                n2 = -1;
            }
            switch (n2) {
                case 55: {
                    d.b(d2, -1);
                    return;
                }
                case 26: {
                    f.a(d3);
                    return;
                }
                case 4: {
                    if (i2 < z && d.a(z) != 56 && !d.a(d2, d3)) continue block9;
                    if (d3.e[9] == 6) {
                        return;
                    }
                    d.a(d2, d3);
                    if (d3.e[6] > 0) {
                        d3.e[13] = 1;
                        d3.L();
                        b = d3.H;
                        int n3 = d3.e[6];
                        if (d3.e[25] >= 0) {
                            if (f.a(4, d3.e[25])) {
                                n3 = d3.e[7];
                            } else {
                                d3.e[17] = 0;
                                f.a(d3);
                            }
                        }
                        if (d3.e[18] == 1) {
                            n3 = d3.e[7];
                        }
                        f.a(116, n3, -1, -1, -1);
                        return;
                    }
                    if (d3.e[5] > 0) {
                        d3.e[13] = 1;
                        d3.L();
                        f.a(103, d3.e[5], d3.H, -1, -1);
                    }
                    return;
                }
                case 17: {
                    if (i2 < z && d.a(z) != 56 && !d.a(d2, d3)) continue block9;
                    d.a(d2, d3);
                    if (d3.e[2] > 0 && d3.H < 10000 || d3.e[2] > 10000 && d3.H >= 10000) {
                        f.a(116, d3.e[2], -1, -1, -1);
                        return;
                    }
                    if (d3.e[3] > 0) {
                        f.a(103, d3.e[3], d2.H, -1, -1);
                    }
                    return;
                }
                case 16: {
                    if (i2 < z && d.a(z) != 56 && !d.a(d2, d3)) continue block9;
                    d.a(d2, d3);
                    if (d3.e[2] > 0 && d3.H < 10000 || d3.e[2] > 10000 && d3.H >= 10000) {
                        f.a(116, d3.e[2], -1, -1, -1);
                        return;
                    }
                    if (d3.e[3] > 0) {
                        f.a(103, d3.e[3], d2.H, -1, -1);
                    }
                    return;
                }
                case 56: {
                    continue block9;
                }
                case 6: {
                    if (d3.e[2] == 1 || d3.e[4] > Z) {
                        d.a(d2, d3);
                    }
                    return;
                }
            }
        }
        K = 2000;
    }

    private static void b(d d2, int n2) {
        int n3 = d.f(55);
        d d3 = d2.b[n3];
        if (d3 != null) {
            if (d3.e[5] > 0 && d3.e[1] > 0 && d3.e[1] != n2) {
                f.a(116, d3.e[5], -1, -1, -1);
                return;
            }
            if (d3.e[2] > 0 && d3.e[1] == n2) {
                f.a(116, d3.e[2], -1, -1, -1);
                return;
            }
        }
        int n4 = n2 / 100;
        int n5 = 0;
        switch (n4) {
            case 0: {
                n5 = 785 + n2 % 100 * 3;
                break;
            }
            case 1: {
                n5 = 803 + n2 % 100 * 3;
                break;
            }
            case 2: {
                n5 = 815 + n2 % 100 * 3;
                break;
            }
            case 3: {
                n5 = 821 + n2 % 100 * 3;
                break;
            }
            case 4: {
                n5 = 833 + n2 % 100 * 3;
                break;
            }
            case 5: {
                n5 = 845 + n2 % 100 * 3;
                break;
            }
            case 6: {
                n5 = 863 + n2 % 100 * 3;
            }
        }
        if (n2 == 0 && f.cj == 16 && f.ck == 6) {
            n5 = 4742;
        }
        if (n2 == 0 && (f.cj != 16 || f.ck != 6)) {
            f.a(21);
            return;
        }
        if (n2 == 2) {
            n3 = d.f(4);
            d d4 = d2.b[n3];
            if (d4 != null) {
                d.a(0, d2);
                if (u == 1028 || u == 4242) {
                    d2.a.a(91, 1);
                    return;
                }
                d2.a.a(92, 1);
                return;
            }
            f.a(n5, d2.H, 0, 0);
            d.a(0, d2);
            return;
        }
        if (n2 == 4) {
            e = !e;
            f = false;
            f.au = false;
            d2.a.a(b[d2.L]);
            d.a(d2.a);
            d.a(0, d2);
            return;
        }
        if (n2 == 5) {
            f = !f;
            e = false;
            f.au = false;
            if (f) {
                d2.a.a(b[2]);
            } else {
                d2.a.a(b[d2.L]);
            }
            d.a(d2.a);
            d.a(0, d2);
            return;
        }
        f.a(n5, d2.H, 0, 0);
        d.a(0, d2);
    }

    public static final boolean a(d d2, d d3) {
        switch (u) {
            case 1028: {
                return d2.Q > d3.Q;
            }
            case 4242: {
                return d2.R > d3.R;
            }
            case 2304: {
                return d2.Q < d3.Q;
            }
            case 8776: {
                return d2.R < d3.R;
            }
        }
        return false;
    }

    private static void a(d d2, d d3) {
        if (d2.Q > d3.Q) {
            d.k(1028);
        } else if (d2.R > d3.R) {
            d.k(4242);
        } else if (d2.Q < d3.Q) {
            d.k(2304);
        } else if (d2.R < d3.R) {
            d.k(8776);
        }
        d.a(d2.a);
    }

    public final void w() {
        int n2 = this.e[5];
        this.R = n2 << 8;
        int n3 = this.e[6];
        this.Q = n3 << 8;
    }

    private boolean d() {
        int n2 = f.a(this.R);
        int n3 = n2 / 12;
        int n4 = f.a(this.Q);
        int n5 = n4 / 12;
        int n6 = this.e[5];
        int n7 = n6 / 12;
        int n8 = this.e[6];
        int n9 = n8 / 12;
        if (n3 == n7 && n5 == n9) {
            d.a(0, this);
            a = true;
            return true;
        }
        int n10 = f.cz;
        int n11 = 75 * Math.min(75, n10) >> 10;
        if (n3 != n7) {
            if (n7 < n3) {
                int n12 = n11;
                this.R -= n12 << 8;
                u = 4242;
            } else {
                int n13 = n11;
                this.R += n13 << 8;
                u = 8776;
            }
        } else if (n9 < n5) {
            int n14 = n11;
            this.Q -= n14 << 8;
            u = 1028;
        } else {
            int n15 = n11;
            this.Q += n15 << 8;
            u = 2304;
        }
        d.a(this.a);
        return false;
    }

    private static void I() {
        x += f.cz;
    }

    public final void e(int n2) {
        if (this.e[9] == n2) {
            return;
        }
        switch (n2) {
            case 0: {
                this.b(0 + this.e[12], -1);
            }
        }
        this.e[26] = this.e[9];
        this.e[9] = n2;
    }

    private void J() {
        switch (this.e[9]) {
            case 0: {
                this.M();
                return;
            }
            case 1: 
            case 2: {
                this.K();
            }
        }
    }

    public final void x() {
        int n2 = this.e[10];
        this.R = n2 << 8;
        int n3 = this.e[11];
        this.Q = n3 << 8;
    }

    private void K() {
        int n2 = f.a(this.R);
        int n3 = n2 / 12;
        int n4 = f.a(this.Q);
        int n5 = n4 / 12;
        int n6 = f.a(f.d.R);
        int n7 = n6 / 12;
        int n8 = f.a(f.d.Q);
        int n9 = n8 / 12;
        int n10 = this.e[10];
        int n11 = n10 / 12;
        int n12 = this.e[11];
        int n13 = n12 / 12;
        if (n3 == n11 && n5 == n13) {
            if (f.ad && this.H == C) {
                a = true;
            }
            this.e(0);
            return;
        }
        int n14 = -1;
        if (this.e[9] == 1) {
            n14 = 75 * f.cz >> 10;
        } else if (this.e[9] == 2) {
            n14 = 150 * f.cz >> 10;
        }
        f.a(this, 1);
        this.W |= 1;
        if (n3 != n11) {
            if (n11 < n3) {
                if (!((n9 - n5 < 0 ? -(n9 - n5) : n9 - n5) >= 2 || n7 >= n3 || n3 - n7 > 2 || f.ad && C == this.H)) {
                    this.e(4);
                    return;
                }
                int n15 = n14;
                this.R -= n15 << 8;
                this.e[12] = 2;
            } else {
                if (!((n9 - n5 < 0 ? -(n9 - n5) : n9 - n5) >= 2 || n7 <= n3 || n7 - n3 > 2 || f.ad && C == this.H)) {
                    this.e(4);
                    return;
                }
                int n16 = n14;
                this.R += n16 << 8;
                this.e[12] = 3;
            }
        } else if (n13 < n5) {
            if (!((n7 - n3 < 0 ? -(n7 - n3) : n7 - n3) >= 2 || n9 >= n5 || n5 - n9 > 2 || f.ad && C == this.H)) {
                this.e(4);
                return;
            }
            int n17 = n14;
            this.Q -= n17 << 8;
            this.e[12] = 0;
        } else {
            if (!((n7 - n3 < 0 ? -(n7 - n3) : n7 - n3) >= 2 || n9 <= n5 || n9 - n5 > 2 || f.ad && C == this.H)) {
                this.e(4);
                return;
            }
            int n18 = n14;
            this.Q += n18 << 8;
            this.e[12] = 1;
        }
        if (this.e[9] == 1) {
            g g2 = this.a;
            if (g2.d != 4 + this.e[12]) {
                this.b(4 + this.e[12], -1);
                return;
            }
        }
        if (this.e[9] == 2) {
            g g3 = this.a;
            if (g3.d != 8 + this.e[12]) {
                this.b(8 + this.e[12], -1);
            }
        }
    }

    private void L() {
        int n2 = 0;
        switch (u) {
            case 1028: {
                n2 = 1;
                break;
            }
            case 4242: {
                n2 = 3;
                break;
            }
            case 2304: {
                n2 = 0;
                break;
            }
            case 8776: {
                n2 = 2;
            }
        }
        this.a.a(n2, -1);
    }

    private void b(int n2, int n3) {
        this.a.a(n2, n3);
    }

    public final int b() {
        if (this.G == 15) {
            return this.e[3];
        }
        return this.e[3];
    }

    private void M() {
        if (this.e[13] == 1 && d.a(this.R, this.Q, f.d.R, f.d.Q) > 11520) {
            this.a.a(this.e[0], -1);
            this.e[13] = 0;
        }
    }

    public final void y() {
        if (this.e[0] == 0) {
            int n2;
            int n3 = 0;
            for (n2 = 1; n2 < 13 && this.e[n2] != 0; ++n2) {
                ++n3;
            }
            n2 = f.a(0, n3);
            if (f.a != null && f.a.G == 4) {
                n2 = f.a.H % n3;
            }
            f.a(116, this.e[1 + n2], -1, -1, -1);
            return;
        }
        int n4 = 0;
        switch (this.e[0]) {
            case 0: {
                n4 = f.a(0, 100);
                break;
            }
            case 1: {
                n4 = f.cg;
                break;
            }
            case 2: {
                n4 = g;
                break;
            }
            case 3: {
                n4 = f.N[0];
                break;
            }
            case 4: {
                n4 = f.N[1];
                break;
            }
            case 5: {
                n4 = f.N[2];
                break;
            }
            case 6: {
                n4 = f.N[3];
                break;
            }
            case 7: {
                n4 = f.N[4];
                break;
            }
            case 8: {
                n4 = f.N[5];
                break;
            }
            case 9: {
                n4 = f.N[6];
                break;
            }
            case 10: {
                break;
            }
            case 11: {
                n4 = f.N[7];
                break;
            }
            case 12: {
                n4 = f.N[8];
                break;
            }
            case 13: {
                n4 = f.N[9];
                break;
            }
            case 14: {
                n4 = f.N[10];
                break;
            }
            case 15: {
                n4 = f.N[11];
                break;
            }
            case 16: {
                n4 = f.N[12];
                break;
            }
            case 17: {
                n4 = f.N[13];
                break;
            }
            case 18: {
                n4 = f.N[14];
                break;
            }
            case 19: {
                n4 = f.cj - 11 + 1;
                break;
            }
            case 20: {
                n4 = 1;
                break;
            }
            case 21: {
                n4 = f.N[15];
                break;
            }
            case 22: {
                n4 = f.N[16];
            }
        }
        while (n4 >= 0) {
            if (this.e[1 + n4] == 0) {
                --n4;
                continue;
            }
            if (f.cj == 15 && this.H == 675 && f.ap) {
                n4 = 0;
            }
            f.a(116, this.e[1 + n4], -1, -1, -1);
            break;
        }
    }

    public final void z() {
        int n2 = 0;
        int n3 = this.e[1];
        int n4 = this.e[2];
        int n5 = this.e[3];
        int n6 = this.e[4];
        int n7 = 0;
        switch (this.e[0]) {
            case 0: {
                n2 = f.a(0, 100);
                break;
            }
            case 1: {
                n2 = f.cg;
                break;
            }
            case 2: {
                n2 = g;
                break;
            }
            case 3: {
                n2 = f.N[0];
                break;
            }
            case 4: {
                n2 = f.N[1];
                break;
            }
            case 5: {
                n2 = f.N[2];
                break;
            }
            case 6: {
                n2 = f.N[3];
                break;
            }
            case 7: {
                n2 = f.N[4];
                break;
            }
            case 8: {
                n2 = f.N[5];
                break;
            }
            case 9: {
                n2 = f.N[6];
                break;
            }
            case 10: {
                n2 = d.b(this.e[5]);
                break;
            }
            case 11: {
                n2 = f.N[7];
                break;
            }
            case 12: {
                n2 = f.N[8];
                break;
            }
            case 13: {
                n2 = f.N[9];
                break;
            }
            case 14: {
                n2 = f.N[10];
                break;
            }
            case 15: {
                n2 = f.N[11];
                break;
            }
            case 16: {
                n2 = f.N[12];
                break;
            }
            case 17: {
                n2 = f.N[13];
                break;
            }
            case 18: {
                n2 = f.N[14];
                break;
            }
            case 19: {
                n2 = f.cj - 11 + 1;
                break;
            }
            case 20: {
                n2 = 1;
                break;
            }
            case 21: {
                n2 = f.N[15];
                break;
            }
            case 22: {
                n2 = f.N[16];
            }
        }
        switch (n3) {
            case 0: {
                if (n2 == n4) {
                    n7 = n5;
                    break;
                }
                n7 = n6;
                break;
            }
            case 1: {
                if (n2 != n4) {
                    n7 = n5;
                    break;
                }
                n7 = n6;
                break;
            }
            case 3: {
                if (n2 > n4) {
                    n7 = n5;
                    break;
                }
                n7 = n6;
                break;
            }
            case 2: {
                n7 = n2 < n4 ? n5 : n6;
            }
        }
        if (n7 == 0) {
            return;
        }
        f.a(116, n7, -1, -1, -1);
    }

    public static int b(int n2) {
        return f.bu >> n2 & 1;
    }

    private void N() {
        switch (this.e[5]) {
            case 0: {
                this.O();
                return;
            }
            case 2: {
                this.Q();
                return;
            }
            case 1: {
                if (this.e[6] != 0) break;
                this.P();
            }
        }
    }

    private void O() {
        if (f.ap) {
            return;
        }
        if (this.e()) {
            if (Z < this.e[4]) {
                return;
            }
            if (this.e[2] == 1) {
                return;
            }
            this.A();
        }
    }

    private void P() {
        if (!this.e()) {
            this.B();
        }
    }

    private boolean e() {
        if ((this.R - f.d.R < 0 ? -(this.R - f.d.R) : this.R - f.d.R) > 7680) {
            return false;
        }
        return !(this.Q > f.d.Q ? this.Q - f.d.Q > 10240 : f.d.Q - this.Q > 11520);
    }

    private void Q() {
        if (this.a.a()) {
            f.b(-1);
            this.e[5] = 0;
            f.b(this);
        }
    }

    public final void A() {
        f.b(-1);
        this.e[5] = 1;
        this.a.a(this.e[0], 1);
        f.c(this);
    }

    public final void B() {
        this.e[5] = 2;
        this.a.a(this.e[1], 1);
    }

    static void c(d d2) {
        if (d2 == null) {
            return;
        }
        switch (d2.G) {
            case 53: {
                d.i(d2);
                return;
            }
            case 54: {
                d.l(d2);
                return;
            }
            case 55: {
                return;
            }
            case 56: {
                d.j(d2);
            }
        }
    }

    static void d(d d2) {
        if (d2 == null) {
            return;
        }
        if (!(!f.ap || d2.H == 10201 || d2.H == 10202 || d2.H == 10203 || d2.H == 10204 || d2.H == 10299 || d2.H == 10300 || f.cj == 11 && d2.H == 283 || f.cj == 12 && d2.H == 701 || f.cj == 13 && d2.H == 701 || f.cj == 15 && d2.H == 711)) {
            return;
        }
        if (f.bL == 2) {
            return;
        }
        switch (d2.G) {
            case 53: 
            case 56: {
                d.k(d2);
                return;
            }
            case 54: {
                d.m(d2);
            }
        }
    }

    private static void i(d d2) {
        if (d2 == null) {
            return;
        }
        d2.e[4] = 1;
    }

    private static void j(d d2) {
        if (d2 == null) {
            return;
        }
        d2.e[9] = 1;
    }

    private static void k(d d2) {
        if (d2 == null || f.bO != 0) {
            return;
        }
        if (d2.G == 53 && d2.e[0] == 1 || d2.G == 56 && d2.e[0] == 1) {
            int n2;
            int n3;
            int n4;
            if (d2.G == 56) {
                n4 = d2.e[1];
                n3 = d2.e[2];
                n2 = d2.e[9];
            } else {
                n4 = d2.e[1];
                n3 = d2.e[2];
                n2 = d2.e[4];
            }
            int n5 = f.a(f.d.R);
            int n6 = f.a(f.d.Q);
            int n7 = f.a(d2.R);
            int n8 = f.a(d2.Q);
            int n9 = n7 + n4;
            int n10 = n8 + n3;
            boolean bl = n6 >= n8 && n10 > n6 && n5 >= n7 && n9 > n5;
            boolean bl2 = n2 == 1;
            if (bl2 && bl) {
                if (d2.G == 56) {
                    if (d2.e[3] == -1) {
                        d2.e[3] = f.ck;
                    }
                    f.a(d2.e[3], d2.e[4], d2.e[5], -1, 0, 0);
                } else if (d2.e[3] >= 0) {
                    f.a(116, d2.e[3], -1, -1, -1);
                }
            }
            if (d2.G == 56) {
                d2.e[9] = bl ? 0 : 1;
                return;
            }
            d2.e[4] = bl ? 0 : 1;
        }
    }

    private static void l(d d2) {
        if (d2 == null) {
            return;
        }
        d2.e[4] = -1;
    }

    static void e(d d2) {
        if (d2 == null) {
            return;
        }
        d2.e[0] = 1;
        d2.e[4] = d2.e[1] * 1000;
    }

    private static void m(d d2) {
        if (d2 == null) {
            return;
        }
        if (d2.e[0] == 1 && d2.e[4] >= 0) {
            d2.e[4] = d2.e[4] - f.cz;
            if (d2.e[4] <= 0) {
                d2.e[4] = -1;
                d2.e[0] = 0;
                if (d2.e[2] >= 0) {
                    f.a(116, d2.e[2], -1, -1, -1);
                }
            }
        }
    }

    private boolean f() {
        int n2;
        int n3;
        if (this.R - f.d.R > 10240 || f.d.R - (this.R + ((n3 = this.e[1]) << 8)) > 10240) {
            return false;
        }
        return this.Q - f.d.Q <= 15360 && f.d.Q - (this.Q + ((n2 = this.e[2]) << 8)) <= 15360;
    }

    public static d a(int[] nArray) {
        return d.a(1, nArray);
    }

    public static d a(int n2, int[] nArray) {
        d d2 = new d();
        d2.a(nArray);
        d.a(d2, n2);
        return d2;
    }

    static {
        c = 0;
        d = 0;
        e = 0;
        f = 0;
        a = false;
        a = new int[][]{{6, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 20, 21, 43, 44, 45, 46, 47, 48, 48, 50, 51, 52, 53, 56, 57, 58, 59}, {4, 0, 15, 4, 16, 23}, {5, 0, 10, 3}, {15, 17, 38, 4}, {7, 0}, {8, 0, 3, 5, 8}, {11, 0, 1, 2, 3, 6}, {16, 0, 3, 4}, {10, 0, 1, 9}, {12, 1, 2, 3, 4, 5, 12}, {13, 0}, {3, 0, 1, 3, 12, 38, 9, 20, 49, 30, 57, 2, 32, 22, 52, 54, 21, 14, 15, 51, 10, 35, 13}};
        b = new int[][]{{6, 7}};
        a = new d[5];
        c = new int[20][4];
        b = null;
        t = 0;
        u = 2304;
        v = 0;
        w = 0;
        B = 6;
        int[] nArray = new int[]{-1, -1, -1, -1, -1};
        J = 100;
        f = new int[]{100, 200, 300, 400, 500, 600, 700, 800, 900, 1000, 1100, 1200, 1300, 1400, 1500, 1600, 1700, 1800, 1900, 2000, 9999};
        d = new int[][]{{0, 41}, {11, 42}, {12, 43}, {13, 44}, {27, 45}, {0, 45}, {12, 46}, {13, 52}, {14, 53}, {27, 47}};
        g = new int[4];
    }
}

