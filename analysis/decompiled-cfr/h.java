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
public final class h {
    protected static final byte[] a = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    protected static final byte[] b = new byte[]{73, 72, 68, 82};
    protected static final byte[] c = new byte[]{80, 76, 84, 69};
    protected static final byte[] d = new byte[]{116, 82, 78, 83};
    protected static final byte[] e = new byte[]{73, 68, 65, 84};
    protected static final byte[] f;
    protected static final byte[] g;
    static final byte[] h;
    public static int[] a;
    public static boolean a;
    public static boolean b;
    public static int a;
    public static int b;
    int c;
    private int A;
    private int B;
    private byte[] C;
    private static final boolean i;
    private static int[] j;
    private boolean j;
    static int d;
    static int e;
    static int f;
    int g;
    int h;
    private int C;
    private int D;
    private int E;
    boolean c;
    boolean d;
    static byte[] i;
    byte[] j = i;
    short[][] a;
    private short b;
    private int F = -1;
    private int[] k;
    static short[] a;
    static int i;
    static int j;
    static int k;
    static int l;
    static int m;
    private static int G;
    static int[] b;
    static int[] c;
    int n;
    short[] b;
    short[] c;
    byte[] k = new int[4];
    byte[] l;
    short[] d = false;
    short[] e;
    byte[] m;
    short[] f;
    byte[] n;
    short[] g;
    byte[] o;
    byte[] p;
    byte[] q;
    byte[] r;
    byte[] s;
    short[] h;
    byte[] t;
    byte[] u;
    byte[] v;
    byte[] w;
    byte[] x;
    short[][] b;
    int o;
    byte[] y;
    short[] i;
    int p;
    short[][] c = false;
    int[][] a;
    byte[] z;
    int q;
    int r;
    int s;
    boolean e;
    boolean f;
    short a;
    int t;
    int u;
    Image[][][] a;
    int[][][] a;
    Image[][] a;
    static final int[] d;
    static final int[] e;
    static final int[] f;
    static final int[] g;
    byte[] A = -1;
    int[] h;
    byte[] B = -1;
    static int v;
    static int w;
    static int x;
    static int y;
    static int[] i;
    static boolean g;
    static boolean h;
    static int z;
    private static boolean k;
    private static char a;

    final void a(byte[] byArray, int n2) {
        this.a(byArray, n2, 0xFFFFFF, 1, null);
    }

    private int a(int n2, byte[] byArray) {
        this.n = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
        if (this.n > 0) {
            int n3;
            if ((this.p & 0x20) != 0) {
                this.b = new short[this.n];
                this.c = new short[this.n];
            }
            this.k = new byte[this.n];
            this.l = new byte[this.n];
            int n4 = 0;
            int n5 = 0;
            Object object = null;
            this.A = new byte[this.n];
            this.h = new int[this.n];
            boolean bl = false;
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            for (n3 = 0; n3 < this.n; ++n3) {
                short[] sArray;
                bl4 = false;
                bl5 = false;
                if ((byArray[n2] & 0xFF) == 0) {
                    ++n2;
                    this.A[n3] = 0;
                    bl = false;
                    bl2 = true;
                    bl3 = true;
                } else if ((byArray[n2] & 0xFF) == 255) {
                    ++n2;
                    this.A[n3] = 1;
                    bl = true;
                    bl2 = false;
                    bl3 = true;
                } else if ((byArray[n2] & 0xFF) == 254) {
                    ++n2;
                    this.A[n3] = 2;
                    bl = true;
                    bl2 = false;
                    bl3 = true;
                } else if ((byArray[n2] & 0xFF) == 253) {
                    ++n2;
                    this.A[n3] = 5;
                    bl = false;
                    bl2 = false;
                    bl3 = true;
                } else if ((byArray[n2] & 0xFF) == 252) {
                    ++n2;
                    this.A[n3] = 3;
                    bl = true;
                    bl2 = false;
                    bl3 = true;
                    bl4 = true;
                } else if ((byArray[n2] & 0xFF) == 251) {
                    ++n2;
                    this.A[n3] = 4;
                    bl = true;
                    bl2 = false;
                    bl3 = true;
                    bl4 = true;
                } else if ((byArray[n2] & 0xFF) == 250) {
                    ++n2;
                    this.A[n3] = 6;
                    bl = true;
                    bl2 = false;
                    bl3 = false;
                    bl5 = true;
                } else if ((byArray[n2] & 0xFF) == 249) {
                    ++n2;
                    this.A[n3] = 7;
                    bl = true;
                    bl2 = false;
                    bl3 = false;
                    bl5 = true;
                }
                if (bl) {
                    this.h[n3] = (byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8) + ((byArray[n2++] & 0xFF) << 16) + ((byArray[n2++] & 0xFF) << 24);
                }
                if (bl2 && (this.p & 0x20) != 0) {
                    this.b[n3] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                    this.c[n3] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                }
                if (bl3) {
                    this.k[n3] = byArray[n2++];
                    this.l[n3] = byArray[n2++];
                }
                if (bl4) {
                    if (object == null) {
                        object = new short[this.n][];
                    }
                    short[] sArray2 = new short[2];
                    sArray = sArray2;
                    sArray2[0] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                    sArray[1] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                    object[n3] = sArray;
                    ++n4;
                    n5 += 2;
                }
                if (!bl5) continue;
                if (object == null) {
                    object = new short[this.n][];
                }
                short[] sArray3 = new short[4];
                sArray = sArray3;
                sArray3[0] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                sArray[1] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                sArray[2] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                sArray[3] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                object[n3] = sArray;
                ++n4;
                n5 += 4;
            }
            if (n4 > 0) {
                this.d = new short[n5];
                this.e = new short[n4 << 1];
                n3 = 0;
                short s = 0;
                for (int n6 = 0; n6 < this.n; n6 = (int)((short)(n6 + 1))) {
                    int n7 = this.A[n6] == 3 || this.A[n6] == 4 ? 2 : (this.A[n6] == 6 || this.A[n6] == 7 ? 4 : -1);
                    if (n7 <= 0) continue;
                    this.e[(n3 << 1) + 0] = n6;
                    this.e[(n3 << 1) + 1] = s;
                    for (int i2 = 0; i2 < n7; ++i2) {
                        this.d[s] = object[n6][i2];
                        s = (short)(s + 1);
                    }
                    object[n6] = null;
                    ++n3;
                }
            }
        }
        return n2;
    }

    private int b(int n2, byte[] byArray) {
        int n3;
        if ((n3 = (int)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8))) > 0) {
            this.o = new byte[n3];
            this.q = new byte[n3];
            this.r = new byte[n3];
            this.p = new byte[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                this.o[i2] = byArray[n2++];
                this.q[i2] = byArray[n2++];
                this.r[i2] = byArray[n2++];
                this.p[i2] = byArray[n2++];
            }
        }
        return n2;
    }

    private int c(int n2, byte[] byArray) {
        int n3;
        if ((n3 = (int)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8))) > 0) {
            this.m = new byte[n3];
            this.f = new short[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                this.m[i2] = byArray[n2++];
                this.f[i2] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
            }
        }
        return n2;
    }

    private int d(int n2, byte[] byArray) {
        int n3;
        if ((n3 = (int)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8))) > 0) {
            this.t = new byte[n3];
            this.u = new byte[n3];
            this.v = new byte[n3];
            this.w = new byte[n3];
            this.x = new byte[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                this.t[i2] = byArray[n2++];
                this.u[i2] = byArray[n2++];
                this.v[i2] = byArray[n2++];
                this.w[i2] = byArray[n2++];
                this.x[i2] = byArray[n2++];
            }
        }
        return n2;
    }

    private int e(int n2, byte[] byArray) {
        int n3;
        if ((n3 = (int)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8))) > 0) {
            this.s = new byte[n3];
            this.h = new short[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                this.s[i2] = byArray[n2++];
                this.h[i2] = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
            }
        }
        return n2;
    }

    private void a(byte[] byArray, int n2, int n3, int n4, Image image) {
        try {
            if (byArray == null) {
                return;
            }
            if (g) {
                System.gc();
            }
            ++n2;
            boolean bl = false;
            int n5 = ++n2;
            int n6 = ++n2;
            int n7 = ++n2;
            int n8 = ++n2;
            ++n2;
            this.p = (byArray[n5] & 0xFF) + ((byArray[n6] & 0xFF) << 8) + ((byArray[n7] & 0xFF) << 16) + ((byArray[n8] & 0xFF) << 24);
            n2 = this.a(n2, byArray);
            n2 = this.b(n2, byArray);
            n2 = this.c(n2, byArray);
            n2 = this.d(n2, byArray);
            n2 = this.e(n2, byArray);
            if (this.n <= 0) {
                if (g) {
                    System.gc();
                }
                return;
            }
            if ((this.p & 0x1000000) != 0) {
                this.a(n2, byArray, n3, n4);
            }
            this.b = new short[55][];
            this.o = -1;
            int n9 = this.b();
            if (n9 > 0) {
                int n10 = 0;
                if ((this.p & 0x400) == 0) {
                    this.n = new byte[n9 << 2];
                    for (int i2 = 0; i2 < n9; ++i2) {
                        this.a(i, i2, 0, 0, 0);
                        this.n[n10++] = (byte)i[0];
                        this.n[n10++] = (byte)i[1];
                        this.n[n10++] = (byte)(i[2] - i[0]);
                        this.n[n10++] = (byte)(i[3] - i[1]);
                    }
                } else {
                    this.g = new short[n9 << 2];
                    for (int i3 = 0; i3 < n9; ++i3) {
                        this.a(i, i3, 0, 0, 0);
                        this.g[n10++] = (short)i[0];
                        this.g[n10++] = (short)i[1];
                        this.g[n10++] = (short)(i[2] - i[0]);
                        this.g[n10++] = (short)(i[3] - i[1]);
                    }
                }
            }
            if (g) {
                System.gc();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final void a(boolean bl) {
        this.z = null;
        this.c = null;
        this.a = null;
        this.y = null;
        this.i = null;
        this.B = null;
        if (g) {
            System.gc();
        }
    }

    final void a(int n2, byte[] byArray) {
        int n3;
        if (this.b[n2] == null) {
            this.b[n2] = new short[this.n];
            for (n3 = 0; n3 < this.n; ++n3) {
                this.b[n2][n3] = (short)n3;
            }
        }
        if (byArray == null) {
            return;
        }
        n3 = 0;
        while (n3 < byArray.length) {
            int n4 = (byArray[n3++] & 0xFF) + ((byArray[n3++] & 0xFF) << 8);
            int n5 = (byArray[n3++] & 0xFF) + ((byArray[n3++] & 0xFF) << 8);
            this.b[n2][n4] = (short)n5;
        }
    }

    final int a(int n2, int n3) {
        return this.u[this.h[n2] + n3] & 0xFF;
    }

    final int a(int n2) {
        return this.s[n2] & 0xFF;
    }

    private int g(int n2) {
        return this.m[n2] & 0xFF;
    }

    private int h(int n2) {
        return this.k[n2] & 0xFF;
    }

    final int b(int n2) {
        return this.l[n2] & 0xFF;
    }

    private int i(int n2) {
        return this.v[n2];
    }

    private int j(int n2) {
        return this.w[n2];
    }

    private int k(int n2) {
        return this.q[n2];
    }

    private int l(int n2) {
        return this.r[n2];
    }

    final int c(int n2) {
        if ((this.p & 0x400) == 0) {
            return this.n[(n2 << 2) + 2] & 0xFF;
        }
        return this.g[(n2 << 2) + 2] & 0xFFFF;
    }

    final int d(int n2) {
        if ((this.p & 0x400) == 0) {
            return this.n[(n2 << 2) + 3] & 0xFF;
        }
        return this.g[(n2 << 2) + 3] & 0xFFFF;
    }

    final int e(int n2) {
        if ((this.p & 0x400) == 0) {
            return this.n[(n2 << 2) + 0];
        }
        return this.g[(n2 << 2) + 0];
    }

    final int f(int n2) {
        if ((this.p & 0x400) == 0) {
            return this.n[(n2 << 2) + 1];
        }
        return this.g[(n2 << 2) + 1];
    }

    final int b(int n2, int n3) {
        int n4 = this.f[n2] + n3;
        int n5 = this.p[n4] & 0xFF;
        int n6 = this.o[n4] & 0xFF;
        return n6 |= (n5 & 0xC0) << 2;
    }

    private int d(int n2, int n3) {
        return this.k(this.f[n2] + n3);
    }

    private int e(int n2, int n3) {
        return this.l(this.f[n2] + n3);
    }

    final int c(int n2, int n3) {
        int n4 = this.h[n2] + n3;
        int n5 = this.t[n4] & 0xFF;
        return n5 |= (this.x[n4] & 0xC0) << 2;
    }

    final void a(int[] nArray, int n2, int n3, int n4, int n5, int n6) {
        v = Integer.MAX_VALUE;
        w = Integer.MAX_VALUE;
        x = Integer.MIN_VALUE;
        y = Integer.MIN_VALUE;
        G = 1;
        int n7 = n6;
        int n8 = n5;
        int n9 = n4;
        int n10 = n3;
        int n11 = n2;
        h h2 = this;
        h2.a(null, n11, n10, n9, n8, n7, 0, 0);
        G = 0;
        nArray[0] = v;
        nArray[1] = w;
        nArray[2] = x;
        nArray[3] = y;
    }

    final void a(int[] nArray, int n2, int n3, int n4, int n5) {
        v = Integer.MAX_VALUE;
        w = Integer.MAX_VALUE;
        x = Integer.MIN_VALUE;
        y = Integer.MIN_VALUE;
        G = 1;
        int n6 = n5;
        int n7 = n4;
        int n8 = n3;
        int n9 = n2;
        h h2 = this;
        h2.a(null, n9, n8, n7, n6, 0, 0);
        G = 0;
        nArray[0] = v;
        nArray[1] = w;
        nArray[2] = x;
        nArray[3] = y;
    }

    private Image a(int n2, int n3) {
        if (this.a != null && n3 >= 0 && n3 < this.a.length && this.a[n3] != null && n2 >= 0 && n2 < this.a[n3].length) {
            return this.a[n3][n2];
        }
        if (this.a != null && n3 >= 0 && n3 < this.a.length && this.a[n3] != null && n2 >= 0 && n2 < this.a[n3].length) {
            return this.a[n3][n2][0];
        }
        return null;
    }

    final int a() {
        if (this.s == null) {
            return 0;
        }
        return this.s.length;
    }

    final int b() {
        if (this.m == null) {
            return 0;
        }
        return this.m.length;
    }

    private boolean a(int n2) {
        if (this.i == null) {
            return false;
        }
        return this.y != null;
    }

    private byte[] a(int n2) {
        return this.y;
    }

    private int m(int n2) {
        return this.i[n2] & 0xFFFF;
    }

    public static int[] a(int[] nArray) {
        if (nArray == null || nArray != b) {
            if (b == null) {
                b = new int[2048];
            }
            return b;
        }
        if (nArray == null || nArray != c) {
            if (c == null) {
                c = new int[1];
            }
            return c;
        }
        return null;
    }

    private static boolean a() {
        return false;
    }

    final void b(boolean bl) {
    }

    final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9 = this.h[n2] + n3;
        int n10 = this.t[n9] & 0xFF;
        n10 |= (this.x[n9] & 0xC0) << 2;
        int n11 = this.i(n9);
        int n12 = this.j(n9);
        int n13 = this.x[n9] & 0xF;
        if ((n6 & 1) != 0) {
            n13 = e[n13 & 7] | n13 & 0xFFFFFFF8;
            n11 = -n11;
        }
        if ((n6 & 2) != 0) {
            n13 = f[n13 & 7] | n13 & 0xFFFFFFF8;
            n12 = -n12;
        }
        if ((n6 & 4) != 0) {
            n13 = g[n13 & 7] | n13 & 0xFFFFFFF8;
            int n14 = n11;
            n11 = -n12;
            n12 = n14;
        }
        this.a(graphics, n10, n4 + n11, n5 + n12, n13, n7, n8);
    }

    final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = this.g(n2);
        if (n8 > 0) {
            if (h.a()) {
                z = 0xFFFFFFF;
            }
            for (int i2 = 0; i2 < n8; ++i2) {
                this.b(graphics, n2, i2, n3, n4, n5, n6, n7);
            }
            if (h.a()) {
                z = 0xFFFFFFF;
            }
        }
    }

    private void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        int n10 = this.f[n2] + n3;
        int n11 = this.p[n10] & 0xFF;
        int n12 = this.o[n10] & 0xFF;
        int n13 = n12 |= (n11 & 0xC0) << 2;
        if ((n11 & 0x10) == 0 && this.o >= 0) {
            n12 = this.b[this.o][n12];
        }
        int n14 = 0;
        int n15 = 0;
        int n16 = 0;
        int n17 = 0;
        if ((n11 & 0x10) == 0) {
            n16 = this.h(n12);
            n17 = this.b(n12);
        }
        n14 = this.k(n10);
        n15 = this.l(n10);
        if ((n11 & 4) != 0) {
            n9 = n16;
            n16 = n17;
            n17 = n9;
        }
        if ((n6 & 1) != 0) {
            n11 = e[n11 & 7] | n11 & 0xFFFFFFF8;
            n14 = -n14 - n16;
        }
        if ((n6 & 2) != 0) {
            n11 = f[n11 & 7] | n11 & 0xFFFFFFF8;
            n15 = -n15 - n17;
        }
        if ((n6 & 4) != 0) {
            n11 = g[n11 & 7] | n11 & 0xFFFFFFF8;
            n9 = n14;
            n14 = -n15 - n17;
            n15 = n9;
        }
        n4 += n14;
        n5 += n15;
        if ((n11 & 0x10) != 0) {
            this.a(graphics, n12, n4, n5, n11 & 0xF, n7, n8);
            return;
        }
        this.a(graphics, n13, n4, n5, n11 & 0xF);
    }

    private int a(int n2, byte[] byArray, int n3, int n4) {
        if ((this.p & 0x1000000) != 0) {
            int n5;
            int n6;
            int n7;
            int n8;
            if (n2 >= byArray.length) {
                return n2;
            }
            short s = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
            this.q = byArray[n2++] & 0xFF;
            this.r = byArray[n2++] & 0xFF;
            if (this.r == 0) {
                this.r = 256;
            }
            if (this.a == null) {
                this.a = new int[16][];
            }
            for (n8 = 0; n8 < this.q; ++n8) {
                int n9;
                this.a[n8] = new int[this.r];
                if (s == -30584) {
                    for (n7 = 0; n7 < this.r; ++n7) {
                        if (((n6 = (byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8) + ((byArray[n2++] & 0xFF) << 16) + ((byArray[n2++] & 0xFF) << 24)) & 0xFF000000) != -16777216) {
                            this.e = true;
                            if ((n6 & 0xFF000000) != 0) {
                                this.f = true;
                            }
                        }
                        this.a[n8][n7] = n6;
                    }
                    continue;
                }
                if (s == 17476) {
                    for (n7 = 0; n7 < this.r; ++n7) {
                        if (((n6 = (int)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8))) & 0xF000) != 61440) {
                            this.e = true;
                            if ((n6 & 0xF000) != 0) {
                                this.f = true;
                            }
                        }
                        this.a[n8][n7] = (n6 & 0xF000) << 16 | (n6 & 0xF000) << 12 | (n6 & 0xF00) << 12 | (n6 & 0xF00) << 8 | (n6 & 0xF0) << 8 | (n6 & 0xF0) << 4 | (n6 & 0xF) << 4 | n6 & 0xF;
                    }
                    continue;
                }
                if (s == 21781) {
                    for (n7 = 0; n7 < this.r; ++n7) {
                        n6 = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                        n5 = -16777216;
                        if ((n6 & 0x8000) != 32768) {
                            n5 = 0;
                            this.e = true;
                        }
                        if ((n9 = n5 | (n6 & 0x7C00) << 9 | (n6 & 0x3E0) << 6 | (n6 & 0x1F) << 3) == 0xF800F8) {
                            n9 = 0xFF00FF;
                        }
                        this.a[n8][n7] = n9;
                    }
                    continue;
                }
                if (s != 25861) continue;
                for (n7 = 0; n7 < this.r; ++n7) {
                    n6 = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
                    n5 = -16777216;
                    if ((n6 & 0xFFFF) == 63519) {
                        n5 = 0;
                        this.e = true;
                    }
                    if ((n9 = n5 | (n6 & 0xF800) << 8 | (n6 & 0x7E0) << 5 | (n6 & 0x1F) << 3) == 0xF800F8) {
                        n9 = 0xFF00FF;
                    }
                    this.a[n8][n7] = n9;
                }
            }
            this.a = (short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8));
            if (this.a == 25840 || this.a == -22976) {
                n8 = this.r - 1;
                this.t = 1;
                this.u = 0;
                while (n8 != 0) {
                    n8 >>= 1;
                    this.t <<= 1;
                    ++this.u;
                }
                --this.t;
            }
            if (this.n > 0) {
                this.i = new short[this.n];
                n8 = 0;
                n7 = n2;
                for (n6 = 0; n6 < this.n; ++n6) {
                    n5 = (this.p & 0x80) != 0 ? (byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8) + ((byArray[n2++] & 0xFF) << 16) + ((byArray[n2++] & 0xFF) << 24) : (int)((short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8)));
                    this.i[n6] = (short)n8;
                    n8 += n5;
                    n2 += n5;
                }
                n2 = n7;
                this.y = new byte[n8];
                for (n8 = 0; n8 < this.n; ++n8) {
                    n7 = (this.p & 0x80) != 0 ? (byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8) + ((byArray[n2++] & 0xFF) << 16) + ((byArray[n2++] & 0xFF) << 24) : (int)((short)((byArray[n2++] & 0xFF) + ((byArray[n2++] & 0xFF) << 8)));
                    System.arraycopy(byArray, n2, this.a(n8), this.m(n8), n7);
                    n2 += n7;
                }
            }
        }
        return n2;
    }

    final void a(int n2, int n3, int n4, int n5) {
        this.e(n2);
        if (i && j != null) {
            this.f(n2);
        }
        if (this.n == 0) {
            return;
        }
        if (n4 == -1) {
            n4 = this.n - 1;
        }
        if ((this.p & 0x1000008) != 0) {
            if (n5 >= 0) {
                for (int i2 = n3; i2 <= n4; ++i2) {
                    this.a[n2][i2] = this.a[n5][i2];
                }
            } else {
                int n6 = this.s;
                this.s = n2;
                if (g) {
                    System.gc();
                }
                for (int i3 = n3; i3 <= n4; ++i3) {
                    int[] nArray;
                    if (this.A[i3] != 0) continue;
                    int n7 = this.h(i3);
                    int n8 = this.b(i3);
                    if (n7 <= 0 || n8 <= 0 || (nArray = this.a(i3)) == null) continue;
                    if (!i || j == null) {
                        this.b(nArray, n7, n8, n2, i3);
                        continue;
                    }
                    this.c(nArray, n7, n8, n2, i3);
                }
                if (g) {
                    System.gc();
                }
                this.s = n6;
            }
        }
        if (g) {
            System.gc();
        }
    }

    private void b(int[] nArray, int n2, int n3, int n4, int n5) {
        int n6 = n2 * n3;
        if (this.a[n4][n5] == null || this.a[n4][n5].length != n6) {
            this.a[n4][n5] = new int[n6];
        }
        System.arraycopy(nArray, 0, this.a[n4][n5], 0, n6);
    }

    final void a(int n2) {
        boolean bl = g;
        if (g) {
            System.gc();
            g = false;
        }
        int n3 = this.B.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4;
            if (this.a(i2, n2) != null || this.B[i2] == 0) continue;
            for (n4 = i2 + 1; n4 < n3 && this.a(n4, n2) == null && this.B[n4] != 0; ++n4) {
            }
            this.a(n2, i2, n4 - 1, -1);
            i2 = n4;
        }
        g = bl;
        if (g) {
            System.gc();
        }
    }

    final void b(int n2) {
        int n3 = this.B.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.a(i2, n2) == null || this.B[i2] != 0) continue;
            this.c(n2, i2);
        }
    }

    private void a(Object object) {
        this.a = (int[][][])object;
    }

    final void a(h h2) {
        this.a(h2.a);
    }

    private void e(int n2) {
        if (this.a == null) {
            this.a = new int[this.q][][];
        }
        if (this.a[n2] == null) {
            this.a[n2] = new int[this.n][];
        }
    }

    private void c(int n2, int n3) {
        if (this.a != null && n2 < this.a.length) {
            if (n3 == -1) {
                this.a[n2] = null;
                return;
            }
            if (this.a[n2] != null) {
                this.a[n2][n3] = null;
            }
        }
    }

    private int n(int n2) {
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.length; i2 += 2) {
                if (this.e[i2] != n2) continue;
                return this.e[i2 + 1];
            }
        }
        return -1;
    }

    final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        if (this.o >= 0) {
            n2 = this.b[this.o][n2];
        }
        if (G == 3) {
            int n8 = n2;
            this.B[n8] = (byte)(this.B[n8] | 1 << (n5 & 7));
            return;
        }
        int n9 = this.h(n2);
        int n10 = this.b(n2);
        int n11 = n9;
        int n12 = n10;
        if ((n5 & 4) != 0) {
            n7 = n9;
            n9 = n10;
            n10 = n7;
        }
        if (this.A[n2] != 0 && graphics != null) {
            graphics.setColor(this.h[n2]);
            switch (this.A[n2]) {
                case 2: {
                    if ((this.h[n2] & 0xFF000000) == -16777216 || (this.h[n2] & 0xFF000000) == 0) {
                        f.c(graphics, n3, n4, n9, n10);
                        return;
                    }
                    f.d(this.h[n2]);
                    f.d(graphics, n3, n4, n9, n10);
                    return;
                }
                case 1: {
                    f.b(n3, n4, --n9, --n10);
                    return;
                }
                case 3: 
                case 4: {
                    n7 = this.n(n2);
                    if (n7 != -1) {
                        int n13 = this.d[n7 + 0];
                        short s = this.d[n7 + 1];
                        if ((n5 & 1) != 0) {
                            n13 = 90 - n13;
                        }
                        if ((n5 & 2) != 0) {
                            n13 = -n13;
                            s = -s;
                        }
                        if ((n5 & 4) != 0) {
                            n13 -= 90;
                        }
                        if (this.A[n2] == 3) {
                            graphics.drawArc(n3, n4, n9, n10, n13, (int)s);
                            break;
                        }
                        graphics.fillArc(n3, n4, n9, n10, n13, (int)s);
                    }
                    return;
                }
                case 6: 
                case 7: {
                    n7 = this.n(n2);
                    if (n7 == -1) break;
                    short s = this.d[n7 + 0];
                    short s2 = this.d[n7 + 1];
                    short s3 = this.d[n7 + 2];
                    short s4 = this.d[n7 + 3];
                    if (this.A[n2] == 6) {
                        graphics.drawLine(n3, n4, n3 + s, n4 + s2);
                        graphics.drawLine(n3 + s, n4 + s2, n3 + s3, n4 + s4);
                        graphics.drawLine(n3, n4, n3 + s3, n4 + s4);
                        return;
                    }
                    graphics.fillTriangle(n3, n4, n3 + s, n4 + s2, n3 + s3, n4 + s4);
                }
            }
            return;
        }
        if (G == 1) {
            if (n3 < v) {
                v = n3;
            }
            if (n4 < w) {
                w = n4;
            }
            if (n3 + n9 > x) {
                x = n3 + n9;
            }
            if (n4 + n10 > y) {
                y = n4 + n10;
            }
            return;
        }
        if (this.s == this.A && this.C != null && this.C[n2] != (byte)this.B) {
            n7 = g ? 1 : 0;
            g = false;
            this.a(this.s, n2, n2, -1);
            g = n7;
            this.C[n2] = (byte)this.B;
        }
        if (n9 <= 0 || n10 <= 0) {
            return;
        }
        if (f.a(graphics)) {
            n7 = f.a(graphics);
            int n14 = f.b(graphics);
            int n15 = f.c(graphics);
            n6 = f.d(graphics);
            if (n3 + n9 < n7 || n4 + n10 < n14 || n3 >= n7 + n15 || n4 >= n14 + n6) {
                return;
            }
        }
        int[] nArray = null;
        Object var11_15 = null;
        Object var12_19 = null;
        if ((this.p & 0x1000008) != 0) {
            if (this.a != null && this.a[this.s] != null) {
                nArray = this.a[this.s][n2];
            }
            n6 = this.e ? 1 : 0;
            if (nArray == null) {
                nArray = this.a(n2);
                if (h.a()) {
                    z = this.s << 16 | n2;
                }
            }
            if (f.aS && (f.cO & 0xDE0) != 0) {
                if ((nArray = f.a(graphics, nArray, n3, n4, n11, n12, n5, n6 != 0, this.f)) == null) {
                    return;
                }
                n6 = f.aU;
                n9 = f.cP;
                n10 = f.cQ;
                n5 = 0;
                n11 = n9;
                n12 = n10;
            }
            if (this.a(nArray, n3, n4, n9, n10, n5, 0, 0)) {
                f.a(graphics, nArray, 0, n11, n3, n4, n11, n12, n6 != 0, n6 != 0, n5);
            }
        }
    }

    private static void d() {
    }

    private void f(int n2) {
    }

    private void c(int[] nArray, int n2, int n3, int n4, int n5) {
    }

    final Object a(int n2) {
        return this.a(n2);
    }

    private int[] a(int n2) {
        if (this.a(n2) && this.a(this.a(n2), this.m(n2), this.h(n2), this.b(n2))) {
            return b;
        }
        return null;
    }

    private boolean a(byte[] byArray, int n2, int n3, int n4) {
        block17: {
            int[] nArray;
            int n5;
            block22: {
                block21: {
                    block20: {
                        block19: {
                            int n6;
                            int n7;
                            block18: {
                                block16: {
                                    n7 = 0;
                                    n5 = n3 * n4;
                                    if (b == null) {
                                        b = new int[2048];
                                    }
                                    nArray = null;
                                    if (this.a == null) {
                                        return false;
                                    }
                                    nArray = this.a[this.s];
                                    if (nArray == null) {
                                        return false;
                                    }
                                    n6 = 0;
                                    if (this.a != 25840) break block16;
                                    while (n7 < n5) {
                                        int n8 = byArray[n2++] & 0xFF;
                                        n6 = nArray[n8 & this.t];
                                        n8 >>= this.u;
                                        while (n8-- >= 0) {
                                            h.b[n7++] = n6;
                                        }
                                    }
                                    break block17;
                                }
                                if (this.a != 10225) break block18;
                                while (n7 < n5) {
                                    int n9;
                                    if ((n9 = byArray[n2++] & 0xFF) > 127) {
                                        int n10 = byArray[n2++] & 0xFF;
                                        n6 = nArray[n10];
                                        n9 -= 128;
                                        while (n9-- > 0) {
                                            h.b[n7++] = n6;
                                        }
                                        continue;
                                    }
                                    h.b[n7++] = nArray[n9];
                                }
                                break block17;
                            }
                            if (this.a != 22258) break block19;
                            --n2;
                            --n7;
                            --n5;
                            while (n7 < n5) {
                                int n11;
                                if ((n11 = byArray[++n2]) < 0) {
                                    n11 += 128;
                                    do {
                                        h.b[++n7] = nArray[byArray[++n2] & 0xFF];
                                    } while (--n11 > 0);
                                    continue;
                                }
                                n6 = nArray[byArray[++n2] & 0xFF];
                                do {
                                    h.b[++n7] = n6;
                                } while (--n11 > 0);
                            }
                            break block17;
                        }
                        if (this.a != 5632) break block20;
                        n5 += (n5 & 1) == 0 ? 0 : 2;
                        n5 >>= 1;
                        while (--n5 >= 0) {
                            byte by = byArray[n2++];
                            h.b[n7++] = nArray[by >> 4 & 0xF];
                            h.b[n7++] = nArray[by & 0xF];
                        }
                        break block17;
                    }
                    if (this.a != 1024) break block21;
                    n5 += (n5 & 3) == 0 ? 0 : 4;
                    n5 >>= 2;
                    while (--n5 >= 0) {
                        byte by = byArray[n2++];
                        h.b[n7++] = nArray[by >> 6 & 3];
                        h.b[n7++] = nArray[by >> 4 & 3];
                        h.b[n7++] = nArray[by >> 2 & 3];
                        h.b[n7++] = nArray[by & 3];
                    }
                    break block17;
                }
                if (this.a != 512) break block22;
                n5 += (n5 & 7) == 0 ? 0 : 8;
                n5 >>= 3;
                while (--n5 >= 0) {
                    byte by = byArray[n2++];
                    h.b[n7++] = nArray[by >> 7 & 1];
                    h.b[n7++] = nArray[by >> 6 & 1];
                    h.b[n7++] = nArray[by >> 5 & 1];
                    h.b[n7++] = nArray[by >> 4 & 1];
                    h.b[n7++] = nArray[by >> 3 & 1];
                    h.b[n7++] = nArray[by >> 2 & 1];
                    h.b[n7++] = nArray[by >> 1 & 1];
                    h.b[n7++] = nArray[by & 1];
                }
                break block17;
            }
            if (this.a != 22018) break block17;
            while (--n5 >= 0) {
                h.b[n7++] = nArray[byArray[n2++] & 0xFF];
            }
        }
        return true;
    }

    final void a(short[] sArray) {
        int n2;
        this.b = sArray[0];
        this.a = new short[this.b][];
        int n3 = 1;
        for (n2 = 0; n2 < this.b; ++n2) {
            this.a[n2] = new short[2];
            this.a[n2][0] = sArray[n3++];
            this.a[n2][1] = sArray[n3++];
        }
        n2 = n3;
        while (n2 < sArray.length) {
            short s = sArray[n2++];
            int n4 = sArray[n2++];
            short[] sArray2 = new short[n4 * 2 + 2];
            short[] sArray3 = sArray2;
            sArray2[0] = this.a[s][0];
            sArray3[1] = this.a[s][1];
            for (int i2 = 0; i2 < n4; ++i2) {
                sArray3[i2 * 2 + 2] = sArray[n2++];
                sArray3[i2 * 2 + 3] = sArray[n2++];
            }
            this.a[s] = sArray3;
        }
        this.e();
    }

    private int o(int n2) {
        int n3;
        if (this.a == null) {
            return 0;
        }
        int n4 = n2 % this.b;
        if (this.a[n4][0] == n2) {
            return this.a[n4][1];
        }
        int n5 = this.a[n4].length;
        for (n3 = 2; n3 < n5 && this.a[n4][n3] != n2; n3 += 2) {
        }
        if (n3 >= n5) {
            return 1;
        }
        return this.a[n4][n3 + 1];
    }

    private void e() {
        int n2 = 0;
        this.E = -this.e(0, 0);
        n2 = this.e(0, 1);
        this.g = this.E + n2;
        this.a();
        this.f();
    }

    final void a() {
        this.h = this.e(0, 2) - this.e(0, 1);
    }

    private void f() {
        this.D = this.d(this.o(32), 0);
    }

    final short[] a(String string, int n2, boolean bl) {
        if (a == null) {
            a = new short[1000];
        }
        int n3 = string.length();
        int n4 = 0;
        int n5 = 1;
        int n6 = 0;
        boolean bl2 = this.d;
        boolean bl3 = this.c;
        int n7 = this.s;
        boolean bl4 = false;
        int n8 = 0;
        boolean bl5 = this.d;
        boolean bl6 = this.c;
        int n9 = this.s;
        int n10 = 0;
        n10 = n9 & 0xFFF;
        n10 |= bl5 ? 4096 : 0;
        n10 |= bl6 ? 8192 : 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n11;
            int n12 = string.charAt(i2);
            if (n12 == 32 || k && n12 == a) {
                if (n12 == 32) {
                    n4 = (short)(n4 + this.D);
                }
                n6 = i2;
                bl2 = bl5;
                bl4 = true;
                n8 = 0;
                bl3 = bl6;
                n7 = n9;
                if (n4 <= n2 || bl) continue;
                bl4 = false;
                for (n11 = n6; n11 >= 0 && (string.charAt(n11) == ' ' || k && n12 == a); --n11) {
                    if (string.charAt(n11) != ' ') continue;
                    n4 = (short)(n4 - this.D);
                }
                while (n6 < n3 && (string.charAt(n6) == ' ' || k && n12 == a)) {
                    n6 = (short)(n6 + 1);
                }
                short s = (short)(n6 - 1);
                n6 = s;
                i2 = s;
                bl5 = bl2;
                int n13 = n5;
                n5 = (short)(n5 + 1);
                h.a[n13] = (short)(n6 + 1);
                int n14 = n5;
                n5 = (short)(n5 + 1);
                h.a[n14] = (short)(n4 - 0);
                int n15 = n5;
                n5 = (short)(n5 + 1);
                h.a[n15] = (short)n10;
                bl6 = bl3;
                n9 = n7;
                n10 = n7 & 0xFFF;
                n10 |= bl2 ? 4096 : 0;
                n10 |= bl3 ? 8192 : 0;
                n4 = 0;
                continue;
            }
            if (n12 == 92) {
                if ((n11 = string.charAt(++i2)) == 94) {
                    bl5 = !bl5;
                    continue;
                }
                if (n11 == 95) {
                    bl6 = !bl6;
                    continue;
                }
                n12 = n11 & 0xFF;
                if ((n12 -= 48) >= this.q) continue;
                n9 = n12;
                continue;
            }
            if (n12 == 10) {
                int n16 = n5;
                n5 = (short)(n5 + 1);
                h.a[n16] = (short)i2;
                int n17 = n5;
                n5 = (short)(n5 + 1);
                h.a[n17] = n4;
                n4 = 0;
                n8 = 0;
                int n18 = n5;
                n5 = (short)(n5 + 1);
                h.a[n18] = (short)n10;
                n10 = n9 & 0xFFF;
                n10 |= bl5 ? 4096 : 0;
                n10 |= bl6 ? 8192 : 0;
                continue;
            }
            if (n12 < 32) {
                if (n12 == 1) {
                    ++i2;
                    continue;
                }
                if (n12 != 2) continue;
                n12 = string.charAt(++i2);
            } else {
                n12 = this.o(n12);
            }
            if (n12 > this.b()) {
                n12 = 0;
            }
            n11 = this.p(n12) + this.C;
            if (bl5) {
                ++n11;
            }
            n8 = (short)(n8 + n11);
            short s = (short)(n4 + n11);
            n4 = s;
            if (s <= n2 || !bl4 && !bl) continue;
            if (bl) {
                n4 = (short)(n4 - n11);
                n6 = (short)(i2 - 1);
            }
            bl4 = false;
            for (int i3 = n6; i3 >= 0 && (string.charAt(i3) == ' ' || k && n12 == a); --i3) {
                if (string.charAt(i3) != ' ') continue;
                n4 = (short)(n4 - this.D);
            }
            if (bl) {
                bl2 = bl5;
                bl3 = bl6;
                n7 = n9;
                n8 = 0;
            }
            int n19 = n5;
            n5 = (short)(n5 + 1);
            h.a[n19] = (short)(n6 + 1);
            int n20 = n5;
            n5 = (short)(n5 + 1);
            h.a[n20] = (short)(n4 - n8);
            int n21 = n5;
            n5 = (short)(n5 + 1);
            h.a[n21] = (short)n10;
            bl6 = bl3;
            n9 = n7;
            n10 = n7 & 0xFFF;
            n10 |= bl2 ? 4096 : 0;
            n10 |= bl3 ? 8192 : 0;
            n4 = 0;
            i2 = n6;
            bl5 = bl2;
        }
        int n22 = n5;
        n5 = (short)(n5 + 1);
        h.a[n22] = (short)n3;
        int n23 = n5;
        n5 = (short)(n5 + 1);
        h.a[n23] = n4;
        int n24 = n5;
        n5 = (short)(n5 + 1);
        h.a[n24] = (short)n10;
        h.a[0] = (short)(n5 / 3);
        return a;
    }

    final void a(Graphics graphics, String string, short[] sArray, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = sArray[0];
        int n9 = this.g;
        if (n5 == -1) {
            n5 = n8;
        }
        if (n4 + n5 > n8) {
            n5 = n8 - n4;
        }
        int n10 = this.h + n9;
        if ((n6 & 0x20) != 0) {
            n3 -= n10 * (n5 - 1);
        } else if ((n6 & 2) != 0) {
            n3 -= n10 * (n5 - 1) >> 1;
        }
        d = this.s;
        boolean bl = this.d;
        boolean bl2 = this.c;
        if (n7 >= 0) {
            k = n4 > 0 ? sArray[(n4 - 1) * 3 + 1] : 0;
            k += n7;
        }
        int n11 = 0;
        for (int i2 = n4; i2 < n8 && n11 <= n5 - 1; ++i2, ++n11) {
            short s;
            i = i2 > 0 ? sArray[(i2 - 1) * 3 + 1] : 0;
            j = sArray[i2 * 3 + 1];
            if (i < string.length() && string.charAt(i) == '\n') {
                ++i;
            }
            int n12 = n2;
            int n13 = n3 + n11 * n10;
            if ((n6 & 0x2B) != 0) {
                if ((n6 & 8) != 0) {
                    n12 -= sArray[(i2 + 1) * 3 - 1];
                } else if ((n6 & 1) != 0) {
                    n12 -= sArray[(i2 + 1) * 3 - 1] >> 1;
                }
                if ((n6 & 0x20) != 0) {
                    n13 -= this.g;
                } else if ((n6 & 2) != 0) {
                    n13 -= this.g >> 1;
                }
            }
            this.d = ((s = sArray[(i2 + 1) * 3]) & 0x1000) != 0;
            this.c = (s & 0x2000) != 0;
            this.c(s & 0xFFF);
            this.a(graphics, string, n12, n13, 0, false);
        }
        i = -1;
        j = -1;
        k = -1;
        this.s = d;
        this.d = bl;
        this.c = bl2;
    }

    final void a(String string, char[] cArray) {
        int n2;
        if (string == null && cArray == null) {
            return;
        }
        e = 0;
        f = this.g;
        int n3 = 0;
        boolean bl = string != null;
        int n4 = n2 = i >= 0 ? i : 0;
        int n5 = bl ? (j >= 0 ? j : string.length()) : (j >= 0 ? j : cArray.length);
        boolean bl2 = this.d;
        for (int i2 = n2; i2 < n5; ++i2) {
            int n6;
            int n7 = bl ? string.charAt(i2) : cArray[i2];
            if (n7 == 92) {
                if ((bl ? string.charAt(i2) : cArray[++i2]) != '^') continue;
                bl2 = !bl2;
                continue;
            }
            if (n7 > 32) {
                if (k && n7 == a) continue;
                n6 = this.o(n7);
            } else {
                if (n7 == 32) {
                    if (n7 != 32) continue;
                    n3 += this.D;
                    continue;
                }
                if (n7 == 32) {
                    n3 += this.D;
                    continue;
                }
                if (n7 == 10) {
                    if (n3 > e) {
                        e = n3;
                    }
                    n3 = 0;
                    f += this.h + this.g;
                    continue;
                }
                if (n7 == 1) {
                    ++i2;
                    continue;
                }
                if (n7 != 2) continue;
                ++i2;
                n6 = bl ? (int)string.charAt(i2) : cArray[i2];
            }
            n7 = n6;
            n3 += this.p(n7);
            if (!bl2) continue;
            ++n3;
        }
        if (n3 > e) {
            e = n3;
        }
        if (e > 0) {
            e -= this.C;
        }
    }

    final void a(Graphics graphics, String string, int n2, int n3, int n4, boolean bl) {
        this.a(graphics, string, null, n2, n3, n4, bl);
    }

    private void a(Graphics graphics, String string, char[] cArray, int n2, int n3, int n4, boolean bl) {
        int n5;
        int n6;
        if (string == null && cArray == null) {
            return;
        }
        n3 += this.E;
        boolean bl2 = string != null;
        this.a(string, cArray);
        if ((n4 & 0x2B) != 0) {
            if ((n4 & 8) != 0) {
                n2 -= e;
            } else if ((n4 & 1) != 0) {
                n2 -= e >> 1;
            }
            if ((n4 & 0x20) != 0) {
                n3 -= f;
            } else if ((n4 & 2) != 0) {
                n3 -= f >> 1;
            }
        }
        int n7 = n2;
        int n8 = n3;
        if (bl) {
            d = this.s;
        }
        int n9 = n6 = i >= 0 ? i : 0;
        if (bl2) {
            n5 = j >= 0 ? j : string.length();
        } else {
            int n10 = n5 = j >= 0 ? j : cArray.length;
        }
        if (k >= 0 && n5 > k) {
            n5 = k;
        }
        for (int i2 = n6; i2 < n5; ++i2) {
            int n11;
            int n12;
            int n13;
            char c2;
            int n14 = bl2 ? string.charAt(i2) : cArray[i2];
            if (n14 == 92) {
                c2 = bl2 ? string.charAt(i2) : cArray[++i2];
                if (c2 == '_') {
                    this.c = !this.c;
                    continue;
                }
                if (c2 == '^') {
                    this.d = !this.d;
                    continue;
                }
                n14 = c2 & 0xFF;
                this.c(n14 - 48);
                continue;
            }
            if (n14 > 32) {
                if (k && n14 == a) continue;
                n13 = this.o(n14);
            } else {
                if (n14 == 32) {
                    if (this.c) {
                        n12 = this.o(95);
                        n11 = n7 + (this.D - this.p(n12) >> 1);
                        int n15 = n8;
                        int n16 = n11;
                        int n17 = n12;
                        Graphics graphics2 = graphics;
                        h h2 = this;
                        h2.a(graphics2, n17, n16, n15, 0, 0, 0);
                    }
                    n7 += this.D;
                    continue;
                }
                if (n14 == 10) {
                    n7 = n2;
                    n8 += this.h + this.g;
                    continue;
                }
                if (n14 == 1) {
                    c2 = bl2 ? string.charAt(i2) : cArray[++i2];
                    if (c2 < this.q) {
                        this.c(c2);
                    }
                    if (c2 != '\u00ff') continue;
                    this.s = d;
                    continue;
                }
                if (n14 != 2) continue;
                ++i2;
                n13 = bl2 ? (int)string.charAt(i2) : cArray[i2];
            }
            n14 = n13;
            int n18 = n8;
            int n19 = n7;
            int n20 = n14;
            Graphics graphics3 = graphics;
            h h3 = this;
            h3.a(graphics3, n20, n19, n18, 0, 0, 0);
            if (this.c) {
                n12 = this.o(95);
                n11 = n7 + (this.p(n14) - this.p(n12) >> 1);
                int n21 = n8;
                int n22 = n11;
                int n23 = n12;
                Graphics graphics4 = graphics;
                h h4 = this;
                h4.a(graphics4, n23, n22, n21, 0, 0, 0);
            }
            if (this.d) {
                int n24 = n8;
                int n25 = ++n7;
                int n26 = n14;
                Graphics graphics5 = graphics;
                h h5 = this;
                h5.a(graphics5, n26, n25, n24, 0, 0, 0);
            }
            n7 += this.p(n14) + this.C;
        }
        if (bl) {
            this.s = d;
        }
    }

    private static int a(String string, int n2, int n3, char c2, int[] nArray) {
        int n4 = 0;
        nArray[0] = n2 - 1;
        for (int i2 = n2; i2 < n3; ++i2) {
            if (string.charAt(i2) != c2) continue;
            nArray[++n4] = i2;
        }
        nArray[++n4] = n3;
        return n4;
    }

    final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        this.a(graphics, string, n2, n3, n4, 0, string.length());
    }

    private void a(Graphics graphics, String string, int n2, int n3, int n4, int n5, int n6) {
        int n7 = 2;
        for (int i2 = n5; i2 < n6; ++i2) {
            if (string.charAt(i2) != '\n') continue;
            ++n7;
        }
        int[] nArray = new int[n7];
        n7 = h.a(string, n5, n6, '\n', nArray);
        int n8 = this.h + this.g;
        if ((n4 & 0x20) != 0) {
            n3 -= n8 * (n7 - 1);
        } else if ((n4 & 2) != 0) {
            n3 -= n8 * (n7 - 1) >> 1;
        }
        for (int i3 = 0; i3 < n7; ++i3) {
            i = nArray[i3] + 1;
            j = nArray[i3 + 1];
            this.a(graphics, string, n2, n3 + i3 * n8, n4, false);
        }
        i = -1;
        j = -1;
    }

    final int a(char c2) {
        if (c2 == ' ') {
            return this.D;
        }
        int n2 = this.o(c2);
        return this.d(n2, 0);
    }

    private final int p(int n2) {
        return this.d(n2, 0);
    }

    final void c(int n2) {
        if (n2 < this.q && n2 >= 0) {
            this.s = n2;
            return;
        }
    }

    final void a(int n2, int n3) {
        this.a(n2, n3, this.e, this.f);
    }

    private void a(int n2, int n3, boolean bl, boolean bl2) {
        int n4 = this.a[n2].length;
        if (bl2) {
            for (int i2 = n4 - 1; i2 >= 0; --i2) {
                int n5 = this.a[n2][i2] >> 24 & 0xFF;
                n5 = n5 * n3 >> 8;
                n5 = (n5 & 0xFF) << 24;
                this.a[n2][i2] = n5 | this.a[n2][i2] & 0xFFFFFF;
            }
            return;
        }
        if (bl) {
            n3 = (n3 & 0xFF) << 24;
            for (int i3 = n4 - 1; i3 >= 0; --i3) {
                if ((this.a[n2][i3] & 0xFFFFFF) == 0xFF00FF || this.a[n2][i3] >> 24 == 0) continue;
                this.a[n2][i3] = n3 | this.a[n2][i3] & 0xFFFFFF;
            }
            return;
        }
        n3 = (n3 & 0xFF) << 24;
        for (int i4 = n4 - 1; i4 >= 0; --i4) {
            this.a[n2][i4] = n3 | this.a[n2][i4] & 0xFFFFFF;
        }
    }

    private void d(int n2, int n3) {
        this.e = true;
        this.f = true;
        for (int i2 = 0; i2 < this.a[n2].length; ++i2) {
            if ((this.a[n2][i2] & 0xFFFFFF) == 0xFF00FF || this.a[n2][i2] >> 24 == 0) continue;
            int[] nArray = this.a[n2];
            int n4 = i2;
            nArray[n4] = nArray[n4] & 0xFFFFFF;
            int[] nArray2 = this.a[n2];
            int n5 = i2;
            nArray2[n5] = nArray2[n5] | (this.a[n3][i2] & 0xFF0000) << 8;
        }
    }

    final void d(int n2) {
        this.d(n2, this.q - 1);
    }

    private boolean a(Object object, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        return object != null;
    }

    final void b() {
        if (this.B == null) {
            this.B = new byte[this.n];
            return;
        }
        int n2 = this.n - 1;
        while (--n2 >= 0) {
            this.B[n2] = 0;
        }
    }

    final void b(int n2, int n3) {
        G = 3;
        int n4 = this.b() - 1;
        n2 = 0 > n2 ? 0 : n2;
        n3 = n3 >= 0 && n3 < n4 ? n3 : n4;
        int n5 = n2;
        while (n5 <= n3) {
            int n6 = n5++;
            h h2 = this;
            h2.a(null, n6, 0, 0, 0, 0, 0);
        }
        G = 0;
    }

    final void c() {
        this.B = null;
    }

    static final int[] a(int[] nArray, int n2, int n3, int n4) {
        if ((n4 & 7) == 0) {
            return nArray;
        }
        int[] nArray2 = h.a(nArray, n2, n3);
        int n5 = 0;
        int n6 = 0;
        switch (n4 & 7) {
            case 1: {
                n5 = n2 * n3;
                n6 = n2 * (n3 - 1);
                int n7 = n3;
                while (--n7 >= 0) {
                    int n8 = n2;
                    while (--n8 >= 0) {
                        nArray2[--n5] = nArray[n6++];
                    }
                    n6 -= n2 << 1;
                }
                break;
            }
            case 2: {
                n5 = (n3 - 1) * n2;
                int n9 = n3;
                while (--n9 >= 0) {
                    System.arraycopy(nArray, n6, nArray2, n5, n2);
                    n5 -= n2;
                    n6 += n2;
                }
                break;
            }
            case 3: {
                n6 = n2 * n3 - 1;
                while (n6 >= 0) {
                    nArray2[n5++] = nArray[n6--];
                }
                break;
            }
            case 4: {
                n5 = n2 * n3;
                int n10 = n3;
                while (--n10 >= 0) {
                    n6 = n10;
                    int n11 = n2;
                    while (--n11 >= 0) {
                        nArray2[--n5] = nArray[n6];
                        n6 += n3;
                    }
                }
                break;
            }
            case 5: {
                n5 = n2 * n3;
                int n12 = n3;
                while (--n12 >= 0) {
                    n6 = n3 - 1 - n12;
                    int n13 = n2;
                    while (--n13 >= 0) {
                        nArray2[--n5] = nArray[n6];
                        n6 += n3;
                    }
                }
                break;
            }
            case 6: {
                n5 = n2 * n3;
                int n14 = n5 - 1;
                int n15 = n3;
                while (--n15 >= 0) {
                    n6 = n14--;
                    int n16 = n2;
                    while (--n16 >= 0) {
                        nArray2[--n5] = nArray[n6];
                        n6 -= n3;
                    }
                }
                break;
            }
            case 7: {
                n5 = n2 * n3;
                int n17 = n5 - n3;
                int n18 = n3;
                while (--n18 >= 0) {
                    n6 = n17++;
                    int n19 = n2;
                    while (--n19 >= 0) {
                        nArray2[--n5] = nArray[n6];
                        n6 -= n3;
                    }
                }
                break;
            }
        }
        return nArray2;
    }

    static final int[] a(int[] nArray, int n2, int n3) {
        int[] nArray2 = null;
        nArray2 = h.a(null);
        if (nArray2 == nArray) {
            nArray2 = new int[n2 * n3];
        }
        return nArray2;
    }

    h() {
    }

    static {
        byte[] byArray = new byte[]{73, 69, 78, 68};
        byte[] byArray2 = new byte[]{8, 6, 0, 0, 0};
        f = new byte[]{8, 3, 0, 0, 0};
        g = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        h = new byte[]{120, -100, 1};
        a = new int[256];
        h.d();
        a = false;
        b = false;
        a = 0;
        b = 0;
        i = false;
        j = null;
        i = -1;
        j = -1;
        k = -1;
        l = -1;
        m = -1;
        G = 0;
        d = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
        e = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
        f = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
        g = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
        i = new int[4];
        g = true;
        h = false;
    }
}

