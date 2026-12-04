/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class f
extends Canvas
implements l,
Runnable {
    public static int a;
    public static int b;
    public static int c;
    public static boolean a;
    public static boolean b;
    public static int d;
    public static int e;
    public static boolean c;
    public static boolean d;
    public static final int[][] a;
    public static int[] a;
    public static final int[][] b;
    public static final int[] b;
    public static final int[][] c;
    public static final int[][] d;
    public static final int[] c;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static boolean e;
    public static boolean f;
    public static byte[] a;
    public static byte[] b;
    static boolean g;
    public static int j;
    public static int k;
    public static boolean h;
    public static int[] d;
    public static int[] e;
    public static int[] f;
    public static int[] g;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static h a;
    public static h b;
    public static boolean i;
    public static int[] h;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;
    static boolean j;
    static int A;
    static int B;
    public static final int[] i;
    public static final int[] j;
    public static final int[] k;
    public static final int[] l;
    public static final int[] m;
    public static final int[] n;
    public static final int[] o;
    public static final int[] p;
    public static final int[] q;
    public static final int[] r;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static int C;
    public static int D;
    public static String a;
    public static int E;
    public static boolean o;
    public static int F;
    public static byte[] c;
    static boolean p;
    static boolean q;
    public static int G;
    public static boolean r;
    public static boolean s;
    public static g[] a;
    public static int H;
    public static boolean t;
    public static int I;
    public static int J;
    public static int K;
    public static int L;
    public static int M;
    public static int N;
    public static int O;
    public static boolean u;
    public static int P;
    public static int Q;
    public static boolean v;
    public static int R;
    public static boolean w;
    static boolean x;
    static int S;
    static short[] a;
    static byte[] d;
    static int T;
    static short[] b;
    static byte[] e;
    static boolean[] a;
    static int[] s;
    static int[] t;
    static byte[] f;
    static int[] u;
    static int[] v;
    static int[] w;
    static int[] x;
    static int[] y;
    static d[] a;
    static d[] b;
    static int U;
    static int V;
    static boolean y;
    static int W;
    public static int X;
    public static d a;
    public static d b;
    public static int Y;
    public static String b;
    public static int Z;
    public static int aa;
    public static int ab;
    public static int ac;
    public static int ad;
    public static int ae;
    public static int af;
    public static boolean z;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static int[][] e;
    public static byte[] g;
    public static byte[] h;
    public static final int[] z;
    public static final int[] A;
    public static int ak;
    public static int al;
    public static boolean A;
    public static boolean B;
    public static boolean C;
    public static boolean D;
    public static boolean E;
    public static boolean F;
    static byte[] i;
    static int[] B;
    static int[] C;
    static int[] D;
    static byte[] j;
    static long[] a;
    static int am;
    static int an;
    static int ao;
    static int ap;
    static int aq;
    static int ar;
    static int[] E;
    static boolean G;
    static d[] c;
    static d[] d;
    static int as;
    static m[] a;
    static int[] F;
    static d c;
    static d[] e;
    static int at;
    static int au;
    static d d;
    static int av;
    static int aw;
    static int ax;
    static int[][] f;
    static d e;
    static int[][] g;
    static int ay;
    static int az;
    static int aA;
    static int aB;
    public static int aC;
    public static int aD;
    public static int aE;
    public static int aF;
    public static int aG;
    public static int aH;
    public static int aI;
    public static int aJ;
    public static int aK;
    public static int aL;
    public static int aM;
    public static int aN;
    public static int aO;
    public static int aP;
    public static boolean H;
    public static String c;
    public static short[] c;
    public static d f;
    public static boolean I;
    public static boolean J;
    public static String d;
    public static int aQ;
    public static int aR;
    public static int aS;
    public static int aT;
    public static int aU;
    public static int aV;
    public static int aW;
    public static int aX;
    public static int aY;
    public static int aZ;
    public static int ba;
    public static int bb;
    public static int bc;
    public static int bd;
    public static int be;
    public static boolean K;
    public static boolean L;
    public static boolean M;
    public static boolean N;
    public static int[] G;
    public static int[] H;
    public static String e;
    public static String f;
    public static m a;
    public static int bf;
    public static int bg;
    public static int bh;
    public static int bi;
    public static int bj;
    public static int[] I;
    public static boolean O;
    public static boolean P;
    public static int bk;
    public static int bl;
    static boolean Q;
    public static int bm;
    public static int bn;
    public static Image a;
    public static Graphics a;
    public static int bo;
    public static int bp;
    public static int bq;
    public static boolean R;
    public static boolean S;
    public static int br;
    public static boolean T;
    public static int bs;
    public static boolean U;
    public static boolean V;
    public static boolean W;
    public static int bt;
    public static boolean X;
    public static String g;
    public static boolean Y;
    public static int[] J;
    public static boolean Z;
    public static boolean aa;
    public static boolean ab;
    public static boolean ac;
    public static boolean ad;
    public static int bu;
    public static boolean ae;
    public static int bv;
    public static int bw;
    public static int bx;
    public static int by;
    public static String h;
    public static int bz;
    public static int[] K;
    public static boolean af;
    public static Image[] a;
    public static h[] a;
    public static boolean ag;
    public static boolean ah;
    public static int bA;
    public static int bB;
    public static String i;
    public static int bC;
    public static long a;
    public static int[][] h;
    public static int[] L;
    public static int[][] i;
    public static boolean ai;
    public static int bD;
    public static int[] M;
    public static int bE;
    public static int bF;
    public static int bG;
    public static boolean aj;
    public static int bH;
    public static boolean ak;
    public static boolean al;
    public static h c;
    public static boolean am;
    public static boolean an;
    public static int bI;
    public static int bJ;
    public static boolean ao;
    public static int bK;
    public static boolean ap;
    public static int bL;
    public static int bM;
    public static int bN;
    public static int bO;
    public static int bP;
    public static int bQ;
    public static int bR;
    public static boolean aq;
    public static int bS;
    public static boolean ar;
    public static int bT;
    public static int bU;
    public static int bV;
    public static int bW;
    public static int bX;
    public static boolean as;
    public static boolean at;
    public static boolean au;
    public static int bY;
    public static int bZ;
    public static int ca;
    public static int cb;
    public static int cc;
    public static int[] N;
    public static boolean av;
    public static int cd;
    public static int ce;
    public static int cf;
    public static int cg;
    public static int ch;
    public static int ci;
    public static boolean aw;
    public static boolean ax;
    public static boolean ay;
    public static boolean az;
    public static int[] O;
    public static boolean aA;
    public static boolean aB;
    public static int cj;
    public static int ck;
    public static int cl;
    public static int cm;
    public static boolean aC;
    public static int cn;
    public static boolean aD;
    public static boolean aE;
    public static boolean aF;
    public static boolean aG;
    public static boolean aH;
    public static int co;
    public static int cp;
    public static int cq;
    public static int cr;
    public static int cs;
    public static int ct;
    public static boolean aI;
    public static boolean aJ;
    public static boolean aK;
    public static boolean aL;
    public static boolean aM;
    public static int[] P;
    public static boolean aN;
    public static int[] Q;
    public static short[] d;
    public static short a;
    static int cu;
    public static final String[] a;
    public static final int[] R;
    public static final String[] b;
    public static final int[] S;
    public static final String[] c;
    public static final String[] d;
    public static final int[] T;
    public static final int[] U;
    public static Graphics b;
    private static Graphics d;
    static boolean aO;
    static int cv;
    static long b;
    static boolean aP;
    static int cw;
    static int cx;
    static Display a;
    private static boolean aV;
    static MIDlet a;
    private static int cY;
    private long c;
    static int cy;
    private static Image c;
    private static Graphics e;
    static boolean aQ;
    static int cz;
    private static long d;
    static int cA;
    static int cB;
    static f a;
    static int cC;
    static int cD;
    static int cE;
    static int cF;
    static int cG;
    static int cH;
    static int cI;
    static int cJ;
    private static Hashtable a;
    private static Hashtable b;
    static final int cK;
    static Random a;
    static final int cL;
    static final int cM;
    private static String k;
    private static InputStream a;
    private static int cZ;
    private static byte[] k;
    private static int da;
    private static int db;
    private static short b;
    private static int[] W;
    private static short c;
    private static short[] e;
    private static int dc;
    static int cN;
    private static boolean aW;
    private static byte[] l;
    static byte[][] a;
    private static int dd;
    static String j;
    private static int[] X;
    private static byte[][] b;
    static int[] V;
    private static int[][] k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;
    private static String u;
    private static String v;
    private static String w;
    private static String x;
    private static String y;
    private static String z;
    private static RecordStore a;
    private static int de;
    private static int[] Y;
    static final boolean aR;
    static final boolean aS;
    static boolean aT;
    static int cO;
    static int[][] j;
    static boolean aU;
    static int cP;
    static int cQ;
    static Image b;
    static Graphics c;
    static int cR;
    static int cS;

    private static void e() {
        b = 1;
        a = -1;
        c = -1;
        a = false;
        b = true;
        d = 0;
        e = 0;
    }

    public static void a(int n2) {
        c = n2;
        a = true;
    }

    private static void e(int n2) {
        try {
            switch (b) {
                case 1: {
                    f.F(n2);
                    break;
                }
                case 2: {
                    f.G(n2);
                    break;
                }
                case 4: {
                    f.H(n2);
                    break;
                }
                case 15: {
                    f.P(n2);
                    break;
                }
                case 6: {
                    f.I(n2);
                    break;
                }
                case 7: {
                    f.J(n2);
                    break;
                }
                case 8: {
                    f.K(n2);
                    break;
                }
                case 12: {
                    f.N(n2);
                    break;
                }
                case 9: {
                    f.L(n2);
                    break;
                }
                case 11: {
                    f.M(n2);
                    break;
                }
                case 16: {
                    f.O(n2);
                    break;
                }
                case 21: {
                    f.Q(n2);
                    break;
                }
                case 22: {
                    f.R(n2);
                    break;
                }
                case 23: {
                    f.S(n2);
                    break;
                }
                case 24: {
                    f.T(n2);
                    break;
                }
                case 3: {
                    f.U(n2);
                    break;
                }
                case 13: {
                    f.V(n2);
                    break;
                }
                case 14: {
                    f.W(n2);
                    break;
                }
                case 25: {
                    f.X(n2);
                }
                default: {
                    return;
                }
            }
        }
        catch (Exception exception) {
            g = g + " " + exception;
            exception.printStackTrace();
        }
    }

    private void f() throws Exception {
        if (a) {
            f.e(3);
            a = false;
            b = true;
            a = b;
            b = c;
            c = -1;
        }
        if (b) {
            b = false;
            d = 0;
            f.e(0);
            e = 0;
        }
        if (k) {
            f.r();
            if (!k) {
                f.aL();
                f.e(1);
            }
        } else {
            f.x();
            f.e(1);
        }
        ++d;
        e += cz;
    }

    private void g() throws Exception {
        if (k) {
            if (ax || aP) {
                f.e(2);
                f.s();
                f.t();
                ax = false;
                return;
            }
        } else {
            f.e(2);
            if (bt <= 0 && !p) {
                f.p();
            }
        }
    }

    private static void h() {
        f = false;
        e = true;
        h = 0;
        f.n(1);
        switch (f) {
            case 0: {
                i = 16;
                return;
            }
            case 1: 
            case 4: {
                i = 107;
                return;
            }
            case 2: {
                i = 13;
            }
        }
    }

    private static boolean a() {
        if (e && f) {
            if (g != -1) {
                f.a(g);
            }
            e = false;
            g = -1;
            return true;
        }
        return false;
    }

    private static void i() {
        block183: {
            g = "" + h;
            try {
                block184: {
                    if (f == 0) {
                        switch (h) {
                            case 0: {
                                if (g) {
                                    f.a("/6");
                                    f.a[16] = f.a(32, 31, false, false);
                                    f.a[21] = f.a(44, 1, true, true);
                                    f.d();
                                    a = new g[35];
                                    f.a[5] = new g(a[9], cw >> 1, cx >> 1);
                                    f.a[24] = new g(a[9], 147, 156);
                                    f.E();
                                    g = false;
                                }
                                String string = "/" + f.c(bs);
                                f.a(string, 0);
                                f.b(string, 1);
                                f.b(string, 2);
                                f.b(string, 3);
                                break;
                            }
                            case 1: {
                                f.d();
                                f.a("/2");
                                break;
                            }
                            case 2: {
                                f.a[1] = f.a(1, 31, true, true);
                                break;
                            }
                            case 3: {
                                f.a[2] = a[1];
                                f.a[3] = a[2];
                                break;
                            }
                            case 4: {
                                short[] sArray = (short[])f.a(0);
                                a[1].a(sArray);
                                a[2].a(sArray);
                                a[3].a(sArray);
                                break;
                            }
                            case 5: {
                                f.d();
                                break;
                            }
                            case 6: {
                                f.a("/3");
                                byte[] byArray = f.a(0);
                                f.a[0] = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
                                f.d();
                                break;
                            }
                            case 7: {
                                f.d();
                                f.a("/CHARACTERS");
                                a = f.a(3, 1, false, false);
                                break;
                            }
                            case 8: {
                                b = f.a(2, 1, false, false);
                                break;
                            }
                            case 9: {
                                break;
                            }
                            case 10: {
                                break;
                            }
                            case 11: {
                                f.d();
                                f.a(a[3]);
                                a.a(0, f.a(0));
                                a.a(12, f.a(12));
                                a.a(13, f.a(13));
                                a.a(14, f.a(14));
                                f.a.o = 12;
                                break;
                            }
                            case 12: {
                                f.d();
                                f.a(a[2]);
                                b.a(0, f.a(0));
                                b.a(11, f.a(11));
                                b.a(12, f.a(12));
                                b.a(13, f.a(13));
                                f.b.o = 11;
                                break;
                            }
                            case 15: {
                                f.d();
                                f.a("/3");
                                byte[] byArray = f.a(1);
                                f.a[2] = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
                                b.a(GloftHUHS.a, a, cw, cx);
                                break;
                            }
                            case 13: {
                                f.d();
                                f.a("/6");
                                f.a[17] = f.a(33, 1, true, true);
                                f.a[7] = new g(a[9], cw >> 1, cx >> 1);
                                f.a[8] = new g(a[9], cw >> 1, cx >> 1);
                                f.a[6] = new g(a[9], cw >> 1, cx >> 1);
                                f.a[0] = new g(a[9], cw >> 1, cx >> 1);
                                f.a[11] = new g(a[16], cw >> 1, cx >> 1);
                                f.a[13] = new g(a, 0, 0);
                                f.a[12] = new g(b, 0, 0);
                                f.a[14] = new g(a[9], 0, 0);
                                f.a[16] = new g(a[9], 0, 0);
                                f.a[4] = new g(a[9], cw >> 1, (cx >> 1) + -15);
                                f.a[9] = new g(a[9], 0, 0);
                                f.a[23] = new g(a[9], 0, 0);
                                a[9].a(38, -1);
                                aI = f.a[2].g;
                                aJ = f.a[2].h;
                                break;
                            }
                            case 14: {
                                c = new short[1000];
                                f.j();
                                f.a("/40");
                                f.n();
                                f.g(f.a(0));
                                f.d();
                                break;
                            }
                        }
                        break block183;
                    }
                    if (f == 1) {
                        switch (h) {
                            case 0: {
                                a = null;
                                f.a[13] = null;
                                f.a[2] = null;
                                j = false;
                                f.a[16] = null;
                                f.a[11] = null;
                                h = null;
                                b = null;
                                f.a[12] = null;
                                H = 0;
                                bO = 0;
                                d.a();
                                f.n();
                                f.U();
                                f.a[0] = null;
                                f.d();
                                f.a("/6");
                                break;
                            }
                            case 1: {
                                au = -1;
                                if (!V) {
                                    ck = -1;
                                }
                                if (ai && i[bD][10] != -1) {
                                    ck = i[bD][10];
                                }
                                f.k();
                                break;
                            }
                            case 2: {
                                f.a(f.a(1));
                                break;
                            }
                            case 3: {
                                f.d();
                                f.l();
                                if (cj == 16 && (ck == 5 || ck == 3)) {
                                    d.a[f.d.L][f.P] = true;
                                    d.b[f.d.N][f.Q] = true;
                                }
                                for (int i2 = 0; i2 < E.length; i2 += 8) {
                                    if (d.g == 0) {
                                        f.b(E[i2 + 0], E[i2 + 1], E[i2 + 2], E[i2 + 3], true);
                                        continue;
                                    }
                                    if (d.g != 1) continue;
                                    f.b(E[i2 + 4], E[i2 + 5], E[i2 + 6], E[i2 + 7], true);
                                }
                                E = null;
                                d.r();
                                d.l();
                                f.a(false, aD);
                                d.u();
                                N = null;
                                f.u();
                                f.av();
                                int[] nArray = new int[10];
                                int[] nArray2 = nArray;
                                nArray[0] = 18;
                                nArray2[1] = -100;
                                nArray2[4] = 0;
                                nArray2[5] = -1;
                                nArray2[6] = 0;
                                nArray2[7] = 0;
                                e = d.a(2, nArray2);
                                aK = false;
                                ae = false;
                                ap = false;
                                aN = false;
                                ar = false;
                                if (V) {
                                    f.E();
                                    if (!aG) {
                                        int n2 = d.e;
                                        f.d.R = n2 << 8;
                                        int n3 = d.f;
                                        f.d.Q = n3 << 8;
                                        if (!aH) {
                                            f.D();
                                        } else if (cj == 11 && cg >= 7) {
                                            f.d.e[1] = P;
                                            f.d.e[4] = Q;
                                        }
                                    }
                                    f.S();
                                }
                                if (ai && i != null) {
                                    int n4 = i[bD][0];
                                    f.d.R = n4 << 8;
                                    int n5 = i[bD][1];
                                    f.d.Q = n5 << 8;
                                    cg = i[bD][2];
                                }
                                d d2 = d.a[1];
                                while (d2 != null) {
                                    if (d2.G == 15) {
                                        int n6;
                                        d2.e[1] = d.b(d2.L, d2.e[1]);
                                        d2.e[4] = d.a(d2.N, d2.e[4]);
                                        if (d2.L > -1) {
                                            d.a[d2.L][d2.e[1]] = true;
                                        }
                                        if (d2.N > -1 && d2.N < 14) {
                                            d.b[d2.N][d2.e[4]] = true;
                                        }
                                        int n7 = 0;
                                        int n8 = 5;
                                        if (d.g == 0) {
                                            n7 += 5;
                                            n8 += 5;
                                        }
                                        for (n6 = n7; n6 < n8; ++n6) {
                                            int n9 = d.d[n6][0];
                                            int n10 = d.d[n6][1];
                                            n9 = d.b(d2.L, n9);
                                            n10 = d.b(d2.L, n10);
                                            if (!d.a[d2.L][n9]) continue;
                                            d.a[d2.L][n10] = true;
                                        }
                                        if (d.c(5)) {
                                            if (d.g == 0) {
                                                n6 = d.b(2, 26);
                                                d.a[2][n6] = true;
                                            } else {
                                                n6 = d.b(2, 25);
                                                d.a[2][n6] = true;
                                            }
                                        }
                                    } else if (d2.G == 4) {
                                        d2.e[1] = d.b(d2.L, d2.e[1]);
                                        d2.e[4] = d.a(d2.N, d2.e[4]);
                                        if (d2.L > -1) {
                                            d.a[d2.L][d2.e[1]] = true;
                                        }
                                        if (d2.N > -1 && d2.N < 14) {
                                            d.b[d2.N][d2.e[4]] = true;
                                        }
                                    }
                                    d2 = d2.b;
                                }
                                break block183;
                            }
                            case 4: {
                                f.m();
                                break;
                            }
                            case 5: {
                                f.d();
                                f.a("/6");
                                d.a(h - 5);
                                break;
                            }
                            case 26: {
                                f.d();
                                f.a("/CHARACTERS");
                                d.b(h - 26);
                                break;
                            }
                            case 33: {
                                break;
                            }
                            case 47: {
                                f.d();
                                f.a("/7");
                                d.a(h - 47);
                                break;
                            }
                            case 68: {
                                d.a(h - 68, false, false);
                                break;
                            }
                            case 75: {
                                break;
                            }
                            case 97: {
                                f.d();
                                f.a("/TILESETS");
                                int n11 = 0;
                                if (ck == 9 && cg >= 11) {
                                    n11 = 3;
                                } else if (ck == 5 || ck == 9) {
                                    n11 = cm;
                                } else if (ck == 3 && cj == 16) {
                                    n11 = 1;
                                }
                                c = f.a(S[ck], 1 << n11, true, false);
                                c.c(n11);
                                break;
                            }
                            case 98: {
                                f.d();
                                f.a(c[ck]);
                                g.a(cw, cx - 30, 12, 12);
                                g.a(0, f.a(0), f.a(1), f.a(2), c, true, 16, 0, 0);
                                f.d();
                                f.a(d[ck]);
                                f.b(f.a(1));
                                f.d();
                                f.aj();
                                int[] nArray = new int[5];
                                int[] nArray3 = nArray;
                                nArray[0] = 13;
                                nArray3[1] = -199;
                                nArray3[2] = 802;
                                nArray3[3] = 274;
                                d d3 = d.a(nArray3);
                                d.a(nArray3).P = 0;
                                f.d(d3);
                                f.ay();
                                nArray3[0] = 10;
                                nArray3[1] = -100;
                                nArray3[2] = 0;
                                nArray3[3] = 0;
                                nArray3[4] = 0;
                                d.a(nArray3);
                                break;
                            }
                            case 99: {
                                f.d();
                                f.a("/DIA");
                                int[] nArray = new int[as];
                                for (int i3 = 0; i3 < as; ++i3) {
                                    if (F[i3] == 16 && bB != 10 && bB != 5 || F[i3] == 13 && bB != 9 && bB != 4 || F[i3] == 17 && x || F[i3] == 20 && !x) continue;
                                    a[i3].a(F[i3]);
                                    a[i3].b(0);
                                    nArray[i3] = aU / 512;
                                }
                                String string = "/" + f.c(bs);
                                for (int i4 = 0; i4 < as; ++i4) {
                                    if (f.k(nArray[i4])) continue;
                                    f.b(string, nArray[i4]);
                                }
                                break block183;
                            }
                            case 100: {
                                S = false;
                                aL = false;
                                aM = true;
                                break;
                            }
                            case 101: {
                                bz = f.a(0, 20);
                                M = new int[10];
                                f.aq();
                                H = new int[5];
                                f.a[2] = new g(a[9], 0, 0);
                                f.a[3] = new g(a[9], 0, 0);
                                f.a[10] = new g(a[9], cw >> 1, (cx >> 1) + -10);
                                f.a[20] = new g(a[9], cw >> 1, 175);
                                f.a[21] = new g(a[9], 0, 0);
                                f.a[22] = new g(a[9], 0, 0);
                                a[22].a();
                                if (d.g == 0) {
                                    a[10].a(57, -1);
                                    break;
                                }
                                if (d.g == 1) {
                                    a[10].a(53, -1);
                                    break;
                                }
                                break block183;
                            }
                            case 102: {
                                ad = false;
                                au = false;
                                Z = false;
                                al = false;
                                aE = false;
                                X = false;
                                aF = false;
                                bL = 0;
                                aG = 0;
                                ar = 0;
                                d.h = false;
                                break;
                            }
                            case 103: {
                                d.i();
                                break;
                            }
                            case 104: {
                                ch = 0;
                                bN = -1;
                                break;
                            }
                            case 105: {
                                d d4 = d.a[1];
                                while (d4 != null) {
                                    if (d4.G == 26 && f.a(d4.e[0], d4.e[1])) {
                                        if (h[d4.e[0]][8] == 1) {
                                            d4.e[7] = 1;
                                            d4.M = d4.e[3];
                                            d4.a.a(d4.M, 1);
                                        } else {
                                            d4.G = -1;
                                        }
                                    }
                                    d4 = d4.b;
                                }
                                break block183;
                            }
                            case 106: {
                                f.o();
                                V = false;
                                f.az();
                                h = null;
                                f.af();
                                c.j();
                                bt = 4;
                                f.n(0);
                                if (!aD) {
                                    U = true;
                                    f.B();
                                    break;
                                }
                                break block183;
                            }
                            default: {
                                if (h > 5 && h < 26) {
                                    d.a(h - 5);
                                } else if (h > 26 && h < 33) {
                                    d.b(h - 26);
                                } else if (h <= 33 || h >= 47) {
                                    if (h > 47 && h < 68) {
                                        d.a(h - 47);
                                    } else if (h > 68 && h < 75) {
                                        d.a(h - 68, false, false);
                                    }
                                }
                                d.e();
                                break;
                            }
                        }
                        break block183;
                    }
                    if (f != 2) break block184;
                    switch (h) {
                        case 0: {
                            d = null;
                            f = null;
                            H = null;
                            M = null;
                            f = null;
                            d.a = null;
                            d.b = null;
                            ap = 0;
                            aF = -1;
                            d.h();
                            f.au();
                            block94: for (int i5 = 0; i5 < 35; ++i5) {
                                switch (i5) {
                                    case 0: 
                                    case 4: 
                                    case 5: 
                                    case 6: 
                                    case 7: 
                                    case 8: 
                                    case 9: 
                                    case 11: 
                                    case 14: 
                                    case 16: 
                                    case 17: 
                                    case 23: 
                                    case 24: 
                                    case 25: 
                                    case 26: 
                                    case 27: {
                                        continue block94;
                                    }
                                    default: {
                                        f.a[i5] = null;
                                    }
                                }
                            }
                            break block183;
                        }
                        case 1: {
                            d.c();
                            f.a[6] = null;
                            break block183;
                        }
                        case 2: {
                            for (int i6 = 0; i6 < T[ck]; ++i6) {
                                g.d(i6);
                            }
                            break block183;
                        }
                        case 3: {
                            int n12;
                            for (n12 = 0; n12 < a.length; ++n12) {
                                f.a[n12] = null;
                            }
                            a = null;
                            F = null;
                            for (n12 = 4; n12 < 40; ++n12) {
                                if (!f.k(n12)) continue;
                                f.aa(n12);
                            }
                            if (a[2] == null) {
                                f.a("/3");
                                byte[] byArray = f.a(1);
                                f.a[2] = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
                                f.d();
                            }
                            x = false;
                            break block183;
                        }
                        case 4: {
                            f.d();
                            f.a("/CHARACTERS");
                            a = f.a(3, 1, false, false);
                            break block183;
                        }
                        case 5: {
                            b = f.a(2, 1, false, false);
                            break block183;
                        }
                        case 6: {
                            break block183;
                        }
                        case 7: {
                            break block183;
                        }
                        case 8: {
                            f.d();
                            f.a(a[3]);
                            a.a(0, f.a(0));
                            a.a(12, f.a(12));
                            a.a(13, f.a(13));
                            a.a(14, f.a(14));
                            f.a.o = 12;
                            break block183;
                        }
                        case 9: {
                            f.d();
                            f.a(a[2]);
                            b.a(0, f.a(0));
                            b.a(11, f.a(11));
                            b.a(12, f.a(12));
                            b.a(13, f.a(13));
                            f.b.o = 11;
                            break block183;
                        }
                        case 12: {
                            f.a[13] = new g(a, 0, 0);
                            f.a[12] = new g(b, 0, 0);
                            X = 0;
                            if (d.g == 0) {
                                f.a[15] = a[13];
                            } else if (d.g == 1) {
                                f.a[15] = a[12];
                            }
                            j = true;
                            f.a("/6");
                            f.a[16] = f.a(32, 31, true, true);
                            f.a[11] = new g(a[16], cw >> 1, cx >> 1);
                            f.d();
                        }
                    }
                    break block183;
                }
                if (f == 3) {
                    switch (h) {
                        case 0: {
                            f.d();
                            ap = false;
                            break;
                        }
                        case 1: {
                            au = -1;
                            f.k();
                            break;
                        }
                        case 2: {
                            f.a(f.a(1));
                            break;
                        }
                        case 3: {
                            f.l();
                            for (int i7 = 0; i7 < E.length; i7 += 8) {
                                if (d.g == 0) {
                                    f.b(E[i7 + 0], E[i7 + 1], E[i7 + 2], E[i7 + 3], true);
                                    continue;
                                }
                                if (d.g != 1) continue;
                                f.b(E[i7 + 4], E[i7 + 5], E[i7 + 6], E[i7 + 7], true);
                            }
                            E = null;
                            if (!aG) {
                                f.d.e[1] = P;
                                f.d.e[4] = Q;
                            }
                            d d5 = d.a[1];
                            while (d5 != null) {
                                if (d5.G == 15) {
                                    int n13;
                                    d5.e[1] = d.b(d5.L, d5.e[1]);
                                    d5.e[4] = d.a(d5.N, d5.e[4]);
                                    if (d5.L > -1) {
                                        d.a[d5.L][d5.e[1]] = true;
                                    }
                                    if (d5.N > -1 && d5.N < 14) {
                                        d.b[d5.N][d5.e[4]] = true;
                                    }
                                    int n14 = 0;
                                    int n15 = 5;
                                    if (d.g == 0) {
                                        n14 += 5;
                                        n15 += 5;
                                    }
                                    for (n13 = n14; n13 < n15; ++n13) {
                                        int n16 = d.d[n13][0];
                                        int n17 = d.d[n13][1];
                                        n16 = d.b(d5.L, n16);
                                        n17 = d.b(d5.L, n17);
                                        if (!d.a[d5.L][n16]) continue;
                                        d.a[d5.L][n17] = true;
                                    }
                                    if (d.c(5)) {
                                        if (d.g == 0) {
                                            n13 = d.b(2, 26);
                                            d.a[2][n13] = true;
                                        } else {
                                            n13 = d.b(2, 25);
                                            d.a[2][n13] = true;
                                        }
                                    }
                                } else if (d5.G == 4) {
                                    d5.e[1] = d.b(d5.L, d5.e[1]);
                                    d5.e[4] = d.a(d5.N, d5.e[4]);
                                    if (d5.L > -1) {
                                        d.a[d5.L][d5.e[1]] = true;
                                    }
                                    if (d5.N > -1 && d5.N < 14) {
                                        d.b[d5.N][d5.e[4]] = true;
                                    }
                                }
                                d5 = d5.b;
                            }
                            d.r();
                            break;
                        }
                        case 4: {
                            f.aa(bF);
                            f.m();
                            break;
                        }
                        case 5: {
                            d.d();
                            f.d();
                            f.a("/6");
                            d.a(h - 5);
                            break;
                        }
                        case 26: {
                            f.d();
                            f.a("/CHARACTERS");
                            d.b(h - 26);
                            break;
                        }
                        case 33: {
                            break;
                        }
                        case 47: {
                            f.d();
                            f.a("/7");
                            d.a(h - 47);
                            break;
                        }
                        case 68: {
                            d.a(h - 68, false, false);
                            break;
                        }
                        case 75: {
                            break;
                        }
                        case 97: {
                            f.d();
                            f.a("/TILESETS");
                            int n18 = 0;
                            if (ck == 5 || ck == 9) {
                                n18 = cm;
                            } else if (ck == 3 && cj == 16) {
                                n18 = 1;
                            }
                            c = f.a(S[ck], 1 << n18, true, false);
                            c.c(n18);
                            break;
                        }
                        case 98: {
                            f.d();
                            f.a(c[ck]);
                            g.a(cw, cx - 30, 12, 12);
                            g.a(0, f.a(0), f.a(1), f.a(2), c, true, 16, 0, 0);
                            f.d();
                            f.a(d[ck]);
                            f.b(f.a(1));
                            f.d();
                            f.aj();
                            int[] nArray = new int[5];
                            int[] nArray4 = nArray;
                            nArray[0] = 13;
                            nArray4[1] = -199;
                            nArray4[2] = 802;
                            nArray4[3] = 274;
                            d d6 = d.a(nArray4);
                            d.a(nArray4).P = 0;
                            f.d(d6);
                            nArray4[0] = 10;
                            nArray4[1] = -100;
                            nArray4[2] = 0;
                            nArray4[3] = 0;
                            nArray4[4] = 0;
                            d.a(nArray4);
                            break;
                        }
                        case 99: {
                            int n19;
                            f.d();
                            f.a("/DIA");
                            String string = "/" + f.c(bs);
                            int[] nArray = new int[as];
                            for (n19 = 0; n19 < as; ++n19) {
                                if (F[n19] == 16 && bB != 10 && bB != 5 || F[n19] == 13 && bB != 9 && bB != 4 || F[n19] == 17 && x || F[n19] == 20 && !x) continue;
                                a[n19].a(F[n19]);
                                a[n19].b(0);
                                nArray[n19] = aU / 512;
                            }
                            for (n19 = 0; n19 < as; ++n19) {
                                if (f.k(nArray[n19])) continue;
                                f.b(string, nArray[n19]);
                            }
                            break block183;
                        }
                        case 100: {
                            S = false;
                            int[] nArray = new int[10];
                            int[] nArray5 = nArray;
                            nArray[0] = 18;
                            nArray5[1] = -100;
                            nArray5[4] = 0;
                            nArray5[5] = -1;
                            nArray5[6] = 0;
                            nArray5[7] = 0;
                            e = d.a(2, nArray5);
                            al = false;
                            aK = false;
                            d.i();
                            aL = false;
                            aM = true;
                            break;
                        }
                        case 101: {
                            bz = f.a(0, 20);
                            M = new int[10];
                            f.aq();
                            ae = false;
                            if (d.g == 0) {
                                a[10].a(57, -1);
                                break;
                            }
                            if (d.g == 1) {
                                a[10].a(53, -1);
                                break;
                            }
                            break block183;
                        }
                        case 102: {
                            if (aG) {
                                f.E();
                                break;
                            }
                            int n20 = d.e;
                            f.d.R = n20 << 8;
                            int n21 = d.f;
                            f.d.Q = n21 << 8;
                            break;
                        }
                        case 103: {
                            d.a(0, d);
                            aG = 0;
                            bL = 0;
                            d.t = 0;
                            ar = 0;
                            Z = false;
                            aE = false;
                            aF = false;
                            ad = false;
                            f.av();
                            f.S();
                            break;
                        }
                        case 104: {
                            d.h = false;
                            bN = -1;
                            ch = 0;
                            h = null;
                            break;
                        }
                        case 105: {
                            break;
                        }
                        case 106: {
                            f.o();
                            f.az();
                            f.af();
                            c.j();
                            bt = 4;
                            X = false;
                            f.n(0);
                            break;
                        }
                        default: {
                            if (h > 5 && h < 26) {
                                d.a(h - 5);
                            } else if (h > 26 && h < 33) {
                                d.b(h - 26);
                            } else if (h <= 33 || h >= 47) {
                                if (h > 47 && h < 68) {
                                    d.a(h - 47);
                                } else if (h > 68 && h < 75) {
                                    d.a(h - 68, false, false);
                                }
                            }
                            d.e();
                            break;
                        }
                    }
                    break block183;
                }
                if (f == 4) {
                    switch (h) {
                        case 0: {
                            P = f.d.e[1];
                            Q = f.d.e[4];
                            d = null;
                            M = null;
                            f = null;
                            d.a = null;
                            d.b = null;
                            X = 0;
                            aF = -1;
                            ap = 0;
                            break;
                        }
                        case 1: {
                            d.h();
                            f.au();
                            d.b();
                            break;
                        }
                        case 2: {
                            for (int i8 = 0; i8 < T[ck]; ++i8) {
                                g.d(i8);
                            }
                            c = null;
                            break;
                        }
                        case 3: {
                            int n22;
                            for (n22 = 0; n22 < a.length; ++n22) {
                                f.a[n22] = null;
                            }
                            a = null;
                            F = null;
                            for (n22 = 4; n22 < 40; ++n22) {
                                if (!f.k(n22)) continue;
                                f.aa(n22);
                            }
                            f = 3;
                            h = -1;
                            f.n(1);
                        }
                        default: {
                            break;
                        }
                    }
                }
            }
            catch (Exception exception) {
                g = g + " " + exception;
                exception.printStackTrace();
            }
        }
        if (!f && ++h >= i) {
            cy = -1;
            f = true;
            System.gc();
            an = true;
        }
    }

    public static h a(int n2, int n3, boolean bl, boolean bl2) {
        return f.a(n2, n3, 0, 0, bl, bl2, false);
    }

    private static h a(int n2, int n3, int n4, int n5, boolean bl, boolean bl2, boolean bl3) {
        h h2 = new h();
        h2.a(f.a(n2), 0);
        if (h2.y == null) {
            return null;
        }
        if (bl3) {
            h2.b(true);
        }
        int n6 = 0;
        while (n3 >> n6 != 0) {
            if ((n3 >> n6 & 1) != 0) {
                if (n4 != 0) {
                    if (n4 == 1) {
                        h2.a(n6, n5);
                    } else if (n4 == 2) {
                        h2.d(n6);
                    }
                }
                if (bl) {
                    h2.a(n6, 0, -1, -1);
                }
            }
            ++n6;
        }
        if (bl && bl2) {
            h h3 = h2;
            h3.a(true);
        }
        return h2;
    }

    private static void j() {
        try {
            a.a("/4");
            return;
        }
        catch (Exception exception) {
            g = g + " " + exception;
            return;
        }
    }

    private static int g() {
        return 4 + (cj - 11);
    }

    private static void k() {
        cn = -2;
        f.d();
        f.a(b[cj]);
        b = f.a(0);
        f.c(b);
        if (ck == -1) {
            cv = -1;
        }
        d.q();
        f.d();
        f.a(d[ck]);
        a = f.a(0);
        aC = true;
        f.e(a);
        aC = false;
        a = null;
        f.d();
        f.a(b[cj]);
        f.d(b);
        b = null;
    }

    private static void l() {
        f.a(d[ck]);
        aC = true;
        a = f.a(0);
        f.f(a);
        aC = false;
        a = null;
    }

    private static void m() {
        bF = f.g();
        String string = "/" + f.c(bs);
        f.b(string, bF);
    }

    private static void n() {
        if (h == null) {
            h = new int[6][9];
        }
        if (i == null) {
            i = new int[6][11];
        }
        L = new int[6];
    }

    private static void o() {
        if (d.a == null) {
            return;
        }
        switch (cm) {
            case 4: {
                if (d.a[6] == null) break;
                f.b(6, 19, 8550973);
                return;
            }
            default: {
                if (d.a[6] == null) break;
                f.b(6, 19, 16574016);
            }
        }
    }

    private static void a(int n2, int n3, boolean bl) {
        j = n3;
        k = n2;
        h = bl;
    }

    private static void p() {
        if (a != null && a[3] != null) {
            a[3].c(0);
            if (j != -1) {
                switch (j) {
                    case -2: {
                        int n2 = cx - 1;
                        Graphics graphics = b;
                        h h2 = a[9];
                        h2.a(graphics, 45, 1, n2, 0, 0, 0);
                        break;
                    }
                    case -5: {
                        break;
                    }
                    case -6: {
                        int n3 = cx - 1 - 0;
                        Graphics graphics = b;
                        h h3 = a[9];
                        h3.a(graphics, 43, 1, n3, 0, 0, 0);
                        break;
                    }
                    case -4: {
                        int n4 = cx - 1 - 0;
                        Graphics graphics = b;
                        h h4 = a[9];
                        h4.a(graphics, 44, 1, n4, 0, 0, 0);
                        break;
                    }
                    case -3: {
                        int n5 = cx - 1 - 0;
                        Graphics graphics = b;
                        h h5 = a[9];
                        h5.a(graphics, 42, 1, n5, 0, 0, 0);
                        break;
                    }
                    default: {
                        int n6 = j;
                        String string = f.d(n6);
                        f.a(3, 4, string.toUpperCase(), 4, 205, 36);
                        int n7 = j;
                        String string2 = f.d(n7);
                        f.a(3, 4, string2.toUpperCase(), 2, 205, 36);
                        int n8 = j;
                        String string3 = f.d(n8);
                        f.a(3, 4, string3.toUpperCase(), 3, 206, 36);
                        int n9 = j;
                        String string4 = f.d(n9);
                        f.a(3, 4, string4.toUpperCase(), 3, 204, 36);
                        int n10 = j;
                        String string5 = f.d(n10);
                        f.a(3, 0, string5.toUpperCase(), 3, 205, 36);
                    }
                }
            }
            if (k != -1) {
                switch (k) {
                    case -2: {
                        Graphics graphics = b;
                        h h6 = a[9];
                        h6.a(graphics, 45, 176, 208, 1, 0, 0);
                        return;
                    }
                    case -4: {
                        int n11 = cx - 1 - 0;
                        int n12 = cw - 0 - 1 - 0;
                        Graphics graphics = b;
                        h h7 = a[9];
                        h7.a(graphics, 44, n12, n11, 1, 0, 0);
                        return;
                    }
                    case -3: {
                        int n13 = cx - 1 - 0;
                        Graphics graphics = b;
                        h h8 = a[9];
                        h8.a(graphics, 42, 1, n13, 0, 0, 0);
                        return;
                    }
                    case -6: {
                        int n14 = cx - 1;
                        int n15 = cw - 1;
                        Graphics graphics = b;
                        h h9 = a[9];
                        h9.a(graphics, 43, n15, n14, 1, 0, 0);
                        return;
                    }
                }
                int n16 = k;
                String string = f.d(n16);
                f.a(3, 4, string.toUpperCase(), 174, 205, 40);
                int n17 = k;
                String string6 = f.d(n17);
                f.a(3, 4, string6.toUpperCase(), 172, 205, 40);
                int n18 = k;
                String string7 = f.d(n18);
                f.a(3, 4, string7.toUpperCase(), 173, 206, 40);
                int n19 = k;
                String string8 = f.d(n19);
                f.a(3, 4, string8.toUpperCase(), 173, 204, 40);
                int n20 = k;
                String string9 = f.d(n20);
                f.a(3, 0, string9.toUpperCase(), 173, 205, 40);
            }
        }
    }

    private static void a(int n2, int[] nArray, int n3) {
        e = nArray;
        q = nArray.length;
        l = 1;
        for (int i2 = 0; i2 < q; ++i2) {
            f.f[i2] = nArray[i2];
            f.g[i2] = -1;
        }
        f.a(n2, n3);
    }

    private static void a(int n2, int[] nArray, int n3, int n4) {
        e = nArray;
        q = nArray.length;
        l = n4;
        for (int i2 = 0; i2 < q; ++i2) {
            f.f[i2] = nArray[i2];
            f.g[i2] = -1;
        }
        f.a(n2, n3);
    }

    private static void a(int n2, int n3) {
        p = 0;
        r = n3;
        o = n = n2 < 0 ? 0 : d[n2];
        a[0].a(7 + a[b], 1);
        if (j) {
            a[11].a(2, -1);
        }
        u = f.a[2].g;
        if (n > q) {
            n = 0;
        }
        if (n > r - 1) {
            p = n - (r - 1);
        }
    }

    private static void a(int n2, boolean bl) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < q; ++i2) {
            if (f[i2] == n2) {
                int n3 = i2;
                f[n3] = f[n3] | Integer.MIN_VALUE;
                if (bl) {
                    bl2 = true;
                }
            }
            if (!bl2) continue;
            f.f[i2] = f[i2 + 1];
            f.g[i2] = g[i2 + 1];
        }
        if (bl2) {
            if (n > --q) {
                n = 0;
            }
            if (n > r - 1) {
                p = n - (r - 1);
            }
        }
    }

    private static void b(int n2, boolean bl) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < q; ++i2) {
            if (f[i2] == n2) {
                int n3 = i2;
                f[n3] = f[n3] | 0x20000000;
                if (bl) {
                    bl2 = true;
                }
            }
            if (!bl2) continue;
            f.f[i2] = f[i2 + 1];
            f.g[i2] = g[i2 + 1];
        }
        if (bl2) {
            if (n > --q) {
                n = 0;
            }
            if (n > r - 1) {
                p = n - (r - 1);
            }
        }
    }

    private static void b(int n2, int n3) {
        for (int i2 = 0; i2 < q; ++i2) {
            if (f[i2] != n2) continue;
            f.f[i2] = n3;
            return;
        }
    }

    private static void q() {
        if (j) {
            a[11].b(cz);
        }
        if (bC != 0) {
            return;
        }
        int n2 = f.p();
        if (n2 == 5 || n2 == 11 || n2 == 18) {
            v = true;
            f.b(9);
        } else if (n2 == 19 && b != 6) {
            f.b(8);
        }
        if (l == 1 ? n2 == 1 || n2 == 8 : n2 == 3 || n2 == 10) {
            o = n;
            do {
                if (--n < p) {
                    --p;
                }
                if (n >= 0) continue;
                n = q - 1;
                int n3 = p = 0 > q - r ? 0 : q - r;
            } while ((f[n] & Integer.MIN_VALUE) == Integer.MIN_VALUE);
            if (o != n) {
                f.b(8);
                if (j) {
                    a[11].a(1, 1);
                }
            }
            ax = true;
        }
        if (l == 1 ? n2 == 2 || n2 == 14 : n2 == 4 || n2 == 12) {
            o = n;
            do {
                if (++n > p + r - 1) {
                    ++p;
                }
                if (n != q) continue;
                n = 0;
                p = 0;
            } while ((f[n] & Integer.MIN_VALUE) == Integer.MIN_VALUE);
            if (o != n) {
                f.b(8);
                if (j) {
                    a[11].a(1, 1);
                }
            }
            ax = true;
        }
    }

    private static boolean a(boolean bl) {
        if (s != 0 && bC == 0) {
            bC = -1;
            a[0].a(9 + a[b], 1);
            if (s == 3) {
                a[0].a(15, 1);
            }
        }
        if (bC > 0) {
            ax = true;
            (a += (long)cz)[0].b(cz);
            if (a[0].a() || m) {
                a = 300L;
                bC = 0;
                m = false;
                a[0].a(8 + a[b], -1);
                if (k) {
                    a[0].a(14, -1);
                }
                return true;
            }
        } else if (bC < 0) {
            ax = true;
            (a -= (long)cz)[0].b(cz);
            if (a[0].a() || n) {
                a = 0L;
                bC = 0;
                n = false;
                if (bl) {
                    if (s == 4) {
                        f.a(g);
                        a[0].a(7 + a[b], 1);
                    } else if (s == 1) {
                        f.a(4);
                    } else if (s == 2) {
                        k = true;
                        bC = 1;
                        a[0].a(13, 1);
                    } else if (s == 3) {
                        k = false;
                        bC = 1;
                    }
                }
                s = 0;
                return true;
            }
        }
        return false;
    }

    private static void c(int n2, int n3) {
        int n4 = n3;
        int n5 = n2;
        g g2 = a[0];
        a[0].a = n5;
        g2.b = n4;
        a[0].b();
    }

    private static int h() {
        g g2 = a[0];
        int n2 = g2.d;
        g g3 = a[0];
        int n3 = g3.e;
        g g4 = a[0];
        int n4 = g4.a.c(n2, n3);
        int n5 = n4 - 17;
        return b[n5][0] + (b[n5][2] >> 1);
    }

    private static int i() {
        g g2 = a[0];
        int n2 = g2.d;
        g g3 = a[0];
        int n3 = g3.e;
        g g4 = a[0];
        int n4 = g4.a.c(n2, n3);
        int n5 = n4 - 17;
        return b[n5][0] + b[n5][2] + (b[n5][1] >> 1);
    }

    private static int j() {
        g g2 = a[0];
        int n2 = g2.d;
        g g3 = a[0];
        int n3 = g3.e;
        g g4 = a[0];
        int n4 = g4.a.c(n2, n3);
        int n5 = n4 - 17;
        return b[n5][0] + b[n5][2];
    }

    private static int k() {
        g g2 = a[0];
        int n2 = g2.d;
        g g3 = a[0];
        int n3 = g3.e;
        g g4 = a[0];
        int n4 = g4.a.c(n2, n3);
        int n5 = n4 - 17;
        return b[n5][1];
    }

    private static void d(int n2, int n3) {
        f.b(88, n2, 3, n3, 0, 20);
    }

    private static void a(int n2, int n3, int n4) {
        f.b(88, n2, 3, n3, 0, n4);
    }

    private static void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        boolean bl = false;
        if (j && (n5 & 1) == 1) {
            g g2 = a[11];
            v = g2.d;
            g g3 = a[11];
            w = g3.e;
            g g4 = a[11];
            x = g4.a.c(v, w);
            g g5 = a[11];
            y = g5.a.c(3, w);
            g g6 = a[11];
            z = g6.a.c(0, 0);
        }
        if ((n5 & 2) != 0) {
            bl = true;
        }
        int n8 = n2;
        int n9 = n3;
        if ((n4 & 2) == 2) {
            n9 = n3 - ((q < r ? q : r) - 1) * (n7 >> 1);
        }
        int n10 = n9;
        for (int i2 = 0; i2 < (q < r ? q : r); ++i2) {
            int n11 = (p + i2) % q;
            int n12 = (p + i2) % 5;
            if (j && (n5 & 1) == 1) {
                g g7 = a[11];
                g7.a.c(n12);
            }
            if ((n5 & 8) == 8) {
                n8 = n2;
            }
            if (n11 >= 0) {
                int n13;
                String string;
                String string2;
                if (e != null) {
                    int n14 = f[n11] & 0xFFFFFFF;
                    string2 = f.d(n14);
                } else {
                    int n15 = m;
                    string2 = string = f.d(n15) + " " + (n11 + 1);
                }
                if (e != null && e == m) {
                    n13 = string.indexOf("%i");
                    string = n13 < 0 ? string + " " + (n11 + 1) : string.substring(0, n13) + (n11 + 1) + string.substring(n13 + 2, string.length());
                }
                if ((f[n11] & 0xFFFFFFF) == 86 && b == 6) {
                    string = "Conversations";
                }
                if ((n5 & 0x80) == 128) {
                    string = f.a(string);
                }
                if ((n5 & 0x40) != 64 && (f[n11] & 0x40000000) != 0x40000000) {
                    String string3 = string;
                    string = string3.toUpperCase();
                }
                String string4 = string;
                h h2 = a[2];
                h2.a(string4, null);
                n13 = h.e;
                if ((f[n11] & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                    if ((n5 & 2) == 2) {
                        a[2].c(bl ? 0 : 2);
                    } else if ((n6 & 0xF0000) != 0) {
                        a[2].c((n6 & 0xF0000) / 65536 - 1);
                    } else {
                        a[2].c(2);
                    }
                } else if (i2 + p == n) {
                    if ((f[n11] & 0x40000000) == 0x40000000) {
                        a[2].c(3);
                    } else if ((n5 & 2) == 2) {
                        a[2].c(bl ? 0 : 2);
                    } else if ((f[n11] & 0x20000000) == 0x20000000) {
                        if ((n6 & 0xF000) != 0) {
                            a[2].c((n6 & 0xF000) / 4096 - 1);
                        } else {
                            a[2].c(2);
                        }
                    } else if ((n6 & 0xF000000) != 0) {
                        a[2].c((n6 & 0xF000000) / 0x1000000 - 1);
                    } else {
                        a[2].c(0);
                    }
                } else if ((f[n11] & 0x40000000) == 0x40000000) {
                    a[2].c(3);
                } else if ((n5 & 2) == 2) {
                    a[2].c(bl ? 0 : 4);
                } else if ((f[n11] & 0x20000000) == 0x20000000) {
                    if ((n6 & 0xF000) != 0) {
                        a[2].c((n6 & 0xF000) / 4096 - 1);
                    } else {
                        a[2].c(2);
                    }
                } else if ((n6 & 0xF00000) != 0) {
                    a[2].c((n6 & 0xF00000) / 0x100000 - 1);
                } else {
                    a[2].c(1);
                }
                if ((n4 & 0x10) == 16) {
                    n9 += u >> 1;
                }
                if ((f[n11] & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                    if (j) {
                        if ((n5 & 1) == 1) {
                            g g8 = a[11];
                            int n16 = n9;
                            int n17 = n8;
                            int n18 = z;
                            Graphics graphics = b;
                            h h3 = g8.a;
                            h3.a(graphics, n18, n17, n16, 0, 0, 0);
                        }
                    } else if ((n5 & 1) == 1) {
                        b.setColor(0xCECECE);
                        b.fillRect(n8 - A / 2, n9 - B / 2, A, B);
                    }
                    if ((n5 & 8) == 8) {
                        if ((n4 & 1) == 1) {
                            int n19 = n9;
                            int n20 = n8 - (n13 >> 1) - 10;
                            Graphics graphics = b;
                            h h4 = a[9];
                            h4.a(graphics, 11, n20, n19, 0, 0, 0);
                        } else if ((n4 & 4) == 4) {
                            int n21 = n9;
                            int n22 = n8 += 5;
                            Graphics graphics = b;
                            h h5 = a[9];
                            h5.a(graphics, 11, n22, n21, 0, 0, 0);
                            n8 += 10;
                        }
                    }
                } else if (i2 + p == n) {
                    if (j) {
                        if ((n5 & 1) == 1) {
                            g g9 = a[11];
                            int n23 = n9;
                            int n24 = n8;
                            int n25 = x;
                            Graphics graphics = b;
                            h h6 = g9.a;
                            h6.a(graphics, n25, n24, n23, 0, 0, 0);
                            g g10 = a[11];
                            int n26 = n9;
                            int n27 = n8;
                            int n28 = 3 + n12;
                            Graphics graphics2 = b;
                            h h7 = g10.a;
                            h7.a(graphics2, n28, n27, n26, 0, 0, 0);
                        }
                    } else if ((n5 & 1) == 1) {
                        b.setColor(0xFF9999);
                        b.fillRect(n8 - A / 2, n9 - B / 2, A, B);
                    }
                    if ((n5 & 4) == 4) {
                        int n29 = n9;
                        int n30 = n8;
                        int n31 = 129 + (I << 1);
                        Graphics graphics = b;
                        h h8 = a[9];
                        h8.a(graphics, n31, n30, n29, 0, 0, 0);
                    }
                    if ((n5 & 0x10) == 16) {
                        int n32 = n9;
                        int n33 = cw >> 1;
                        int n34 = q > 1 ? 129 + (I << 1) : 127;
                        Graphics graphics = b;
                        h h9 = a[9];
                        h9.a(graphics, n34, n33, n32, 0, 0, 0);
                    }
                    if ((n5 & 8) == 8) {
                        if ((n4 & 1) == 1) {
                            int n35 = n9;
                            int n36 = n8 - (n13 >> 1) - 10;
                            int n37 = (f[n11] & 0x20000000) == 0x20000000 ? 11 : 10;
                            Graphics graphics = b;
                            h h10 = a[9];
                            h10.a(graphics, n37, n36, n35, 0, 0, 0);
                        } else if ((n4 & 4) == 4) {
                            int n38 = n9;
                            int n39 = n8 += 5;
                            int n40 = (f[n11] & 0x20000000) == 0x20000000 ? 11 : 10;
                            Graphics graphics = b;
                            h h11 = a[9];
                            h11.a(graphics, n40, n39, n38, 0, 0, 0);
                            n8 += 10;
                        }
                    }
                } else {
                    if (j) {
                        if ((n5 & 1) == 1) {
                            g g11 = a[11];
                            int n41 = n9;
                            int n42 = n8;
                            int n43 = i2 + p == o ? y : z;
                            Graphics graphics = b;
                            h h12 = g11.a;
                            h12.a(graphics, n43, n42, n41, 0, 0, 0);
                        }
                    } else if ((n5 & 1) == 1) {
                        b.setColor(0xCECECE);
                        b.fillRect(n8 - A / 2, n9 - B / 2, A, B);
                    }
                    if ((n5 & 8) == 8) {
                        if ((n4 & 1) == 1) {
                            int n44 = n9;
                            int n45 = n8 - (n13 >> 1) - 10;
                            int n46 = (f[n11] & 0x20000000) == 0x20000000 ? 11 : 10;
                            Graphics graphics = b;
                            h h13 = a[9];
                            h13.a(graphics, n46, n45, n44, 0, 0, 0);
                        } else if ((n4 & 4) == 4) {
                            int n47 = n9;
                            int n48 = n8 += 5;
                            int n49 = (f[n11] & 0x20000000) == 0x20000000 ? 11 : 10;
                            Graphics graphics = b;
                            h h14 = a[9];
                            h14.a(graphics, n49, n48, n47, 0, 0, 0);
                            n8 += 10;
                        }
                    }
                }
                if ((f[n11] & 0x40000000) == 0x40000000 && (f[n11] & 0xFFFFFFF) != 67) {
                    ay = b.a(b, a[2], 173, n9 - 8, 24);
                }
                if ((n4 & 0x10) == 16) {
                    n9 -= u >> 1;
                }
                int n50 = n4;
                int n51 = n9 + (bl ? 1 : 0);
                int n52 = n8 + (bl ? 1 : 0);
                String string5 = string;
                Graphics graphics = b;
                h h15 = a[2];
                h15.a(graphics, string5, n52, n51, n50, true);
            }
            if (bl) {
                bl = false;
                --i2;
                continue;
            }
            if ((n5 & 2) == 2) {
                bl = true;
            }
            n9 += n7;
        }
        n9 -= n7;
        f.b(b, 0, 0, 176, 208);
        if ((n5 & 0x20) == 32) {
            return;
        }
        if (q > r && s == 0 && bC == 0 && !a) {
            if (p > 0) {
                g g12 = a[14];
                int n53 = n10 - 10 - 2;
                int n54 = n8;
                Graphics graphics = b;
                h h16 = g12.a;
                h16.a(graphics, 39, 0, n54, n53, 0, 0, 0);
            }
            if (q - p > r) {
                g g13 = a[14];
                int n55 = n9 + 10;
                int n56 = n8;
                Graphics graphics = b;
                h h17 = g13.a;
                h17.a(graphics, 38, 0, n56, n55, 0, 0, 0);
            }
        }
    }

    private static void f(int n2) {
        C = 0;
        D = n2;
        int n3 = n2;
        a = f.d(n3);
        String string = i = f.a(a[3], a, 86);
        h h2 = a[3];
        h2.a(string, null);
        F = h.f;
        ax = true;
    }

    private static void b(String string) {
        C = 0;
        D = -1;
        a = string;
        String string2 = i = f.a(a[3], a, 86);
        h h2 = a[3];
        h2.a(string2, null);
        F = h.f;
        ax = true;
    }

    private static void r() {
        if (bC == 0) {
            int n2 = f.p();
            if (C == 1 && (n2 == 2 || n2 == 14 || n2 == 1 || n2 == 8)) {
                E = (E + 1) % 2;
                ax = true;
            }
            if (n2 == 18 || n2 == 5 || n2 == 11) {
                s = 3;
                l = true;
            }
            if (C == 1 && o && n2 == 19) {
                l = true;
                s = 3;
                E = 2;
            }
        }
        f.a(true);
    }

    private static void s() {
        a[0].b();
        g g2 = a[0];
        int n2 = g2.e;
        int n3 = a[0].b() - 1;
        g g3 = a[0];
        g g4 = a[0];
        int n4 = g3.a.c(g4.d, n2);
        g g5 = a[0];
        int n5 = g5.a.d(n4);
        g g6 = a[0];
        int n6 = g6.a.f(n4);
        if (bC < 0) {
            n2 = n3 - n2;
        }
        if (n3 == 0) {
            n2 = 1;
            n3 = 1;
        }
        int n7 = n5 * n2 / n3;
        int n8 = cx >> 1;
        int n9 = n7;
        int n10 = cw;
        int n11 = n8 + n6 + (n5 - n7 >> 1);
        f.b(b, 0, n11, n10, n9);
        int n12 = 0;
        int n13 = F + 32;
        if (C == 0) {
            a[3].c(0);
            a[3].a(b, i, cw >> 1, 131, 3);
            int n14 = cx;
            int n15 = cw;
            f.b(b, 0, 0, n15, n14);
            return;
        }
        if (C == 1) {
            n12 = 131 - ((n13 += 72) >> 1) + (F >> 1);
            a[3].c(0);
            a[3].a(b, i, cw >> 1, n12 + 16, 3);
            String string = f.d(6);
            h h2 = a[2];
            h2.a(string, null);
            a[2].c(E == 1 ? 1 : 0);
            int n16 = n12 += (F >> 1) + 16 + 20;
            int n17 = cw >> 1;
            String string2 = f.d(6);
            Graphics graphics = b;
            h h3 = a[2];
            h3.a(graphics, string2, n17, n16, 3, true);
            a[2].c(E == 0 ? 1 : 0);
            int n18 = n12 += 20;
            int n19 = cw >> 1;
            String string3 = f.d(7);
            Graphics graphics2 = b;
            h h4 = a[2];
            h4.a(graphics2, string3, n19, n18, 3, true);
        }
    }

    private static void t() {
        int n2 = j;
        int n3 = k;
        boolean bl = h;
        if (C == 1) {
            if (o) {
                f.a(-4, -3, true);
            } else {
                f.a(-1, -3, true);
            }
        } else {
            f.a(-1, -3, true);
        }
        f.p();
        f.a(n3, n2, bl);
    }

    private static boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        return n7 >= n3 && n5 >= n7 && n6 >= n2 && n4 >= n6;
    }

    private static String a(int n2) {
        int n3 = n2;
        return f.d(n3);
    }

    private static String b(int n2) {
        int n3 = n2;
        return f.d(n3);
    }

    private static void b(int n2, int n3, int n4) {
        new StringBuffer().append("Attempting module access on an invalid sprite index: ").append(n2);
        d.a[n2].h[n3] = n4;
    }

    private static int c(int n2) {
        int n3;
        int n4;
        int n5;
        int n6 = n2 >> 16 & 0xFF;
        int n7 = n6 << 8;
        int n8 = n2 >> 8 & 0xFF;
        int n9 = n8 << 8;
        int n10 = n2 >> 0 & 0xFF;
        int n11 = n10 << 8;
        if (n7 > n9) {
            int n12 = n11;
            int n13 = n7;
            n5 = Math.max(n13, n12);
            int n14 = n11;
            int n15 = n9;
            n4 = Math.min(n15, n14);
        } else {
            int n16 = n11;
            int n17 = n9;
            n5 = Math.max(n17, n16);
            int n18 = n11;
            int n19 = n7;
            n4 = Math.min(n19, n18);
        }
        int n20 = n5 - n4;
        int n21 = n5 == 0 ? 0 : f.b(n20, n5);
        if (n21 == 0) {
            n3 = 0;
        } else {
            if (n7 == n5) {
                int n22 = n11;
                int n23 = n9;
                n3 = f.b(f.c(l.cT, n23 - n22), n20);
            } else if (n9 == n5) {
                int n24 = n7;
                int n25 = n11;
                n3 = l.cU + f.b(f.c(l.cT, n25 - n24), n20);
            } else {
                int n26 = n9;
                int n27 = n7;
                n3 = l.cV + f.b(f.c(l.cT, n27 - n26), n20);
            }
            if (n3 < 0) {
                int n28 = l.cX;
                int n29 = n3;
                n3 = n29 + n28;
            } else if (n3 > l.cX) {
                int n30 = l.cX;
                int n31 = n3;
                n3 = n31 - n30;
            }
        }
        n3 = f.a(n3);
        n21 = f.a(f.c(n21, l.cW));
        n5 = f.a(n5);
        if (n3 == 360) {
            n3 = 0;
        }
        int n32 = (n3 & 0x1FF) << 16 | (n21 & 0xFF) << 8 | (n5 & 0xFF) << 0;
        return n32;
    }

    private static int d(int n2) {
        int n3;
        if ((n2 >> 8 & 0xFF) == 0) {
            int n4;
            int n5 = n4 = n2 >> 0 & 0xFF;
            int n6 = n4;
            int n7 = (n4 & 0xFF) << 16 | (n5 & 0xFF) << 8 | (n6 & 0xFF) << 0;
            return n7;
        }
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = n2 >> 16 & 0x1FF;
        int n12 = n11 << 8;
        int n13 = n2 >> 8 & 0xFF;
        int n14 = f.b(n13 << 8, l.cW);
        int n15 = n2 >> 0 & 0xFF;
        int n16 = f.b(n15 << 8, l.cW);
        if (n12 == 360) {
            n12 = 0;
        }
        int n17 = n12 = f.b(n12, l.cT);
        int n18 = n3 = n12 >> 8;
        int n19 = n12 - (n18 << 8);
        int n20 = n14;
        int n21 = cK;
        int n22 = f.c(n16, n21 - n20);
        int n23 = f.c(n14, n19);
        int n24 = cK;
        int n25 = f.c(n16, n24 - n23);
        int n26 = n19;
        int n27 = cK;
        int n28 = f.c(n14, n27 - n26);
        int n29 = cK;
        int n30 = f.c(n16, n29 - n28);
        switch (n3) {
            case 0: {
                n10 = f.a(f.c(n16, l.cW));
                n9 = f.a(f.c(n30, l.cW));
                n8 = f.a(f.c(n22, l.cW));
                break;
            }
            case 1: {
                n10 = f.a(f.c(n25, l.cW));
                n9 = f.a(f.c(n16, l.cW));
                n8 = f.a(f.c(n22, l.cW));
                break;
            }
            case 2: {
                n10 = f.a(f.c(n22, l.cW));
                n9 = f.a(f.c(n16, l.cW));
                n8 = f.a(f.c(n30, l.cW));
                break;
            }
            case 3: {
                n10 = f.a(f.c(n22, l.cW));
                n9 = f.a(f.c(n25, l.cW));
                n8 = f.a(f.c(n16, l.cW));
                break;
            }
            case 4: {
                n10 = f.a(f.c(n30, l.cW));
                n9 = f.a(f.c(n22, l.cW));
                n8 = f.a(f.c(n16, l.cW));
                break;
            }
            case 5: {
                n10 = f.a(f.c(n16, l.cW));
                n9 = f.a(f.c(n22, l.cW));
                n8 = f.a(f.c(n25, l.cW));
            }
        }
        int n31 = (n10 & 0xFF) << 16 | (n9 & 0xFF) << 8 | (n8 & 0xFF) << 0;
        return n31;
    }

    private static int a(int n2, int n3, int n4, int n5) {
        int n6;
        int n7 = f.c(n2);
        int n8 = n7 >> 16 & 0x1FF;
        int n9 = n7 >> 8 & 0xFF;
        int n10 = n7 >> 0 & 0xFF;
        int n11 = f.c(n3);
        int n12 = n11 >> 16 & 0x1FF;
        int n13 = n11 >> 8 & 0xFF;
        int n14 = n11 >> 0 & 0xFF;
        if ((n5 & 1) == 1) {
            if (n8 > n12 && n8 - n12 > 180) {
                n8 -= 360;
            } else if (n8 < n12 && n12 - n8 > 180) {
                n12 -= 360;
            }
        } else if ((n5 & 2) == 2) {
            if (n8 < n12) {
                n12 -= 360;
            }
        } else if ((n5 & 4) == 4 && n8 > n12) {
            n8 -= 360;
        }
        int n15 = n6 = n12 - n8;
        int n16 = n8 + f.a(f.c(n15 << 8, n4));
        int n17 = n13 - n9;
        int n18 = n9 + f.a(f.c(n17 << 8, n4));
        int n19 = n14 - n10;
        int n20 = n10 + f.a(f.c(n19 << 8, n4));
        if (n16 < 0) {
            n16 += 360;
        }
        int n21 = (n16 & 0x1FF) << 16 | (n18 & 0xFF) << 8 | (n20 & 0xFF) << 0;
        int n22 = f.d(n21);
        return n22;
    }

    private static String a(String string) {
        if ((string = f.b(string)) == null || string.equals("")) {
            return string;
        }
        int n2 = string.indexOf("\\{");
        int n3 = 0;
        int n4 = 0;
        while (n2 != -1) {
            n3 = string.indexOf(124, n2 + 2);
            n4 = string.indexOf(125, n3 + 1);
            string = d.g == 0 ? string.substring(0, n2) + string.substring(n2 + 2, n3) + string.substring(n4 + 1) : string.substring(0, n2) + string.substring(n3 + 1, n4) + string.substring(n4 + 1);
            n2 = string.indexOf("\\{");
        }
        n2 = string.indexOf("%");
        if (n2 == -1) {
            return string;
        }
        while (n2 != -1) {
            if (string.charAt(n2 + 1) == 'l') {
                string = d.g == 0 ? string.substring(0, n2) + d + string.substring(n2 + 2) : string.substring(0, n2) + f.d(560) + string.substring(n2 + 2);
            } else if (string.charAt(n2 + 1) == 'b') {
                string = d.g == 0 ? string.substring(0, n2) + f.d(559) + string.substring(n2 + 2) : string.substring(0, n2) + d + string.substring(n2 + 2);
            }
            n2 = string.indexOf("%", n2 + 1);
        }
        return string;
    }

    private static String b(String string) {
        if (string == null || string.equals("")) {
            return string;
        }
        int n2 = string.indexOf("\\%");
        if (n2 == -1) {
            return string;
        }
        int n3 = -1;
        while (n2 != -1) {
            switch (string.charAt(n2 + 2)) {
                case 'A': 
                case 'a': {
                    n3 = N[0];
                    break;
                }
                case 'B': 
                case 'b': {
                    n3 = N[1];
                    break;
                }
                case 'C': 
                case 'c': {
                    n3 = N[2];
                    break;
                }
                case 'D': 
                case 'd': {
                    n3 = N[3];
                    break;
                }
                case 'E': 
                case 'e': {
                    n3 = N[4];
                    break;
                }
                case 'F': 
                case 'f': {
                    n3 = N[5];
                    break;
                }
                case 'G': 
                case 'g': {
                    n3 = N[6];
                }
            }
            string = string.substring(0, n2) + n3 + string.substring(n2 + 3);
            n2 = string.indexOf("\\%");
        }
        return string;
    }

    private static String a(h h2, String string) {
        if (string == null || string.equals("")) {
            return string;
        }
        int n2 = string.indexOf("\\[");
        int n3 = h2.a('\ufffd');
        int n4 = n3 << 8;
        if (n2 == -1 || n4 <= 0) {
            return string;
        }
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        while (n2 != -1) {
            n5 = string.indexOf(124, n2 + 2);
            n6 = string.indexOf(124, n5 + 1);
            n7 = string.indexOf(93, n6 + 1);
            Integer.parseInt(string.substring(n2 + 2, n5));
            Integer.parseInt(string.substring(n5 + 1, n6));
            Integer.parseInt(string.substring(n6 + 1, n7));
            string = string.substring(0, n2) + string.substring(n7 + 1);
            n2 = string.indexOf("\\[");
        }
        return string;
    }

    private static short[] a(h h2, String string, int n2, int n3) {
        if (string != null) {
            return h2.a(f.a(h2, string), n2, false);
        }
        return h2.a("", n2, false);
    }

    private static String a(h h2, String string, int n2) {
        int n3;
        if (string == null || string.equals("")) {
            return string;
        }
        int n4 = string.indexOf("\\[");
        int n5 = h2.a('\ufffd');
        int n6 = n5 << 8;
        String string2 = "";
        short[] sArray = f.a(h2, string, n2, 0);
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        short s = 0;
        if (n4 != -1 && n6 > 0) {
            for (n3 = 0; n3 < sArray[0]; ++n3) {
                s = sArray[3 * n3 + 1];
                while (n4 != -1 && n4 < s) {
                    n7 = string.indexOf(124, n4 + 2);
                    n8 = string.indexOf(124, n7 + 1);
                    n9 = string.indexOf(93, n8 + 1);
                    Integer.parseInt(string.substring(n4 + 2, n7));
                    Integer.parseInt(string.substring(n7 + 1, n8));
                    Integer.parseInt(string.substring(n8 + 1, n9));
                    for (int i2 = n3; i2 < sArray[0]; ++i2) {
                        int n11 = 3 * i2 + 1;
                        sArray[n11] = (short)(sArray[n11] + (n9 - n4 + 1));
                    }
                    n4 = string.indexOf("\\[", n9 + 1);
                    s = sArray[3 * n3 + 1];
                }
            }
        }
        for (n3 = 0; n3 < sArray[0]; ++n3) {
            if (n10 != 0 && (n10 >= string.length() || string.charAt(n10) != '\n')) {
                string2 = string2 + "\n";
            }
            string2 = string2 + string.substring(n10, sArray[3 * n3 + 1]);
            n10 = sArray[3 * n3 + 1];
        }
        return string2;
    }

    private static void a(h h2, Graphics graphics, String string, short[] sArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl) {
        int n8;
        if (string == null || string.equals("")) {
            return;
        }
        int n9 = 1 + n4 * 3;
        int n10 = string.indexOf("\\[");
        int n11 = h2.a('\ufffd');
        int n12 = n11 << 8;
        if (n10 == -1 || n12 <= 0) {
            h2.a(graphics, string, sArray, n2, n3, n4, n5, n6, n7);
            return;
        }
        int n13 = 0;
        int n14 = 0;
        int n15 = 0;
        int n16 = 0;
        int n17 = -1;
        int n18 = -1;
        int n19 = -1;
        int n20 = -1;
        h h3 = h2;
        boolean bl2 = h3.d;
        boolean bl3 = false;
        int n21 = sArray[0];
        if (n5 == -1) {
            n5 = n21;
        }
        if (n4 + n5 > n21) {
            n5 = n21 - n4;
        }
        if (bl) {
            n17 = f.a(b);
            n18 = f.b(b);
            n19 = f.c(b);
            n20 = f.d(b);
            int n22 = cx;
            int n23 = cw;
            f.b(b, 0, 0, n23, n22);
        }
        while (n10 != -1 && n10 < sArray[n9] && n9 > 1) {
            n13 = string.indexOf(124, n10 + 2);
            n14 = string.indexOf(124, n13 + 1);
            n15 = string.indexOf(93, n14 + 1);
            Integer.parseInt(string.substring(n10 + 2, n13));
            Integer.parseInt(string.substring(n13 + 1, n14));
            Integer.parseInt(string.substring(n14 + 1, n15));
            for (n8 = 0; n8 < 5; ++n8) {
                string = string.substring(0, n10 + n8) + '\ufffd' + string.substring(n15 + 1 + n8);
                n15 = n10 - 1;
            }
            n10 = string.indexOf("\\[");
        }
        while (n10 != -1) {
            n13 = string.indexOf(124, n10 + 2);
            n14 = string.indexOf(124, n13 + 1);
            n15 = string.indexOf(93, n14 + 1);
            Integer.parseInt(string.substring(n10 + 2, n13));
            Integer.parseInt(string.substring(n13 + 1, n14));
            Integer.parseInt(string.substring(n14 + 1, n15));
            n8 = 0;
            int n24 = n9;
            while (n8 < n5) {
                if (n10 < sArray[n24]) {
                    n16 = 0;
                    if (n4 + n8 > 0) {
                        n16 = sArray[1 + (n4 + n8 - 1) * 3];
                    }
                    if ((n6 & 0x2B) == 0 || (n6 & 0x20) != 0 || (n6 & 2) == 0) break;
                    break;
                }
                ++n8;
                n24 += 3;
            }
            bl3 = bl2;
            for (n8 = 0; n8 < n16; ++n8) {
                char c2 = string.charAt(n8);
                n24 = c2;
                if (c2 != '\\' || string.charAt(++n8) != '^') continue;
                bl3 = !bl3;
            }
            boolean bl4 = bl3;
            h h4 = h2;
            h2.d = bl4;
            String string2 = string.substring(n16, n10);
            h h5 = h2;
            h5.a(string2, null);
            string = string.substring(0, n10) + string.substring(n15 + 1);
            n10 = string.indexOf("\\[");
        }
        if (bl) {
            int n25 = n20;
            int n26 = n19;
            int n27 = n18;
            int n28 = n17;
            f.b(b, n28, n27, n26, n25);
        }
        boolean bl5 = bl2;
        h h6 = h2;
        h2.d = bl5;
        h2.a(graphics, string, sArray, n2, n3, n4, n5, n6, n7);
    }

    private static void a(h h2, String string) {
        String string2 = f.a(h2, string);
        h h3 = h2;
        h3.a(string2, null);
    }

    private static void a(h h2, Graphics graphics, String string, int n2, int n3, int n4) {
        boolean bl;
        if (string == null || string.equals("")) {
            return;
        }
        int n5 = string.indexOf("\\[");
        int n6 = h2.a('\ufffd');
        int n7 = n6 << 8;
        if (n5 == -1 || n7 <= 0) {
            int n8 = n4;
            int n9 = n3;
            int n10 = n2;
            String string2 = string;
            Graphics graphics2 = graphics;
            h h3 = h2;
            h3.a(graphics2, string2, n10, n9, n8, true);
            return;
        }
        int n11 = 0;
        int n12 = 0;
        int n13 = 0;
        int n14 = 0;
        int n15 = 0;
        h h4 = h2;
        boolean bl2 = bl = h4.d;
        String string3 = null;
        f.a(h2, string);
        n14 = string.indexOf(10);
        if (n14 == -1) {
            n14 = string.length();
        }
        while (n14 != -1) {
            int n16;
            string3 = string.substring(n15, n14);
            n5 = string3.indexOf("\\[");
            boolean bl3 = bl2;
            h h5 = h2;
            h2.d = bl3;
            for (n16 = 0; n16 < string3.length(); ++n16) {
                char c2 = string3.charAt(n16);
                if (c2 != '\\' || string3.charAt(++n16) != '^') continue;
                bl2 = !bl2;
            }
            while (n5 != -1) {
                n11 = string3.indexOf(124, n5 + 2);
                n12 = string3.indexOf(124, n11 + 1);
                n13 = string3.indexOf(93, n12 + 1);
                Integer.parseInt(string3.substring(n5 + 2, n11));
                Integer.parseInt(string3.substring(n11 + 1, n12));
                Integer.parseInt(string3.substring(n12 + 1, n13));
                String string4 = string3.substring(0, n5);
                h h6 = h2;
                h6.a(string4, null);
                for (n16 = 0; n16 < 5; ++n16) {
                    string3 = string3.substring(0, n5 + n16) + '\ufffd' + string3.substring(n13 + 1 + n16);
                    n13 = n5 - 1;
                }
                n5 = string3.indexOf("\\[");
            }
            n15 = n14 + 1;
            if ((n14 = string.indexOf(10, n15)) != -1 || n15 - 1 == string.length()) continue;
            n14 = string.length();
        }
        boolean bl4 = bl;
        h h7 = h2;
        h2.d = bl4;
        int n17 = n4;
        int n18 = n3;
        int n19 = n2;
        String string5 = f.a(h2, string);
        Graphics graphics3 = graphics;
        h h8 = h2;
        h8.a(graphics3, string5, n19, n18, n17, true);
    }

    private static void u() {
        if (N == null) {
            N = new int[17];
        }
        for (int i2 = 0; i2 < 7; ++i2) {
            f.N[i2] = 0;
        }
    }

    private static void a(int n2, int n3, int n4, boolean bl, boolean bl2, int n5) {
        f.a(n2, n3, n4, bl, bl2, n5, false);
    }

    public static void a(int n2, int n3, int n4, boolean bl, boolean bl2, int n5, boolean bl3) {
        int n6 = n2;
        String string = f.a(f.d(n6));
        String string2 = "";
        int n7 = 0;
        try {
            String string3 = string;
            h h2 = a[2];
            h2.a(string3, null);
            int n8 = h.e + 24;
            int n9 = h.f + 24;
            if (n8 < 59) {
                n8 = 59;
                string2 = string;
            } else if (n8 > 132) {
                String string4 = string2 = f.a(a[2], string, 132);
                h h3 = a[1];
                h3.a(string4, null);
                n8 = h.e + 24;
                n9 = h.f + 24;
            }
            if (n3 - (n8 >> 1) < 0) {
                n7 = (n3 - (n8 >> 1)) * -1;
            }
            if (n3 + (n8 >> 1) > cw) {
                n7 = cw - (n3 + (n8 >> 1));
            }
            if (n4 - n9 < 10) {
                n4 = n9 + 10;
                bl3 = false;
            }
            int n10 = 0xFFFFFF;
            b.setColor(n10);
            f.d(n3 - (n8 >> 1) + n7, n4 - n9, n8, n9, 16, 16);
            b.setColor(0);
            f.c(n3 - (n8 >> 1) + n7, n4 - n9, n8, n9, 16, 16);
            int n11 = n3;
            if (n11 < 23) {
                n11 = 25;
            }
            if (n11 > 151) {
                n11 = 151;
            }
            if (bl3) {
                int n12 = bl2 ? n4 - n9 : n4;
                int n13 = n11;
                int n14 = bl2 ? 78 : 77;
                Graphics graphics = b;
                h h4 = a[9];
                h4.a(graphics, n14, n13, n12, 0, 0, 0);
            } else if (bl) {
                int n15 = bl2 ? n4 - n9 : n4;
                int n16 = n5;
                int n17 = bl2 ? 72 : 73;
                Graphics graphics = b;
                h h5 = a[9];
                h5.a(graphics, n17, n16, n15, 0, 0, 0);
            }
            if (string2 == "") {
                string2 = string;
            }
            f.a(2, 0, string2, n3 + n7, n4 - (n9 >> 1), 3);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void v() {
        if (bx < 20) {
            if ((bx += 100 * cz >> 10) >= 20) {
                bx = 20;
                by = cw + 20;
                return;
            }
        } else {
            String string = h;
            h h2 = a[1];
            h2.a(string, null);
            if ((by -= 100 * cz >> 10) < -h.e - 20) {
                h = null;
                bx = 0;
            }
        }
    }

    static final void a(d d2) {
        int n2;
        int n3;
        if (d2.G == 4) {
            n3 = 4;
            n2 = d2.e[25];
        } else {
            f.b(7);
            n3 = d2.e[0];
            n2 = d2.e[1];
            if (h[n3][8] == 1) {
                d2.a.a(d2.e[3], 1);
                d2.e[7] = 1;
            } else {
                d2.g = true;
            }
        }
        int n4 = n3;
        L[n4] = L[n4] | 1 << n2;
        if (f.e(n3) >= h[n3][0]) {
            f.a(116, h[n3][1 + (cj - 11)], -1, -1, -1);
        }
        int n5 = 1269 + n3;
        h = f.d(1268) + " " + f.d(n5) + " " + f.e(n3) + "/" + h[n3][0];
        bx = 0;
        if (h[n3][7] > 0) {
            f.a(120, h[n3][7], -1, -1, -1);
        }
        if (d2.G == 26 && d2.e[6] != -1) {
            f.a(116, d2.e[6], -1, -1, -1);
        }
    }

    private static int e(int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < 32; ++i2) {
            if ((L[n2] >> i2 & 1) != 1) continue;
            ++n3;
        }
        return n3;
    }

    static final boolean a(int n2, int n3) {
        return (L[n2] >> n3 & 1) == 1;
    }

    private static void g(int n2) {
        if (n2 >= 0 && n2 < 32) {
            cd |= 1 << n2;
            int n3 = 0;
            for (int i2 = 0; i2 < 32; ++i2) {
                if ((cd >> i2 & 1) != 1) continue;
                ++n3;
            }
            if (n3 == 12) {
                f.t(12);
            }
        }
    }

    private static void a(boolean bl) {
        int n2 = bG;
        switch (cj) {
            case 11: {
                bG = 1;
                break;
            }
            case 17: {
                bG = 2;
                break;
            }
            case 12: {
                bG = bl ? 4 : 3;
                break;
            }
            case 13: {
                bG = bl ? 6 : 5;
                break;
            }
            case 14: {
                bG = bl ? 8 : 7;
                break;
            }
            case 15: {
                bG = bl ? 10 : 9;
                break;
            }
            case 16: {
                bG = 11;
            }
        }
        if (bG < n2) {
            bG = n2;
        }
    }

    private static void w() {
        if (bH != -1) {
            f.c(bH, ak);
        }
    }

    private static void x() {
        if (a != null) {
            if (a[2] != null) {
                h h2 = a[2];
                a[2].d = false;
            }
            if (a[1] != null) {
                h h3 = a[1];
                a[1].d = false;
            }
        }
    }

    private static void y() {
        U = false;
        ab = true;
        at = false;
        f.B();
    }

    private static void z() {
        cj = 11;
        bG = 0;
        U = false;
        ac = true;
        d = "";
        f.B();
    }

    private static void A() {
        try {
            int n2;
            int n3;
            if (aD) {
                return;
            }
            int n4 = 0;
            for (int i2 = 0; i2 < d.length; ++i2) {
                if (d[i2] == null) continue;
                n4 += 12;
                ++n4;
                if (f.d[i2].e == null) continue;
                n4 += f.d[i2].e.length << 2;
            }
            for (int i3 = 0; i3 < c.length; ++i3) {
                if (c[i3] == null) continue;
                n4 += 12;
                if (f.c[i3].e == null) continue;
                n4 += f.c[i3].e.length << 2;
            }
            byte[] byArray = new byte[n4];
            n4 = 0;
            for (n3 = 0; n3 < d.length; ++n3) {
                if (d[n3] == null) continue;
                byArray[n4] = (byte)(f.d[n3].H >>> 24);
                byArray[n4 + 1] = (byte)(f.d[n3].H >>> 16);
                byArray[n4 + 2] = (byte)(f.d[n3].H >>> 8);
                byArray[n4 + 3] = (byte)(f.d[n3].H & 0xFF);
                byArray[n4 += 4] = (byte)(f.d[n3].R >>> 24);
                byArray[n4 + 1] = (byte)(f.d[n3].R >>> 16);
                byArray[n4 + 2] = (byte)(f.d[n3].R >>> 8);
                byArray[n4 + 3] = (byte)(f.d[n3].R & 0xFF);
                byArray[n4 += 4] = (byte)(f.d[n3].Q >>> 24);
                byArray[n4 + 1] = (byte)(f.d[n3].Q >>> 16);
                byArray[n4 + 2] = (byte)(f.d[n3].Q >>> 8);
                byArray[n4 + 3] = (byte)(f.d[n3].Q & 0xFF);
                byArray[n4 += 4] = (byte)(f.d[n3].g ? 1 : 0);
                ++n4;
                if (f.d[n3].e == null) continue;
                n2 = 0;
                while (n2 < f.d[n3].e.length) {
                    byArray[n4] = (byte)(f.d[n3].e[n2] >>> 24);
                    byArray[n4 + 1] = (byte)(f.d[n3].e[n2] >>> 16);
                    byArray[n4 + 2] = (byte)(f.d[n3].e[n2] >>> 8);
                    byArray[n4 + 3] = (byte)(f.d[n3].e[n2] & 0xFF);
                    ++n2;
                    n4 += 4;
                }
            }
            for (n3 = 0; n3 < c.length; ++n3) {
                if (c[n3] == null) continue;
                byArray[n4] = (byte)(f.c[n3].H >>> 24);
                byArray[n4 + 1] = (byte)(f.c[n3].H >>> 16);
                byArray[n4 + 2] = (byte)(f.c[n3].H >>> 8);
                byArray[n4 + 3] = (byte)(f.c[n3].H & 0xFF);
                byArray[n4 += 4] = (byte)(f.c[n3].R >>> 24);
                byArray[n4 + 1] = (byte)(f.c[n3].R >>> 16);
                byArray[n4 + 2] = (byte)(f.c[n3].R >>> 8);
                byArray[n4 + 3] = (byte)(f.c[n3].R & 0xFF);
                byArray[n4 += 4] = (byte)(f.c[n3].Q >>> 24);
                byArray[n4 + 1] = (byte)(f.c[n3].Q >>> 16);
                byArray[n4 + 2] = (byte)(f.c[n3].Q >>> 8);
                byArray[n4 + 3] = (byte)(f.c[n3].Q & 0xFF);
                n4 += 4;
                if (f.c[n3].e == null) continue;
                n2 = 0;
                while (n2 < f.c[n3].e.length) {
                    byArray[n4] = (byte)(f.c[n3].e[n2] >>> 24);
                    byArray[n4 + 1] = (byte)(f.c[n3].e[n2] >>> 16);
                    byArray[n4 + 2] = (byte)(f.c[n3].e[n2] >>> 8);
                    byArray[n4 + 3] = (byte)(f.c[n3].e[n2] & 0xFF);
                    ++n2;
                    n4 += 4;
                }
            }
            f.a("HUHSOD", byArray);
            return;
        }
        catch (Exception exception) {
            g = g + " " + exception;
            return;
        }
    }

    private static void B() {
        try {
            byte[] byArray;
            if (aa && ab || ac) {
                byte[] byArray2 = new byte[592];
                byArray = byArray2;
                byArray2[8] = (byte)cj;
                byArray[173] = (byte)bG;
            } else {
                byArray = c != null ? c : f.a("HUHS");
            }
            byArray[0] = 21;
            byArray[1] = (byte)bs;
            byArray[2] = 0;
            byArray[3] = (byte)g.i;
            byArray[6] = (byte)(U ? 1 : 0);
            byArray[7] = (byte)(at ? 1 : 0);
            if (!(aa && ab || ac || aD || b != 4 && b != 15 && b != 24)) {
                int n2;
                int n3;
                byArray[8] = (byte)cj;
                byArray[13] = (byte)ck;
                byArray[241] = (byte)ax;
                byArray[242] = (byte)aw;
                byArray[14] = (byte)(aH ? 1 : 0);
                byArray[15] = (byte)(aG ? 1 : 0);
                byArray[16] = (byte)(ai ? 1 : 0);
                byArray[17] = (byte)bZ;
                byArray[18] = (byte)bD;
                byArray[173] = (byte)bG;
                byArray[583] = (byte)bB;
                byArray[219] = (byte)d.g;
                byArray[220] = (byte)d.Z;
                byArray[174] = (byte)(aN ? 1 : 0);
                byArray[172] = (byte)(T ? 1 : 0);
                byArray[154] = (byte)(bI >>> 24);
                byArray[155] = (byte)(bI >>> 16);
                byArray[156] = (byte)(bI >>> 8);
                byArray[157] = (byte)(bI & 0xFF);
                byArray[158] = (byte)(bJ >>> 24);
                byArray[159] = (byte)(bJ >>> 16);
                byArray[160] = (byte)(bJ >>> 8);
                byArray[161] = (byte)(bJ & 0xFF);
                byArray[162] = (byte)(ap ? 1 : 0);
                byArray[163] = (byte)(ae ? 1 : 0);
                byArray[164] = (byte)(bv >>> 24);
                byArray[165] = (byte)(bv >>> 16);
                byArray[166] = (byte)(bv >>> 8);
                byArray[167] = (byte)(bv & 0xFF);
                byArray[168] = (byte)(bw >>> 24);
                byArray[169] = (byte)(bw >>> 16);
                byArray[170] = (byte)(bw >>> 8);
                byArray[171] = (byte)(bw & 0xFF);
                byArray[9] = (byte)(cg >>> 24);
                byArray[10] = (byte)(cg >>> 16);
                byArray[11] = (byte)(cg >>> 8);
                byArray[12] = (byte)(cg & 0xFF);
                byArray[150] = (byte)(cd >>> 24);
                byArray[151] = (byte)(cd >>> 16);
                byArray[152] = (byte)(cd >>> 8);
                byArray[153] = (byte)(cd & 0xFF);
                byArray[215] = (byte)(bu >>> 24);
                byArray[216] = (byte)(bu >>> 16);
                byArray[217] = (byte)(bu >>> 8);
                byArray[218] = (byte)(bu & 0xFF);
                byArray[19] = (byte)(bY >>> 24);
                byArray[20] = (byte)(bY >>> 16);
                byArray[21] = (byte)(bY >>> 8);
                byArray[22] = (byte)(bY & 0xFF);
                byArray[221] = (byte)(d.X >>> 24);
                byArray[222] = (byte)(d.X >>> 16);
                byArray[223] = (byte)(d.X >>> 8);
                byArray[224] = (byte)(d.X & 0xFF);
                byArray[233] = (byte)(d.e >>> 24);
                byArray[234] = (byte)(d.e >>> 16);
                byArray[235] = (byte)(d.e >>> 8);
                byArray[236] = (byte)(d.e & 0xFF);
                byArray[237] = (byte)(d.f >>> 24);
                byArray[238] = (byte)(d.f >>> 16);
                byArray[239] = (byte)(d.f >>> 8);
                byArray[240] = (byte)(d.f & 0xFF);
                byArray[579] = (byte)(d.a >>> 24);
                byArray[580] = (byte)(d.a >>> 16);
                byArray[581] = (byte)(d.a >>> 8);
                byArray[582] = (byte)(d.a & 0xFF);
                int n4 = 0;
                n4 = d.a(true);
                byArray[225] = (byte)(n4 >>> 24);
                byArray[226] = (byte)(n4 >>> 16);
                byArray[227] = (byte)(n4 >>> 8);
                byArray[228] = (byte)(n4 & 0xFF);
                n4 = d.a(false);
                byArray[229] = (byte)(n4 >>> 24);
                byArray[230] = (byte)(n4 >>> 16);
                byArray[231] = (byte)(n4 >>> 8);
                byArray[232] = (byte)(n4 & 0xFF);
                for (n3 = 0; n3 < 17; ++n3) {
                    byArray[23 + 4 * n3] = (byte)(N[n3] >>> 24);
                    byArray[23 + 4 * n3 + 1] = (byte)(N[n3] >>> 16);
                    byArray[23 + 4 * n3 + 2] = (byte)(N[n3] >>> 8);
                    byArray[23 + 4 * n3 + 3] = (byte)(N[n3] & 0xFF);
                }
                for (n3 = 0; n3 < 3; ++n3) {
                    for (n2 = 0; n2 < 28; ++n2) {
                        byArray[243 + n3 * 112 + (n2 << 2)] = (byte)(f[n3][n2] >>> 24);
                        byArray[243 + n3 * 112 + (n2 << 2) + 1] = (byte)(f[n3][n2] >>> 16);
                        byArray[243 + n3 * 112 + (n2 << 2) + 2] = (byte)(f[n3][n2] >>> 8);
                        byArray[243 + n3 * 112 + (n2 << 2) + 3] = (byte)(f[n3][n2] & 0xFF);
                    }
                }
                for (n3 = 0; n3 < 6; ++n3) {
                    byArray[106 + n3 * 4] = (byte)(L[n3] >>> 24);
                    byArray[106 + n3 * 4 + 1] = (byte)(L[n3] >>> 16);
                    byArray[106 + n3 * 4 + 2] = (byte)(L[n3] >>> 8);
                    byArray[106 + n3 * 4 + 3] = (byte)(L[n3] & 0xFF);
                }
                for (n3 = 0; n3 < 5; ++n3) {
                    byArray[130 + n3 * 4] = (byte)(Q[n3] >>> 24);
                    byArray[130 + n3 * 4 + 1] = (byte)(Q[n3] >>> 16);
                    byArray[130 + n3 * 4 + 2] = (byte)(Q[n3] >>> 8);
                    byArray[130 + n3 * 4 + 3] = (byte)(Q[n3] & 0xFF);
                }
                for (n3 = 0; n3 < 10; ++n3) {
                    if (P == null) {
                        byArray[175 + n3 * 4] = -1;
                        byArray[175 + n3 * 4 + 1] = -1;
                        byArray[175 + n3 * 4 + 2] = -1;
                        byArray[175 + n3 * 4 + 3] = -1;
                        continue;
                    }
                    byArray[175 + n3 * 4] = (byte)(P[n3] >>> 24);
                    byArray[175 + n3 * 4 + 1] = (byte)(P[n3] >>> 16);
                    byArray[175 + n3 * 4 + 2] = (byte)(P[n3] >>> 8);
                    byArray[175 + n3 * 4 + 3] = (byte)(P[n3] & 0xFF);
                }
                byte[] byArray3 = d.getBytes();
                for (n2 = 0; n2 < 8; ++n2) {
                    byArray[584 + n2] = n2 < byArray3.length ? byArray3[n2] : (byte)0;
                }
                f.a("HUHS", byArray);
                return;
            }
            ab = false;
            ac = false;
            f.a("HUHS", byArray);
        }
        catch (Exception exception) {
            g = g + " " + exception;
        }
    }

    private static void C() {
        try {
            byte[] byArray = f.a("HUHSOD");
            if (byArray == null) {
                return;
            }
            int n2 = 13;
            int n3 = 0;
            while (n3 < 7) {
                if (n3 == 1) {
                    P = (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
                }
                if (n3 == 4) {
                    Q = (byArray[n2] & 0xFF) << 24 | (byArray[n2 + 1] & 0xFF) << 16 | (byArray[n2 + 2] & 0xFF) << 8 | byArray[n2 + 3] & 0xFF;
                }
                ++n3;
                n2 += 4;
            }
            return;
        }
        catch (Exception exception) {
            g = g + " " + exception;
            return;
        }
    }

    private static void D() {
        try {
            int n2;
            int n3;
            byte[] byArray = f.a("HUHSOD");
            if (byArray == null) {
                return;
            }
            int n4 = 0;
            for (n3 = 0; n3 < d.length; ++n3) {
                if (d[n3] == null) continue;
                if (f.d[n3].H != ((byArray[n4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF)) {
                    return;
                }
                f.d[n3].R = (byArray[n4 += 4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                f.d[n3].Q = (byArray[n4 += 4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                f.d[n3].g = byArray[n4 += 4] == 1;
                ++n4;
                if (f.d[n3].e == null) continue;
                n2 = 0;
                while (n2 < f.d[n3].e.length) {
                    f.d[n3].e[n2] = (byArray[n4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                    ++n2;
                    n4 += 4;
                }
            }
            for (n3 = 0; n3 < c.length; ++n3) {
                if (c[n3] == null) continue;
                if (f.c[n3].H != ((byArray[n4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF)) {
                    return;
                }
                f.c[n3].R = (byArray[n4 += 4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                f.c[n3].Q = (byArray[n4 += 4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                n4 += 4;
                if (f.c[n3].e == null) continue;
                n2 = 0;
                while (n2 < f.c[n3].e.length) {
                    f.c[n3].e[n2] = (byArray[n4] & 0xFF) << 24 | (byArray[n4 + 1] & 0xFF) << 16 | (byArray[n4 + 2] & 0xFF) << 8 | byArray[n4 + 3] & 0xFF;
                    ++n2;
                    n4 += 4;
                }
            }
            return;
        }
        catch (Exception exception) {
            g = g + " " + exception;
            return;
        }
    }

    private static void E() {
        try {
            byte[] byArray = c = f.a("HUHS");
            if (c != null && byArray.length == 592 && byArray[0] == 21) {
                int n2;
                bs = byArray[1];
                try {
                    g.c(byArray[3]);
                }
                catch (Exception exception) {
                    g = g + " " + exception;
                }
                bs = r[0];
                U = byArray[6] == 1;
                boolean bl = at = byArray[7] == 1;
                if (!V) {
                    if (aD) {
                        d.g = byArray[219];
                        cj = byArray[8];
                        bG = byArray[173];
                        T = byArray[172] == 1;
                        byte[] byArray2 = new byte[8];
                        for (int i2 = 0; i2 < byArray2.length; ++i2) {
                            byArray2[i2] = byArray[584 + i2];
                        }
                        d = new String(byArray2);
                    }
                    return;
                }
                cj = byArray[8];
                bG = byArray[173];
                ck = byArray[13];
                bZ = byArray[17];
                bD = byArray[18];
                aH = byArray[14] == 1;
                aG = byArray[15] == 1;
                ai = byArray[16] == 1;
                bB = byArray[583];
                T = byArray[172] == 1;
                aN = byArray[174] == 1;
                cg = (byArray[9] & 0xFF) << 24 | (byArray[10] & 0xFF) << 16 | (byArray[11] & 0xFF) << 8 | byArray[12] & 0xFF;
                bu = (byArray[215] & 0xFF) << 24 | (byArray[216] & 0xFF) << 16 | (byArray[217] & 0xFF) << 8 | byArray[218] & 0xFF;
                cd = (byArray[150] & 0xFF) << 24 | (byArray[151] & 0xFF) << 16 | (byArray[152] & 0xFF) << 8 | byArray[153] & 0xFF;
                bY = (byArray[19] & 0xFF) << 24 | (byArray[20] & 0xFF) << 16 | (byArray[21] & 0xFF) << 8 | byArray[22] & 0xFF;
                bI = (byArray[154] & 0xFF) << 24 | (byArray[155] & 0xFF) << 16 | (byArray[156] & 0xFF) << 8 | byArray[157] & 0xFF;
                if (a != null && a[23] != null) {
                    if (bI > 1000) {
                        a[23].a(67, -1);
                    } else if (bI > 0) {
                        a[23].a(68, -1);
                    }
                }
                bJ = (byArray[158] & 0xFF) << 24 | (byArray[159] & 0xFF) << 16 | (byArray[160] & 0xFF) << 8 | byArray[161] & 0xFF;
                ap = byArray[162] == 1;
                ae = byArray[163] == 1;
                bv = (byArray[164] & 0xFF) << 24 | (byArray[165] & 0xFF) << 16 | (byArray[166] & 0xFF) << 8 | byArray[167] & 0xFF;
                bw = (byArray[168] & 0xFF) << 24 | (byArray[169] & 0xFF) << 16 | (byArray[170] & 0xFF) << 8 | byArray[171] & 0xFF;
                d.Z = byArray[220];
                d.g = byArray[219];
                d.X = d.Y = (byArray[221] & 0xFF) << 24 | (byArray[222] & 0xFF) << 16 | (byArray[223] & 0xFF) << 8 | byArray[224] & 0xFF;
                d.e = (byArray[233] & 0xFF) << 24 | (byArray[234] & 0xFF) << 16 | (byArray[235] & 0xFF) << 8 | byArray[236] & 0xFF;
                d.f = (byArray[237] & 0xFF) << 24 | (byArray[238] & 0xFF) << 16 | (byArray[239] & 0xFF) << 8 | byArray[240] & 0xFF;
                d.a = (byArray[579] & 0xFF) << 24 | (byArray[580] & 0xFF) << 16 | (byArray[581] & 0xFF) << 8 | byArray[582] & 0xFF;
                byte[] byArray3 = new byte[8];
                for (n2 = 0; n2 < byArray3.length; ++n2) {
                    byArray3[n2] = byArray[584 + n2];
                }
                d = new String(byArray3);
                if (b != 4 || f != 1) {
                    return;
                }
                d.a((byArray[225] & 0xFF) << 24 | (byArray[226] & 0xFF) << 16 | (byArray[227] & 0xFF) << 8 | byArray[228] & 0xFF, true);
                d.a((byArray[229] & 0xFF) << 24 | (byArray[230] & 0xFF) << 16 | (byArray[231] & 0xFF) << 8 | byArray[232] & 0xFF, false);
                for (n2 = 0; n2 < 17; ++n2) {
                    f.N[n2] = (byArray[23 + 4 * n2] & 0xFF) << 24 | (byArray[23 + 4 * n2 + 1] & 0xFF) << 16 | (byArray[23 + 4 * n2 + 2] & 0xFF) << 8 | byArray[23 + 4 * n2 + 3] & 0xFF;
                }
                ax = byArray[241];
                aw = byArray[242];
                for (n2 = 0; n2 < 3; ++n2) {
                    for (int i3 = 0; i3 < 28; ++i3) {
                        f.f[n2][i3] = (byArray[243 + n2 * 112 + (i3 << 2)] & 0xFF) << 24 | (byArray[243 + n2 * 112 + (i3 << 2) + 1] & 0xFF) << 16 | (byArray[243 + n2 * 112 + (i3 << 2) + 2] & 0xFF) << 8 | byArray[243 + n2 * 112 + (i3 << 2) + 3] & 0xFF;
                    }
                }
                for (n2 = 0; n2 < 6; ++n2) {
                    f.L[n2] = (byArray[106 + n2 * 4] & 0xFF) << 24 | (byArray[106 + n2 * 4 + 1] & 0xFF) << 16 | (byArray[106 + n2 * 4 + 2] & 0xFF) << 8 | byArray[106 + n2 * 4 + 3] & 0xFF;
                }
                for (n2 = 0; n2 < 5; ++n2) {
                    f.Q[n2] = (byArray[130 + n2 * 4] & 0xFF) << 24 | (byArray[130 + n2 * 4 + 1] & 0xFF) << 16 | (byArray[130 + n2 * 4 + 2] & 0xFF) << 8 | byArray[130 + n2 * 4 + 3] & 0xFF;
                }
                P = new int[10];
                for (n2 = 0; n2 < 10; ++n2) {
                    f.P[n2] = (byArray[175 + n2 * 4] & 0xFF) << 24 | (byArray[175 + n2 * 4 + 1] & 0xFF) << 16 | (byArray[175 + n2 * 4 + 2] & 0xFF) << 8 | byArray[175 + n2 * 4 + 3] & 0xFF;
                }
                if (P[0] == -1) {
                    P = null;
                }
                return;
            }
            aa = true;
            f.y();
        }
        catch (Exception exception) {
            g = g + " " + exception;
        }
    }

    private static void a(boolean bl, boolean bl2) {
        int n2 = cj - 11;
        if (bl) {
            if (n2 == 0) {
                f.a.o = 12;
                f.b.o = 11;
                return;
            }
            if (n2 == 1) {
                f.a.o = 0;
                f.b.o = 0;
                return;
            }
            if (n2 == 6) {
                f.a.o = 49;
                f.b.o = 47;
                return;
            }
            f.a.o = 0;
            f.b.o = 0;
            return;
        }
        cg = 0;
        cd = 0;
        bu = 0;
        d.Z = n2;
        d.Y = 0;
        d.X = 0;
        if (bl2) {
            if (d.Z > 0) {
                d.X = d.f[d.Z - 1];
                d.Y = d.f[d.Z - 1];
            }
            d.c(0);
            if (n2 > 0 || ai) {
                f.g(8);
                f.g(1);
                f.g(5);
                f.g(6);
                f.g(9);
                f.g(10);
                f.g(11);
            }
            if (n2 > 0) {
                f.g(4);
                f.g(2);
                if (d.g == 0) {
                    f.g(3);
                    f.g(0);
                } else {
                    f.g(12);
                    f.g(7);
                }
            }
            if (n2 > 1 && n2 < 6 || n2 == 1 && ai) {
                if (d.g == 0) {
                    f.g(12);
                    return;
                }
                f.g(3);
            }
        }
    }

    private static void a(int n2, int n3, String string, int n4, int n5, int n6) {
        a[n2].c(n3);
        int n7 = string != null ? string.indexOf("\\[") : -1;
        int n8 = a[n2].a(' ');
        int n9 = n8 << 8;
        if (n7 == -1 || n9 <= 0) {
            int n10 = n6;
            int n11 = n5;
            int n12 = n4;
            String string2 = string;
            Graphics graphics = b;
            h h2 = a[n2];
            h2.a(graphics, string2, n12, n11, n10, true);
            return;
        }
        f.a(a[n2], b, string, n4, n5, n6);
    }

    private static void F() {
        if (d.a() || b == 21 || av == 1) {
            return;
        }
        h h2 = a[3];
        boolean bl = h2.d;
        h h3 = a[2];
        a[2].d = true;
        a[2].c(4);
        int n2 = cx - 1;
        String string = f.d(785);
        Graphics graphics = b;
        h h4 = a[2];
        h4.a(graphics, string, 5, n2, 36, true);
        boolean bl2 = bl;
        h h5 = a[2];
        a[2].d = bl2;
    }

    private static void G() {
        b.setColor(0);
        int n2 = bx + 2;
        int n3 = cw;
        f.c(b, 0, 49, n3, n2);
        int n4 = 0x101070;
        b.setColor(n4);
        int n5 = bx;
        int n6 = cw;
        f.c(b, 0, 50, n6, n5);
        if (bx == 20 && h != null) {
            f.a(1, 4, h, by, 60, 6);
        }
    }

    private static void H() {
        int n2 = 15323593;
        int n3 = 10999012;
        int n4 = 0xFFFFFF;
        int n5 = 9746124;
        int n6 = cw / 32 + 1;
        int n7 = cx / 32 + 1;
        int n8 = 0;
        int n9 = 0;
        for (int i2 = 0; i2 < n7; ++i2) {
            n8 = 0;
            int n10 = n2;
            n2 = n3;
            n3 = n10;
            n10 = n4;
            n4 = n5;
            n5 = n10;
            for (int i3 = 0; i3 < n6; ++i3) {
                int n11 = i3 % 2 == 0 ? n2 : n3;
                b.setColor(n11);
                int n12 = n9;
                int n13 = n8;
                f.c(b, n13, n12, 32, 32);
                int n14 = i3 % 2 == 0 ? n4 : n5;
                b.setColor(n14);
                f.b(n8 + 1, n9 + 1, 29, 30);
                n8 += 32;
            }
            n9 += 32;
        }
    }

    private static void I() {
        if (p) {
            if (q) {
                f.H();
                b.setClip(0, 193, 176, 15);
                f.p();
                q = false;
            } else {
                b.setClip(0, 0, 176, 193);
                f.H();
            }
        } else {
            b.setClip(0, 0, 176, 208);
            f.H();
        }
        if (!ag) {
            b.setColor(0xFFFFFF);
            b.fillRect(0, 52, 176, bm);
            b.setClip(0, 52, 176, bm);
            a[2].c(0);
            R = f.a(b, bo, 52, bm);
            b.setClip(0, 0, 176, 208);
            return;
        }
        int n2 = bR;
        Graphics graphics = b;
        h h2 = a[9];
        h2.a(graphics, 158, n2, 110, 0, 0, 0);
        if (bQ >= 1) {
            int n3 = cw >> 1;
            g g2 = a[20];
            a[20].a = n3;
            g2.b = 255;
            a[20].b();
            if (a[20].a()) {
                f.a(2, 5, f.d(207) + " " + d.Z, cw >> 1, 255, 3);
                f.a(2, 4, f.d(207) + " " + d.Z, cw >> 1, 255, 3);
            }
        }
        a[2].c(4);
        int n4 = 12 + bR;
        String string = "A+";
        Graphics graphics2 = b;
        h h3 = a[2];
        h3.a(graphics2, string, n4, 64, 40, true);
        int n5 = 32 + bR;
        String string2 = "A";
        Graphics graphics3 = b;
        h h4 = a[2];
        h4.a(graphics3, string2, n5, 83, 40, true);
        int n6 = 52 + bR;
        String string3 = "B";
        Graphics graphics4 = b;
        h h5 = a[2];
        h5.a(graphics4, string3, n6, 102, 40, true);
        int n7 = 72 + bR;
        String string4 = "C";
        Graphics graphics5 = b;
        h h6 = a[2];
        h6.a(graphics5, string4, n7, 121, 40, true);
        int n8 = 92 + bR;
        String string5 = "D";
        Graphics graphics6 = b;
        h h7 = a[2];
        h7.a(graphics6, string5, n8, 140, 40, true);
        int n9 = 112 + bR;
        String string6 = "F";
        Graphics graphics7 = b;
        h h8 = a[2];
        h8.a(graphics7, string6, n9, 159, 40, true);
        int n10 = f.d.T - 0;
        int n11 = f.d.S - 0 - 7;
        g g3 = f.d.a;
        f.d.a.a = n11;
        g3.b = n10;
        f.d.a.b();
        if (bQ >= 4) {
            f.a(1, 0, f.d(208), cw >> 1, 42, 3);
        }
    }

    private static void e(int n2, int n3) {
        int n4 = (cw >> 1) * (1200 - n2) / 1200;
        int n5 = cx;
        int n6 = n3;
        b.setColor(n6);
        int n7 = n5;
        int n8 = n4;
        f.c(b, 0, 0, n8, n7);
        int n9 = n5;
        int n10 = n4;
        int n11 = cw - n4;
        f.c(b, n11, 0, n10, n9);
    }

    public static void b(int n2) {
        f.h(n2);
    }

    private static void c(int n2, boolean bl) {
        bH = n2;
        ak = bl;
        f.h(n2);
    }

    private static void h(int n2) {
        if (r && n2 != -1) {
            a.a(n2, false);
        }
    }

    private static void J() {
        a.a();
    }

    private static void K() {
        ak = false;
        bH = -1;
        f.J();
        f.J();
    }

    private static void L() {
        if (bt > 0) {
            --bt;
            return;
        }
        if (S && !ax) {
            return;
        }
        int n2 = cx - 30;
        int n3 = cw;
        f.b(b, 0, 30, n3, n2);
        switch (bL) {
            case 0: {
                if ((i[ap + 0] & 0xFF) != 155 || d || ax || (i[ap + 0] & 0xFF) == 155 && av != 1) {
                    d.g();
                    if (a != 12) {
                        d = false;
                    }
                    ax = false;
                    v = true;
                }
                if (Z || ad) break;
                f.F();
                break;
            }
            case 27: {
                f.I();
                break;
            }
            case 6: {
                d.g();
                break;
            }
            case 2: {
                d.g();
                if (!aB) break;
                f.a(f.f.N, f.f.b, f.f.O, f.f.G, f.b());
                break;
            }
            case 3: {
                d.g();
                break;
            }
            case 5: {
                d.g();
                int n4 = cx;
                int n5 = cw;
                f.b(b, 0, 0, n5, n4);
                d.b[2].o = 2;
                Graphics graphics = b;
                h h2 = d.b[2];
                h2.a(graphics, 0, 120, 120, 0, 0, 0);
                break;
            }
            case 1: {
                if (!c) break;
                d.g();
                if (aG != 2) {
                    f.F();
                }
                f.a(f.f.N, f.f.b, f.f.O, f.f.G, f.b());
                break;
            }
            case 7: {
                if (v) {
                    d.g();
                    v = false;
                }
                if (d) {
                    int n6 = cw;
                    f.b(b, 0, 30, n6, 48);
                    d.g();
                    d = false;
                }
                if (c) {
                    int n7 = cx - 78;
                    int n8 = cw;
                    f.b(b, 0, 78, n8, n7);
                    f.Q();
                    break;
                }
                int n9 = (cw >> 1) - 30;
                f.b(b, n9, 189, 60, 20);
                f.a(1, 0, f.d(38), cw >> 1, 199, 3);
                break;
            }
            case 8: {
                d.g();
                f.B(d.aa >= d.ad ? -1 : 955);
                v = true;
                d = true;
                break;
            }
            case 9: {
                g g2 = a[18];
                if (g2.d == 0) {
                    d.g();
                    a[18].b();
                    break;
                }
                g g3 = a[18];
                if (g3.d == 1) {
                    a[18].b();
                    g g4 = a[19];
                    g4.a.c(d.c(f.d.L, f.d.e[1]));
                    g g5 = a[19];
                    a[19].a.o = f.d.e[1];
                    int n10 = cw >> 1;
                    g g6 = a[19];
                    a[19].a = n10;
                    g6.b = 131;
                    a[19].b();
                    String string = f.d(170);
                    f.a(3, 4, string.toUpperCase(), cw >> 1, 62, 3);
                    String string2 = f.d(170);
                    String string3 = string2.toUpperCase();
                    h h3 = a[3];
                    h3.a(string3, null);
                    int n11 = (h.e >> 1) + 12;
                    int n12 = (cw >> 1) - n11;
                    Graphics graphics = b;
                    h h4 = a[9];
                    h4.a(graphics, 59, n12, 62, 0, 0, 0);
                    int n13 = (cw >> 1) + n11;
                    Graphics graphics2 = b;
                    h h5 = a[9];
                    h5.a(graphics2, 59, n13, 62, 0, 0, 0);
                    f.a(2, 4, f.d(169) + " " + (d.Z + 1), cw >> 1, 151, 3);
                    int n14 = 1684 + d.Z;
                    f.a(2, 4, f.a(f.d(n14)), cw >> 1, 151 + f.a[2].h + f.a[2].g, 3);
                    if (bP <= 2000) break;
                    bP = 2000;
                    if ((System.currentTimeMillis() & 0x100L) == 0L) break;
                    String string4 = f.d(38);
                    f.a(3, 0, string4.toUpperCase(), cw >> 1, cx, 33);
                    break;
                }
                g g7 = a[18];
                if (g7.d != 2) break;
                d.g();
                a[18].b();
                cO &= 0xFFFFF21F;
            }
        }
        if (w || ax || bd > 0 || d.K >= 0 || h != null || d.X != d.Y || b == 12 || b == 13 || b == 23 || b == 24) {
            int n15 = cw;
            f.b(b, 0, 0, n15, 30);
            int n16 = 0x99CCFF;
            b.setColor(n16);
            int n17 = cw;
            f.c(b, 0, 0, n17, 30);
            if (h != null) {
                int n18 = cx;
                int n19 = cw;
                f.b(b, 0, 0, n19, n18);
            }
            f.ac();
            w = false;
            int n20 = cx;
            int n21 = cw;
            f.b(b, 0, 30, n21, n20);
        }
        int n22 = cx;
        int n23 = cw;
        f.b(b, 0, 0, n23, n22);
        f.O();
        if (bX > 0) {
            boolean bl = as = !as;
            if (as) {
                int n24 = 0xFFFFFF;
                b.setColor(n24);
                int n25 = cx;
                int n26 = cw;
                f.c(b, 0, 0, n26, n25);
                --bX;
            }
        }
        if (bL == 0) {
            g g8 = a[22];
            if (g8.a != null) {
                a[22].b();
            }
        }
        if (aF) {
            b.setColor(0);
            int n27 = cx;
            int n28 = cw;
            f.c(b, 0, 0, n28, n27);
        }
    }

    private static void M() {
        boolean bl = false;
        if ((ci += cz) >= 66) {
            ci %= 66;
            bl = true;
        }
        int n2 = f.p();
        switch (bL) {
            case 0: {
                if (bl) {
                    f.X();
                }
                d.f();
                d.m();
                g g2 = a[22];
                if (g2.a == null) break;
                a[22].b(cz);
                if (!a[22].a() || d.X != d.Y) break;
                a[22].a();
                break;
            }
            case 27: {
                f.V();
                break;
            }
            case 6: {
                if (!bl) break;
                f.X();
                break;
            }
            case 2: {
                f.a(-2, 5, false);
                if (bl) {
                    f.X();
                    f.Y();
                }
                if (n2 != 18) break;
                ah = true;
                break;
            }
            case 3: {
                if (!bl) break;
                f.Z();
                break;
            }
            case 5: {
                if (!bl) break;
                f.X();
                break;
            }
            case 1: {
                if (f.c(11) && !c) {
                    c = true;
                }
                f.i(f.b());
                d.f();
                break;
            }
            case 7: {
                f.i(1);
                f.P();
                d.o();
                break;
            }
            case 8: {
                if (!f.j()) break;
                if (d.aa >= d.ad) {
                    f.c(0);
                    break;
                }
                f.c(7);
                break;
            }
            case 9: {
                g g3 = a[18];
                if (g3.d == 0) {
                    d.f();
                    a[18].b(cz);
                    if (!a[18].a()) break;
                    a[18].a(1, -1);
                    bP = 0;
                    break;
                }
                g g4 = a[18];
                if (g4.d == 1) {
                    a[18].b(cz);
                    a[19].b(cz);
                    if (!f.c(5) && !f.c(11)) break;
                    a[18].a(2, 1);
                    break;
                }
                g g5 = a[18];
                if (g5.d != 2) break;
                d.f();
                a[18].b(cz);
                if (!a[18].a()) break;
                f.c(bM);
                if (++d.Z == 18) {
                    f.t(20);
                }
                w = true;
            }
        }
        d.b(1);
        if (bL != 2) {
            f.ay();
        }
        f.ab();
        f.N();
        bP += cz;
    }

    private static void N() {
        if (bO == 0) {
            return;
        }
        if (!Z) {
            H += cz < 200 ? cz : 200;
        }
        d.a(0, d);
        switch (bO) {
            case 6: {
                if (H <= 1200) break;
                H = 0;
                if (aE) {
                    bO = 0;
                    aE = false;
                    aF = true;
                    return;
                }
                f.c(bN);
                bO = 5;
                return;
            }
            case 5: {
                if (H <= 1200) break;
                aE = false;
                aF = false;
                bO = 0;
                bN = -1;
                return;
            }
            case 2: 
            case 4: 
            case 8: {
                if ((G += 3) > 255) {
                    G = 0;
                }
                if (H <= 1200) break;
                H = 0;
                if (aE) {
                    bO = 0;
                    aE = false;
                    aF = true;
                    return;
                }
                f.c(bN);
                if (bO == 8) {
                    bO = 7;
                    return;
                }
                if (bO == 2) {
                    bO = 1;
                    return;
                }
                if (bO != 4) break;
                bO = 3;
                return;
            }
            case 1: 
            case 3: 
            case 7: {
                if ((G += 3) > 255) {
                    G = 0;
                }
                aF = false;
                aE = false;
                if (H <= 1200) break;
                bO = 0;
                bN = -1;
            }
        }
    }

    private static void O() {
        if (bO == 0) {
            return;
        }
        switch (bO) {
            case 2: 
            case 4: 
            case 6: 
            case 8: {
                int n2 = f.a(f.b(1200 - H, 1200) * 5000);
                int n3 = cx;
                int n4 = cw;
                f.b(b, 0, 0, n4, n3);
                f.e(n2, 0);
                return;
            }
            case 1: 
            case 3: 
            case 5: 
            case 7: {
                int n5 = f.a(f.b(H, 1200) * 5000);
                int n6 = cx;
                int n7 = cw;
                f.b(b, 0, 0, n7, n6);
                f.e(n5, 0);
            }
        }
    }

    private static void f(int n2, int n3) {
        if (n3 == 0 || bN != -1) {
            return;
        }
        bN = n2;
        bO = n3;
        H = 0;
    }

    public static final void c(int n2) {
        if (n2 != 3 && bL != n2) {
            bM = bL;
        }
        w = true;
        ah = false;
        switch (bL) {
            case 2: 
            case 3: {
                if (ch <= 0 && ar <= 0 && f.m() == 0) {
                    aM = true;
                    aG = false;
                    aH = false;
                    ai = false;
                    f.B();
                    f.A();
                }
                f.a(-2, -1, false);
                break;
            }
            case 0: {
                if (n2 == 0) {
                    int n3 = d.e;
                    f.d.R = n3 << 8;
                    int n4 = d.f;
                    f.d.Q = n4 << 8;
                }
                if (bZ <= 0) break;
                f = 4;
                g = 15;
                f.a(4);
                break;
            }
            case 7: {
                bd = 0;
                bK = 0;
                ao = false;
                f.J();
                aG = 0;
                if (d.aa < d.ad) break;
                break;
            }
            case 1: {
                break;
            }
            case 9: {
                f.a[18] = null;
                f.a[19] = null;
            }
        }
        switch (n2) {
            case 2: {
                f.a(-2, 5, false);
                f.n(0);
                break;
            }
            case 0: {
                f.n(2);
                ah = false;
                break;
            }
            case 27: {
                bO = 0;
                X = 0;
                f.T();
                f.J();
                f.h(0);
                break;
            }
            case 6: {
                break;
            }
            case 1: {
                f.a(-2, -1, false);
                aA = bL == 2;
                if (aG == 0) {
                    f.b(-1);
                    aG = 3;
                }
                if (aG == 3 && f != null) {
                    a[4].a(c[aG][f.b()], 1);
                }
                a[2].c(0);
                f.a(a[2], c, aM, 69);
                c = f.a(a[2], c);
                try {
                    f.a(h.a, 0, c, 0, 1000);
                }
                catch (Exception exception) {}
                aE = 69 / (f.a[2].h + f.a[2].g);
                aC = (c[0] - 1) / aE + 1;
                aD = 0;
                f.n(3);
                break;
            }
            case 7: {
                f.c(1, true);
                aG = 3;
                a[4].a(c[aG][d.b()], 1);
                d.n();
                bK = 0;
                an = true;
                if (F[aS] == 17) {
                    x = true;
                }
                a = a[aS];
                a.b(aT);
                a.a(0, d.aa);
                aW = 3;
                L = true;
                N = false;
                ba = 0;
                bb = 0;
                bc = 0;
                aX = a.b(13);
                be = a.a(1, d.g);
                aY = -1;
                f.n(4);
                break;
            }
            case 8: {
                f.ar();
                break;
            }
            case 9: {
                f.n(0);
                f.c(5, false);
                f.a[18] = new g(a[17], cw >> 1, cx >> 1);
                a[18].a(0, 1);
                f.a[19] = new g(d.b[f.d.L], cw >> 1, cx >> 1);
                a[19].a(40, 1);
            }
        }
        bP = 0;
        bL = n2;
        f.aL();
    }

    private static void i(int n2) {
        block7: {
            block9: {
                block8: {
                    block6: {
                        aB = false;
                        if (aG != 3 || !a[4].a()) break block6;
                        aG = 2;
                        a[4].a(c[aG][n2], 1);
                        break block7;
                    }
                    if (aG != 1) break block8;
                    g g2 = a[4];
                    if (g2.d == c[aG][n2]) break block8;
                    a[4].a(c[aG][n2], 1);
                    break block7;
                }
                if (aG != 1 || !a[4].a()) break block9;
                aG = 0;
                c = null;
                aF = -1;
                f = null;
                if (bL != 1) break block7;
                f.c(bM);
                aA = false;
                break block7;
            }
            if (bL == 1 && (av != 1 || aA) && (f.c(5) || f.c(11)) && !I) {
                if (aD != aC - 1) {
                    ++aD;
                } else {
                    int n3;
                    int[] nArray;
                    if (aG == 2) {
                        aG = 1;
                        f.b(-1);
                    }
                    if (b == 15 && (nArray = f.a(n3 = V + U - 1)) != null) {
                        for (int i2 = 0; i2 < nArray.length; ++i2) {
                            if (nArray[i2] != 60) continue;
                            aB = true;
                            c = null;
                            aF = -1;
                            f = null;
                            f.c(bM);
                            aA = false;
                            aG = 2;
                            break;
                        }
                    }
                }
            }
        }
        a[4].b(cz);
    }

    private static void a(int n2, g g2, int n3, int n4, int n5) {
        int n6;
        a[4].b();
        if (c != null && aG == 2) {
            int n7 = aD * aE;
            n6 = aE;
            short s = c[0];
            if (n7 + n6 > s) {
                n6 = s - n7;
            }
            int n8 = 0;
            int n9 = 0;
            int n10 = aJ + aI;
            int n11 = 0;
            if (bf == 1 && H) {
                n11 = 16;
                n8 = aK;
                n9 = aK;
            } else {
                n11 = 2;
                n8 = 174 - ((n10 * (n6 - 1) >> 1) + (n10 >> 1));
                n9 = 174;
            }
            f.b(b, 6, 139, 158, 71);
            if (bf == 1) {
                int n12 = 8836863;
                b.setColor(n12);
                if (bg == 0) {
                    if (Z >= aH && aH >= 0) {
                        int n13 = bh;
                        int n14 = n8 - 0;
                        f.c(b, 6, n14, 158, n13);
                    }
                    int n15 = n8 + 1 - 0;
                    Graphics graphics = b;
                    h h2 = a[9];
                    h2.a(graphics, 10, 10, n15, 0, 0, 0);
                    int n16 = n8 + bh + 1 - 0;
                    Graphics graphics2 = b;
                    h h3 = a[9];
                    h3.a(graphics2, 11, 10, n16, 0, 0, 0);
                } else {
                    if (Z >= aH && aH >= 0) {
                        int n17 = bi + 0;
                        int n18 = n8 + bh - 0;
                        f.c(b, 6, n18, 158, n17);
                    }
                    int n19 = n8 + 1 - 0;
                    Graphics graphics = b;
                    h h4 = a[9];
                    h4.a(graphics, 11, 10, n19, 0, 0, 0);
                    int n20 = n8 + bh + 1 - 0;
                    Graphics graphics3 = b;
                    h h5 = a[9];
                    h5.a(graphics3, 10, 10, n20, 0, 0, 0);
                }
            }
            f.a(a[2], b, c, c, aL + 0, n9, aD * aE, aE, 4 | n11, -1, false);
            int n21 = cx;
            int n22 = cw;
            f.b(b, 0, 0, n22, n21);
            if (b == 15) {
                int n23 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
                Graphics graphics = b;
                h h6 = a[9];
                h6.a(graphics, n23, 174, 196, 0, 0, 0);
            }
            if (bf == 1 && H) {
                if (bg == 1) {
                    int n24 = cw >> 1;
                    g g3 = a[9];
                    a[9].a = n24;
                    g3.b = 135;
                    a[9].a(3);
                    a[9].b();
                    a[9].a(0);
                }
                if (bg == 0) {
                    int n25 = cw >> 1;
                    g g4 = a[9];
                    a[9].a = n25;
                    g4.b = 214;
                    a[9].b();
                }
            }
        }
        if (g2 != null) {
            int n26 = cw;
            f.b(b, 0, 0, n26, 166);
            n6 = 0;
            if (d.g == 1 && b == 15 && (n2 == 7 || n2 == 0)) {
                n6 = 1;
            }
            g g5 = g2;
            g5.a.c(0);
            g g6 = g2;
            int n27 = n6;
            int n28 = g2.b + -18;
            int n29 = g2.a;
            int n30 = n3;
            Graphics graphics = b;
            h h7 = g6.a;
            h7.a(graphics, n30, n29, n28, n27, 0, 0);
            int n31 = cx;
            int n32 = cw;
            f.b(b, 0, 0, n32, n31);
            if (aG == 2 && !I) {
                int n33 = 563 + n2;
                String string = f.a(f.d(n33));
                String string2 = f.d(167);
                if (b == 15 && string2 != null) {
                    string = string + string2;
                }
                f.a(3, 0, string, n4 == 15 ? 171 : 5, 147, (n4 == 15 ? 8 : 4) | 0x20);
                return;
            }
        } else if (aG == 2) {
            n6 = 563 + n2;
            if (n2 > 13 && n2 < 34 && n5 == 1) {
                n6 += 36;
            }
            int n34 = n6;
            String string = f.a(f.d(n34));
            String string3 = f.d(167);
            if (string3 != null) {
                string = string + string3;
            }
            f.a(3, 0, string, 5, 147, 36);
            if (bf == 1) {
                c = true;
                return;
            }
            c = false;
        }
    }

    private static void P() {
        int n2;
        int n3;
        Object object;
        if (f.c(5) || f.c(11)) {
            c = true;
            if (aW == 0) {
                aW = 3;
                if (a.b() > 0) {
                    aW = 1;
                } else {
                    L = true;
                }
            } else if (aW == 2) {
                object = a.a(7);
                if (object[H[aV]] < 0) {
                    ++ba;
                    String string = f.d(1705);
                    e = string.toUpperCase();
                } else {
                    n3 = a.b();
                    for (n2 = 0; n2 < n3; ++n2) {
                        if (object[n2] > object[H[aV]]) {
                            ++bb;
                            String string = f.d(1704);
                            e = string.toUpperCase();
                            break;
                        }
                        if (n2 != n3 - 1) continue;
                        ++bc;
                        String string = f.d(1706);
                        e = string.toUpperCase();
                    }
                }
                bd = 1500;
                L = true;
                aW = 3;
                a.b(H[aV]);
            }
        } else if (f.c(3) || f.c(10)) {
            c = true;
            if (aW == 2) {
                aW = 3;
            }
        } else if (f.c(4) || f.c(12)) {
            c = true;
            if (a.b() > 0 && aW == 0) {
                aW = 1;
            }
        } else if (aV > 0 && (f.c(1) || f.c(8))) {
            c = true;
            if (!M && aW == 2) {
                a.d(H[--aV]);
                if (H) {
                    object = f.a(f.b(G[H[aV]]));
                    object = f.a(a[1], (String)object, cw - 15 - 25);
                    f.a(a[1], (String)object);
                    aP = 0;
                    if ((aN += h.f + 6) > 98) {
                        aN = 98;
                    }
                }
            }
        } else if (aV < a.b() - 1 && (f.c(2) || f.c(14))) {
            c = true;
            if (!M && aW == 2) {
                a.d(H[++aV]);
                if (H) {
                    object = f.a(f.b(G[H[aV - 1]]));
                    object = f.a(a[1], (String)object, cw - 15 - 25);
                    f.a(a[1], (String)object);
                    aN -= h.f + 6;
                    aP = 0;
                }
            }
        }
        if (aW == 0) {
            a[9].b(cz);
            if ((aO -= cz) < 0) {
                aO = 0;
            }
        } else if (aW == 1) {
            aW = 2;
            aO = 2000;
            aN = 98;
            aK = 98;
            K = false;
            an = true;
            aV = 0;
        } else if (aW == 2) {
            a[9].b(cz);
            if ((aO -= cz) < 0) {
                aO = 0;
            }
            if (H && (aK = aN) != aN) {
                if ((aP += cz) > 1000) {
                    aP = 1000;
                } else {
                    c = true;
                }
                int n4 = aN - aK < 0 ? -1 : 1;
                int n5 = aP;
                n3 = f.a((n5 << 8) / 1000 * (aN - aK));
                if (n4 != (aN - (aK += n3 != 0 ? n3 : n4) < 0 ? -1 : 1)) {
                    aK = aN;
                }
            }
        } else if (aW == 3) {
            aW = 0;
            aO = 2000;
            K = false;
            an = true;
        }
        if (!K) {
            boolean bl = a.a();
            if (bl || a.b() > 0) {
                if (aW == 0 || aW == 3) {
                    if (!N && bl) {
                        m.b = Integer.MIN_VALUE;
                        m.c = Integer.MAX_VALUE;
                        a.a(0, d.aa);
                        a.a(0, 7, ((j)f.a).a, false);
                        if (m.b < d.ad) {
                            d.aa = 0;
                            N = true;
                            String string = f.d(1707);
                            e = string.toUpperCase();
                            ((j)f.a).a = aT + 1;
                            a.b(aT + 1);
                            bl = a.a();
                        } else {
                            bl = false;
                        }
                    }
                    if (!bl) {
                        a.b();
                    }
                    f = f.a(f.b(a.b(21)));
                    c = f.b(a.a());
                    c = f.a(c);
                } else if (aW == 2 || aW == 1) {
                    int n6;
                    f = f.a(f.b(a.b(21)));
                    G = a.a(4);
                    n3 = a.b();
                    if (L && n3 > 0) {
                        L = false;
                        for (n2 = 0; n2 < n3; ++n2) {
                            f.H[n2] = n2;
                        }
                        for (n2 = 0; n2 < n3; ++n2) {
                            n6 = f.a(0, n3);
                            int n7 = H[n6];
                            f.H[n6] = H[n2];
                            f.H[n2] = n7;
                        }
                    }
                    String string = null;
                    aZ = 0;
                    for (n6 = 0; n6 < n3; ++n6) {
                        string = f.b(G[H[n6]]);
                        string = f.a(string);
                        string = f.a(a[1], string, cw - 15 - 25);
                        f.a(a[1], string);
                        aZ += h.f;
                        if (n6 == n3 - 1) continue;
                        aZ += 6;
                    }
                    if (98 + aZ > 188) {
                        H = true;
                    } else {
                        H = false;
                        aK += 90 - aZ >> 1;
                    }
                    a.d(H[aV]);
                }
                aX = a.b(13);
            } else if (b == 22) {
                i = false;
                f.n(0);
            } else {
                al = true;
                f.c(8);
                if (d.aa >= d.ad) {
                    f.c(5, false);
                    a = null;
                } else {
                    f.c(4, false);
                }
            }
            K = true;
        }
    }

    private static void Q() {
        String string;
        int n2 = a.a(17, d.g);
        int n3 = aX == 0 ? 0 : 2;
        int n4 = n2 == 99 || n2 == be ? 0 : 1;
        int n5 = (cx >> 1) + -20 + 0;
        int n6 = cw >> 1;
        int n7 = n3 + n4;
        Graphics graphics = b;
        h h2 = a[21];
        h2.a(graphics, n7, n6, n5, 0, 0, 0);
        if (aY == -1 || (aY == 99 || aY == be) && (n2 == 99 || n2 == be)) {
            aY = n2;
        }
        int n8 = a.a(17, d.g);
        String string2 = f.d(167);
        h h3 = a[3];
        a[3].d = false;
        b.setColor(0xFFFFFF);
        if (n8 > 90) {
            string = null;
            string = d.g == 0 ? f.a(f.d(570)) : f.a(f.d(563));
            if (string2 != null) {
                string = string + string2;
            }
            String string3 = string;
            h h4 = a[3];
            h4.a(string3, null);
            f.a(3, 3, string, 8, 92, 36);
        } else {
            int n9 = 563 + n8;
            string = f.a(f.d(n9));
            if (string2 != null) {
                string = string + string2;
            }
            String string4 = string;
            h h5 = a[3];
            h5.a(string4, null);
            f.a(3, 3, string, 8, 92, 36);
        }
        h h6 = a[1];
        a[1].d = false;
        if (aW == 0) {
            f.b(b, 8, 108, 164, 138);
            if (c != null) {
                c = false;
                string = f.a(a[1], c, cw - 50);
                f.a(1, 0, string, (cw >> 1) - 0, 155, 3);
            }
            int n10 = cx;
            int n11 = cw;
            f.b(b, 0, 0, n11, n10);
            if (a.b() > 0) {
                int n12 = cx - 10 - 0;
                int n13 = cw - 16;
                g g2 = a[9];
                a[9].a = n13;
                g2.b = n12;
                a[9].a(7);
                a[9].b();
                a[9].a(0);
            }
            if (aO <= 0 && (System.currentTimeMillis() & 0x100L) != 0L && !Z) {
                f.a(1, 0, f.d(38), cw >> 1, 199, 3);
            }
            an = false;
            return;
        }
        if (aW == 1) {
            return;
        }
        if (aW == 2) {
            b.setColor(0);
            int n14 = aK;
            int n15 = 0;
            int n16 = cw;
            f.b(b, 0, 95, n16, 93);
            if (G != null) {
                for (int i2 = 0; i2 < a.b(); ++i2) {
                    string = f.b(G[H[i2]]);
                    string = f.a(string);
                    string = f.a(a[1], string, cw - 15 - 25);
                    f.a(a[1], string);
                    n15 = h.f;
                    if (i2 == aV) {
                        int n17 = 8836863;
                        b.setColor(n17);
                        int n18 = n15 + 5;
                        int n19 = n14 - 3;
                        f.c(b, 8, n19, 164, n18);
                        f.a(1, 1, string, 25, n14, 20);
                        int n20 = n14 + 5 - 3;
                        Graphics graphics2 = b;
                        h h7 = a[9];
                        h7.a(graphics2, 10, 15, n20, 0, 0, 0);
                    } else {
                        f.a(1, 0, string, 25, n14, 20);
                        int n21 = n14 + 5 - 3;
                        Graphics graphics3 = b;
                        h h8 = a[9];
                        h8.a(graphics3, 11, 15, n21, 0, 0, 0);
                    }
                    n14 += n15 + 6;
                }
            }
            int n22 = cx;
            int n23 = cw;
            f.b(b, 0, 0, n23, n22);
            if (H) {
                f.f(32, 94, 149, 94);
                f.f(32, 188, 149, 188);
                if (aV > 0) {
                    g g3 = a[9];
                    a[9].a = 167;
                    g3.b = 93;
                    a[9].a(3);
                    a[9].b();
                    a[9].a(0);
                }
                if (aV < a.b() - 1) {
                    g g4 = a[9];
                    a[9].a = 167;
                    g4.b = 193;
                    a[9].b();
                }
            }
            int n24 = cx - 10;
            g g5 = a[9];
            a[9].a = 16;
            g5.b = n24;
            a[9].a(5);
            a[9].b();
            a[9].a(0);
            c = false;
            an = false;
        }
    }

    private static void R() {
        int n2;
        if (aR >= 0) {
            aR += cz;
        }
        if (aR > 800) {
            if (d.length() > 0) {
                aQ += 32;
            }
            d = d + (char)aQ;
            c = f.d(1721) + d;
            f.a(a[2], c, 158, 69);
            try {
                f.a(h.a, 0, c, 0, 1000);
            }
            catch (Exception exception) {}
            aE = 69 / (f.a[2].h + f.a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            aQ = -1;
            aR = -1;
        }
        if ((n2 = f.p()) != 18 && n2 != 19 && (n2 < 8 || n2 > 15)) {
            return;
        }
        if (J) {
            J = false;
            d = "";
        }
        if (n2 == 18) {
            return;
        }
        if (n2 == 19) {
            if (aQ != -1) {
                aQ = -1;
            } else if (d.length() > 0) {
                d = d.substring(0, d.length() - 1);
            }
            c = f.d(1721) + d;
            f.a(a[2], c, 158, 69);
            try {
                f.a(h.a, 0, c, 0, 1000);
            }
            catch (Exception exception) {}
            aE = 69 / (f.a[2].h + f.a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            Z = aH;
            aR = -1;
            return;
        }
        if (d.length() >= 8) {
            aQ = -1;
            aR = -1;
            return;
        }
        int n3 = 0;
        switch (n2) {
            case 13: {
                n3 = 80;
                break;
            }
            case 14: {
                n3 = 84;
                break;
            }
            case 15: {
                n3 = 87;
                break;
            }
            default: {
                n3 = (n2 - 8) * 3 + 65;
            }
        }
        if (aQ == -1) {
            aQ = n3;
            aR = 0;
            c = f.d(1721) + d;
            f.a(a[2], c);
            boolean bl = false;
            if (d.length() > 0) {
                n3 += 32;
            }
            c = c + "\\^" + (char)n3 + "\\^";
            f.a(a[2], c, 158, 69);
            try {
                f.a(h.a, 0, c, 0, 1000);
            }
            catch (Exception exception) {}
            aE = 69 / (f.a[2].h + f.a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            return;
        }
        if (aQ < n3 || aQ >= n3 + (n2 == 13 || n2 == 15 ? 4 : 3)) {
            if (d.length() > 0) {
                aQ += 32;
            }
            d = d + (char)aQ;
            aQ = n3;
            aR = 0;
            if (d.length() >= 8) {
                aQ = -1;
                aR = -1;
                c = f.d(1721) + d;
                f.a(a[2], c, 158, 69);
                try {
                    f.a(h.a, 0, c, 0, 1000);
                }
                catch (Exception exception) {}
                aE = 69 / (f.a[2].h + f.a[2].g);
                aC = (c[0] - 1) / aE + 1;
                aD = 0;
                return;
            }
            c = f.d(1721) + d;
            f.a(a[2], c);
            boolean bl = false;
            if (d.length() > 0) {
                n3 += 32;
            }
            c = c + "\\^" + (char)n3 + "\\^";
            f.a(a[2], c, 158, 69);
            try {
                f.a(h.a, 0, c, 0, 1000);
            }
            catch (Exception exception) {}
            aE = 69 / (f.a[2].h + f.a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            return;
        }
        aR = 0;
        if (++aQ >= n3 + (n2 == 13 || n2 == 15 ? 4 : 3)) {
            aQ = n3;
        }
        c = f.d(1721) + d;
        f.a(a[2], c);
        boolean bl = false;
        n3 = aQ;
        if (d.length() > 0) {
            n3 += 32;
        }
        c = c + "\\^" + (char)n3 + "\\^";
        f.a(a[2], c, 158, 69);
        try {
            f.a(h.a, 0, c, 0, 1000);
        }
        catch (Exception exception) {}
        aE = 69 / (f.a[2].h + f.a[2].g);
        aC = (c[0] - 1) / aE + 1;
        aD = 0;
    }

    private static void S() {
        for (int i2 = 0; i2 < 3; ++i2) {
            if (f[i2][0] <= 0) continue;
            for (int i3 = 0; i3 < 5; ++i3) {
                int n2 = 2;
                if (i3 > 0) {
                    n2 = 6 + 3 * (i3 - 1);
                }
                if (f[i2][n2] <= 0) continue;
                int n3 = f[i2][n2 + 2];
                if (n3 == ck) {
                    f.f[i2][18 + (i3 << 1) + 0] = f[i2][n2 + 0];
                    f.f[i2][18 + (i3 << 1) + 1] = f[i2][n2 + 1];
                    continue;
                }
                int n4 = 0;
                int n5 = 0;
                int n6 = 0;
                d d2 = d.a[1];
                while (d2 != null) {
                    if (d2.G != 56) {
                        d2 = d2.b;
                        continue;
                    }
                    if (d2.e[8] != 1) {
                        d2 = d2.b;
                        continue;
                    }
                    if (d2.e[3] == n3 || n3 == 2 && d2.e[3] == 1) {
                        n4 = d2.H;
                    } else if (d2.e[3] == 5) {
                        n6 = d2.H;
                    } else {
                        n5 = d2.H;
                    }
                    d2 = d2.b;
                }
                if (n4 == 0) {
                    n4 = n6;
                }
                if (n4 == 0) {
                    n4 = n5;
                }
                if (n4 == 0) continue;
                d2 = d.a(n4);
                int n7 = 0;
                if (ck == 5 || ck == 8) {
                    n7 = d2.e[2];
                }
                f.f[i2][18 + (i3 << 1) + 0] = f.a(d2.R) + (d2.e[1] >> 1);
                f.f[i2][18 + (i3 << 1) + 1] = n7 + f.a(d2.Q) + (d2.e[2] >> 1);
            }
        }
    }

    private static void T() {
        int n2;
        if (!aD) {
            T = true;
        }
        U = false;
        f.B();
        aF = false;
        bR = -cw;
        bQ = 0;
        f.d.S = cw + 50;
        int n3 = f.d.T = 290;
        int n4 = f.d.S;
        g g2 = f.d.a;
        f.d.a.a = n4;
        g2.b = n3;
        g g3 = f.d.a;
        f.d.a.a.o = f.d.e[1];
        a[20].a(63, 1);
        ag = false;
        a[2].c(0);
        a[2].c(0);
        i = f.d(99);
        String string = a.getAppProperty("MIDlet-Version");
        if (string == null) {
            string = "0.0.1";
        }
        if (string.equals("")) {
            string = "0.0.1";
        }
        i = f.a(i, string);
        f.a(a[2], i, cw - 20, 9999);
        String string2 = i;
        h h2 = a[2];
        h2.a(string2, null);
        h = cx - 32;
        f.a(-1, 5, false);
        for (n2 = 0; n2 < a.length; ++n2) {
            f.a[n2] = null;
        }
        a = null;
        F = null;
        for (n2 = 4; n2 < 40; ++n2) {
            if (!f.k(n2)) continue;
            f.aa(n2);
        }
        for (n2 = 0; n2 < T[ck]; ++n2) {
            g.d(n2);
        }
        try {
            System.gc();
        }
        catch (Exception exception) {
            System.gc();
        }
        f.aC();
        p = true;
    }

    private static void U() {
        if (f == null) {
            f = new int[3][28];
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            f.f[i2][0] = -1;
        }
        aw = 0;
        ax = -1;
    }

    private static void V() {
        f.d.a.b(cz);
        int n2 = 0;
        int n3 = 2;
        if (bQ > 0) {
            a[20].b(cz);
        }
        if (!ag) {
            n2 = f.b();
            if (n2 == 18 || n2 == 5 || n2 == 11) {
                ag = true;
                f.aD();
                p = false;
            } else if (n2 == 14 || n2 == 2) {
                n3 = 4;
            }
            h -= n3;
            String string = i;
            h h2 = a[2];
            h2.a(string, null);
            if (R) {
                ag = true;
                f.aD();
                p = false;
            }
            bo -= n3;
            return;
        }
        switch (bQ) {
            case 0: {
                h h3 = a[3];
                a[3].h = 6;
                f.a(-1, -1, false);
                if ((bR += cz * 160 >> 10) < 0) break;
                bR = 0;
                bQ = 1;
                f.d.a.a(6, -1);
                return;
            }
            case 1: {
                f.d.S -= cz * 75 >> 10;
                if (f.d.S > -50) break;
                f.d.a.a(7, -1);
                switch (d.Z) {
                    case 5: 
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: 
                    case 10: 
                    case 11: 
                    case 12: 
                    case 13: 
                    case 14: 
                    case 15: 
                    case 16: 
                    case 17: 
                    case 18: 
                    case 19: 
                    case 20: {
                        R = f.a(4, 6);
                        break;
                    }
                    case 3: 
                    case 4: {
                        R = f.a(1, 4);
                        break;
                    }
                    default: {
                        R = 0;
                    }
                }
                f.d.T = 197 - 24 * R;
                bQ = 2;
                return;
            }
            case 2: {
                f.d.S += cz * 75 >> 10;
                if (f.d.S < 18 + (5 - R) * 40) break;
                f.d.a.a(37, -1);
                bQ = 3;
                return;
            }
            case 3: {
                f.a(-1, 4, false);
                bQ = 4;
                return;
            }
            case 4: {
                n2 = f.b();
                if (n2 != 18 && n2 != 5 && n2 != 11) break;
                a[3].a();
                f.B();
                f = 2;
                g = 25;
                f.a(4);
            }
        }
    }

    private static void a(byte[] byArray) {
        int n2;
        int n3 = 0;
        T = 0;
        ++n3;
        S = byArray[0] & 0xFF;
        a = new short[S];
        d = new byte[S];
        for (n2 = 0; n2 < S; ++n2) {
            f.a[n2] = (short)((byArray[n3 + 1] & 0xFF) << 8 | byArray[n3] & 0xFF);
            n3 += 2;
            f.d[n2] = byArray[n3++];
            T += d[n2];
        }
        b = new short[T + 1];
        a = new boolean[T];
        s = new int[T];
        t = new int[T];
        f = new byte[T];
        u = new int[T];
        v = new int[T];
        w = new int[T];
        x = new int[T];
        y = new int[T];
        a = new d[T];
        b = new d[T];
        e = byArray;
        n2 = 0;
        for (int i2 = 0; i2 < S; ++i2) {
            for (int i3 = 0; i3 < d[i2]; ++i3) {
                int n4;
                f.b[n2] = (short)n3;
                f.t[n2] = n4 = byArray[n3];
                f.f[n2] = byArray[n3 + 1];
                n3 += 2;
                if (n4 == 2 || n4 == 3) {
                    n3 += 2;
                }
                int n5 = (byArray[n3 + 1] & 0xFF) << 8 | byArray[n3] & 0xFF;
                n3 += 2;
                for (int i4 = 0; i4 < n5; ++i4) {
                    n3 += 2;
                    int n6 = byArray[n3++];
                    block33: for (int i5 = 0; i5 < n6; ++i5) {
                        byte by = byArray[n3++];
                        switch (by) {
                            case 11: {
                                n3 += 4;
                                continue block33;
                            }
                            case 12: {
                                n3 += 4;
                                continue block33;
                            }
                            case 13: {
                                n3 += 5;
                                continue block33;
                            }
                            case 21: {
                                n3 += 4;
                                continue block33;
                            }
                            case 22: {
                                ++n3;
                                continue block33;
                            }
                            case 23: {
                                n3 += 4;
                                continue block33;
                            }
                            case 24: {
                                n3 += 4;
                                continue block33;
                            }
                            case 31: {
                                n3 += 4;
                                continue block33;
                            }
                            case 32: {
                                n3 += 2;
                                continue block33;
                            }
                            case 34: {
                                n3 += 4;
                                continue block33;
                            }
                            case 35: {
                                n3 += 6;
                                continue block33;
                            }
                            case 36: {
                                n3 += 8;
                                continue block33;
                            }
                            case 37: {
                                n3 += 2;
                                continue block33;
                            }
                            case 38: {
                                n3 += 4;
                                continue block33;
                            }
                            case 39: {
                                n3 += 6;
                                continue block33;
                            }
                            case 41: {
                                n3 += 4;
                                continue block33;
                            }
                            case 42: {
                                ++n3;
                                continue block33;
                            }
                            case 43: {
                                n3 += 4;
                                continue block33;
                            }
                            case 44: {
                                n3 += 4;
                                continue block33;
                            }
                            case 50: {
                                n3 += 4;
                                continue block33;
                            }
                            case 60: {
                                n3 += 6;
                                continue block33;
                            }
                            case 61: {
                                n3 += 6;
                                continue block33;
                            }
                            case 62: {
                                n3 += 2;
                                continue block33;
                            }
                            case 63: {
                                n3 += 8;
                                continue block33;
                            }
                            case 64: {
                                n3 += 2;
                                continue block33;
                            }
                            case 65: {
                                n3 += 6;
                                continue block33;
                            }
                            case 66: {
                                n3 += 6;
                            }
                        }
                    }
                }
                ++n2;
            }
        }
        f.b[f.T] = (short)n3;
    }

    private static void d(int n2, boolean bl) {
        f.j(n2);
        f.a[n2] = true;
        f.s[n2] = -1;
        f.u[n2] = -1;
        f.w[n2] = b[n2 + 1];
        f.x[n2] = 0;
        f.y[n2] = 0;
        int n3 = b[n2] + 2;
        switch (t[n2]) {
            case 2: {
                int n4 = (e[n3 + 1] & 0xFF) << 8 | e[n3] & 0xFF;
                n3 += 2;
                d d2 = d.a(n4);
                if (d2 == null) break;
                f.a[n2] = d2;
                if (d2.G != 4) break;
                f.a(d2, 1);
                break;
            }
            case 3: {
                break;
            }
            case 1: {
                d d3 = new d();
                new d().H = -1;
                c.b(d3);
            }
        }
        f.v[n2] = n3 += 2;
        if (bl) {
            int n5 = n2;
            f[n5] = (byte)(f[n5] | 2);
            return;
        }
        int n6 = n2;
        f[n6] = (byte)(f[n6] & 0xFFFFFFFD);
    }

    private static int f(int n2) {
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < S; ++i2) {
            if (a[i2] != n2) {
                n3 += d[i2];
                continue;
            }
            int n5 = d[i2];
            for (int i3 = 0; i3 < n5; ++i3) {
                int n6;
                int n7 = n3 + i3;
                int n8 = b[n7] + 2;
                int n9 = t[n7];
                if (n9 == 3 || n9 == 2) {
                    n8 += 2;
                }
                if (n4 >= (n6 = (e[n8 + 1] & 0xFF) << 8 | e[n8] & 0xFF)) continue;
                n4 = n6;
            }
        }
        return n4;
    }

    private static void j(int n2) {
        f.a[n2] = false;
        d d2 = a[n2];
        if (d2 != null) {
            d2.a(23, -1);
        }
        f.a[n2] = null;
        f.b[n2] = null;
    }

    private static void k(int n2) {
        int n3 = n2;
        f[n3] = (byte)(f[n3] & 0xFFFFFFFD);
    }

    private static boolean c(int n2, int n3) {
        for (int i2 = 0; i2 < S; ++i2) {
            if (a[i2] != n2) continue;
            f.g(i2, n3);
            return true;
        }
        return false;
    }

    private static boolean d(int n2) {
        for (int i2 = 0; i2 < S; ++i2) {
            if (a[i2] != n2) continue;
            f.l(i2);
            return true;
        }
        return false;
    }

    private static void g(int n2, int n3) {
        int n4;
        int n5 = 0;
        for (n4 = 0; n4 < n2; ++n4) {
            n5 += d[n4];
        }
        V = n5;
        U = d[n2];
        block6: for (n4 = 0; n4 < U; ++n4) {
            switch (n3) {
                case 0: {
                    f.j(V + n4);
                    continue block6;
                }
                case 1: {
                    f.a[f.V + n4] = false;
                    continue block6;
                }
                case 2: {
                    f.a[f.V + n4] = true;
                }
            }
        }
    }

    private static void l(int n2) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < n2; ++n3) {
            n4 += d[n3];
        }
        for (n3 = 0; n3 < d[n2]; ++n3) {
            f.k(n4 + n3);
        }
    }

    private static boolean a(int n2, boolean bl) {
        y = bl;
        for (int i2 = 0; i2 < S; ++i2) {
            if (a[i2] != n2) continue;
            f.m(i2);
            return true;
        }
        return false;
    }

    private static void m(int n2) {
        int n3;
        ++ch;
        if (!G) {
            f.c(2);
        }
        int n4 = 0;
        for (n3 = 0; n3 < n2; ++n3) {
            n4 += d[n3];
        }
        V = n4;
        U = d[n2];
        for (n3 = 0; n3 < U; ++n3) {
            f.d(V + n3, false);
        }
    }

    private static void e(int n2, boolean bl) {
        for (int i2 = 0; i2 < S; ++i2) {
            if (a[i2] != n2) continue;
            f.f(i2, bl);
            return;
        }
    }

    private static void f(int n2, boolean bl) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < n2; ++n3) {
            n4 += d[n3];
        }
        for (n3 = 0; n3 < d[n2]; ++n3) {
            f.d(n4 + n3, bl);
        }
    }

    private static void W() {
        d.a(23, -1);
        c.b(d);
        for (int i2 = 0; i2 < U; ++i2) {
            f.j(V + i2);
        }
        if (!G) {
            f.c(3);
        }
    }

    private static boolean e(int n2) {
        block58: {
            block56: {
                int n3;
                int n4;
                int n5;
                int n6;
                int n7;
                block57: {
                    if (v[n2] == -1) {
                        return true;
                    }
                    int n8 = n2;
                    s[n8] = s[n8] + 1;
                    int n9 = (e[v[n2] + 1] & 0xFF) << 8 | e[v[n2]] & 0xFF;
                    if (s[n2] != n9) break block56;
                    n7 = v[n2] + 2;
                    int n10 = e[n7++] & 0xFF;
                    block39: for (n6 = 0; n6 < n10; ++n6) {
                        n5 = e[n7++] & 0xFF;
                        switch (n5) {
                            case 11: {
                                int n11;
                                aq = false;
                                n4 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n3 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                for (n11 = 0; n11 < T[ck]; ++n11) {
                                    g.a(n11, n4, n3 + 30);
                                }
                                if (f.c.a.H != -1) {
                                    d d2 = new d();
                                    new d().H = -1;
                                    c.b(d2);
                                }
                                int n12 = n4 + (cw >> 1);
                                f.c.a.R = n12 << 8;
                                int n13 = n3 + (cx >> 1);
                                f.c.a.Q = n13 << 8;
                                d.f();
                                aw = true;
                                continue block39;
                            }
                            case 12: {
                                aq = false;
                                n7 += 2;
                                n7 += 2;
                                continue block39;
                            }
                            case 13: {
                                int n14 = e[n7++] & 0xFF;
                                c.b(a[n14]);
                                aq = true;
                                n7 += 2;
                                n7 += 2;
                                continue block39;
                            }
                            case 21: {
                                if (f.a[n2].G == 16 || f.a[n2].G == 17 || f.a[n2].G == 6) {
                                    f.c(a[n2]);
                                }
                                n4 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n3 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                int n15 = n4;
                                f.a[n2].R = n15 << 8;
                                int n16 = n3;
                                f.a[n2].Q = n16 << 8;
                                d.a(a[n2]);
                                if (f.a[n2].G != 16 && f.a[n2].G != 17 && f.a[n2].G != 6) continue block39;
                                f.b(a[n2]);
                                continue block39;
                            }
                            case 22: {
                                int n14 = e[n7++] & 0xFF;
                                if (f.a[n2].G == 4) {
                                    f.a[n2].e[13] = 0;
                                }
                                f.a[n2].a.a(n14, -1);
                                f.a[n2].M = n14;
                                continue block39;
                            }
                            case 23: {
                                int n14 = (e[n7 + 3] & 0xFF) << 24 | (e[n7 + 2] & 0xFF) << 16 | (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 4;
                                if ((n14 & 0x800000) != 0) {
                                    f.a[n2].g = true;
                                }
                                f.a[n2].W = n14;
                                continue block39;
                            }
                            case 24: {
                                int n14 = (e[n7 + 3] & 0xFF) << 24 | (e[n7 + 2] & 0xFF) << 16 | (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 4;
                                if ((n14 & 0x800000) != 0) {
                                    f.a[n2].g = false;
                                }
                                f.a[n2].W &= ~n14;
                                continue block39;
                            }
                            case 31: {
                                n7 += 2;
                                n7 += 2;
                                continue block39;
                            }
                            case 32: {
                                n7 += 2;
                                continue block39;
                            }
                            case 34: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n14 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.c(n11, n14, -1, -1);
                                continue block39;
                            }
                            case 35: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.c(n11, n17, n18, -1);
                                continue block39;
                            }
                            case 36: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n19 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.c(n11, n17, n18, n19);
                                continue block39;
                            }
                            case 37: {
                                int n14 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(n14, -1, -1, -1, -1);
                                continue block39;
                            }
                            case 38: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(n11, n17, -1, -1, -1);
                                continue block39;
                            }
                            case 39: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(n11, n17, n18, -1, -1);
                                continue block39;
                            }
                            case 41: {
                                n4 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n3 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                int n20 = n4;
                                f.b[n2].R = n20 << 8;
                                int n21 = n3;
                                f.b[n2].Q = n21 << 8;
                                continue block39;
                            }
                            case 42: {
                                int n14 = e[n7++] & 0xFF;
                                f.b[n2].a.a(n14, -1);
                                f.b[n2].M = n14;
                                continue block39;
                            }
                            case 43: {
                                int n14 = (e[n7 + 3] & 0xFF) << 24 | (e[n7 + 2] & 0xFF) << 16 | (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 4;
                                if ((n14 & 0x800000) != 0) {
                                    f.b[n2].g = true;
                                    continue block39;
                                }
                                f.b[n2].W |= n14;
                                continue block39;
                            }
                            case 44: {
                                int n14 = (e[n7 + 3] & 0xFF) << 24 | (e[n7 + 2] & 0xFF) << 16 | (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 4;
                                if ((n14 & 0x800000) != 0) {
                                    f.b[n2].g = false;
                                    continue block39;
                                }
                                f.b[n2].W &= ~n14;
                                continue block39;
                            }
                            case 50: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(100, n11, n17, -1, -1);
                                continue block39;
                            }
                            case 60: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                bf = 3;
                                aL = 6;
                                aM = 158;
                                H = false;
                                f.a(103, n11, n17, n18, -1);
                                continue block39;
                            }
                            case 65: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(110, n11, n17, n18, -1);
                                continue block39;
                            }
                            case 61: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(104, n11, n17, n18, -1);
                                continue block39;
                            }
                            case 66: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(111, n11, n17, n18, -1);
                                continue block39;
                            }
                            case 62: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(105, n11, -1, -1, -1);
                                continue block39;
                            }
                            case 63: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n17 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n18 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                int n19 = (e[(n7 += 2) + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(n11, n17, n18, n19, -1);
                                continue block39;
                            }
                            case 64: {
                                int n11 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                                n7 += 2;
                                f.a(108, n11, -1, -1, -1);
                            }
                        }
                    }
                    f.x[n2] = 0;
                    f.y[n2] = 0;
                    f.u[n2] = v[n2];
                    if (n7 < w[n2]) break block57;
                    f.v[n2] = -1;
                    break block58;
                }
                f.v[n2] = n7;
                n6 = s[n2];
                n5 = (e[n7 + 1] & 0xFF) << 8 | e[n7] & 0xFF;
                switch (t[n2]) {
                    case 1: {
                        if (e[n7 + 3] == 11) {
                            n4 = (e[n7 + 4 + 1] & 0xFF) << 8 | e[n7 + 4] & 0xFF;
                            n3 = (e[n7 + 6 + 1] & 0xFF) << 8 | e[n7 + 6] & 0xFF;
                            int n22 = n4 - g.a[0][12];
                            int n23 = n5 - n6;
                            f.x[n2] = f.b(n22 << 8, n23 << 8);
                            int n24 = n3 - g.b(0);
                            int n25 = n5 - n6;
                            f.y[n2] = f.b(n24 << 8, n25 << 8);
                            break;
                        }
                        if (e[n7 + 3] == 12) {
                            n4 = g.a[0][12] + ce / 2;
                            n3 = g.b(0) + cf / 2;
                            int n26 = n4 - g.a[0][12];
                            int n27 = n5 - n6;
                            f.x[n2] = f.b(n26 << 8, n27 << 8);
                            int n28 = n3 - g.b(0);
                            int n29 = n5 - n6;
                            f.y[n2] = f.b(n28 << 8, n29 << 8);
                            break;
                        }
                        break block58;
                    }
                    case 2: {
                        if (e[n7 + 3] == 21) {
                            n4 = (e[n7 + 4 + 1] & 0xFF) << 8 | e[n7 + 4] & 0xFF;
                            n3 = (e[n7 + 6 + 1] & 0xFF) << 8 | e[n7 + 6] & 0xFF;
                            int n30 = n4;
                            int n31 = f.a[n2].R;
                            int n32 = n30 << 8;
                            int n33 = n5 - n6;
                            f.x[n2] = f.b(n32 - n31, n33 << 8);
                            int n34 = n3;
                            int n35 = f.a[n2].Q;
                            int n36 = n34 << 8;
                            int n37 = n5 - n6;
                            f.y[n2] = f.b(n36 - n35, n37 << 8);
                            break;
                        }
                        break block58;
                    }
                    case 3: {
                        if (e[n7 + 3] == 41) {
                            n4 = (e[n7 + 4 + 1] & 0xFF) << 8 | e[n7 + 4] & 0xFF;
                            n3 = (e[n7 + 6 + 1] & 0xFF) << 8 | e[n7 + 6] & 0xFF;
                            int n38 = n4;
                            int n39 = f.b[n2].R;
                            int n40 = n38 << 8;
                            int n41 = n5 - n6;
                            f.x[n2] = f.b(n40 - n39, n41 << 8);
                            int n42 = n3;
                            int n43 = f.b[n2].Q;
                            int n44 = n42 << 8;
                            int n45 = n5 - n6;
                            f.y[n2] = f.b(n44 - n43, n45 << 8);
                        } else {
                            break;
                        }
                    }
                }
                break block58;
            }
            if ((f[n2] & 1) != 0) {
                switch (t[n2]) {
                    case 1: {
                        if (!aq) {
                            int n46 = g.a[0][12];
                            int n47 = cw >> 1;
                            f.c.a.R = (n46 << 8) + (n47 << 8) + x[n2];
                            int n48 = g.b(0);
                            int n49 = cx >> 1;
                            f.c.a.Q = (n48 << 8) + (n49 << 8) + y[n2];
                        }
                        d.f();
                        aw = true;
                        break;
                    }
                    case 2: {
                        if (f.a[n2].G == 16) {
                            f.c(a[n2]);
                        }
                        f.a[n2].R += x[n2];
                        f.a[n2].Q += y[n2];
                        a[n2].k();
                        if (f.a[n2].G != 16) break;
                        f.b(a[n2]);
                        break;
                    }
                    case 3: {
                        f.b[n2].R += x[n2];
                        f.b[n2].Q += y[n2];
                    }
                }
            }
        }
        return false;
    }

    private static boolean b() {
        boolean bl = true;
        aw = false;
        if (ah) {
            boolean bl2 = false;
            do {
                bl2 = true;
                for (int i2 = 0; i2 < U; ++i2) {
                    if (f.e(V + i2)) continue;
                    bl2 = false;
                }
                if (!bl2 && ah) continue;
                bl = bl2;
                break;
            } while (ah && bL == 2 && !bl2);
        } else {
            for (int i3 = 0; i3 < U; ++i3) {
                bl &= f.e(V + i3);
            }
        }
        if (!aw) {
            d.f();
        }
        return bl;
    }

    private static int[] a(int n2) {
        int n3;
        if (v == null || n2 == -1 || v[n2] == -1) {
            return null;
        }
        int n4 = (e[v[n2] + 1] & 0xFF) << 8 | e[v[n2]] & 0xFF;
        if (s[n2] + 1 != n4) {
            return null;
        }
        int n5 = v[n2] + 2;
        if ((n3 = e[n5++] & 0xFF) < 1) {
            return null;
        }
        int[] nArray = new int[n3];
        for (int i2 = 0; i2 < n3; ++i2) {
            nArray[i2] = e[n5++] & 0xFF;
        }
        return nArray;
    }

    private static void X() {
        for (int i2 = 0; i2 < T; ++i2) {
            boolean bl;
            if (!a[i2] || i2 >= V && i2 < V + U || !(bl = f.e(i2))) continue;
            if ((f[i2] & 2) != 0) {
                f.d(i2, true);
                continue;
            }
            f.j(i2);
        }
    }

    private static void Y() {
        if (y && f.j(18)) {
            f.W();
            f.a(W, false);
            return;
        }
        if (f.b()) {
            f.W();
        }
    }

    static void a(int n2, int n3, int n4, int n5, int n6) {
        switch (n2) {
            case 100: {
                if (n3 == 0) {
                    f.a(n4, false);
                    return;
                }
                if (n3 == 1) {
                    f.e(n4, false);
                    return;
                }
                if (n3 == 2) {
                    f.e(n4, true);
                    return;
                }
                if (n3 < 1000) break;
                W = n3 % 1000;
                f.a(n4, true);
                return;
            }
            case 101: {
                f.c(n3, n4);
                return;
            }
            case 102: {
                f.d(n3);
                return;
            }
            case 110: {
                return;
            }
            case 103: {
                ah = false;
                if (n3 == -1) {
                    c = " ";
                } else if (n3 != -2) {
                    c = f.a(n3);
                    c = f.a(c);
                    aL = 6;
                    aM = 158;
                }
                if (n4 == 0) {
                    if (d.b == -1) {
                        d.b = 0;
                    }
                    n4 = d.b;
                    d.b = -1;
                }
                aF = n4 == -2 ? f.d.H : n4;
                f = d.a(n4, 1);
                if (f == null) break;
                f.c(1);
                a[4].a(c[aG][f.b()], 1);
                if (n6 == -1) break;
                f.f.a.a(n6, -1);
                return;
            }
            case 104: {
                return;
            }
            case 111: {
                return;
            }
            case 105: {
                return;
            }
            case 106: {
                return;
            }
            case 108: {
                n3 = c[n3];
                if (n3 < 0) break;
                f.K();
                if (n4 == 1) {
                    f.c(n3, false);
                    return;
                }
                f.b(n3);
                return;
            }
            case 109: {
                return;
            }
            case 113: {
                return;
            }
            case 115: {
                d d2 = d.a(n3, 1);
                if (d2 != null && d2.G == 4) {
                    d2.e[10] = n4;
                    d2.e[11] = n5;
                    if (n6 == 0) {
                        d2.e(1);
                    } else {
                        d2.e(2);
                    }
                    d2.e[15] = -1;
                    return;
                }
                if (d2 == null || d2.G != 15) break;
                d2.e[5] = n4;
                d2.e[6] = n5;
                d.a(6, d2);
                return;
            }
            case 116: {
                if (f.b(n3, false)) break;
                d d3 = d.a(n3);
                if (d3 == null) {
                    f.a(n3, false);
                    return;
                }
                if (d3.G == 3) {
                    d3.y();
                    return;
                }
                if (d3.G != 5) break;
                d3.z();
                return;
            }
            case 117: {
                f.q(n3);
                return;
            }
            case 118: {
                d.c(n3);
                return;
            }
            case 119: {
                d.d(n3);
                return;
            }
            case 120: {
                if (d.Y >= d.f[19]) {
                    return;
                }
                aL = true;
                d.X = d.Y + n3;
                return;
            }
            case 121: {
                d d4 = d.a(n3 + 10000);
                if (d4 == null) break;
                int n7 = d4.e[6] = n4 == 0 ? 1 : 0;
                if (n4 == 0) {
                    d4.A();
                    return;
                }
                d4.B();
                d4.e[5] = 0;
                f.b(d4);
                return;
            }
            case 125: {
                if (n3 == 0) {
                    d.h = true;
                    return;
                }
                d.h = false;
                return;
            }
            case 10: 
            case 11: 
            case 12: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: {
                f.c(n3, n2, -1, -1);
            }
        }
    }

    private static void Z() {
        if (--ch <= 0) {
            ch = 0;
            d.f();
            if (ch <= 0 && !G) {
                f.c(0);
                if (f.c.a.H == -1) {
                    c.b(d);
                }
            }
        }
    }

    private static void c(int n2, int n3, int n4, int n5) {
        d d2 = d.a(n2);
        if (d2 != null) {
            d2.a(n3, n4);
        }
    }

    private static void aa() {
        f.n(0);
        f.af();
    }

    private static void n(int n2) {
        X = n2;
        if (X == 0) {
            if (c != null) {
                d.a(0, 0, 0, 30);
            }
            d.s();
            a = null;
            b = null;
            Y = 0;
            if (e != null) {
                f.e.g = true;
            }
        } else if (X == 1) {
            d.s();
            aa = 0;
            z = false;
            a = null;
            b = null;
            Y = 0;
            switch (f) {
                case 0: {
                    break;
                }
                case 1: 
                case 3: 
                case 4: {
                    a[0].a(8 + a[b], 1);
                    break;
                }
                case 2: {
                    break;
                }
            }
        } else if (X == 2) {
            d.a(0, 0, 0, 30);
            int n3 = cx >> 1;
            int n4 = (cw >> 1) - 0;
            g g2 = a[5];
            a[5].a = n4;
            g2.b = n3;
            int n5 = cx >> 1;
            int n6 = cw >> 1;
            g g3 = a[6];
            a[6].a = n6;
            g3.b = n5;
            int n7 = cx >> 1;
            int n8 = cw >> 1;
            g g4 = a[3];
            a[3].a = n8;
            g4.b = n7;
            aa = 1;
            z = false;
            f.e.g = false;
        } else if (X == 3) {
            d.s();
            d.a(0, 0, 0, 30);
            int n9 = cx >> 1;
            int n10 = (cw >> 1) - 0;
            g g5 = a[5];
            a[5].a = n10;
            g5.b = n9;
            int n11 = cx >> 1;
            int n12 = cw >> 1;
            g g6 = a[6];
            a[6].a = n12;
            g6.b = n11;
            Y = 0;
            aa = 1;
            z = false;
            f.e.g = true;
        } else if (X == 4) {
            d.a(0, 0, 0, 30);
            int n13 = cx >> 1;
            int n14 = cw >> 1;
            g g7 = a[7];
            a[7].a = n14;
            g7.b = n13;
            int n15 = cx >> 1;
            int n16 = cw >> 1;
            g g8 = a[8];
            a[8].a = n16;
            g8.b = n15;
            d.s();
            a = null;
            b = null;
            Y = 0;
            aa = 2;
            z = true;
            f.e.g = true;
        } else if (X == 5) {
            int n17 = cx >> 1;
            int n18 = cw >> 1;
            g g9 = a[7];
            a[7].a = n18;
            g9.b = n17;
            int n19 = cx >> 1;
            int n20 = cw >> 1;
            g g10 = a[8];
            a[8].a = n20;
            g10.b = n19;
            a = null;
            b = null;
            Y = 0;
            aa = 2;
            z = true;
        }
        if (X != 0) {
            ad = b[23 * aa + 0];
            ae = b[23 * aa + 1];
            af = b[23 * aa + 2];
        }
    }

    private static void ab() {
        int n2;
        if (X != 0) {
            if (X == 1) {
                ab = h;
                ac = i;
            } else if (X == 2) {
                f.ae();
                f.ad();
                f.ag();
                if (a != null) {
                    a[2].b(cz);
                }
                if (Y != 0) {
                    a[3].b(cz);
                }
                n2 = d.Z == 0 ? 0 : d.f[d.Z - 1];
                ab = d.Y - n2;
                ac = d.f[d.Z] - n2;
                a[10].b(cz);
                if (h != null && !Z && !S) {
                    f.v();
                }
            } else if (X == 3) {
                f.ad();
                if (a != null) {
                    a[2].b(cz);
                }
                if (Y != 0) {
                    a[3].b(cz);
                }
                n2 = d.Z == 0 ? 0 : d.f[d.Z - 1];
                ab = d.Y - n2;
                ac = d.f[d.Z] - n2;
                if (h != null && !Z) {
                    f.v();
                }
            } else if (X == 4 || X == 5) {
                ab = d.ab;
                ac = d.ac;
                d.p();
            }
        }
        n2 = 0;
    }

    private static void ac() {
        block18: {
            int n2;
            int n3;
            block19: {
                block20: {
                    block21: {
                        block23: {
                            block22: {
                                if (X == 0 && !aB) {
                                    return;
                                }
                                if (X == 1) {
                                    f.l();
                                    return;
                                }
                                if (X != 2) break block18;
                                if (Z) break block19;
                                if (a == null) break block20;
                                if (f.a.G != 4) break block21;
                                n3 = 62;
                                g g2 = f.a.a;
                                if (g2.d == 63) break block22;
                                g g3 = f.a.a;
                                if (g3.d != 64) break block23;
                            }
                            n3 = 35;
                        }
                        int n4 = f.a.T - n3;
                        int n5 = f.a.S;
                        g g4 = a[2];
                        a[2].a = n5;
                        g4.b = n4;
                        break block20;
                    }
                    if (f.a.G == 55) {
                        int n6 = f.a(f.a.Q) - g.b(0) - 20;
                        int n7 = f.a(f.a.R) - g.a[0][12] + (f.a.e[3] >> 1);
                        g g5 = a[2];
                        a[2].a = n7;
                        g5.b = n6;
                    } else if (f.a.G == 16 || f.a.G == 17 || f.a.G == 26) {
                        int n8 = f.a.T - 20;
                        int n9 = f.a.S;
                        g g6 = a[2];
                        a[2].a = n9;
                        g6.b = n8;
                        a[2].b();
                    }
                }
                if (Y != 0) {
                    int n10 = ag;
                    Graphics graphics = b;
                    h h2 = a[9];
                    h2.a(graphics, 139, n10, 190, 0, 0, 0);
                    b.setColor(0);
                    int n11 = cw - ag;
                    int n12 = ag;
                    f.c(b, n12, 180, n11, 20);
                    int n13 = 0xFFFFFF;
                    b.setColor(n13);
                    int n14 = cw - ag;
                    int n15 = ag;
                    f.c(b, n15, 181, n14, 18);
                    f.a(2, 0, b, ag, 190, 6);
                }
                n3 = b.getClipX();
                n2 = b.getClipY();
                int n16 = b.getClipWidth();
                int n17 = b.getClipHeight();
                f.b(b, 0, 0, 176, 104);
                f.ai();
                int n18 = n17;
                int n19 = n16;
                int n20 = n2;
                int n21 = n3;
                f.b(b, n21, n20, n19, n18);
                if (h != null) {
                    f.G();
                }
            }
            n3 = f.a[5].a;
            n2 = f.a[5].b + 13 + 7;
            g g7 = a[5];
            int n22 = n2 + 0;
            int n23 = n3;
            Graphics graphics = b;
            h h3 = g7.a;
            h3.a(graphics, 67, n23, n22, 0, 0, 0);
            n3 = f.l();
            f.h(n3, n2);
            d.t();
            return;
        }
        if (X == 3) {
            int n24 = f.a[5].a;
            int n25 = f.a[5].b + 13 + 7;
            g g8 = a[5];
            int n26 = n25 + 0;
            int n27 = n24;
            Graphics graphics = b;
            h h4 = g8.a;
            h4.a(graphics, 67, n27, n26, 0, 0, 0);
            n24 = f.l();
            f.h(n24, n25);
            if (h != null && !Z) {
                f.G();
                return;
            }
        } else if (X == 4 || X == 5) {
            int n28 = f.a[7].a;
            int n29 = f.a[7].b + 13;
            int n30 = d.ad;
            int n31 = (n30 << 8) / ac;
            int n32 = f.a(n31 * af);
            g g9 = a[7];
            int n33 = n29 + 0 - 0;
            int n34 = n28;
            Graphics graphics = b;
            h h5 = g9.a;
            h5.a(graphics, 103, n34, n33, 0, 0, 0);
            g g10 = a[7];
            int n35 = n29 + 0;
            int n36 = n28;
            Graphics graphics2 = b;
            h h6 = g10.a;
            h6.a(graphics2, 104, n36, n35, 0, 0, 0);
            g g11 = a[7];
            int n37 = n29 + 0;
            int n38 = ad + n32;
            Graphics graphics3 = b;
            h h7 = g11.a;
            h7.a(graphics3, 106, n38, n37, 0, 0, 0);
            f.l();
            int n39 = ab;
            int n40 = (n39 << 8) / ac;
            int n41 = f.a(n40 * af);
            g g12 = a[7];
            int n42 = n29 + 0 + 0;
            int n43 = ad + n32 + 0;
            Graphics graphics4 = b;
            h h8 = g12.a;
            h8.a(graphics4, 105, n43, n42, 0, 0, 0);
            g g13 = a[6];
            int n44 = n29 + 10 + 0 + 0;
            int n45 = ad + n41 + 0;
            Graphics graphics5 = b;
            h h9 = g13.a;
            h9.a(graphics5, 68, n45, n44, 0, 0, 0);
            if (f != null) {
                f.a(1, 0, f, cw >> 1, 7, 3);
            }
            if (bd > 0) {
                int n46 = 65 - 55 * (bd -= cz) / 1500;
                if (bd > 0) {
                    f.a(3, 4, e, cw >> 1, n46, 17);
                }
                d = true;
                cO &= 0xFFFFF21F;
            }
        }
    }

    private static void ad() {
        if (Y == 0) {
            b = null;
            return;
        }
        if (Y == 1) {
            int n2 = ah += cz;
            if (ah > 400 || (ag += f.a((n2 << 8) / 400 * ai)) > cw) {
                ag = cw;
                Y = 0;
                return;
            }
        } else if (Y == 2) {
            if (a == null) {
                Y = 1;
                ah = 0;
            }
            if (ai == aj && ag != cw - ai) {
                aj = cw - ai;
                return;
            }
            if (ai != aj) {
                int n3 = ah += cz;
                int n4 = f.a((n3 << 8) / 100 * (ai - aj < 0 ? -(ai - aj) : ai - aj));
                if (ag > cw - ai) {
                    if (ah > 100 || (ag -= n4) < cw - ai) {
                        ag = cw - ai;
                        aj = ai;
                        return;
                    }
                } else if (ag < cw - ai && (ah > 100 || (ag += n4) > cw - ai)) {
                    ag = cw - ai;
                    aj = ai;
                    return;
                }
            } else if (a == null || f.a.G != 4) {
                Y = 1;
                ah = 0;
                return;
            }
        } else if (Y == 3) {
            int n5 = ah += cz;
            if (ah > 400 || (ag -= f.a((n5 << 8) / 400 * ai)) < cw - ai) {
                ag = cw - ai;
                Y = 2;
            }
        }
    }

    private static void ae() {
        if (d == null) {
            return;
        }
        if (bL != 0 && Y != 0) {
            Y = 1;
        }
        b = a;
        a = null;
        block8: for (int i2 = 0; i2 < 8; ++i2) {
            if (f.d.b[i2] == null) continue;
            int n2 = d.a(i2);
            d d2 = f.d.b[i2];
            switch (n2) {
                case 55: {
                    a = d2;
                    if (b != null && f.b.H == f.a.H) {
                        return;
                    }
                    a[2].a(27, -1);
                    if (Y == 2) {
                        Y = 1;
                    }
                    return;
                }
                case 26: {
                    a = d2;
                    if (b != null && f.b.H == f.a.H) {
                        return;
                    }
                    a[2].a(27, -1);
                    if (Y != 2) continue block8;
                    Y = 1;
                    continue block8;
                }
                case 4: {
                    if (Y == 3 && a != null && f.a.G == 4 || i2 < d.z && d.a(d.z) != 56 && !d.a(d, d2)) continue block8;
                    a = d2;
                    if (b != null && f.b.H == f.a.H && Y == 2) {
                        return;
                    }
                    a[2].a(25, -1);
                    int n3 = f.a.T - 62;
                    int n4 = f.a.S;
                    g g2 = a[2];
                    a[2].a = n4;
                    g2.b = n3;
                    int n5 = 563 + f.a.N;
                    if (f.a.N > 13 && f.a.N < 34 && f.a.e[3] == 1) {
                        n5 += 36;
                    }
                    int n6 = n5;
                    String string = b = f.a(f.d(n6));
                    h h2 = a[2];
                    h2.a(string, null);
                    ai = h.e + 2;
                    ah = 0;
                    if (Y == 1) {
                        aj = cw - ag;
                        Y = 2;
                    }
                    if (Y == 0) {
                        Y = 3;
                        aj = ai;
                        ag = cw;
                    }
                    return;
                }
                case 17: {
                    if (i2 < d.z && d.a(d.z) != 56 && !d.a(d, d2)) continue block8;
                    a = d2;
                    if (b != null && f.b.H == f.a.H) {
                        return;
                    }
                    a[2].a(27, -1);
                    if (Y == 2) {
                        Y = 1;
                    }
                    return;
                }
                case 16: {
                    if (i2 < d.z && d.a(d.z) != 56 && !d.a(d, d2)) continue block8;
                    a = d2;
                    if (b != null && f.b.H == f.a.H) {
                        return;
                    }
                    a[2].a(27, -1);
                    if (Y == 2) {
                        Y = 1;
                    }
                    return;
                }
                case 56: {
                    a = d2;
                    if (b != null && f.b.H == f.a.H) {
                        return;
                    }
                    f.af();
                    f.a(0, f.a.S + (f.a.e[1] >> 1) + f.a.e[6], f.a.T + f.a.e[7], f.a.e[3], false);
                    a[3].a(43, -1);
                    return;
                }
            }
        }
    }

    private static int l() {
        int n2 = ab;
        int n3 = (n2 << 8) / ac;
        int n4 = f.a(n3 * af);
        if (n4 > 0) {
            for (int i2 = 0; i2 < 10; ++i2) {
                if (!z) {
                    int n5 = b[23 * aa + 3 + i2];
                    b.setColor(n5);
                } else {
                    int n6 = b[23 * aa + 3 + i2];
                    int n7 = b[23 * aa + 13 + i2];
                    int n8 = f.a(n6, n7, n3, 1);
                    b.setColor(n8);
                }
                int n9 = n4;
                int n10 = ae + i2 + 0;
                int n11 = ad + 0;
                f.c(b, n11, n10, n9, 1);
            }
        }
        int n12 = cx;
        int n13 = cw;
        f.b(b, 0, 0, n13, n12);
        return ad + n4;
    }

    private static void af() {
        if (e == null) {
            e = new int[8][6];
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            f.o(i2);
        }
    }

    private static void o(int n2) {
        if (e != null && n2 >= 0 && n2 < 8) {
            f.e[n2][3] = 0;
            f.e[n2][0] = -1;
            f.e[n2][1] = -1;
            f.e[n2][2] = -1;
            f.e[n2][4] = -1;
            f.e[n2][5] = 0;
        }
    }

    private static void a(int n2, int n3, int n4, int n5, boolean bl) {
        f.e[n2][3] = 3;
        f.e[n2][0] = n3;
        f.e[n2][1] = n4;
        f.e[n2][2] = n5;
        int n6 = 1109 + n5 - 1;
        String string = f.d(n6);
        h h2 = a[2];
        h2.a(string, null);
        f.e[n2][4] = h.e + 8;
        f.e[n2][5] = 0;
        int[] nArray = e[n2];
        nArray[0] = nArray[0] + (e[n2][4] >> 1);
        if (bl) {
            int[] nArray2 = e[n2];
            nArray2[1] = nArray2[1] + -30;
        }
    }

    private static void ag() {
        if (a == null || f.a.G != 56 && f.a.G != 22) {
            f.ah();
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            if (e[i2][2] == -1) continue;
            if (a != null) {
                if (f.a.G == 56) {
                    f.e[i2][0] = f.a.S + (f.a.e[1] >> 1) + (e[i2][4] >> 1) + f.a.e[6];
                    f.e[i2][1] = f.a.T + f.a.e[7] + 20;
                } else if (f.a.G == 22) {
                    int[] nArray = f.a(f.a.R, f.a.Q, e[i2][2]);
                    f.e[i2][0] = f.a.S + nArray[0] + (e[i2][4] >> 1);
                    f.e[i2][1] = f.a.T + nArray[1] + -30;
                }
            }
            if (e[i2][3] == 0) {
                f.o(i2);
                continue;
            }
            if (e[i2][3] == 1) {
                if (e[i2][5] > 24) {
                    int[] nArray = e[i2];
                    nArray[5] = nArray[5] - (350 * cz >> 10);
                    continue;
                }
                f.e[i2][3] = 0;
                continue;
            }
            if (e[i2][3] == 2 || e[i2][3] != 3) continue;
            a[3].a(43, -1);
            if (e[i2][5] >= e[i2][4]) {
                f.e[i2][5] = e[i2][4];
                f.e[i2][3] = 2;
                continue;
            }
            int[] nArray = e[i2];
            nArray[5] = nArray[5] + (350 * cz >> 10);
        }
    }

    private static void ah() {
        for (int i2 = 0; i2 < 8; ++i2) {
            if (e[i2][3] == 0 || e[i2][3] == 1) continue;
            f.e[i2][3] = 1;
        }
    }

    private static void ai() {
        if (bL != 0) {
            return;
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            if (e[i2][3] != 0) {
                if (e[i2][0] < e[i2][5]) {
                    f.e[i2][0] = e[i2][5] + 6;
                }
                if (e[i2][0] > cw) {
                    f.e[i2][0] = cw - 6;
                }
                int n2 = e[i2][1];
                int n3 = e[i2][0] - e[i2][5];
                Graphics graphics = b;
                h h2 = a[9];
                h2.a(graphics, 139, n3, n2, 0, 0, 0);
                b.setColor(0);
                int n4 = e[i2][5];
                int n5 = e[i2][1] - 10;
                int n6 = e[i2][0] - e[i2][5];
                f.c(b, n6, n5, n4, 20);
                int n7 = 0xFFFFFF;
                b.setColor(n7);
                int n8 = e[i2][5];
                int n9 = e[i2][1] - 9;
                int n10 = e[i2][0] - e[i2][5];
                f.c(b, n10, n9, n8, 18);
                int n11 = e[i2][1];
                int n12 = e[i2][0];
                Graphics graphics2 = b;
                h h3 = a[9];
                h3.a(graphics2, 149, n12, n11, 0, 0, 0);
            }
            if (e[i2][3] != 2) continue;
            int n13 = 1109 + e[i2][2] - 1;
            f.a(2, 0, f.d(n13), e[i2][0] - 4, e[i2][1], 10);
        }
    }

    private static int[] a(int n2, int n3, int n4) {
        int[] nArray = new int[2];
        int n5 = 0;
        int n6 = 0;
        d d2 = d.a[1];
        while (d2 != null) {
            if (d2.G != 56) {
                d2 = d2.b;
                continue;
            }
            if (d2.e[3] != n4) {
                d2 = d2.b;
                continue;
            }
            n5 = d2.R;
            n6 = d2.Q;
            d2 = d2.b;
        }
        int n7 = n5 - n2;
        int n8 = n6 - n3;
        nArray[0] = n7 * 40 / ((n7 < 0 ? -n7 : n7) + (n8 < 0 ? -n8 : n8));
        nArray[1] = n8 * 60 / ((n7 < 0 ? -n7 : n7) + (n8 < 0 ? -n8 : n8));
        return nArray;
    }

    private static void h(int n2, int n3) {
        int n4 = n2;
        n2 = Math.max(n4, 12);
        g g2 = a[6];
        int n5 = n3;
        int n6 = n2 + 0;
        Graphics graphics = b;
        h h2 = g2.a;
        h2.a(graphics, 68, n6, n5, 0, 0, 0);
        if (d.X != d.Y) {
            g g3 = a[22];
            if (g3.a == null) {
                a[22].a(a[9]);
                a[22].a(64, 1);
                int n7 = ae + 5;
                int n8 = n2;
                g g4 = a[22];
                a[22].a = n8;
                g4.b = n7;
            }
        }
        int n9 = d.Z;
        if (bL == 9) {
            ++n9;
        }
        a[3].c(0);
        int n10 = cw + -5;
        String string = n9 + "";
        Graphics graphics2 = b;
        h h3 = a[3];
        h3.a(graphics2, string, n10, 9, 17, true);
        if (bL == 9) {
            return;
        }
    }

    private static void b(byte[] byArray) {
        K = new int[byArray.length << 1];
        int n2 = 0;
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            f.K[n2++] = byArray[i2] >> 4 & 0xF;
            f.K[n2++] = byArray[i2] & 0xF;
        }
    }

    private static void aj() {
        int n2 = g.a[0][2];
        int n3 = g.a[0][3];
        h = new byte[(n3 + 1) * (n2 + 1)];
        int n4 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                byte by;
                int n5;
                byte[] byArray;
                n4 = g.a(0, i2, i3);
                if (n4 >= 255) {
                    byArray = h;
                    n5 = i3 * n2 + i2;
                    by = 0;
                } else {
                    byArray = h;
                    n5 = i3 * n2 + i2;
                    by = n4 >= 65535 ? (byte)0 : f.a(K[n4]);
                }
                byArray[n5] = by;
            }
        }
        g = h;
    }

    private static byte a(int n2) {
        switch (n2) {
            case 0: {
                return 0;
            }
            case 12: 
            case 13: {
                return 1;
            }
            case 8: {
                return 9;
            }
            case 4: 
            case 5: {
                return 8;
            }
        }
        return 0;
    }

    static boolean b(int n2, int n3) {
        if (Y) {
            return false;
        }
        if (n2 <= 0 || n2 >= g.a[0][2] || n3 <= 0 || n3 >= g.a[0][3]) {
            return true;
        }
        if (n2 < g.a[0][2] && n2 >= 0 && n3 < g.a[0][3] && n3 >= 0) {
            int n4 = n2 + g.a[0][2] * n3;
            return (g[n4] & 7) != 0;
        }
        return false;
    }

    static void a(d d2, int n2) {
        if (d2 != null && d2.G == 4 && d2.e[8] == 1) {
            int n3 = f.a(d2.R);
            int n4 = n3 / 12;
            int n5 = f.a(d2.Q);
            int n6 = n5 / 12;
            if (n4 >= 0 && n4 < g.a[0][2] && n6 >= 0 && n6 < g.a[0][3]) {
                int n7 = n4 + g.a[0][2] * n6;
                switch (n2) {
                    case 0: {
                        int n8 = n7;
                        g[n8] = (byte)(g[n8] | 2);
                        return;
                    }
                    case 1: {
                        int n9 = n7;
                        g[n9] = (byte)(g[n9] & 0xFFFFFFFD);
                    }
                }
            }
        }
    }

    static void b(d d2) {
        if (d2 == null) {
            return;
        }
        if (!(d2.G == 16 && d2.e[1] != 0 || d2.G == 17 && d2.e[0] != 0)) {
            return;
        }
        switch (d2.G) {
            case 16: {
                if (d2.P != 100) {
                    return;
                }
                g g2 = d2.a;
                g2.a.a(O, d2.e[0], 0, 0 - d2.e[4], 0);
                break;
            }
            case 6: {
                f.O[0] = d2.R;
                f.O[1] = d2.Q;
                f.O[2] = d2.R + 10;
                f.O[3] = d2.Q + 15;
                break;
            }
            case 17: {
                g g3 = d2.a;
                g3.a.a(O, d2.a.a(), 0, 0, 0);
            }
        }
        int n2 = O[0];
        int n3 = O[1];
        int n4 = O[2];
        int n5 = O[3];
        if (n4 - n2 <= 0 || n5 - n3 <= 0) {
            return;
        }
        int n6 = f.a(d2.R) + n2;
        int n7 = n6 / 12;
        int n8 = f.a(d2.Q) + n3;
        int n9 = n8 / 12 + 1;
        int n10 = f.a(d2.R) + n4;
        int n11 = n10 / 12;
        int n12 = f.a(d2.Q) + n5;
        int n13 = n12 / 12;
        for (int i2 = 0; i2 < n11 - n7 + 1; ++i2) {
            for (int i3 = 0; i3 < n13 - n9 + 1; ++i3) {
                int n14;
                if (n7 + i2 < 0 || n9 + i3 < 0 || n7 + i2 >= g.a[0][2] || n9 + i3 >= g.a[0][3]) continue;
                int n15 = n14 = n7 + i2 + g.a[0][2] * (n9 + i3);
                g[n15] = (byte)(g[n15] | 4);
            }
        }
    }

    static void c(d d2) {
        if (d2 == null) {
            return;
        }
        switch (d2.G) {
            case 16: {
                if (d2.P != 100) {
                    return;
                }
                g g2 = d2.a;
                g2.a.a(O, d2.e[0], 0, 0 - d2.e[4], 0);
            }
            case 6: {
                f.O[0] = d2.R;
                f.O[1] = d2.Q;
                f.O[2] = d2.R + 10;
                f.O[3] = d2.Q + 15;
                break;
            }
            case 17: {
                g g3 = d2.a;
                g3.a.a(O, d2.a.a(), 0, 0, 0);
                break;
            }
            default: {
                return;
            }
        }
        int n2 = O[0];
        int n3 = O[1];
        int n4 = O[2];
        int n5 = O[3];
        if (n4 - n2 <= 0 || n5 - n3 <= 0) {
            return;
        }
        int n6 = f.a(d2.R) + n2;
        int n7 = n6 / 12;
        int n8 = f.a(d2.Q) + n3;
        int n9 = n8 / 12 + 2;
        int n10 = f.a(d2.R) + n4;
        int n11 = n10 / 12;
        int n12 = f.a(d2.Q) + n5;
        int n13 = n12 / 12;
        for (int i2 = 0; i2 < n11 - n7 + 1; ++i2) {
            for (int i3 = 0; i3 < n13 - n9 + 1; ++i3) {
                int n14;
                if (n7 + i2 < 0 || n9 + i3 < 0 || n7 + i2 >= g.a[0][2] || n9 + i3 >= g.a[0][3]) continue;
                int n15 = n14 = n7 + i2 + g.a[0][2] * (n9 + i3);
                g[n15] = (byte)(g[n15] & 0xFFFFFFFB);
            }
        }
    }

    public static boolean a(int[] nArray, boolean bl) {
        return f.a(nArray[0], nArray[1], nArray[2], nArray[3], bl);
    }

    private static boolean a(int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = g.a[0][12];
        int n7 = g.b(0);
        int n8 = (n2 + n6) / 12;
        int n9 = (n3 + n7 - 30) / 12;
        int n10 = (n4 + n6) / 12;
        int n11 = (n5 + n7 - 30) / 12;
        n8 = 0 > (g.a[0][2] - 1 < n8 ? g.a[0][2] - 1 : n8) ? 0 : (g.a[0][2] - 1 < n8 ? g.a[0][2] - 1 : n8);
        n9 = 0 > (g.a[0][3] - 1 < n9 ? g.a[0][3] - 1 : n9) ? 0 : (g.a[0][3] - 1 < n9 ? g.a[0][3] - 1 : n9);
        n10 = 0 > (g.a[0][2] - 1 < n10 ? g.a[0][2] - 1 : n10) ? 0 : (g.a[0][2] - 1 < n10 ? g.a[0][2] - 1 : n10);
        n11 = 0 > (g.a[0][3] - 1 < n11 ? g.a[0][3] - 1 : n11) ? 0 : (g.a[0][3] - 1 < n11 ? g.a[0][3] - 1 : n11);
        int n12 = g.a[0][2];
        if (bl) {
            d d2 = d.a[1];
            while (d2 != null) {
                if (d2.G != 19) {
                    d2 = d2.b;
                    continue;
                }
                int n13 = (d2.S + n6) / 12;
                int n14 = (d2.T + n7 - 30) / 12;
                int n15 = (d2.S + d2.e[0] + n6) / 12;
                int n16 = (d2.T + d2.e[1] + n7 - 30) / 12;
                n13 = 0 > (g.a[0][2] - 1 < n13 ? g.a[0][2] - 1 : n13) ? 0 : (g.a[0][2] - 1 < n13 ? g.a[0][2] - 1 : n13);
                n14 = 0 > (g.a[0][3] - 1 < n14 ? g.a[0][3] - 1 : n14) ? 0 : (g.a[0][3] - 1 < n14 ? g.a[0][3] - 1 : n14);
                n15 = 0 > (g.a[0][2] - 1 < n15 ? g.a[0][2] - 1 : n15) ? 0 : (g.a[0][2] - 1 < n15 ? g.a[0][2] - 1 : n15);
                int n17 = 0 > (g.a[0][3] - 1 < n16 ? g.a[0][3] - 1 : n16) ? 0 : (n16 = g.a[0][3] - 1 < n16 ? g.a[0][3] - 1 : n16);
                if (n8 > n15 || n10 < n13 || n9 > n16 || n11 < n14 || n11 > n16 - 1) {
                    d2 = d2.b;
                    continue;
                }
                n8 = n8 > n13 ? n8 : n13;
                n10 = n10 < n15 ? n10 : n15;
                n9 = n9 > n14 ? n9 : n14;
                int n18 = n11 = n11 < n16 ? n11 : n16;
                break;
            }
            if (d2 == null) {
                return false;
            }
        }
        boolean bl2 = false;
        for (int i2 = n9; i2 <= n11; ++i2) {
            int n19 = n8 + i2 * n12;
            for (int i3 = n8; i3 <= n10; ++i3) {
                int n20 = 0;
                int n21 = 0;
                int n22 = g.b(0, i3, i2);
                if ((n22 & 1) != 0) {
                    n20 = 12;
                }
                if ((n22 & 2) != 0) {
                    n21 = 12;
                }
                if (n19 > g.length) {
                    return false;
                }
                if ((g[n19] & 8) != 0 || bl) {
                    if (i2 == n11) {
                        bl2 = true;
                    }
                    try {
                        int n23 = n22;
                        int n24 = i2 * 12 - n7 + n21 + 30;
                        int n25 = i3 * 12 - n6 + n20;
                        int n26 = g.a(0, i3, i2);
                        Graphics graphics = b;
                        h h2 = c;
                        h2.a(graphics, n26, n25, n24, n23, 0, 0);
                    }
                    catch (Exception exception) {}
                }
                ++n19;
            }
        }
        return bl2;
    }

    private static boolean c() {
        int n2 = f.p();
        if (n2 == z[ak]) {
            if (++ak == z.length) {
                ak = 0;
                bu = 0xFFFFFF;
                bx = 0;
                h = "CHEATER! All Achievements unlocked!";
                return true;
            }
        } else if (n2 != -1) {
            ak = 0;
        }
        if (n2 == A[al] && b == 6) {
            if (++al == A.length) {
                al = 0;
                A = true;
                return true;
            }
        } else if (n2 != -1) {
            al = 0;
        }
        if (n2 == 7) {
            boolean bl = B = !B;
        }
        if (n2 == 9) {
            boolean bl = C = !C;
        }
        if (n2 == 13) {
            boolean bl = D = !D;
        }
        if (n2 == 17) {
            boolean bl = E = !E;
        }
        if (n2 == 16) {
            F = !F;
        }
        return false;
    }

    private static void ak() {
        an = 0;
        ao = 0;
    }

    static int a() {
        return i[ap + 0] & 0xFF;
    }

    private static int a(byte[] byArray, int n2) {
        boolean bl = true;
        block5: while (bl && n2 < byArray.length) {
            int n3 = f.a(byArray, n2) & 0xFF;
            ++n2;
            if (n3 < 101) {
                bl = false;
                --n2;
                continue;
            }
            if (n3 == 101) {
                n2 += 2;
            }
            int n4 = f.a(byArray, n2) & 0xFF;
            ++n2;
            switch (n3) {
                case 101: {
                    ++an;
                    n2 += n4;
                    continue block5;
                }
                case 154: {
                    ++as;
                    ao += (n4 << 1) + 2;
                    n2 += n4 << 1;
                    continue block5;
                }
                case 129: {
                    ++aB;
                    ao += (n4 << 1) + 2;
                    n2 += n4 << 1;
                    continue block5;
                }
            }
            ao += (n4 << 1) + 2;
            n2 += n4 << 1;
        }
        return n2;
    }

    private static void al() {
        i = new byte[ao];
        D = new int[an];
        j = new byte[an];
        B = new int[an];
        a = new long[10];
        am = -1;
        f.ak();
    }

    private static void am() {
        i = null;
        D = null;
        j = null;
        a = null;
    }

    private static int b(byte[] byArray, int n2) {
        return f.a(byArray, n2, null, false);
    }

    private static int a(byte[] byArray, int n2, int[] nArray) {
        return f.a(byArray, n2, nArray, true);
    }

    private static int a(byte[] byArray, int n2, int[] nArray, boolean bl) {
        if (byArray != null) {
            boolean bl2 = true;
            block5: while (bl2 && n2 < byArray.length) {
                int n3;
                int n4 = f.a(byArray, n2) & 0xFF;
                ++n2;
                if (n4 < 101) {
                    bl2 = false;
                    --n2;
                    continue;
                }
                int n5 = 0;
                if (n4 == 101) {
                    n5 = f.a(byArray, n2) & 0xFFFF;
                    if (aC) {
                        n5 += 10000;
                    }
                    n2 += 2;
                }
                int n6 = f.a(byArray, n2) & 0xFF;
                ++n2;
                switch (n4) {
                    case 101: {
                        if (bl) {
                            nArray[f.an] = n5;
                            f.D[f.an] = ao;
                            f.j[f.an] = 0;
                            ++an;
                        }
                        n2 += n6;
                        continue block5;
                    }
                    case 154: {
                        int n7;
                        n3 = 0;
                        if (bl) {
                            int n8 = an - 1;
                            j[n8] = (byte)(j[n8] + 1);
                            n3 = ao;
                            f.i[f.ao] = (byte)n4;
                            f.i[++f.ao] = (byte)n6;
                            ++ao;
                        }
                        for (n7 = 0; n7 < n6 << 1; ++n7) {
                            if (bl) {
                                f.i[f.ao] = byArray[n2];
                                ++ao;
                            }
                            ++n2;
                        }
                        if (!bl) continue block5;
                        f.a[f.as] = new m();
                        f.F[f.as] = f.a(i, n3 + 2 + 0);
                        f.a(i, n3 + 2 + 0, (short)as);
                        ++as;
                        continue block5;
                    }
                    case 129: {
                        int n7;
                        n3 = 0;
                        if (bl) {
                            int n9 = an - 1;
                            j[n9] = (byte)(j[n9] + 1);
                            n3 = ao;
                            f.i[f.ao] = (byte)n4;
                            f.i[++f.ao] = (byte)n6;
                            ++ao;
                        }
                        for (n7 = 0; n7 < n6 << 1; ++n7) {
                            if (bl) {
                                f.i[f.ao] = byArray[n2];
                                ++ao;
                            }
                            ++n2;
                        }
                        if (!bl) continue block5;
                        n7 = aB * 8;
                        ++aB;
                        f.E[n7 + 0] = f.a(i, n3 + 2 + 0);
                        f.E[n7 + 1] = f.a(i, n3 + 2 + 2);
                        f.E[n7 + 2] = f.a(i, n3 + 2 + 4);
                        f.E[n7 + 3] = f.a(i, n3 + 2 + 6);
                        f.E[n7 + 4] = f.a(i, n3 + 2 + 8);
                        f.E[n7 + 5] = f.a(i, n3 + 2 + 10);
                        f.E[n7 + 6] = f.a(i, n3 + 2 + 12);
                        f.E[n7 + 7] = f.a(i, n3 + 2 + 14);
                        continue block5;
                    }
                }
                if (n4 >= 102) {
                    if (bl) {
                        int n10 = an - 1;
                        j[n10] = (byte)(j[n10] + 1);
                        f.i[f.ao] = (byte)n4;
                        f.i[++f.ao] = (byte)n6;
                        ++ao;
                    }
                    for (n3 = 0; n3 < n6 << 1; ++n3) {
                        if (bl) {
                            f.i[f.ao] = byArray[n2];
                            ++ao;
                        }
                        ++n2;
                    }
                    continue;
                }
                bl2 = false;
            }
        }
        return n2;
    }

    private static void a(int[][] nArray) {
        for (int i2 = 0; i2 < an; ++i2) {
            int n2 = D[i2];
            int n3 = j[i2] & 0xFF;
            for (int i3 = 0; i3 < n3; ++i3) {
                int n4 = i[n2 + 0] & 0xFF;
                switch (n4) {
                    case 110: {
                        break;
                    }
                    case 111: {
                        f.a(n2, 0, nArray[0]);
                        break;
                    }
                    case 112: {
                        f.a(n2, 0, nArray[1]);
                        f.a(n2, 1, nArray[2]);
                    }
                    case 113: {
                        f.a(n2, 0, nArray[1]);
                        break;
                    }
                    case 114: {
                        f.a(n2, 0, nArray[2]);
                    }
                }
                int n5 = i[n2 + 1] & 0xFF;
                n2 += 2 + (n5 << 1);
            }
        }
    }

    private static void a(int n2, int n3, int[] nArray) {
        int n4;
        int n5 = n2 + 2 + (n3 << 1);
        int n6 = f.a(i, n5) & 0xFFFF;
        for (n4 = 0; n4 < nArray.length && n6 != nArray[n4]; ++n4) {
        }
        if (n4 < nArray.length) {
            f.a(i, n5, (short)n4);
            return;
        }
        f.a(i, n5, (short)-1);
    }

    private static void an() {
        if (am < 9) {
            f.a[++f.am] = (long)ap << 32 | (long)((ar & 0xFFFF) << 16) | (long)(aq & 0xFFFF);
        }
    }

    private static void ao() {
        while (am >= 0 && ar == 0) {
            ap = (int)(a[am] >> 32 & 0xFFFFFFFFFFFFFFFFL);
            ar = (int)(a[am] >> 16 & 0xFFFFL);
            aq = (int)(a[am] & 0xFFFFL);
            --am;
        }
    }

    private static boolean f(int n2) {
        aM = false;
        aq = n2;
        ap = D[n2];
        ar = j[n2] & 0xFF;
        boolean bl = f.d();
        return bl;
    }

    private static boolean d() {
        int n2;
        int n3;
        int n4 = i[ap + 0] & 0xFF;
        boolean bl = false;
        boolean bl2 = false;
        if (ar > 0 && (n4 == 153 || n4 == 119)) {
            G = false;
            n3 = 2;
            if (n4 == 153) {
                n3 = f.f(f.a(i, ap + 2 + 0));
            } else if (n4 == 119) {
                n3 = f.f(f.a(i, ap + 2 + 0));
            }
            if (n3 <= 1) {
                n4 = 119;
                G = true;
            }
        }
        while (ar > 0 && n4 < 150) {
            switch (n4) {
                case 110: {
                    f.i(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 111: {
                    f.j(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 112: {
                    f.k(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 113: {
                    f.l(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 115: {
                    f.b((int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6), (int)f.a(i, ap + 2 + 8));
                    break;
                }
                case 123: {
                    f.a(120, (int)f.a(i, ap + 2 + 0), -1, -1, -1);
                    break;
                }
                case 118: {
                    f.q(f.a(i, ap + 2 + 0));
                    break;
                }
                case 119: {
                    f.a((int)f.a(i, ap + 2 + 0), false);
                    if (!G) break;
                    f.X();
                    f.Y();
                    f.Z();
                    G = false;
                    break;
                }
                case 120: {
                    f.d(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 4), f.a(i, ap + 2 + 6), f.a(i, ap + 2 + 10));
                    break;
                }
                case 121: {
                    f.a(108, 7 + f.a(i, ap + 2 + 0), 0, -1, -1);
                    break;
                }
                case 144: {
                    f.a(108, (int)f.a(i, ap + 2 + 0), 1, -1, -1);
                    break;
                }
                case 122: {
                    d d2 = d.a(f.a(i, ap + 2 + 0));
                    if (d2 == null) break;
                    boolean bl3 = d2.g = f.a(i, ap + 2 + 2) != 1;
                    if (d2.G != 16) break;
                    if (d2.g) {
                        f.c(d2);
                        break;
                    }
                    f.b(d2);
                    break;
                }
                case 124: {
                    f = 2;
                    g = 6;
                    f.a(4);
                    break;
                }
                case 126: {
                    f.a(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4), f.a(i, ap + 2 + 6), f.a(i, ap + 2 + 8), f.a(i, ap + 2 + 10), f.a(i, ap + 2 + 12), f.a(i, ap + 2 + 14), f.a(i, ap + 2 + 16), f.a(i, ap + 2 + 18), f.a(i, ap + 2 + 20), f.a(i, ap + 2 + 22), f.a(i, ap + 2 + 24), f.a(i, ap + 2 + 26), f.a(i, ap + 2 + 28), f.a(i, ap + 2 + 30), f.a(i, ap + 2 + 32), f.a(i, ap + 2 + 34));
                    break;
                }
                case 136: {
                    f.d(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4));
                    break;
                }
                case 127: {
                    f.s(f.a(i, ap + 2 + 0));
                    break;
                }
                case 128: {
                    f.a((int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6), (int)f.a(i, ap + 2 + 8), (int)f.a(i, ap + 2 + 10));
                    break;
                }
                case 129: {
                    if (d.g == 0) {
                        f.b((int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6), false);
                        break;
                    }
                    if (d.g != 1) break;
                    f.b((int)f.a(i, ap + 2 + 8), (int)f.a(i, ap + 2 + 10), (int)f.a(i, ap + 2 + 12), (int)f.a(i, ap + 2 + 14), false);
                    break;
                }
                case 132: {
                    f.a(116, (int)f.a(i, ap + 2 + 0), -1, -1, -1);
                    break;
                }
                case 133: {
                    f.c(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4));
                    break;
                }
                case 134: {
                    f.r(f.a(i, ap + 2 + 0));
                    break;
                }
                case 135: {
                    f.n(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 137: {
                    d.d(f.a(i, ap + 2 + 0));
                    break;
                }
                case 138: {
                    f.B();
                    break;
                }
                case 139: {
                    f.t(f.a(i, ap + 2 + 0));
                    break;
                }
                case 140: {
                    f.u(f.a(i, ap + 2 + 0));
                    break;
                }
                case 142: {
                    d.Y = d.X;
                    f.B();
                    cv = -1;
                    return false;
                }
                case 143: {
                    f.o(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 147: {
                    f.c(27);
                    break;
                }
                case 148: {
                    f.e(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4));
                    break;
                }
                case 149: {
                    f.v(f.a(i, ap + 2 + 0));
                }
            }
            boolean bl4 = bl2 = n4 == 114;
            if (--ar > 0 || bl2) {
                int n5 = ap;
                if (ar > 0) {
                    ap += 2 + ((i[ap + 1] & 0xFF) << 1);
                }
                if (bl2) {
                    f.an();
                    short s = f.a(i, n5 + 2 + 0);
                    n2 = s;
                    aq = s;
                    ap = D[n2];
                    ar = j[n2] & 0xFF;
                }
            } else if (am >= 0) {
                f.ao();
            }
            if (ar <= 0 || (n4 = i[ap + 0] & 0xFF) != 153 && n4 != 119) continue;
            G = false;
            int n6 = 2;
            if (n4 == 153) {
                n6 = f.f(f.a(i, ap + 2 + 0));
            } else if (n4 == 119) {
                n6 = f.f(f.a(i, ap + 2 + 0));
            }
            if (n6 > 1) continue;
            n4 = 119;
            G = true;
        }
        if (ar > 0) {
            switch (n4) {
                case 150: {
                    f.p(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 151: {
                    f.a((int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6));
                    break;
                }
                case 158: {
                    n3 = 0;
                    for (n2 = 0; n2 < 6; ++n2) {
                        if (f.a(i, ap + 2 + (4 + n2 << 1)) <= 0) continue;
                        ++n3;
                    }
                    n2 = f.a(0, n3);
                    if (a != null && f.a.G == 4) {
                        n2 = bz % n3;
                        ++bz;
                    }
                    f.a((int)f.a(i, ap + 2 + (4 + n2 << 1)), (int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4));
                    break;
                }
                case 159: {
                    n3 = f.a(0, 2);
                    if (a != null && f.a.G == 4) {
                        n3 = (f.a.H + bz) % 2;
                    }
                    f.a((int)f.a(i, ap + 2 + (4 + n3 << 1)), (int)f.a(i, ap + 2 + 0), (int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4));
                    break;
                }
                case 152: {
                    f.x(f.a(i, ap + 2 + 0));
                    break;
                }
                case 153: {
                    f.z(f.a(i, ap + 2 + 0));
                    break;
                }
                case 154: {
                    f.r(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 155: {
                    f.A(f.a(i, ap + 2 + 2));
                    break;
                }
                case 157: {
                    f.e(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4), f.a(i, ap + 2 + 6));
                    break;
                }
                case 164: {
                    f.u(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 10));
                    break;
                }
                case 160: {
                    f.t(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 10));
                    break;
                }
                case 161: {
                    f.as();
                    break;
                }
                case 162: {
                    f.a(120, (int)f.a(i, ap + 2 + 0), -1, -1, -1);
                    break;
                }
                case 163: {
                    f.q(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                    break;
                }
                case 165: {
                    f.C(f.a(i, ap + 2 + 0));
                    break;
                }
                case 166: {
                    f.D(f.a(i, ap + 2 + 0));
                }
            }
            f.E(1);
        } else {
            f.E(0);
            if (g == -1 && !a && bO == 0 && f.m() == 0 && ch <= 0) {
                aM = true;
                aG = false;
                aH = false;
                ai = false;
                f.B();
                f.A();
            }
            bl = true;
        }
        return bl;
    }

    private static boolean e() {
        boolean bl = false;
        boolean bl2 = false;
        int n2 = i[ap + 0] & 0xFF;
        switch (n2) {
            case 150: {
                bl = f.g(f.a(i, ap + 2 + 0));
                break;
            }
            case 151: {
                bl = f.d((int)f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 8));
                break;
            }
            case 158: {
                bl = f.d((int)f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 6));
                break;
            }
            case 159: {
                bl = f.d((int)f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 6));
                break;
            }
            case 152: {
                bl = f.g();
                break;
            }
            case 155: {
                bl = f.h(f.a(i, ap + 2 + 2));
                break;
            }
            case 153: {
                bl = f.h();
                break;
            }
            case 154: {
                bl = f.i();
                break;
            }
            case 157: {
                bl = f.i(f.a(i, ap + 2 + 0));
                break;
            }
            case 160: {
                bl = f.a(f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6), (int)f.a(i, ap + 2 + 8), (int)f.a(i, ap + 2 + 10), (int)f.a(i, ap + 2 + 12), (int)f.a(i, ap + 2 + 14), f.a(i, ap + 2 + 16), f.a(i, ap + 2 + 18));
                break;
            }
            case 164: {
                bl = f.a((int)f.a(i, ap + 2 + 2), (int)f.a(i, ap + 2 + 4), (int)f.a(i, ap + 2 + 6), (int)f.a(i, ap + 2 + 8));
                break;
            }
            case 161: {
                bl = f.k();
                break;
            }
            case 162: {
                aM = true;
                bl = d.X == d.Y;
                break;
            }
            case 163: {
                bl = f.f();
                break;
            }
            case 165: {
                bl = f.b(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2), f.a(i, ap + 2 + 4), f.a(i, ap + 2 + 6));
                break;
            }
            case 166: {
                bl = f.l();
                break;
            }
            default: {
                bl = true;
            }
        }
        if (bl) {
            f.aL();
            if (--ar > 0) {
                ap += 2 + (i[ap + 1] << 1);
                bl2 = f.d();
            } else if (am >= 0) {
                f.ao();
                bl2 = f.d();
            } else {
                f.E(0);
                bl2 = true;
                if (g == -1 && !a && bO == 0 && f.m() == 0 && ch <= 0) {
                    aM = true;
                    aG = false;
                    aH = false;
                    ai = false;
                    f.B();
                    f.A();
                }
            }
        }
        return bl2;
    }

    private static void ap() {
        int n2 = i[ap + 0] & 0xFF;
        switch (n2) {
            case 152: {
                f.y(f.a(i, ap + 2 + 0));
                return;
            }
            case 155: {
                f.s(f.a(i, ap + 2 + 0), f.a(i, ap + 2 + 2));
                return;
            }
            case 153: {
                return;
            }
            case 154: {
                return;
            }
            case 157: {
                return;
            }
            case 161: {
                f.at();
                return;
            }
            case 163: {
                f.w(f.a(i, ap + 2 + 0));
                w = true;
            }
        }
    }

    static boolean a(int n2) {
        for (int i2 = 0; i2 < B.length; ++i2) {
            if (n2 != B[i2]) continue;
            return true;
        }
        return false;
    }

    private static boolean b(int n2, boolean bl) {
        for (int i2 = 0; i2 < B.length; ++i2) {
            if (n2 != B[i2]) continue;
            if (bl) {
                f.f(i2);
            } else {
                f.p(n2);
            }
            return true;
        }
        return false;
    }

    private static void aq() {
        for (int i2 = 0; i2 < 10; ++i2) {
            f.M[i2] = -1;
        }
    }

    private static int m() {
        for (int i2 = 0; i2 < 10; ++i2) {
            if (M[i2] != -1) continue;
            return i2;
        }
        return 10;
    }

    private static void p(int n2) {
        for (int i2 = 0; i2 < 10; ++i2) {
            if (M[i2] != -1) continue;
            f.M[i2] = n2;
            return;
        }
    }

    private static int n() {
        int n2;
        for (n2 = 0; n2 < 9; ++n2) {
            if (M[n2 + 1] != -1) continue;
            int n3 = M[n2];
            f.M[n2] = -1;
            return n3;
        }
        n2 = M[9];
        f.M[9] = -1;
        return n2;
    }

    private static void i(int n2, int n3) {
        d d2 = d.a(n2);
        if (d2 == null) {
            new StringBuffer().append("Script_ActionSF_SetAnim: No actor with id (").append(n2).append(")");
            return;
        }
        if (d2.a == null) {
            return;
        }
        if (d2.G == 15) {
            d.a(0, d2);
        }
        if (d2.G == 17) {
            d2.M = n3;
        }
        d2.a.a(n3, -1);
    }

    private static void j(int n2, int n3) {
        if (n2 >= 0) {
            f.d[n2].e[0] = n3;
        }
    }

    private static void k(int n2, int n3) {
        if (n2 >= 0 && n3 >= 0) {
            switch (f.c[n2].G) {
                case 53: {
                    f.c[n2].e[3] = n3;
                    return;
                }
                case 54: {
                    f.c[n2].e[2] = n3;
                    return;
                }
                case 55: {
                    f.c[n2].e[2] = n3;
                }
            }
        }
    }

    private static void l(int n2, int n3) {
        if (n2 >= 0) {
            switch (f.c[n2].G) {
                case 53: {
                    f.c[n2].e[0] = n3;
                    return;
                }
                case 54: {
                    if (n3 == 1) {
                        d.e(c[n2]);
                        return;
                    }
                    f.c[n2].e[0] = n3;
                    return;
                }
                case 55: {
                    f.c[n2].e[0] = n3;
                    return;
                }
                case 56: {
                    f.c[n2].e[0] = n3;
                }
            }
        }
    }

    private static void b(int n2, int n3, int n4, int n5, int n6) {
        if (n6 == 1) {
            d d2 = d.a(n2);
            if (d2 == null) {
                return;
            }
            if (d2.G == 4) {
                f.a(d2, 1);
            } else {
                f.b(d2);
            }
            int n7 = n3;
            d2.R = n7 << 8;
            int n8 = n4;
            d2.Q = n8 << 8;
            if (d2.G == 4) {
                f.a(d2, 0);
            } else {
                f.c(d2);
            }
            d.a(d2);
            return;
        }
        f.a(115, n2, n3, n4, n5);
    }

    private static void q(int n2) {
        if (cg > n2) {
            return;
        }
        cg = n2;
    }

    private static void d(int n2, int n3, int n4, int n5) {
        if (n2 == 1) {
            f.f[f.ax][2] = n3;
            f.f[f.ax][3] = n4;
            f.f[f.ax][5] = n5;
            f.S();
            return;
        }
        f.f[f.ax][5] = 1;
    }

    private static void c(int n2, int n3, int n4) {
        int n5 = N[n2];
        switch (n3) {
            case 0: {
                n5 = n4;
                break;
            }
            case 1: {
                n5 += n4;
                break;
            }
            case 2: {
                n5 -= n4;
            }
        }
        f.N[n2] = n5;
        if (n2 == 7 && n3 == 0) {
            if (n4 == 1) {
                ap = true;
                return;
            }
            if (n4 == 0) {
                ap = false;
            }
        }
    }

    private static void r(int n2) {
        f.a(125, n2, -1, -1, -1);
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15, int n16, int n17, int n18, int n19) {
        if (aw >= 2) {
            return;
        }
        int n20 = 0;
        for (n20 = 0; n20 < 3 && f[n20][0] != -1; ++n20) {
        }
        if (n6 < 0) {
            n6 = ck;
        }
        if (n10 < 0) {
            n10 = ck;
        }
        if (n13 < 0) {
            n13 = ck;
        }
        if (n16 < 0) {
            n16 = ck;
        }
        if (n19 < 0) {
            n19 = ck;
        }
        ++aw;
        f.f[n20][0] = n2;
        f.f[n20][1] = n3;
        f.f[n20][2] = n4;
        f.f[n20][3] = n5;
        f.f[n20][4] = n6;
        f.f[n20][5] = n7;
        f.f[n20][6] = n8;
        f.f[n20][7] = n9;
        f.f[n20][8] = n10;
        f.f[n20][9] = n11;
        f.f[n20][10] = n12;
        f.f[n20][11] = n13;
        f.f[n20][12] = n14;
        f.f[n20][13] = n15;
        f.f[n20][14] = n16;
        f.f[n20][15] = n17;
        f.f[n20][16] = n18;
        f.f[n20][17] = n19;
        if (n3 == -1) {
            n3 = 1;
        }
        if (n3 == 1) {
            if (ax >= 0) {
                f.m(-1, ax);
            }
            ax = n20;
        }
        d.i = 150;
        d.b = true;
        f.S();
    }

    private static void s(int n2) {
        f.m(n2, -1);
    }

    private static void m(int n2, int n3) {
        if (aw > 0) {
            if (n3 == -1) {
                for (int i2 = 0; i2 < 3; ++i2) {
                    if (f[i2][0] != n2) continue;
                    n3 = i2;
                    break;
                }
            }
            if (n3 == -1) {
                return;
            }
            --aw;
            f.f[n3][0] = -1;
            if (ax == n3) {
                ax = -1;
            }
        }
    }

    private static void d(int n2, int n3, int n4) {
        if (aw > 0) {
            for (int i2 = 0; i2 < 3; ++i2) {
                if (f[i2][0] != n2) continue;
                int n5 = 2;
                if (n3 > 0) {
                    n5 = 6 + 3 * (n3 - 1);
                }
                if (n4 == 1) {
                    f.f[i2][n5] = -1;
                }
                if (f[i2][2] == -1 && f[i2][6] == -1 && f[i2][9] == -1 && f[i2][12] == -1 && f[i2][15] == -1) {
                    f.m(n2, i2);
                }
                d.i = 150;
                d.b = true;
                f.S();
                return;
            }
        }
    }

    static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        d.e = n3;
        d.f = n4;
        aG = false;
        aH = false;
        ai = false;
        if (aD && (n5 != -1 || n6 > 0)) {
            f = 2;
            g = 6;
            f.a(4);
            return;
        }
        if (n5 != -1) {
            d.u();
            W = true;
            if (n2 != -1) {
                ck = n2;
            }
            cj = n5;
            if (++bB == 2) {
                bB = 3;
            }
            f.u();
            f.U();
            cg = 0;
            ca = 0;
            aG = true;
            aH = true;
            f.a(false);
            d.l();
            d.c(0);
            if ((bu & 1) == 1) {
                d.c(4);
            } else if ((bu & 0x2000) == 8192) {
                d.c(5);
            } else if ((bu & 8) == 8) {
                d.c(2);
            }
            f.B();
            f = 4;
            g = 15;
            f.a(4);
            return;
        }
        if (n6 > 0) {
            ++bB;
            d.u();
            f.a(true);
            aH = true;
            ai = true;
            bZ = n6;
            bY = n7;
            W = true;
            f.U();
            bL = 0;
            f.c(0);
            X = true;
            ck = n2;
            switch (cj) {
                case 11: 
                case 12: 
                case 13: 
                case 14: 
                case 15: {
                    bD = cj - 11;
                }
            }
            f.B();
            return;
        }
        if (ck != n2) {
            aH = true;
            W = true;
            ck = n2;
            X = true;
            f = 4;
            g = 15;
            f.B();
            f.a(4);
            return;
        }
        if (ck == n2) {
            f.f(0, 6);
        }
    }

    private static void b(int n2, int n3, int n4, int n5, boolean bl) {
        d d2 = d.a(n2);
        if (d2 != null) {
            n3 = d.b(d2.L, n3);
            n5 = d.a(n4, n5);
            if (bl) {
                d.a[d2.L][n3] = true;
                if (n5 != -1) {
                    d.b[n4][n5] = true;
                    return;
                }
            } else if (d2.G == 4) {
                d2.e[1] = n3;
                d2.N = n4;
                if (n5 >= 0) {
                    d2.e[4] = n5;
                    return;
                }
            } else if (d2.G == 15) {
                d2.e[1] = n3;
                if (d.f) {
                    d2.a.a(d.b[d2.L]);
                    d.a(d2.a);
                    d.a(0, d2);
                }
                d.e = false;
                d.f = false;
                if (n5 >= 0) {
                    d2.e[4] = n5;
                }
            }
        }
    }

    private static void n(int n2, int n3) {
        d d2 = d.a(n2);
        if (d2 == null) {
            new StringBuffer().append("Script_ActionSF_SetDoorState: No door with id (").append(n2).append(")");
            return;
        }
        d2.e[2] = n3;
    }

    private static void t(int n2) {
        if (d.b(n2) == 1) {
            return;
        }
        bu |= 1 << n2;
        int n3 = 1224 + n2 * 2;
        h = f.a(f.d(1267) + f.d(n3));
        bx = 0;
    }

    private static void u(int n2) {
        d d2 = d.a(n2);
        if (d2 != null && d2.G == 26) {
            f.a(d2);
        }
    }

    private static void o(int n2, int n3) {
        for (int i2 = 0; i2 < 5; ++i2) {
            d d2;
            if (Q[i2] == -1 && n3 == 1) {
                f.Q[i2] = n2;
                d2 = d.a(n2);
                if (d2 != null && d2.G == 4) {
                    d2.e[23] = 1;
                }
                return;
            }
            if (Q[i2] != n2 || n3 != 0) continue;
            f.Q[i2] = -1;
            d2 = d.a(n2);
            if (d2 == null || d2.G != 4) continue;
            d2.e[23] = 0;
        }
    }

    private static void e(int n2, int n3, int n4) {
        if (n4 == 1) {
            ae = false;
            return;
        }
        ae = true;
        int n5 = n2;
        bv = n5 << 8;
        int n6 = n3;
        bw = n6 << 8;
    }

    private static void v(int n2) {
        cm = n2;
    }

    private static void p(int n2, int n3) {
        d d2 = d.a(n2);
        if (d2 != null && d2.a != null) {
            d2.a.a(n3, 1, true);
            if (d2 == d) {
                aK = true;
                return;
            }
            if (d2.G == 17) {
                aK = true;
            }
        }
    }

    private static boolean g(int n2) {
        d d2 = d.a(n2);
        if (d2 != null && d2.a != null) {
            if (d2.a.a()) {
                aK = false;
                return true;
            }
            return false;
        }
        return false;
    }

    private static void q(int n2, int n3) {
        f.b(n2, n3, false);
    }

    private static void b(int n2, int n3, boolean bl) {
        J = -93;
        K = 0;
        L = 0;
        if (!bl) {
            d d2 = d.a(n2);
            f.a[19] = new g(d.b[d2.L], 153, 60);
            a[19].a(n3, -1);
            f.g(d2.N);
            S = true;
            return;
        }
        f.a(-4, -1, false);
        J = 279;
    }

    private static boolean f() {
        return f.b(false);
    }

    private static boolean b(boolean bl) {
        if (!bl) {
            a[19].b(cz);
        }
        if (J != 93) {
            int n2 = K += cz;
            int n3 = f.a((n2 << 8) / 800 * 186);
            if (J < 93) {
                if (K > 800 || (J += n3) > 93) {
                    J = 93;
                }
            } else if (J > 93 && (K > 800 || (J += n3) > 279)) {
                J = 279;
            }
        }
        if ((f.c(5) || f.c(11)) && (J == 279 || J == 93) && ++L >= 2) {
            if (!bl) {
                f.a[19] = null;
            }
            S = false;
            return true;
        }
        return false;
    }

    private static void w(int n2) {
        f.g(n2, false);
    }

    private static void g(int n2, boolean bl) {
        d d2 = null;
        if (!bl) {
            d2 = d.a(n2);
        }
        int n3 = f.a[2].g >> 1;
        int n4 = bl ? n2 : d2.N;
        if (n4 == 13) {
            --n4;
        }
        Graphics graphics = b;
        h h2 = a[9];
        h2.a(graphics, 150, 88, 110, 0, 0, 0);
        if (!bl) {
            g g2 = a[19];
            g2.a.c(d.c(d2.L, d2.e[1]));
            g g3 = a[19];
            a[19].a.o = d2.e[1];
            a[19].b();
        }
        int n5 = 1128 + n4 * 7;
        String string = f.d(n5).replace(' ', '\n');
        f.a(3, 0, string.toUpperCase(), 28, 24, 6);
        int n6 = 58;
        for (int i2 = 0; i2 < 7; ++i2) {
            String string2;
            if (L == 0 && (i2 < 1 || i2 > 3) || L == 1 && (i2 < 4 || i2 > 6)) continue;
            int n7 = 1121 + i2;
            String string3 = string2 = f.d(n7);
            h h3 = a[2];
            h3.a(string3, null);
            f.a(2, 4, string2, 93, n6 + 0 + 0, 17);
            int n8 = 93 - (h.e >> 1) - 20;
            int n9 = n6 + n3 - 3 + 0 + 0 + 1;
            int n10 = Math.max(35, n8);
            Graphics graphics2 = b;
            h h4 = a[9];
            h4.a(graphics2, 59, n10, n9, 0, 0, 0);
            int n11 = 93 + (h.e >> 1) + 20;
            int n12 = n6 + n3 - 3 + 0 + 0 + 1;
            int n13 = Math.min(212, n11);
            Graphics graphics3 = b;
            h h5 = a[9];
            h5.a(graphics3, 59, n13, n12, 0, 0, 0);
            n6 += 17;
            int n14 = 1128 + i2 + n4 * 7;
            String string4 = f.d(n14);
            try {
                f.a(h.a, 0, d, 0, 1000);
            }
            catch (Exception exception) {}
            short[] sArray = f.a(a[2], string4, 136, 85);
            a[2].c(4);
            int n15 = n6 + 0 + 0;
            short[] sArray2 = sArray;
            String string5 = string4;
            Graphics graphics4 = b;
            h h6 = a[2];
            f.a(h6, graphics4, string5, sArray2, 93, n15, 0, 10, 17, -1, false);
            try {
                f.a(d, 0, h.a, 0, 1000);
            }
            catch (Exception exception) {}
            String string6 = string4 = f.a(a[2], string4, 136);
            h h7 = a[2];
            h7.a(string6, null);
            n6 += h.f / 18 * 18 + 18;
        }
        int n16 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
        Graphics graphics5 = b;
        h h8 = a[9];
        h8.a(graphics5, n16, 160, 202, 0, 0, 0);
    }

    static void a(int n2, int n3, int n4, int n5) {
        if (n3 == -2) {
            n3 = f.d.H;
        }
        bf = 3;
        aL = 6;
        aM = 158;
        H = false;
        f.a(103, n2, n3, n4, n5);
    }

    private static boolean d(int n2, int n3) {
        if (n2 == -2) {
            n2 = f.d.H;
        }
        return f.a(n2, n3, false);
    }

    private static boolean a(int n2, int n3, boolean bl) {
        if (n2 == -2) {
            n2 = f.d.H;
        }
        if (f.c(5) || f.c(11)) {
            int n4;
            int n5;
            c = true;
            if (aD != aC - 1) {
                ++aD;
                return false;
            }
            if (!(ar - 1 <= 0 || bl || (n5 = i[(n4 = ap + (2 + (i[ap + 1] << 1))) + 0] & 0xFF) != 151 && n5 != 160 && n5 != 164 || aG != 2)) {
                if (n3 != -1) {
                    d d2 = d.a(n2);
                    d2.a.a(n3, -1);
                }
                return true;
            }
            if (aG == 2) {
                f.b(-1);
                aG = 1;
                if (n3 != -1) {
                    d d3 = d.a(n2);
                    d3.a.a(n3, -1);
                }
                return false;
            }
        } else {
            if (aG == 0) {
                if (n3 != -1) {
                    d d4 = d.a(n2);
                    d4.a.a(n3, -1);
                }
                return true;
            }
            if (aG == 2) {
                return false;
            }
        }
        return false;
    }

    private static void x(int n2) {
        f.b(7);
        d.c(n2);
        d.a(0, d);
        d.c = 500;
        bA = 0;
        au = true;
        a[0].a(16, 1);
        g g2 = a[0];
        a[0].a = 88;
        g2.b = 48;
    }

    private static boolean g() {
        if ((bA += cz * 100 >> 10) > 100) {
            bA = 100;
        }
        g g2 = a[0];
        int n2 = g2.d;
        if (u) {
            a[0].a(16, 1);
            g g3 = a[0];
            a[0].a = 88;
            g3.b = 48;
        }
        a[0].b(cz);
        if ((f.c(5) || f.c(11)) && n2 == 16 && a[0].a()) {
            if (d.c <= 0) {
                au = false;
                return true;
            }
            return false;
        }
        return false;
    }

    private static void y(int n2) {
        a[0].b();
        if (a[0].a()) {
            f.a(2, 0, f.d(168), 88, 74, 3);
            int n3 = -1;
            int n4 = n2 / 100;
            switch (n4) {
                case 0: {
                    n3 = 785;
                    break;
                }
                case 1: {
                    n3 = 803;
                    break;
                }
                case 2: {
                    n3 = 815;
                    break;
                }
                case 3: {
                    n3 = 821;
                    break;
                }
                case 4: {
                    n3 = 833;
                    break;
                }
                case 5: {
                    n3 = 845;
                    break;
                }
                case 6: {
                    n3 = 863;
                }
            }
            try {
                f.a(h.a, 0, d, 0, 1000);
            }
            catch (Exception exception) {}
            int n5 = n3 + n2 % 100 * 3;
            String string = f.a(f.d(n5));
            String string2 = string.toUpperCase();
            short[] sArray = f.a(a[3], string2, 146, 85);
            a[3].c(0);
            short[] sArray2 = sArray;
            String string3 = string2;
            Graphics graphics = b;
            h h2 = a[3];
            f.a(h2, graphics, string3, sArray2, 88, 87, 0, 10, 17, -1, false);
            int n6 = n3 + 1 + n2 % 100 * 3;
            string2 = f.a(f.d(n6));
            sArray = f.a(a[2], string2, 146, 85);
            a[2].c(0);
            short[] sArray3 = sArray;
            String string4 = string2;
            Graphics graphics2 = b;
            h h3 = a[2];
            f.a(h3, graphics2, string4, sArray3, 88, 120, 0, 10, 33, -1, false);
            try {
                f.a(d, 0, h.a, 0, 1000);
            }
            catch (Exception exception) {}
            int n7 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
            Graphics graphics3 = b;
            h h4 = a[9];
            h4.a(graphics3, n7, 150, 150, 0, 0, 0);
        }
    }

    private static void z(int n2) {
        f.a(100, 0, n2, -1, -1);
    }

    private static boolean h() {
        return bL != 2 && (bL != 1 || !aA);
    }

    private static void r(int n2, int n3) {
        aS = n2;
        aT = n3;
        f.c(7);
    }

    private static boolean i() {
        return bL != 7 && !al;
    }

    private static void ar() {
        f.A(1);
    }

    private static void A(int n2) {
        if (at && !al && n2 == 1) {
            return;
        }
        a[0].a(13, 1);
        g g2 = a[0];
        a[0].a = 88;
        g2.b = 93;
        if (al) {
            f.a[19] = new g(d.b[f.d.L], 136, 151);
            if (bc > bb) {
                a[19].a(36, -1);
            } else {
                a[19].a(24, -1);
            }
        }
        f.b(11);
    }

    private static boolean j() {
        return f.h(1);
    }

    private static boolean h(int n2) {
        if (at && !al && n2 == 1) {
            return true;
        }
        g g2 = a[0];
        int n3 = g2.d;
        if (u) {
            a[0].a(13, 1);
        } else if (n3 == 13 && a[0].a()) {
            a[0].a(14, -1);
        }
        if (al) {
            a[19].b(cz);
        }
        a[0].b(cz);
        if ((f.c(5) || f.c(11)) && n3 == 14) {
            if (al) {
                f.a[19] = null;
                f.J();
            }
            al = false;
            d = true;
            return true;
        }
        return false;
    }

    private static void B(int n2) {
        f.s(n2, 1);
    }

    private static void s(int n2, int n3) {
        if (at && !al && n3 == 1) {
            return;
        }
        g g2 = a[0];
        a[0].a = 88;
        g2.b = 93;
        a[0].b();
        g g3 = a[0];
        if (g3.d == 14) {
            if (!al || n2 == 955) {
                String string = f.a(f.a(n2));
                string = f.a(a[2], string, 146);
                int n4 = f.a[3].g;
                h h2 = a[3];
                a[3].g = 10;
                f.a(2, 0, string, 88, 88, 17);
                int n5 = n4;
                h h3 = a[3];
                a[3].g = n5;
            } else {
                f.a(2, 0, f.d(1711), 88, 67, 3);
                boolean bl = false;
                boolean bl2 = false;
                f.a(2, 0, f.d(1712) + " " + bc, 15, 99, 20);
                f.a(2, 0, f.d(1713) + " " + bb, 15, 110, 20);
                f.a(2, 0, f.d(1714) + " " + ba, 15, 121, 20);
                g g4 = a[19];
                g4.a.c(d.c(f.d.L, f.d.e[1]));
                g g5 = a[19];
                a[19].a.o = f.d.e[1];
                a[19].b();
            }
            int n6 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
            Graphics graphics = b;
            h h4 = a[9];
            h4.a(graphics, n6, 157, 172, 0, 0, 0);
        }
    }

    private static void e(int n2, int n3, int n4, int n5) {
        f.a(115, n2, n3, n4, n5);
        ad = true;
        d.a = false;
        d.C = n2;
    }

    private static boolean i(int n2) {
        d d2 = d.a(n2);
        int n3 = f.p();
        f.a(-2, 5, false);
        if (d2.G == 15) {
            if (n3 == 18) {
                d.w();
            }
            if (d.a) {
                ad = false;
                d.a(0, d);
                f.a(-2, -1, false);
                return true;
            }
            if (d.t != 6) {
                d.a(6, d);
            }
        } else {
            if (n3 == 18) {
                d2.x();
            }
            if (d.a) {
                ad = false;
                f.a(-2, -1, false);
                return true;
            }
        }
        return false;
    }

    private static void t(int n2, int n3) {
        d.a(0, d);
        bf = 0;
        aL = 6;
        aM = 158;
        H = false;
        bg = 0;
        f.a(103, n2, n3, 0, -1);
    }

    private static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        switch (bf) {
            case 0: {
                if (!f.d(-1, -1) && aG != 1) break;
                int n11 = n2;
                String string = f.a(a[2], f.a(f.d(n11)), 143);
                int n12 = n3;
                String string2 = f.a(a[2], f.a(f.d(n12)), 143);
                f.a(a[2], string);
                bh = h.f;
                f.a(a[2], string2);
                bi = h.f;
                aG = 2;
                bf = 1;
                int n13 = n2;
                int n14 = n3;
                c = f.d(n13) + "\n" + f.d(n14);
                c = f.a(c);
                aL = 17;
                aM = 143;
                aN = 140;
                aK = 140;
                aZ = bh + bi;
                if (140 + aZ > 209) {
                    H = true;
                } else {
                    H = false;
                    aK += 69 - aZ >> 1;
                }
                f.a(103, -2, f.d.H, -1, -1);
                break;
            }
            case 1: {
                int n15;
                int n16;
                int n17;
                if (f.c(5) || f.c(11)) {
                    if (bg + 1 == n4) {
                        f.a(120, n5, -1, -1, -1);
                    }
                    if (bg == 0) {
                        n17 = n7;
                        n16 = n8;
                    } else {
                        n17 = n9;
                        n16 = n10;
                    }
                    bf = 2;
                    aL = 6;
                    aM = 158;
                    H = false;
                    f.a(103, n17, n6, n16, -1);
                } else if (f.c(1) || f.c(8)) {
                    bg = 0;
                    if (H) {
                        aP = 0;
                        if ((aN += bh) > 140) {
                            aN = 140;
                        }
                    }
                } else if (f.c(2) || f.c(14)) {
                    bg = 1;
                    if (H) {
                        aP = 0;
                        if ((aN -= bi) + aZ < 209) {
                            aN += 209 - (aN + aZ);
                        }
                    }
                } else if (aG == 2) {
                    aL = 17;
                    aM = 143;
                }
                if (!H) break;
                a[9].b(cz);
                if (aK == aN) break;
                if ((aP += cz) > 1000) {
                    aP = 1000;
                }
                if ((n17 = aN - aK < 0 ? -1 : 1) == (aN - (aK += (n16 = f.a(((n15 = aP) << 8) / 1000 * (aN - aK))) != 0 ? n16 : n17) < 0 ? -1 : 1)) break;
                aK = aN;
                break;
            }
            case 2: {
                if (!f.d(-1, -1)) break;
                return true;
            }
        }
        return false;
    }

    private static void u(int n2, int n3) {
        d.a(0, d);
        bf = 0;
        aL = 6;
        aM = 158;
        H = false;
        bg = 0;
        f.a(103, n2, n3, 0, -1);
    }

    private static boolean a(int n2, int n3, int n4, int n5) {
        switch (bf) {
            case 0: {
                if (!f.d(-1, -1) && aG != 1) break;
                int n6 = n2;
                String string = f.a(a[2], f.a(f.d(n6)), 143);
                int n7 = n3;
                String string2 = f.a(a[2], f.a(f.d(n7)), 143);
                f.a(a[2], string);
                bh = h.f;
                f.a(a[2], string2);
                bi = h.f;
                aG = 2;
                bf = 1;
                int n8 = n2;
                int n9 = n3;
                c = f.d(n8) + "\n" + f.d(n9);
                c = f.a(c);
                aL = 17;
                aM = 143;
                aN = 140;
                aK = 140;
                aZ = bh + bi;
                if (140 + aZ > 209) {
                    H = true;
                } else {
                    H = false;
                    aK += 69 - aZ >> 1;
                }
                f.a(103, -2, f.d.H, -1, -1);
                break;
            }
            case 1: {
                int n10;
                int n11;
                int n12;
                if (f.c(5) || f.c(11)) {
                    int n13 = bg == 0 ? n4 : n5;
                    bf = 2;
                    f.a(116, n13, -1, -1, -1);
                    f.c(0);
                    return true;
                }
                if (f.c(1) || f.c(8)) {
                    bg = 0;
                    if (H) {
                        aP = 0;
                        if ((aN += bh) > 140) {
                            aN = 140;
                        }
                    }
                } else if (f.c(2) || f.c(14)) {
                    bg = 1;
                    if (H) {
                        aP = 0;
                        if ((aN -= bi) + aZ < 209) {
                            aN += 209 - (aN + aZ);
                        }
                    }
                } else if (aG == 2) {
                    aL = 17;
                    aM = 143;
                }
                if (!H) break;
                a[9].b(cz);
                if (aK == aN) break;
                if ((aP += cz) > 1000) {
                    aP = 1000;
                }
                if ((n12 = aN - aK < 0 ? -1 : 1) == (aN - (aK += (n11 = f.a(((n10 = aP) << 8) / 1000 * (aN - aK))) != 0 ? n11 : n12) < 0 ? -1 : 1)) break;
                aK = aN;
                break;
            }
            case 2: {
                return true;
            }
        }
        return false;
    }

    private static void as() {
        ar = true;
        bS = 2;
        f.a(21);
    }

    private static boolean k() {
        if (f.p() == 11 || f.p() == 5 || bS == 0 && f.p() == 18) {
            ++bS;
        }
        if (bS >= 8) {
            f.a(15);
            ar = false;
            au = false;
            return true;
        }
        if (bS == 1) {
            au = true;
        }
        if (bS == 2) {
            f.aL();
            f.a(21);
        }
        return false;
    }

    private static void at() {
        if (bS < 8) {
            f.a(1024 + bS, a[bS][2], a[bS][3], a[bS][4] == 1, a[bS][5] == 1, a[bS][6]);
            if (bS == 0) {
                int n2 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
                Graphics graphics = b;
                h h2 = a[9];
                h2.a(graphics, n2, 150, 170, 0, 0, 0);
                return;
            }
            if (bS == 1) {
                int n3 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
                Graphics graphics = b;
                h h3 = a[9];
                h3.a(graphics, n3, 163, 144, 0, 0, 0);
            }
        }
    }

    private static void C(int n2) {
        ad = true;
        d.C = n2;
        f.c(d.a(n2));
    }

    private static boolean b(int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        int n8;
        int n9;
        d d2 = d.a(n2);
        if (n3 == f.a(d2.R) && n4 == f.a(d2.Q)) {
            f.b(d2);
            ad = false;
            d.C = -1;
            return true;
        }
        int n10 = n3;
        int n11 = n5 * ((n10 << 8) - d2.R);
        int n12 = n3;
        if ((n12 << 8) - d2.R < 0) {
            int n13 = n3;
            n9 = -((n13 << 8) - d2.R);
        } else {
            int n14 = n3;
            n9 = (n14 << 8) - d2.R;
        }
        int n15 = n4;
        if ((n15 << 8) - d2.Q < 0) {
            int n16 = n4;
            n8 = -((n16 << 8) - d2.Q);
        } else {
            int n17 = n4;
            n8 = (n17 << 8) - d2.Q;
        }
        int n18 = n11 / (n9 + n8);
        int n19 = n4;
        int n20 = n5 * ((n19 << 8) - d2.Q);
        int n21 = n3;
        if ((n21 << 8) - d2.R < 0) {
            int n22 = n3;
            n7 = -((n22 << 8) - d2.R);
        } else {
            int n23 = n3;
            n7 = (n23 << 8) - d2.R;
        }
        int n24 = n4;
        if ((n24 << 8) - d2.Q < 0) {
            int n25 = n4;
            n6 = -((n25 << 8) - d2.Q);
        } else {
            int n26 = n4;
            n6 = (n26 << 8) - d2.Q;
        }
        int n27 = n20 / (n7 + n6);
        int n28 = n18;
        d2.R += (n28 << 8) * cz >> 10;
        int n29 = n27;
        d2.Q += (n29 << 8) * cz >> 10;
        if ((f.a(d2.R) - n3 < 0 ? -(f.a(d2.R) - n3) : f.a(d2.R) - n3) < 8) {
            int n30 = n3;
            d2.R = n30 << 8;
        }
        if ((f.a(d2.Q) - n4 < 0 ? -(f.a(d2.Q) - n4) : f.a(d2.Q) - n4) < 8) {
            int n31 = n4;
            d2.Q = n31 << 8;
        }
        return false;
    }

    private static void D(int n2) {
        d.e = f.a(f.d.R);
        d.f = f.a(f.d.Q);
        aE = true;
        aF = false;
        bO = n2;
        H = 0;
    }

    private static boolean l() {
        return !aE;
    }

    private static void c(byte[] byArray) {
        int n2 = 0;
        f.ak();
        as = 0;
        ay = 1;
        az = 0;
        aA = 0;
        aB = 0;
        block5: while (n2 < byArray.length) {
            int n3 = f.a(byArray, n2) & 0xFF;
            ++n2;
            if (n3 == 1) {
                cl = f.a(byArray, n2 += 8);
                n2 += 2;
                if (ck == -1) {
                    ck = cl;
                }
                if (bZ <= 0 || ai && i[bD][8] == -1) {
                    cm = f.a(byArray, n2);
                    n2 += 2;
                    continue;
                }
                n2 += 2;
                continue;
            }
            if (n3 == 21) {
                n2 += 2;
                n2 += 2;
                n2 += 2;
                cn = f.a(byArray, n2 += 2);
                n2 += 2;
                if (cn == ck) {
                    bE = !V || aH ? (int)f.a(byArray, n2) : -1;
                }
                n2 += 2;
                continue;
            }
            if (n3 == 101) {
                if (cn == ck || cn == 10) {
                    n2 = f.a(byArray, n2 - 1);
                    continue;
                }
                n2 = f.b(byArray, n2 - 1);
                continue;
            }
            short s = f.a(byArray, n2 += 6);
            n2 += 2;
            n2 += s << 1;
            if (cn != ck && cn != 10) continue;
            switch (n3) {
                case 4: 
                case 6: 
                case 16: 
                case 17: 
                case 25: 
                case 26: 
                case 51: {
                    ++ay;
                    continue block5;
                }
                case 52: {
                    ++az;
                    continue block5;
                }
                case 53: 
                case 54: 
                case 55: 
                case 56: {
                    ++aA;
                    continue block5;
                }
            }
        }
    }

    private static void d(byte[] byArray) {
        int n2 = 0;
        int[] nArray = h.a(null);
        d = new d[ay];
        e = new d[az];
        c = new d[aA];
        a = new m[as];
        F = new int[as];
        E = new int[aB * 8];
        g = new int[3][];
        f.g[0] = new int[ay];
        f.g[1] = new int[aA];
        f.g[2] = new int[an + 20];
        C = new int[aA];
        f.al();
        as = 0;
        ay = 1;
        az = 0;
        aA = 0;
        n2 = 0;
        aB = 0;
        while (n2 < byArray.length) {
            int n3;
            int n4;
            short s;
            short s2;
            short s3;
            int n5 = f.a(byArray, n2) & 0xFF;
            ++n2;
            if (n5 == 21) {
                cn = f.a(byArray, n2 += 8);
                n2 += 2;
                n2 += 2;
                continue;
            }
            if (n5 == 101) {
                if (ck == cn || cn == 10) {
                    n2 = f.a(byArray, n2 - 1, g[2]);
                    continue;
                }
                n2 = f.b(byArray, n2 - 1);
                continue;
            }
            if (n5 == 15) {
                if (cn == cl && d == null) {
                    s3 = f.a(byArray, n2);
                    s2 = f.a(byArray, n2 += 2);
                    s = f.a(byArray, n2 += 2);
                    n4 = f.a(byArray, n2 += 2);
                    n2 += 2;
                    nArray[0] = n5;
                    nArray[1] = s3;
                    nArray[2] = s2;
                    nArray[3] = s;
                    for (n3 = 0; n3 < n4; ++n3) {
                        nArray[4 + n3] = f.a(byArray, n2);
                        n2 += 2;
                    }
                    d = d.a(nArray);
                    continue;
                }
                s3 = f.a(byArray, n2 += 6);
                n2 += 2;
                n2 += s3 << 1;
                continue;
            }
            if (cn == ck || cn == 10) {
                s3 = f.a(byArray, n2);
                s2 = f.a(byArray, n2 += 2);
                s = f.a(byArray, n2 += 2);
                n4 = f.a(byArray, n2 += 2);
                n2 += 2;
                nArray[0] = n5;
                nArray[1] = s3;
                nArray[2] = s2;
                nArray[3] = s;
                for (n3 = 0; n3 < n4; ++n3) {
                    nArray[4 + n3] = f.a(byArray, n2);
                    n2 += 2;
                }
                switch (n5) {
                    case 4: 
                    case 6: 
                    case 16: 
                    case 17: 
                    case 25: 
                    case 26: 
                    case 51: {
                        f.d[f.ay] = d.a(nArray);
                        f.g[0][f.ay] = s3;
                        ++ay;
                        break;
                    }
                    case 52: {
                        f.e[f.az] = d.a(nArray);
                        if (f.e[f.az].e[10] == 1) {
                            au = az;
                        }
                        ++az;
                        break;
                    }
                    case 53: 
                    case 54: 
                    case 55: 
                    case 56: {
                        f.c[f.aA] = d.a(nArray);
                        f.g[1][f.aA] = s3;
                        f.C[f.aA] = s3;
                        ++aA;
                        break;
                    }
                    default: {
                        d.a(nArray);
                    }
                }
                B = g[2];
                continue;
            }
            s3 = f.a(byArray, n2 += 6);
            n2 += 2;
            n2 += s3 << 1;
        }
        f.d[0] = d;
        f.g[0][0] = f.d.H;
    }

    private static void e(byte[] byArray) {
        int n2 = 0;
        block5: while (n2 < byArray.length) {
            int n3 = f.a(byArray, n2) & 0xFF;
            ++n2;
            if (n3 == 101) {
                n2 = f.a(byArray, n2 - 1);
                continue;
            }
            short s = f.a(byArray, n2 += 6);
            n2 += 2;
            n2 += s << 1;
            switch (n3) {
                case 4: 
                case 6: 
                case 16: 
                case 17: 
                case 25: 
                case 26: 
                case 51: {
                    ++ay;
                    continue block5;
                }
                case 52: {
                    ++az;
                    continue block5;
                }
                case 53: 
                case 54: 
                case 55: 
                case 56: {
                    ++aA;
                    continue block5;
                }
            }
        }
        e = new d[az];
    }

    private static void f(byte[] byArray) {
        int n2;
        int n3 = 0;
        int[] nArray = h.a(null);
        az = 0;
        n3 = 0;
        block5: while (n3 < byArray.length) {
            int n4 = f.a(byArray, n3) & 0xFF;
            ++n3;
            if (n4 == 101) {
                n3 = f.a(byArray, n3 - 1, g[2]);
                continue;
            }
            n2 = f.a(byArray, n3);
            short s = f.a(byArray, n3 += 2);
            short s2 = f.a(byArray, n3 += 2);
            int n5 = f.a(byArray, n3 += 2);
            n3 += 2;
            nArray[0] = n4;
            nArray[1] = n2;
            nArray[2] = s;
            nArray[3] = s2;
            for (int i2 = 0; i2 < n5; ++i2) {
                nArray[4 + i2] = f.a(byArray, n3);
                n3 += 2;
            }
            switch (n4) {
                case 4: 
                case 6: 
                case 16: 
                case 17: 
                case 25: 
                case 26: 
                case 51: {
                    nArray[1] = nArray[1] + 10000;
                    f.d[f.ay] = d.a(nArray);
                    f.g[0][f.ay] = n2 + 10000;
                    ++ay;
                    continue block5;
                }
                case 52: {
                    nArray[1] = nArray[1] + 10000;
                    f.e[f.az] = d.a(nArray);
                    if (f.e[f.az].e[10] == 1) {
                        au = az;
                    }
                    ++az;
                    continue block5;
                }
                case 53: 
                case 54: 
                case 55: 
                case 56: {
                    nArray[1] = nArray[1] + 10000;
                    f.c[f.aA] = d.a(nArray);
                    f.g[1][f.aA] = n2 + 10000;
                    f.C[f.aA] = n2 + 10000;
                    ++aA;
                    continue block5;
                }
            }
            nArray[1] = nArray[1] + 10000;
            d.a(nArray);
        }
        f.a(g);
        for (n2 = 0; n2 < 3; ++n2) {
            f.g[n2] = null;
        }
        g = null;
    }

    private static void au() {
        d = null;
        e = null;
        c = null;
        c = null;
        f.am();
    }

    private static void d(d d2) {
        c = d2;
    }

    private static void E(int n2) {
        av = n2;
    }

    private static void av() {
        av = 0;
        for (int i2 = 0; i2 < c.length; ++i2) {
            d.c(c[i2]);
        }
    }

    private static void aw() {
        switch (av) {
            case 0: {
                if (ar > 0) {
                    return;
                }
                for (int i2 = 0; i2 < c.length; ++i2) {
                    d.d(c[i2]);
                }
                switch (bL) {
                    case 6: 
                    case 9: 
                    case 20: 
                    case 21: 
                    case 25: 
                    case 26: 
                    case 27: {
                        return;
                    }
                }
                if ((br -= cz) > 0) break;
                f.c(U[ck], false);
                br = 40000;
                return;
            }
            case 1: {
                if (bL == 9) {
                    return;
                }
                f.e();
            }
        }
    }

    private static void ax() {
        if (av == 1) {
            f.ap();
        }
    }

    private static void ay() {
        at = -1;
        for (int i2 = 0; i2 < e.length; ++i2) {
            int n2 = f.a(f.e[i2].R);
            int n3 = n2 + f.e[i2].e[0];
            int n4 = f.a(f.e[i2].Q);
            int n5 = n4 + f.e[i2].e[1];
            if (f.c.a == null || !f.a(n2, n4, n3, n5, f.a(f.c.a.R), f.a(f.c.a.Q))) continue;
            at = i2;
            return;
        }
    }

    private static void g(byte[] byArray) {
        int n2 = 0;
        block4: while (n2 < byArray.length) {
            int n3;
            int n4 = f.a(byArray, n2) & 0xFF;
            ++n2;
            if (n4 != 200 && n4 != 201) {
                n2 = f.a(byArray, n2 - 1, g[2]);
                continue;
            }
            int n5 = f.a(byArray, n2);
            n2 += 2;
            int[] nArray = new int[n5];
            for (n3 = 0; n3 < n5; ++n3) {
                nArray[n3] = f.a(byArray, n2);
                n2 += 2;
            }
            switch (n4) {
                case 200: {
                    for (n3 = 0; n3 < n5 - 1; ++n3) {
                        f.h[nArray[0]][n3] = nArray[n3 + 1];
                    }
                    continue block4;
                }
                case 201: {
                    for (n3 = 0; n3 < n5 - 1; ++n3) {
                        f.i[nArray[0] - 1][n3] = nArray[n3 + 1];
                    }
                    continue block4;
                }
            }
        }
    }

    private static void az() {
        int n2;
        int n3;
        int n4;
        bk = g.a[0][2];
        bl = g.a[0][3];
        for (n4 = 0; n4 < e.length; ++n4) {
            if (f.e[n4].e[10] != 1) continue;
            int n5 = f.e[n4].e[8] / 12;
            int n6 = bk;
            bk = Math.min(n6, n5);
            int n7 = f.e[n4].e[9] / 12;
            int n8 = bl;
            bl = Math.min(n8, n7);
        }
        bj = 3;
        h h2 = c;
        I = new int[h2.n];
        for (n4 = 0; n4 < I.length; ++n4) {
            f.I[n4] = -1;
        }
        for (n4 = 0; n4 < bl; ++n4) {
            for (n3 = 0; n3 < bk; ++n3) {
                n2 = g.a(0, n3, n4);
                if (n2 >= 255 || I[n2 = c.b(n2, 0)] != -1) continue;
                int[] nArray = (int[])c.a(n2);
                int n9 = 0;
                int n10 = 0;
                int n11 = 0;
                for (int i2 = 0; i2 < 144; ++i2) {
                    n9 += nArray[i2] >> 16 & 0xFF;
                    n10 += nArray[i2] >> 8 & 0xFF;
                    n11 += nArray[i2] & 0xFF;
                }
                n9 = n9 / 144 << 16 & 0xFF0000;
                n10 = n10 / 144 << 8 & 0xFF00;
                n11 = n11 / 144 & 0xFF;
                f.I[n2] = n9 | n10 | n11;
            }
        }
        for (n3 = 0; n3 < I.length; ++n3) {
            if (I[n3] == -1) continue;
            for (n2 = 0; n2 < I.length; ++n2) {
                if (I[n2] == -1) continue;
                n4 = ((I[n3] >> 16 & 0xFF) > (I[n2] >> 16 & 0xFF) ? I[n3] >> 16 & 0xFF : I[n2] >> 16 & 0xFF) - ((I[n3] >> 16 & 0xFF) < (I[n2] >> 16 & 0xFF) ? I[n3] >> 16 & 0xFF : I[n2] >> 16 & 0xFF);
                n4 += ((I[n3] >> 8 & 0xFF) > (I[n2] >> 8 & 0xFF) ? I[n3] >> 8 & 0xFF : I[n2] >> 8 & 0xFF) - ((I[n3] >> 8 & 0xFF) < (I[n2] >> 8 & 0xFF) ? I[n3] >> 8 & 0xFF : I[n2] >> 8 & 0xFF);
                if ((n4 += ((I[n3] & 0xFF) > (I[n2] & 0xFF) ? I[n3] & 0xFF : I[n2] & 0xFF) - ((I[n3] & 0xFF) < (I[n2] & 0xFF) ? I[n3] & 0xFF : I[n2] & 0xFF)) >= 15) continue;
                f.I[n3] = (I[n3] >> 16 & 0xFF) + (I[n2] >> 16 & 0xFF) >> 1 << 16 | (I[n3] >> 8 & 0xFF) + (I[n2] >> 8 & 0xFF) >> 1 << 8 | (I[n3] & 0xFF) + (I[n2] & 0xFF) >> 1;
                f.I[n2] = I[n3];
            }
        }
        a[21].a(65, -1);
    }

    private static void aA() {
        if (ar) {
            cb = a[bS][0];
            cc = a[bS][1];
        }
        int n2 = f.c();
        int n3 = f.b();
        if (ar) {
            if (n2 == 11 || n2 == 5 || bS == 8 && f.p() == 19) {
                if (++bS > 8) {
                    bS = 8;
                    f.aL();
                    f.a(15);
                    au = false;
                } else if (bS != 8 && bS == 9 && at) {
                    bS += 3;
                    f.a(-4, -1, false);
                }
            } else if (n2 != 19 && aP && bS != 8) {
                // empty if block
            }
        } else {
            if (n3 == 12 || n3 == 4) {
                if ((cb += 175 * cz >> 10) > bk * bj - 153) {
                    cb = bk * bj - 153;
                }
            } else if (n3 == 10 || n3 == 3) {
                if ((cb -= 175 * cz >> 10) < 0) {
                    cb = 0;
                }
            } else if (n3 == 14 || n3 == 2) {
                if ((cc += 175 * cz >> 10) > bl * bj - 137) {
                    cc = bl * bj - 137;
                }
            } else if ((n3 == 8 || n3 == 1) && (cc -= 175 * cz >> 10) < 0) {
                cc = 0;
            }
            if (O) {
                cb = 0;
            }
            if (P) {
                cc = 0;
            }
            if (n2 == 18) {
                f.a(15);
                au = false;
            }
        }
        a[21].b(cz);
    }

    private static void aB() {
        int n2 = 11;
        int n3 = 33;
        if (O) {
            n2 = 11 + (153 - bk * bj >> 1);
        }
        if (P) {
            n3 = 33 + (137 - bl * bj >> 1);
        }
        f.b(b, 11, 33, 153, 137);
        String string = f.d(785);
        int n4 = n3 - 20;
        int n5 = cw >> 1;
        String string2 = string.toUpperCase();
        Graphics graphics = b;
        h h2 = a[3];
        h2.a(graphics, string2, n5, n4, 17, true);
        b.setColor(0);
        f.c(b, 11, 33, 153, 137);
        int n6 = -1;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0 > cc / bj ? 0 : cc / bj;
        int n12 = cc / bj + 137 / bj + (P ? 0 : 1) < bl ? cc / bj + 137 / bj + (P ? 0 : 1) : bl;
        int n13 = 0 > cb / bj ? 0 : cb / bj;
        int n14 = cb / bj + 153 / bj + (O ? 0 : 1) < bk ? cb / bj + 153 / bj + (O ? 0 : 1) : bk;
        for (int i2 = n11; i2 < n12; ++i2) {
            int n15;
            n8 = -1;
            n9 = n13;
            n10 = n14;
            for (n15 = n9; n15 < n10; ++n15) {
                n6 = g.a(0, n15, i2);
                if (n6 >= 255) {
                    n6 = 0;
                }
                n6 = c.b(n6, 0);
                n6 = I[n6];
                if (n8 == -1) {
                    n8 = n6;
                    continue;
                }
                if (n6 == n8) continue;
                int n16 = n15 - n9;
                int n17 = n8;
                b.setColor(n17);
                int n18 = bj;
                int n19 = bj * n16;
                int n20 = n3 + i2 * bj - cc;
                int n21 = n2 + n9 * bj - cb;
                f.c(b, n21, n20, n19, n18);
                n8 = n6;
                n9 = n15;
            }
            if (n6 != n8) continue;
            n15 = n10 - n9;
            int n22 = n8;
            b.setColor(n22);
            int n23 = bj;
            int n24 = bj * n15;
            int n25 = n3 + i2 * bj - cc;
            int n26 = n2 + n9 * bj - cb;
            f.c(b, n26, n25, n24, n23);
        }
        d d2 = d.a[1];
        while (d2 != null) {
            if (d2.R < 0 || d2.Q < 0 || f.a(d2.R) > g.a[0][2] * 12 || f.a(d2.Q) > g.a[0][3] * 12 || d2.g) {
                d2 = d2.b;
                continue;
            }
            if (d2.H == 10271 && N[11] > 0) {
                d2 = d2.b;
                continue;
            }
            if (d2.H == 10270 && N[11] > 1) {
                d2 = d2.b;
                continue;
            }
            if (d2.G != 4 && d2.G != 15 && d2.G != 23) {
                d2 = d2.b;
                continue;
            }
            n6 = n2 + f.a(d2.R) * bj / 12;
            n7 = n3 + f.a(d2.Q) * bj / 12;
            if (d2.G == 15) {
                int n27 = n7 - cc + -8;
                int n28 = n6 - cb + 0;
                Graphics graphics2 = b;
                h h3 = a[9];
                h3.a(graphics2, 55, n28, n27, 0, 0, 0);
            } else if (d2.G == 4) {
                if (!(d2.e[17] != 1 || at || ar && bS <= 9)) {
                    int n29 = n7 - cc;
                    int n30 = n6 - cb;
                    Graphics graphics3 = b;
                    h h4 = a[9];
                    h4.a(graphics3, 53, n30, n29, 0, 0, 0);
                }
            } else if (d2.G == 23 && !ar) {
                int n31 = d2.e[0];
                String string3 = f.d(n31);
                f.a(3, 1, string3.toUpperCase(), n6 - cb, n7 - cc, 3);
            }
            d2 = d2.b;
        }
        if (!at) {
            for (n10 = 0; n10 < 3; ++n10) {
                if (n10 == ax || f[n10][0] <= 0) continue;
                for (n11 = 0; n11 < 5; ++n11) {
                    n12 = 2;
                    if (n11 > 0) {
                        n12 = 6 + 3 * (n11 - 1);
                    }
                    if (f[ax][n12] <= 0) continue;
                    n6 = n2 + f[n10][18 + (n11 << 1) + 0] * bj / 12;
                    n7 = n3 + f[n10][18 + (n11 << 1) + 1] * bj / 12;
                    int n32 = n7 - cc;
                    int n33 = n6 - cb;
                    Graphics graphics4 = b;
                    h h5 = a[9];
                    h5.a(graphics4, 47, n33, n32, 0, 0, 0);
                }
            }
            if (!(ax < 0 || ar && bS <= 8)) {
                for (n10 = 0; n10 < 5; ++n10) {
                    n11 = 2;
                    if (n10 > 0) {
                        n11 = 6 + 3 * (n10 - 1);
                    }
                    if (f[ax][n11] <= 0) continue;
                    n6 = n2 + f[ax][18 + (n10 << 1) + 0] * bj / 12;
                    n7 = n3 + f[ax][18 + (n10 << 1) + 1] * bj / 12;
                    int n34 = n7 - cc + 0;
                    int n35 = n6 - cb + 0;
                    g g2 = a[21];
                    a[21].a = n35;
                    g2.b = n34;
                    a[21].b();
                }
            }
        }
        f.b(b, 0, 0, 176, 208);
        Graphics graphics5 = b;
        h h6 = a[9];
        h6.a(graphics5, 52, 88, 104, 0, 0, 0);
        int n36 = 1109 + ck - 1;
        String string4 = f.d(n36);
        f.a(3, 0, string4.toUpperCase(), cw >> 1, 171, 3);
        if (!ar) {
            if (cb > 0) {
                Graphics graphics6 = b;
                h h7 = a[9];
                h7.a(graphics6, 35, 0, 12, 95, 0, 0, 0);
            }
            if (cb < bk * bj - 153) {
                Graphics graphics7 = b;
                h h8 = a[9];
                h8.a(graphics7, 31, 0, 164, 95, 0, 0, 0);
            }
            if (cc > 0) {
                int n37 = cw >> 1;
                Graphics graphics8 = b;
                h h9 = a[9];
                h9.a(graphics8, 29, 0, n37, 31, 0, 0, 0);
            }
            if (cc < bl * bj - 137) {
                int n38 = cw >> 1;
                Graphics graphics9 = b;
                h h10 = a[9];
                h10.a(graphics9, 33, 0, n38, 153, 0, 0, 0);
            }
        }
        ax = false;
    }

    private static void F(int n2) throws Exception {
        if (n2 == 0) {
            String string = "UTF-8";
            j = "UTF-8";
            a = new Image[3];
            a = new h[36];
            r = false;
            s = true;
            Z = false;
            bs = r[0];
        }
        if (n2 == 1) {
            f.a(2);
        }
    }

    private static void G(int n2) throws Exception {
        if (n2 == 0) {
            f.d();
            f.a("/5");
            f.a[0] = f.a(0, 1, true, true);
            f.d();
            f.a("/6");
            f.a[9] = f.a(21, 1, true, true);
            f.d();
            f.aa();
            ax = true;
            r = false;
        }
        if (n2 == 1 && e > 4000) {
            t = 1;
            g = 24;
            f = 0;
            f.a(4);
        }
        if (n2 == 2 && (ax || aP)) {
            b.setColor(-1);
            int n3 = cx;
            int n4 = cw;
            f.c(b, 0, 0, n4, n3);
            int n5 = cx - a[0].d(0) >> 1;
            int n6 = cw - a[0].c(0) >> 1;
            Graphics graphics = b;
            h h2 = a[0];
            h2.a(graphics, 0, n6, n5, 0, 0, 0);
            ax = false;
        }
        if (n2 == 3) {
            f.a[0] = null;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void H(int var0) throws Exception {
        block59: {
            if (var0 == 0) {
                f.a(-1, -1, false);
                f.h();
                f.J();
                f.o();
                if (f.f == 1) {
                    if (d.g == 0) {
                        f.a[15] = f.a[13];
                    } else if (d.g == 1) {
                        f.a[15] = f.a[12];
                    }
                    var101_1 = f.a[15];
                    f.a[15].a.o = f.P;
                }
                if (f.f != 0 && f.f != 2) {
                    if (f.bZ <= 0) {
                        f.a[16].a(26, -1);
                    }
                    f.aJ = f.cj != 11 || f.bZ > 0;
                    f.aI = true;
                    f.co = f.d[f.cj - 11][1];
                    f.cp = f.d[f.cj - 11][0];
                    if (f.cj != 11) {
                        if (f.cj == 17) {
                            f.cq = f.d[0][1];
                            f.cr = f.d[0][0];
                        } else if (f.cj == 12 && !f.ai) {
                            f.cq = f.d[6][1];
                            f.cr = f.d[6][0];
                        } else if (f.ai) {
                            f.cq = f.d[f.cj - 11][1];
                            f.cr = f.d[f.cj - 11][0];
                        } else {
                            f.cq = f.d[f.cj - 11 - 1][1] + 1;
                            f.cr = f.d[f.cj - 11 - 1][0];
                        }
                        f.cs = f.cq;
                        f.ct = f.cr;
                    } else {
                        f.cq = f.co;
                        f.cr = f.cp;
                        f.cs = f.co;
                        f.ct = f.cp;
                    }
                    f.cq += f.ca;
                    f.cs += f.ca;
                    f.co += f.bZ;
                    f.a[24].a(-1, 1);
                    f.a[24].a(66, 1);
                }
                f.cy = 0;
                if (f.a != null && f.a[15] != null) {
                    f.a[15] = null;
                }
                f.an = true;
            }
            if (var0 == 3) {
                if (f.f == 1 || f.f == 3) {
                    if (f.r) {
                        f.c(f.U[f.ck], false);
                        f.br = 40000;
                    }
                    if (f.bZ > 0 || f.aG) {
                        f.ca = f.bZ;
                        f.bZ = 0;
                        d.a = d.Y;
                    }
                }
                f.f = 5;
            }
            if (var0 != 1) break block59;
            f.i();
            f.ab();
            switch (f.f) {
                case 0: {
                    break;
                }
                case 1: 
                case 3: {
                    var36_2 = f.ab;
                    var2_3 = (var36_2 << 8) / f.ac;
                    var3_5 = f.a(var2_3 * f.af);
                    f.a[16].b(f.cz);
                    var100_7 = f.ae + -6 - 62;
                    var99_8 = f.ad + var3_5;
                    var98_9 = f.a[16];
                    f.a[16].a = var99_8;
                    var98_9.b = var100_7;
                }
            }
            if (f.c(11) || f.c(5) || f.f != 1 && f.f != 3) {
                f.a();
            }
            if (f.f) {
                f.ab = f.ac;
            }
            if (f.aJ) {
                var37_10 = f.cz;
                var2_3 = Math.min(var37_10, 75);
                f.a[24].b(var2_3);
            }
            if (!f.aJ) ** GOTO lbl-1000
            var105_11 = f.a[24];
            if (var105_11.e > 3 && f.aI) {
                f.aI = false;
                var2_3 = (f.cp - f.cr) * 32 + (f.co - f.cq);
                var3_5 = var2_3 * f.ab / f.ac;
                if (100 * f.ab / f.ac > 75) {
                    var3_5 = var2_3;
                }
                var4_12 = f.cq + f.cr * 32 + var3_5;
                f.ct = var4_12 / 32;
                f.cs = var4_12 % 32 + 1;
            } else if (f.aJ && f.a[24].a() && (f.ct != f.cp || f.cs != f.co)) {
                var2_3 = (f.cp - f.cr) * 32 + (f.co - f.cq);
                var3_5 = var2_3 * f.ab / f.ac;
                if (100 * f.ab / f.ac > 75) {
                    var3_5 = var2_3;
                }
                if (f.ct != (var4_12 = f.cq + f.cr * 32 + var3_5) / 32 || f.cs != var4_12 % 32 + 1) {
                    f.aI = true;
                    f.a[24].a(66, 1);
                }
            }
        }
        if (var0 == 4) {
            f.an = true;
        }
        if (var0 == 2) {
            if (f.an) {
                var53_15 = f.cx;
                var52_16 = f.cw;
                f.b(f.b, 0, 0, var52_16, var53_15);
                f.b.setColor(0);
                var73_17 = f.cx;
                var72_18 = f.cw;
                f.c(f.b, 0, 0, var72_18, var73_17);
                f.H();
                if (f.f == 4) {
                    var102_19 = f.a[5];
                    var11_20 = f.cx;
                    var10_21 = f.cw >> 1;
                    var8_22 = f.b;
                    var7_23 = var102_19.a;
                    var7_23.a(var8_22, 110, var10_21, var11_20, 0, 0, 0);
                } else if (f.f == 1 || f.f == 3) {
                    var1_24 = false;
                    if (f.aG || f.bZ > 0) {
                        var46_26 = 9746124;
                        f.b.setColor(var46_26);
                        var76_27 = f.cw;
                        f.c(f.b, 0, 53, var76_27, 2);
                        var80_28 = f.cw;
                        f.c(f.b, 0, 120, var80_28, 2);
                        var47_29 = 0xFFFFFF;
                        f.b.setColor(var47_29);
                        var84_30 = f.cw;
                        f.c(f.b, 0, 55, var84_30, 65);
                        if (f.ct == 5) {
                            var39_31 = f.cs;
                            f.cs = Math.min(var39_31, 28);
                        } else if (f.ct == 1) {
                            var41_32 = f.cs;
                            f.cs = Math.min(var41_32, 31);
                        } else {
                            var43_33 = f.cs;
                            f.cs = Math.min(var43_33, 30);
                        }
                        var5_34 = false;
                        var6_36 = f.bZ > 0 ? f.bY : 519 + (f.cj - 11);
                        var27_37 = var6_36;
                        var3_6 = f.a(f.a[2], f.a(f.d(var27_37)), 117);
                        var56_38 = f.cw;
                        f.b(f.b, 0, 55, var56_38, 65);
                        f.a(2, 0, var3_6, 10, 88, 6);
                        var61_39 = f.cx;
                        var60_40 = f.cw;
                        f.b(f.b, 0, 0, var60_40, var61_39);
                    } else {
                        if (f.ck == 6 && f.cj == 16) {
                            var4_13 = f.a(f.d(1114));
                        } else if (f.ck == -1) {
                            var4_13 = f.d(1113);
                        } else {
                            var30_41 = 1109 + f.ck - 1;
                            var4_13 = f.d(var30_41);
                        }
                        var26_42 = var4_13;
                        var25_43 = f.a[1];
                        var25_43.a(var26_42, null);
                        var5_35 = f.a[1].g;
                        var48_44 = 9746124;
                        f.b.setColor(var48_44);
                        var88_45 = f.cw;
                        var87_46 = 156 - var5_35 - 2;
                        f.c(f.b, 0, var87_46, var88_45, 2);
                        var92_47 = f.cw;
                        var91_48 = 156 + var5_35;
                        f.c(f.b, 0, var91_48, var92_47, 2);
                        var49_49 = 0xFFFFFF;
                        f.b.setColor(var49_49);
                        var97_50 = var5_35 * 2;
                        var96_51 = f.cw;
                        var95_52 = 156 - var5_35;
                        f.c(f.b, 0, var95_52, var96_51, var97_50);
                        f.a(1, 0, var4_13, f.cw >> 1, 156, 3);
                    }
                    var4_14 = f.cx + -31;
                    if (f.aG || f.bZ > 0) {
                        var4_14 = 185;
                    }
                    if (!f.f) {
                        if (!f.f) {
                            var33_53 = f.d(36);
                            f.a(3, 0, var33_53.toUpperCase(), f.cw >> 1, var4_14, 3);
                        }
                        var103_54 = f.a[5];
                        var17_55 = f.cx - 0;
                        var16_56 = (f.cw >> 1) - 0;
                        var14_57 = f.b;
                        var13_58 = var103_54.a;
                        var13_58.a(var14_57, 110, var16_56, var17_55, 0, 0, 0);
                        f.ac();
                    }
                } else {
                    var104_59 = f.a[5];
                    var23_60 = f.cx - 0;
                    var22_61 = (f.cw >> 1) - 0;
                    var20_62 = f.b;
                    var19_63 = var104_59.a;
                    var19_63.a(var20_62, 110, var22_61, var23_60, 0, 0, 0);
                    f.ac();
                }
                if (f.f != 4) {
                    f.an = false;
                    return;
                }
            } else {
                f.ac();
                if (f.f == 1 || f.f == 3) {
                    var1_25 = f.cx + -31;
                    if (f.aG || f.bZ > 0) {
                        var1_25 = 185;
                    }
                    if (f.f) {
                        var2_4 = f.d(38);
                        f.a(f.a[3], var2_4);
                        var3_5 = h.e + 0;
                        var4_12 = h.f;
                        var65_64 = var4_12 + 5;
                        var64_65 = var3_5;
                        var63_66 = var1_25 - (var4_12 >> 1) - 2;
                        var62_67 = (f.cw >> 1) - (var3_5 >> 1);
                        f.b(f.b, var62_67, var63_66, var64_65, var65_64);
                        f.H();
                        if ((System.currentTimeMillis() & 256L) != 0L) {
                            var34_68 = var2_4;
                            f.a(3, 0, var34_68.toUpperCase(), f.cw >> 1, var1_25 + 0, 3);
                            var69_69 = f.cx;
                            var68_70 = f.cw;
                            f.b(f.b, 0, 0, var68_70, var69_69);
                        }
                    }
                }
            }
        }
    }

    private static int o() {
        int n2;
        int n3;
        int n4;
        if (J == null) {
            J = new int[5];
            for (n4 = 0; n4 < 5; ++n4) {
                f.J[n4] = -1;
            }
        }
        do {
            n4 = 0;
            n3 = f.a(0, 33);
            for (n2 = 0; n2 < 5; ++n2) {
                if (J[n2] != n3) continue;
                n4 = 1;
            }
        } while (n4 != 0);
        for (n2 = 0; n2 < 4; ++n2) {
            f.J[n2] = J[n2 + 1];
        }
        f.J[4] = -1;
        for (n2 = 4; n2 >= 0; --n2) {
            if (J[n2] != -1) continue;
            f.J[n2] = n3;
            break;
        }
        return n3;
    }

    private static void I(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, i, 5);
            f.a(-1, -3, false);
            f.H();
            if (r && bH != 0) {
                f.c(0, true);
            }
            f.a[0] = null;
            G = 0;
            aG = true;
            aH = true;
            bC = 1;
            a = 0L;
            ax = true;
            d = true;
            V = false;
            aD = false;
            ai = false;
            if (!U) {
                f.a(94, true);
            } else {
                o = n = 1;
            }
            n3 = b.a();
            switch (n3) {
                case 2: {
                    f.b(63, 0x40000040);
                    break;
                }
                case 1: {
                    f.b(63, 0x40000041);
                    break;
                }
                case 0: {
                    f.b(63, 1073741887);
                    break;
                }
                case -1: {
                    f.a(63, true);
                }
            }
            if (!b.a()) {
                f.a(67, true);
            } else {
                f.b(67, 0x40000043);
            }
        }
        if (n2 == 3) {
            f.d[0] = n;
        }
        if (n2 == 1) {
            if (l) {
                l = false;
                a = 0L;
                bC = 1;
                if (D == 39 && E == 1) {
                    cv = -1;
                    return;
                }
            } else {
                f.c();
                f.q();
                n3 = f.p();
                if (n3 == 18 || n3 == 5 || n3 == 11) {
                    if ((f[n] & 0xFFFFFFF) == 94) {
                        s = 1;
                        g = 15;
                        f = 1;
                        V = true;
                        f.E();
                        f.C();
                    } else if ((f[n] & 0xFFFFFFF) == 62) {
                        if (U) {
                            s = 4;
                            g = 24;
                            t = 6;
                        } else {
                            s = 4;
                            g = 7;
                            aD = true;
                            f.E();
                            aD = false;
                            cj = 11;
                            bB = 0;
                            d.u();
                        }
                    } else if ((f[n] & 0xFFFFFFF) == 63 || (f[n] & 0xFFFFFFF) == 64 || (f[n] & 0xFFFFFFF) == 65) {
                        s = 4;
                        g = 25;
                    } else if ((f[n] & 0xFFFFFFF) == 67) {
                        b.a();
                        az = true;
                        s = 4;
                        g = 25;
                    } else if ((f[n] & 0xFFFFFFF) == 68) {
                        s = 4;
                        g = 8;
                        f.d[2] = 0;
                    } else if ((f[n] & 0xFFFFFFF) == 130) {
                        s = 4;
                        g = 18;
                    } else if ((f[n] & 0xFFFFFFF) == 69) {
                        s = 4;
                        g = 23;
                    } else if ((f[n] & 0xFFFFFFF) == 71) {
                        s = 4;
                        g = 16;
                    } else if ((f[n] & 0xFFFFFFF) == 73) {
                        s = 4;
                        g = 24;
                        t = 2;
                    } else if ((f[n] & 0xFFFFFFF) == 74) {
                        s = 4;
                        g = 9;
                        aD = true;
                        f.E();
                    } else if ((f[n] & 0xFFFFFFF) == 86) {
                        s = 4;
                        g = 22;
                        aD = true;
                    }
                }
            }
            f.a(true);
        }
        if (n2 == 2) {
            if (ay) {
                ax = true;
                int n4 = cw;
                int n5 = (cx >> 1) - 20 + f.j();
                f.b(b, 0, n5, n4, 125);
                f.H();
                ay = false;
            }
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                if (!k) {
                    n3 = cw >> 1;
                    int n6 = (cx >> 1) - 20;
                    if (d) {
                        int n7 = cx;
                        int n8 = cw;
                        f.b(b, 0, 0, n8, n7);
                    } else {
                        int n9 = f.k() + 20;
                        int n10 = cw;
                        int n11 = n6 + f.j() - 10;
                        int n12 = n3 - (cw >> 1);
                        f.b(b, n12, n11, n10, n9);
                    }
                    f.c(n3, n6);
                    if (bC == 0) {
                        d = false;
                    }
                    String string = f.d(60);
                    f.a(3, 0, string.toUpperCase(), n3, n6 + f.h() + 4, 3);
                    f.d(n6 + f.i(), 1);
                    int n13 = cx;
                    int n14 = cw;
                    f.b(b, 0, 0, n14, n13);
                }
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            int n15 = cx;
            int n16 = cw;
            f.b(b, 0, 0, n16, n15);
            f.H();
            d = true;
        }
    }

    private static void J(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, j, 9, 0);
            f.a(-4, -3, false);
            f.H();
            bC = 1;
            a = 0L;
            ax = true;
            f = 5;
            d.g = 0;
            aG = 3;
            av = 0;
            I = false;
            J = true;
            aR = -1;
            aQ = -1;
            d = d.g == 0 ? f.d(560) : f.d(559);
            a[13].a(1, -1);
            int n4 = (cw >> 1) - 48;
            g g2 = a[13];
            a[13].a = n4;
            g2.b = 104;
            f.a[13].a.c(7);
            a[12].a(1, -1);
            int n5 = (cw >> 1) + 48;
            g g3 = a[12];
            a[12].a = n5;
            g3.b = 104;
            f.a[12].a.c(3);
            a[14].a(42, -1);
            int n6 = (cw >> 1) - 48;
            g g4 = a[14];
            a[14].a = n6;
            g4.b = 69;
            bL = 1;
            a[4].a(c[aG][d.g == 0 ? 1 : 0], 1);
            c = f.d(1119);
            bf = 3;
            aL = 6;
            aM = 158;
            a[2].c(0);
            f.a(a[2], c, 158, 69);
            f.a(h.a, 0, c, 0, 1000);
            aE = 69 / (f.a[2].h + f.a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            f.a(true, aD);
            Q = false;
        }
        if (n2 == 3) {
            I = false;
            Q = false;
        }
        if (n2 == 1) {
            a[13].b(cz);
            a[12].b(cz);
            a[14].b(cz);
            if (!I) {
                f.q();
            } else if (d.length() == 0) {
                f.a(-4, -1, false);
            } else if (d.length() == 1 && aQ == -1) {
                f.a(-6, -1, false);
            } else {
                f.a(-6, -3, false);
            }
            n3 = f.p();
            if (n3 != -1) {
                ax = true;
            }
            if (n != o) {
                o = n;
                if ((f[n] & 0xFFFFFFF) == 0) {
                    d.g = 0;
                    int n7 = (cw >> 1) - 48;
                    g g5 = a[14];
                    a[14].a = n7;
                    g5.b = 69;
                    c = f.d(1119);
                    f.a(a[2], c, 158, 69);
                    f.a(h.a, 0, c, 0, 1000);
                    aE = 69 / (f.a[2].h + f.a[2].g);
                    aC = (c[0] - 1) / aE + 1;
                    aD = 0;
                } else if ((f[n] & 0xFFFFFFF) == 1) {
                    d.g = 1;
                    int n8 = (cw >> 1) + 48;
                    g g6 = a[14];
                    a[14].a = n8;
                    g6.b = 69;
                    c = f.d(1120);
                    f.a(a[2], c, 158, 69);
                    f.a(h.a, 0, c, 0, 1000);
                    aE = 69 / (f.a[2].h + f.a[2].g);
                    aC = (c[0] - 1) / aE + 1;
                    aD = 0;
                }
                a[4].a(c[aG][d.g == 0 ? 1 : 0], 1);
                d = d.g == 0 ? f.d(560) : f.d(559);
            } else if (n3 == 18 || n3 == 5 || n3 == 11) {
                if (I && n3 != 11) {
                    if (aQ != -1 && d.length() == 1) {
                        aR = 801;
                        f.R();
                    }
                    if (d.length() >= 2) {
                        if (aQ != -1) {
                            aR = 801;
                            f.R();
                        }
                        I = false;
                        s = 1;
                        g = 15;
                        f = 1;
                        if (d.g == 0) {
                            P = f.a.o;
                        } else if (d.g == 1) {
                            P = f.b.o;
                        }
                    }
                } else if (!I) {
                    if (Z == aH) {
                        I = true;
                        d = d.g == 0 ? f.d(560) : f.d(559);
                        c = f.d(1721) + "\\^" + d + "\\^";
                        f.a(a[2], c, 158, 69);
                        f.a(h.a, 0, c, 0, 1000);
                        aE = 69 / (f.a[2].h + f.a[2].g);
                        aC = (c[0] - 1) / aE + 1;
                        aD = 0;
                        return;
                    }
                    Z = aH;
                    return;
                }
            } else if (n3 == 19) {
                if (I) {
                    if (d.length() == 0) {
                        f.a(-4, -3, false);
                        d = d.g == 0 ? f.d(560) : f.d(559);
                        I = false;
                        J = true;
                        aR = -1;
                        aQ = -1;
                        o = -1;
                    }
                } else if (f == 5) {
                    s = 4;
                    g = 6;
                }
            }
            if (I) {
                f.R();
                ax = true;
            }
            f.i(d.g == 0 ? 1 : 0);
            f.a(true);
        }
        if (n2 == 2 && (ax || aP)) {
            if (!k) {
                n3 = cw >> 1;
                int n9 = (cx >> 2) - 4;
                if (I && !Q) {
                    int n10 = cx - 138;
                    int n11 = cw;
                    f.b(b, 0, 138, n11, n10);
                } else {
                    int n12 = cx;
                    int n13 = cw;
                    f.b(b, 0, 0, n13, n12);
                }
                f.c(n3, n9);
                String string = f.d(154);
                f.a(3, 0, string.toUpperCase(), n3, n9 + f.h(), 3);
                a[13].b();
                a[12].b();
                a[14].b();
                if ((j[1] & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                    int n14 = (cw >> 1) + 48;
                    Graphics graphics = b;
                    h h2 = a[9];
                    h2.a(graphics, 102, n14, 69, 0, 0, 0);
                }
                int n15 = cx;
                int n16 = cw;
                f.b(b, 0, 0, n16, n15);
                a[2].c(0);
                f.a(d.g == 0 ? 7 : 0, a[17], 0, d.g == 0 ? 15 : 4, d.g == 0 ? 1 : 0);
                if (I) {
                    String string2 = f.d(1721);
                    if (J) {
                        string2 = string2 + "\\^";
                    }
                    string2 = string2 + d;
                    if (J) {
                        string2 = string2 + "\\^";
                    }
                    if (!J && Z != aH) {
                        f.a(2, 0, string2, aL, 174, 6);
                    }
                    if (!((System.currentTimeMillis() & 0x100L) == 0L || J && Z != aH || d.length() + (aQ == -1 ? 0 : 1) >= 8)) {
                        int n17 = aQ;
                        if (d.length() > 0) {
                            n17 += 32;
                        }
                        if (n17 != -1) {
                            string2 = string2 + "\\^" + (char)n17 + "\\^";
                        }
                        f.a(a[2], string2);
                        int n18 = h.e;
                        b.setColor(0);
                        int n19 = aL + n18;
                        f.c(b, n19, 178, 6, 2);
                    }
                }
                int n20 = cx;
                int n21 = cw;
                f.b(b, 0, 0, n21, n20);
            }
            if (aG == 2 && n == o) {
                ax = false;
            }
        }
        if (n2 == 4) {
            f.H();
            ax = true;
            Q = true;
            f.w();
        }
    }

    private static void K(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, q, 9);
            f.a(-4, -3, false);
            f.H();
            bC = 1;
            a = 0L;
            ax = true;
            d = true;
        }
        if (n2 == 3) {
            f.d[2] = n;
        }
        if (n2 == 1) {
            if (l) {
                l = false;
                a = 0L;
                bC = 1;
                if (D == 88 && E == 1) {
                    f.z();
                    f.b(f.d(89));
                    k = true;
                }
            } else {
                f.q();
                n3 = f.p();
                if (n3 == 18 || n3 == 5 || n3 == 11) {
                    if ((f[n] & 0xFFFFFFF) == 85) {
                        s = 4;
                        g = 24;
                        t = 5;
                    } else if ((f[n] & 0xFFFFFFF) == 29) {
                        s = 4;
                        g = 11;
                        t = 1;
                    } else if ((f[n] & 0xFFFFFFF) == 205) {
                        s = 4;
                        g = 11;
                        t = 4;
                    }
                } else if (n3 == 19) {
                    s = 4;
                    g = 6;
                }
            }
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                if (!k) {
                    n3 = cw >> 1;
                    int n4 = (cx >> 1) - 20;
                    if (d) {
                        int n5 = cx;
                        int n6 = cw;
                        f.b(b, 0, 0, n6, n5);
                    } else {
                        g g2 = a[11];
                        int n7 = g2.a.c(2);
                        g g3 = a[11];
                        g3.a.d(2);
                        int n8 = n7 + 4;
                        int n9 = n4 + f.h() + 30;
                        int n10 = (cw - n7) / 2 - 2;
                        f.b(b, n10, n9, n8, 84);
                    }
                    f.c(n3, n4);
                    if (bC == 0) {
                        d = false;
                    }
                    String string = f.d(68);
                    f.a(3, 0, string.toUpperCase(), n3, n4 + f.h() + 4, 3);
                    int n11 = f.k();
                    int n12 = n4 + f.j();
                    int n13 = n3 - 73;
                    f.b(b, n13, n12, 146, n11);
                    f.d(n4 + f.i(), 1);
                    int n14 = cx;
                    int n15 = cw;
                    f.b(b, 0, 0, n15, n14);
                    int n16 = cx;
                    int n17 = cw;
                    f.b(b, 0, 0, n17, n16);
                }
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            int n18 = cx;
            int n19 = cw;
            f.b(b, 0, 0, n19, n18);
            f.H();
            ax = true;
            d = true;
        }
    }

    private static void L(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, n, 5);
            f.a(-4, -3, false);
            f.H();
            bC = 1;
            a = 0L;
            ax = true;
            d = true;
            if (!A) {
                switch (bG) {
                    case 0: {
                        f.b(155, false);
                    }
                    case 1: {
                        f.b(156, false);
                    }
                    case 2: {
                        f.b(166, false);
                    }
                    case 3: {
                        f.b(157, false);
                    }
                    case 4: {
                        f.b(158, false);
                    }
                    case 5: {
                        f.b(159, false);
                    }
                    case 6: {
                        f.b(160, false);
                    }
                    case 7: {
                        f.b(161, false);
                    }
                    case 8: {
                        f.b(162, false);
                    }
                    case 9: {
                        f.b(163, false);
                    }
                    case 10: {
                        f.b(164, false);
                    }
                    case 11: {
                        if (T) break;
                        f.b(165, false);
                    }
                }
            }
            f.b(166, true);
        }
        if (n2 == 1) {
            f.q();
            n3 = f.p();
            if ((f[n] & 0x20000000) != 0x20000000) {
                f.a(-4, -3, false);
            } else {
                f.a(-4, -1, false);
            }
            if ((f[n] & 0x20000000) != 0x20000000 && (n3 == 18 || n3 == 5 || n3 == 11)) {
                ca = 0;
                ai = false;
                bZ = 0;
                switch (f[n] & 0xFFFFFFF) {
                    case 155: {
                        bG = 0;
                        cj = 11;
                        ai = false;
                        break;
                    }
                    case 156: {
                        bG = 1;
                        cj = 11;
                        ai = true;
                        bD = 0;
                        break;
                    }
                    case 157: {
                        bG = 3;
                        cj = 12;
                        ai = false;
                        break;
                    }
                    case 158: {
                        bG = 4;
                        cj = 12;
                        ai = true;
                        bD = 1;
                        break;
                    }
                    case 159: {
                        bG = 5;
                        ca = i[1][3];
                        cj = 13;
                        ai = false;
                        break;
                    }
                    case 160: {
                        bG = 6;
                        cj = 13;
                        ai = true;
                        bD = 2;
                        break;
                    }
                    case 161: {
                        bG = 7;
                        ca = i[2][3];
                        cj = 14;
                        ai = false;
                        break;
                    }
                    case 162: {
                        bG = 8;
                        cj = 14;
                        ai = true;
                        bD = 3;
                        break;
                    }
                    case 163: {
                        bG = 9;
                        ca = i[3][3];
                        cj = 15;
                        ai = false;
                        break;
                    }
                    case 164: {
                        bG = 10;
                        cj = 15;
                        ai = true;
                        bD = 4;
                        break;
                    }
                    case 165: {
                        bG = 11;
                        ca = i[4][3];
                        cj = 16;
                        ai = false;
                        break;
                    }
                    case 166: {
                        bG = 2;
                        cj = 17;
                        ai = false;
                        ca = i[0][3];
                    }
                }
                bB = bG;
                if (ai) {
                    if (i[bD][8] != -1) {
                        cm = i[bD][8];
                    }
                    bY = i[bD][9];
                    bZ = i[bD][3];
                }
                s = 1;
                g = 15;
                f = 1;
                byte[] byArray = d.getBytes();
                if (d.g == 0) {
                    P = f.a.o;
                    if (byArray[0] == 0) {
                        d = f.d(560);
                    }
                } else if (d.g == 1) {
                    P = f.b.o;
                    if (byArray[0] == 0) {
                        d = f.d(559);
                    }
                }
            } else if (n3 == 19) {
                s = 4;
                g = 6;
            }
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                if (!k) {
                    n3 = cw >> 1;
                    int n4 = (cx >> 1) - 20;
                    if (d) {
                        int n5 = cx;
                        int n6 = cw;
                        f.b(b, 0, 0, n6, n5);
                        f.H();
                    } else {
                        int n7;
                        int n8 = n7 = a[9].d(45) + 4;
                        int n9 = cw;
                        int n10 = cx - n7;
                        f.b(b, 0, n10, n9, n8);
                        f.H();
                        g g2 = a[11];
                        int n11 = g2.a.c(2);
                        g g3 = a[11];
                        int n12 = g3.a.d(2);
                        int n13 = n12 * 5 + 30;
                        int n14 = n11 + 4;
                        int n15 = n4 + f.h() + 15;
                        int n16 = (cw - n11) / 2 - 2;
                        f.b(b, n16, n15, n14, n13);
                    }
                    f.c(n3, n4);
                    if (bC == 0) {
                        d = false;
                    }
                    String string = f.d(74);
                    f.a(3, 0, string.toUpperCase(), n3, n4 + f.h() + 4, 3);
                    int n17 = f.k();
                    int n18 = n4 + f.j();
                    int n19 = n3 - 73;
                    f.b(b, n19, n18, 146, n17);
                    f.d(n4 + f.i(), 1);
                    int n20 = cx;
                    int n21 = cw;
                    f.b(b, 0, 0, n21, n20);
                    int n22 = cx;
                    int n23 = cw;
                    f.b(b, 0, 0, n23, n22);
                }
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            int n24 = cx;
            int n25 = cw;
            f.b(b, 0, 0, n25, n24);
            f.H();
            ax = true;
            d = true;
        }
    }

    private static void M(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            switch (t) {
                case 1: {
                    f.d[3] = r ? 0 : 1;
                    break;
                }
                case 2: {
                    f.d[3] = s ? 0 : 1;
                    break;
                }
                case 4: {
                    f.d[3] = at ? 1 : 0;
                }
            }
            f.a(3, o, 9);
            f.a(-4, -3, false);
            f.H();
            bC = 1;
            a = 0L;
            ax = true;
            d = true;
        }
        if (n2 == 1) {
            n3 = f.p();
            if (n3 == 18 || n3 == 5 || n3 == 11) {
                if ((f[n] & 0xFFFFFFF) == 34) {
                    switch (t) {
                        case 1: {
                            r = true;
                            f.B();
                            f.c(0, true);
                            break;
                        }
                        case 4: {
                            at = false;
                            f.B();
                        }
                    }
                } else if ((f[n] & 0xFFFFFFF) == 35) {
                    switch (t) {
                        case 1: {
                            f.K();
                            r = false;
                            f.B();
                            break;
                        }
                        case 4: {
                            at = true;
                            f.B();
                        }
                    }
                }
                s = 4;
                g = 8;
            } else if (n3 == 19) {
                s = 4;
                g = 8;
            }
            f.q();
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                n3 = cw >> 1;
                int n4 = (cx >> 1) + 0;
                if (d) {
                    int n5 = cx;
                    int n6 = cw;
                    f.b(b, 0, 0, n6, n5);
                } else {
                    g g2 = a[11];
                    int n7 = g2.a.c(2);
                    g g3 = a[11];
                    int n8 = g3.a.d(2);
                    int n9 = n8 * 2 + 15;
                    int n10 = n7 + 4;
                    int n11 = n4 + f.h() + 25;
                    int n12 = (cw - n7) / 2 - 2;
                    f.b(b, n12, n11, n10, n9);
                }
                f.c(n3, n4);
                if (bC == 0) {
                    d = false;
                }
                String string = "";
                switch (t) {
                    case 1: {
                        string = f.d(29);
                        break;
                    }
                    case 4: {
                        string = f.d(205);
                    }
                }
                String string2 = string;
                f.a(3, 0, string2.toUpperCase(), n3, n4 + f.h(), 3);
                int n13 = f.k();
                int n14 = n4 + f.j();
                int n15 = n3 - 73;
                f.b(b, n15, n14, 146, n13);
                f.d(n4 + f.i(), 1);
                int n16 = cx;
                int n17 = cw;
                f.b(b, 0, 0, n17, n16);
                int n18 = cx;
                int n19 = cw;
                f.b(b, 0, 0, n19, n18);
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            switch (t) {
                case 4: {
                    n = 0;
                    o = 0;
                }
            }
            int n20 = cx;
            int n21 = cw;
            f.b(b, 0, 0, n21, n20);
            f.H();
            ax = true;
            d = true;
        }
    }

    private static void N(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.d[5] = 0;
            f.a(-1, l, 9);
            f.aL();
            bC = 1;
            a = 0L;
            ax = true;
            d = true;
            av = false;
            M = J;
            N = K;
            O = L;
            if (a == 15) {
                t = aj;
            }
            I = 0;
            f.a(-4, -3, false);
        }
        if (n2 == 3) {
            J = M;
            K = N;
            L = O;
            u = true;
            f.d[4] = n;
        }
        if (n2 == 1) {
            if (l) {
                l = false;
                a = 0L;
                bC = 1;
                if (D == 97 && E == 1) {
                    f = 2;
                    g = 6;
                    f.a(4);
                    return;
                }
            } else {
                if (!av) {
                    f.q();
                }
                if (e == k && !av) {
                    f.d[5] = n;
                    I = n;
                    f.a(-4, -3, false);
                    f.a(-1, l, 5);
                    bC = 0;
                    a = 0L;
                    ax = true;
                    return;
                }
                if (!av) {
                    f.a(true);
                }
                if ((n3 = f.p()) == 18 || n3 == 5 || n3 == 11) {
                    ax = true;
                    if ((f[n] & 0xFFFFFFF) == 95) {
                        if (ar && bS >= 2) {
                            f.aL();
                            f.a(21);
                        } else {
                            f.a(15);
                        }
                        Z = false;
                    } else if ((f[n] & 0xFFFFFFF) == 68) {
                        s = 4;
                        g = 13;
                        n = true;
                    } else if ((f[n] & 0xFFFFFFF) == 69) {
                        s = 4;
                        g = 23;
                        n = true;
                    } else if ((f[n] & 0xFFFFFFF) == 60) {
                        s = 4;
                        g = 24;
                        t = 4;
                        n = true;
                    } else if ((f[n] & 0xFFFFFFF) == 73) {
                        s = 4;
                        g = 24;
                        t = 3;
                        n = true;
                    }
                } else if (n3 == 19) {
                    ax = true;
                    if (av) {
                        av = false;
                        f.a(-4, -3, false);
                    } else {
                        if (ar && bS >= 2) {
                            f.aL();
                            f.a(21);
                        } else {
                            f.a(15);
                        }
                        Z = false;
                    }
                }
            }
        }
        if (n2 == 2 && (ax || aP)) {
            if (d || aP) {
                f.L();
                int n4 = cx;
                int n5 = cw;
                f.b(b, 0, 0, n5, n4);
            } else {
                int n6 = cx - 140;
                int n7 = cw;
                f.b(b, 0, 140, n7, n6);
            }
            int n8 = 128 + (I << 1);
            Graphics graphics = b;
            h h2 = a[9];
            h2.a(graphics, n8, 88, 100, 0, 0, 0);
            int n9 = 1219 + I;
            String string = f.a(f.d(n9));
            f.a(3, 0, string.toUpperCase(), 88, 22, 3);
            d = false;
            int n10 = 0;
            int n11 = 0;
            String string2 = null;
            string2 = ax >= 0 ? "- " + f.a(f.a(f[ax][0])) : "-";
            string2 = f.a(a[2], string2, 120);
            if (ax >= 0) {
                // empty if block
            }
            f.a(2, 0, string2, 29, 41, 20);
            f.a(a[2], string2);
            n3 = h.f;
            n11 = 40 + (n3 + 4);
            for (int i2 = 0; i2 < 3; ++i2) {
                if (i2 == ax) continue;
                if (f[i2][0] > 0) {
                    n10 = i2;
                    string2 = "- " + f.a(f.a(f[i2][0]));
                } else {
                    n10 = -1;
                    string2 = "-";
                }
                string2 = f.a(a[2], string2, 120);
                if (n10 >= 0) {
                    // empty if block
                }
                f.a(2, 0, string2, 29, n11 + 1, 20);
                f.a(a[2], string2);
                n3 = h.f;
                n11 += n3 + 4;
            }
            f.a(172, 4, 10);
        }
        if (n2 == 4) {
            f.w();
        }
    }

    private static void aC() {
        bm = 100;
        bn = 52 + bm;
        a = Image.createImage((int)176, (int)156);
        a = a.getGraphics();
        bo = bn;
        bp = h.i;
        bq = h.j;
        b.setColor(0xFFFFFF);
        b.fillRect(0, 52, 176, bm);
    }

    private static boolean a(Graphics graphics, int n2, int n3, int n4) {
        if (a == null) {
            return true;
        }
        int n5 = (bm / 20 + 1) * 20;
        int n6 = (bn - n2) / 20;
        if (n6 >= h.a[0] + bn / 20) {
            return true;
        }
        int n7 = n6 * 20 % n5;
        a.setColor(0xFFFFFF);
        a.fillRect(0, n7, 176, 20);
        h.i = n6 > 0 ? h.a[(n6 - 1) * 3 + 1] : 0;
        h.j = h.a[n6 * 3 + 1];
        a[2].a(a, i, 88, n7 + 2, 17, false);
        n7 = (n2 - n3) % n5;
        graphics.drawImage(a, 0, n7 + n3, 20);
        if (n7 + n5 < n4) {
            graphics.drawImage(a, 0, n7 + n3 + n5, 20);
        }
        return false;
    }

    private static void aD() {
        a = null;
        a = null;
        h.i = bp;
        h.j = bq;
    }

    private static void O(int n2) throws Exception {
        if (n2 == 0) {
            f.a(-4, -1, false);
            a[2].c(0);
            i = f.d(99);
            a[2].c(0);
            String string = a.getAppProperty("MIDlet-Version");
            if (string == null || string.equals("")) {
                string = "0.0.1";
            }
            i = f.a(i, string);
            f.a(a[2], i, cw, 9999);
            String string2 = i;
            h h2 = a[2];
            h2.a(string2, null);
            h = cx - 32;
            f.aC();
        }
        if (n2 == 1) {
            int n3 = f.b();
            int n4 = 2;
            if (n3 == 19) {
                f.a(6);
                f.b(8);
            } else if (n3 == 5 || n3 == 11 || n3 == 14 || n3 == 2) {
                n4 = 4;
            }
            String string = i;
            h h3 = a[2];
            h3.a(string, null);
            if ((h -= n4) < -h.f) {
                h = cx;
            }
            bo -= n4;
            if (R) {
                bo = bn;
            }
        }
        if (n2 == 3) {
            f.aD();
        }
        if (n2 == 2) {
            f.H();
            b.setColor(0xFFFFFF);
            b.fillRect(0, 52, 176, bm);
            b.setClip(0, 52, 176, bm);
            a[2].c(0);
            R = f.a(b, bo, 52, bm);
            b.setClip(0, 0, 176, 208);
        }
        if (n2 == 4) {
            f.w();
        }
    }

    private static void P(int n2) throws Exception {
        if (n2 == 0) {
            d = true;
            c = true;
            f.a(-2, -1, false);
            f = 5;
            if (a != 12) {
                f.n(2);
            }
            if (bE != -1) {
                f.a(116, bE, -1, -1, -1);
                bE = -1;
            }
            w = true;
        }
        if (n2 == 1) {
            int n3;
            f.c();
            f.aw();
            f.M();
            if (c != null) {
                if (W) {
                    W = false;
                } else {
                    c.v();
                }
            }
            if (((n3 = f.p()) == 19 || aP) && bL != 27 && !X) {
                Z = true;
                f.a(12);
                f.K();
            }
            if (av == 0 && f.m() > 0) {
                int n4 = f.n();
                f.b(n4, true);
            }
            u = false;
        }
        if (n2 == 2) {
            f.L();
            f.ax();
        }
    }

    private static void Q(int n2) throws Exception {
        if (n2 == 0) {
            a = 0;
            if (ar) {
                f.a(-1, -1, false);
            } else {
                f.a(-1, -6, false);
            }
            ax = true;
            bk = g.a[0][2];
            bl = g.a[0][3];
            for (int i2 = 0; i2 < e.length; ++i2) {
                if (f.e[i2].e[10] != 1) continue;
                int n3 = f.e[i2].e[8] / 12;
                int n4 = bk;
                bk = Math.min(n4, n3);
                int n5 = f.e[i2].e[9] / 12;
                int n6 = bl;
                bl = Math.min(n6, n5);
            }
            if (bl * bj < 137) {
                cc = 0;
                P = true;
            } else {
                cc = 0 > (f.a(f.d.Q) - (cx >> 1)) / 12 ? 0 : (f.a(f.d.Q) - (cx >> 1)) / 12;
                P = false;
            }
            if (cc > bl * bj - 137) {
                int n7 = cc = 0 > bl * bj - 137 ? 0 : bl * bj - 137;
            }
            if (bk * bj < 153) {
                cb = 0;
                O = true;
            } else {
                O = false;
                int n8 = cb = 0 > (f.a(f.d.R) + (cw >> 1)) / 12 ? 0 : (f.a(f.d.R) + (cw >> 1)) / 12;
            }
            if (cb > bk * bj - 153) {
                int n9 = cb = 0 > bk * bj - 153 ? 0 : bk * bj - 153;
            }
        }
        if (n2 == 1) {
            f.aA();
            ax = false;
        }
        if (n2 == 2) {
            if (a < 5) {
                ax = true;
                a = (short)(a + 1);
            }
            if (ax || aP) {
                f.L();
                ax = false;
            }
            f.aB();
            if (ar) {
                f.a(1024 + bS, a[bS][2] + 0, a[bS][3], a[bS][4] == 1, a[bS][5] == 1, a[bS][6]);
                int n10 = (System.currentTimeMillis() & 0x100L) != 0L ? 40 : 41;
                Graphics graphics = b;
                h h2 = a[9];
                h2.a(graphics, n10, 167, 180, 0, 0, 0);
            }
        }
        if (n2 == 4) {
            f.w();
        }
    }

    private static void R(int n2) throws Exception {
        if (n2 == 0) {
            f.a(-4, -3, false);
            bC = 1;
            a = 0L;
            ax = true;
            f.d();
            f.a("/DIA");
            a = new m[26];
            h = new int[26];
            int[] nArray = new int[26];
            for (int i2 = 0; i2 < 26; ++i2) {
                f.a[i2] = new m();
                a[i2].a(i2);
                a[i2].b(0);
                nArray[i2] = aU / 512;
                f.h[i2] = aU;
            }
            f.a(-1, h, 5, 1);
            String string = "/" + f.c(bs);
            for (int i3 = 0; i3 < 26; ++i3) {
                if (f.k(nArray[i3])) continue;
                f.b(string, nArray[i3]);
            }
            f.d();
            f.a("/6");
            f.a[15] = f.a(31, 1, true, true);
            H = new int[5];
            d.g = 0;
            i = false;
            f.n(0);
        }
        if (n2 == 3) {
            H = null;
            a = null;
            h = null;
        }
        if (n2 == 1) {
            int n3;
            if (!i) {
                f.q();
            }
            if ((n3 = f.p()) == 18 || n3 == 5 || n3 == 11) {
                if (!i) {
                    bL = 7;
                    aG = 3;
                    a[4].a(c[aG][1], 1);
                    i = true;
                    f.a(-4, -1, false);
                    d.n();
                    a = a[n];
                    a.b(0);
                    a.a(0, 0);
                    aW = 3;
                    L = true;
                    N = false;
                    ba = 0;
                    bb = 0;
                    bc = 0;
                    aX = a.b(13);
                    be = a.a(1, d.g);
                    aY = -1;
                    boolean bl = false;
                    f.n(5);
                }
            } else if (n3 == 19) {
                if (i) {
                    i = false;
                    f.a(-4, -3, false);
                    f.n(0);
                } else {
                    s = 4;
                    g = 6;
                }
            } else if (n3 == 13 && !i) {
                if (d.g == 0 && (j[1] & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                    d.g = 1;
                } else if (d.g == 1) {
                    d.g = 0;
                }
            }
            if (i) {
                f.i(1);
                f.P();
                d.o();
            }
            f.ab();
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                f.H();
                if (i) {
                    f.Q();
                    f.ac();
                } else {
                    int n4 = cw >> 1;
                    int n5 = cx >> 1;
                    f.a(3, 0, "Playing as " + (d.g == 0 ? f.a(f.d(570)) : f.a(f.d(563))), n4, n5 - (n5 >> 1) - (n5 >> 2), 33);
                    f.a(3, 0, "Press 7 to change", n4, n5 - (n5 >> 1) - (n5 >> 2), 17);
                    f.c(n4, n5);
                    f.a(3, 0, "Conversations", n4, n5 + f.h(), 3);
                    int n6 = f.k();
                    int n7 = n5 + f.j();
                    int n8 = n4 - 73;
                    f.b(b, n8, n7, 146, n6);
                    f.d(n5 + f.i(), 1);
                }
                int n9 = cx;
                int n10 = cw;
                f.b(b, 0, 0, n10, n9);
                ax = false;
            }
        }
    }

    private static void S(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-4, -1, false);
            f.a(-1, 0);
            if (a != 12) {
                f.H();
            }
            h = 0;
            bC = 1;
            a = 0L;
            ax = true;
            c = true;
            d = true;
        }
        if (n2 == 1) {
            n3 = f.p();
            if (n3 == 19) {
                s = 4;
                g = a;
                f.b(8);
            } else if (n3 == 12 || n3 == 4) {
                if (++h >= 5) {
                    h = 4;
                } else {
                    f.b(8);
                }
                ax = true;
            } else if (n3 == 10 || n3 == 3) {
                if (--h < 0) {
                    h = 0;
                } else {
                    f.b(8);
                }
                ax = true;
            }
            f.a(true);
        }
        if (n2 == 2 && (ax || aP)) {
            if (a == 12 && d) {
                f.L();
            }
            if (!k) {
                int n4;
                n3 = cw >> 1;
                int n5 = (cx >> 1) - 20;
                if (d) {
                    int n6 = cx;
                    int n7 = cw;
                    f.b(b, 0, 0, n7, n6);
                } else {
                    g g2 = a[0];
                    n4 = g2.a.c(17);
                    int n8 = n4 + 4;
                    int n9 = n5 + f.h() + 30;
                    int n10 = (cw - n4) / 2 - 2;
                    f.b(b, n10, n9, n8, 110);
                }
                f.c(n3, n5);
                String string = f.d(69);
                f.a(3, 0, string.toUpperCase(), n3, n5 + f.h() + 4, 3);
                int n11 = 913 + h;
                i = f.d(n11);
                i = f.a(a[2], i, 126);
                int n12 = f.k();
                int n13 = n5 + f.j();
                int n14 = n3 - 73;
                f.b(b, n14, n13, 146, n12);
                n4 = f.a[2].g;
                h h2 = a[2];
                a[2].g = 10;
                f.a(2, 0, i, n3 - 63 + 0, n5 + f.i() + -38 + 0, 20);
                int n15 = n4;
                h h3 = a[2];
                a[2].g = n15;
                int n16 = cx;
                int n17 = cw;
                f.b(b, 0, 0, n17, n16);
                if (s == 0 && bC == 0 && !a) {
                    f.a(2, 0, h + 1 + "/" + 5, n3, n5 + f.i() + 44, 17);
                    if (h > 0) {
                        g g3 = a[14];
                        int n18 = n5 + f.i() + 51;
                        int n19 = n3 - 63 + 0;
                        Graphics graphics = b;
                        h h4 = g3.a;
                        h4.a(graphics, 41, 0, n19, n18, 0, 0, 0);
                    }
                    if (4 > h) {
                        g g4 = a[14];
                        int n20 = n5 + f.i() + 51;
                        int n21 = n3 + 63 - 0;
                        Graphics graphics = b;
                        h h5 = g4.a;
                        h5.a(graphics, 40, 0, n21, n20, 0, 0, 0);
                    }
                }
            }
            ax = false;
        }
        if (n2 == 4) {
            f.w();
            int n22 = cx;
            int n23 = cw;
            f.b(b, 0, 0, n23, n22);
            f.H();
            ax = true;
            d = true;
        }
    }

    private static void T(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a[24] = t == 6 ? 0 : 6;
            f.d[8] = 1;
            f.a(8, p, 9);
            if (t == 1) {
                Image image = a[0];
                f.a(b, image, 0, 0, 20);
            } else if (t != 4 && t != 3) {
                f.H();
            }
            if (t == 1) {
                f.a(-1, -3, false);
            } else {
                f.a(-4, -3, false);
            }
            bC = 1;
            a = 0L;
            ax = true;
            c = true;
            d = true;
        }
        if (n2 == 1) {
            if (l) {
                l = false;
                a = 0L;
                bC = 1;
                if (D == 89) {
                    f.a(8);
                    return;
                }
            } else {
                f.q();
                n3 = f.p();
                if (s != 0) {
                    n3 = 0;
                }
                if (n3 == 18 || n3 == 5 || n3 == 11) {
                    if ((f[n] & 0xFFFFFFF) == 6) {
                        switch (t) {
                            case 1: {
                                s = 4;
                                g = 3;
                                r = true;
                                f.c(0, true);
                                break;
                            }
                            case 2: {
                                f.K();
                                cv = -1;
                                return;
                            }
                            case 3: {
                                if (bL == 0 && av == 0 && f.m() == 0 && !X && bO == 0) {
                                    aG = false;
                                    aH = false;
                                    ai = false;
                                    f.B();
                                    f.A();
                                }
                                cv = -1;
                                return;
                            }
                            case 4: {
                                if (bL == 0 && av == 0 && f.m() == 0 && !X && bO == 0) {
                                    aG = false;
                                    aH = false;
                                    ai = false;
                                    f.B();
                                    f.A();
                                }
                                f = 2;
                                g = 6;
                                f.a(4);
                                return;
                            }
                            case 5: {
                                f.z();
                                s = 2;
                                f.f(89);
                                break;
                            }
                            case 6: {
                                s = 4;
                                g = 7;
                                aD = true;
                                f.E();
                                aD = false;
                                cj = 11;
                                bB = 0;
                                d.u();
                            }
                        }
                    } else if ((f[n] & 0xFFFFFFF) == 7) {
                        s = 4;
                        g = a;
                        if (t == 1) {
                            g = 3;
                        }
                    }
                } else if (n3 == 19 && t != 1) {
                    s = 4;
                    g = a;
                }
            }
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
                d = true;
            }
            if (ax || aP) {
                if (t == 1) {
                    Image image = a[0];
                    f.a(b, image, 0, 0, 20);
                }
                if (t == 4 || t == 3) {
                    f.L();
                }
                if (t == 5) {
                    f.H();
                }
                if (!k) {
                    n3 = cw >> 1;
                    int n4 = (cx >> 1) - 20;
                    if (d || a == 12) {
                        int n5 = cx;
                        int n6 = cw;
                        f.b(b, 0, 0, n6, n5);
                    } else {
                        g g2 = a[11];
                        g2.a.c(2);
                        boolean bl = false;
                        g g3 = a[11];
                        int n7 = g3.a.d(2);
                        int n8 = n7 * 2 + 20;
                        int n9 = cw;
                        f.b(b, 0, 120, n9, n8);
                    }
                    f.c(n3, n4 + 0);
                    if (!a) {
                        String string = "";
                        String string2 = "";
                        switch (t) {
                            case 1: {
                                string = f.d(29);
                                string2 = f.d(28);
                                break;
                            }
                            case 2: {
                                string = f.d(73);
                                string2 = f.d(39);
                                break;
                            }
                            case 3: {
                                string = f.d(73);
                                string2 = f.d(39);
                                break;
                            }
                            case 4: {
                                string = f.d(60);
                                string2 = f.d(97);
                                break;
                            }
                            case 5: {
                                string = f.d(85);
                                string2 = f.d(88);
                                break;
                            }
                            case 6: {
                                string = f.d(62);
                                string2 = f.d(42);
                            }
                        }
                        String string3 = string;
                        f.a(3, 0, string3.toUpperCase(), n3, n4 + f.h() + 4, 3);
                        int n10 = f.k() + 0;
                        int n11 = n4 + f.j();
                        int n12 = n3 - 73;
                        f.b(b, n12, n11, 146, n10);
                        int n13 = -29;
                        int n14 = 24;
                        if (t == 6) {
                            n13 = -40;
                            n14 = 38;
                        } else if (t == 5) {
                            n13 = -43;
                        }
                        string2 = f.a(a[2], string2, 126);
                        int n15 = f.a[3].g;
                        h h2 = a[3];
                        a[3].g = 10;
                        if (d || a == 12) {
                            f.a(2, 0, string2, n3, n4 + f.i() + n13 + 2, 17);
                        }
                        int n16 = n15;
                        h h3 = a[3];
                        a[3].g = n16;
                        f.d(n4 + f.i() + n14 - 0, 1);
                    }
                    int n17 = cx;
                    int n18 = cw;
                    f.b(b, 0, 0, n18, n17);
                }
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            n = 1;
            int n19 = cx;
            int n20 = cw;
            f.b(b, 0, 0, n20, n19);
            if (t == 1) {
                Image image = a[0];
                f.a(b, image, 0, 0, 20);
            } else {
                f.H();
            }
            ax = true;
            d = true;
        }
        if (n2 == 5) {
            n = 1;
        }
    }

    private static void U(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, -1, false);
            bC = 1;
            a = 0L;
            f.B();
        }
        if (n2 == 1 && ((n3 = f.p()) == 5 || n3 == 11)) {
            f.a(6);
        }
        if (n2 == 2) {
            Image image = a[0];
            f.a(b, image, 0, 0, 20);
            if (!k && (System.currentTimeMillis() & 0x200L) != 0L) {
                String string = f.d(38);
                f.a(3, 4, string.toUpperCase(), cw >> 1, cx - 37, 3);
                String string2 = f.d(38);
                f.a(3, 4, string2.toUpperCase(), cw >> 1, cx - 39, 3);
                String string3 = f.d(38);
                f.a(3, 4, string3.toUpperCase(), (cw >> 1) + 1, cx - 38, 3);
                String string4 = f.d(38);
                f.a(3, 4, string4.toUpperCase(), (cw >> 1) - 1, cx - 38, 3);
                String string5 = f.d(38);
                f.a(3, 0, string5.toUpperCase(), cw >> 1, cx - 38, 3);
            }
            f.a(1, 4, f.d(100), (cw >> 1) - 1, cx - 5, 3);
            f.a(1, 4, f.d(100), (cw >> 1) + 1, cx - 5, 3);
            f.a(1, 4, f.d(100), cw >> 1, cx - 5 - 1, 3);
            f.a(1, 4, f.d(100), cw >> 1, cx - 5 + 1, 3);
            f.a(1, 0, f.d(100), cw >> 1, cx - 5, 3);
        }
        if (n2 == 4) {
            f.w();
        }
    }

    private static void V(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            f.a(-1, q, 9);
            f.a(85, true);
            o = n;
            f.a(-4, -3, false);
            bC = 1;
            a = 0L;
            ax = true;
            c = true;
        }
        if (n2 == 3) {
            f.d[2] = n;
        }
        if (n2 == 1) {
            f.q();
            n3 = f.p();
            if (n3 == 18 || n3 == 5 || n3 == 11) {
                if ((f[n] & 0xFFFFFFF) == 29) {
                    s = 4;
                    g = 14;
                    t = 1;
                } else if ((f[n] & 0xFFFFFFF) == 205) {
                    s = 4;
                    g = 14;
                    t = 4;
                }
            } else if (n3 == 19) {
                s = 4;
                g = 12;
            }
            f.a(true);
        }
        if (n2 == 2) {
            ax = true;
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                f.L();
                n3 = cw >> 1;
                int n4 = cx >> 1;
                f.c(n3, n4);
                String string = f.d(68);
                f.a(3, 0, string.toUpperCase(), n3, n4 + f.h(), 3);
                int n5 = f.k();
                int n6 = n4 + f.j();
                int n7 = n3 - 73;
                f.b(b, n7, n6, 146, n5);
                f.d(n4 + f.i(), 1);
                int n8 = cx;
                int n9 = cw;
                f.b(b, 0, 0, n9, n8);
                int n10 = cx;
                int n11 = cw;
                f.b(b, 0, 0, n11, n10);
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
        }
    }

    private static void W(int n2) throws Exception {
        int n3;
        if (n2 == 0) {
            switch (t) {
                case 1: {
                    f.d[3] = r ? 0 : 1;
                    break;
                }
                case 2: {
                    f.d[3] = s ? 0 : 1;
                    break;
                }
                case 4: {
                    f.d[3] = at ? 1 : 0;
                }
            }
            f.a(3, o, 9);
            f.a(-4, -3, false);
            bC = 1;
            a = 0L;
            ax = true;
        }
        if (n2 == 1) {
            n3 = f.p();
            if (n3 == 18 || n3 == 5 || n3 == 11) {
                if ((f[n] & 0xFFFFFFF) == 34) {
                    switch (t) {
                        case 1: {
                            r = true;
                            f.b(9);
                            f.B();
                            break;
                        }
                        case 4: {
                            at = false;
                            f.B();
                        }
                    }
                } else if ((f[n] & 0xFFFFFFF) == 35) {
                    switch (t) {
                        case 1: {
                            f.K();
                            r = false;
                            f.B();
                            break;
                        }
                        case 4: {
                            at = true;
                            f.B();
                        }
                    }
                }
                s = 4;
                g = 13;
            } else if (n3 == 19) {
                s = 4;
                g = 13;
            }
            f.q();
            f.a(true);
        }
        if (n2 == 2) {
            if (j && !a[11].a()) {
                ax = true;
            }
            if (ax || aP) {
                f.L();
                n3 = cw >> 1;
                int n4 = (cx >> 1) + 0;
                f.c(n3, n4);
                String string = "";
                switch (t) {
                    case 1: {
                        string = f.d(29);
                        break;
                    }
                    case 4: {
                        string = f.d(205);
                    }
                }
                String string2 = string;
                f.a(3, 0, string2.toUpperCase(), n3, n4 + f.h(), 3);
                int n5 = f.k();
                int n6 = n4 + f.j();
                int n7 = n3 - 73;
                f.b(b, n7, n6, 146, n5);
                f.d(n4 + f.i(), 1);
                int n8 = cx;
                int n9 = cw;
                f.b(b, 0, 0, n9, n8);
                int n10 = cx;
                int n11 = cw;
                f.b(b, 0, 0, n11, n10);
                ax = false;
            }
        }
        if (n2 == 4) {
            f.w();
            switch (t) {
                case 4: {
                    n = 0;
                    o = 0;
                }
            }
        }
    }

    private static void X(int n2) throws Exception {
        if (n2 == 0) {
            f.a(-1, -1, false);
            f.J();
            if (!az) {
                b.a(f.d(36), 0);
            }
        }
        if (n2 == 1) {
            int n3 = f.p();
            int n4 = 0;
            switch (n3) {
                case 3: 
                case 10: {
                    n4 = 23;
                    break;
                }
                case 4: 
                case 12: {
                    n4 = 24;
                    break;
                }
                case 1: 
                case 8: {
                    n4 = 21;
                    break;
                }
                case 2: 
                case 14: {
                    n4 = 32;
                    break;
                }
                case 19: {
                    n4 = 26;
                    break;
                }
                case 5: 
                case 11: 
                case 18: {
                    n4 = 25;
                }
            }
            boolean bl = b.a(n4);
            if (bl) {
                f.a(6);
                f.K();
            }
        }
        if (n2 == 2) {
            b.a(b);
        }
        if (n2 == 4) {
            b.a(false);
        }
        if (n2 == 5) {
            b.a(true);
        }
    }

    f(Object object, Object object2) {
        Object object3 = object2;
        Object object4 = object;
        f f2 = this;
        a = f2;
        cv = -1;
        aV = true;
        a = (MIDlet)object4;
        a = (Display)object3;
        f2.aH();
        f.aI();
        f2.c = d = System.currentTimeMillis();
        f.a(false, 50, 8);
        f.a(false, 52, 10);
        f.a(false, 54, 12);
        f.a(false, 56, 14);
        f.a(false, 53, 11);
        f.e();
    }

    private void aE() throws Exception {
        this.g();
    }

    private void aF() throws Exception {
        this.f();
    }

    public final void hideNotify() {
        cu = bH;
        a.a();
        f.b();
    }

    public final void showNotify() {
        w = true;
        ax = true;
        d = true;
        c = true;
        if (b == 24) {
            n = 1;
        }
        if (b == 11) {
            n = 0;
        }
        if (cu != -1 && b != 4 && b != 25) {
            a.a(cu, false);
        }
        f f2 = this;
        f2.c();
    }

    static {
        b = null;
        d = null;
        cw = 176;
        cx = 208;
        cY = 66;
        cy = -1;
        c = null;
        e = null;
        aQ = true;
        cI = -9999;
        cK = 256;
        cL = 256;
        cM = 804;
        dd = 0;
        j = "UTF-8";
        l = "EN";
        m = "DE";
        n = "FR";
        o = "IT";
        p = "ES";
        q = "BR";
        r = "PT";
        s = "JP";
        t = "CN";
        u = "KR";
        v = "RU";
        w = "TR";
        x = "PL";
        y = "CZ";
        z = "NL";
        aR = false;
        aS = false;
        aT = false;
        cO = 0;
        j = null;
        b = null;
        c = null;
        cR = 0;
        cS = 0;
        c = true;
        d = true;
        a = c.a;
        a = new int[]{0, 0, 0, 6, 6, 0, 0, 6, 0, 3, 0, 6, 6, 6, 6, 6, 0, 0, 0, 0, 3, 0, 0, 0, 6, 0};
        b = c.b;
        int[][] nArrayArray = new int[][]{{29, 85, 21}, {51, 46, 13}, {58, 32, 12}};
        (new int[1])[0] = 15;
        b = c.a;
        c = new int[][]{{-1, -1}, {2, 5}, {1, 4}, {0, 3}};
        d = new int[][]{{0, 10}, {5, 13}, {6, 21}, {6, 25}, {7, 20}, {9, 10}, {1, 30}};
        c = new int[]{0, 1, 2, 3, -1, -1, -1, 4, -1, 5, 6, -1, -1, -1, -1, -1, -1, -1, 14, -1, -1, -1, -1, -1, -1, 7, 8, 9, 11, 12, 13};
        int[][] nArrayArray2 = new int[][]{{0, 0}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {2, 7}, {1, 7}, {1, 7}, {1, 7}, {1, 15}, {0, 0}, {0, 15}};
        int[] nArray = new int[]{0, -5376, 1536, -2560, 4864, -2048, 2560, 512, 3328, 4352, 0, 2816, -3328, 4352, -2560, 512, -4864, -2048, -1536, -2560};
        g = true;
        j = -1;
        k = -1;
        h = false;
        d = new int[9];
        f = new int[30];
        g = new int[30];
        j = true;
        A = 104;
        B = 15;
        i = new int[]{62, 94, 63, 67, 68, 69, 74, 71, 73};
        j = new int[]{0, 1};
        k = new int[]{0, 1, 2, 3, 4};
        l = new int[]{95, 68, 69, 60, 73};
        int[] nArray2 = new int[]{785, 788, 791, 794, 797, 800, 803, 806, 809, 812, 815, 818, 821, 824, 827, 830, 833, 836, 839, 842, 845, 848, 851, 854, 857, 860, 863, 866, 869};
        int[] nArray3 = new int[]{563, 564, 565, 566, 567, 568, 569, 570, 571, 572, 573, 574, 575};
        m = new int[]{943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943};
        n = new int[]{155, 156, 158, 163, 164, 165};
        o = new int[]{34, 35};
        p = new int[]{6, 7};
        int[] nArray4 = new int[]{1224, 1226, 1228, 1230, 1232, 1234, 1236, 1238, 1240, 1242, 1244, 1246, 1248, 1250, 1252, 1254, 1256, 1258, 1260, 1262, 1264};
        q = new int[]{29, 85, 205};
        r = new int[]{0};
        p = false;
        q = true;
        a = null;
        x = false;
        y = false;
        z = new int[]{8, 14, 13, 14, 9, 9};
        A = new int[]{12, 8, 10, 10, 8};
        B = false;
        C = false;
        D = false;
        E = false;
        F = false;
        an = 0;
        ao = 0;
        c = null;
        d = null;
        as = 0;
        a = null;
        F = null;
        c = null;
        e = null;
        at = -1;
        d = null;
        e = null;
        g = null;
        ay = 0;
        az = 0;
        aA = 0;
        aB = 0;
        bk = 0;
        bl = 0;
        Q = false;
        bp = 0;
        bq = 0;
        g = "0";
        K = null;
        af = false;
        bA = 100;
        bH = -1;
        ak = false;
        bL = 0;
        bN = -1;
        aq = false;
        bT = 0;
        bU = 0;
        bV = 0;
        bW = 0;
        bX = 0;
        as = false;
        ce = cw;
        cf = cx - 30;
        O = new int[4];
        Q = new int[5];
        d = new short[1000];
        a = 0;
        cu = -1;
        a = new String[]{"", "", "/SKINNYGUY_MM", "/SKINNYGIRL_MM", "/CHUBBYGIRL_MM", "/STRONGGUY_MM", "/GIANTGUY_MM"};
        R = new int[]{-1, -1, 51, 55, 9, 34, 3};
        String[] stringArray = new String[]{"/12", "/13", "/14", "/15", "/16", "/17", "/18", "/19", "/20", "/21", "/22", "/23", "/24", "/25"};
        int[] nArray5 = new int[]{5, 3, 2, 3, 3, 2, 2, 5, 2, 1, 2, 3, 3, 1};
        b = new String[]{"/40", "/41", "/42", "/43", "/44", "/45", "/46", "/47", "/48", "/49", "/50", "/51", "/52", "/53", "/54", "/55", "/56", "/57"};
        S = new int[]{-1, 0, 0, 4, 0, 1, 0, 0, 2, 1};
        int[] nArray6 = new int[]{-1, -1, -1, -1, -1, -1, -1, -1};
        c = new String[]{"null", "/32", "/33", "/34", "/35", "/36", "/37", "/38", "/39"};
        d = new String[]{"/40", "/41", "/42", "/43", "/44", "/45", "/46", "/47", "/49"};
        T = new int[]{1, 1, 1, 1, 1, 1, 1, 2};
        String[] stringArray2 = new String[]{"null", "null", "null", "null", "null", "null", "null", "null"};
        U = new int[]{-1, 2, 2, 2, 2, 3, 2, 2, -1, -1, -1, -1, -1};
    }

    protected final void a() {
        if (cv >= 0) {
            return;
        }
        cw = 176;
        cx = 208;
        f.a(System.currentTimeMillis());
        cv = 0;
        new Thread(this).start();
    }

    private static void aG() {
        a = null;
    }

    protected static void b() {
        if (!aO) {
            aO = true;
            g.c();
        }
    }

    protected final void c() {
        if (aO) {
            long l2;
            b = l2 = System.currentTimeMillis();
            d = l2;
            this.c = l2;
            aO = false;
            this.aH();
            aP = true;
            if (!aV) {
                this.repaint();
            }
            f.aL();
        }
    }

    public final void sizeChanged(int n2, int n3) {
        cw = n2;
        cx = n3;
    }

    private void aH() {
        if (a != null && a.getCurrent() != this) {
            a.setCurrent((Displayable)this);
        }
        this.setFullScreenMode(true);
    }

    private static void aI() {
        f.aK();
        a.put(new Integer(48), new Integer(6));
        a.put(new Integer(49), new Integer(7));
        a.put(new Integer(50), new Integer(1));
        a.put(new Integer(51), new Integer(9));
        a.put(new Integer(52), new Integer(3));
        a.put(new Integer(53), new Integer(5));
        a.put(new Integer(54), new Integer(4));
        a.put(new Integer(55), new Integer(13));
        a.put(new Integer(56), new Integer(2));
        a.put(new Integer(57), new Integer(15));
        a.put(new Integer(35), new Integer(17));
        a.put(new Integer(42), new Integer(16));
        a.put(new Integer(-6), new Integer(18));
        a.put(new Integer(-7), new Integer(19));
        b.put(new Integer(-5), new Integer(5));
        b.put(new Integer(-1), new Integer(1));
        b.put(new Integer(-2), new Integer(2));
        b.put(new Integer(-3), new Integer(3));
        b.put(new Integer(-4), new Integer(4));
    }

    public final void run() {
        try {
            this.aH();
            aV = false;
            while (cv >= 0) {
                if (!aO) {
                    this.repaint();
                    this.serviceRepaints();
                    this.aF();
                    aP = false;
                    long l2 = System.currentTimeMillis();
                    this.c = Math.min(this.c, l2);
                    if (cy >= 0) {
                        if (cy == 0) {
                            Thread.yield();
                        } else {
                            Thread.sleep(cy);
                        }
                    } else {
                        Thread.sleep(Math.max(1L, (long)cY - (l2 - this.c)));
                    }
                    this.c = System.currentTimeMillis();
                    continue;
                }
                this.c = Math.min(this.c, System.currentTimeMillis());
                Thread.sleep(1L);
            }
        }
        catch (Exception exception) {
            cv = -1;
        }
        f.aG();
        a.notifyDestroyed();
    }

    public final void paint(Graphics graphics) {
        this.a(graphics);
    }

    private void a(Graphics graphics) {
        if (aO || aV) {
            return;
        }
        aV = true;
        f.aJ();
        b = System.currentTimeMillis();
        cz = (int)(b - d);
        if (cz < 0) {
            cz = 0;
        }
        if (cz > 1000) {
            cz = 1000;
        }
        d = b;
        cA += cz;
        ++cB;
        try {
            b = aR && f.m() ? (d = c) : (d = graphics);
            this.aE();
            if (aR && aT) {
                boolean bl = false;
                if (f.m()) {
                    graphics.drawImage(b, 0, 0, 20);
                    cS = 0;
                }
            }
        }
        catch (Exception exception) {
            cv = -1;
        }
        aV = false;
    }

    protected final void keyPressed(int n2) {
        int n3 = 1 << f.b(n2);
        cG |= n3;
        cF |= n3;
    }

    protected final void keyReleased(int n2) {
        int n3 = 1 << f.b(n2);
        cH |= n3;
        cF &= ~n3;
    }

    private static void aJ() {
        cC = cG;
        cD = cH;
        cE = cF;
        cG = 0;
        cH = 0;
        if (cJ > 0) {
            if (cJ != Integer.MAX_VALUE) {
                cJ -= cz;
            }
            f.aL();
        }
    }

    private static void aK() {
        b = new Hashtable();
        a = new Hashtable();
    }

    private static void a(boolean bl, int n2, int n3) {
        Integer n4;
        Hashtable hashtable = null;
        hashtable = bl ? b : a;
        Integer n5 = (Integer)hashtable.get(n4 = new Integer(n2));
        if (n5 != null) {
            hashtable.remove(n4);
        }
        hashtable.put(n4, new Integer(n3));
    }

    private static byte b(int n2) {
        Integer n3 = new Integer(n2);
        if (a == null) {
            return 0;
        }
        Integer n4 = (Integer)a.get(n3);
        if (n4 != null) {
            return n4.byteValue();
        }
        n4 = (Integer)b.get(n3);
        if (n4 != null) {
            return n4.byteValue();
        }
        return 0;
    }

    private static void aL() {
        cC = 0;
        cD = 0;
        cE = 0;
        cF = 0;
        cG = 0;
        cH = 0;
    }

    public static int b() {
        int n2 = 24;
        while (--n2 >= 0) {
            if ((cE & 1 << n2) == 0) continue;
            return n2;
        }
        return -1;
    }

    public static boolean b(int n2) {
        return (cE & 1 << n2) != 0;
    }

    public static int c() {
        if (cC == 0) {
            return -1;
        }
        int n2 = 24;
        while (--n2 >= 0) {
            if ((cC & 1 << n2) == 0) continue;
            return n2;
        }
        return -1;
    }

    private static int p() {
        if (cD == 0) {
            return -1;
        }
        int n2 = 24;
        while (--n2 >= 0) {
            if ((cD & 1 << n2) == 0) continue;
            return n2;
        }
        return -1;
    }

    private static boolean j(int n2) {
        return (cC & 1 << n2) != 0;
    }

    public static boolean c(int n2) {
        return (cD & 1 << n2) != 0;
    }

    static final int a(int n2) {
        return n2 + (cK >> 1) >> 8;
    }

    private static void a(long l2) {
        if (a == null) {
            a = new Random(l2);
            return;
        }
        a.setSeed(l2);
    }

    static int a(int n2, int n3) {
        if (n3 != n2) {
            int n4 = a.nextInt();
            if (n4 < 0) {
                n4 *= -1;
            }
            return n2 + n4 % (n3 - n2);
        }
        return n3;
    }

    private static int c(int n2, int n3) {
        long l2 = (long)n2 * (long)n3 + (long)(cK >> 1) >> 8;
        return (int)l2;
    }

    static int b(int n2, int n3) {
        return (int)(((long)n2 << 8 << 1) / (long)n3 + 1L) >> 1;
    }

    private static InputStream a(String string) {
        InputStream inputStream = "".getClass().getResourceAsStream(string);
        return inputStream;
    }

    static void a(String string) {
        cZ = 1;
        f.a(string, null, 0);
    }

    private static void a(String string, byte[] byArray, int n2) {
        if (k != null && string != null && string.compareTo(k) == 0) {
            return;
        }
        f.d();
        k = string;
        k = byArray;
        da = n2;
        a = f.b(k);
        b = (short)f.e();
        c = (short)f.e();
        e = new short[c];
        for (int i2 = 0; i2 < c; ++i2) {
            f.e[i2] = (short)f.e();
        }
        dc = 0;
        f.aM();
    }

    private static InputStream b(String string) {
        InputStream inputStream = null;
        if (cZ == 3) {
            inputStream = new ByteArrayInputStream(k, da, k.length - da);
        } else if (cZ != 2 && cZ == 1) {
            inputStream = f.a(string);
        }
        return inputStream;
    }

    private static void aM() {
        int n2 = dc == c - 1 ? b - e[dc] : e[dc + 1] - e[dc];
        W = new int[n2 + 1];
        for (int i2 = 0; i2 < n2 + 1; ++i2) {
            f.W[i2] = f.f();
        }
    }

    static void d() {
        f.aN();
        if (cZ == 3) {
            k = null;
        }
    }

    private static void aN() {
        if (a != null) {
            try {
                a.close();
            }
            catch (Exception exception) {}
            a = null;
        }
        db = 0;
    }

    static int b(int n2) {
        String string;
        int n3;
        for (n3 = c - 1; n3 >= 0 && e[n3] > n2; --n3) {
        }
        if (dc != n3) {
            dc = n3;
            f.d();
            if (dc == 0) {
                string = k;
                k = null;
                f.a(string);
            } else {
                a = f.b(k + "." + dc);
                f.aM();
            }
        } else if (a == null) {
            if (dc == 0) {
                string = k;
                k = null;
                f.a(string);
            } else {
                a = f.b(k + "." + dc);
            }
        }
        int n4 = W[n2 -= e[dc]];
        int n5 = W[n2 + 1] - W[n2];
        f.Y(n4);
        aW = false;
        if (n5 > 0) {
            cN = f.d() & 0xFF;
            --n5;
        }
        return n5;
    }

    static byte[] a(int n2) {
        int n3 = f.b(n2);
        byte[] byArray = null;
        byArray = new byte[n3];
        f.a(byArray, 0, byArray.length);
        return byArray;
    }

    private static void Y(int n2) {
        if (db == n2) {
            return;
        }
        if (db > n2) {
            f.aN();
            a = dc == 0 ? f.b(k) : f.b(k + "." + dc);
        } else {
            n2 -= db;
        }
        f.Z(n2);
    }

    private static void Z(int n2) {
        if (n2 == 0) {
            return;
        }
        if (cZ == 3) {
            db += n2;
            try {
                while (n2 > 0) {
                    n2 = (int)((long)n2 - a.skip(n2));
                }
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        if (l == null) {
            l = new byte[256];
        }
        while (n2 > 256) {
            f.a(l, 0, 256);
            n2 -= 256;
        }
        if (n2 > 0) {
            f.a(l, 0, n2);
        }
    }

    static int d() {
        int n2 = 0;
        try {
            n2 = a.read();
        }
        catch (Exception exception) {}
        ++db;
        return n2;
    }

    static int e() {
        return f.d() & 0xFF | (f.d() & 0xFF) << 8;
    }

    static int f() {
        return f.d() & 0xFF | (f.d() & 0xFF) << 8 | ((f.d() & 0xFF) << 16 | (f.d() & 0xFF) << 24);
    }

    private static int a(byte[] byArray, int n2, int n3) {
        int n4 = n2;
        int n5 = n3;
        int n6 = 0;
        try {
            while (n5 > 0) {
                n6 = a.read(byArray, n4, n5);
                n5 -= n6;
                n4 += n6;
            }
        }
        catch (Exception exception) {}
        db += n3;
        return n3;
    }

    private static Object a(int n2) {
        f.b(n2);
        dd = 0;
        Object object = f.a(a);
        db += dd;
        return object;
    }

    static final int a(Graphics graphics) {
        return graphics.getClipX();
    }

    static final int b(Graphics graphics) {
        return graphics.getClipY();
    }

    static final int c(Graphics graphics) {
        return graphics.getClipWidth();
    }

    static final int d(Graphics graphics) {
        return graphics.getClipHeight();
    }

    static final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.clipRect(n2, n3, n4, n5);
    }

    static final void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setClip(n2, n3, n4, n5);
    }

    static final boolean a(Graphics graphics) {
        return graphics != null;
    }

    private static void f(int n2, int n3, int n4, int n5) {
        b.drawLine(n2, n3, n4, n5);
    }

    static final void c(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.fillRect(n2, n3, n4, n5);
    }

    static final void b(int n2, int n3, int n4, int n5) {
        b.drawRect(n2, n3, n4, n5);
    }

    private static void c(int n2, int n3, int n4, int n5, int n6, int n7) {
        b.drawRoundRect(n2, n3, n4, n5, n6, n7);
    }

    private static void d(int n2, int n3, int n4, int n5, int n6, int n7) {
        b.fillRoundRect(n2, n3, n4, n5, n6, n7);
    }

    private static void a(Graphics graphics, Image image, int n2, int n3, int n4) {
        try {
            graphics.drawImage(image, n2, n3, n4);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static final void a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, boolean bl2, int n8) {
        if (n8 != 0) {
            if ((n8 & 4) != 0) {
                n3 = n6;
                n6 = n7;
                n7 = n3;
                n3 = n6;
            }
            nArray = h.a(nArray, n6, n7, n8);
        }
        int n9 = graphics.getTranslateX();
        int n10 = graphics.getTranslateY();
        graphics.translate(-n9, -n10);
        graphics.drawRGB(nArray, n2, n3, n4 + n9, n5 + n10, n6, n7, bl);
        graphics.translate(n9, n10);
    }

    private static int a(byte[] byArray, int n2, short s) {
        byArray[n2++] = (byte)(s & 0xFF);
        byArray[n2++] = (byte)(s >>> 8 & 0xFF);
        return n2;
    }

    private static byte a(byte[] byArray, int n2) {
        return byArray[n2];
    }

    static short a(byte[] byArray, int n2) {
        return (short)(byArray[n2++] & 0xFF | (byArray[n2] & 0xFF) << 8);
    }

    static void a(Object object, int n2, Object object2, int n3, int n4) throws Exception {
        System.arraycopy(object, n2, object2, n3, n4);
    }

    private static Object a(InputStream inputStream) {
        Object[] objectArray = null;
        try {
            int n2 = f.a(inputStream);
            int n3 = n2 >> 4;
            int n4 = n2 & 7;
            int n5 = (n2 & 8) != 0 ? f.b(inputStream) : f.a(inputStream);
            switch (n4) {
                case 0: {
                    byte[] byArray = new byte[n5];
                    for (int i2 = 0; i2 < n5; ++i2) {
                        byArray[i2] = (byte)f.a(inputStream);
                    }
                    objectArray = byArray;
                    break;
                }
                case 1: {
                    short[] sArray = new short[n5];
                    if (n3 == 0) {
                        for (int i3 = 0; i3 < n5; ++i3) {
                            sArray[i3] = (byte)f.a(inputStream);
                        }
                    } else {
                        for (int i4 = 0; i4 < n5; ++i4) {
                            sArray[i4] = (short)f.b(inputStream);
                        }
                    }
                    objectArray = sArray;
                    break;
                }
                case 2: {
                    int[] nArray = new int[n5];
                    if (n3 == 0) {
                        for (int i5 = 0; i5 < n5; ++i5) {
                            nArray[i5] = (byte)f.a(inputStream);
                        }
                    } else if (n3 == 1) {
                        for (int i6 = 0; i6 < n5; ++i6) {
                            nArray[i6] = (short)f.b(inputStream);
                        }
                    } else {
                        for (int i7 = 0; i7 < n5; ++i7) {
                            nArray[i7] = f.c(inputStream);
                        }
                    }
                    objectArray = nArray;
                    break;
                }
                default: {
                    Object[] objectArray2;
                    switch (n4 &= 3) {
                        case 0: {
                            if (n3 == 2) {
                                byte[][] byArrayArray = new byte[n5][];
                                objectArray2 = (Object[])byArrayArray;
                                break;
                            }
                            byte[][][] byArrayArray = new byte[n5][][];
                            objectArray2 = (Object[])byArrayArray;
                            break;
                        }
                        case 1: {
                            if (n3 == 2) {
                                short[][] sArrayArray = new short[n5][];
                                objectArray2 = (Object[])sArrayArray;
                                break;
                            }
                            short[][][] sArrayArray = new short[n5][][];
                            objectArray2 = (Object[])sArrayArray;
                            break;
                        }
                        default: {
                            if (n3 == 2) {
                                int[][] nArrayArray = new int[n5][];
                                objectArray2 = (Object[])nArrayArray;
                                break;
                            }
                            int[][][] nArrayArray = new int[n5][][];
                            objectArray2 = (Object[])nArrayArray;
                        }
                    }
                    for (int i8 = 0; i8 < n5; ++i8) {
                        objectArray2[i8] = f.a(inputStream);
                    }
                    objectArray = objectArray2;
                    break;
                }
            }
        }
        catch (Exception exception) {}
        return objectArray;
    }

    private static int a(InputStream inputStream) throws Exception {
        int n2 = inputStream.read();
        if (n2 >= 0) {
            ++dd;
        }
        return n2;
    }

    private static int b(InputStream inputStream) throws Exception {
        return f.a(inputStream) & 0xFF | (f.a(inputStream) & 0xFF) << 8;
    }

    private static int c(InputStream inputStream) throws Exception {
        return f.a(inputStream) & 0xFF | (f.a(inputStream) & 0xFF) << 8 | ((f.a(inputStream) & 0xFF) << 16 | (f.a(inputStream) & 0xFF) << 24);
    }

    private static int a(InputStream inputStream, byte[] byArray, int n2, int n3) {
        int n4 = n2;
        int n5 = n3;
        int n6 = 0;
        try {
            while (n5 > 0) {
                n6 = inputStream.read(byArray, n4, n5);
                n5 -= n6;
                n4 += n6;
            }
        }
        catch (Exception exception) {}
        dd += n3;
        return n3;
    }

    private static String c(int n2) {
        switch (n2) {
            case 0: {
                return l;
            }
            case 1: {
                return m;
            }
            case 2: {
                return n;
            }
            case 3: {
                return o;
            }
            case 4: {
                return p;
            }
            case 5: {
                return q;
            }
            case 6: {
                return r;
            }
            case 7: {
                return s;
            }
            case 8: {
                return t;
            }
            case 9: {
                return u;
            }
            case 10: {
                return v;
            }
            case 12: {
                return x;
            }
            case 11: {
                return w;
            }
            case 13: {
                return y;
            }
            case 14: {
                return z;
            }
        }
        return null;
    }

    private static int d(InputStream inputStream) {
        int n2 = 0;
        try {
            n2 = f.a(inputStream);
            f.V[n2] = f.c(inputStream);
            if (V[n2] > 512) {
                f.V[n2] = 512;
            }
            f.k[n2] = new int[V[n2] + 1];
            for (int i2 = 1; i2 < V[n2] + 1; ++i2) {
                f.k[n2][i2] = f.c(inputStream);
            }
            f.b[n2] = new byte[k[n2][V[n2]]];
            f.a(inputStream, b[n2], 0, b[n2].length);
        }
        catch (Exception exception) {
            new StringBuffer().append("exception during loading ").append(exception);
        }
        return n2;
    }

    private static void a(String string, int n2) {
        f.aa(n2);
        f.a(string);
        f.b(n2);
        if (X == null) {
            X = new int[40];
            for (int i2 = 0; i2 < 40; ++i2) {
                f.X[i2] = -1;
            }
            b = new byte[40][];
            k = new int[40][];
            V = new int[40];
        }
        f.X[n2] = f.d(a);
        f.d();
    }

    private static void b(String string, int n2) {
        if (X == null || b == null) {
            return;
        }
        f.a(string);
        f.b(n2);
        f.X[n2] = f.d(a);
        f.d();
    }

    private static String d(int n2) {
        int n3 = n2 >> 9;
        int n4 = n2 & 0x1FF;
        try {
            int n5 = k[n3][n4 + 1] - k[n3][n4];
            if (n5 == 0) {
                return null;
            }
            return new String(b[n3], k[n3][n4], n5, j);
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static void aa(int n2) {
        if (X != null) {
            int n3 = X[n2];
            if (n3 == -1) {
                return;
            }
            f.k[n3] = null;
            f.b[n3] = null;
            f.V[n3] = 0;
            f.X[n2] = -1;
        }
    }

    private static String a(String string, String string2) {
        return f.a(string, new String[]{string2});
    }

    private static String a(String string, String[] stringArray) {
        String string2 = "";
        int n2 = string.indexOf(37);
        if (n2 < 0) {
            return string;
        }
        int n3 = 0;
        n2 = 0;
        do {
            if ((n2 = string.indexOf(37, n2)) < 0 || n2 == string.length() - 1) {
                string2 = string2 + string.substring(n3);
                n2 = -1;
                continue;
            }
            if (string.charAt(n2 + 1) == 's') {
                int n4 = -1;
                if (n2 + 2 < string.length()) {
                    n4 = string.charAt(n2 + 2) - 48;
                }
                if (n4 >= 0 && n4 <= 9) {
                    string2 = string2 + string.substring(n3, n2);
                    string2 = string2 + stringArray[n4];
                    n2 = n3 = n2 + 3;
                    continue;
                }
                ++n2;
                continue;
            }
            ++n2;
        } while (n2 >= 0);
        return string2;
    }

    private static boolean k(int n2) {
        if (X == null) {
            return false;
        }
        if (n2 >= 40) {
            return false;
        }
        return X[n2] >= 0;
    }

    private static void aO() {
        if (a == null) {
            return;
        }
        try {
            a.closeRecordStore();
        }
        catch (RecordStoreException recordStoreException) {}
        a = null;
    }

    private static void c(String string) throws RecordStoreException {
        a = RecordStore.openRecordStore((String)string, (boolean)true);
    }

    private static byte[] a(String string) {
        return f.b(string);
    }

    private static byte[] b(String string) {
        byte[] byArray = null;
        try {
            f.c(string);
            if (a.getNumRecords() > 0) {
                byArray = a.getRecord(1);
            }
        }
        catch (RecordStoreException recordStoreException) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append((Object)recordStoreException);
            byArray = null;
        }
        f.aO();
        return byArray;
    }

    private static void a(String string, byte[] byArray) {
        f.a(string, byArray, 0, byArray.length);
    }

    private static void a(String string, byte[] byArray, int n2, int n3) {
        try {
            f.c(string);
            if (a.getNumRecords() > 0) {
                a.setRecord(1, byArray, n2, n3);
            } else {
                a.addRecord(byArray, n2, n3);
            }
        }
        catch (RecordStoreException recordStoreException) {}
        f.aO();
    }

    public static void d(int n2) {
        if (n2 != de || Y == null) {
            de = n2;
            if (Y == null) {
                Y = new int[256];
            }
            int n3 = 256;
            while (n3 > 0) {
                f.Y[--n3] = n2;
            }
        }
    }

    public static void d(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6 = f.a(graphics);
        int n7 = f.b(graphics);
        int n8 = f.c(graphics);
        int n9 = f.d(graphics);
        int n10 = n2 > n6 ? n2 : n6;
        int n11 = n3 > n7 ? n3 : n7;
        int n12 = (n2 + n4 < n6 + n8 ? n2 + n4 : n6 + n8) - n10;
        int n13 = (n3 + n5 < n7 + n9 ? n3 + n5 : n7 + n9) - n11;
        if (n12 <= 0 || n13 <= 0) {
            return;
        }
        f.b(graphics, n10, n11, n12, n13);
        if (n12 * n13 < 256) {
            int n14 = n13;
            int n15 = n12;
            int n16 = n11;
            int n17 = n10;
            int n18 = n12;
            int[] nArray = Y;
            Graphics graphics2 = graphics;
            f.a(graphics2, nArray, 0, n18, n17, n16, n15, n14, true, true, 0);
        } else {
            n12 += n10;
            n13 += n11;
            for (int i2 = n10; i2 < n12; i2 += 16) {
                for (int i3 = n11; i3 < n13; i3 += 16) {
                    int n19 = i3;
                    int n20 = i2;
                    int[] nArray = Y;
                    Graphics graphics3 = graphics;
                    f.a(graphics3, nArray, 0, 16, n20, n19, 16, 16, true, true, 0);
                }
            }
        }
        f.b(graphics, n6, n7, n8, n9);
    }

    private static boolean m() {
        return cS != 0 || cR != 0;
    }

    static final int[] a(Graphics graphics, int[] nArray, int n2, int n3, int n4, int n5, int n6, boolean bl, boolean bl2) {
        aU = bl;
        cP = n4;
        cQ = n5;
        if ((cO & 0xD80) != 0) {
            if ((n6 & 4) != 0) {
                cP = n5;
                cQ = n4;
                n4 = cP;
                n5 = cQ;
            }
            nArray = h.a(nArray, n4, n5, n6);
        }
        h.a(nArray, n4, n5);
        return null;
    }
}

