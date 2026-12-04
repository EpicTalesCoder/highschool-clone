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
final class g
implements Runnable {
    int a;
    int b;
    int c;
    h a;
    int d;
    int e;
    public int f;
    private int j;
    private boolean a;
    private static int k = 66;
    int g;
    public static int h = -1;
    private static final int l = 1;
    static int i;
    private static boolean b;
    private static Thread a;
    private static boolean c;
    private static int m;
    private static int n;
    private static int o;
    private static int p;
    static int[] a;
    static int[][] a;
    private static byte[][][] a;
    static Image[][] a;
    static Graphics[][] a;
    private static int[][][] a;
    private static int q;
    private static h[] a;
    private static final int r;

    g() {
        this.a();
    }

    g(h h2, int n2, int n3) {
        this.a();
        this.a = n2;
        this.b = n3;
        this.a(h2);
    }

    final void a() {
        this.a = 0;
        this.b = 0;
        this.d = h;
        this.e = 0;
        this.a = null;
        this.c = 0;
        this.f = 0;
        this.j = 1;
        this.g = -1;
        this.a = true;
    }

    final void a(h h2) {
        this.a = h2;
        this.a(h, -1);
    }

    final void a(int n2, int n3, boolean bl) {
        if (bl) {
            this.a(h, 1);
        }
        this.a(n2, n3);
    }

    final void a(int n2, int n3) {
        if (this.a || n2 != this.d) {
            this.d = n2;
            this.a(0);
            this.j = n3 - 1;
            this.a = false;
        }
    }

    final int a(int n2) {
        if (this.d < 0) {
            return -1;
        }
        int n3 = this.b();
        while (n2 > n3) {
            n2 -= n3;
        }
        this.e = n2;
        this.f = 0;
        return n2;
    }

    final int a() {
        if (this.a == null || this.d == h) {
            return -1;
        }
        return this.a.c(this.d, this.e);
    }

    final void a(int n2) {
        switch (n2) {
            case 0: {
                this.c = 0;
                return;
            }
            case 2: {
                this.c = 1;
                return;
            }
            case 1: {
                this.c = 2;
                return;
            }
            case 3: {
                this.c = 3;
                return;
            }
            case 5: {
                this.c = 4;
                return;
            }
            case 6: {
                this.c = 7;
                return;
            }
            case 7: {
                this.c = 6;
                return;
            }
            case 4: {
                this.c = 5;
            }
        }
    }

    final int b() {
        if (this.d >= 0) {
            return this.a.a(this.d);
        }
        return -1;
    }

    private int c() {
        if (this.d >= 0) {
            return this.a.a(this.d, this.e) * k;
        }
        return 0;
    }

    final boolean a() {
        if (this.d < 0) {
            return true;
        }
        if (this.j < 0) {
            return false;
        }
        return this.a;
    }

    final void b() {
        if (this.d < 0) {
            return;
        }
        if (this.g != -1) {
            int n2 = this.a.s;
            this.a.c(this.g);
            this.a.a(f.b, this.d, this.e, this.a, this.b, this.c, 0, 0);
            this.a.c(n2);
            return;
        }
        this.a.a(f.b, this.d, this.e, this.a, this.b, this.c, 0, 0);
    }

    final void b(int n2) {
        if (this.a || this.d < 0) {
            return;
        }
        int n3 = this.c();
        while (this.f >= n3) {
            this.f -= n3;
            if (this.e < this.a.a(this.d) - 1) {
                ++this.e;
            } else {
                if (this.j == 0) {
                    this.a = true;
                    break;
                }
                if (this.j > 0) {
                    --this.j;
                }
                this.e = 0;
            }
            n3 = this.c();
        }
        this.f += n2;
    }

    private static void e(int n2) {
    }

    static void c(int n2) throws Exception {
    }

    private static void d() {
    }

    public final void run() {
        while (a != null) {
            g.d();
            try {
                Thread.sleep(66);
            }
            catch (Exception exception) {}
        }
    }

    protected static boolean a(int n2) throws Exception {
        return false;
    }

    private static void e() {
        for (int i2 = 0; i2 < l; ++i2) {
            g.e(i2);
        }
        if (f.aO) {
            g.d();
        }
    }

    static void c() {
        try {
            g.e();
            if (f.aO) {
                g.d();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void a(int n2, int n3, int n4, int n5) {
        a = new int[8];
        a = new int[m][15];
        a = new byte[m][2][];
        a = new Image[m][1];
        a = new Graphics[m][1];
        a = new h[m];
        a = new int[m][6][4];
        g.a[0] = n2;
        g.a[1] = n3;
        g.a[2] = n4;
        g.a[4] = 0;
        g.a[5] = n5;
        g.a[7] = 0;
        c = true;
    }

    private static final boolean a(int n2, int n3) {
        return (a[n2][14] & n3) != 0;
    }

    private static final void b(int n2, int n3, boolean bl) {
        if (bl) {
            int[] nArray = a[n2];
            nArray[14] = nArray[14] | n3;
            return;
        }
        int[] nArray = a[n2];
        nArray[14] = nArray[14] & ~n3;
    }

    static void a(int n2, byte[] byArray, byte[] byArray2, byte[] byArray3, h h2, boolean bl, int n3, int n4, int n5) {
        if (bl) {
            g.a(n2, byArray, byArray2, byArray3, h2, n2, n3, n4, n5);
            return;
        }
        g.a(n2, byArray, byArray2, byArray3, h2, -1, n3, n4, n5);
    }

    private static void a(int n2, byte[] byArray, byte[] byArray2, byte[] byArray3, h h2, int n3, int n4, int n5, int n6) {
        if (!c) {
            return;
        }
        g.a(n2, false);
        g.a[n2][0] = byArray2;
        g.a[n2][1] = byArray3;
        g.a[n2][2] = f.a(byArray, 0);
        g.a[n2][3] = f.a(byArray, 2);
        g.a[n2][4] = a[n2][2] * a[2];
        g.a[n2][5] = a[n2][3] * a[5];
        g.a[n2] = h2;
        if (n3 > -1) {
            try {
                int n7 = a[0] % a[2];
                int n8 = 1 + (n7 != 0 ? 1 : 0);
                g.a[n2][6] = a[0] - n7 + n8 * a[2];
                int n9 = a[1] % a[5];
                int n10 = 1 + (n9 != 0 ? 1 : 0);
                g.a[n2][7] = a[1] - n9 + n10 * a[5];
                if (n3 == n2) {
                    if (a[n2][0] == null || a[n2][0].getWidth() != a[n2][6] || a[n2][0].getHeight() != a[n2][7]) {
                        g.a[n2][0] = Image.createImage((int)a[n2][6], (int)a[n2][7]);
                        g.a[n2][0] = a[n2][0].getGraphics();
                        g.b(n2, 64, true);
                    }
                } else {
                    g.a[n2][0] = a[n3][0];
                    g.a[n2][0] = a[n3][0];
                }
                g.b(n2, 4, true);
            }
            catch (Exception exception) {}
        }
        g.a[n2][8] = -1;
        g.a[n2][9] = -1;
        g.a[n2][10] = -1;
        g.a[n2][11] = -1;
        g.a[n2][0] = 1;
        g.a[n2][1] = 1;
        g.a[n2][12] = 0;
        g.a[n2][13] = 0;
        g.b(n2, 1, n5 == 1);
        g.b(n2, 16, n5 == 0);
        g.b(n2, 2, n6 == 1);
        g.b(n2, 32, n6 == 0);
        g.b(n2, 8, n4 == 32);
    }

    static void d(int n2) {
        g.a(n2, true);
    }

    private static void a(int n2, boolean bl) {
        if (!c) {
            return;
        }
        g.a[n2] = new int[15];
        if (bl) {
            g.a[n2] = new Image[1];
            g.a[n2] = new Graphics[1];
        }
        g.a[n2] = new byte[2][];
        g.a[n2] = null;
    }

    /*
     * WARNING - void declaration
     */
    static void a(Graphics graphics, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7;
        int n8;
        block40: {
            block41: {
                void var21_40;
                int n9;
                int n10;
                int n11;
                int n12;
                int n13;
                int[] nArray;
                block47: {
                    block45: {
                        block46: {
                            block44: {
                                block42: {
                                    block43: {
                                        if (!c) {
                                            return;
                                        }
                                        n8 = a[0];
                                        n7 = a[1];
                                        if (n4 == -1) {
                                            for (int i2 = 0; i2 < m; ++i2) {
                                                g.a(graphics, n2, n3, i2);
                                            }
                                            return;
                                        }
                                        nArray = a[n4];
                                        if (nArray[0] != 1 || nArray[1] != 1) {
                                            return;
                                        }
                                        n6 = nArray[12];
                                        n5 = nArray[13];
                                        if (!g.a(n4, 4)) break block40;
                                        n13 = 0;
                                        n12 = 0;
                                        n11 = 0;
                                        n10 = 0;
                                        if (f.a(graphics)) {
                                            n13 = f.a(graphics);
                                            n12 = f.b(graphics);
                                            n11 = f.c(graphics);
                                            n10 = f.d(graphics);
                                        }
                                        int n14 = n6;
                                        int n15 = n5;
                                        if (n14 < 0) {
                                            n14 -= a[2];
                                        }
                                        if (n15 < 0) {
                                            n15 -= a[5];
                                        }
                                        int n16 = n14 / a[2];
                                        int n17 = n15 / a[5];
                                        int n18 = n16 + nArray[6] / a[2] - 1;
                                        int n19 = n17 + nArray[7] / a[5] - 1;
                                        int n20 = 0;
                                        int n21 = 0;
                                        if (nArray[9] != n17 || nArray[11] != n19) {
                                            if (nArray[9] < n17 || nArray[11] < n19) {
                                                if (nArray[11] < n17) {
                                                    n20 = n17;
                                                    n21 = n19;
                                                } else {
                                                    n20 = nArray[11] + 1;
                                                    n21 = n19;
                                                }
                                            } else if (nArray[9] > n19) {
                                                n20 = n17;
                                                n21 = n19;
                                            } else {
                                                n20 = n17;
                                                n21 = nArray[9] - 1;
                                            }
                                        }
                                        if (g.a(n4, 64)) {
                                            q = 0;
                                        }
                                        if (nArray[8] != n16 || nArray[10] != n18) {
                                            void var21_33;
                                            if (nArray[8] < n16 || nArray[10] < n18) {
                                                if (nArray[10] < n16) {
                                                    n14 = n16;
                                                    n15 = n18;
                                                } else {
                                                    n14 = nArray[10] + 1;
                                                    n15 = n18;
                                                }
                                            } else if (nArray[8] > n18) {
                                                n14 = n16;
                                                n15 = n18;
                                            } else {
                                                n14 = n16;
                                                n15 = nArray[8] - 1;
                                            }
                                            int bl = n19 - n17;
                                            n9 = n17;
                                            if (nArray[9] != n17 || nArray[11] != n19) {
                                                if (nArray[9] < n17 || nArray[11] < n19) {
                                                    int n22 = bl - (n21 - n20 + 1);
                                                } else {
                                                    int n23 = bl - (n21 - n20 + 1);
                                                    n9 += n21 - n20 + 1;
                                                }
                                            }
                                            if (var21_33 >= 0) {
                                                g.a(a[n4][0], n4, n14, n9, n15 - n14, (int)var21_33, 0, 0);
                                            }
                                            nArray[8] = n16;
                                            nArray[10] = n18;
                                        }
                                        if (nArray[9] != n17 || nArray[11] != n19) {
                                            g.a(a[n4][0], n4, n16, n20, n18 - n16, n21 - n20, 0, 0);
                                            nArray[9] = n17;
                                            nArray[11] = n19;
                                        }
                                        if (graphics == null) break block41;
                                        boolean bl = false;
                                        if (g.a(n4, 17)) break block42;
                                        if (n6 >= 0) break block43;
                                        n2 -= n6;
                                        n6 = 0;
                                        boolean bl2 = true;
                                        break block44;
                                    }
                                    if (n6 <= nArray[4] - n8) break block44;
                                    n2 -= n6 - (nArray[4] - n8);
                                    n6 = nArray[4] - n8;
                                    boolean bl = true;
                                    break block44;
                                }
                                while (n6 < 0) {
                                    n6 += nArray[6];
                                }
                            }
                            if (g.a(n4, 34)) break block45;
                            if (n5 >= 0) break block46;
                            n3 -= n5;
                            n5 = 0;
                            boolean bl = true;
                            break block47;
                        }
                        if (n5 <= nArray[5] - n7) break block47;
                        n3 -= n5 - (nArray[5] - n7);
                        n5 = nArray[5] - n7;
                        boolean bl = true;
                        break block47;
                    }
                    while (n5 < 0) {
                        n5 += nArray[7];
                    }
                }
                n9 = n6 % nArray[6];
                int n24 = n5 % nArray[7];
                int n25 = (n6 + n8) % nArray[6];
                int n26 = (n5 + n7) % nArray[7];
                f.b(graphics, n13, n12, n11, n10);
                if (n25 > n9) {
                    if (n26 > n24) {
                        g.a(graphics, n4, n9, n24, n8, n7, 0 + n2, 0 + n3, (boolean)var21_40);
                    } else {
                        g.a(graphics, n4, n9, n24, n8, n7 - n26, 0 + n2, 0 + n3, (boolean)var21_40);
                        f.b(graphics, n13, n12, n11, n10);
                        g.a(graphics, n4, n9, 0, n8, n26, 0 + n2, n7 - n26 + n3, (boolean)var21_40);
                    }
                } else if (n26 > n24) {
                    g.a(graphics, n4, n9, n24, n8 - n25, n7, 0 + n2, 0 + n3, (boolean)var21_40);
                    f.b(graphics, n13, n12, n11, n10);
                    g.a(graphics, n4, 0, n24, n25, n7, n8 - n25 + n2, 0 + n3, (boolean)var21_40);
                } else {
                    g.a(graphics, n4, n9, n24, n8 - n25, n7 - n26, 0 + n2, 0 + n3, (boolean)var21_40);
                    f.b(graphics, n13, n12, n11, n10);
                    g.a(graphics, n4, n9, 0, n8 - n25, n26, 0 + n2, n7 - n26 + n3, (boolean)var21_40);
                    f.b(graphics, n13, n12, n11, n10);
                    g.a(graphics, n4, 0, n24, n25, n7 - n26, n8 - n25 + n2, 0 + n3, (boolean)var21_40);
                    f.b(graphics, n13, n12, n11, n10);
                    g.a(graphics, n4, 0, 0, n25, n26, n8 - n25 + n2, n7 - n26 + n3, (boolean)var21_40);
                }
                f.b(graphics, n13, n12, n11, n10);
            }
            return;
        }
        if (graphics != null) {
            int n25;
            int n26 = n6;
            int n27 = n5;
            if (n26 < 0) {
                n26 -= a[2];
            }
            if (n27 < 0) {
                n27 -= a[5];
            }
            int n28 = n26 / a[2];
            int n29 = n27 / a[5];
            int n30 = n8 / a[2];
            if (n30 * a[2] < n8) {
                ++n30;
            }
            if ((n25 = n7 / a[5]) * a[5] < n7) {
                ++n25;
            }
            int n31 = n28 * a[2] - n6;
            int n32 = n29 * a[5] - n5;
            g.a(graphics, n4, n28, n29, n30, n25, n31 + n2, n32 + n3);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl) {
        if (bl) {
            if (n7 > f.cw || n8 > f.cx || n7 + n5 < 0 || n8 + n6 < 0) {
                return;
            }
            f.a(graphics, n7, n8, n5, n6);
            f.a(graphics, 0, 0, f.cw, f.cx);
            graphics.drawImage(a[n2][0], n7 - n3, n8 - n4, 0);
            return;
        }
        f.a(graphics, n7, n8, n5, n6);
        graphics.drawImage(a[n2][0], n7 - n3, n8 - n4, 0);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        int n10;
        int n11;
        int n12;
        boolean bl = g.a(n2, 4);
        boolean bl2 = g.a(n2, 1);
        boolean bl3 = g.a(n2, 2);
        int n13 = a[n2][2];
        int n14 = a[n2][3];
        byte[] byArray = a[n2][0];
        byte[] byArray2 = a[n2][1];
        int n15 = a[2];
        int n16 = a[5];
        if (bl) {
            n12 = n3 * a[2] % a[n2][6] + n7;
            n11 = n4 * a[5] % a[n2][7] + n8;
            if (n12 < 0) {
                n12 += a[n2][6];
            }
            if (n11 < 0) {
                n11 += a[n2][7];
            }
        } else {
            n12 = n7;
            n11 = n8;
        }
        if (bl2) {
            while (n3 < 0) {
                n3 += n13;
            }
            while (n3 >= n13) {
                n3 -= n13;
            }
        } else if (!g.a(n2, 16)) {
            if (n3 < 0) {
                n12 -= n3 * n15;
                n5 += n3;
                n3 = 0;
                if (bl && n12 >= a[n2][6]) {
                    n12 = 0;
                }
            }
            if (n3 + n5 >= n13) {
                n5 = n13 - n3 - 1;
            }
            if (n5 < 0) {
                return;
            }
        }
        if (bl3) {
            while (n4 < 0) {
                n4 += n14;
            }
            while (n4 >= n14) {
                n4 -= n14;
            }
        } else if (!g.a(n2, 32)) {
            if (n4 < 0) {
                n11 -= n4 * n16;
                n6 += n4;
                n4 = 0;
                if (bl && n11 >= a[n2][7]) {
                    n11 = 0;
                }
            }
            if (n4 + n6 >= n14) {
                n6 = n14 - n4 - 1;
            }
            if (n6 < 0) {
                return;
            }
        }
        int n17 = n12;
        int n18 = n11;
        while (n6-- >= 0) {
            n17 = n12;
            int n19 = n5;
            int n20 = n3;
            while (n19-- >= 0) {
                int n21;
                boolean bl4;
                int n22 = n20 + n4 * n13;
                if (n22 < byArray.length && !(bl4 = (n21 = byArray[n22] & 0xFF) == 255)) {
                    int n23 = byArray2 == null ? 0 : byArray2[n22] & 0xFF;
                    if (a[n2].b() == 0) {
                        a[n2].a(graphics, n21, n17, n18, n23);
                    } else {
                        n10 = n17;
                        n9 = n18;
                        if ((n23 & 1) != 0) {
                            n10 += n15;
                        }
                        if ((n23 & 2) != 0) {
                            n9 += n16;
                        }
                        int n24 = n23;
                        int n25 = n9;
                        int n26 = n10;
                        int n27 = n21;
                        Graphics graphics2 = graphics;
                        h h2 = a[n2];
                        h2.a(graphics2, n27, n26, n25, n24, 0, 0);
                    }
                }
                n17 += n15;
                if (++n20 >= n13) {
                    if (!bl2) break;
                    n20 = 0;
                }
                if (!bl || n17 < a[n2][6]) continue;
                n17 = 0;
            }
            n18 += n16;
            if (++n4 >= n14) {
                if (!bl3) break;
                n4 = 0;
            }
            if (!bl || n18 < a[n2][7]) continue;
            n18 = 0;
        }
        if (g.a(n2, 64)) {
            int n28;
            int n29;
            if (n17 > n12) {
                n10 = n17;
                n9 = 0;
            } else {
                n10 = a[n2][6];
                n9 = n17;
            }
            if (n18 > n11) {
                n29 = n18;
                n28 = 0;
            } else {
                n29 = a[n2][7];
                n28 = n18;
            }
            for (int i2 = 0; i2 < 4; ++i2) {
                if ((i2 == 1 || i2 == 3) && n9 == 0 || (i2 == 2 || i2 == 3) && n28 == 0) continue;
                int[] nArray = a[n2][q];
                int[] nArray2 = nArray;
                nArray[0] = i2 == 0 || i2 == 2 ? n12 : 0;
                nArray2[1] = i2 == 0 || i2 == 1 ? n11 : 0;
                nArray2[2] = i2 == 0 || i2 == 2 ? n10 - n12 : n9;
                nArray2[3] = i2 == 0 || i2 == 1 ? n29 - n11 : n28;
                ++q;
            }
        }
    }

    private static final int a(int n2, int n3) {
        if (g.a(n2, 8)) {
            return a[n2][5] - a[1] - n3;
        }
        return n3;
    }

    static final void a(int n2, int n3, int n4) {
        g.a[n2][12] = n3;
        g.a[n2][13] = g.a(n2, n4);
        if (g.a(n2, 16)) {
            if (a[n2][12] < 0) {
                g.a[n2][12] = 0;
            } else if (a[n2][12] + a[0] > a[n2][4]) {
                g.a[n2][12] = a[n2][4] - a[0];
            }
        }
        if (g.a(n2, 32)) {
            if (a[n2][13] < 0) {
                g.a[n2][13] = 0;
                return;
            }
            if (a[n2][13] + a[1] > a[n2][5]) {
                g.a[n2][13] = a[n2][5] - a[1];
            }
        }
    }

    static final int b(int n2) {
        if (g.a(n2, 8)) {
            return a[n2][5] - a[1] - a[n2][13];
        }
        return a[n2][13];
    }

    static final int a(int n2, int n3, int n4) {
        n4 = g.a(n2, n4);
        int n5 = a[n2][0][n4 * a[n2][2] + n3] & 0xFF;
        return n5;
    }

    static final int b(int n2, int n3, int n4) {
        n4 = g.a(n2, n4);
        if (a[n2][1] == null) {
            return 0;
        }
        return a[n2][1][n4 * a[n2][2] + n3] & 0xFF;
    }

    static void a(int n2, h h2, int n3, int n4, int n5, int n6) {
        if (q == 0) {
            return;
        }
        int[] nArray = a[n2];
        int n7 = h2.e(n3);
        int n8 = h2.f(n3);
        int n9 = h2.c(n3);
        int n10 = h2.d(n3);
        n5 = g.a(n2, n5);
        int n11 = nArray[12];
        int n12 = nArray[13];
        int n13 = n11 % a[2];
        int n14 = n12 % a[5];
        if (n11 < 0) {
            n13 = a[2] + n13;
        }
        if (n12 < 0) {
            n14 = a[5] + n14;
        }
        n4 -= (n11 -= n13);
        n5 -= (n12 -= n14);
        if (g.a(n2, 17) && n11 < 0) {
            n11 = nArray[6] + n11 % nArray[6];
        }
        if (g.a(n2, 34) && n12 < 0) {
            n12 = nArray[7] + n12 % nArray[7];
        }
        int n15 = n11 % nArray[6];
        int n16 = n12 % nArray[7];
        int n17 = nArray[6] - n15;
        int n18 = nArray[7] - n16;
        Graphics graphics = a[n2][0];
        int n19 = f.a(graphics);
        int n20 = f.b(graphics);
        int n21 = f.c(graphics);
        int n22 = f.d(graphics);
        int n23 = 0;
        n23 = q;
        while (--n23 >= 0) {
            int n24;
            int n25;
            int[] nArray2 = a[n2][n23];
            int n26 = nArray2[0] - n15;
            if (nArray2[0] < n15) {
                n26 += nArray[6];
            }
            if (n4 + n7 >= (n25 = n26 + nArray2[2]) || n4 + n7 + n9 < n26) continue;
            int n27 = nArray2[1] - n16;
            if (nArray2[1] < n16) {
                n27 += nArray[7];
            }
            if (n5 + n8 >= (n24 = n27 + nArray2[3]) || n5 + n8 + n10 < n27) continue;
            if (n4 + n7 < n17) {
                if (n5 + n8 < n18) {
                    f.b(graphics, n19, n20, n21, n22);
                    f.a(graphics, n15, n16, n17, n18);
                    f.a(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                    int n28 = n16 + n5;
                    int n29 = n15 + n4;
                    int n30 = n3;
                    Graphics graphics2 = graphics;
                    h h3 = h2;
                    h3.a(graphics2, n30, n29, n28, 0, 0, 0);
                }
                if (n5 + n8 + n10 >= n18 && n16 != 0) {
                    f.b(graphics, n19, n20, n21, n22);
                    f.a(graphics, n15, 0, n17, n16);
                    f.a(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                    int n31 = n5 - n18;
                    int n32 = n15 + n4;
                    int n33 = n3;
                    Graphics graphics3 = graphics;
                    h h4 = h2;
                    h4.a(graphics3, n33, n32, n31, 0, 0, 0);
                }
            }
            if (n4 + n7 + n9 < n17 || n15 == 0) continue;
            if (n5 + n8 < n18) {
                f.b(graphics, n19, n20, n21, n22);
                f.a(graphics, 0, n16, n15, n18);
                f.a(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
                int n34 = n16 + n5;
                int n35 = n4 - n17;
                int n36 = n3;
                Graphics graphics4 = graphics;
                h h5 = h2;
                h5.a(graphics4, n36, n35, n34, 0, 0, 0);
            }
            if (n5 + n8 + n10 < n18 || n16 == 0) continue;
            f.b(graphics, n19, n20, n21, n22);
            f.a(graphics, 0, 0, n15, n16);
            f.a(graphics, nArray2[0], nArray2[1], nArray2[2], nArray2[3]);
            int n37 = n5 - n18;
            int n38 = n4 - n17;
            int n39 = n3;
            Graphics graphics5 = graphics;
            h h6 = h2;
            h6.a(graphics5, n39, n38, n37, 0, 0, 0);
        }
        f.b(graphics, n19, n20, n21, n22);
    }

    static {
        b = false;
        c = false;
        m = 4;
        n = -1;
        o = -1;
        p = 0;
        r = 3;
    }
}

