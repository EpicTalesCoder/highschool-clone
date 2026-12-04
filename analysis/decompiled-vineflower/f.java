import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public final class f extends Canvas implements l, Runnable {
   public static int a;
   public static int b;
   public static int c;
   public static boolean a;
   public static boolean b;
   public static int d;
   public static int e;
   public static boolean c = true;
   public static boolean d = true;
   public static final int[][] a;
   public static int[] a = new int[]{0, 0, 0, 6, 6, 0, 0, 6, 0, 3, 0, 6, 6, 6, 6, 6, 0, 0, 0, 0, 3, 0, 0, 0, 6, 0};
   public static final int[][] b;
   public static final int[] b;
   public static final int[][] c = new int[][]{{-1, -1}, {2, 5}, {1, 4}, {0, 3}};
   public static final int[][] d = new int[][]{{0, 10}, {5, 13}, {6, 21}, {6, 25}, {7, 20}, {9, 10}, {1, 30}};
   public static final int[] c = new int[]{0, 1, 2, 3, -1, -1, -1, 4, -1, 5, 6, -1, -1, -1, -1, -1, -1, -1, 14, -1, -1, -1, -1, -1, -1, 7, 8, 9, 11, 12, 13};
   public static int f;
   public static int g;
   public static int h;
   public static int i;
   public static boolean e;
   public static boolean f;
   public static byte[] a;
   public static byte[] b;
   static boolean g = true;
   public static int j = -1;
   public static int k = -1;
   public static boolean h = false;
   public static int[] d = new int[9];
   public static int[] e;
   public static int[] f = new int[30];
   public static int[] g = new int[30];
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
   static boolean j = true;
   static int A = 104;
   static int B = 15;
   public static final int[] i = new int[]{62, 94, 63, 67, 68, 69, 74, 71, 73};
   public static final int[] j = new int[]{0, 1};
   public static final int[] k = new int[]{0, 1, 2, 3, 4};
   public static final int[] l = new int[]{95, 68, 69, 60, 73};
   public static final int[] m = new int[]{943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943, 943};
   public static final int[] n = new int[]{155, 156, 158, 163, 164, 165};
   public static final int[] o = new int[]{34, 35};
   public static final int[] p = new int[]{6, 7};
   public static final int[] q = new int[]{29, 85, 205};
   public static final int[] r = new int[]{0};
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
   static boolean p = false;
   static boolean q = true;
   public static int G;
   public static boolean r;
   public static boolean s;
   public static g[] a = null;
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
   static boolean x = false;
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
   static boolean y = false;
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
   public static final int[] z = new int[]{8, 14, 13, 14, 9, 9};
   public static final int[] A = new int[]{12, 8, 10, 10, 8};
   public static int ak;
   public static int al;
   public static boolean A;
   public static boolean B = false;
   public static boolean C = false;
   public static boolean D = false;
   public static boolean E = false;
   public static boolean F = false;
   static byte[] i;
   static int[] B;
   static int[] C;
   static int[] D;
   static byte[] j;
   static long[] a;
   static int am;
   static int an = 0;
   static int ao = 0;
   static int ap;
   static int aq;
   static int ar;
   static int[] E;
   static boolean G;
   static d[] c = null;
   static d[] d = null;
   static int as = 0;
   static m[] a = null;
   static int[] F = null;
   static d c = null;
   static d[] e = null;
   static int at = -1;
   static int au;
   static d d = null;
   static int av;
   static int aw;
   static int ax;
   static int[][] f;
   static d e = null;
   static int[][] g = (int[][])null;
   static int ay = 0;
   static int az = 0;
   static int aA = 0;
   static int aB = 0;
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
   public static int bk = 0;
   public static int bl = 0;
   static boolean Q = false;
   public static int bm;
   public static int bn;
   public static Image a;
   public static Graphics a;
   public static int bo;
   public static int bp = 0;
   public static int bq = 0;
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
   public static String g = "0";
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
   public static int[] K = null;
   public static boolean af = false;
   public static Image[] a;
   public static h[] a;
   public static boolean ag;
   public static boolean ah;
   public static int bA = 100;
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
   public static int bH = -1;
   public static boolean ak = false;
   public static boolean al;
   public static h c;
   public static boolean am;
   public static boolean an;
   public static int bI;
   public static int bJ;
   public static boolean ao;
   public static int bK;
   public static boolean ap;
   public static int bL = 0;
   public static int bM;
   public static int bN = -1;
   public static int bO;
   public static int bP;
   public static int bQ;
   public static int bR;
   public static boolean aq = false;
   public static int bS;
   public static boolean ar;
   public static int bT = 0;
   public static int bU = 0;
   public static int bV = 0;
   public static int bW = 0;
   public static int bX = 0;
   public static boolean as = false;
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
   public static int ce = f.cw;
   public static int cf = f.cx - 30;
   public static int cg;
   public static int ch;
   public static int ci;
   public static boolean aw;
   public static boolean ax;
   public static boolean ay;
   public static boolean az;
   public static int[] O = new int[4];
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
   public static int[] Q = new int[5];
   public static short[] d = new short[1000];
   public static short a = 0;
   static int cu = -1;
   public static final String[] a = new String[]{"", "", "/SKINNYGUY_MM", "/SKINNYGIRL_MM", "/CHUBBYGIRL_MM", "/STRONGGUY_MM", "/GIANTGUY_MM"};
   public static final int[] R = new int[]{-1, -1, 51, 55, 9, 34, 3};
   public static final String[] b = new String[]{
      "/40", "/41", "/42", "/43", "/44", "/45", "/46", "/47", "/48", "/49", "/50", "/51", "/52", "/53", "/54", "/55", "/56", "/57"
   };
   public static final int[] S = new int[]{-1, 0, 0, 4, 0, 1, 0, 0, 2, 1};
   public static final String[] c = new String[]{"null", "/32", "/33", "/34", "/35", "/36", "/37", "/38", "/39"};
   public static final String[] d = new String[]{"/40", "/41", "/42", "/43", "/44", "/45", "/46", "/47", "/49"};
   public static final int[] T = new int[]{1, 1, 1, 1, 1, 1, 1, 2};
   public static final int[] U = new int[]{-1, 2, 2, 2, 2, 3, 2, 2, -1, -1, -1, -1, -1};
   public static Graphics b = null;
   private static Graphics d = null;
   static boolean aO;
   static int cv;
   static long b;
   static boolean aP;
   static int cw = 176;
   static int cx = 208;
   static Display a;
   private static boolean aV;
   static MIDlet a;
   private static int cY = 66;
   private long c;
   static int cy = -1;
   private static Image c = null;
   private static Graphics e = null;
   static boolean aQ = true;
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
   static int cI = -9999;
   static int cJ;
   private static Hashtable a;
   private static Hashtable b;
   static final int cK = 256;
   static Random a;
   static final int cL = 256;
   static final int cM = 804;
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
   private static int dd = 0;
   static String j = "UTF-8";
   private static int[] X;
   private static byte[][] b;
   static int[] V;
   private static int[][] k;
   private static String l = "EN";
   private static String m = "DE";
   private static String n = "FR";
   private static String o = "IT";
   private static String p = "ES";
   private static String q = "BR";
   private static String r = "PT";
   private static String s = "JP";
   private static String t = "CN";
   private static String u = "KR";
   private static String v = "RU";
   private static String w = "TR";
   private static String x = "PL";
   private static String y = "CZ";
   private static String z = "NL";
   private static RecordStore a;
   private static int de;
   private static int[] Y;
   static final boolean aR = false;
   static final boolean aS = false;
   static boolean aT = false;
   static int cO = 0;
   static int[][] j = (int[][])null;
   static boolean aU;
   static int cP;
   static int cQ;
   static Image b = null;
   static Graphics c = null;
   static int cR = 0;
   static int cS = 0;

   private static void e() {
      b = 1;
      a = -1;
      c = -1;
      a = false;
      b = true;
      d = 0;
      e = 0;
   }

   public static void a(int var0) {
      c = var0;
      a = true;
   }

   private static void e(int var0) {
      try {
         switch (b) {
            case 1:
               F(var0);
               break;
            case 2:
               G(var0);
               break;
            case 3:
               U(var0);
               break;
            case 4:
               H(var0);
               break;
            case 6:
               I(var0);
               break;
            case 7:
               J(var0);
               break;
            case 8:
               K(var0);
               break;
            case 9:
               L(var0);
               break;
            case 11:
               M(var0);
               break;
            case 12:
               N(var0);
               break;
            case 13:
               V(var0);
               break;
            case 14:
               W(var0);
               break;
            case 15:
               P(var0);
               break;
            case 16:
               O(var0);
               break;
            case 21:
               Q(var0);
               break;
            case 22:
               R(var0);
               break;
            case 23:
               S(var0);
               break;
            case 24:
               T(var0);
               break;
            case 25:
               X(var0);
            case 5:
            case 10:
            case 17:
            case 18:
            case 19:
            case 20:
            default:
               return;
         }
      } catch (Exception var2) {
         g = g + " " + var2;
         var2.printStackTrace();
      }
   }

   private void f() throws Exception {
      if (a) {
         e(3);
         a = false;
         b = true;
         a = b;
         b = c;
         c = -1;
      }

      if (b) {
         b = false;
         d = 0;
         e(0);
         e = 0;
      }

      if (k) {
         r();
         if (!k) {
            aL();
            e(1);
         }
      } else {
         x();
         e(1);
      }

      d++;
      e = e + cz;
   }

   private void g() throws Exception {
      if (k) {
         if (ax || aP) {
            e(2);
            s();
            t();
            ax = false;
            return;
         }
      } else {
         e(2);
         if (bt <= 0 && !p) {
            p();
         }
      }
   }

   private static void h() {
      f = false;
      e = true;
      h = 0;
      n(1);
      switch (f) {
         case 0:
            i = 16;
            return;
         case 1:
         case 4:
            i = 107;
            return;
         case 2:
            i = 13;
         case 3:
      }
   }

   private static boolean a() {
      if (e && f) {
         if (g != -1) {
            a(g);
         }

         e = false;
         g = -1;
         return true;
      } else {
         return false;
      }
   }

   private static void i() {
      g = "" + h;

      try {
         if (f == 0) {
            switch (h) {
               case 0:
                  if (g) {
                     a("/6");
                     a[16] = a(32, 31, false, false);
                     a[21] = a(44, 1, true, true);
                     d();
                     a = new g[35];
                     a[5] = new g(a[9], cw >> 1, cx >> 1);
                     a[24] = new g(a[9], 147, 156);
                     E();
                     g = false;
                  }

                  String var17;
                  a(var17 = "/" + c(bs), 0);
                  b(var17, 1);
                  b(var17, 2);
                  b(var17, 3);
                  break;
               case 1:
                  d();
                  a("/2");
                  break;
               case 2:
                  a[1] = a(1, 31, true, true);
                  break;
               case 3:
                  a[2] = a[1];
                  a[3] = a[2];
                  break;
               case 4:
                  short[] var16 = (short[])a(0);
                  a[1].a(var16);
                  a[2].a(var16);
                  a[3].a(var16);
                  break;
               case 5:
                  d();
                  break;
               case 6:
                  a("/3");
                  byte[] var15 = a(0);
                  a[0] = Image.createImage(var15, 0, var15.length);
                  d();
                  break;
               case 7:
                  d();
                  a("/CHARACTERS");
                  a = a(3, 1, false, false);
                  break;
               case 8:
                  b = a(2, 1, false, false);
               case 9:
               case 10:
               default:
                  break;
               case 11:
                  d();
                  a(a[3]);
                  a.a(0, a(0));
                  a.a(12, a(12));
                  a.a(13, a(13));
                  a.a(14, a(14));
                  a.o = 12;
                  break;
               case 12:
                  d();
                  a(a[2]);
                  b.a(0, a(0));
                  b.a(11, a(11));
                  b.a(12, a(12));
                  b.a(13, a(13));
                  b.o = 11;
                  break;
               case 13:
                  d();
                  a("/6");
                  a[17] = a(33, 1, true, true);
                  a[7] = new g(a[9], cw >> 1, cx >> 1);
                  a[8] = new g(a[9], cw >> 1, cx >> 1);
                  a[6] = new g(a[9], cw >> 1, cx >> 1);
                  a[0] = new g(a[9], cw >> 1, cx >> 1);
                  a[11] = new g(a[16], cw >> 1, cx >> 1);
                  a[13] = new g(a, 0, 0);
                  a[12] = new g(b, 0, 0);
                  a[14] = new g(a[9], 0, 0);
                  a[16] = new g(a[9], 0, 0);
                  a[4] = new g(a[9], cw >> 1, (cx >> 1) + -15);
                  a[9] = new g(a[9], 0, 0);
                  a[23] = new g(a[9], 0, 0);
                  a[9].a(38, -1);
                  aI = a[2].g;
                  aJ = a[2].h;
                  break;
               case 14:
                  c = new short[1000];
                  j();
                  a("/40");
                  n();
                  g(a(0));
                  d();
                  break;
               case 15:
                  d();
                  a("/3");
                  byte[] var0 = a(1);
                  a[2] = Image.createImage(var0, 0, var0.length);
                  b.a(GloftHUHS.a, a, cw, cx);
            }
         } else if (f == 1) {
            switch (h) {
               case 0:
                  a = null;
                  a[13] = null;
                  a[2] = null;
                  j = false;
                  a[16] = null;
                  a[11] = null;
                  h = null;
                  b = null;
                  a[12] = null;
                  H = 0;
                  bO = 0;
                  d.a();
                  n();
                  U();
                  a[0] = null;
                  d();
                  a("/6");
                  break;
               case 1:
                  au = -1;
                  if (!V) {
                     ck = -1;
                  }

                  if (ai && i[bD][10] != -1) {
                     ck = i[bD][10];
                  }

                  k();
                  break;
               case 2:
                  a(a(1));
                  break;
               case 3:
                  d();
                  l();
                  if (cj == 16 && (ck == 5 || ck == 3)) {
                     d.a[d.L][P] = true;
                     d.b[d.N][Q] = true;
                  }

                  for (byte var22 = 0; var22 < E.length; var22 += 8) {
                     if (d.g == 0) {
                        b(E[var22 + 0], E[var22 + 1], E[var22 + 2], E[var22 + 3], true);
                     } else if (d.g == 1) {
                        b(E[var22 + 4], E[var22 + 5], E[var22 + 6], E[var22 + 7], true);
                     }
                  }

                  E = null;
                  d.r();
                  d.l();
                  a(false, aD);
                  d.u();
                  N = null;
                  u();
                  av();
                  int[] var23;
                  (var23 = new int[10])[0] = 18;
                  var23[1] = -100;
                  var23[4] = 0;
                  var23[5] = -1;
                  var23[6] = 0;
                  var23[7] = 0;
                  e = d.a(2, var23);
                  aK = false;
                  ae = false;
                  ap = false;
                  aN = false;
                  ar = false;
                  if (V) {
                     E();
                     if (!aG) {
                        int var8 = d.e;
                        d.R = d.e << 8;
                        int var9 = d.f;
                        d.Q = d.f << 8;
                        if (!aH) {
                           D();
                        } else if (cj == 11 && cg >= 7) {
                           d.e[1] = P;
                           d.e[4] = Q;
                        }
                     }

                     S();
                  }

                  if (ai && i != null) {
                     d.R = i[bD][0] << 8;
                     d.Q = i[bD][1] << 8;
                     cg = i[bD][2];
                  }

                  for (d var40 = d.a[1]; var40 != null; var40 = var40.b) {
                     if (var40.G != 15) {
                        if (var40.G == 4) {
                           var40.e[1] = d.b(var40.L, var40.e[1]);
                           var40.e[4] = d.a(var40.N, var40.e[4]);
                           if (var40.L > -1) {
                              d.a[var40.L][var40.e[1]] = true;
                           }

                           if (var40.N > -1 && var40.N < 14) {
                              d.b[var40.N][var40.e[4]] = true;
                           }
                        }
                     } else {
                        var40.e[1] = d.b(var40.L, var40.e[1]);
                        var40.e[4] = d.a(var40.N, var40.e[4]);
                        if (var40.L > -1) {
                           d.a[var40.L][var40.e[1]] = true;
                        }

                        if (var40.N > -1 && var40.N < 14) {
                           d.b[var40.N][var40.e[4]] = true;
                        }

                        byte var44 = 0;
                        byte var3 = 5;
                        if (d.g == 0) {
                           var44 += 5;
                           var3 += 5;
                        }

                        for (int var4 = var44; var4 < var3; var4++) {
                           int var5 = d.d[var4][0];
                           int var6 = d.d[var4][1];
                           var5 = d.b(var40.L, var5);
                           var6 = d.b(var40.L, var6);
                           if (d.a[var40.L][var5]) {
                              d.a[var40.L][var6] = true;
                           }
                        }

                        if (d.c(5)) {
                           if (d.g == 0) {
                              int var51 = d.b(2, 26);
                              d.a[2][var51] = true;
                           } else {
                              int var52 = d.b(2, 25);
                              d.a[2][var52] = true;
                           }
                        }
                     }
                  }
                  break;
               case 4:
                  m();
                  break;
               case 5:
                  d();
                  a("/6");
                  d.a(h - 5);
                  break;
               case 26:
                  d();
                  a("/CHARACTERS");
                  d.b(h - 26);
               case 33:
               case 75:
                  break;
               case 47:
                  d();
                  a("/7");
                  d.a(h - 47);
                  break;
               case 68:
                  d.a(h - 68, false, false);
                  break;
               case 97:
                  d();
                  a("/TILESETS");
                  int var21 = 0;
                  if (ck == 9 && cg >= 11) {
                     var21 = 3;
                  } else if (ck == 5 || ck == 9) {
                     var21 = cm;
                  } else if (ck == 3 && cj == 16) {
                     var21 = 1;
                  }

                  c = a(S[ck], 1 << var21, true, false);
                  c.c(var21);
                  break;
               case 98:
                  d();
                  a(c[ck]);
                  g.a(cw, cx - 30, 12, 12);
                  g.a(0, a(0), a(1), a(2), c, true, 16, 0, 0);
                  d();
                  a(d[ck]);
                  b(a(1));
                  d();
                  aj();
                  int[] var20;
                  (var20 = new int[5])[0] = 13;
                  var20[1] = -199;
                  var20[2] = 802;
                  var20[3] = 274;
                  d var39;
                  (var39 = d.a(var20)).P = 0;
                  d(var39);
                  ay();
                  var20[0] = 10;
                  var20[1] = -100;
                  var20[2] = 0;
                  var20[3] = 0;
                  var20[4] = 0;
                  d.a(var20);
                  break;
               case 99:
                  d();
                  a("/DIA");
                  int[] var19 = new int[as];

                  for (int var1 = 0; var1 < as; var1++) {
                     if ((F[var1] != 16 || bB == 10 || bB == 5) && (F[var1] != 13 || bB == 9 || bB == 4) && (F[var1] != 17 || !x) && (F[var1] != 20 || x)) {
                        a[var1].a(F[var1]);
                        a[var1].b(0);
                        var19[var1] = aU / 512;
                     }
                  }

                  String var38 = "/" + c(bs);

                  for (int var2 = 0; var2 < as; var2++) {
                     if (!k(var19[var2])) {
                        b(var38, var19[var2]);
                     }
                  }
                  break;
               case 100:
                  S = false;
                  aL = false;
                  aM = true;
                  break;
               case 101:
                  bz = a(0, 20);
                  M = new int[10];
                  aq();
                  H = new int[5];
                  a[2] = new g(a[9], 0, 0);
                  a[3] = new g(a[9], 0, 0);
                  a[10] = new g(a[9], cw >> 1, (cx >> 1) + -10);
                  a[20] = new g(a[9], cw >> 1, 175);
                  a[21] = new g(a[9], 0, 0);
                  a[22] = new g(a[9], 0, 0);
                  a[22].a();
                  if (d.g == 0) {
                     a[10].a(57, -1);
                  } else if (d.g == 1) {
                     a[10].a(53, -1);
                  }
                  break;
               case 102:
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
               case 103:
                  d.i();
                  break;
               case 104:
                  ch = 0;
                  bN = -1;
                  break;
               case 105:
                  for (d var18 = d.a[1]; var18 != null; var18 = var18.b) {
                     if (var18.G == 26 && a(var18.e[0], var18.e[1])) {
                        if (h[var18.e[0]][8] == 1) {
                           var18.e[7] = 1;
                           var18.M = var18.e[3];
                           var18.a.a(var18.M, 1);
                        } else {
                           var18.G = -1;
                        }
                     }
                  }
                  break;
               case 106:
                  o();
                  V = false;
                  az();
                  h = null;
                  af();
                  c.j();
                  bt = 4;
                  n(0);
                  if (!aD) {
                     U = true;
                     B();
                  }
                  break;
               default:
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
            }
         } else if (f == 2) {
            switch (h) {
               case 0:
                  d = null;
                  f = (int[][])null;
                  H = null;
                  M = null;
                  f = null;
                  d.a = (Image[][])null;
                  d.b = (Image[][])null;
                  ap = 0;
                  aF = -1;
                  d.h();
                  au();

                  for (int var28 = 0; var28 < 35; var28++) {
                     switch (var28) {
                        case 1:
                        case 2:
                        case 3:
                        case 10:
                        case 12:
                        case 13:
                        case 15:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        default:
                           a[var28] = null;
                           break;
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
                        case 27:
                     }
                  }
                  break;
               case 1:
                  d.c();
                  a[6] = null;
                  break;
               case 2:
                  for (int var27 = 0; var27 < T[ck]; var27++) {
                     g.d(var27);
                  }
                  break;
               case 3:
                  for (int var24 = 0; var24 < a.length; var24++) {
                     a[var24] = null;
                  }

                  a = null;
                  F = null;

                  for (int var25 = 4; var25 < 40; var25++) {
                     if (k(var25)) {
                        aa(var25);
                     }
                  }

                  if (a[2] == null) {
                     a("/3");
                     byte[] var26 = a(1);
                     a[2] = Image.createImage(var26, 0, var26.length);
                     d();
                  }

                  x = false;
                  break;
               case 4:
                  d();
                  a("/CHARACTERS");
                  a = a(3, 1, false, false);
                  break;
               case 5:
                  b = a(2, 1, false, false);
               case 6:
               case 7:
               case 10:
               case 11:
               default:
                  break;
               case 8:
                  d();
                  a(a[3]);
                  a.a(0, a(0));
                  a.a(12, a(12));
                  a.a(13, a(13));
                  a.a(14, a(14));
                  a.o = 12;
                  break;
               case 9:
                  d();
                  a(a[2]);
                  b.a(0, a(0));
                  b.a(11, a(11));
                  b.a(12, a(12));
                  b.a(13, a(13));
                  b.o = 11;
                  break;
               case 12:
                  a[13] = new g(a, 0, 0);
                  a[12] = new g(b, 0, 0);
                  X = 0;
                  if (d.g == 0) {
                     a[15] = a[13];
                  } else if (d.g == 1) {
                     a[15] = a[12];
                  }

                  j = true;
                  a("/6");
                  a[16] = a(32, 31, true, true);
                  a[11] = new g(a[16], cw >> 1, cx >> 1);
                  d();
            }
         } else if (f == 3) {
            switch (h) {
               case 0:
                  d();
                  ap = false;
                  break;
               case 1:
                  au = -1;
                  k();
                  break;
               case 2:
                  a(a(1));
                  break;
               case 3:
                  l();

                  for (byte var33 = 0; var33 < E.length; var33 += 8) {
                     if (d.g == 0) {
                        b(E[var33 + 0], E[var33 + 1], E[var33 + 2], E[var33 + 3], true);
                     } else if (d.g == 1) {
                        b(E[var33 + 4], E[var33 + 5], E[var33 + 6], E[var33 + 7], true);
                     }
                  }

                  E = null;
                  if (!aG) {
                     d.e[1] = P;
                     d.e[4] = Q;
                  }

                  for (d var34 = d.a[1]; var34 != null; var34 = var34.b) {
                     if (var34.G != 15) {
                        if (var34.G == 4) {
                           var34.e[1] = d.b(var34.L, var34.e[1]);
                           var34.e[4] = d.a(var34.N, var34.e[4]);
                           if (var34.L > -1) {
                              d.a[var34.L][var34.e[1]] = true;
                           }

                           if (var34.N > -1 && var34.N < 14) {
                              d.b[var34.N][var34.e[4]] = true;
                           }
                        }
                     } else {
                        var34.e[1] = d.b(var34.L, var34.e[1]);
                        var34.e[4] = d.a(var34.N, var34.e[4]);
                        if (var34.L > -1) {
                           d.a[var34.L][var34.e[1]] = true;
                        }

                        if (var34.N > -1 && var34.N < 14) {
                           d.b[var34.N][var34.e[4]] = true;
                        }

                        byte var43 = 0;
                        byte var47 = 5;
                        if (d.g == 0) {
                           var43 += 5;
                           var47 += 5;
                        }

                        for (int var48 = var43; var48 < var47; var48++) {
                           int var53 = d.d[var48][0];
                           int var56 = d.d[var48][1];
                           var53 = d.b(var34.L, var53);
                           var56 = d.b(var34.L, var56);
                           if (d.a[var34.L][var53]) {
                              d.a[var34.L][var56] = true;
                           }
                        }

                        if (d.c(5)) {
                           if (d.g == 0) {
                              int var49 = d.b(2, 26);
                              d.a[2][var49] = true;
                           } else {
                              int var50 = d.b(2, 25);
                              d.a[2][var50] = true;
                           }
                        }
                     }
                  }

                  d.r();
                  break;
               case 4:
                  aa(bF);
                  m();
                  break;
               case 5:
                  d.d();
                  d();
                  a("/6");
                  d.a(h - 5);
                  break;
               case 26:
                  d();
                  a("/CHARACTERS");
                  d.b(h - 26);
               case 33:
               case 75:
               case 105:
                  break;
               case 47:
                  d();
                  a("/7");
                  d.a(h - 47);
                  break;
               case 68:
                  d.a(h - 68, false, false);
                  break;
               case 97:
                  d();
                  a("/TILESETS");
                  int var32 = 0;
                  if (ck == 5 || ck == 9) {
                     var32 = cm;
                  } else if (ck == 3 && cj == 16) {
                     var32 = 1;
                  }

                  c = a(S[ck], 1 << var32, true, false);
                  c.c(var32);
                  break;
               case 98:
                  d();
                  a(c[ck]);
                  g.a(cw, cx - 30, 12, 12);
                  g.a(0, a(0), a(1), a(2), c, true, 16, 0, 0);
                  d();
                  a(d[ck]);
                  b(a(1));
                  d();
                  aj();
                  int[] var31;
                  (var31 = new int[5])[0] = 13;
                  var31[1] = -199;
                  var31[2] = 802;
                  var31[3] = 274;
                  d var42;
                  (var42 = d.a(var31)).P = 0;
                  d(var42);
                  var31[0] = 10;
                  var31[1] = -100;
                  var31[2] = 0;
                  var31[3] = 0;
                  var31[4] = 0;
                  d.a(var31);
                  break;
               case 99:
                  d();
                  a("/DIA");
                  String var30 = "/" + c(bs);
                  int[] var41 = new int[as];

                  for (int var45 = 0; var45 < as; var45++) {
                     if ((F[var45] != 16 || bB == 10 || bB == 5) && (F[var45] != 13 || bB == 9 || bB == 4) && (F[var45] != 17 || !x) && (F[var45] != 20 || x)) {
                        a[var45].a(F[var45]);
                        a[var45].b(0);
                        var41[var45] = aU / 512;
                     }
                  }

                  for (int var46 = 0; var46 < as; var46++) {
                     if (!k(var41[var46])) {
                        b(var30, var41[var46]);
                     }
                  }
                  break;
               case 100:
                  S = false;
                  int[] var29;
                  (var29 = new int[10])[0] = 18;
                  var29[1] = -100;
                  var29[4] = 0;
                  var29[5] = -1;
                  var29[6] = 0;
                  var29[7] = 0;
                  e = d.a(2, var29);
                  al = false;
                  aK = false;
                  d.i();
                  aL = false;
                  aM = true;
                  break;
               case 101:
                  bz = a(0, 20);
                  M = new int[10];
                  aq();
                  ae = false;
                  if (d.g == 0) {
                     a[10].a(57, -1);
                  } else if (d.g == 1) {
                     a[10].a(53, -1);
                  }
                  break;
               case 102:
                  if (aG) {
                     E();
                  } else {
                     int var12 = d.e;
                     d.R = d.e << 8;
                     int var13 = d.f;
                     d.Q = d.f << 8;
                  }
                  break;
               case 103:
                  d.a(0, d);
                  aG = 0;
                  bL = 0;
                  d.t = 0;
                  ar = 0;
                  Z = false;
                  aE = false;
                  aF = false;
                  ad = false;
                  av();
                  S();
                  break;
               case 104:
                  d.h = false;
                  bN = -1;
                  ch = 0;
                  h = null;
                  break;
               case 106:
                  o();
                  az();
                  af();
                  c.j();
                  bt = 4;
                  X = false;
                  n(0);
                  break;
               default:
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
            }
         } else if (f == 4) {
            switch (h) {
               case 0:
                  P = d.e[1];
                  Q = d.e[4];
                  d = null;
                  M = null;
                  f = null;
                  d.a = (Image[][])null;
                  d.b = (Image[][])null;
                  X = 0;
                  aF = -1;
                  ap = 0;
                  break;
               case 1:
                  d.h();
                  au();
                  d.b();
                  break;
               case 2:
                  for (int var37 = 0; var37 < T[ck]; var37++) {
                     g.d(var37);
                  }

                  c = null;
                  break;
               case 3:
                  for (int var35 = 0; var35 < a.length; var35++) {
                     a[var35] = null;
                  }

                  a = null;
                  F = null;

                  for (int var36 = 4; var36 < 40; var36++) {
                     if (k(var36)) {
                        aa(var36);
                     }
                  }

                  f = 3;
                  h = -1;
                  n(1);
            }
         }
      } catch (Exception var14) {
         g = g + " " + var14;
         var14.printStackTrace();
      }

      if (!f) {
         h++;
         if (h >= i) {
            cy = -1;
            f = true;
            System.gc();
            an = true;
         }
      }
   }

   public static h a(int var0, int var1, boolean var2, boolean var3) {
      return a(var0, var1, 0, 0, var2, var3, false);
   }

   private static h a(int var0, int var1, int var2, int var3, boolean var4, boolean var5, boolean var6) {
      h var7;
      (var7 = new h()).a(a(var0), 0);
      if (var7.y == null) {
         return null;
      }

      if (var6) {
         var7.b(true);
      }

      for (int var8 = 0; var1 >> var8 != 0; var8++) {
         if ((var1 >> var8 & 1) != 0) {
            if (var2 != 0) {
               if (var2 == 1) {
                  var7.a(var8, var3);
               } else if (var2 == 2) {
                  var7.d(var8);
               }
            }

            if (var4) {
               var7.a(var8, 0, -1, -1);
            }
         }
      }

      if (var4 && var5) {
         var7.a(true);
      }

      return var7;
   }

   private static void j() {
      try {
         a.a("/4");
      } catch (Exception var1) {
         g = g + " " + var1;
      }
   }

   private static int g() {
      return 4 + (cj - 11);
   }

   private static void k() {
      cn = -2;
      d();
      a(b[cj]);
      b = a(0);
      c(b);
      if (ck == -1) {
         cv = -1;
      }

      d.q();
      d();
      a(d[ck]);
      a = a(0);
      aC = true;
      e(a);
      aC = false;
      a = null;
      d();
      a(b[cj]);
      d(b);
      b = null;
   }

   private static void l() {
      a(d[ck]);
      aC = true;
      a = a(0);
      f(a);
      aC = false;
      a = null;
   }

   private static void m() {
      bF = g();
      b("/" + c(bs), bF);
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
      if (d.a != null) {
         switch (cm) {
            case 4:
               if (d.a[6] != null) {
                  b(6, 19, 8550973);
                  return;
               }
               break;
            default:
               if (d.a[6] != null) {
                  b(6, 19, 16574016);
               }
         }
      }
   }

   private static void a(int var0, int var1, boolean var2) {
      j = var1;
      k = var0;
      h = var2;
   }

   private static void p() {
      if (a != null && a[3] != null) {
         a[3].c(0);
         if (j != -1) {
            switch (j) {
               case -6:
                  h var70 = a[9];
                  int var10 = cx - 1 - 0;
                  Graphics var7 = b;
                  var70.a(var7, 43, 1, var10, 0, 0, 0);
               case -5:
                  break;
               case -4:
                  h var69 = a[9];
                  int var16 = cx - 1 - 0;
                  Graphics var13 = b;
                  var69.a(var13, 44, 1, var16, 0, 0, 0);
                  break;
               case -3:
                  h var68 = a[9];
                  int var22 = cx - 1 - 0;
                  Graphics var19 = b;
                  var68.a(var19, 42, 1, var22, 0, 0, 0);
                  break;
               case -2:
                  h var10000 = a[9];
                  int var4 = cx - 1;
                  Graphics var1 = b;
                  var10000.a(var1, 45, 1, var4, 0, 0, 0);
                  break;
               default:
                  int var48 = j;
                  a(3, 4, d(j).toUpperCase(), 4, 205, 36);
                  int var49 = j;
                  a(3, 4, d(j).toUpperCase(), 2, 205, 36);
                  int var50 = j;
                  a(3, 4, d(j).toUpperCase(), 3, 206, 36);
                  int var51 = j;
                  a(3, 4, d(j).toUpperCase(), 3, 204, 36);
                  int var52 = j;
                  a(3, 0, d(j).toUpperCase(), 3, 205, 36);
            }
         }

         if (k != -1) {
            switch (k) {
               case -6:
                  h var74 = a[9];
                  int var75 = cw - 1;
                  int var46 = cx - 1;
                  int var45 = var75;
                  Graphics var43 = b;
                  var74.a(var43, 43, var45, var46, 1, 0, 0);
                  return;
               case -5:
               default:
                  int var53 = k;
                  a(3, 4, d(k).toUpperCase(), 174, 205, 40);
                  int var54 = k;
                  a(3, 4, d(k).toUpperCase(), 172, 205, 40);
                  int var55 = k;
                  a(3, 4, d(k).toUpperCase(), 173, 206, 40);
                  int var56 = k;
                  a(3, 4, d(k).toUpperCase(), 173, 204, 40);
                  int var57 = k;
                  a(3, 0, d(k).toUpperCase(), 173, 205, 40);
                  break;
               case -4:
                  h var73 = a[9];
                  int var10002 = cw - 0 - 1 - 0;
                  int var34 = cx - 1 - 0;
                  int var33 = var10002;
                  Graphics var31 = b;
                  var73.a(var31, 44, var33, var34, 1, 0, 0);
                  return;
               case -3:
                  h var72 = a[9];
                  int var40 = cx - 1 - 0;
                  Graphics var37 = b;
                  var72.a(var37, 42, 1, var40, 0, 0, 0);
                  return;
               case -2:
                  h var71 = a[9];
                  Graphics var25 = b;
                  var71.a(var25, 45, 176, 208, 1, 0, 0);
                  return;
            }
         }
      }
   }

   private static void a(int var0, int[] var1, int var2) {
      e = var1;
      q = var1.length;
      l = 1;

      for (int var3 = 0; var3 < q; var3++) {
         f[var3] = var1[var3];
         g[var3] = -1;
      }

      a(var0, var2);
   }

   private static void a(int var0, int[] var1, int var2, int var3) {
      e = var1;
      q = var1.length;
      l = var3;

      for (int var4 = 0; var4 < q; var4++) {
         f[var4] = var1[var4];
         g[var4] = -1;
      }

      a(var0, var2);
   }

   private static void a(int var0, int var1) {
      p = 0;
      r = var1;
      n = var0 < 0 ? 0 : d[var0];
      o = n;
      a[0].a(7 + a[b], 1);
      if (j) {
         a[11].a(2, -1);
      }

      u = a[2].g;
      if (n > q) {
         n = 0;
      }

      if (n > r - 1) {
         p = n - (r - 1);
      }
   }

   private static void a(int var0, boolean var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < q; var3++) {
         if (f[var3] == var0) {
            f[var3] = f[var3] | -2147483648;
            if (var1) {
               var2 = true;
            }
         }

         if (var2) {
            f[var3] = f[var3 + 1];
            g[var3] = g[var3 + 1];
         }
      }

      if (var2) {
         q--;
         if (n > q) {
            n = 0;
         }

         if (n > r - 1) {
            p = n - (r - 1);
         }
      }
   }

   private static void b(int var0, boolean var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < q; var3++) {
         if (f[var3] == var0) {
            f[var3] = f[var3] | 536870912;
            if (var1) {
               var2 = true;
            }
         }

         if (var2) {
            f[var3] = f[var3 + 1];
            g[var3] = g[var3 + 1];
         }
      }

      if (var2) {
         q--;
         if (n > q) {
            n = 0;
         }

         if (n > r - 1) {
            p = n - (r - 1);
         }
      }
   }

   private static void b(int var0, int var1) {
      for (int var2 = 0; var2 < q; var2++) {
         if (f[var2] == var0) {
            f[var2] = var1;
            return;
         }
      }
   }

   private static void q() {
      if (j) {
         a[11].b(cz);
      }

      if (bC == 0) {
         int var0;
         if ((var0 = p()) == 5 || var0 == 11 || var0 == 18) {
            v = true;
            b(9);
         } else if (var0 == 19 && b != 6) {
            b(8);
         }

         if (l == 1 ? var0 == 1 || var0 == 8 : var0 == 3 || var0 == 10) {
            o = n;

            do {
               n--;
               if (n < p) {
                  p--;
               }

               if (n < 0) {
                  n = q - 1;
                  p = 0 > q - r ? 0 : q - r;
               }
            } while ((f[n] & -2147483648) == Integer.MIN_VALUE);

            if (o != n) {
               b(8);
               if (j) {
                  a[11].a(1, 1);
               }
            }

            ax = true;
         }

         if (l == 1 ? var0 == 2 || var0 == 14 : var0 == 4 || var0 == 12) {
            o = n;

            do {
               n++;
               if (n > p + r - 1) {
                  p++;
               }

               if (n == q) {
                  n = 0;
                  p = 0;
               }
            } while ((f[n] & -2147483648) == Integer.MIN_VALUE);

            if (o != n) {
               b(8);
               if (j) {
                  a[11].a(1, 1);
               }
            }

            ax = true;
         }
      }
   }

   private static boolean a(boolean var0) {
      if (s != 0 && bC == 0) {
         bC = -1;
         a[0].a(9 + a[b], 1);
         if (s == 3) {
            a[0].a(15, 1);
         }
      }

      if (bC > 0) {
         a = a + cz;
         ax = true;
         a[0].b(cz);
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
         a = a - cz;
         ax = true;
         a[0].b(cz);
         if (a[0].a() || n) {
            a = 0L;
            bC = 0;
            n = false;
            if (var0) {
               if (s == 4) {
                  a(g);
                  a[0].a(7 + a[b], 1);
               } else if (s == 1) {
                  a(4);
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

   private static void c(int var0, int var1) {
      g var10000 = a[0];
      int var4 = var1;
      int var3 = var0;
      g var2 = var10000;
      var10000.a = var3;
      var2.b = var4;
      a[0].b();
   }

   private static int h() {
      g var5;
      int var0 = (var5 = a[0]).d;
      g var6;
      int var1 = (var6 = a[0]).e;
      g var4;
      int var3 = (var4 = a[0]).a.c(var0, var1) - 17;
      return b[var3][0] + (b[var3][2] >> 1);
   }

   private static int i() {
      g var5;
      int var0 = (var5 = a[0]).d;
      g var6;
      int var1 = (var6 = a[0]).e;
      g var4;
      int var3 = (var4 = a[0]).a.c(var0, var1) - 17;
      return b[var3][0] + b[var3][2] + (b[var3][1] >> 1);
   }

   private static int j() {
      g var5;
      int var0 = (var5 = a[0]).d;
      g var6;
      int var1 = (var6 = a[0]).e;
      g var4;
      int var3 = (var4 = a[0]).a.c(var0, var1) - 17;
      return b[var3][0] + b[var3][2];
   }

   private static int k() {
      g var5;
      int var0 = (var5 = a[0]).d;
      g var6;
      int var1 = (var6 = a[0]).e;
      g var4;
      int var3 = (var4 = a[0]).a.c(var0, var1) - 17;
      return b[var3][1];
   }

   private static void d(int var0, int var1) {
      b(88, var0, 3, var1, 0, 20);
   }

   private static void a(int var0, int var1, int var2) {
      b(88, var0, 3, var1, 0, var2);
   }

   private static void b(int var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var7 = false;
      if (j && (var3 & 1) == 1) {
         g var128;
         v = (var128 = a[11]).d;
         g var129;
         w = (var129 = a[11]).e;
         g var118;
         x = (var118 = a[11]).a.c(v, w);
         g var119;
         y = (var119 = a[11]).a.c(3, w);
         g var120;
         z = (var120 = a[11]).a.c(0, 0);
      }

      if ((var3 & 2) != 0) {
         var7 = true;
      }

      int var8 = var0;
      int var9 = var1;
      if ((var2 & 2) == 2) {
         var9 = var1 - ((q < r ? q : r) - 1) * (var5 >> 1);
      }

      int var10 = var9;

      for (int var11 = 0; var11 < (q < r ? q : r); var11++) {
         int var12 = (p + var11) % q;
         int var13 = (p + var11) % 5;
         if (j && (var3 & 1) == 1) {
            g var121;
            (var121 = a[11]).a.c(var13);
         }

         if ((var3 & 8) == 8) {
            var8 = var0;
         }

         if (var12 >= 0) {
            String var10000;
            if (e != null) {
               var10000 = d(f[var12] & 268435455);
            } else {
               StringBuffer var135 = new StringBuffer();
               int var112 = m;
               var10000 = var135.append(d(m)).append(" ").append(var12 + 1).toString();
            }

            String var14 = var10000;
            if (e != null && e == m) {
               int var15;
               if ((var15 = var14.indexOf("%i")) < 0) {
                  var14 = var14 + " " + (var12 + 1);
               } else {
                  var14 = var14.substring(0, var15) + (var12 + 1) + var14.substring(var15 + 2, var14.length());
               }
            }

            if ((f[var12] & 268435455) == 86 && b == 6) {
               var14 = "Conversations";
            }

            if ((var3 & 128) == 128) {
               var14 = a(var14);
            }

            if ((var3 & 64) != 64 && (f[var12] & 1073741824) != 1073741824) {
               var14 = var14.toUpperCase();
            }

            h var136 = a[2];
            String var104 = var14;
            var136.a(var104, null);
            int var134 = h.e;
            if ((f[var12] & -2147483648) == Integer.MIN_VALUE) {
               if ((var3 & 2) == 2) {
                  a[2].c(var7 ? 0 : 2);
               } else if ((var4 & 983040) != 0) {
                  a[2].c((var4 & 983040) / 65536 - 1);
               } else {
                  a[2].c(2);
               }
            } else if (var11 + p == n) {
               if ((f[var12] & 1073741824) == 1073741824) {
                  a[2].c(3);
               } else if ((var3 & 2) == 2) {
                  a[2].c(var7 ? 0 : 2);
               } else if ((f[var12] & 536870912) == 536870912) {
                  if ((var4 & 61440) != 0) {
                     a[2].c((var4 & 61440) / 4096 - 1);
                  } else {
                     a[2].c(2);
                  }
               } else if ((var4 & 251658240) != 0) {
                  a[2].c((var4 & 251658240) / 16777216 - 1);
               } else {
                  a[2].c(0);
               }
            } else if ((f[var12] & 1073741824) == 1073741824) {
               a[2].c(3);
            } else if ((var3 & 2) == 2) {
               a[2].c(var7 ? 0 : 4);
            } else if ((f[var12] & 536870912) == 536870912) {
               if ((var4 & 61440) != 0) {
                  a[2].c((var4 & 61440) / 4096 - 1);
               } else {
                  a[2].c(2);
               }
            } else if ((var4 & 15728640) != 0) {
               a[2].c((var4 & 15728640) / 1048576 - 1);
            } else {
               a[2].c(1);
            }

            if ((var2 & 16) == 16) {
               var9 += u >> 1;
            }

            if ((f[var12] & -2147483648) == Integer.MIN_VALUE) {
               if (j) {
                  if ((var3 & 1) == 1) {
                     int var35 = var9;
                     int var34 = var8;
                     int var33 = z;
                     Graphics var32 = b;
                     g var122;
                     (var122 = a[11]).a.a(var32, var33, var34, var35, 0, 0, 0);
                  }
               } else if ((var3 & 1) == 1) {
                  b.setColor(13553358);
                  b.fillRect(var8 - A / 2, var9 - B / 2, A, B);
               }

               if ((var3 & 8) == 8) {
                  if ((var2 & 1) == 1) {
                     h var137 = a[9];
                     int var10002 = var8 - (var134 >> 1) - 10;
                     int var41 = var9;
                     int var40 = var10002;
                     Graphics var38 = b;
                     var137.a(var38, 11, var40, var41, 0, 0, 0);
                  } else if ((var2 & 4) == 4) {
                     var8 += 5;
                     h var138 = a[9];
                     int var47 = var9;
                     int var46 = var8;
                     Graphics var44 = b;
                     var138.a(var44, 11, var46, var47, 0, 0, 0);
                     var8 += 10;
                  }
               }
            } else if (var11 + p == n) {
               if (j) {
                  if ((var3 & 1) == 1) {
                     int var53 = var9;
                     int var52 = var8;
                     int var51 = x;
                     Graphics var50 = b;
                     g var123;
                     (var123 = a[11]).a.a(var50, var51, var52, var53, 0, 0, 0);
                     int var146 = 3 + var13;
                     int var59 = var9;
                     int var58 = var8;
                     int var57 = var146;
                     Graphics var56 = b;
                     g var124;
                     (var124 = a[11]).a.a(var56, var57, var58, var59, 0, 0, 0);
                  }
               } else if ((var3 & 1) == 1) {
                  b.setColor(16751001);
                  b.fillRect(var8 - A / 2, var9 - B / 2, A, B);
               }

               if ((var3 & 4) == 4) {
                  h var139 = a[9];
                  int var147 = 129 + (I << 1);
                  int var65 = var9;
                  int var64 = var8;
                  int var63 = var147;
                  Graphics var62 = b;
                  var139.a(var62, var63, var64, var65, 0, 0, 0);
               }

               if ((var3 & 16) == 16) {
                  h var140 = a[9];
                  int var148 = q > 1 ? 129 + (I << 1) : 127;
                  int var10003 = cw >> 1;
                  int var71 = var9;
                  int var70 = var10003;
                  int var69 = var148;
                  Graphics var68 = b;
                  var140.a(var68, var69, var70, var71, 0, 0, 0);
               }

               if ((var3 & 8) == 8) {
                  if ((var2 & 1) == 1) {
                     h var141 = a[9];
                     int var149 = (f[var12] & 536870912) == 536870912 ? 11 : 10;
                     int var154 = var8 - (var134 >> 1) - 10;
                     int var77 = var9;
                     int var76 = var154;
                     int var75 = var149;
                     Graphics var74 = b;
                     var141.a(var74, var75, var76, var77, 0, 0, 0);
                  } else if ((var2 & 4) == 4) {
                     var8 += 5;
                     h var142 = a[9];
                     int var150 = (f[var12] & 536870912) == 536870912 ? 11 : 10;
                     int var83 = var9;
                     int var82 = var8;
                     int var81 = var150;
                     Graphics var80 = b;
                     var142.a(var80, var81, var82, var83, 0, 0, 0);
                     var8 += 10;
                  }
               }
            } else {
               if (j) {
                  if ((var3 & 1) == 1) {
                     int var151 = var11 + p == o ? y : z;
                     int var89 = var9;
                     int var88 = var8;
                     int var87 = var151;
                     Graphics var86 = b;
                     g var125;
                     (var125 = a[11]).a.a(var86, var87, var88, var89, 0, 0, 0);
                  }
               } else if ((var3 & 1) == 1) {
                  b.setColor(13553358);
                  b.fillRect(var8 - A / 2, var9 - B / 2, A, B);
               }

               if ((var3 & 8) == 8) {
                  if ((var2 & 1) == 1) {
                     h var143 = a[9];
                     int var152 = (f[var12] & 536870912) == 536870912 ? 11 : 10;
                     int var155 = var8 - (var134 >> 1) - 10;
                     int var95 = var9;
                     int var94 = var155;
                     int var93 = var152;
                     Graphics var92 = b;
                     var143.a(var92, var93, var94, var95, 0, 0, 0);
                  } else if ((var2 & 4) == 4) {
                     var8 += 5;
                     h var144 = a[9];
                     int var153 = (f[var12] & 536870912) == 536870912 ? 11 : 10;
                     int var101 = var9;
                     int var100 = var8;
                     int var99 = var153;
                     Graphics var98 = b;
                     var144.a(var98, var99, var100, var101, 0, 0, 0);
                     var8 += 10;
                  }
               }
            }

            if ((f[var12] & 1073741824) == 1073741824 && (f[var12] & 268435455) != 67) {
               ay = b.a(b, a[2], 173, var9 - 8, 24);
            }

            if ((var2 & 16) == 16) {
               var9 -= u >> 1;
            }

            h var145 = a[2];
            int var156 = var8 + (var7 ? 1 : 0);
            int var10004 = var9 + (var7 ? 1 : 0);
            int var110 = var2;
            int var109 = var10004;
            int var108 = var156;
            String var107 = var14;
            Graphics var106 = b;
            var145.a(var106, var107, var108, var109, var110, true);
         }

         if (var7) {
            var7 = false;
            var11--;
         } else {
            if ((var3 & 2) == 2) {
               var7 = true;
            }

            var9 += var5;
         }
      }

      var9 -= var5;
      b(b, 0, 0, 176, 208);
      if ((var3 & 32) != 32) {
         if (q > r && s == 0 && bC == 0 && !a) {
            if (p > 0) {
               int var22 = var10 - 10 - 2;
               int var21 = var8;
               Graphics var18 = b;
               g var126;
               (var126 = a[14]).a.a(var18, 39, 0, var21, var22, 0, 0, 0);
            }

            if (q - p > r) {
               int var29 = var9 + 10;
               int var28 = var8;
               Graphics var25 = b;
               g var127;
               (var127 = a[14]).a.a(var25, 38, 0, var28, var29, 0, 0, 0);
            }
         }
      }
   }

   private static void f(int var0) {
      C = 0;
      D = var0;
      a = d(var0);
      i = a(a[3], a, 86);
      h var10000 = a[3];
      String var2 = i;
      var10000.a(var2, null);
      F = h.f;
      ax = true;
   }

   private static void b(String var0) {
      C = 0;
      D = -1;
      a = var0;
      i = a(a[3], a, 86);
      h var10000 = a[3];
      String var2 = i;
      var10000.a(var2, null);
      F = h.f;
      ax = true;
   }

   private static void r() {
      if (bC == 0) {
         int var0 = p();
         if (C == 1 && (var0 == 2 || var0 == 14 || var0 == 1 || var0 == 8)) {
            E = (E + 1) % 2;
            ax = true;
         }

         if (var0 == 18 || var0 == 5 || var0 == 11) {
            s = 3;
            l = true;
         }

         if (C == 1 && o && var0 == 19) {
            l = true;
            s = 3;
            E = 2;
         }
      }

      a(true);
   }

   private static void s() {
      a[0].b();
      g var39;
      int var0 = (var39 = a[0]).e;
      int var1 = a[0].b() - 1;
      g var35;
      g var38;
      int var2 = (var35 = a[0]).a.c((var38 = a[0]).d, var0);
      g var36;
      int var3 = (var36 = a[0]).a.d(var2);
      g var37;
      int var4 = (var37 = a[0]).a.f(var2);
      if (bC < 0) {
         var0 = var1 - var0;
      }

      if (var1 == 0) {
         var0 = 1;
         var1 = 1;
      }

      int var5 = var3 * var0 / var1;
      int var6;
      int var10000 = (var6 = cx >> 1) + var4 + (var3 - var5 >> 1);
      int var30 = var5;
      int var29 = cw;
      int var28 = var10000;
      b(b, 0, var28, var29, var30);
      int var7 = 0;
      int var8 = F + 32;
      if (C == 0) {
         a[3].c(0);
         a[3].a(b, i, cw >> 1, 131, 3);
         int var34 = cx;
         int var33 = cw;
         b(b, 0, 0, var33, var34);
      } else {
         if (C == 1) {
            var8 += 72;
            var7 = 131 - (var8 >> 1) + (F >> 1);
            a[3].c(0);
            a[3].a(b, i, cw >> 1, var7 + 16, 3);
            var7 += (F >> 1) + 16 + 20;
            h var44 = a[2];
            String var11 = d(6);
            var44.a(var11, null);
            a[2].c(E == 1 ? 1 : 0);
            h var45 = a[2];
            Graphics var10001 = b;
            String var10002 = d(6);
            int var10003 = cw >> 1;
            int var16 = var7;
            int var15 = var10003;
            String var14 = var10002;
            Graphics var13 = var10001;
            var45.a(var13, var14, var15, var16, 3, true);
            var7 += 20;
            a[2].c(E == 0 ? 1 : 0);
            h var46 = a[2];
            var10001 = b;
            var10002 = d(7);
            var10003 = cw >> 1;
            int var22 = var7;
            int var21 = var10003;
            String var20 = var10002;
            Graphics var19 = var10001;
            var46.a(var19, var20, var21, var22, 3, true);
         }
      }
   }

   private static void t() {
      int var0 = j;
      int var1 = k;
      boolean var2 = h;
      if (C == 1) {
         if (o) {
            a(-4, -3, true);
         } else {
            a(-1, -3, true);
         }
      } else {
         a(-1, -3, true);
      }

      p();
      a(var1, var0, var2);
   }

   private static boolean a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var5 >= var1 && var3 >= var5 && var4 >= var0 && var2 >= var4;
   }

   private static String a(int var0) {
      return d(var0);
   }

   private static String b(int var0) {
      return d(var0);
   }

   private static void b(int var0, int var1, int var2) {
      new StringBuffer().append("Attempting module access on an invalid sprite index: ").append(var0);
      d.a[var0].h[var1] = var2;
   }

   private static int c(int var0) {
      int var1 = (var0 >> 16 & 0xFF) << 8;
      int var2 = (var0 >> 8 & 0xFF) << 8;
      int var3 = (var0 >> 0 & 0xFF) << 8;
      int var6;
      int var7;
      if (var1 > var2) {
         int var24 = var3;
         var6 = Math.max(var1, var24);
         int var28 = var3;
         var7 = Math.min(var2, var28);
      } else {
         int var26 = var3;
         var6 = Math.max(var2, var26);
         int var30 = var3;
         var7 = Math.min(var1, var30);
      }

      int var8 = var6 - var7;
      int var5;
      if (var6 == 0) {
         var5 = 0;
      } else {
         var5 = b(var8, var6);
      }

      int var4;
      if (var5 == 0) {
         var4 = 0;
      } else {
         if (var1 == var6) {
            int var16 = var3;
            var4 = b(c(l.cT, var2 - var16), var8);
         } else if (var2 == var6) {
            int var18 = var1;
            var4 = l.cU + b(c(l.cT, var3 - var18), var8);
         } else {
            int var20 = var2;
            var4 = l.cV + b(c(l.cT, var1 - var20), var8);
         }

         if (var4 < 0) {
            int var14 = l.cX;
            var4 += var14;
         } else if (var4 > l.cX) {
            int var22 = l.cX;
            var4 -= var22;
         }
      }

      var4 = a(var4);
      var5 = a(c(var5, l.cW));
      var6 = a(var6);
      if (var4 == 360) {
         var4 = 0;
      }

      return (var4 & 511) << 16 | (var5 & 0xFF) << 8 | (var6 & 0xFF) << 0;
   }

   private static int d(int var0) {
      if ((var0 >> 8 & 0xFF) == 0) {
         int var26;
         int var27 = var26 = var0 >> 0 & 0xFF;
         int var28 = var26;
         return (var26 & 0xFF) << 16 | (var27 & 0xFF) << 8 | (var28 & 0xFF) << 0;
      }

      int var3 = 0;
      int var2 = 0;
      int var1 = 0;
      int var4 = (var0 >> 16 & 511) << 8;
      int var5 = b((var0 >> 8 & 0xFF) << 8, l.cW);
      int var6 = b((var0 >> 0 & 0xFF) << 8, l.cW);
      if (var4 == 360) {
         var4 = 0;
      }

      int var29;
      int var11 = (var29 = b(var4, l.cT)) >> 8;
      int var7 = var29 - (var11 << 8);
      int var19 = var5;
      int var18 = cK;
      int var8 = c(var6, cK - var19);
      int var10001 = cK;
      int var21 = c(var5, var7);
      int var9 = c(var6, var10001 - var21);
      var10001 = cK;
      int var23 = var7;
      int var22 = cK;
      int var25 = c(var5, cK - var23);
      int var10 = c(var6, var10001 - var25);
      switch (var11) {
         case 0:
            var1 = a(c(var6, l.cW));
            var2 = a(c(var10, l.cW));
            var3 = a(c(var8, l.cW));
            break;
         case 1:
            var1 = a(c(var9, l.cW));
            var2 = a(c(var6, l.cW));
            var3 = a(c(var8, l.cW));
            break;
         case 2:
            var1 = a(c(var8, l.cW));
            var2 = a(c(var6, l.cW));
            var3 = a(c(var10, l.cW));
            break;
         case 3:
            var1 = a(c(var8, l.cW));
            var2 = a(c(var9, l.cW));
            var3 = a(c(var6, l.cW));
            break;
         case 4:
            var1 = a(c(var10, l.cW));
            var2 = a(c(var8, l.cW));
            var3 = a(c(var6, l.cW));
            break;
         case 5:
            var1 = a(c(var6, l.cW));
            var2 = a(c(var8, l.cW));
            var3 = a(c(var9, l.cW));
      }

      return (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | (var3 & 0xFF) << 0;
   }

   private static int a(int var0, int var1, int var2, int var3) {
      int var4;
      int var5 = (var4 = c(var0)) >> 16 & 511;
      int var6 = var4 >> 8 & 0xFF;
      int var7 = var4 >> 0 & 0xFF;
      int var8;
      int var9 = (var8 = c(var1)) >> 16 & 511;
      int var10 = var8 >> 8 & 0xFF;
      int var11 = var8 >> 0 & 0xFF;
      if ((var3 & 1) == 1) {
         if (var5 > var9 && var5 - var9 > 180) {
            var5 -= 360;
         } else if (var5 < var9 && var9 - var5 > 180) {
            var9 -= 360;
         }
      } else if ((var3 & 2) == 2) {
         if (var5 < var9) {
            var9 -= 360;
         }
      } else if ((var3 & 4) == 4 && var5 > var9) {
         var5 -= 360;
      }

      int var15 = var9 - var5;
      int var12 = var5 + a(c(var15 << 8, var2));
      int var19;
      int var13 = var6 + a(c((var19 = var10 - var6) << 8, var2));
      int var20;
      int var14 = var7 + a(c((var20 = var11 - var7) << 8, var2));
      if (var12 < 0) {
         var12 += 360;
      }

      return d((var12 & 511) << 16 | (var13 & 0xFF) << 8 | (var14 & 0xFF) << 0);
   }

   private static String a(String var0) {
      if ((var0 = b(var0)) != null && !var0.equals("")) {
         int var1 = var0.indexOf("\\{");
         int var2 = 0;
         int var3 = 0;

         while (var1 != -1) {
            var2 = var0.indexOf(124, var1 + 2);
            var3 = var0.indexOf(125, var2 + 1);
            if (d.g == 0) {
               var0 = var0.substring(0, var1) + var0.substring(var1 + 2, var2) + var0.substring(var3 + 1);
            } else {
               var0 = var0.substring(0, var1) + var0.substring(var2 + 1, var3) + var0.substring(var3 + 1);
            }

            var1 = var0.indexOf("\\{");
         }

         if ((var1 = var0.indexOf("%")) == -1) {
            return var0;
         }

         for (; var1 != -1; var1 = var0.indexOf("%", var1 + 1)) {
            if (var0.charAt(var1 + 1) == 'l') {
               if (d.g == 0) {
                  var0 = var0.substring(0, var1) + d + var0.substring(var1 + 2);
               } else {
                  var0 = var0.substring(0, var1) + d(560) + var0.substring(var1 + 2);
               }
            } else if (var0.charAt(var1 + 1) == 'b') {
               if (d.g == 0) {
                  var0 = var0.substring(0, var1) + d(559) + var0.substring(var1 + 2);
               } else {
                  var0 = var0.substring(0, var1) + d + var0.substring(var1 + 2);
               }
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static String b(String var0) {
      if (var0 != null && !var0.equals("")) {
         int var1;
         if ((var1 = var0.indexOf("\\%")) == -1) {
            return var0;
         }

         for (int var2 = -1; var1 != -1; var1 = (var0 = var0.substring(0, var1) + var2 + var0.substring(var1 + 3)).indexOf("\\%")) {
            switch (var0.charAt(var1 + 2)) {
               case 'A':
               case 'a':
                  var2 = N[0];
                  break;
               case 'B':
               case 'b':
                  var2 = N[1];
                  break;
               case 'C':
               case 'c':
                  var2 = N[2];
                  break;
               case 'D':
               case 'd':
                  var2 = N[3];
                  break;
               case 'E':
               case 'e':
                  var2 = N[4];
                  break;
               case 'F':
               case 'f':
                  var2 = N[5];
                  break;
               case 'G':
               case 'g':
                  var2 = N[6];
               case 'H':
               case 'I':
               case 'J':
               case 'K':
               case 'L':
               case 'M':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'S':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               case 'Z':
               case '[':
               case '\\':
               case ']':
               case '^':
               case '_':
               case '`':
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static String a(h var0, String var1) {
      if (var1 != null && !var1.equals("")) {
         int var2 = var1.indexOf("\\[");
         int var3 = var0.a('�') << 8;
         if (var2 != -1 && var3 > 0) {
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;

            while (var2 != -1) {
               var4 = var1.indexOf(124, var2 + 2);
               var5 = var1.indexOf(124, var4 + 1);
               var6 = var1.indexOf(93, var5 + 1);
               Integer.parseInt(var1.substring(var2 + 2, var4));
               Integer.parseInt(var1.substring(var4 + 1, var5));
               Integer.parseInt(var1.substring(var5 + 1, var6));
               var2 = (var1 = var1.substring(0, var2) + var1.substring(var6 + 1)).indexOf("\\[");
            }

            return var1;
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   private static short[] a(h var0, String var1, int var2, int var3) {
      return var1 != null ? var0.a(a(var0, var1), var2, false) : var0.a("", var2, false);
   }

   private static String a(h var0, String var1, int var2) {
      if (var1 != null && !var1.equals("")) {
         int var3 = var1.indexOf("\\[");
         int var4 = var0.a('�') << 8;
         String var5 = "";
         short[] var6 = a(var0, var1, var2, 0);
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;
         short var16 = 0;
         boolean var17 = false;
         if (var3 != -1 && var4 > 0) {
            for (int var18 = 0; var18 < var6[0]; var18++) {
               for (short var24 = var6[3 * var18 + 1]; var3 != -1 && var3 < var24; var24 = var6[3 * var18 + 1]) {
                  var7 = var1.indexOf(124, var3 + 2);
                  var8 = var1.indexOf(124, var7 + 1);
                  var9 = var1.indexOf(93, var8 + 1);
                  Integer.parseInt(var1.substring(var3 + 2, var7));
                  Integer.parseInt(var1.substring(var7 + 1, var8));
                  Integer.parseInt(var1.substring(var8 + 1, var9));

                  for (int var19 = var18; var19 < var6[0]; var19++) {
                     var6[3 * var19 + 1] = (short)(var6[3 * var19 + 1] + var9 - var3 + 1);
                  }

                  var3 = var1.indexOf("\\[", var9 + 1);
               }
            }
         }

         for (int var25 = 0; var25 < var6[0]; var25++) {
            if (var16 != 0 && (var16 >= var1.length() || var1.charAt(var16) != '\n')) {
               var5 = var5 + "\n";
            }

            var5 = var5 + var1.substring(var16, var6[3 * var25 + 1]);
            var16 = var6[3 * var25 + 1];
         }

         return var5;
      } else {
         return var1;
      }
   }

   private static void a(h var0, Graphics var1, String var2, short[] var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
      if (var2 != null && !var2.equals("")) {
         int var12 = 1 + var6 * 3;
         int var13 = var2.indexOf("\\[");
         int var14 = var0.a('�') << 8;
         if (var13 != -1 && var14 > 0) {
            int var15 = 0;
            int var16 = 0;
            int var17 = 0;
            short var25 = 0;
            int var29 = -1;
            int var30 = -1;
            int var31 = -1;
            int var32 = -1;
            boolean var33 = var0.d;
            boolean var34 = false;
            short var35 = var3[0];
            if (var7 == -1) {
               var7 = var35;
            }

            if (var6 + var7 > var35) {
               var7 = var35 - var6;
            }

            if (var10) {
               var29 = a(b);
               var30 = b(b);
               var31 = c(b);
               var32 = d(b);
               int var51 = cx;
               int var50 = cw;
               b(b, 0, 0, var50, var51);
            }

            while (var13 != -1 && var13 < var3[var12] && var12 > 1) {
               var15 = var2.indexOf(124, var13 + 2);
               var16 = var2.indexOf(124, var15 + 1);
               var17 = var2.indexOf(93, var16 + 1);
               Integer.parseInt(var2.substring(var13 + 2, var15));
               Integer.parseInt(var2.substring(var15 + 1, var16));
               Integer.parseInt(var2.substring(var16 + 1, var17));

               for (int var38 = 0; var38 < 5; var38++) {
                  var2 = var2.substring(0, var13 + var38) + '�' + var2.substring(var17 + 1 + var38);
                  var17 = var13 - 1;
               }

               var13 = var2.indexOf("\\[");
            }

            while (var13 != -1) {
               var15 = var2.indexOf(124, var13 + 2);
               var16 = var2.indexOf(124, var15 + 1);
               var17 = var2.indexOf(93, var16 + 1);
               Integer.parseInt(var2.substring(var13 + 2, var15));
               Integer.parseInt(var2.substring(var15 + 1, var16));
               Integer.parseInt(var2.substring(var16 + 1, var17));
               int var63 = 0;

               for (int var39 = var12; var63 < var7; var39 += 3) {
                  if (var13 < var3[var39]) {
                     var25 = 0;
                     if (var6 + var63 > 0) {
                        var25 = var3[1 + (var6 + var63 - 1) * 3];
                     }

                     if ((var8 & 43) != 0 && (var8 & 32) == 0 && (var8 & 2) != 0) {
                     }
                     break;
                  }

                  var63++;
               }

               var34 = var33;

               for (int var64 = 0; var64 < var25; var64++) {
                  if (var2.charAt(var64) == '\\') {
                     if (var2.charAt(++var64) == '^') {
                        var34 = !var34;
                     }
                  }
               }

               boolean var42 = var34;
               var0.d = var42;
               String var46 = var2.substring(var25, var13);
               var0.a(var46, null);
               var13 = (var2 = var2.substring(0, var13) + var2.substring(var17 + 1)).indexOf("\\[");
            }

            if (var10) {
               int var55 = var32;
               int var54 = var31;
               int var53 = var30;
               int var52 = var29;
               b(b, var52, var53, var54, var55);
            }

            boolean var44 = var33;
            var0.d = var44;
            var0.a(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         } else {
            var0.a(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         }
      }
   }

   private static void a(h var0, String var1) {
      String var3 = a(var0, var1);
      var0.a(var3, null);
   }

   private static void a(h var0, Graphics var1, String var2, int var3, int var4, int var5) {
      if (var2 != null && !var2.equals("")) {
         int var6 = var2.indexOf("\\[");
         int var7 = var0.a('�') << 8;
         if (var6 != -1 && var7 > 0) {
            int var8 = 0;
            int var9 = 0;
            int var10 = 0;
            int var21 = 0;
            int var22 = 0;
            boolean var26 = var0.d;
            boolean var27 = var0.d;
            String var28 = null;
            a(var0, var2);
            if ((var21 = var2.indexOf(10)) == -1) {
               var21 = var2.length();
            }

            while (var21 != -1) {
               var6 = (var28 = var2.substring(var22, var21)).indexOf("\\[");
               boolean var33 = var27;
               var0.d = var33;

               for (int var29 = 0; var29 < var28.length(); var29++) {
                  if (var28.charAt(var29) == '\\') {
                     if (var28.charAt(++var29) == '^') {
                        var27 = !var27;
                     }
                  }
               }

               while (var6 != -1) {
                  var8 = var28.indexOf(124, var6 + 2);
                  var9 = var28.indexOf(124, var8 + 1);
                  var10 = var28.indexOf(93, var9 + 1);
                  Integer.parseInt(var28.substring(var6 + 2, var8));
                  Integer.parseInt(var28.substring(var8 + 1, var9));
                  Integer.parseInt(var28.substring(var9 + 1, var10));
                  String var37 = var28.substring(0, var6);
                  var0.a(var37, null);

                  for (int var57 = 0; var57 < 5; var57++) {
                     var28 = var28.substring(0, var6 + var57) + '�' + var28.substring(var10 + 1 + var57);
                     var10 = var6 - 1;
                  }

                  var6 = var28.indexOf("\\[");
               }

               var22 = var21 + 1;
               if ((var21 = var2.indexOf(10, var22)) == -1 && var22 - 1 != var2.length()) {
                  var21 = var2.length();
               }
            }

            boolean var35 = var26;
            var0.d = var35;
            String var10002 = a(var0, var2);
            int var49 = var5;
            int var48 = var4;
            int var47 = var3;
            String var46 = var10002;
            Graphics var45 = var1;
            var0.a(var45, var46, var47, var48, var49, true);
         } else {
            int var43 = var5;
            int var42 = var4;
            int var41 = var3;
            String var40 = var2;
            Graphics var39 = var1;
            var0.a(var39, var40, var41, var42, var43, true);
         }
      }
   }

   private static void u() {
      if (N == null) {
         N = new int[17];
      }

      for (int var0 = 0; var0 < 7; var0++) {
         N[var0] = 0;
      }
   }

   private static void a(int var0, int var1, int var2, boolean var3, boolean var4, int var5) {
      a(var0, var1, var2, var3, var4, var5, false);
   }

   public static void a(int var0, int var1, int var2, boolean var3, boolean var4, int var5, boolean var6) {
      String var7 = a(d(var0));
      String var8 = "";
      int var9 = 0;

      try {
         h var10000 = a[2];
         String var26 = var7;
         var10000.a(var26, null);
         int var10 = h.e + 24;
         int var11 = h.f + 24;
         if (var10 < 59) {
            var10 = 59;
            var8 = var7;
         } else if (var10 > 132) {
            var8 = a(a[2], var7, 132);
            var10000 = a[1];
            String var28 = var8;
            var10000.a(var28, null);
            var10 = h.e + 24;
            var11 = h.f + 24;
         }

         if (var1 - (var10 >> 1) < 0) {
            var9 = (var1 - (var10 >> 1)) * -1;
         }

         if (var1 + (var10 >> 1) > cw) {
            var9 = cw - (var1 + (var10 >> 1));
         }

         if (var2 - var11 < 10) {
            var2 = var11 + 10;
            var6 = false;
         }

         int var30 = 16777215;
         b.setColor(var30);
         d(var1 - (var10 >> 1) + var9, var2 - var11, var10, var11, 16, 16);
         b.setColor(0);
         c(var1 - (var10 >> 1) + var9, var2 - var11, var10, var11, 16, 16);
         int var12 = var1;
         if (var1 < 23) {
            var12 = 25;
         }

         if (var12 > 151) {
            var12 = 151;
         }

         if (var6) {
            var10000 = a[9];
            int var10002 = var4 ? 78 : 77;
            int var17 = var4 ? var2 - var11 : var2;
            int var16 = var12;
            int var15 = var10002;
            Graphics var14 = b;
            var10000.a(var14, var15, var16, var17, 0, 0, 0);
         } else if (var3) {
            var10000 = a[9];
            int var36 = var4 ? 72 : 73;
            int var23 = var4 ? var2 - var11 : var2;
            int var22 = var5;
            int var21 = var36;
            Graphics var20 = b;
            var10000.a(var20, var21, var22, var23, 0, 0, 0);
         }

         if (var8 == "") {
            var8 = var7;
         }

         a(2, 0, var8, var1 + var9, var2 - (var11 >> 1), 3);
      } catch (Exception var32) {
      }
   }

   private static void v() {
      if (bx < 20) {
         bx = bx + (100 * cz >> 10);
         if (bx >= 20) {
            bx = 20;
            by = cw + 20;
            return;
         }
      } else {
         by = by - (100 * cz >> 10);
         h var10000 = a[1];
         String var1 = h;
         var10000.a(var1, null);
         if (by < -h.e - 20) {
            h = null;
            bx = 0;
         }
      }
   }

   static final void a(d var0) {
      int var1;
      int var2;
      if (var0.G == 4) {
         var1 = 4;
         var2 = var0.e[25];
      } else {
         b(7);
         var1 = var0.e[0];
         var2 = var0.e[1];
         if (h[var1][8] == 1) {
            var0.a.a(var0.e[3], 1);
            var0.e[7] = 1;
         } else {
            var0.g = true;
         }
      }

      L[var1] = L[var1] | 1 << var2;
      if (e(var1) >= h[var1][0]) {
         a(116, h[var1][1 + (cj - 11)], -1, -1, -1);
      }

      int var4;
      h = d(1268) + " " + d(var4 = 1269 + var1) + " " + e(var1) + "/" + h[var1][0];
      bx = 0;
      if (h[var1][7] > 0) {
         a(120, h[var1][7], -1, -1, -1);
      }

      if (var0.G == 26 && var0.e[6] != -1) {
         a(116, var0.e[6], -1, -1, -1);
      }
   }

   private static int e(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 32; var2++) {
         if ((L[var0] >> var2 & 1) == 1) {
            var1++;
         }
      }

      return var1;
   }

   static final boolean a(int var0, int var1) {
      return (L[var0] >> var1 & 1) == 1;
   }

   private static void g(int var0) {
      if (var0 >= 0 && var0 < 32) {
         cd |= 1 << var0;
         int var1 = 0;

         for (int var2 = 0; var2 < 32; var2++) {
            if ((cd >> var2 & 1) == 1) {
               var1++;
            }
         }

         if (var1 == 12) {
            t(12);
         }
      }
   }

   private static void a(boolean var0) {
      int var1 = bG;
      switch (cj) {
         case 11:
            bG = 1;
            break;
         case 12:
            bG = var0 ? 4 : 3;
            break;
         case 13:
            bG = var0 ? 6 : 5;
            break;
         case 14:
            bG = var0 ? 8 : 7;
            break;
         case 15:
            bG = var0 ? 10 : 9;
            break;
         case 16:
            bG = 11;
            break;
         case 17:
            bG = 2;
      }

      if (bG < var1) {
         bG = var1;
      }
   }

   private static void w() {
      if (bH != -1) {
         c(bH, ak);
      }
   }

   private static void x() {
      if (a != null) {
         if (a[2] != null) {
            h var0;
            (var0 = a[2]).d = false;
         }

         if (a[1] != null) {
            h var2;
            (var2 = a[1]).d = false;
         }
      }
   }

   private static void y() {
      U = false;
      ab = true;
      at = false;
      B();
   }

   private static void z() {
      cj = 11;
      bG = 0;
      U = false;
      ac = true;
      d = "";
      B();
   }

   private static void A() {
      try {
         if (!aD) {
            int var0 = 0;

            for (int var3 = 0; var3 < d.length; var3++) {
               if (d[var3] != null) {
                  int var8;
                  var0 = (var8 = var0 + 12) + 1;
                  if (d[var3].e != null) {
                     var0 += d[var3].e.length << 2;
                  }
               }
            }

            for (int var4 = 0; var4 < c.length; var4++) {
               if (c[var4] != null) {
                  var0 += 12;
                  if (c[var4].e != null) {
                     var0 += c[var4].e.length << 2;
                  }
               }
            }

            byte[] var15 = new byte[var0];
            var0 = 0;

            for (int var5 = 0; var5 < d.length; var5++) {
               if (d[var5] != null) {
                  var15[var0] = (byte)(d[var5].H >>> 24);
                  var15[var0 + 1] = (byte)(d[var5].H >>> 16);
                  var15[var0 + 2] = (byte)(d[var5].H >>> 8);
                  var15[var0 + 3] = (byte)(d[var5].H & 0xFF);
                  int var10 = var0 + 4;
                  var15[var10] = (byte)(d[var5].R >>> 24);
                  var15[var10 + 1] = (byte)(d[var5].R >>> 16);
                  var15[var10 + 2] = (byte)(d[var5].R >>> 8);
                  var15[var10 + 3] = (byte)(d[var5].R & 0xFF);
                  int var11 = var10 + 4;
                  var15[var11] = (byte)(d[var5].Q >>> 24);
                  var15[var11 + 1] = (byte)(d[var5].Q >>> 16);
                  var15[var11 + 2] = (byte)(d[var5].Q >>> 8);
                  var15[var11 + 3] = (byte)(d[var5].Q & 0xFF);
                  var0 = var11 + 4;
                  var15[var0] = (byte)(d[var5].g ? 1 : 0);
                  var0++;
                  if (d[var5].e != null) {
                     for (int var6 = 0; var6 < d[var5].e.length; var0 += 4) {
                        var15[var0] = (byte)(d[var5].e[var6] >>> 24);
                        var15[var0 + 1] = (byte)(d[var5].e[var6] >>> 16);
                        var15[var0 + 2] = (byte)(d[var5].e[var6] >>> 8);
                        var15[var0 + 3] = (byte)(d[var5].e[var6] & 0xFF);
                        var6++;
                     }
                  }
               }
            }

            for (int var16 = 0; var16 < c.length; var16++) {
               if (c[var16] != null) {
                  var15[var0] = (byte)(c[var16].H >>> 24);
                  var15[var0 + 1] = (byte)(c[var16].H >>> 16);
                  var15[var0 + 2] = (byte)(c[var16].H >>> 8);
                  var15[var0 + 3] = (byte)(c[var16].H & 0xFF);
                  var0 += 4;
                  var15[var0] = (byte)(c[var16].R >>> 24);
                  var15[var0 + 1] = (byte)(c[var16].R >>> 16);
                  var15[var0 + 2] = (byte)(c[var16].R >>> 8);
                  var15[var0 + 3] = (byte)(c[var16].R & 0xFF);
                  var0 += 4;
                  var15[var0] = (byte)(c[var16].Q >>> 24);
                  var15[var0 + 1] = (byte)(c[var16].Q >>> 16);
                  var15[var0 + 2] = (byte)(c[var16].Q >>> 8);
                  var15[var0 + 3] = (byte)(c[var16].Q & 0xFF);
                  var0 += 4;
                  if (c[var16].e != null) {
                     for (int var17 = 0; var17 < c[var16].e.length; var0 += 4) {
                        var15[var0] = (byte)(c[var16].e[var17] >>> 24);
                        var15[var0 + 1] = (byte)(c[var16].e[var17] >>> 16);
                        var15[var0 + 2] = (byte)(c[var16].e[var17] >>> 8);
                        var15[var0 + 3] = (byte)(c[var16].e[var17] & 0xFF);
                        var17++;
                     }
                  }
               }
            }

            a("HUHSOD", var15);
         }
      } catch (Exception var7) {
         g = g + " " + var7;
      }
   }

   private static void B() {
      try {
         byte[] var0;
         if ((!aa || !ab) && !ac) {
            if (c != null) {
               var0 = c;
            } else {
               var0 = a("HUHS");
            }
         } else {
            (var0 = new byte[592])[8] = (byte)cj;
            var0[173] = (byte)bG;
         }

         var0[0] = 21;
         var0[1] = (byte)bs;
         var0[2] = 0;
         var0[3] = (byte)g.i;
         var0[6] = (byte)(U ? 1 : 0);
         var0[7] = (byte)(at ? 1 : 0);
         if ((!aa || !ab) && !ac && !aD && (b == 4 || b == 15 || b == 24)) {
            var0[8] = (byte)cj;
            var0[13] = (byte)ck;
            var0[241] = (byte)ax;
            var0[242] = (byte)aw;
            var0[14] = (byte)(aH ? 1 : 0);
            var0[15] = (byte)(aG ? 1 : 0);
            var0[16] = (byte)(ai ? 1 : 0);
            var0[17] = (byte)bZ;
            var0[18] = (byte)bD;
            var0[173] = (byte)bG;
            var0[583] = (byte)bB;
            var0[219] = (byte)d.g;
            var0[220] = (byte)d.Z;
            var0[174] = (byte)(aN ? 1 : 0);
            var0[172] = (byte)(T ? 1 : 0);
            var0[154] = (byte)(bI >>> 24);
            var0[155] = (byte)(bI >>> 16);
            var0[156] = (byte)(bI >>> 8);
            var0[157] = (byte)(bI & 0xFF);
            var0[158] = (byte)(bJ >>> 24);
            var0[159] = (byte)(bJ >>> 16);
            var0[160] = (byte)(bJ >>> 8);
            var0[161] = (byte)(bJ & 0xFF);
            var0[162] = (byte)(ap ? 1 : 0);
            var0[163] = (byte)(ae ? 1 : 0);
            var0[164] = (byte)(bv >>> 24);
            var0[165] = (byte)(bv >>> 16);
            var0[166] = (byte)(bv >>> 8);
            var0[167] = (byte)(bv & 0xFF);
            var0[168] = (byte)(bw >>> 24);
            var0[169] = (byte)(bw >>> 16);
            var0[170] = (byte)(bw >>> 8);
            var0[171] = (byte)(bw & 0xFF);
            var0[9] = (byte)(cg >>> 24);
            var0[10] = (byte)(cg >>> 16);
            var0[11] = (byte)(cg >>> 8);
            var0[12] = (byte)(cg & 0xFF);
            var0[150] = (byte)(cd >>> 24);
            var0[151] = (byte)(cd >>> 16);
            var0[152] = (byte)(cd >>> 8);
            var0[153] = (byte)(cd & 0xFF);
            var0[215] = (byte)(bu >>> 24);
            var0[216] = (byte)(bu >>> 16);
            var0[217] = (byte)(bu >>> 8);
            var0[218] = (byte)(bu & 0xFF);
            var0[19] = (byte)(bY >>> 24);
            var0[20] = (byte)(bY >>> 16);
            var0[21] = (byte)(bY >>> 8);
            var0[22] = (byte)(bY & 0xFF);
            var0[221] = (byte)(d.X >>> 24);
            var0[222] = (byte)(d.X >>> 16);
            var0[223] = (byte)(d.X >>> 8);
            var0[224] = (byte)(d.X & 0xFF);
            var0[233] = (byte)(d.e >>> 24);
            var0[234] = (byte)(d.e >>> 16);
            var0[235] = (byte)(d.e >>> 8);
            var0[236] = (byte)(d.e & 0xFF);
            var0[237] = (byte)(d.f >>> 24);
            var0[238] = (byte)(d.f >>> 16);
            var0[239] = (byte)(d.f >>> 8);
            var0[240] = (byte)(d.f & 0xFF);
            var0[579] = (byte)(d.a >>> 24);
            var0[580] = (byte)(d.a >>> 16);
            var0[581] = (byte)(d.a >>> 8);
            var0[582] = (byte)(d.a & 0xFF);
            int var1 = 0;
            var1 = d.a(true);
            var0[225] = (byte)(var1 >>> 24);
            var0[226] = (byte)(var1 >>> 16);
            var0[227] = (byte)(var1 >>> 8);
            var0[228] = (byte)(var1 & 0xFF);
            var1 = d.a(false);
            var0[229] = (byte)(var1 >>> 24);
            var0[230] = (byte)(var1 >>> 16);
            var0[231] = (byte)(var1 >>> 8);
            var0[232] = (byte)(var1 & 0xFF);

            for (int var2 = 0; var2 < 17; var2++) {
               var0[23 + 4 * var2] = (byte)(N[var2] >>> 24);
               var0[23 + 4 * var2 + 1] = (byte)(N[var2] >>> 16);
               var0[23 + 4 * var2 + 2] = (byte)(N[var2] >>> 8);
               var0[23 + 4 * var2 + 3] = (byte)(N[var2] & 0xFF);
            }

            for (int var7 = 0; var7 < 3; var7++) {
               for (int var3 = 0; var3 < 28; var3++) {
                  var0[243 + var7 * 112 + (var3 << 2)] = (byte)(f[var7][var3] >>> 24);
                  var0[243 + var7 * 112 + (var3 << 2) + 1] = (byte)(f[var7][var3] >>> 16);
                  var0[243 + var7 * 112 + (var3 << 2) + 2] = (byte)(f[var7][var3] >>> 8);
                  var0[243 + var7 * 112 + (var3 << 2) + 3] = (byte)(f[var7][var3] & 0xFF);
               }
            }

            for (int var8 = 0; var8 < 6; var8++) {
               var0[106 + var8 * 4] = (byte)(L[var8] >>> 24);
               var0[106 + var8 * 4 + 1] = (byte)(L[var8] >>> 16);
               var0[106 + var8 * 4 + 2] = (byte)(L[var8] >>> 8);
               var0[106 + var8 * 4 + 3] = (byte)(L[var8] & 0xFF);
            }

            for (int var9 = 0; var9 < 5; var9++) {
               var0[130 + var9 * 4] = (byte)(Q[var9] >>> 24);
               var0[130 + var9 * 4 + 1] = (byte)(Q[var9] >>> 16);
               var0[130 + var9 * 4 + 2] = (byte)(Q[var9] >>> 8);
               var0[130 + var9 * 4 + 3] = (byte)(Q[var9] & 0xFF);
            }

            for (int var10 = 0; var10 < 10; var10++) {
               if (P == null) {
                  var0[175 + var10 * 4] = -1;
                  var0[175 + var10 * 4 + 1] = -1;
                  var0[175 + var10 * 4 + 2] = -1;
                  var0[175 + var10 * 4 + 3] = -1;
               } else {
                  var0[175 + var10 * 4] = (byte)(P[var10] >>> 24);
                  var0[175 + var10 * 4 + 1] = (byte)(P[var10] >>> 16);
                  var0[175 + var10 * 4 + 2] = (byte)(P[var10] >>> 8);
                  var0[175 + var10 * 4 + 3] = (byte)(P[var10] & 0xFF);
               }
            }

            byte[] var11 = d.getBytes();

            for (int var12 = 0; var12 < 8; var12++) {
               if (var12 < var11.length) {
                  var0[584 + var12] = var11[var12];
               } else {
                  var0[584 + var12] = 0;
               }
            }

            a("HUHS", var0);
            return;
         }

         ab = false;
         ac = false;
         a("HUHS", var0);
      } catch (Exception var4) {
         g = g + " " + var4;
      }
   }

   private static void C() {
      try {
         byte[] var0;
         if ((var0 = a("HUHSOD")) != null) {
            byte var1 = 13;

            for (int var2 = 0; var2 < 7; var1 += 4) {
               if (var2 == 1) {
                  P = (var0[var1] & 255) << 24 | (var0[var1 + 1] & 255) << 16 | (var0[var1 + 2] & 255) << 8 | var0[var1 + 3] & 255;
               }

               if (var2 == 4) {
                  Q = (var0[var1] & 255) << 24 | (var0[var1 + 1] & 255) << 16 | (var0[var1 + 2] & 255) << 8 | var0[var1 + 3] & 255;
               }

               var2++;
            }
         }
      } catch (Exception var3) {
         g = g + " " + var3;
      }
   }

   private static void D() {
      try {
         byte[] var0;
         if ((var0 = a("HUHSOD")) != null) {
            int var7 = 0;

            for (int var2 = 0; var2 < d.length; var2++) {
               if (d[var2] != null) {
                  if (d[var2].H != ((var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255)) {
                     return;
                  }

                  int var5 = var7 + 4;
                  d[var2].R = (var0[var5] & 255) << 24 | (var0[var5 + 1] & 255) << 16 | (var0[var5 + 2] & 255) << 8 | var0[var5 + 3] & 255;
                  int var6 = var5 + 4;
                  d[var2].Q = (var0[var6] & 255) << 24 | (var0[var6 + 1] & 255) << 16 | (var0[var6 + 2] & 255) << 8 | var0[var6 + 3] & 255;
                  var7 = var6 + 4;
                  d[var2].g = var0[var7] == 1;
                  var7++;
                  if (d[var2].e != null) {
                     for (int var3 = 0; var3 < d[var2].e.length; var7 += 4) {
                        d[var2].e[var3] = (var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255;
                        var3++;
                     }
                  }
               }
            }

            for (int var10 = 0; var10 < c.length; var10++) {
               if (c[var10] != null) {
                  if (c[var10].H != ((var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255)) {
                     return;
                  }

                  var7 += 4;
                  c[var10].R = (var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255;
                  var7 += 4;
                  c[var10].Q = (var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255;
                  var7 += 4;
                  if (c[var10].e != null) {
                     for (int var11 = 0; var11 < c[var10].e.length; var7 += 4) {
                        c[var10].e[var11] = (var0[var7] & 255) << 24 | (var0[var7 + 1] & 255) << 16 | (var0[var7 + 2] & 255) << 8 | var0[var7 + 3] & 255;
                        var11++;
                     }
                  }
               }
            }
         }
      } catch (Exception var4) {
         g = g + " " + var4;
      }
   }

   private static void E() {
      try {
         c = a("HUHS");
         byte[] var0 = c;
         if (c != null && var0.length == 592 && var0[0] == 21) {
            bs = var0[1];

            try {
               g.c(var0[3]);
            } catch (Exception var4) {
               g = g + " " + var4;
            }

            bs = r[0];
            U = var0[6] == 1;
            at = var0[7] == 1;
            if (V) {
               cj = var0[8];
               bG = var0[173];
               ck = var0[13];
               bZ = var0[17];
               bD = var0[18];
               aH = var0[14] == 1;
               aG = var0[15] == 1;
               ai = var0[16] == 1;
               bB = var0[583];
               T = var0[172] == 1;
               aN = var0[174] == 1;
               cg = (var0[9] & 255) << 24 | (var0[10] & 255) << 16 | (var0[11] & 255) << 8 | var0[12] & 255;
               bu = (var0[215] & 255) << 24 | (var0[216] & 255) << 16 | (var0[217] & 255) << 8 | var0[218] & 255;
               cd = (var0[150] & 255) << 24 | (var0[151] & 255) << 16 | (var0[152] & 255) << 8 | var0[153] & 255;
               bY = (var0[19] & 255) << 24 | (var0[20] & 255) << 16 | (var0[21] & 255) << 8 | var0[22] & 255;
               bI = (var0[154] & 255) << 24 | (var0[155] & 255) << 16 | (var0[156] & 255) << 8 | var0[157] & 255;
               if (a != null && a[23] != null) {
                  if (bI > 1000) {
                     a[23].a(67, -1);
                  } else if (bI > 0) {
                     a[23].a(68, -1);
                  }
               }

               bJ = (var0[158] & 255) << 24 | (var0[159] & 255) << 16 | (var0[160] & 255) << 8 | var0[161] & 255;
               ap = var0[162] == 1;
               ae = var0[163] == 1;
               bv = (var0[164] & 255) << 24 | (var0[165] & 255) << 16 | (var0[166] & 255) << 8 | var0[167] & 255;
               bw = (var0[168] & 255) << 24 | (var0[169] & 255) << 16 | (var0[170] & 255) << 8 | var0[171] & 255;
               d.Z = var0[220];
               d.g = var0[219];
               d.Y = (var0[221] & 255) << 24 | (var0[222] & 255) << 16 | (var0[223] & 255) << 8 | var0[224] & 255;
               d.X = d.Y;
               d.e = (var0[233] & 255) << 24 | (var0[234] & 255) << 16 | (var0[235] & 255) << 8 | var0[236] & 255;
               d.f = (var0[237] & 255) << 24 | (var0[238] & 255) << 16 | (var0[239] & 255) << 8 | var0[240] & 255;
               d.a = (var0[579] & 255) << 24 | (var0[580] & 255) << 16 | (var0[581] & 255) << 8 | var0[582] & 255;
               byte[] var6 = new byte[8];

               for (int var7 = 0; var7 < var6.length; var7++) {
                  var6[var7] = var0[584 + var7];
               }

               d = new String(var6);
               if (b == 4 && f == 1) {
                  d.a((var0[225] & 255) << 24 | (var0[226] & 255) << 16 | (var0[227] & 255) << 8 | var0[228] & 255, true);
                  d.a((var0[229] & 255) << 24 | (var0[230] & 255) << 16 | (var0[231] & 255) << 8 | var0[232] & 255, false);

                  for (int var8 = 0; var8 < 17; var8++) {
                     N[var8] = (var0[23 + 4 * var8] & 255) << 24
                        | (var0[23 + 4 * var8 + 1] & 255) << 16
                        | (var0[23 + 4 * var8 + 2] & 255) << 8
                        | var0[23 + 4 * var8 + 3] & 255;
                  }

                  ax = var0[241];
                  aw = var0[242];

                  for (int var9 = 0; var9 < 3; var9++) {
                     for (int var3 = 0; var3 < 28; var3++) {
                        f[var9][var3] = (var0[243 + var9 * 112 + (var3 << 2)] & 255) << 24
                           | (var0[243 + var9 * 112 + (var3 << 2) + 1] & 255) << 16
                           | (var0[243 + var9 * 112 + (var3 << 2) + 2] & 255) << 8
                           | var0[243 + var9 * 112 + (var3 << 2) + 3] & 255;
                     }
                  }

                  for (int var10 = 0; var10 < 6; var10++) {
                     L[var10] = (var0[106 + var10 * 4] & 255) << 24
                        | (var0[106 + var10 * 4 + 1] & 255) << 16
                        | (var0[106 + var10 * 4 + 2] & 255) << 8
                        | var0[106 + var10 * 4 + 3] & 255;
                  }

                  for (int var11 = 0; var11 < 5; var11++) {
                     Q[var11] = (var0[130 + var11 * 4] & 255) << 24
                        | (var0[130 + var11 * 4 + 1] & 255) << 16
                        | (var0[130 + var11 * 4 + 2] & 255) << 8
                        | var0[130 + var11 * 4 + 3] & 255;
                  }

                  P = new int[10];

                  for (int var12 = 0; var12 < 10; var12++) {
                     P[var12] = (var0[175 + var12 * 4] & 255) << 24
                        | (var0[175 + var12 * 4 + 1] & 255) << 16
                        | (var0[175 + var12 * 4 + 2] & 255) << 8
                        | var0[175 + var12 * 4 + 3] & 255;
                  }

                  if (P[0] == -1) {
                     P = null;
                  }

                  return;
               }

               return;
            }

            if (aD) {
               d.g = var0[219];
               cj = var0[8];
               bG = var0[173];
               T = var0[172] == 1;
               byte[] var1 = new byte[8];

               for (int var2 = 0; var2 < var1.length; var2++) {
                  var1[var2] = var0[584 + var2];
               }

               d = new String(var1);
            }

            return;
         }

         aa = true;
         y();
      } catch (Exception var5) {
         g = g + " " + var5;
      }
   }

   private static void a(boolean var0, boolean var1) {
      int var2 = cj - 11;
      if (var0) {
         if (var2 == 0) {
            a.o = 12;
            b.o = 11;
         } else if (var2 == 1) {
            a.o = 0;
            b.o = 0;
         } else if (var2 == 6) {
            a.o = 49;
            b.o = 47;
         } else {
            a.o = 0;
            b.o = 0;
         }
      } else {
         cg = 0;
         cd = 0;
         bu = 0;
         d.Z = var2;
         d.Y = 0;
         d.X = 0;
         if (var1) {
            if (d.Z > 0) {
               d.X = d.f[d.Z - 1];
               d.Y = d.f[d.Z - 1];
            }

            d.c(0);
            if (var2 > 0 || ai) {
               g(8);
               g(1);
               g(5);
               g(6);
               g(9);
               g(10);
               g(11);
            }

            if (var2 > 0) {
               g(4);
               g(2);
               if (d.g == 0) {
                  g(3);
                  g(0);
               } else {
                  g(12);
                  g(7);
               }
            }

            if (var2 > 1 && var2 < 6 || var2 == 1 && ai) {
               if (d.g == 0) {
                  g(12);
                  return;
               }

               g(3);
            }
         }
      }
   }

   private static void a(int var0, int var1, String var2, int var3, int var4, int var5) {
      a[var0].c(var1);
      int var6 = var2 != null ? var2.indexOf("\\[") : -1;
      int var7 = a[var0].a(' ') << 8;
      if (var6 != -1 && var7 > 0) {
         a(a[var0], b, var2, var3, var4, var5);
      } else {
         h var10000 = a[var0];
         int var13 = var5;
         int var12 = var4;
         int var11 = var3;
         String var10 = var2;
         Graphics var9 = b;
         var10000.a(var9, var10, var11, var12, var13, true);
      }
   }

   private static void F() {
      if (!d.a() && b != 21 && av != 1) {
         h var1;
         boolean var0 = (var1 = a[3]).d;
         h var2;
         (var2 = a[2]).d = true;
         a[2].c(4);
         h var10000 = a[2];
         Graphics var10001 = b;
         String var10002 = d(785);
         int var10 = cx - 1;
         String var8 = var10002;
         Graphics var7 = var10001;
         var10000.a(var7, var8, 5, var10, 36, true);
         var10000 = a[2];
         boolean var5 = var0;
         var10000.d = var5;
      }
   }

   private static void G() {
      b.setColor(0);
      int var5 = bx + 2;
      int var4 = cw;
      c(b, 0, 49, var4, var5);
      int var1 = 1052784;
      b.setColor(var1);
      int var9 = bx;
      int var8 = cw;
      c(b, 0, 50, var8, var9);
      if (bx == 20 && h != null) {
         a(1, 4, h, by, 60, 6);
      }
   }

   private static void H() {
      int var1 = 15323593;
      int var2 = 10999012;
      int var3 = 16777215;
      int var4 = 9746124;
      int var5 = cw / 32 + 1;
      int var6 = cx / 32 + 1;
      byte var7 = 0;
      byte var8 = 0;

      for (int var9 = 0; var9 < var6; var9++) {
         var7 = 0;
         int var10 = var1;
         var1 = var2;
         var2 = var10;
         var10 = var3;
         var3 = var4;
         var4 = var10;

         for (int var11 = 0; var11 < var5; var11++) {
            int var12 = var11 % 2 == 0 ? var1 : var2;
            b.setColor(var12);
            byte var15 = var8;
            byte var14 = var7;
            c(b, var14, var15, 32, 32);
            int var13 = var11 % 2 == 0 ? var3 : var4;
            b.setColor(var13);
            b(var7 + 1, var8 + 1, 29, 30);
            var7 += 32;
         }

         var8 += 32;
      }
   }

   private static void I() {
      if (p) {
         if (q) {
            H();
            b.setClip(0, 193, 176, 15);
            p();
            q = false;
         } else {
            b.setClip(0, 0, 176, 193);
            H();
         }
      } else {
         b.setClip(0, 0, 176, 208);
         H();
      }

      if (!ag) {
         b.setColor(16777215);
         b.fillRect(0, 52, 176, bm);
         b.setClip(0, 52, 176, bm);
         a[2].c(0);
         R = a(b, bo, 52, bm);
         b.setClip(0, 0, 176, 208);
      } else {
         h var10000 = a[9];
         int var3 = bR;
         Graphics var1 = b;
         var10000.a(var1, 158, var3, 110, 0, 0, 0);
         if (bQ >= 1) {
            g var51 = a[20];
            int var46 = cw >> 1;
            g var45 = var51;
            var51.a = var46;
            var45.b = 255;
            a[20].b();
            if (a[20].a()) {
               a(2, 5, d(207) + " " + d.Z, cw >> 1, 255, 3);
               a(2, 4, d(207) + " " + d.Z, cw >> 1, 255, 3);
            }
         }

         a[2].c(4);
         var10000 = a[2];
         int var9 = 12 + bR;
         String var8 = "A+";
         Graphics var7 = b;
         var10000.a(var7, var8, var9, 64, 40, true);
         var10000 = a[2];
         int var15 = 32 + bR;
         String var14 = "A";
         Graphics var13 = b;
         var10000.a(var13, var14, var15, 83, 40, true);
         var10000 = a[2];
         int var21 = 52 + bR;
         String var20 = "B";
         Graphics var19 = b;
         var10000.a(var19, var20, var21, 102, 40, true);
         var10000 = a[2];
         int var27 = 72 + bR;
         String var26 = "C";
         Graphics var25 = b;
         var10000.a(var25, var26, var27, 121, 40, true);
         var10000 = a[2];
         int var33 = 92 + bR;
         String var32 = "D";
         Graphics var31 = b;
         var10000.a(var31, var32, var33, 140, 40, true);
         var10000 = a[2];
         int var39 = 112 + bR;
         String var38 = "F";
         Graphics var37 = b;
         var10000.a(var37, var38, var39, 159, 40, true);
         int var10001 = d.S - 0 - 7;
         int var50 = d.T - 0;
         int var49 = var10001;
         g var48 = d.a;
         d.a.a = var49;
         var48.b = var50;
         d.a.b();
         if (bQ >= 4) {
            a(1, 0, d(208), cw >> 1, 42, 3);
         }
      }
   }

   private static void e(int var0, int var1) {
      int var2 = (cw >> 1) * (1200 - var0) / 1200;
      int var3 = cx;
      int var4 = var1;
      b.setColor(var4);
      int var8 = var3;
      int var7 = var2;
      c(b, 0, 0, var7, var8);
      int var10000 = cw - var2;
      int var12 = var3;
      int var11 = var2;
      int var9 = var10000;
      c(b, var9, 0, var11, var12);
   }

   public static void b(int var0) {
      h(var0);
   }

   private static void c(int var0, boolean var1) {
      bH = var0;
      ak = var1;
      h(var0);
   }

   private static void h(int var0) {
      if (r && var0 != -1) {
         a.a(var0, false);
      }
   }

   private static void J() {
      a.a();
   }

   private static void K() {
      ak = false;
      bH = -1;
      J();
      J();
   }

   private static void L() {
      if (bt > 0) {
         bt--;
      } else if (!S || ax) {
         int var36 = cx - 30;
         int var35 = cw;
         b(b, 0, 30, var35, var36);
         switch (bL) {
            case 0:
               if ((i[ap + 0] & 255) != 155 || d || ax || (i[ap + 0] & 255) == 155 && av != 1) {
                  d.g();
                  if (a != 12) {
                     d = false;
                  }

                  ax = false;
                  v = true;
               }

               if (!Z && !ad) {
                  F();
               }
               break;
            case 1:
               if (c) {
                  d.g();
                  if (aG != 2) {
                     F();
                  }

                  a(f.N, f.b, f.O, f.G, f.b());
               }
               break;
            case 2:
               d.g();
               if (aB) {
                  a(f.N, f.b, f.O, f.G, f.b());
               }
               break;
            case 3:
               d.g();
            case 4:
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
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            default:
               break;
            case 5:
               d.g();
               int var40 = cx;
               int var39 = cw;
               b(b, 0, 0, var39, var40);
               d.b[2].o = 2;
               h var93 = d.b[2];
               Graphics var2 = b;
               var93.a(var2, 0, 120, 120, 0, 0, 0);
               break;
            case 6:
               d.g();
               break;
            case 7:
               if (v) {
                  d.g();
                  v = false;
               }

               if (d) {
                  int var43 = cw;
                  b(b, 0, 30, var43, 48);
                  d.g();
                  d = false;
               }

               if (c) {
                  int var48 = cx - 78;
                  int var47 = cw;
                  b(b, 0, 78, var47, var48);
                  Q();
               } else {
                  int var49 = (cw >> 1) - 30;
                  b(b, var49, 189, 60, 20);
                  a(1, 0, d(38), cw >> 1, 199, 3);
               }
               break;
            case 8:
               d.g();
               B(d.aa >= d.ad ? -1 : 955);
               v = true;
               d = true;
               break;
            case 9:
               g var87;
               if ((var87 = a[18]).d == 0) {
                  d.g();
                  a[18].b();
               } else {
                  g var88;
                  if ((var88 = a[18]).d == 1) {
                     a[18].b();
                     g var84;
                     (var84 = a[19]).a.c(d.c(d.L, d.e[1]));
                     g var85;
                     (var85 = a[19]).a.o = d.e[1];
                     g var10000 = a[19];
                     int var82 = cw >> 1;
                     g var81 = var10000;
                     var10000.a = var82;
                     var81.b = 131;
                     a[19].b();
                     a(3, 4, d(170).toUpperCase(), cw >> 1, 62, 3);
                     h var90 = a[3];
                     String var20 = d(170).toUpperCase();
                     var90.a(var20, null);
                     int var0 = (h.e >> 1) + 12;
                     h var91 = a[9];
                     int var10 = (cw >> 1) - var0;
                     Graphics var8 = b;
                     var91.a(var8, 59, var10, 62, 0, 0, 0);
                     h var92 = a[9];
                     int var16 = (cw >> 1) + var0;
                     Graphics var14 = b;
                     var92.a(var14, 59, var16, 62, 0, 0, 0);
                     a(2, 4, d(169) + " " + (d.Z + 1), cw >> 1, 151, 3);
                     int var25;
                     a(2, 4, a(d(var25 = 1684 + d.Z)), cw >> 1, 151 + a[2].h + a[2].g, 3);
                     if (bP > 2000) {
                        bP = 2000;
                        if ((System.currentTimeMillis() & 256L) != 0L) {
                           a(3, 0, d(38).toUpperCase(), cw >> 1, cx, 33);
                        }
                     }
                  } else {
                     g var89;
                     if ((var89 = a[18]).d == 2) {
                        d.g();
                        a[18].b();
                        cO &= -3553;
                     }
                  }
               }
               break;
            case 27:
               I();
         }

         if (w || ax || bd > 0 || d.K >= 0 || h != null || d.X != d.Y || b == 12 || b == 13 || b == 23 || b == 24) {
            int var55 = cw;
            b(b, 0, 0, var55, 30);
            int var30 = 10079487;
            b.setColor(var30);
            int var71 = cw;
            c(b, 0, 0, var71, 30);
            if (h != null) {
               int var60 = cx;
               int var59 = cw;
               b(b, 0, 0, var59, var60);
            }

            ac();
            w = false;
            int var64 = cx;
            int var63 = cw;
            b(b, 0, 30, var63, var64);
         }

         int var68 = cx;
         int var67 = cw;
         b(b, 0, 0, var67, var68);
         O();
         if (bX > 0) {
            as = !as;
            if (as) {
               int var31 = 16777215;
               b.setColor(var31);
               int var76 = cx;
               int var75 = cw;
               c(b, 0, 0, var75, var76);
               bX--;
            }
         }

         g var86;
         if (bL == 0 && (var86 = a[22]).a != null) {
            a[22].b();
         }

         if (aF) {
            b.setColor(0);
            int var80 = cx;
            int var79 = cw;
            c(b, 0, 0, var79, var80);
         }
      }
   }

   private static void M() {
      boolean var0 = false;
      ci = ci + cz;
      if (ci >= 66) {
         ci %= 66;
         var0 = true;
      }

      int var1 = p();
      switch (bL) {
         case 0:
            if (var0) {
               X();
            }

            d.f();
            d.m();
            g var2;
            if ((var2 = a[22]).a != null) {
               a[22].b(cz);
               if (a[22].a() && d.X == d.Y) {
                  a[22].a();
               }
            }
            break;
         case 1:
            if (c(11) && !c) {
               c = true;
            }

            i(f.b());
            d.f();
            break;
         case 2:
            a(-2, 5, false);
            if (var0) {
               X();
               Y();
            }

            if (var1 == 18) {
               ah = true;
            }
            break;
         case 3:
            if (var0) {
               Z();
            }
         case 4:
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
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         default:
            break;
         case 5:
            if (var0) {
               X();
            }
            break;
         case 6:
            if (var0) {
               X();
            }
            break;
         case 7:
            i(1);
            P();
            d.o();
            break;
         case 8:
            if (j()) {
               if (d.aa >= d.ad) {
                  c(0);
               } else {
                  c(7);
               }
            }
            break;
         case 9:
            g var3;
            if ((var3 = a[18]).d == 0) {
               d.f();
               a[18].b(cz);
               if (a[18].a()) {
                  a[18].a(1, -1);
                  bP = 0;
               }
            } else {
               g var4;
               if ((var4 = a[18]).d == 1) {
                  a[18].b(cz);
                  a[19].b(cz);
                  if (c(5) || c(11)) {
                     a[18].a(2, 1);
                  }
               } else {
                  g var5;
                  if ((var5 = a[18]).d == 2) {
                     d.f();
                     a[18].b(cz);
                     if (a[18].a()) {
                        d.Z++;
                        c(bM);
                        if (d.Z == 18) {
                           t(20);
                        }

                        w = true;
                     }
                  }
               }
            }
            break;
         case 27:
            V();
      }

      d.b(1);
      if (bL != 2) {
         ay();
      }

      ab();
      N();
      bP = bP + cz;
   }

   private static void N() {
      if (bO != 0) {
         if (!Z) {
            H = H + (cz < 200 ? cz : 200);
         }

         d.a(0, d);
         switch (bO) {
            case 1:
            case 3:
            case 7:
               G += 3;
               if (G > 255) {
                  G = 0;
               }

               aF = false;
               aE = false;
               if (H > 1200) {
                  bO = 0;
                  bN = -1;
               }
               break;
            case 2:
            case 4:
            case 8:
               G += 3;
               if (G > 255) {
                  G = 0;
               }

               if (H > 1200) {
                  H = 0;
                  if (aE) {
                     bO = 0;
                     aE = false;
                     aF = true;
                     return;
                  }

                  c(bN);
                  if (bO == 8) {
                     bO = 7;
                     return;
                  }

                  if (bO == 2) {
                     bO = 1;
                     return;
                  }

                  if (bO == 4) {
                     bO = 3;
                     return;
                  }
               }
               break;
            case 5:
               if (H > 1200) {
                  aE = false;
                  aF = false;
                  bO = 0;
                  bN = -1;
                  return;
               }
               break;
            case 6:
               if (H > 1200) {
                  H = 0;
                  if (aE) {
                     bO = 0;
                     aE = false;
                     aF = true;
                     return;
                  }

                  c(bN);
                  bO = 5;
                  return;
               }
         }
      }
   }

   private static void O() {
      if (bO != 0) {
         switch (bO) {
            case 1:
            case 3:
            case 5:
            case 7:
               int var9 = a(b(H, 1200) * 5000);
               int var8 = cx;
               int var7 = cw;
               b(b, 0, 0, var7, var8);
               e(var9, 0);
            default:
               return;
            case 2:
            case 4:
            case 6:
            case 8:
               int var0 = a(b(1200 - H, 1200) * 5000);
               int var4 = cx;
               int var3 = cw;
               b(b, 0, 0, var3, var4);
               e(var0, 0);
         }
      }
   }

   private static void f(int var0, int var1) {
      if (var1 != 0 && bN == -1) {
         bN = var0;
         bO = var1;
         H = 0;
      }
   }

   public static final void c(int var0) {
      if (var0 != 3 && bL != var0) {
         bM = bL;
      }

      w = true;
      ah = false;
      switch (bL) {
         case 0:
            if (var0 == 0) {
               int var2 = d.e;
               d.R = d.e << 8;
               int var3 = d.f;
               d.Q = d.f << 8;
            }

            if (bZ > 0) {
               f = 4;
               g = 15;
               a(4);
            }
         case 1:
         case 4:
         case 5:
         case 6:
         case 8:
         default:
            break;
         case 2:
         case 3:
            if (ch <= 0 && ar <= 0 && m() == 0) {
               aM = true;
               aG = false;
               aH = false;
               ai = false;
               B();
               A();
            }

            a(-2, -1, false);
            break;
         case 7:
            bd = 0;
            bK = 0;
            ao = false;
            J();
            aG = 0;
            if (d.aa >= d.ad) {
            }
            break;
         case 9:
            a[18] = null;
            a[19] = null;
      }

      switch (var0) {
         case 0:
            n(2);
            ah = false;
            break;
         case 1:
            a(-2, -1, false);
            if (bL == 2) {
               aA = true;
            } else {
               aA = false;
            }

            if (aG == 0) {
               b(-1);
               aG = 3;
            }

            if (aG == 3 && f != null) {
               a[4].a(c[aG][f.b()], 1);
            }

            a[2].c(0);
            a(a[2], c, aM, 69);
            c = a(a[2], c);

            try {
               a(h.a, 0, c, 0, 1000);
            } catch (Exception var4) {
            }

            aE = 69 / (a[2].h + a[2].g);
            aC = (c[0] - 1) / aE + 1;
            aD = 0;
            n(3);
            break;
         case 2:
            a(-2, 5, false);
            n(0);
         case 3:
         case 4:
         case 5:
         case 6:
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
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         default:
            break;
         case 7:
            c(1, true);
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
            n(4);
            break;
         case 8:
            ar();
            break;
         case 9:
            n(0);
            c(5, false);
            a[18] = new g(a[17], cw >> 1, cx >> 1);
            a[18].a(0, 1);
            a[19] = new g(d.b[d.L], cw >> 1, cx >> 1);
            a[19].a(40, 1);
            break;
         case 27:
            bO = 0;
            X = 0;
            T();
            J();
            h(0);
      }

      bP = 0;
      bL = var0;
      aL();
   }

   private static void i(int var0) {
      aB = false;
      if (aG == 3 && a[4].a()) {
         aG = 2;
         a[4].a(c[aG][var0], 1);
      } else {
         g var4;
         if (aG == 1 && (var4 = a[4]).d != c[aG][var0]) {
            a[4].a(c[aG][var0], 1);
         } else if (aG == 1 && a[4].a()) {
            aG = 0;
            c = null;
            aF = -1;
            f = null;
            if (bL == 1) {
               c(bM);
               aA = false;
            }
         } else if (bL == 1 && (av != 1 || aA) && (c(5) || c(11)) && !I) {
            if (aD != aC - 1) {
               aD++;
            } else {
               if (aG == 2) {
                  aG = 1;
                  b(-1);
               }

               int[] var2;
               if (b == 15 && (var2 = a(V + U - 1)) != null) {
                  for (int var3 = 0; var3 < var2.length; var3++) {
                     if (var2[var3] == 60) {
                        aB = true;
                        c = null;
                        aF = -1;
                        f = null;
                        c(bM);
                        aA = false;
                        aG = 2;
                        break;
                     }
                  }
               }
            }
         }
      }

      a[4].b(cz);
   }

   private static void a(int var0, g var1, int var2, int var3, int var4) {
      a[4].b();
      if (c != null && aG == 2) {
         int var5 = aE;
         short var6 = c[0];
         int var7;
         if ((var7 = aD * aE) + var5 > var6) {
            var5 = var6 - var7;
         }

         int var8 = 0;
         int var9 = 0;
         int var10 = aJ + aI;
         byte var11 = 0;
         if (bf == 1 && H) {
            var11 = 16;
            var8 = aK;
            var9 = aK;
         } else {
            var11 = 2;
            var8 = 174 - ((var10 * (var5 - 1) >> 1) + (var10 >> 1));
            var9 = 174;
         }

         b(b, 6, 139, 158, 71);
         if (bf == 1) {
            int var58 = 8836863;
            b.setColor(var58);
            if (bg == 0) {
               if (Z >= aH && aH >= 0) {
                  int var10000 = var8 - 0;
                  int var78 = bh;
                  int var76 = var10000;
                  c(b, 6, var76, 158, var78);
               }

               h var100 = a[9];
               int var22 = var8 + 1 - 0;
               Graphics var19 = b;
               var100.a(var19, 10, 10, var22, 0, 0, 0);
               var100 = a[9];
               int var28 = var8 + bh + 1 - 0;
               Graphics var25 = b;
               var100.a(var25, 11, 10, var28, 0, 0, 0);
            } else {
               if (Z >= aH && aH >= 0) {
                  int var102 = var8 + bh - 0;
                  int var82 = bi + 0;
                  int var80 = var102;
                  c(b, 6, var80, 158, var82);
               }

               h var103 = a[9];
               int var34 = var8 + 1 - 0;
               Graphics var31 = b;
               var103.a(var31, 11, 10, var34, 0, 0, 0);
               var103 = a[9];
               int var40 = var8 + bh + 1 - 0;
               Graphics var37 = b;
               var103.a(var37, 10, 10, var40, 0, 0, 0);
            }
         }

         a(a[2], b, c, c, aL + 0, var9, aD * aE, aE, 4 | var11, -1, false);
         int var66 = cx;
         int var65 = cw;
         b(b, 0, 0, var65, var66);
         if (b == 15) {
            h var105 = a[9];
            Graphics var10001 = b;
            int var44 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
            Graphics var43 = var10001;
            var105.a(var43, var44, 174, 196, 0, 0, 0);
         }

         if (bf == 1 && H) {
            if (bg == 1) {
               g var106 = a[9];
               int var84 = cw >> 1;
               g var83 = var106;
               var106.a = var84;
               var83.b = 135;
               a[9].a(3);
               a[9].b();
               a[9].a(0);
            }

            if (bg == 0) {
               g var107 = a[9];
               int var87 = cw >> 1;
               g var86 = var107;
               var107.a = var87;
               var86.b = 214;
               a[9].b();
            }
         }
      }

      if (var1 != null) {
         int var69 = cw;
         b(b, 0, 0, var69, 166);
         byte var91 = 0;
         if (d.g == 1 && b == 15 && (var0 == 7 || var0 == 0)) {
            var91 = 1;
         }

         var1.a.c(0);
         int var10004 = var1.b + -18;
         byte var53 = var91;
         int var52 = var10004;
         int var51 = var1.a;
         int var50 = var2;
         Graphics var49 = b;
         h var48 = var1.a;
         var1.a.a(var49, var50, var51, var52, var53, 0, 0);
         int var74 = cx;
         int var73 = cw;
         b(b, 0, 0, var73, var74);
         if (aG == 2 && !I) {
            int var54;
            String var93 = a(d(var54 = 563 + var0));
            String var95 = d(167);
            if (b == 15 && var95 != null) {
               var93 = var93 + var95;
            }

            a(3, 0, var93, var3 == 15 ? 171 : 5, 147, (var3 == 15 ? 8 : 4) | 32);
            return;
         }
      } else if (aG == 2) {
         int var92 = 563 + var0;
         if (var0 > 13 && var0 < 34 && var4 == 1) {
            var92 += 36;
         }

         String var94 = a(d(var92));
         String var96;
         if ((var96 = d(167)) != null) {
            var94 = var94 + var96;
         }

         a(3, 0, var94, 5, 147, 36);
         if (bf == 1) {
            c = true;
            return;
         }

         c = false;
      }
   }

   private static void P() {
      if (c(5) || c(11)) {
         c = true;
         if (aW == 0) {
            aW = 3;
            if (a.b() > 0) {
               aW = 1;
            } else {
               L = true;
            }
         } else if (aW == 2) {
            int[] var17;
            if ((var17 = a.a(7))[H[aV]] < 0) {
               ba++;
               e = d(1705).toUpperCase();
            } else {
               int var1 = a.b();

               for (int var2 = 0; var2 < var1; var2++) {
                  if (var17[var2] > var17[H[aV]]) {
                     bb++;
                     e = d(1704).toUpperCase();
                     break;
                  }

                  if (var2 == var1 - 1) {
                     bc++;
                     e = d(1706).toUpperCase();
                  }
               }
            }

            bd = 1500;
            L = true;
            aW = 3;
            a.b(H[aV]);
         }
      } else if (c(3) || c(10)) {
         c = true;
         if (aW == 2) {
            aW = 3;
         }
      } else if (!c(4) && !c(12)) {
         if (aV <= 0 || !c(1) && !c(8)) {
            if (aV < a.b() - 1 && (c(2) || c(14))) {
               c = true;
               if (!M && aW == 2) {
                  aV++;
                  a.d(H[aV]);
                  if (H) {
                     String var15 = a(b(G[H[aV - 1]]));
                     var15 = a(a[1], var15, cw - 15 - 25);
                     a(a[1], var15);
                     aN = aN - (h.f + 6);
                     aP = 0;
                  }
               }
            }
         } else {
            c = true;
            if (!M && aW == 2) {
               aV--;
               a.d(H[aV]);
               if (H) {
                  String var0 = a(b(G[H[aV]]));
                  var0 = a(a[1], var0, cw - 15 - 25);
                  a(a[1], var0);
                  aN = aN + h.f + 6;
                  aP = 0;
                  if (aN > 98) {
                     aN = 98;
                  }
               }
            }
         }
      } else {
         c = true;
         if (a.b() > 0 && aW == 0) {
            aW = 1;
         }
      }

      if (aW == 0) {
         a[9].b(cz);
         aO = aO - cz;
         if (aO < 0) {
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
         aO = aO - cz;
         if (aO < 0) {
            aO = 0;
         }

         if (H) {
            aK = aN;
            if (aK != aN) {
               aP = aP + cz;
               if (aP > 1000) {
                  aP = 1000;
               } else {
                  c = true;
               }

               int var18 = aN - aK < 0 ? -1 : 1;
               int var13 = aP;
               int var20 = a((aP << 8) / 1000 * (aN - aK));
               aK += var20 != 0 ? var20 : var18;
               if (var18 != (aN - aK < 0 ? -1 : 1)) {
                  aK = aN;
               }
            }
         }
      } else if (aW == 3) {
         aW = 0;
         aO = 2000;
         K = false;
         an = true;
      }

      if (!K) {
         boolean var19;
         if (!(var19 = a.a()) && a.b() <= 0) {
            if (b == 22) {
               i = false;
               n(0);
            } else {
               al = true;
               c(8);
               if (d.aa >= d.ad) {
                  c(5, false);
                  a = null;
               } else {
                  c(4, false);
               }
            }
         } else {
            if (aW != 0 && aW != 3) {
               if (aW == 2 || aW == 1) {
                  f = a(b(a.b(21)));
                  G = a.a(4);
                  int var21 = a.b();
                  if (L && var21 > 0) {
                     L = false;
                     int var22 = 0;

                     while (var22 < var21) {
                        H[var22] = var22++;
                     }

                     for (int var23 = 0; var23 < var21; var23++) {
                        int var3 = a(0, var21);
                        int var4 = H[var3];
                        H[var3] = H[var23];
                        H[var23] = var4;
                     }
                  }

                  String var24 = null;
                  aZ = 0;

                  for (int var27 = 0; var27 < var21; var27++) {
                     var24 = a(b(G[H[var27]]));
                     var24 = a(a[1], var24, cw - 15 - 25);
                     a(a[1], var24);
                     aZ = aZ + h.f;
                     if (var27 != var21 - 1) {
                        aZ += 6;
                     }
                  }

                  if (98 + aZ > 188) {
                     H = true;
                  } else {
                     H = false;
                     aK = aK + (90 - aZ >> 1);
                  }

                  a.d(H[aV]);
               }
            } else {
               if (!N && var19) {
                  m.b = Integer.MIN_VALUE;
                  m.c = Integer.MAX_VALUE;
                  a.a(0, d.aa);
                  a.a(0, 7, a.a, false);
                  if (m.b < d.ad) {
                     d.aa = 0;
                     N = true;
                     e = d(1707).toUpperCase();
                     a.a = aT + 1;
                     a.b(aT + 1);
                     var19 = a.a();
                  } else {
                     var19 = false;
                  }
               }

               if (!var19) {
                  a.b();
               }

               f = a(b(a.b(21)));
               c = b(a.a());
               c = a(c);
            }

            aX = a.b(13);
         }

         K = true;
      }
   }

   private static void Q() {
      int var0 = a.a(17, d.g);
      int var1 = aX == 0 ? 0 : 2;
      int var2 = var0 != 99 && var0 != be ? 1 : 0;
      h var10000 = a[21];
      int var10002 = var1 + var2;
      int var10003 = cw >> 1;
      int var14 = (cx >> 1) + -20 + 0;
      int var13 = var10003;
      int var12 = var10002;
      Graphics var11 = b;
      var10000.a(var11, var12, var13, var14, 0, 0, 0);
      if (aY == -1 || (aY == 99 || aY == be) && (var0 == 99 || var0 == be)) {
         aY = var0;
      }

      int var3 = a.a(17, d.g);
      String var4 = d(167);
      h var28;
      (var28 = a[3]).d = false;
      b.setColor(16777215);
      if (var3 > 90) {
         String var5 = null;
         if (d.g == 0) {
            var5 = a(d(570));
         } else {
            var5 = a(d(563));
         }

         if (var4 != null) {
            var5 = var5 + var4;
         }

         var10000 = a[3];
         String var33 = var5;
         var10000.a(var33, null);
         a(3, 3, var5, 8, 92, 36);
      } else {
         int var39;
         String var76 = a(d(var39 = 563 + var3));
         if (var4 != null) {
            var76 = var76 + var4;
         }

         var10000 = a[3];
         String var35 = var76;
         var10000.a(var35, null);
         a(3, 3, var76, 8, 92, 36);
      }

      h var30;
      (var30 = a[1]).d = false;
      if (aW == 0) {
         b(b, 8, 108, 164, 138);
         if (c != null) {
            c = false;
            String var79 = a(a[1], c, cw - 50);
            a(1, 0, var79, (cw >> 1) - 0, 155, 3);
         }

         int var50 = cx;
         int var49 = cw;
         b(b, 0, 0, var49, var50);
         if (a.b() > 0) {
            g var87 = a[9];
            int var10001 = cw - 16;
            int var65 = cx - 10 - 0;
            int var64 = var10001;
            g var63 = var87;
            var87.a = var64;
            var63.b = var65;
            a[9].a(7);
            a[9].b();
            a[9].a(0);
         }

         if (aO <= 0 && (System.currentTimeMillis() & 256L) != 0L && !Z) {
            a(1, 0, d(38), cw >> 1, 199, 3);
         }

         an = false;
      } else if (aW != 1) {
         if (aW == 2) {
            b.setColor(0);
            int var6 = aK;
            int var8 = 0;
            int var53 = cw;
            b(b, 0, 95, var53, 93);
            if (G != null) {
               for (int var9 = 0; var9 < a.b(); var9++) {
                  String var77 = a(b(G[H[var9]]));
                  var77 = a(a[1], var77, cw - 15 - 25);
                  a(a[1], var77);
                  var8 = h.f;
                  if (var9 == aV) {
                     int var42 = 8836863;
                     b.setColor(var42);
                     int var83 = var6 - 3;
                     int var62 = var8 + 5;
                     int var60 = var83;
                     c(b, 8, var60, 164, var62);
                     a(1, 1, var77, 25, var6, 20);
                     var10000 = a[9];
                     int var20 = var6 + 5 - 3;
                     Graphics var17 = b;
                     var10000.a(var17, 10, 15, var20, 0, 0, 0);
                  } else {
                     a(1, 0, var77, 25, var6, 20);
                     var10000 = a[9];
                     int var26 = var6 + 5 - 3;
                     Graphics var23 = b;
                     var10000.a(var23, 11, 15, var26, 0, 0, 0);
                  }

                  var6 += var8 + 6;
               }
            }

            int var58 = cx;
            int var57 = cw;
            b(b, 0, 0, var57, var58);
            if (H) {
               f(32, 94, 149, 94);
               f(32, 188, 149, 188);
               if (aV > 0) {
                  g var66;
                  (var66 = a[9]).a = 167;
                  var66.b = 93;
                  a[9].a(3);
                  a[9].b();
                  a[9].a(0);
               }

               if (aV < a.b() - 1) {
                  g var69;
                  (var69 = a[9]).a = 167;
                  var69.b = 193;
                  a[9].b();
               }
            }

            g var86 = a[9];
            int var74 = cx - 10;
            g var72 = var86;
            var86.a = 16;
            var72.b = var74;
            a[9].a(5);
            a[9].b();
            a[9].a(0);
            c = false;
            an = false;
         }
      }
   }

   private static void R() {
      if (aR >= 0) {
         aR = aR + cz;
      }

      if (aR > 800) {
         if (d.length() > 0) {
            aQ += 32;
         }

         d = d + (char)aQ;
         c = d(1721) + d;
         a(a[2], c, 158, 69);

         try {
            a(h.a, 0, c, 0, 1000);
         } catch (Exception var15) {
         }

         aE = 69 / (a[2].h + a[2].g);
         aC = (c[0] - 1) / aE + 1;
         aD = 0;
         aQ = -1;
         aR = -1;
      }

      int var0;
      if ((var0 = p()) == 18 || var0 == 19 || var0 >= 8 && var0 <= 15) {
         if (J) {
            J = false;
            d = "";
         }

         if (var0 != 18) {
            if (var0 == 19) {
               if (aQ != -1) {
                  aQ = -1;
               } else if (d.length() > 0) {
                  d = d.substring(0, d.length() - 1);
               }

               c = d(1721) + d;
               a(a[2], c, 158, 69);

               try {
                  a(h.a, 0, c, 0, 1000);
               } catch (Exception var10) {
               }

               aE = 69 / (a[2].h + a[2].g);
               aC = (c[0] - 1) / aE + 1;
               aD = 0;
               Z = aH;
               aR = -1;
            } else if (d.length() >= 8) {
               aQ = -1;
               aR = -1;
            } else {
               int var1 = 0;
               switch (var0) {
                  case 13:
                     var1 = 80;
                     break;
                  case 14:
                     var1 = 84;
                     break;
                  case 15:
                     var1 = 87;
                     break;
                  default:
                     var1 = (var0 - 8) * 3 + 65;
               }

               if (aQ == -1) {
                  aQ = var1;
                  aR = 0;
                  c = d(1721) + d;
                  a(a[2], c);
                  boolean var19 = false;
                  if (d.length() > 0) {
                     var1 += 32;
                  }

                  c = c + "\\^" + (char)var1 + "\\^";
                  a(a[2], c, 158, 69);

                  try {
                     a(h.a, 0, c, 0, 1000);
                  } catch (Exception var11) {
                  }

                  aE = 69 / (a[2].h + a[2].g);
                  aC = (c[0] - 1) / aE + 1;
                  aD = 0;
               } else if (aQ >= var1 && aQ < var1 + (var0 != 13 && var0 != 15 ? 3 : 4)) {
                  aR = 0;
                  aQ++;
                  if (aQ >= var1 + (var0 != 13 && var0 != 15 ? 3 : 4)) {
                     aQ = var1;
                  }

                  c = d(1721) + d;
                  a(a[2], c);
                  boolean var18 = false;
                  var1 = aQ;
                  if (d.length() > 0) {
                     var1 += 32;
                  }

                  c = c + "\\^" + (char)var1 + "\\^";
                  a(a[2], c, 158, 69);

                  try {
                     a(h.a, 0, c, 0, 1000);
                  } catch (Exception var12) {
                  }

                  aE = 69 / (a[2].h + a[2].g);
                  aC = (c[0] - 1) / aE + 1;
                  aD = 0;
               } else {
                  if (d.length() > 0) {
                     aQ += 32;
                  }

                  d = d + (char)aQ;
                  aQ = var1;
                  aR = 0;
                  if (d.length() >= 8) {
                     aQ = -1;
                     aR = -1;
                     c = d(1721) + d;
                     a(a[2], c, 158, 69);

                     try {
                        a(h.a, 0, c, 0, 1000);
                     } catch (Exception var13) {
                     }

                     aE = 69 / (a[2].h + a[2].g);
                     aC = (c[0] - 1) / aE + 1;
                     aD = 0;
                  } else {
                     c = d(1721) + d;
                     a(a[2], c);
                     boolean var2 = false;
                     if (d.length() > 0) {
                        var1 += 32;
                     }

                     c = c + "\\^" + (char)var1 + "\\^";
                     a(a[2], c, 158, 69);

                     try {
                        a(h.a, 0, c, 0, 1000);
                     } catch (Exception var14) {
                     }

                     aE = 69 / (a[2].h + a[2].g);
                     aC = (c[0] - 1) / aE + 1;
                     aD = 0;
                  }
               }
            }
         }
      }
   }

   private static void S() {
      for (int var0 = 0; var0 < 3; var0++) {
         if (f[var0][0] > 0) {
            for (int var1 = 0; var1 < 5; var1++) {
               int var2 = 2;
               if (var1 > 0) {
                  var2 = 6 + 3 * (var1 - 1);
               }

               if (f[var0][var2] > 0) {
                  int var3;
                  if ((var3 = f[var0][var2 + 2]) == ck) {
                     f[var0][18 + (var1 << 1) + 0] = f[var0][var2 + 0];
                     f[var0][18 + (var1 << 1) + 1] = f[var0][var2 + 1];
                  } else {
                     int var4 = 0;
                     int var5 = 0;
                     int var6 = 0;
                     d var7 = d.a[1];

                     while (var7 != null) {
                        if (var7.G != 56) {
                           var7 = var7.b;
                        } else if (var7.e[8] != 1) {
                           var7 = var7.b;
                        } else {
                           if (var7.e[3] != var3 && (var3 != 2 || var7.e[3] != 1)) {
                              if (var7.e[3] == 5) {
                                 var6 = var7.H;
                              } else {
                                 var5 = var7.H;
                              }
                           } else {
                              var4 = var7.H;
                           }

                           var7 = var7.b;
                        }
                     }

                     if (var4 == 0) {
                        var4 = var6;
                     }

                     if (var4 == 0) {
                        var4 = var5;
                     }

                     if (var4 != 0) {
                        var7 = d.a(var4);
                        int var8 = 0;
                        if (ck == 5 || ck == 8) {
                           var8 = var7.e[2];
                        }

                        f[var0][18 + (var1 << 1) + 0] = a(var7.R) + (var7.e[1] >> 1);
                        f[var0][18 + (var1 << 1) + 1] = var8 + a(var7.Q) + (var7.e[2] >> 1);
                     }
                  }
               }
            }
         }
      }
   }

   private static void T() {
      if (!aD) {
         T = true;
      }

      U = false;
      B();
      aF = false;
      bR = -cw;
      bQ = 0;
      d.S = cw + 50;
      d.T = 290;
      int var7 = d.T;
      int var6 = d.S;
      g var5 = d.a;
      d.a.a = var6;
      var5.b = var7;
      g var8 = d.a;
      d.a.a.o = d.e[1];
      a[20].a(63, 1);
      ag = false;
      a[2].c(0);
      a[2].c(0);
      i = d(99);
      String var0;
      if ((var0 = a.getAppProperty("MIDlet-Version")) == null) {
         var0 = "0.0.1";
      }

      if (var0.equals("")) {
         var0 = "0.0.1";
      }

      i = a(i, var0);
      a(a[2], i, cw - 20, 9999);
      h var10000 = a[2];
      String var3 = i;
      var10000.a(var3, null);
      h = cx - 32;
      a(-1, 5, false);

      for (int var1 = 0; var1 < a.length; var1++) {
         a[var1] = null;
      }

      a = null;
      F = null;

      for (int var10 = 4; var10 < 40; var10++) {
         if (k(var10)) {
            aa(var10);
         }
      }

      for (int var11 = 0; var11 < T[ck]; var11++) {
         g.d(var11);
      }

      try {
         System.gc();
      } catch (Exception var9) {
         System.gc();
      }

      aC();
      p = true;
   }

   private static void U() {
      if (f == null) {
         f = new int[3][28];
      }

      for (int var0 = 0; var0 < 3; var0++) {
         f[var0][0] = -1;
      }

      aw = 0;
      ax = -1;
   }

   private static void V() {
      d.a.b(cz);
      int var0 = 0;
      byte var1 = 2;
      if (bQ > 0) {
         a[20].b(cz);
      }

      if (!ag) {
         if ((var0 = b()) == 18 || var0 == 5 || var0 == 11) {
            ag = true;
            aD();
            p = false;
         } else if (var0 == 14 || var0 == 2) {
            var1 = 4;
         }

         h -= var1;
         h var10000 = a[2];
         String var5 = i;
         var10000.a(var5, null);
         if (R) {
            ag = true;
            aD();
            p = false;
         }

         bo -= var1;
      } else {
         switch (bQ) {
            case 0:
               h var2;
               (var2 = a[3]).h = 6;
               a(-1, -1, false);
               bR = bR + (cz * 160 >> 10);
               if (bR >= 0) {
                  bR = 0;
                  bQ = 1;
                  d.a.a(6, -1);
                  return;
               }
               break;
            case 1:
               d.S = d.S - (cz * 75 >> 10);
               if (d.S <= -50) {
                  d.a.a(7, -1);
                  switch (d.Z) {
                     case 3:
                     case 4:
                        R = a(1, 4);
                        break;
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
                     case 20:
                        R = a(4, 6);
                        break;
                     default:
                        R = 0;
                  }

                  d.T = 197 - 24 * R;
                  bQ = 2;
                  return;
               }
               break;
            case 2:
               d.S = d.S + (cz * 75 >> 10);
               if (d.S >= 18 + (5 - R) * 40) {
                  d.a.a(37, -1);
                  bQ = 3;
                  return;
               }
               break;
            case 3:
               a(-1, 4, false);
               bQ = 4;
               return;
            case 4:
               if ((var0 = b()) == 18 || var0 == 5 || var0 == 11) {
                  a[3].a();
                  B();
                  f = 2;
                  g = 25;
                  a(4);
               }
         }
      }
   }

   private static void a(byte[] var0) {
      int var14 = 0;
      T = 0;
      var14++;
      S = var0[0] & 255;
      a = new short[S];
      d = new byte[S];

      for (int var2 = 0; var2 < S; var2++) {
         a[var2] = (short)((var0[var14 + 1] & 255) << 8 | var0[var14] & 0xFF);
         var14 += 2;
         d[var2] = var0[var14++];
         T = T + d[var2];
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
      e = var0;
      int var15 = 0;

      for (int var3 = 0; var3 < S; var3++) {
         for (int var4 = 0; var4 < d[var3]; var4++) {
            b[var15] = (short)var14;
            byte var5 = var0[var14];
            t[var15] = var5;
            f[var15] = var0[var14 + 1];
            var14 += 2;
            if (var5 == 2 || var5 == 3) {
               var14 += 2;
            }

            int var6 = (var0[var14 + 1] & 255) << 8 | var0[var14] & 255;
            var14 += 2;

            for (int var7 = 0; var7 < var6; var7++) {
               var14 += 2;
               byte var8 = var0[var14++];

               for (int var9 = 0; var9 < var8; var9++) {
                  byte var10;
                  switch (var10 = var0[var14++]) {
                     case 11:
                        var14 += 4;
                        break;
                     case 12:
                        var14 += 4;
                        break;
                     case 13:
                        var14 += 5;
                     case 14:
                     case 15:
                     case 16:
                     case 17:
                     case 18:
                     case 19:
                     case 20:
                     case 25:
                     case 26:
                     case 27:
                     case 28:
                     case 29:
                     case 30:
                     case 33:
                     case 40:
                     case 45:
                     case 46:
                     case 47:
                     case 48:
                     case 49:
                     case 51:
                     case 52:
                     case 53:
                     case 54:
                     case 55:
                     case 56:
                     case 57:
                     case 58:
                     case 59:
                     default:
                        break;
                     case 21:
                        var14 += 4;
                        break;
                     case 22:
                        var14++;
                        break;
                     case 23:
                        var14 += 4;
                        break;
                     case 24:
                        var14 += 4;
                        break;
                     case 31:
                        var14 += 4;
                        break;
                     case 32:
                        var14 += 2;
                        break;
                     case 34:
                        var14 += 4;
                        break;
                     case 35:
                        var14 += 6;
                        break;
                     case 36:
                        var14 += 8;
                        break;
                     case 37:
                        var14 += 2;
                        break;
                     case 38:
                        var14 += 4;
                        break;
                     case 39:
                        var14 += 6;
                        break;
                     case 41:
                        var14 += 4;
                        break;
                     case 42:
                        var14++;
                        break;
                     case 43:
                        var14 += 4;
                        break;
                     case 44:
                        var14 += 4;
                        break;
                     case 50:
                        var14 += 4;
                        break;
                     case 60:
                        var14 += 6;
                        break;
                     case 61:
                        var14 += 6;
                        break;
                     case 62:
                        var14 += 2;
                        break;
                     case 63:
                        var14 += 8;
                        break;
                     case 64:
                        var14 += 2;
                        break;
                     case 65:
                        var14 += 6;
                        break;
                     case 66:
                        var14 += 6;
                  }
               }
            }

            var15++;
         }
      }

      b[T] = (short)var14;
   }

   private static void d(int var0, boolean var1) {
      j(var0);
      a[var0] = true;
      s[var0] = -1;
      u[var0] = -1;
      w[var0] = b[var0 + 1];
      x[var0] = 0;
      y[var0] = 0;
      int var2 = b[var0] + 2;
      switch (t[var0]) {
         case 1:
            d var6;
            (var6 = new d()).H = -1;
            c.b(var6);
            break;
         case 2:
            int var3 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
            var2 += 2;
            d var4;
            if ((var4 = d.a(var3)) != null) {
               a[var0] = var4;
               if (var4.G == 4) {
                  a(var4, 1);
               }
            }
         case 3:
      }

      var2 += 2;
      v[var0] = var2;
      if (var1) {
         f[var0] = (byte)(f[var0] | 2);
      } else {
         f[var0] = (byte)(f[var0] & -3);
      }
   }

   private static int f(int var0) {
      byte var1 = 0;
      int var2 = 0;

      for (int var3 = 0; var3 < S; var3++) {
         if (a[var3] != var0) {
            var1 += d[var3];
         } else {
            byte var4 = d[var3];

            for (int var5 = 0; var5 < var4; var5++) {
               int var6 = var1 + var5;
               int var7 = b[var6] + 2;
               int var8;
               if ((var8 = t[var6]) == 3 || var8 == 2) {
                  var7 += 2;
               }

               int var9 = (e[var7 + 1] & 255) << 8 | e[var7] & 255;
               if (var2 < var9) {
                  var2 = var9;
               }
            }
         }
      }

      return var2;
   }

   private static void j(int var0) {
      a[var0] = false;
      d var1;
      if ((var1 = a[var0]) != null) {
         var1.a(23, -1);
      }

      a[var0] = null;
      b[var0] = null;
   }

   private static void k(int var0) {
      f[var0] = (byte)(f[var0] & -3);
   }

   private static boolean c(int var0, int var1) {
      for (int var2 = 0; var2 < S; var2++) {
         if (a[var2] == var0) {
            g(var2, var1);
            return true;
         }
      }

      return false;
   }

   private static boolean d(int var0) {
      for (int var1 = 0; var1 < S; var1++) {
         if (a[var1] == var0) {
            l(var1);
            return true;
         }
      }

      return false;
   }

   private static void g(int var0, int var1) {
      byte var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         var2 += d[var3];
      }

      V = var2;
      U = d[var0];

      for (int var4 = 0; var4 < U; var4++) {
         switch (var1) {
            case 0:
               j(V + var4);
               break;
            case 1:
               a[V + var4] = false;
               break;
            case 2:
               a[V + var4] = true;
         }
      }
   }

   private static void l(int var0) {
      byte var1 = 0;

      for (int var2 = 0; var2 < var0; var2++) {
         var1 += d[var2];
      }

      for (int var3 = 0; var3 < d[var0]; var3++) {
         k(var1 + var3);
      }
   }

   private static boolean a(int var0, boolean var1) {
      y = var1;

      for (int var2 = 0; var2 < S; var2++) {
         if (a[var2] == var0) {
            m(var2);
            return true;
         }
      }

      return false;
   }

   private static void m(int var0) {
      ch++;
      if (!G) {
         c(2);
      }

      byte var1 = 0;

      for (int var2 = 0; var2 < var0; var2++) {
         var1 += d[var2];
      }

      V = var1;
      U = d[var0];

      for (int var3 = 0; var3 < U; var3++) {
         d(V + var3, false);
      }
   }

   private static void e(int var0, boolean var1) {
      for (int var2 = 0; var2 < S; var2++) {
         if (a[var2] == var0) {
            f(var2, var1);
            return;
         }
      }
   }

   private static void f(int var0, boolean var1) {
      byte var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         var2 += d[var3];
      }

      for (int var4 = 0; var4 < d[var0]; var4++) {
         d(var2 + var4, var1);
      }
   }

   private static void W() {
      d.a(23, -1);
      c.b(d);

      for (int var0 = 0; var0 < U; var0++) {
         j(V + var0);
      }

      if (!G) {
         c(3);
      }
   }

   private static boolean e(int var0) {
      if (v[var0] == -1) {
         return true;
      }

      s[var0]++;
      int var1 = (e[v[var0] + 1] & 255) << 8 | e[v[var0]] & 255;
      if (s[var0] == var1) {
         int var2 = v[var0] + 2;
         int var3 = e[var2++] & 255;

         for (int var4 = 0; var4 < var3; var4++) {
            switch (e[var2++] & 0xFF) {
               case 11:
                  aq = false;
                  int var82 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var88 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;

                  for (int var113 = 0; var113 < T[ck]; var113++) {
                     g.a(var113, var82, var88 + 30);
                  }

                  if (c.a.H != -1) {
                     d var114;
                     (var114 = new d()).H = -1;
                     c.b(var114);
                  }

                  int var13;
                  c.a.R = (var13 = var82 + (cw >> 1)) << 8;
                  int var14;
                  c.a.Q = (var14 = var88 + (cx >> 1)) << 8;
                  d.f();
                  aw = true;
                  break;
               case 12:
                  aq = false;
                  var2 += 2;
                  var2 += 2;
                  break;
               case 13:
                  int var100 = e[var2++] & 255;
                  c.b(a[var100]);
                  aq = true;
                  var2 += 2;
                  var2 += 2;
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               case 33:
               case 40:
               case 45:
               case 46:
               case 47:
               case 48:
               case 49:
               case 51:
               case 52:
               case 53:
               case 54:
               case 55:
               case 56:
               case 57:
               case 58:
               case 59:
               default:
                  break;
               case 21:
                  if (a[var0].G == 16 || a[var0].G == 17 || a[var0].G == 6) {
                     c(a[var0]);
                  }

                  int var81 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var87 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a[var0].R = var81 << 8;
                  a[var0].Q = var87 << 8;
                  d.a(a[var0]);
                  if (a[var0].G == 16 || a[var0].G == 17 || a[var0].G == 6) {
                     b(a[var0]);
                  }
                  break;
               case 22:
                  int var99 = e[var2++] & 255;
                  if (a[var0].G == 4) {
                     a[var0].e[13] = 0;
                  }

                  a[var0].a.a(var99, -1);
                  a[var0].M = var99;
                  break;
               case 23:
                  int var98 = (e[var2 + 3] & 255) << 24 | (e[var2 + 2] & 255) << 16 | (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 4;
                  if ((var98 & 8388608) != 0) {
                     a[var0].g = true;
                  }

                  a[var0].W = var98;
                  break;
               case 24:
                  int var97 = (e[var2 + 3] & 255) << 24 | (e[var2 + 2] & 255) << 16 | (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 4;
                  if ((var97 & 8388608) != 0) {
                     a[var0].g = false;
                  }

                  a[var0].W &= ~var97;
                  break;
               case 31:
                  var2 += 2;
                  var2 += 2;
                  break;
               case 32:
                  var2 += 2;
                  break;
               case 34:
                  int var112 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var96 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  c(var112, var96, -1, -1);
                  break;
               case 35:
                  int var111 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var123 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var130 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  c(var111, var123, var130, -1);
                  break;
               case 36:
                  int var110 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var122 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var129 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var131 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  c(var110, var122, var129, var131);
                  break;
               case 37:
                  int var95 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(var95, -1, -1, -1, -1);
                  break;
               case 38:
                  int var109 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var121 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(var109, var121, -1, -1, -1);
                  break;
               case 39:
                  int var108 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var120 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var128 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(var108, var120, var128, -1, -1);
                  break;
               case 41:
                  int var6 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var7 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  b[var0].R = var6 << 8;
                  b[var0].Q = var7 << 8;
                  break;
               case 42:
                  int var94 = e[var2++] & 255;
                  b[var0].a.a(var94, -1);
                  b[var0].M = var94;
                  break;
               case 43:
                  int var93 = (e[var2 + 3] & 255) << 24 | (e[var2 + 2] & 255) << 16 | (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 4;
                  if ((var93 & 8388608) != 0) {
                     b[var0].g = true;
                  } else {
                     b[var0].W |= var93;
                  }
                  break;
               case 44:
                  int var8 = (e[var2 + 3] & 255) << 24 | (e[var2 + 2] & 255) << 16 | (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 4;
                  if ((var8 & 8388608) != 0) {
                     b[var0].g = false;
                  } else {
                     b[var0].W &= ~var8;
                  }
                  break;
               case 50:
                  int var107 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var119 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(100, var107, var119, -1, -1);
                  break;
               case 60:
                  int var106 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var118 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var127 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  bf = 3;
                  aL = 6;
                  aM = 158;
                  H = false;
                  a(103, var106, var118, var127, -1);
                  break;
               case 61:
                  int var105 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var117 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var126 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(104, var105, var117, var126, -1);
                  break;
               case 62:
                  int var104 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(105, var104, -1, -1, -1);
                  break;
               case 63:
                  int var103 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var116 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var125 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var12 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(var103, var116, var125, var12, -1);
                  break;
               case 64:
                  int var102 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(108, var102, -1, -1, -1);
                  break;
               case 65:
                  int var101 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var115 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var124 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(110, var101, var115, var124, -1);
                  break;
               case 66:
                  int var9 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var10 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  int var11 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
                  var2 += 2;
                  a(111, var9, var10, var11, -1);
            }
         }

         x[var0] = 0;
         y[var0] = 0;
         u[var0] = v[var0];
         if (var2 >= w[var0]) {
            v[var0] = -1;
         } else {
            v[var0] = var2;
            int var80 = s[var0];
            int var5 = (e[var2 + 1] & 255) << 8 | e[var2] & 255;
            switch (t[var0]) {
               case 1:
                  if (e[var2 + 3] == 11) {
                     int var85 = (e[var2 + 4 + 1] & 255) << 8 | e[var2 + 4] & 255;
                     int var91 = (e[var2 + 6 + 1] & 255) << 8 | e[var2 + 6] & 255;
                     int var19;
                     int var20;
                     x[var0] = b((var19 = var85 - g.a[0][12]) << 8, (var20 = var5 - var80) << 8);
                     int var22;
                     y[var0] = b(var91 - g.b(0) << 8, (var22 = var5 - var80) << 8);
                  } else if (e[var2 + 3] == 12) {
                     int var86 = g.a[0][12] + ce / 2;
                     int var92 = g.b(0) + cf / 2;
                     int var23;
                     int var24;
                     x[var0] = b((var23 = var86 - g.a[0][12]) << 8, (var24 = var5 - var80) << 8);
                     int var26;
                     y[var0] = b(var92 - g.b(0) << 8, (var26 = var5 - var80) << 8);
                  }
                  break;
               case 2:
                  if (e[var2 + 3] == 21) {
                     int var84 = (e[var2 + 4 + 1] & 255) << 8 | e[var2 + 4] & 255;
                     int var90 = (e[var2 + 6 + 1] & 255) << 8 | e[var2 + 6] & 255;
                     int var137 = var84 << 8;
                     int var40 = a[var0].R;
                     int var28;
                     x[var0] = b(var137 - var40, (var28 = var5 - var80) << 8);
                     var137 = var90 << 8;
                     int var42 = a[var0].Q;
                     int var30;
                     y[var0] = b(var137 - var42, (var30 = var5 - var80) << 8);
                  }
                  break;
               case 3:
                  if (e[var2 + 3] == 41) {
                     int var83 = (e[var2 + 4 + 1] & 255) << 8 | e[var2 + 4] & 255;
                     int var89 = (e[var2 + 6 + 1] & 255) << 8 | e[var2 + 6] & 255;
                     int var10002 = var83 << 8;
                     int var44 = b[var0].R;
                     int var32;
                     x[var0] = b(var10002 - var44, (var32 = var5 - var80) << 8);
                     var10002 = var89 << 8;
                     int var46 = b[var0].Q;
                     int var34;
                     y[var0] = b(var10002 - var46, (var34 = var5 - var80) << 8);
                  }
            }
         }
      } else if ((f[var0] & 1) != 0) {
         switch (t[var0]) {
            case 1:
               if (!aq) {
                  int var36;
                  c.a.R = (g.a[0][12] << 8) + ((var36 = cw >> 1) << 8) + x[var0];
                  int var38;
                  c.a.Q = (g.b(0) << 8) + ((var38 = cx >> 1) << 8) + y[var0];
               }

               d.f();
               aw = true;
               break;
            case 2:
               if (a[var0].G == 16) {
                  c(a[var0]);
               }

               a[var0].R = a[var0].R + x[var0];
               a[var0].Q = a[var0].Q + y[var0];
               a[var0].k();
               if (a[var0].G == 16) {
                  b(a[var0]);
               }
               break;
            case 3:
               b[var0].R = b[var0].R + x[var0];
               b[var0].Q = b[var0].Q + y[var0];
         }
      }

      return false;
   }

   private static boolean b() {
      boolean var0 = true;
      aw = false;
      if (ah) {
         boolean var1 = false;

         do {
            var1 = true;

            for (int var2 = 0; var2 < U; var2++) {
               if (!e(V + var2)) {
                  var1 = false;
               }
            }

            if (var1 || !ah) {
               var0 = var1;
               break;
            }
         } while (ah && bL == 2 && !var1);
      } else {
         for (int var4 = 0; var4 < U; var4++) {
            var0 &= e(V + var4);
         }
      }

      if (!aw) {
         d.f();
      }

      return var0;
   }

   private static int[] a(int var0) {
      if (v != null && var0 != -1 && v[var0] != -1) {
         int var1 = (e[v[var0] + 1] & 255) << 8 | e[v[var0]] & 255;
         if (s[var0] + 1 != var1) {
            return null;
         }

         int var2 = v[var0] + 2;
         int var3;
         if ((var3 = e[var2++] & 255) < 1) {
            return null;
         }

         int[] var4 = new int[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            var4[var5] = e[var2++] & 255;
         }

         return var4;
      } else {
         return null;
      }
   }

   private static void X() {
      for (int var0 = 0; var0 < T; var0++) {
         if (a[var0] && (var0 < V || var0 >= V + U) && e(var0)) {
            if ((f[var0] & 2) != 0) {
               d(var0, true);
            } else {
               j(var0);
            }
         }
      }
   }

   private static void Y() {
      if (y && j(18)) {
         W();
         a(W, false);
      } else {
         if (b()) {
            W();
         }
      }
   }

   static void a(int var0, int var1, int var2, int var3, int var4) {
      switch (var0) {
         case 10:
         case 11:
         case 12:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
            c(var1, var0, -1, -1);
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 107:
         case 112:
         case 114:
         case 122:
         case 123:
         case 124:
         default:
            break;
         case 100:
            if (var1 == 0) {
               a(var2, false);
               return;
            }

            if (var1 == 1) {
               e(var2, false);
               return;
            }

            if (var1 == 2) {
               e(var2, true);
               return;
            }

            if (var1 >= 1000) {
               W = var1 % 1000;
               a(var2, true);
               return;
            }
            break;
         case 101:
            c(var1, var2);
            return;
         case 102:
            d(var1);
            return;
         case 103:
            ah = false;
            if (var1 == -1) {
               c = " ";
            } else if (var1 != -2) {
               c = a(var1);
               c = a(c);
               aL = 6;
               aM = 158;
            }

            if (var2 == 0) {
               if (d.b == -1) {
                  d.b = 0;
               }

               var2 = d.b;
               d.b = -1;
            }

            if (var2 == -2) {
               aF = d.H;
            } else {
               aF = var2;
            }

            f = d.a(var2, 1);
            if (f != null) {
               c(1);
               a[4].a(c[aG][f.b()], 1);
               if (var4 != -1) {
                  f.a.a(var4, -1);
                  return;
               }
            }
            break;
         case 104:
            return;
         case 105:
            return;
         case 106:
            return;
         case 108:
            if ((var1 = c[var1]) >= 0) {
               K();
               if (var2 == 1) {
                  c(var1, false);
                  return;
               }

               b(var1);
               return;
            }
            break;
         case 109:
            return;
         case 110:
            return;
         case 111:
            return;
         case 113:
            return;
         case 115:
            d var9;
            if ((var9 = d.a(var1, 1)) != null && var9.G == 4) {
               var9.e[10] = var2;
               var9.e[11] = var3;
               if (var4 == 0) {
                  var9.e(1);
               } else {
                  var9.e(2);
               }

               var9.e[15] = -1;
               return;
            }

            if (var9 != null && var9.G == 15) {
               var9.e[5] = var2;
               var9.e[6] = var3;
               d.a(6, var9);
               return;
            }
            break;
         case 116:
            if (!b(var1, false)) {
               d var8;
               if ((var8 = d.a(var1)) == null) {
                  a(var1, false);
                  return;
               }

               if (var8.G == 3) {
                  var8.y();
                  return;
               }

               if (var8.G == 5) {
                  var8.z();
                  return;
               }
            }
            break;
         case 117:
            q(var1);
            return;
         case 118:
            d.c(var1);
            return;
         case 119:
            d.d(var1);
            return;
         case 120:
            if (d.Y >= d.f[19]) {
               return;
            }

            aL = true;
            d.X = d.Y + var1;
            return;
         case 121:
            d var6;
            if ((var6 = d.a(var1 + 10000)) != null) {
               var6.e[6] = var2 == 0 ? 1 : 0;
               if (var2 == 0) {
                  var6.A();
                  return;
               }

               var6.B();
               var6.e[5] = 0;
               b(var6);
               return;
            }
            break;
         case 125:
            if (var1 == 0) {
               d.h = true;
               return;
            }

            d.h = false;
            return;
      }
   }

   private static void Z() {
      ch--;
      if (ch <= 0) {
         ch = 0;
         d.f();
         if (ch <= 0 && !G) {
            c(0);
            if (c.a.H == -1) {
               c.b(d);
            }
         }
      }
   }

   private static void c(int var0, int var1, int var2, int var3) {
      d var4;
      if ((var4 = d.a(var0)) != null) {
         var4.a(var1, var2);
      }
   }

   private static void aa() {
      n(0);
      af();
   }

   private static void n(int var0) {
      X = var0;
      if (X == 0) {
         if (c != null) {
            d.a(0, 0, 0, 30);
         }

         d.s();
         a = null;
         b = null;
         Y = 0;
         if (e != null) {
            e.g = true;
         }
      } else if (X == 1) {
         d.s();
         aa = 0;
         z = false;
         a = null;
         b = null;
         Y = 0;
         switch (f) {
            case 0:
            case 2:
            default:
               break;
            case 1:
            case 3:
            case 4:
               a[0].a(8 + a[b], 1);
         }
      } else if (X == 2) {
         d.a(0, 0, 0, 30);
         g var10000 = a[5];
         int var10001 = (cw >> 1) - 0;
         int var3 = cx >> 1;
         int var2 = var10001;
         g var1 = var10000;
         var10000.a = var2;
         var1.b = var3;
         var10000 = a[6];
         var10001 = cw >> 1;
         int var6 = cx >> 1;
         int var5 = var10001;
         g var4 = var10000;
         var10000.a = var5;
         var4.b = var6;
         var10000 = a[3];
         var10001 = cw >> 1;
         int var9 = cx >> 1;
         int var8 = var10001;
         g var7 = var10000;
         var10000.a = var8;
         var7.b = var9;
         aa = 1;
         z = false;
         e.g = false;
      } else if (X == 3) {
         d.s();
         d.a(0, 0, 0, 30);
         g var30 = a[5];
         int var38 = (cw >> 1) - 0;
         int var12 = cx >> 1;
         int var11 = var38;
         g var10 = var30;
         var30.a = var11;
         var10.b = var12;
         var30 = a[6];
         var38 = cw >> 1;
         int var15 = cx >> 1;
         int var14 = var38;
         g var13 = var30;
         var30.a = var14;
         var13.b = var15;
         Y = 0;
         aa = 1;
         z = false;
         e.g = true;
      } else if (X == 4) {
         d.a(0, 0, 0, 30);
         g var32 = a[7];
         int var40 = cw >> 1;
         int var18 = cx >> 1;
         int var17 = var40;
         g var16 = var32;
         var32.a = var17;
         var16.b = var18;
         var32 = a[8];
         var40 = cw >> 1;
         int var21 = cx >> 1;
         int var20 = var40;
         g var19 = var32;
         var32.a = var20;
         var19.b = var21;
         d.s();
         a = null;
         b = null;
         Y = 0;
         aa = 2;
         z = true;
         e.g = true;
      } else if (X == 5) {
         g var34 = a[7];
         int var42 = cw >> 1;
         int var24 = cx >> 1;
         int var23 = var42;
         g var22 = var34;
         var34.a = var23;
         var22.b = var24;
         var34 = a[8];
         var42 = cw >> 1;
         int var27 = cx >> 1;
         int var26 = var42;
         g var25 = var34;
         var34.a = var26;
         var25.b = var27;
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
      if (X != 0) {
         if (X == 1) {
            ab = h;
            ac = i;
         } else if (X == 2) {
            ae();
            ad();
            ag();
            if (a != null) {
               a[2].b(cz);
            }

            if (Y != 0) {
               a[3].b(cz);
            }

            int var0 = d.Z == 0 ? 0 : d.f[d.Z - 1];
            ab = d.Y - var0;
            ac = d.f[d.Z] - var0;
            a[10].b(cz);
            if (h != null && !Z && !S) {
               v();
            }
         } else if (X == 3) {
            ad();
            if (a != null) {
               a[2].b(cz);
            }

            if (Y != 0) {
               a[3].b(cz);
            }

            int var1 = d.Z == 0 ? 0 : d.f[d.Z - 1];
            ab = d.Y - var1;
            ac = d.f[d.Z] - var1;
            if (h != null && !Z) {
               v();
            }
         } else if (X == 4 || X == 5) {
            ab = d.ab;
            ac = d.ac;
            d.p();
         }
      }

      boolean var2 = false;
   }

   private static void ac() {
      if (X != 0 || aB) {
         if (X == 1) {
            l();
         } else if (X == 2) {
            if (!Z) {
               if (a != null) {
                  if (a.G != 4) {
                     if (a.G == 55) {
                        g var105 = a[2];
                        int var10001 = a(a.R) - g.a[0][12] + (a.e[3] >> 1);
                        int var82 = a(a.Q) - g.b(0) - 20;
                        int var81 = var10001;
                        g var80 = var105;
                        var105.a = var81;
                        var80.b = var82;
                     } else if (a.G == 16 || a.G == 17 || a.G == 26) {
                        g var104 = a[2];
                        int var85 = a.T - 20;
                        int var84 = a.S;
                        g var83 = var104;
                        var104.a = var84;
                        var83.b = var85;
                        a[2].b();
                     }
                  } else {
                     byte var97;
                     label66: {
                        var97 = 62;
                        g var93 = a.a;
                        if (a.a.d != 63) {
                           g var94 = a.a;
                           if (a.a.d != 64) {
                              break label66;
                           }
                        }

                        var97 = 35;
                     }

                     g var10000 = a[2];
                     int var79 = a.T - var97;
                     int var78 = a.S;
                     g var77 = var10000;
                     var10000.a = var78;
                     var77.b = var79;
                  }
               }

               if (Y != 0) {
                  h var106 = a[9];
                  int var12 = ag;
                  Graphics var10 = b;
                  var106.a(var10, 139, var12, 190, 0, 0, 0);
                  b.setColor(0);
                  int var71 = cw - ag;
                  int var69 = ag;
                  c(b, var69, 180, var71, 20);
                  int var60 = 16777215;
                  b.setColor(var60);
                  int var75 = cw - ag;
                  int var73 = ag;
                  c(b, var73, 181, var75, 18);
                  a(2, 0, b, ag, 190, 6);
               }

               int var98 = b.getClipX();
               int var101 = b.getClipY();
               int var2 = b.getClipWidth();
               int var103 = b.getClipHeight();
               b(b, 0, 0, 176, 104);
               ai();
               int var68 = var103;
               int var67 = var2;
               int var66 = var101;
               int var65 = var98;
               b(b, var65, var66, var67, var68);
               if (h != null) {
                  G();
               }
            }

            int var99 = a[5].a;
            int var102 = a[5].b + 13 + 7;
            int var19 = var102 + 0;
            int var18 = var99;
            Graphics var16 = b;
            g var86;
            (var86 = a[5]).a.a(var16, 67, var18, var19, 0, 0, 0);
            h(l(), var102);
            d.t();
         } else {
            if (X == 3) {
               int var0 = a[5].a;
               int var1 = a[5].b + 13 + 7;
               int var25 = var1 + 0;
               int var24 = var0;
               Graphics var22 = b;
               g var87;
               (var87 = a[5]).a.a(var22, 67, var24, var25, 0, 0, 0);
               h(l(), var1);
               if (h != null && !Z) {
                  G();
                  return;
               }
            } else if (X == 4 || X == 5) {
               int var96 = a[7].a;
               int var100 = a[7].b + 13;
               int var57 = d.ad;
               int var3 = a((d.ad << 8) / ac * af);
               int var31 = var100 + 0 - 0;
               int var30 = var96;
               Graphics var28 = b;
               g var88;
               (var88 = a[7]).a.a(var28, 103, var30, var31, 0, 0, 0);
               int var37 = var100 + 0;
               int var36 = var96;
               Graphics var34 = b;
               g var89;
               (var89 = a[7]).a.a(var34, 104, var36, var37, 0, 0, 0);
               int var10002 = ad + var3;
               int var43 = var100 + 0;
               int var42 = var10002;
               Graphics var40 = b;
               g var90;
               (var90 = a[7]).a.a(var40, 106, var42, var43, 0, 0, 0);
               l();
               int var58 = ab;
               int var5 = a((ab << 8) / ac * af);
               var10002 = ad + var3 + 0;
               int var49 = var100 + 0 + 0;
               int var48 = var10002;
               Graphics var46 = b;
               g var91;
               (var91 = a[7]).a.a(var46, 105, var48, var49, 0, 0, 0);
               var10002 = ad + var5 + 0;
               int var55 = var100 + 10 + 0 + 0;
               int var54 = var10002;
               Graphics var52 = b;
               g var92;
               (var92 = a[6]).a.a(var52, 68, var54, var55, 0, 0, 0);
               if (f != null) {
                  a(1, 0, f, cw >> 1, 7, 3);
               }

               if (bd > 0) {
                  bd = bd - cz;
                  int var8 = 65 - 55 * bd / 1500;
                  if (bd > 0) {
                     a(3, 4, e, cw >> 1, var8, 17);
                  }

                  d = true;
                  cO &= -3553;
               }
            }
         }
      }
   }

   private static void ad() {
      if (Y == 0) {
         b = null;
      } else {
         if (Y == 1) {
            ah = ah + cz;
            int var1 = ah;
            ag = ag + a((ah << 8) / 400 * ai);
            if (ah > 400 || ag > cw) {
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
               ah = ah + cz;
               int var2 = ah;
               int var0 = a((ah << 8) / 100 * (ai - aj < 0 ? -(ai - aj) : ai - aj));
               if (ag > cw - ai) {
                  ag -= var0;
                  if (ah > 100 || ag < cw - ai) {
                     ag = cw - ai;
                     aj = ai;
                     return;
                  }
               } else if (ag < cw - ai) {
                  ag += var0;
                  if (ah > 100 || ag > cw - ai) {
                     ag = cw - ai;
                     aj = ai;
                     return;
                  }
               }
            } else if (a == null || a.G != 4) {
               Y = 1;
               ah = 0;
               return;
            }
         } else if (Y == 3) {
            ah = ah + cz;
            int var3 = ah;
            ag = ag - a((ah << 8) / 400 * ai);
            if (ah > 400 || ag < cw - ai) {
               ag = cw - ai;
               Y = 2;
            }
         }
      }
   }

   private static void ae() {
      if (d != null) {
         if (bL != 0 && Y != 0) {
            Y = 1;
         }

         b = a;
         a = null;

         for (int var0 = 0; var0 < 8; var0++) {
            if (d.b[var0] != null) {
               int var1 = d.a(var0);
               d var2 = d.b[var0];
               switch (var1) {
                  case 4:
                     if ((Y != 3 || a == null || a.G != 4) && (var0 >= d.z || d.a(d.z) == 56 || d.a(d, var2))) {
                        a = var2;
                        if (b != null && b.H == a.H && Y == 2) {
                           return;
                        }

                        a[2].a(25, -1);
                        g var10000 = a[2];
                        int var9 = a.T - 62;
                        int var8 = a.S;
                        g var7 = var10000;
                        var10000.a = var8;
                        var7.b = var9;
                        int var3 = 563 + a.N;
                        if (a.N > 13 && a.N < 34 && a.e[3] == 1) {
                           var3 += 36;
                        }

                        b = a(d(var3));
                        h var10 = a[2];
                        String var5 = b;
                        var10.a(var5, null);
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
                  case 6:
                  default:
                     break;
                  case 16:
                     if (var0 < d.z && d.a(d.z) != 56 && !d.a(d, var2)) {
                        break;
                     }

                     a = var2;
                     if (b != null && b.H == a.H) {
                        return;
                     }

                     a[2].a(27, -1);
                     if (Y == 2) {
                        Y = 1;
                     }

                     return;
                  case 17:
                     if (var0 < d.z && d.a(d.z) != 56 && !d.a(d, var2)) {
                        break;
                     }

                     a = var2;
                     if (b != null && b.H == a.H) {
                        return;
                     }

                     a[2].a(27, -1);
                     if (Y == 2) {
                        Y = 1;
                     }

                     return;
                  case 26:
                     a = var2;
                     if (b != null && b.H == a.H) {
                        return;
                     }

                     a[2].a(27, -1);
                     if (Y == 2) {
                        Y = 1;
                     }
                     break;
                  case 55:
                     a = var2;
                     if (b != null && b.H == a.H) {
                        return;
                     }

                     a[2].a(27, -1);
                     if (Y == 2) {
                        Y = 1;
                     }

                     return;
                  case 56:
                     a = var2;
                     if (b != null && b.H == a.H) {
                        return;
                     }

                     af();
                     a(0, a.S + (a.e[1] >> 1) + a.e[6], a.T + a.e[7], a.e[3], false);
                     a[3].a(43, -1);
                     return;
               }
            }
         }
      }
   }

   private static int l() {
      int var5 = ab;
      int var0;
      int var1;
      if ((var1 = a((var0 = (ab << 8) / ac) * af)) > 0) {
         for (int var2 = 0; var2 < 10; var2++) {
            if (!z) {
               int var6 = b[23 * aa + 3 + var2];
               b.setColor(var6);
            } else {
               int var3 = b[23 * aa + 3 + var2];
               int var4 = b[23 * aa + 13 + var2];
               int var7 = a(var3, var4, var0, 1);
               b.setColor(var7);
            }

            int var10000 = ad + 0;
            int var10001 = ae + var2 + 0;
            int var14 = var1;
            int var13 = var10001;
            int var12 = var10000;
            c(b, var12, var13, var14, 1);
         }
      }

      int var11 = cx;
      int var10 = cw;
      b(b, 0, 0, var10, var11);
      return ad + var1;
   }

   private static void af() {
      if (e == null) {
         e = new int[8][6];
      }

      for (int var0 = 0; var0 < 8; var0++) {
         o(var0);
      }
   }

   private static void o(int var0) {
      if (e != null && var0 >= 0 && var0 < 8) {
         e[var0][3] = 0;
         e[var0][0] = -1;
         e[var0][1] = -1;
         e[var0][2] = -1;
         e[var0][4] = -1;
         e[var0][5] = 0;
      }
   }

   private static void a(int var0, int var1, int var2, int var3, boolean var4) {
      e[var0][3] = 3;
      e[var0][0] = var1;
      e[var0][1] = var2;
      e[var0][2] = var3;
      h var10000 = a[2];
      String var6 = d(1109 + var3 - 1);
      var10000.a(var6, null);
      e[var0][4] = h.e + 8;
      e[var0][5] = 0;
      e[var0][0] = e[var0][0] + (e[var0][4] >> 1);
      if (var4) {
         e[var0][1] = e[var0][1] + -30;
      }
   }

   private static void ag() {
      if (a == null || a.G != 56 && a.G != 22) {
         ah();
      }

      for (int var0 = 0; var0 < 8; var0++) {
         if (e[var0][2] != -1) {
            if (a != null) {
               if (a.G == 56) {
                  e[var0][0] = a.S + (a.e[1] >> 1) + (e[var0][4] >> 1) + a.e[6];
                  e[var0][1] = a.T + a.e[7] + 20;
               } else if (a.G == 22) {
                  int[] var1 = a(a.R, a.Q, e[var0][2]);
                  e[var0][0] = a.S + var1[0] + (e[var0][4] >> 1);
                  e[var0][1] = a.T + var1[1] + -30;
               }
            }

            if (e[var0][3] == 0) {
               o(var0);
            } else if (e[var0][3] == 1) {
               if (e[var0][5] > 24) {
                  e[var0][5] = e[var0][5] - (350 * cz >> 10);
               } else {
                  e[var0][3] = 0;
               }
            } else if (e[var0][3] != 2 && e[var0][3] == 3) {
               a[3].a(43, -1);
               if (e[var0][5] >= e[var0][4]) {
                  e[var0][5] = e[var0][4];
                  e[var0][3] = 2;
               } else {
                  e[var0][5] = e[var0][5] + (350 * cz >> 10);
               }
            }
         }
      }
   }

   private static void ah() {
      for (int var0 = 0; var0 < 8; var0++) {
         if (e[var0][3] != 0 && e[var0][3] != 1) {
            e[var0][3] = 1;
         }
      }
   }

   private static void ai() {
      if (bL == 0) {
         for (int var0 = 0; var0 < 8; var0++) {
            if (e[var0][3] != 0) {
               if (e[var0][0] < e[var0][5]) {
                  e[var0][0] = e[var0][5] + 6;
               }

               if (e[var0][0] > cw) {
                  e[var0][0] = cw - 6;
               }

               h var10000 = a[9];
               int var10002 = e[var0][0] - e[var0][5];
               int var5 = e[var0][1];
               int var4 = var10002;
               Graphics var2 = b;
               var10000.a(var2, 139, var4, var5, 0, 0, 0);
               b.setColor(0);
               int var24 = e[var0][0] - e[var0][5];
               int var10001 = e[var0][1] - 10;
               int var18 = e[var0][5];
               int var17 = var10001;
               int var16 = var24;
               c(b, var16, var17, var18, 20);
               int var15 = 16777215;
               b.setColor(var15);
               int var25 = e[var0][0] - e[var0][5];
               var10001 = e[var0][1] - 9;
               int var22 = e[var0][5];
               int var21 = var10001;
               int var20 = var25;
               c(b, var20, var21, var22, 18);
               var10000 = a[9];
               var10002 = e[var0][0];
               int var11 = e[var0][1];
               int var10 = var10002;
               Graphics var8 = b;
               var10000.a(var8, 149, var10, var11, 0, 0, 0);
            }

            if (e[var0][3] == 2) {
               a(2, 0, d(1109 + e[var0][2] - 1), e[var0][0] - 4, e[var0][1], 10);
            }
         }
      }
   }

   private static int[] a(int var0, int var1, int var2) {
      int[] var3 = new int[2];
      int var4 = 0;
      int var5 = 0;
      d var6 = d.a[1];

      while (var6 != null) {
         if (var6.G != 56) {
            var6 = var6.b;
         } else if (var6.e[3] != var2) {
            var6 = var6.b;
         } else {
            var4 = var6.R;
            var5 = var6.Q;
            var6 = var6.b;
         }
      }

      int var7 = var4 - var0;
      int var8 = var5 - var1;
      var3[0] = var7 * 40 / ((var7 < 0 ? -var7 : var7) + (var8 < 0 ? -var8 : var8));
      var3[1] = var8 * 60 / ((var7 < 0 ? -var7 : var7) + (var8 < 0 ? -var8 : var8));
      return var3;
   }

   private static void h(int var0, int var1) {
      var0 = Math.max(var0, 12);
      int var10002 = var0 + 0;
      int var7 = var1;
      int var6 = var10002;
      Graphics var4 = b;
      g var20;
      (var20 = a[6]).a.a(var4, 68, var6, var7, 0, 0, 0);
      g var21;
      if (d.X != d.Y && (var21 = a[22]).a == null) {
         a[22].a(a[9]);
         a[22].a(64, 1);
         g var10000 = a[22];
         int var19 = ae + 5;
         int var18 = var0;
         g var17 = var10000;
         var10000.a = var18;
         var17.b = var19;
      }

      int var2 = d.Z;
      if (bL == 9) {
         var2++;
      }

      a[3].c(0);
      h var23 = a[3];
      String var24 = var2 + "";
      int var12 = cw + -5;
      String var11 = var24;
      Graphics var10 = b;
      var23.a(var10, var11, var12, 9, 17, true);
      if (bL != 9) {
         ;
      }
   }

   private static void b(byte[] var0) {
      K = new int[var0.length << 1];
      int var1 = 0;

      for (int var2 = 0; var2 < var0.length; var2++) {
         K[var1++] = var0[var2] >> 4 & 15;
         K[var1++] = var0[var2] & 15;
      }
   }

   private static void aj() {
      int var0 = g.a[0][2];
      int var1;
      h = new byte[((var1 = g.a[0][3]) + 1) * (var0 + 1)];
      int var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         for (int var4 = 0; var4 < var1; var4++) {
            byte[] var10000;
            int var10001;
            byte var10002;
            if ((var2 = g.a(0, var3, var4)) >= 255) {
               var10000 = h;
               var10001 = var4 * var0 + var3;
               var10002 = 0;
            } else {
               var10000 = h;
               var10001 = var4 * var0 + var3;
               var10002 = var2 >= 65535 ? 0 : a(K[var2]);
            }

            var10000[var10001] = var10002;
         }
      }

      g = h;
   }

   private static byte a(int var0) {
      switch (var0) {
         case 0:
            return 0;
         case 1:
         case 2:
         case 3:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
         default:
            return 0;
         case 4:
         case 5:
            return 8;
         case 8:
            return 9;
         case 12:
         case 13:
            return 1;
      }
   }

   static boolean b(int var0, int var1) {
      if (Y) {
         return false;
      } else if (var0 <= 0 || var0 >= g.a[0][2] || var1 <= 0 || var1 >= g.a[0][3]) {
         return true;
      } else if (var0 < g.a[0][2] && var0 >= 0 && var1 < g.a[0][3] && var1 >= 0) {
         int var2 = var0 + g.a[0][2] * var1;
         return (g[var2] & 7) != 0;
      } else {
         return false;
      }
   }

   static void a(d var0, int var1) {
      if (var0 != null && var0.G == 4 && var0.e[8] == 1) {
         int var2 = a(var0.R) / 12;
         int var3 = a(var0.Q) / 12;
         if (var2 >= 0 && var2 < g.a[0][2] && var3 >= 0 && var3 < g.a[0][3]) {
            int var4 = var2 + g.a[0][2] * var3;
            switch (var1) {
               case 0:
                  g[var4] = (byte)(g[var4] | 2);
                  return;
               case 1:
                  g[var4] = (byte)(g[var4] & -3);
            }
         }
      }
   }

   static void b(d var0) {
      if (var0 != null) {
         if (var0.G == 16 && var0.e[1] != 0 || var0.G == 17 && var0.e[0] != 0) {
            switch (var0.G) {
               case 6:
                  O[0] = var0.R;
                  O[1] = var0.Q;
                  O[2] = var0.R + 10;
                  O[3] = var0.Q + 15;
                  break;
               case 16:
                  if (var0.P != 100) {
                     return;
                  }

                  g var16 = var0.a;
                  var0.a.a.a(O, var0.e[0], 0, 0 - var0.e[4], 0);
                  break;
               case 17:
                  g var17 = var0.a;
                  var0.a.a.a(O, var0.a.a(), 0, 0, 0);
            }

            int var1 = O[0];
            int var2 = O[1];
            int var3 = O[2];
            int var4 = O[3];
            if (var3 - var1 > 0 && var4 - var2 > 0) {
               int var5 = (a(var0.R) + var1) / 12;
               int var6 = (a(var0.Q) + var2) / 12 + 1;
               int var7 = (a(var0.R) + var3) / 12;
               int var8 = (a(var0.Q) + var4) / 12;

               for (int var9 = 0; var9 < var7 - var5 + 1; var9++) {
                  for (int var10 = 0; var10 < var8 - var6 + 1; var10++) {
                     if (var5 + var9 >= 0 && var6 + var10 >= 0 && var5 + var9 < g.a[0][2] && var6 + var10 < g.a[0][3]) {
                        int var11 = var5 + var9 + g.a[0][2] * (var6 + var10);
                        g[var11] = (byte)(g[var11] | 4);
                     }
                  }
               }
            }
         }
      }
   }

   static void c(d var0) {
      if (var0 != null) {
         switch (var0.G) {
            case 16:
               if (var0.P != 100) {
                  return;
               }

               g var16 = var0.a;
               var0.a.a.a(O, var0.e[0], 0, 0 - var0.e[4], 0);
            case 6:
               O[0] = var0.R;
               O[1] = var0.Q;
               O[2] = var0.R + 10;
               O[3] = var0.Q + 15;
               break;
            case 17:
               g var17 = var0.a;
               var0.a.a.a(O, var0.a.a(), 0, 0, 0);
               break;
            default:
               return;
         }

         int var1 = O[0];
         int var2 = O[1];
         int var3 = O[2];
         int var4 = O[3];
         if (var3 - var1 > 0 && var4 - var2 > 0) {
            int var5 = (a(var0.R) + var1) / 12;
            int var6 = (a(var0.Q) + var2) / 12 + 2;
            int var7 = (a(var0.R) + var3) / 12;
            int var8 = (a(var0.Q) + var4) / 12;

            for (int var9 = 0; var9 < var7 - var5 + 1; var9++) {
               for (int var10 = 0; var10 < var8 - var6 + 1; var10++) {
                  if (var5 + var9 >= 0 && var6 + var10 >= 0 && var5 + var9 < g.a[0][2] && var6 + var10 < g.a[0][3]) {
                     int var11 = var5 + var9 + g.a[0][2] * (var6 + var10);
                     g[var11] = (byte)(g[var11] & -5);
                  }
               }
            }
         }
      }
   }

   public static boolean a(int[] var0, boolean var1) {
      return a(var0[0], var0[1], var0[2], var0[3], var1);
   }

   private static boolean a(int var0, int var1, int var2, int var3, boolean var4) {
      int var5 = g.a[0][12];
      int var6 = g.b(0);
      int var7 = (var0 + var5) / 12;
      int var8 = (var1 + var6 - 30) / 12;
      int var9 = (var2 + var5) / 12;
      int var10 = (var3 + var6 - 30) / 12;
      var7 = 0 > (g.a[0][2] - 1 < var7 ? g.a[0][2] - 1 : var7) ? 0 : (g.a[0][2] - 1 < var7 ? g.a[0][2] - 1 : var7);
      var8 = 0 > (g.a[0][3] - 1 < var8 ? g.a[0][3] - 1 : var8) ? 0 : (g.a[0][3] - 1 < var8 ? g.a[0][3] - 1 : var8);
      var9 = 0 > (g.a[0][2] - 1 < var9 ? g.a[0][2] - 1 : var9) ? 0 : (g.a[0][2] - 1 < var9 ? g.a[0][2] - 1 : var9);
      var10 = 0 > (g.a[0][3] - 1 < var10 ? g.a[0][3] - 1 : var10) ? 0 : (g.a[0][3] - 1 < var10 ? g.a[0][3] - 1 : var10);
      int var22 = g.a[0][2];
      if (var4) {
         d var23 = d.a[1];

         while (var23 != null) {
            if (var23.G != 19) {
               var23 = var23.b;
            } else {
               int var11 = (var23.S + var5) / 12;
               int var12 = (var23.T + var6 - 30) / 12;
               int var13 = (var23.S + var23.e[0] + var5) / 12;
               int var14 = (var23.T + var23.e[1] + var6 - 30) / 12;
               var11 = 0 > (g.a[0][2] - 1 < var11 ? g.a[0][2] - 1 : var11) ? 0 : (g.a[0][2] - 1 < var11 ? g.a[0][2] - 1 : var11);
               var12 = 0 > (g.a[0][3] - 1 < var12 ? g.a[0][3] - 1 : var12) ? 0 : (g.a[0][3] - 1 < var12 ? g.a[0][3] - 1 : var12);
               var13 = 0 > (g.a[0][2] - 1 < var13 ? g.a[0][2] - 1 : var13) ? 0 : (g.a[0][2] - 1 < var13 ? g.a[0][2] - 1 : var13);
               var14 = 0 > (g.a[0][3] - 1 < var14 ? g.a[0][3] - 1 : var14) ? 0 : (g.a[0][3] - 1 < var14 ? g.a[0][3] - 1 : var14);
               if (var7 <= var13 && var9 >= var11 && var8 <= var14 && var10 >= var12 && var10 <= var14 - 1) {
                  var7 = var7 > var11 ? var7 : var11;
                  var9 = var9 < var13 ? var9 : var13;
                  var8 = var8 > var12 ? var8 : var12;
                  var10 = var10 < var14 ? var10 : var14;
                  break;
               }

               var23 = var23.b;
            }
         }

         if (var23 == null) {
            return false;
         }
      }

      boolean var79 = false;

      for (int var27 = var8; var27 <= var10; var27++) {
         int var18 = var7 + var27 * var22;

         for (int var28 = var7; var28 <= var9; var28++) {
            byte var19 = 0;
            byte var20 = 0;
            int var21;
            if (((var21 = g.b(0, var28, var27)) & 1) != 0) {
               var19 = 12;
            }

            if ((var21 & 2) != 0) {
               var20 = 12;
            }

            if (var18 > g.length) {
               return false;
            }

            if ((g[var18] & 8) != 0 || var4) {
               if (var27 == var10) {
                  var79 = true;
               }

               try {
                  h var10000 = c;
                  Graphics var10001 = b;
                  int var10002 = g.a(0, var28, var27);
                  int var10003 = var28 * 12 - var5 + var19;
                  int var10004 = var27 * 12 - var6 + var20 + 30;
                  int var35 = var21;
                  int var34 = var10004;
                  int var33 = var10003;
                  int var32 = var10002;
                  Graphics var31 = var10001;
                  var10000.a(var31, var32, var33, var34, var35, 0, 0);
               } catch (Exception var70) {
               }
            }

            var18++;
         }
      }

      return var79;
   }

   private static boolean c() {
      int var0;
      if ((var0 = p()) == z[ak]) {
         ak++;
         if (ak == z.length) {
            ak = 0;
            bu = 16777215;
            bx = 0;
            h = "CHEATER! All Achievements unlocked!";
            return true;
         }
      } else if (var0 != -1) {
         ak = 0;
      }

      if (var0 == A[al] && b == 6) {
         al++;
         if (al == A.length) {
            al = 0;
            A = true;
            return true;
         }
      } else if (var0 != -1) {
         al = 0;
      }

      if (var0 == 7) {
         B = !B;
      }

      if (var0 == 9) {
         C = !C;
      }

      if (var0 == 13) {
         D = !D;
      }

      if (var0 == 17) {
         E = !E;
      }

      if (var0 == 16) {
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

   private static int a(byte[] var0, int var1) {
      boolean var2 = true;

      while (var2 && var1 < var0.length) {
         int var3 = a(var0, var1) & 255;
         var1++;
         if (var3 < 101) {
            var2 = false;
            var1--;
         } else {
            if (var3 == 101) {
               var1 += 2;
            }

            int var4 = a(var0, var1) & 255;
            var1++;
            switch (var3) {
               case 101:
                  an++;
                  var1 += var4;
                  break;
               case 129:
                  aB++;
                  ao += (var4 << 1) + 2;
                  var1 += var4 << 1;
                  break;
               case 154:
                  as++;
                  ao += (var4 << 1) + 2;
                  var1 += var4 << 1;
                  break;
               default:
                  ao += (var4 << 1) + 2;
                  var1 += var4 << 1;
            }
         }
      }

      return var1;
   }

   private static void al() {
      i = new byte[ao];
      D = new int[an];
      j = new byte[an];
      B = new int[an];
      a = new long[10];
      am = -1;
      ak();
   }

   private static void am() {
      i = null;
      D = null;
      j = null;
      a = null;
   }

   private static int b(byte[] var0, int var1) {
      return a(var0, var1, null, false);
   }

   private static int a(byte[] var0, int var1, int[] var2) {
      return a(var0, var1, var2, true);
   }

   private static int a(byte[] var0, int var1, int[] var2, boolean var3) {
      if (var0 != null) {
         boolean var4 = true;

         while (var4 && var1 < var0.length) {
            int var5 = a(var0, var1) & 255;
            var1++;
            if (var5 < 101) {
               var4 = false;
               var1--;
            } else {
               int var6 = 0;
               if (var5 == 101) {
                  var6 = a(var0, var1) & '\uffff';
                  if (aC) {
                     var6 += 10000;
                  }

                  var1 += 2;
               }

               int var7 = a(var0, var1) & 255;
               var1++;
               switch (var5) {
                  case 101:
                     if (var3) {
                        var2[an] = var6;
                        D[an] = ao;
                        j[an] = 0;
                        an++;
                     }

                     var1 += var7;
                     break;
                  case 129:
                     int var12 = 0;
                     if (var3) {
                        j[an - 1]++;
                        var12 = ao;
                        i[ao] = (byte)var5;
                        ao++;
                        i[ao] = (byte)var7;
                        ao++;
                     }

                     for (int var13 = 0; var13 < var7 << 1; var13++) {
                        if (var3) {
                           i[ao] = var0[var1];
                           ao++;
                        }

                        var1++;
                     }

                     if (var3) {
                        int var14 = aB * 8;
                        aB++;
                        E[var14 + 0] = a(i, var12 + 2 + 0);
                        E[var14 + 1] = a(i, var12 + 2 + 2);
                        E[var14 + 2] = a(i, var12 + 2 + 4);
                        E[var14 + 3] = a(i, var12 + 2 + 6);
                        E[var14 + 4] = a(i, var12 + 2 + 8);
                        E[var14 + 5] = a(i, var12 + 2 + 10);
                        E[var14 + 6] = a(i, var12 + 2 + 12);
                        E[var14 + 7] = a(i, var12 + 2 + 14);
                     }
                     break;
                  case 154:
                     int var11 = 0;
                     if (var3) {
                        j[an - 1]++;
                        var11 = ao;
                        i[ao] = (byte)var5;
                        ao++;
                        i[ao] = (byte)var7;
                        ao++;
                     }

                     for (int var9 = 0; var9 < var7 << 1; var9++) {
                        if (var3) {
                           i[ao] = var0[var1];
                           ao++;
                        }

                        var1++;
                     }

                     if (var3) {
                        a[as] = new m();
                        F[as] = a(i, var11 + 2 + 0);
                        a(i, var11 + 2 + 0, (short)as);
                        as++;
                     }
                     break;
                  default:
                     if (var5 >= 102) {
                        if (var3) {
                           j[an - 1]++;
                           i[ao] = (byte)var5;
                           ao++;
                           i[ao] = (byte)var7;
                           ao++;
                        }

                        for (int var8 = 0; var8 < var7 << 1; var8++) {
                           if (var3) {
                              i[ao] = var0[var1];
                              ao++;
                           }

                           var1++;
                        }
                     } else {
                        var4 = false;
                     }
               }
            }
         }
      }

      return var1;
   }

   private static void a(int[][] var0) {
      for (int var5 = 0; var5 < an; var5++) {
         int var1 = D[var5];
         int var3 = j[var5] & 255;

         for (int var6 = 0; var6 < var3; var6++) {
            switch (i[var1 + 0] & 0xFF) {
               case 110:
               case 115:
               case 118:
               case 119:
               case 150:
               default:
                  break;
               case 111:
                  a(var1, 0, var0[0]);
                  break;
               case 112:
                  a(var1, 0, var0[1]);
                  a(var1, 1, var0[2]);
               case 113:
                  a(var1, 0, var0[1]);
                  break;
               case 114:
                  a(var1, 0, var0[2]);
            }

            int var4 = i[var1 + 1] & 255;
            var1 += 2 + (var4 << 1);
         }
      }
   }

   private static void a(int var0, int var1, int[] var2) {
      int var3 = var0 + 2 + (var1 << 1);
      int var4 = a(i, var3) & '\uffff';
      int var5 = 0;

      while (var5 < var2.length && var4 != var2[var5]) {
         var5++;
      }

      if (var5 < var2.length) {
         a(i, var3, (short)var5);
      } else {
         a(i, var3, (short)-1);
      }
   }

   private static void an() {
      if (am < 9) {
         am++;
         a[am] = (long)ap << 32 | (ar & 65535) << 16 | aq & 65535;
      }
   }

   private static void ao() {
      while (am >= 0 && ar == 0) {
         ap = (int)(a[am] >> 32 & -1L);
         ar = (int)(a[am] >> 16 & 65535L);
         aq = (int)(a[am] & 65535L);
         am--;
      }
   }

   private static boolean f(int var0) {
      aM = false;
      aq = var0;
      ap = D[var0];
      ar = j[var0] & 255;
      return d();
   }

   private static boolean d() {
      int var0 = i[ap + 0] & 255;
      boolean var2 = false;
      boolean var3 = false;
      if (ar > 0 && (var0 == 153 || var0 == 119)) {
         G = false;
         int var4 = 2;
         if (var0 == 153) {
            var4 = f(a(i, ap + 2 + 0));
         } else if (var0 == 119) {
            var4 = f(a(i, ap + 2 + 0));
         }

         if (var4 <= 1) {
            var0 = 119;
            G = true;
         }
      }

      while (ar > 0 && var0 < 150) {
         switch (var0) {
            case 110:
               i(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 111:
               j(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 112:
               k(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 113:
               l(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
            case 114:
            case 116:
            case 117:
            case 125:
            case 130:
            case 131:
            case 141:
            case 145:
            case 146:
            default:
               break;
            case 115:
               b(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6), a(i, ap + 2 + 8));
               break;
            case 118:
               q(a(i, ap + 2 + 0));
               break;
            case 119:
               a(a(i, ap + 2 + 0), false);
               if (G) {
                  X();
                  Y();
                  Z();
                  G = false;
               }
               break;
            case 120:
               d(a(i, ap + 2 + 0), a(i, ap + 2 + 4), a(i, ap + 2 + 6), a(i, ap + 2 + 10));
               break;
            case 121:
               a(108, 7 + a(i, ap + 2 + 0), 0, -1, -1);
               break;
            case 122:
               d var7;
               if ((var7 = d.a(a(i, ap + 2 + 0))) != null) {
                  var7.g = a(i, ap + 2 + 2) != 1;
                  if (var7.G == 16) {
                     if (var7.g) {
                        c(var7);
                     } else {
                        b(var7);
                     }
                  }
               }
               break;
            case 123:
               a(120, a(i, ap + 2 + 0), -1, -1, -1);
               break;
            case 124:
               f = 2;
               g = 6;
               a(4);
               break;
            case 126:
               a(
                  a(i, ap + 2 + 0),
                  a(i, ap + 2 + 2),
                  a(i, ap + 2 + 4),
                  a(i, ap + 2 + 6),
                  a(i, ap + 2 + 8),
                  a(i, ap + 2 + 10),
                  a(i, ap + 2 + 12),
                  a(i, ap + 2 + 14),
                  a(i, ap + 2 + 16),
                  a(i, ap + 2 + 18),
                  a(i, ap + 2 + 20),
                  a(i, ap + 2 + 22),
                  a(i, ap + 2 + 24),
                  a(i, ap + 2 + 26),
                  a(i, ap + 2 + 28),
                  a(i, ap + 2 + 30),
                  a(i, ap + 2 + 32),
                  a(i, ap + 2 + 34)
               );
               break;
            case 127:
               s(a(i, ap + 2 + 0));
               break;
            case 128:
               a(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6), a(i, ap + 2 + 8), a(i, ap + 2 + 10));
               break;
            case 129:
               if (d.g == 0) {
                  b(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6), false);
               } else if (d.g == 1) {
                  b(a(i, ap + 2 + 8), a(i, ap + 2 + 10), a(i, ap + 2 + 12), a(i, ap + 2 + 14), false);
               }
               break;
            case 132:
               a(116, a(i, ap + 2 + 0), -1, -1, -1);
               break;
            case 133:
               c(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4));
               break;
            case 134:
               r(a(i, ap + 2 + 0));
               break;
            case 135:
               n(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 136:
               d(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4));
               break;
            case 137:
               d.d(a(i, ap + 2 + 0));
               break;
            case 138:
               B();
               break;
            case 139:
               t(a(i, ap + 2 + 0));
               break;
            case 140:
               u(a(i, ap + 2 + 0));
               break;
            case 142:
               d.Y = d.X;
               B();
               cv = -1;
               return false;
            case 143:
               o(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 144:
               a(108, a(i, ap + 2 + 0), 1, -1, -1);
               break;
            case 147:
               c(27);
               break;
            case 148:
               e(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4));
               break;
            case 149:
               v(a(i, ap + 2 + 0));
         }

         ar--;
         var3 = var0 == 114;
         if (ar > 0 || var3) {
            int var8 = ap;
            if (ar > 0) {
               ap = ap + 2 + ((i[ap + 1] & 255) << 1);
            }

            if (var3) {
               an();
               short var5;
               aq = var5 = a(i, var8 + 2 + 0);
               ap = D[var5];
               ar = j[var5] & 255;
            }
         } else if (am >= 0) {
            ao();
         }

         if (ar > 0 && ((var0 = i[ap + 0] & 255) == 153 || var0 == 119)) {
            G = false;
            int var9 = 2;
            if (var0 == 153) {
               var9 = f(a(i, ap + 2 + 0));
            } else if (var0 == 119) {
               var9 = f(a(i, ap + 2 + 0));
            }

            if (var9 <= 1) {
               var0 = 119;
               G = true;
            }
         }
      }

      if (ar > 0) {
         switch (var0) {
            case 150:
               p(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 151:
               a(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6));
               break;
            case 152:
               x(a(i, ap + 2 + 0));
               break;
            case 153:
               z(a(i, ap + 2 + 0));
               break;
            case 154:
               r(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 155:
               A(a(i, ap + 2 + 2));
            case 156:
            default:
               break;
            case 157:
               e(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6));
               break;
            case 158:
               int var11 = 0;
               int var12 = 0;

               for (; var12 < 6; var12++) {
                  if (a(i, ap + 2 + (4 + var12 << 1)) > 0) {
                     var11++;
                  }
               }

               var12 = a(0, var11);
               if (a != null && a.G == 4) {
                  var12 = bz % var11;
                  bz++;
               }

               a(a(i, ap + 2 + (4 + var12 << 1)), a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4));
               break;
            case 159:
               int var10 = a(0, 2);
               if (a != null && a.G == 4) {
                  var10 = (a.H + bz) % 2;
               }

               a(a(i, ap + 2 + (4 + var10 << 1)), a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4));
               break;
            case 160:
               t(a(i, ap + 2 + 0), a(i, ap + 2 + 10));
               break;
            case 161:
               as();
               break;
            case 162:
               a(120, a(i, ap + 2 + 0), -1, -1, -1);
               break;
            case 163:
               q(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
               break;
            case 164:
               u(a(i, ap + 2 + 0), a(i, ap + 2 + 10));
               break;
            case 165:
               C(a(i, ap + 2 + 0));
               break;
            case 166:
               D(a(i, ap + 2 + 0));
         }

         E(1);
      } else {
         E(0);
         if (g == -1 && !a && bO == 0 && m() == 0 && ch <= 0) {
            aM = true;
            aG = false;
            aH = false;
            ai = false;
            B();
            A();
         }

         var2 = true;
      }

      return var2;
   }

   private static boolean e() {
      boolean var0 = false;
      boolean var1 = false;
      switch (i[ap + 0] & 0xFF) {
         case 150:
            var0 = g(a(i, ap + 2 + 0));
            break;
         case 151:
            var0 = d(a(i, ap + 2 + 2), a(i, ap + 2 + 8));
            break;
         case 152:
            var0 = g();
            break;
         case 153:
            var0 = h();
            break;
         case 154:
            var0 = i();
            break;
         case 155:
            var0 = h(a(i, ap + 2 + 2));
            break;
         case 156:
         default:
            var0 = true;
            break;
         case 157:
            var0 = i(a(i, ap + 2 + 0));
            break;
         case 158:
            var0 = d(a(i, ap + 2 + 0), a(i, ap + 2 + 6));
            break;
         case 159:
            var0 = d(a(i, ap + 2 + 0), a(i, ap + 2 + 6));
            break;
         case 160:
            var0 = a(
               a(i, ap + 2 + 2),
               a(i, ap + 2 + 4),
               a(i, ap + 2 + 6),
               a(i, ap + 2 + 8),
               a(i, ap + 2 + 10),
               a(i, ap + 2 + 12),
               a(i, ap + 2 + 14),
               a(i, ap + 2 + 16),
               a(i, ap + 2 + 18)
            );
            break;
         case 161:
            var0 = k();
            break;
         case 162:
            aM = true;
            var0 = d.X == d.Y;
            break;
         case 163:
            var0 = f();
            break;
         case 164:
            var0 = a(a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6), a(i, ap + 2 + 8));
            break;
         case 165:
            var0 = b(a(i, ap + 2 + 0), a(i, ap + 2 + 2), a(i, ap + 2 + 4), a(i, ap + 2 + 6));
            break;
         case 166:
            var0 = l();
      }

      if (var0) {
         aL();
         ar--;
         if (ar > 0) {
            ap = ap + 2 + (i[ap + 1] << 1);
            var1 = d();
         } else if (am >= 0) {
            ao();
            var1 = d();
         } else {
            E(0);
            var1 = true;
            if (g == -1 && !a && bO == 0 && m() == 0 && ch <= 0) {
               aM = true;
               aG = false;
               aH = false;
               ai = false;
               B();
               A();
            }
         }
      }

      return var1;
   }

   private static void ap() {
      switch (i[ap + 0] & 0xFF) {
         case 152:
            y(a(i, ap + 2 + 0));
            return;
         case 153:
            return;
         case 154:
            return;
         case 155:
            s(a(i, ap + 2 + 0), a(i, ap + 2 + 2));
            return;
         case 157:
            return;
         case 161:
            at();
            return;
         case 163:
            w(a(i, ap + 2 + 0));
            w = true;
         case 156:
         case 158:
         case 159:
         case 160:
         case 162:
      }
   }

   static boolean a(int var0) {
      for (int var1 = 0; var1 < B.length; var1++) {
         if (var0 == B[var1]) {
            return true;
         }
      }

      return false;
   }

   private static boolean b(int var0, boolean var1) {
      for (int var2 = 0; var2 < B.length; var2++) {
         if (var0 == B[var2]) {
            if (var1) {
               f(var2);
            } else {
               p(var0);
            }

            return true;
         }
      }

      return false;
   }

   private static void aq() {
      for (int var0 = 0; var0 < 10; var0++) {
         M[var0] = -1;
      }
   }

   private static int m() {
      for (int var1 = 0; var1 < 10; var1++) {
         if (M[var1] == -1) {
            return var1;
         }
      }

      return 10;
   }

   private static void p(int var0) {
      for (int var1 = 0; var1 < 10; var1++) {
         if (M[var1] == -1) {
            M[var1] = var0;
            return;
         }
      }
   }

   private static int n() {
      for (int var0 = 0; var0 < 9; var0++) {
         if (M[var0 + 1] == -1) {
            int var1 = M[var0];
            M[var0] = -1;
            return var1;
         }
      }

      int var2 = M[9];
      M[9] = -1;
      return var2;
   }

   private static void i(int var0, int var1) {
      d var2;
      if ((var2 = d.a(var0)) == null) {
         new StringBuffer().append("Script_ActionSF_SetAnim: No actor with id (").append(var0).append(")");
      } else if (var2.a != null) {
         if (var2.G == 15) {
            d.a(0, var2);
         }

         if (var2.G == 17) {
            var2.M = var1;
         }

         var2.a.a(var1, -1);
      }
   }

   private static void j(int var0, int var1) {
      if (var0 >= 0) {
         d[var0].e[0] = var1;
      }
   }

   private static void k(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0) {
         switch (c[var0].G) {
            case 53:
               c[var0].e[3] = var1;
               return;
            case 54:
               c[var0].e[2] = var1;
               return;
            case 55:
               c[var0].e[2] = var1;
         }
      }
   }

   private static void l(int var0, int var1) {
      if (var0 >= 0) {
         switch (c[var0].G) {
            case 53:
               c[var0].e[0] = var1;
               return;
            case 54:
               if (var1 == 1) {
                  d.e(c[var0]);
                  return;
               }

               c[var0].e[0] = var1;
               return;
            case 55:
               c[var0].e[0] = var1;
               return;
            case 56:
               c[var0].e[0] = var1;
         }
      }
   }

   private static void b(int var0, int var1, int var2, int var3, int var4) {
      if (var4 == 1) {
         d var5;
         if ((var5 = d.a(var0)) != null) {
            if (var5.G == 4) {
               a(var5, 1);
            } else {
               b(var5);
            }

            var5.R = var1 << 8;
            var5.Q = var2 << 8;
            if (var5.G == 4) {
               a(var5, 0);
            } else {
               c(var5);
            }

            d.a(var5);
         }
      } else {
         a(115, var0, var1, var2, var3);
      }
   }

   private static void q(int var0) {
      if (cg <= var0) {
         cg = var0;
      }
   }

   private static void d(int var0, int var1, int var2, int var3) {
      if (var0 == 1) {
         f[ax][2] = var1;
         f[ax][3] = var2;
         f[ax][5] = var3;
         S();
      } else {
         f[ax][5] = 1;
      }
   }

   private static void c(int var0, int var1, int var2) {
      int var3 = N[var0];
      switch (var1) {
         case 0:
            var3 = var2;
            break;
         case 1:
            var3 += var2;
            break;
         case 2:
            var3 -= var2;
      }

      N[var0] = var3;
      if (var0 == 7 && var1 == 0) {
         if (var2 == 1) {
            ap = true;
            return;
         }

         if (var2 == 0) {
            ap = false;
         }
      }
   }

   private static void r(int var0) {
      a(125, var0, -1, -1, -1);
   }

   private static void a(
      int var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      if (aw < 2) {
         int var18 = 0;
         var18 = 0;

         while (var18 < 3 && f[var18][0] != -1) {
            var18++;
         }

         if (var4 < 0) {
            var4 = ck;
         }

         if (var8 < 0) {
            var8 = ck;
         }

         if (var11 < 0) {
            var11 = ck;
         }

         if (var14 < 0) {
            var14 = ck;
         }

         if (var17 < 0) {
            var17 = ck;
         }

         aw++;
         f[var18][0] = var0;
         f[var18][1] = var1;
         f[var18][2] = var2;
         f[var18][3] = var3;
         f[var18][4] = var4;
         f[var18][5] = var5;
         f[var18][6] = var6;
         f[var18][7] = var7;
         f[var18][8] = var8;
         f[var18][9] = var9;
         f[var18][10] = var10;
         f[var18][11] = var11;
         f[var18][12] = var12;
         f[var18][13] = var13;
         f[var18][14] = var14;
         f[var18][15] = var15;
         f[var18][16] = var16;
         f[var18][17] = var17;
         if (var1 == -1) {
            var1 = 1;
         }

         if (var1 == 1) {
            if (ax >= 0) {
               m(-1, ax);
            }

            ax = var18;
         }

         d.i = 150;
         d.b = true;
         S();
      }
   }

   private static void s(int var0) {
      m(var0, -1);
   }

   private static void m(int var0, int var1) {
      if (aw > 0) {
         if (var1 == -1) {
            for (int var2 = 0; var2 < 3; var2++) {
               if (f[var2][0] == var0) {
                  var1 = var2;
                  break;
               }
            }
         }

         if (var1 == -1) {
            return;
         }

         aw--;
         f[var1][0] = -1;
         if (ax == var1) {
            ax = -1;
         }
      }
   }

   private static void d(int var0, int var1, int var2) {
      if (aw > 0) {
         for (int var3 = 0; var3 < 3; var3++) {
            if (f[var3][0] == var0) {
               int var4 = 2;
               if (var1 > 0) {
                  var4 = 6 + 3 * (var1 - 1);
               }

               if (var2 == 1) {
                  f[var3][var4] = -1;
               }

               if (f[var3][2] == -1 && f[var3][6] == -1 && f[var3][9] == -1 && f[var3][12] == -1 && f[var3][15] == -1) {
                  m(var0, var3);
               }

               d.i = 150;
               d.b = true;
               S();
               return;
            }
         }
      }
   }

   static void a(int var0, int var1, int var2, int var3, int var4, int var5) {
      d.e = var1;
      d.f = var2;
      aG = false;
      aH = false;
      ai = false;
      if (!aD || var3 == -1 && var4 <= 0) {
         if (var3 != -1) {
            d.u();
            W = true;
            if (var0 != -1) {
               ck = var0;
            }

            cj = var3;
            bB++;
            if (bB == 2) {
               bB = 3;
            }

            u();
            U();
            cg = 0;
            ca = 0;
            aG = true;
            aH = true;
            a(false);
            d.l();
            d.c(0);
            if ((bu & 1) == 1) {
               d.c(4);
            } else if ((bu & 8192) == 8192) {
               d.c(5);
            } else if ((bu & 8) == 8) {
               d.c(2);
            }

            B();
            f = 4;
            g = 15;
            a(4);
         } else if (var4 > 0) {
            bB++;
            d.u();
            a(true);
            aH = true;
            ai = true;
            bZ = var4;
            bY = var5;
            W = true;
            U();
            bL = 0;
            c(0);
            X = true;
            ck = var0;
            switch (cj) {
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
                  bD = cj - 11;
               default:
                  B();
            }
         } else if (ck != var0) {
            aH = true;
            W = true;
            ck = var0;
            X = true;
            f = 4;
            g = 15;
            B();
            a(4);
         } else {
            if (ck == var0) {
               f(0, 6);
            }
         }
      } else {
         f = 2;
         g = 6;
         a(4);
      }
   }

   private static void b(int var0, int var1, int var2, int var3, boolean var4) {
      d var5;
      if ((var5 = d.a(var0)) != null) {
         var1 = d.b(var5.L, var1);
         var3 = d.a(var2, var3);
         if (var4) {
            d.a[var5.L][var1] = true;
            if (var3 != -1) {
               d.b[var2][var3] = true;
               return;
            }
         } else if (var5.G == 4) {
            var5.e[1] = var1;
            var5.N = var2;
            if (var3 >= 0) {
               var5.e[4] = var3;
               return;
            }
         } else if (var5.G == 15) {
            var5.e[1] = var1;
            if (d.f) {
               var5.a.a(d.b[var5.L]);
               d.a(var5.a);
               d.a(0, var5);
            }

            d.e = false;
            d.f = false;
            if (var3 >= 0) {
               var5.e[4] = var3;
            }
         }
      }
   }

   private static void n(int var0, int var1) {
      d var2;
      if ((var2 = d.a(var0)) == null) {
         new StringBuffer().append("Script_ActionSF_SetDoorState: No door with id (").append(var0).append(")");
      } else {
         var2.e[2] = var1;
      }
   }

   private static void t(int var0) {
      if (d.b(var0) != 1) {
         bu |= 1 << var0;
         int var2;
         h = a(d(1267) + d(var2 = 1224 + var0 * 2));
         bx = 0;
      }
   }

   private static void u(int var0) {
      d var1;
      if ((var1 = d.a(var0)) != null && var1.G == 26) {
         a(var1);
      }
   }

   private static void o(int var0, int var1) {
      for (int var2 = 0; var2 < 5; var2++) {
         if (Q[var2] == -1 && var1 == 1) {
            Q[var2] = var0;
            d var4;
            if ((var4 = d.a(var0)) != null && var4.G == 4) {
               var4.e[23] = 1;
            }

            return;
         }

         if (Q[var2] == var0 && var1 == 0) {
            Q[var2] = -1;
            d var3;
            if ((var3 = d.a(var0)) != null && var3.G == 4) {
               var3.e[23] = 0;
            }
         }
      }
   }

   private static void e(int var0, int var1, int var2) {
      if (var2 == 1) {
         ae = false;
      } else {
         ae = true;
         bv = var0 << 8;
         bw = var1 << 8;
      }
   }

   private static void v(int var0) {
      cm = var0;
   }

   private static void p(int var0, int var1) {
      d var2;
      if ((var2 = d.a(var0)) != null && var2.a != null) {
         var2.a.a(var1, 1, true);
         if (var2 == d) {
            aK = true;
            return;
         }

         if (var2.G == 17) {
            aK = true;
         }
      }
   }

   private static boolean g(int var0) {
      d var1;
      if ((var1 = d.a(var0)) == null || var1.a == null) {
         return false;
      } else if (var1.a.a()) {
         aK = false;
         return true;
      } else {
         return false;
      }
   }

   private static void q(int var0, int var1) {
      b(var0, var1, false);
   }

   private static void b(int var0, int var1, boolean var2) {
      J = -93;
      K = 0;
      L = 0;
      if (!var2) {
         d var3 = d.a(var0);
         a[19] = new g(d.b[var3.L], 153, 60);
         a[19].a(var1, -1);
         g(var3.N);
         S = true;
      } else {
         a(-4, -1, false);
         J = 279;
      }
   }

   private static boolean f() {
      return b(false);
   }

   private static boolean b(boolean var0) {
      if (!var0) {
         a[19].b(cz);
      }

      if (J != 93) {
         K = K + cz;
         int var2 = K;
         int var1 = a((K << 8) / 800 * 186);
         if (J < 93) {
            J += var1;
            if (K > 800 || J > 93) {
               J = 93;
            }
         } else if (J > 93) {
            J += var1;
            if (K > 800 || J > 279) {
               J = 279;
            }
         }
      }

      if ((c(5) || c(11)) && (J == 279 || J == 93)) {
         L++;
         if (L >= 2) {
            if (!var0) {
               a[19] = null;
            }

            S = false;
            return true;
         }
      }

      return false;
   }

   private static void w(int var0) {
      g(var0, false);
   }

   private static void g(int var0, boolean var1) {
      d var2 = null;
      if (!var1) {
         var2 = d.a(var0);
      }

      int var3 = a[2].g >> 1;
      int var10000 = var1 ? var0 : var2.N;
      int var4 = var1 ? var0 : var2.N;
      if (var10000 == 13) {
         var4--;
      }

      h var62 = a[9];
      Graphics var12 = b;
      var62.a(var12, 150, 88, 110, 0, 0, 0);
      if (!var1) {
         g var56;
         (var56 = a[19]).a.c(d.c(var2.L, var2.e[1]));
         g var57;
         (var57 = a[19]).a.o = var2.e[1];
         a[19].b();
      }

      int var39;
      a(3, 0, d(var39 = 1128 + var4 * 7).replace(' ', '\n').toUpperCase(), 28, 24, 6);
      int var5 = 58;

      for (int var7 = 0; var7 < 7; var7++) {
         if ((L != 0 || var7 >= 1 && var7 <= 3) && (L != 1 || var7 >= 4 && var7 <= 6)) {
            int var40;
            String var8 = d(var40 = 1121 + var7);
            h var63 = a[2];
            String var36 = var8;
            var63.a(var36, null);
            a(2, 4, var8, 93, var5 + 0 + 0, 17);
            h var64 = a[9];
            Graphics var10001 = b;
            int var53 = 93 - (h.e >> 1) - 20;
            int var10002 = Math.max(35, var53);
            int var21 = var5 + var3 - 3 + 0 + 0 + 1;
            int var20 = var10002;
            Graphics var18 = var10001;
            var64.a(var18, 59, var20, var21, 0, 0, 0);
            h var65 = a[9];
            var10001 = b;
            int var55 = 93 + (h.e >> 1) + 20;
            var10002 = Math.min(212, var55);
            int var27 = var5 + var3 - 3 + 0 + 0 + 1;
            int var26 = var10002;
            Graphics var24 = var10001;
            var65.a(var24, 59, var26, var27, 0, 0, 0);
            var5 += 17;
            String var9 = d(1128 + var7 + var4 * 7);

            try {
               a(h.a, 0, d, 0, 1000);
            } catch (Exception var59) {
            }

            short[] var10 = a(a[2], var9, 136, 85);
            a[2].c(4);
            h var66 = a[2];
            int var47 = var5 + 0 + 0;
            short[] var45 = var10;
            String var44 = var9;
            Graphics var43 = b;
            a(var66, var43, var44, var45, 93, var47, 0, 10, 17, -1, false);

            try {
               a(d, 0, h.a, 0, 1000);
            } catch (Exception var58) {
            }

            var9 = a(a[2], var9, 136);
            h var67 = a[2];
            String var38 = var9;
            var67.a(var38, null);
            var5 += h.f / 18 * 18 + 18;
         }
      }

      h var68 = a[9];
      Graphics var70 = b;
      int var31 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
      Graphics var30 = var70;
      var68.a(var30, var31, 160, 202, 0, 0, 0);
   }

   static void a(int var0, int var1, int var2, int var3) {
      if (var1 == -2) {
         var1 = d.H;
      }

      bf = 3;
      aL = 6;
      aM = 158;
      H = false;
      a(103, var0, var1, var2, var3);
   }

   private static boolean d(int var0, int var1) {
      if (var0 == -2) {
         var0 = d.H;
      }

      return a(var0, var1, false);
   }

   private static boolean a(int var0, int var1, boolean var2) {
      if (var0 == -2) {
         var0 = d.H;
      }

      if (!c(5) && !c(11)) {
         if (aG == 0) {
            if (var1 != -1) {
               d.a(var0).a.a(var1, -1);
            }

            return true;
         }

         if (aG == 2) {
            return false;
         }
      } else {
         c = true;
         if (aD != aC - 1) {
            aD++;
            return false;
         }

         if (ar - 1 > 0 && !var2) {
            int var3 = ap + 2 + (i[ap + 1] << 1);
            int var4;
            if (((var4 = i[var3 + 0] & 255) == 151 || var4 == 160 || var4 == 164) && aG == 2) {
               if (var1 != -1) {
                  d.a(var0).a.a(var1, -1);
               }

               return true;
            }
         }

         if (aG == 2) {
            b(-1);
            aG = 1;
            if (var1 != -1) {
               d.a(var0).a.a(var1, -1);
            }

            return false;
         }
      }

      return false;
   }

   private static void x(int var0) {
      b(7);
      d.c(var0);
      d.a(0, d);
      d.c = 500;
      bA = 0;
      au = true;
      a[0].a(16, 1);
      g var1;
      (var1 = a[0]).a = 88;
      var1.b = 48;
   }

   private static boolean g() {
      bA = bA + (cz * 100 >> 10);
      if (bA > 100) {
         bA = 100;
      }

      g var4;
      int var0 = (var4 = a[0]).d;
      if (u) {
         a[0].a(16, 1);
         g var1;
         (var1 = a[0]).a = 88;
         var1.b = 48;
      }

      a[0].b(cz);
      if ((c(5) || c(11)) && var0 == 16 && a[0].a()) {
         if (d.c <= 0) {
            au = false;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void y(int var0) {
      a[0].b();
      if (a[0].a()) {
         a(2, 0, d(168), 88, 74, 3);
         short var1 = -1;
         int var2;
         switch (var2 = var0 / 100) {
            case 0:
               var1 = 785;
               break;
            case 1:
               var1 = 803;
               break;
            case 2:
               var1 = 815;
               break;
            case 3:
               var1 = 821;
               break;
            case 4:
               var1 = 833;
               break;
            case 5:
               var1 = 845;
               break;
            case 6:
               var1 = 863;
         }

         try {
            a(h.a, 0, d, 0, 1000);
         } catch (Exception var34) {
         }

         int var12;
         String var3 = a(d(var12 = var1 + var0 % 100 * 3)).toUpperCase();
         short[] var4 = a(a[3], var3, 146, 85);
         a[3].c(0);
         h var10000 = a[3];
         short[] var17 = var4;
         String var16 = var3;
         Graphics var15 = b;
         a(var10000, var15, var16, var17, 88, 87, 0, 10, 17, -1, false);
         var3 = a(d(var1 + 1 + var0 % 100 * 3));
         var4 = a(a[2], var3, 146, 85);
         a[2].c(0);
         var10000 = a[2];
         short[] var26 = var4;
         String var25 = var3;
         Graphics var24 = b;
         a(var10000, var24, var25, var26, 88, 120, 0, 10, 33, -1, false);

         try {
            a(d, 0, h.a, 0, 1000);
         } catch (Exception var33) {
         }

         var10000 = a[9];
         Graphics var10001 = b;
         int var7 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
         Graphics var6 = var10001;
         var10000.a(var6, var7, 150, 150, 0, 0, 0);
      }
   }

   private static void z(int var0) {
      a(100, 0, var0, -1, -1);
   }

   private static boolean h() {
      return bL != 2 && (bL != 1 || !aA);
   }

   private static void r(int var0, int var1) {
      aS = var0;
      aT = var1;
      c(7);
   }

   private static boolean i() {
      return bL != 7 && !al;
   }

   private static void ar() {
      A(1);
   }

   private static void A(int var0) {
      if (!at || al || var0 != 1) {
         a[0].a(13, 1);
         g var1;
         (var1 = a[0]).a = 88;
         var1.b = 93;
         if (al) {
            a[19] = new g(d.b[d.L], 136, 151);
            if (bc > bb) {
               a[19].a(36, -1);
            } else {
               a[19].a(24, -1);
            }
         }

         b(11);
      }
   }

   private static boolean j() {
      return h(1);
   }

   private static boolean h(int var0) {
      if (at && !al && var0 == 1) {
         return true;
      }

      g var2;
      int var1 = (var2 = a[0]).d;
      if (u) {
         a[0].a(13, 1);
      } else if (var1 == 13 && a[0].a()) {
         a[0].a(14, -1);
      }

      if (al) {
         a[19].b(cz);
      }

      a[0].b(cz);
      if ((c(5) || c(11)) && var1 == 14) {
         if (al) {
            a[19] = null;
            J();
         }

         al = false;
         d = true;
         return true;
      } else {
         return false;
      }
   }

   private static void B(int var0) {
      s(var0, 1);
   }

   private static void s(int var0, int var1) {
      if (!at || al || var1 != 1) {
         g var18;
         (var18 = a[0]).a = 88;
         var18.b = 93;
         a[0].b();
         g var23;
         if ((var23 = a[0]).d == 14) {
            if (al && var0 != 955) {
               a(2, 0, d(1711), 88, 67, 3);
               boolean var25 = false;
               boolean var26 = false;
               a(2, 0, d(1712) + " " + bc, 15, 99, 20);
               a(2, 0, d(1713) + " " + bb, 15, 110, 20);
               a(2, 0, d(1714) + " " + ba, 15, 121, 20);
               g var21;
               (var21 = a[19]).a.c(d.c(d.L, d.e[1]));
               g var22;
               (var22 = a[19]).a.o = d.e[1];
               a[19].b();
            } else {
               String var2 = a(a(var0));
               var2 = a(a[2], var2, 146);
               int var3 = a[3].g;
               h var10;
               (var10 = a[3]).g = 10;
               a(2, 0, var2, 88, 88, 17);
               h var10000 = a[3];
               int var13 = var3;
               var10000.g = var13;
            }

            h var27 = a[9];
            Graphics var10001 = b;
            int var6 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
            Graphics var5 = var10001;
            var27.a(var5, var6, 157, 172, 0, 0, 0);
         }
      }
   }

   private static void e(int var0, int var1, int var2, int var3) {
      a(115, var0, var1, var2, var3);
      ad = true;
      d.a = false;
      d.C = var0;
   }

   private static boolean i(int var0) {
      d var1 = d.a(var0);
      int var2 = p();
      a(-2, 5, false);
      if (var1.G == 15) {
         if (var2 == 18) {
            d.w();
         }

         if (d.a) {
            ad = false;
            d.a(0, d);
            a(-2, -1, false);
            return true;
         }

         if (d.t != 6) {
            d.a(6, d);
         }
      } else {
         if (var2 == 18) {
            var1.x();
         }

         if (d.a) {
            ad = false;
            a(-2, -1, false);
            return true;
         }
      }

      return false;
   }

   private static void t(int var0, int var1) {
      d.a(0, d);
      bf = 0;
      aL = 6;
      aM = 158;
      H = false;
      bg = 0;
      a(103, var0, var1, 0, -1);
   }

   private static boolean a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      switch (bf) {
         case 0:
            if (d(-1, -1) || aG == 1) {
               String var17 = a(a[2], a(d(var0)), 143);
               String var19 = a(a[2], a(d(var1)), 143);
               a(a[2], var17);
               bh = h.f;
               a(a[2], var19);
               bi = h.f;
               aG = 2;
               bf = 1;
               c = d(var0) + "\n" + d(var1);
               c = a(c);
               aL = 17;
               aM = 143;
               aN = 140;
               aK = 140;
               aZ = bh + bi;
               if (140 + aZ > 209) {
                  H = true;
               } else {
                  H = false;
                  aK = aK + (69 - aZ >> 1);
               }

               a(103, -2, d.H, -1, -1);
            }
            break;
         case 1:
            if (c(5) || c(11)) {
               if (bg + 1 == var2) {
                  a(120, var3, -1, -1, -1);
               }

               int var9;
               int var10;
               if (bg == 0) {
                  var9 = var5;
                  var10 = var6;
               } else {
                  var9 = var7;
                  var10 = var8;
               }

               bf = 2;
               aL = 6;
               aM = 158;
               H = false;
               a(103, var9, var4, var10, -1);
            } else if (c(1) || c(8)) {
               bg = 0;
               if (H) {
                  aN = aN + bh;
                  aP = 0;
                  if (aN > 140) {
                     aN = 140;
                  }
               }
            } else if (c(2) || c(14)) {
               bg = 1;
               if (H) {
                  aN = aN - bi;
                  aP = 0;
                  if (aN + aZ < 209) {
                     aN = aN + (209 - (aN + aZ));
                  }
               }
            } else if (aG == 2) {
               aL = 17;
               aM = 143;
            }

            if (H) {
               a[9].b(cz);
               if (aK != aN) {
                  aP = aP + cz;
                  if (aP > 1000) {
                     aP = 1000;
                  }

                  int var16 = aN - aK < 0 ? -1 : 1;
                  int var15 = aP;
                  int var18 = a((aP << 8) / 1000 * (aN - aK));
                  aK += var18 != 0 ? var18 : var16;
                  if (var16 != (aN - aK < 0 ? -1 : 1)) {
                     aK = aN;
                  }
               }
            }
            break;
         case 2:
            if (d(-1, -1)) {
               return true;
            }
      }

      return false;
   }

   private static void u(int var0, int var1) {
      d.a(0, d);
      bf = 0;
      aL = 6;
      aM = 158;
      H = false;
      bg = 0;
      a(103, var0, var1, 0, -1);
   }

   private static boolean a(int var0, int var1, int var2, int var3) {
      switch (bf) {
         case 0:
            if (d(-1, -1) || aG == 1) {
               String var12 = a(a[2], a(d(var0)), 143);
               String var13 = a(a[2], a(d(var1)), 143);
               a(a[2], var12);
               bh = h.f;
               a(a[2], var13);
               bi = h.f;
               aG = 2;
               bf = 1;
               c = d(var0) + "\n" + d(var1);
               c = a(c);
               aL = 17;
               aM = 143;
               aN = 140;
               aK = 140;
               aZ = bh + bi;
               if (140 + aZ > 209) {
                  H = true;
               } else {
                  H = false;
                  aK = aK + (69 - aZ >> 1);
               }

               a(103, -2, d.H, -1, -1);
            }
            break;
         case 1:
            if (!c(5) && !c(11)) {
               if (c(1) || c(8)) {
                  bg = 0;
                  if (H) {
                     aN = aN + bh;
                     aP = 0;
                     if (aN > 140) {
                        aN = 140;
                     }
                  }
               } else if (c(2) || c(14)) {
                  bg = 1;
                  if (H) {
                     aN = aN - bi;
                     aP = 0;
                     if (aN + aZ < 209) {
                        aN = aN + (209 - (aN + aZ));
                     }
                  }
               } else if (aG == 2) {
                  aL = 17;
                  aM = 143;
               }

               if (H) {
                  a[9].b(cz);
                  if (aK != aN) {
                     aP = aP + cz;
                     if (aP > 1000) {
                        aP = 1000;
                     }

                     int var11 = aN - aK < 0 ? -1 : 1;
                     int var10 = aP;
                     int var5 = a((aP << 8) / 1000 * (aN - aK));
                     aK += var5 != 0 ? var5 : var11;
                     if (var11 != (aN - aK < 0 ? -1 : 1)) {
                        aK = aN;
                     }
                  }
               }
               break;
            }

            int var4;
            if (bg == 0) {
               var4 = var2;
            } else {
               var4 = var3;
            }

            bf = 2;
            a(116, var4, -1, -1, -1);
            c(0);
            return true;
         case 2:
            return true;
      }

      return false;
   }

   private static void as() {
      ar = true;
      bS = 2;
      a(21);
   }

   private static boolean k() {
      if (p() == 11 || p() == 5 || bS == 0 && p() == 18) {
         bS++;
      }

      if (bS >= 8) {
         a(15);
         ar = false;
         au = false;
         return true;
      }

      if (bS == 1) {
         au = true;
      }

      if (bS == 2) {
         aL();
         a(21);
      }

      return false;
   }

   private static void at() {
      if (bS < 8) {
         a(1024 + bS, a[bS][2], a[bS][3], a[bS][4] == 1, a[bS][5] == 1, a[bS][6]);
         if (bS == 0) {
            h var12 = a[9];
            Graphics var13 = b;
            int var2 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
            Graphics var1 = var13;
            var12.a(var1, var2, 150, 170, 0, 0, 0);
            return;
         }

         if (bS == 1) {
            h var10000 = a[9];
            Graphics var10001 = b;
            int var8 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
            Graphics var7 = var10001;
            var10000.a(var7, var8, 163, 144, 0, 0, 0);
         }
      }
   }

   private static void C(int var0) {
      ad = true;
      d.C = var0;
      c(d.a(var0));
   }

   private static boolean b(int var0, int var1, int var2, int var3) {
      d var4 = d.a(var0);
      if (var1 == a(var4.R) && var2 == a(var4.Q)) {
         b(var4);
         ad = false;
         d.C = -1;
         return true;
      }

      int var5 = var3
         * ((var1 << 8) - var4.R)
         / (
            ((var1 << 8) - var4.R < 0 ? -((var1 << 8) - var4.R) : (var1 << 8) - var4.R)
               + ((var2 << 8) - var4.Q < 0 ? -((var2 << 8) - var4.Q) : (var2 << 8) - var4.Q)
         );
      int var6 = var3
         * ((var2 << 8) - var4.Q)
         / (
            ((var1 << 8) - var4.R < 0 ? -((var1 << 8) - var4.R) : (var1 << 8) - var4.R)
               + ((var2 << 8) - var4.Q < 0 ? -((var2 << 8) - var4.Q) : (var2 << 8) - var4.Q)
         );
      var4.R = var4.R + ((var5 << 8) * cz >> 10);
      var4.Q = var4.Q + ((var6 << 8) * cz >> 10);
      if ((a(var4.R) - var1 < 0 ? -(a(var4.R) - var1) : a(var4.R) - var1) < 8) {
         var4.R = var1 << 8;
      }

      if ((a(var4.Q) - var2 < 0 ? -(a(var4.Q) - var2) : a(var4.Q) - var2) < 8) {
         var4.Q = var2 << 8;
      }

      return false;
   }

   private static void D(int var0) {
      d.e = a(d.R);
      d.f = a(d.Q);
      aE = true;
      aF = false;
      bO = var0;
      H = 0;
   }

   private static boolean l() {
      return !aE;
   }

   private static void c(byte[] var0) {
      int var1 = 0;
      ak();
      as = 0;
      ay = 1;
      az = 0;
      aA = 0;
      aB = 0;

      while (var1 < var0.length) {
         int var2 = a(var0, var1) & 255;
         var1++;
         if (var2 == 1) {
            var1 += 8;
            cl = a(var0, var1);
            var1 += 2;
            if (ck == -1) {
               ck = cl;
            }

            if (bZ > 0 && (!ai || i[bD][8] != -1)) {
               var1 += 2;
            } else {
               cm = a(var0, var1);
               var1 += 2;
            }
         } else if (var2 != 21) {
            if (var2 == 101) {
               if (cn != ck && cn != 10) {
                  var1 = b(var0, var1 - 1);
               } else {
                  var1 = a(var0, var1 - 1);
               }
            } else {
               var1 += 6;
               short var3 = a(var0, var1);
               var1 += 2;
               var1 += var3 << 1;
               if (cn == ck || cn == 10) {
                  switch (var2) {
                     case 4:
                     case 6:
                     case 16:
                     case 17:
                     case 25:
                     case 26:
                     case 51:
                        ay++;
                        break;
                     case 52:
                        az++;
                        break;
                     case 53:
                     case 54:
                     case 55:
                     case 56:
                        aA++;
                  }
               }
            }
         } else {
            var1 += 2;
            var1 += 2;
            var1 += 2;
            var1 += 2;
            cn = a(var0, var1);
            var1 += 2;
            if (cn == ck) {
               if (V && !aH) {
                  bE = -1;
               } else {
                  bE = a(var0, var1);
               }
            }

            var1 += 2;
         }
      }
   }

   private static void d(byte[] var0) {
      int var1 = 0;
      int[] var3 = h.a((int[])null);
      d = new d[ay];
      e = new d[az];
      c = new d[aA];
      a = new m[as];
      F = new int[as];
      E = new int[aB * 8];
      g = new int[3][];
      g[0] = new int[ay];
      g[1] = new int[aA];
      g[2] = new int[an + 20];
      C = new int[aA];
      al();
      as = 0;
      ay = 1;
      az = 0;
      aA = 0;
      var1 = 0;
      aB = 0;

      while (var1 < var0.length) {
         int var2 = a(var0, var1) & 255;
         var1++;
         if (var2 == 21) {
            var1 += 8;
            cn = a(var0, var1);
            var1 += 2;
            var1 += 2;
         } else if (var2 == 101) {
            if (ck != cn && cn != 10) {
               var1 = b(var0, var1 - 1);
            } else {
               var1 = a(var0, var1 - 1, g[2]);
            }
         } else if (var2 == 15) {
            if (cn == cl && d == null) {
               short var25 = a(var0, var1);
               var1 += 2;
               short var26 = a(var0, var1);
               var1 += 2;
               short var27 = a(var0, var1);
               var1 += 2;
               short var28 = a(var0, var1);
               var1 += 2;
               var3[0] = var2;
               var3[1] = var25;
               var3[2] = var26;
               var3[3] = var27;

               for (int var29 = 0; var29 < var28; var29++) {
                  var3[4 + var29] = a(var0, var1);
                  var1 += 2;
               }

               d = d.a(var3);
            } else {
               var1 += 6;
               short var24 = a(var0, var1);
               var1 += 2;
               var1 += var24 << 1;
            }
         } else if (cn != ck && cn != 10) {
            var1 += 6;
            short var23 = a(var0, var1);
            var1 += 2;
            var1 += var23 << 1;
         } else {
            short var4 = a(var0, var1);
            var1 += 2;
            short var5 = a(var0, var1);
            var1 += 2;
            short var6 = a(var0, var1);
            var1 += 2;
            short var7 = a(var0, var1);
            var1 += 2;
            var3[0] = var2;
            var3[1] = var4;
            var3[2] = var5;
            var3[3] = var6;

            for (int var8 = 0; var8 < var7; var8++) {
               var3[4 + var8] = a(var0, var1);
               var1 += 2;
            }

            switch (var2) {
               case 4:
               case 6:
               case 16:
               case 17:
               case 25:
               case 26:
               case 51:
                  d[ay] = d.a(var3);
                  g[0][ay] = var4;
                  ay++;
                  break;
               case 52:
                  e[az] = d.a(var3);
                  if (e[az].e[10] == 1) {
                     au = az;
                  }

                  az++;
                  break;
               case 53:
               case 54:
               case 55:
               case 56:
                  c[aA] = d.a(var3);
                  g[1][aA] = var4;
                  C[aA] = var4;
                  aA++;
                  break;
               default:
                  d.a(var3);
            }

            B = g[2];
         }
      }

      d[0] = d;
      g[0][0] = d.H;
   }

   private static void e(byte[] var0) {
      int var1 = 0;

      while (var1 < var0.length) {
         int var2 = a(var0, var1) & 255;
         var1++;
         if (var2 == 101) {
            var1 = a(var0, var1 - 1);
         } else {
            var1 += 6;
            short var3 = a(var0, var1);
            var1 += 2;
            var1 += var3 << 1;
            switch (var2) {
               case 4:
               case 6:
               case 16:
               case 17:
               case 25:
               case 26:
               case 51:
                  ay++;
                  break;
               case 52:
                  az++;
                  break;
               case 53:
               case 54:
               case 55:
               case 56:
                  aA++;
            }
         }
      }

      e = new d[az];
   }

   private static void f(byte[] var0) {
      int var1 = 0;
      int[] var6 = h.a((int[])null);
      az = 0;
      var1 = 0;

      while (var1 < var0.length) {
         int var2 = a(var0, var1) & 255;
         var1++;
         if (var2 == 101) {
            var1 = a(var0, var1 - 1, g[2]);
         } else {
            short var7 = a(var0, var1);
            var1 += 2;
            short var3 = a(var0, var1);
            var1 += 2;
            short var4 = a(var0, var1);
            var1 += 2;
            short var5 = a(var0, var1);
            var1 += 2;
            var6[0] = var2;
            var6[1] = var7;
            var6[2] = var3;
            var6[3] = var4;

            for (int var8 = 0; var8 < var5; var8++) {
               var6[4 + var8] = a(var0, var1);
               var1 += 2;
            }

            switch (var2) {
               case 4:
               case 6:
               case 16:
               case 17:
               case 25:
               case 26:
               case 51:
                  var6[1] += 10000;
                  d[ay] = d.a(var6);
                  g[0][ay] = var7 + 10000;
                  ay++;
                  break;
               case 52:
                  var6[1] += 10000;
                  e[az] = d.a(var6);
                  if (e[az].e[10] == 1) {
                     au = az;
                  }

                  az++;
                  break;
               case 53:
               case 54:
               case 55:
               case 56:
                  var6[1] += 10000;
                  c[aA] = d.a(var6);
                  g[1][aA] = var7 + 10000;
                  C[aA] = var7 + 10000;
                  aA++;
                  break;
               default:
                  var6[1] += 10000;
                  d.a(var6);
            }
         }
      }

      a(g);

      for (int var14 = 0; var14 < 3; var14++) {
         g[var14] = null;
      }

      g = (int[][])null;
   }

   private static void au() {
      d = null;
      e = null;
      c = null;
      c = null;
      am();
   }

   private static void d(d var0) {
      c = var0;
   }

   private static void E(int var0) {
      av = var0;
   }

   private static void av() {
      av = 0;

      for (int var0 = 0; var0 < c.length; var0++) {
         d.c(c[var0]);
      }
   }

   private static void aw() {
      switch (av) {
         case 0:
            if (ar > 0) {
               return;
            }

            for (int var0 = 0; var0 < c.length; var0++) {
               d.d(c[var0]);
            }

            switch (bL) {
               case 6:
               case 9:
               case 20:
               case 21:
               case 25:
               case 26:
               case 27:
                  return;
               case 7:
               case 8:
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
               case 22:
               case 23:
               case 24:
               default:
                  br = br - cz;
                  if (br <= 0) {
                     c(U[ck], false);
                     br = 40000;
                     return;
                  }

                  return;
            }
         case 1:
            if (bL == 9) {
               return;
            }

            e();
      }
   }

   private static void ax() {
      if (av == 1) {
         ap();
      }
   }

   private static void ay() {
      at = -1;

      for (int var0 = 0; var0 < e.length; var0++) {
         int var1;
         int var2 = (var1 = a(e[var0].R)) + e[var0].e[0];
         int var3;
         int var4 = (var3 = a(e[var0].Q)) + e[var0].e[1];
         if (c.a != null && a(var1, var3, var2, var4, a(c.a.R), a(c.a.Q))) {
            at = var0;
            return;
         }
      }
   }

   private static void g(byte[] var0) {
      int var1 = 0;

      while (var1 < var0.length) {
         int var2 = a(var0, var1) & 255;
         var1++;
         if (var2 != 200 && var2 != 201) {
            var1 = a(var0, var1 - 1, g[2]);
         } else {
            short var3 = a(var0, var1);
            var1 += 2;
            int[] var4 = new int[var3];

            for (int var5 = 0; var5 < var3; var5++) {
               var4[var5] = a(var0, var1);
               var1 += 2;
            }

            switch (var2) {
               case 200:
                  for (int var8 = 0; var8 < var3 - 1; var8++) {
                     h[var4[0]][var8] = var4[var8 + 1];
                  }
                  break;
               case 201:
                  for (int var7 = 0; var7 < var3 - 1; var7++) {
                     i[var4[0] - 1][var7] = var4[var7 + 1];
                  }
            }
         }
      }
   }

   private static void az() {
      bk = g.a[0][2];
      bl = g.a[0][3];

      for (int var0 = 0; var0 < e.length; var0++) {
         if (e[var0].e[10] == 1) {
            int var11 = e[var0].e[8] / 12;
            int var10 = bk;
            bk = Math.min(bk, var11);
            int var13 = e[var0].e[9] / 12;
            int var12 = bl;
            bl = Math.min(bl, var13);
         }
      }

      bj = 3;
      h var9 = c;
      I = new int[c.n];

      for (int var16 = 0; var16 < I.length; var16++) {
         I[var16] = -1;
      }

      for (int var17 = 0; var17 < bl; var17++) {
         for (int var1 = 0; var1 < bk; var1++) {
            int var2;
            if ((var2 = g.a(0, var1, var17)) < 255) {
               var2 = c.b(var2, 0);
               if (I[var2] == -1) {
                  int[] var4 = (int[])c.a(var2);
                  int var5 = 0;
                  int var6 = 0;
                  int var7 = 0;

                  for (int var8 = 0; var8 < 144; var8++) {
                     var5 += var4[var8] >> 16 & 0xFF;
                     var6 += var4[var8] >> 8 & 0xFF;
                     var7 += var4[var8] & 0xFF;
                  }

                  var5 = var5 / 144 << 16 & 0xFF0000;
                  var6 = var6 / 144 << 8 & 0xFF00;
                  var7 = var7 / 144 & 0xFF;
                  I[var2] = var5 | var6 | var7;
               }
            }
         }
      }

      for (int var18 = 0; var18 < I.length; var18++) {
         if (I[var18] != -1) {
            for (int var20 = 0; var20 < I.length; var20++) {
               if (I[var20] != -1
                  && ((I[var18] >> 16 & 0xFF) > (I[var20] >> 16 & 0xFF) ? I[var18] >> 16 & 0xFF : I[var20] >> 16 & 0xFF)
                        - ((I[var18] >> 16 & 0xFF) < (I[var20] >> 16 & 0xFF) ? I[var18] >> 16 & 0xFF : I[var20] >> 16 & 0xFF)
                        + (
                           ((I[var18] >> 8 & 0xFF) > (I[var20] >> 8 & 0xFF) ? I[var18] >> 8 & 0xFF : I[var20] >> 8 & 0xFF)
                              - ((I[var18] >> 8 & 0xFF) < (I[var20] >> 8 & 0xFF) ? I[var18] >> 8 & 0xFF : I[var20] >> 8 & 0xFF)
                        )
                        + (
                           ((I[var18] & 0xFF) > (I[var20] & 0xFF) ? I[var18] & 0xFF : I[var20] & 0xFF)
                              - ((I[var18] & 0xFF) < (I[var20] & 0xFF) ? I[var18] & 0xFF : I[var20] & 0xFF)
                        )
                     < 15) {
                  I[var18] = (I[var18] >> 16 & 0xFF) + (I[var20] >> 16 & 0xFF) >> 1 << 16
                     | (I[var18] >> 8 & 0xFF) + (I[var20] >> 8 & 0xFF) >> 1 << 8
                     | (I[var18] & 0xFF) + (I[var20] & 0xFF) >> 1;
                  I[var20] = I[var18];
               }
            }
         }
      }

      a[21].a(65, -1);
   }

   private static void aA() {
      if (ar) {
         cb = a[bS][0];
         cc = a[bS][1];
      }

      int var0 = c();
      int var1 = b();
      if (ar) {
         if (var0 == 11 || var0 == 5 || bS == 8 && p() == 19) {
            bS++;
            if (bS > 8) {
               bS = 8;
               aL();
               a(15);
               au = false;
            } else if (bS != 8 && bS == 9 && at) {
               bS += 3;
               a(-4, -1, false);
            }
         } else if (var0 != 19 && aP && bS != 8) {
         }
      } else {
         if (var1 == 12 || var1 == 4) {
            cb = cb + (175 * cz >> 10);
            if (cb > bk * bj - 153) {
               cb = bk * bj - 153;
            }
         } else if (var1 == 10 || var1 == 3) {
            cb = cb - (175 * cz >> 10);
            if (cb < 0) {
               cb = 0;
            }
         } else if (var1 != 14 && var1 != 2) {
            if (var1 == 8 || var1 == 1) {
               cc = cc - (175 * cz >> 10);
               if (cc < 0) {
                  cc = 0;
               }
            }
         } else {
            cc = cc + (175 * cz >> 10);
            if (cc > bl * bj - 137) {
               cc = bl * bj - 137;
            }
         }

         if (O) {
            cb = 0;
         }

         if (P) {
            cc = 0;
         }

         if (var0 == 18) {
            a(15);
            au = false;
         }
      }

      a[21].b(cz);
   }

   private static void aB() {
      int var0 = 11;
      int var1 = 33;
      if (O) {
         var0 = 11 + (153 - bk * bj >> 1);
      }

      if (P) {
         var1 = 33 + (137 - bl * bj >> 1);
      }

      b(b, 11, 33, 153, 137);
      h var10000 = a[3];
      Graphics var10001 = b;
      String var10002 = d(785).toUpperCase();
      int var10003 = cw >> 1;
      int var72 = var1 - 20;
      int var71 = var10003;
      String var70 = var10002;
      Graphics var69 = var10001;
      var10000.a(var69, var70, var71, var72, 17, true);
      b.setColor(0);
      c(b, 11, 33, 153, 137);
      int var4 = -1;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0 > cc / bj ? 0 : cc / bj;
      int var10 = cc / bj + 137 / bj + (P ? 0 : 1) < bl ? cc / bj + 137 / bj + (P ? 0 : 1) : bl;
      int var11 = 0 > cb / bj ? 0 : cb / bj;
      int var12 = cb / bj + 153 / bj + (O ? 0 : 1) < bk ? cb / bj + 153 / bj + (O ? 0 : 1) : bk;

      for (int var13 = var9; var13 < var10; var13++) {
         var6 = -1;
         var7 = var11;
         var8 = var12;

         for (int var14 = var7; var14 < var8; var14++) {
            if ((var4 = g.a(0, var14, var13)) >= 255) {
               var4 = 0;
            }

            var4 = c.b(var4, 0);
            var4 = I[var4];
            if (var6 == -1) {
               var6 = var4;
            } else if (var4 != var6) {
               int var15 = var14 - var7;
               int var81 = var6;
               b.setColor(var81);
               int var130 = var0 + var7 * bj - cb;
               int var141 = var1 + var13 * bj - cc;
               int var144 = bj * var15;
               int var98 = bj;
               int var97 = var144;
               int var96 = var141;
               int var95 = var130;
               c(b, var95, var96, var97, var98);
               var6 = var4;
               var7 = var14;
            }
         }

         if (var4 == var6) {
            int var129 = var8 - var7;
            int var82 = var6;
            b.setColor(var82);
            int var131 = var0 + var7 * bj - cb;
            int var142 = var1 + var13 * bj - cc;
            int var145 = bj * var129;
            int var102 = bj;
            int var101 = var145;
            int var100 = var142;
            int var99 = var131;
            c(b, var99, var100, var101, var102);
         }
      }

      d var121 = d.a[1];

      while (var121 != null) {
         if (var121.R < 0 || var121.Q < 0 || a(var121.R) > g.a[0][2] * 12 || a(var121.Q) > g.a[0][3] * 12 || var121.g) {
            var121 = var121.b;
         } else if (var121.H == 10271 && N[11] > 0) {
            var121 = var121.b;
         } else if (var121.H == 10270 && N[11] > 1) {
            var121 = var121.b;
         } else if (var121.G != 4 && var121.G != 15 && var121.G != 23) {
            var121 = var121.b;
         } else {
            var4 = var0 + a(var121.R) * bj / 12;
            var5 = var1 + a(var121.Q) * bj / 12;
            if (var121.G == 15) {
               var10000 = a[9];
               int var146 = var4 - cb + 0;
               int var48 = var5 - cc + -8;
               int var47 = var146;
               Graphics var45 = b;
               var10000.a(var45, 55, var47, var48, 0, 0, 0);
            } else if (var121.G == 4) {
               if (var121.e[17] == 1 && !at && (!ar || bS > 9)) {
                  var10000 = a[9];
                  int var147 = var4 - cb;
                  int var54 = var5 - cc;
                  int var53 = var147;
                  Graphics var51 = b;
                  var10000.a(var51, 53, var53, var54, 0, 0, 0);
               }
            } else if (var121.G == 23 && !ar) {
               int var75;
               a(3, 1, d(var75 = var121.e[0]).toUpperCase(), var4 - cb, var5 - cc, 3);
            }

            var121 = var121.b;
         }
      }

      if (!at) {
         for (int var124 = 0; var124 < 3; var124++) {
            if (var124 != ax && f[var124][0] > 0) {
               for (int var126 = 0; var126 < 5; var126++) {
                  var10 = 2;
                  if (var126 > 0) {
                     var10 = 6 + 3 * (var126 - 1);
                  }

                  if (f[ax][var10] > 0) {
                     var4 = var0 + f[var124][18 + (var126 << 1) + 0] * bj / 12;
                     var5 = var1 + f[var124][18 + (var126 << 1) + 1] * bj / 12;
                     var10000 = a[9];
                     int var148 = var4 - cb;
                     int var60 = var5 - cc;
                     int var59 = var148;
                     Graphics var57 = b;
                     var10000.a(var57, 47, var59, var60, 0, 0, 0);
                  }
               }
            }
         }

         if (ax >= 0 && (!ar || bS > 8)) {
            for (int var125 = 0; var125 < 5; var125++) {
               var9 = 2;
               if (var125 > 0) {
                  var9 = 6 + 3 * (var125 - 1);
               }

               if (f[ax][var9] > 0) {
                  var4 = var0 + f[ax][18 + (var125 << 1) + 0] * bj / 12;
                  var5 = var1 + f[ax][18 + (var125 << 1) + 1] * bj / 12;
                  g var135 = a[21];
                  int var143 = var4 - cb + 0;
                  int var108 = var5 - cc + 0;
                  int var107 = var143;
                  g var106 = var135;
                  var135.a = var107;
                  var106.b = var108;
                  a[21].b();
               }
            }
         }
      }

      b(b, 0, 0, 176, 208);
      var10000 = a[9];
      Graphics var63 = b;
      var10000.a(var63, 52, 88, 104, 0, 0, 0);
      a(3, 0, d(1109 + ck - 1).toUpperCase(), cw >> 1, 171, 3);
      if (!ar) {
         if (cb > 0) {
            var10000 = a[9];
            Graphics var17 = b;
            var10000.a(var17, 35, 0, 12, 95, 0, 0, 0);
         }

         if (cb < bk * bj - 153) {
            var10000 = a[9];
            Graphics var24 = b;
            var10000.a(var24, 31, 0, 164, 95, 0, 0, 0);
         }

         if (cc > 0) {
            var10000 = a[9];
            int var34 = cw >> 1;
            Graphics var31 = b;
            var10000.a(var31, 29, 0, var34, 31, 0, 0, 0);
         }

         if (cc < bl * bj - 137) {
            var10000 = a[9];
            int var41 = cw >> 1;
            Graphics var38 = b;
            var10000.a(var38, 33, 0, var41, 153, 0, 0, 0);
         }
      }

      ax = false;
   }

   private static void F(int var0) throws Exception {
      if (var0 == 0) {
         String var1 = "UTF-8";
         j = "UTF-8";
         a = new Image[3];
         a = new h[36];
         r = false;
         s = true;
         Z = false;
         bs = r[0];
      }

      if (var0 == 1) {
         a(2);
      }
   }

   private static void G(int var0) throws Exception {
      if (var0 == 0) {
         d();
         a("/5");
         a[0] = a(0, 1, true, true);
         d();
         a("/6");
         a[9] = a(21, 1, true, true);
         d();
         aa();
         ax = true;
         r = false;
      }

      if (var0 == 1 && e > 4000) {
         t = 1;
         g = 24;
         f = 0;
         a(4);
      }

      if (var0 == 2 && (ax || aP)) {
         b.setColor(-1);
         int var11 = cx;
         int var10 = cw;
         c(b, 0, 0, var10, var11);
         h var10000 = a[0];
         Graphics var10001 = b;
         int var10002 = cw - a[0].c(0) >> 1;
         int var5 = cx - a[0].d(0) >> 1;
         int var4 = var10002;
         Graphics var2 = var10001;
         var10000.a(var2, 0, var4, var5, 0, 0, 0);
         ax = false;
      }

      if (var0 == 3) {
         a[0] = null;
      }
   }

   private static void H(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, -1, false);
         h();
         J();
         o();
         if (f == 1) {
            if (d.g == 0) {
               a[15] = a[13];
            } else if (d.g == 1) {
               a[15] = a[12];
            }

            g var101;
            (var101 = a[15]).a.o = P;
         }

         if (f != 0 && f != 2) {
            if (bZ <= 0) {
               a[16].a(26, -1);
            }

            aJ = cj != 11 || bZ > 0;
            aI = true;
            co = d[cj - 11][1];
            cp = d[cj - 11][0];
            if (cj != 11) {
               if (cj == 17) {
                  cq = d[0][1];
                  cr = d[0][0];
               } else if (cj == 12 && !ai) {
                  cq = d[6][1];
                  cr = d[6][0];
               } else if (ai) {
                  cq = d[cj - 11][1];
                  cr = d[cj - 11][0];
               } else {
                  cq = d[cj - 11 - 1][1] + 1;
                  cr = d[cj - 11 - 1][0];
               }

               cs = cq;
               ct = cr;
            } else {
               cq = co;
               cr = cp;
               cs = co;
               ct = cp;
            }

            cq = cq + ca;
            cs = cs + ca;
            co = co + bZ;
            a[24].a(-1, 1);
            a[24].a(66, 1);
         }

         cy = 0;
         if (a != null && a[15] != null) {
            a[15] = null;
         }

         an = true;
      }

      if (var0 == 3) {
         if (f == 1 || f == 3) {
            if (r) {
               c(U[ck], false);
               br = 40000;
            }

            if (bZ > 0 || aG) {
               ca = bZ;
               bZ = 0;
               d.a = d.Y;
            }
         }

         f = 5;
      }

      if (var0 == 1) {
         i();
         ab();
         switch (f) {
            case 0:
            case 2:
            default:
               break;
            case 1:
            case 3:
               int var36 = ab;
               int var3 = a((ab << 8) / ac * af);
               a[16].b(cz);
               g var10000 = a[16];
               int var10001 = ad + var3;
               int var100 = ae + -6 - 62;
               int var99 = var10001;
               g var98 = var10000;
               var10000.a = var99;
               var98.b = var100;
         }

         if (c(11) || c(5) || f != 1 && f != 3) {
            a();
         }

         if (f) {
            ab = ac;
         }

         if (aJ) {
            int var37 = cz;
            int var2 = Math.min(cz, 75);
            a[24].b(var2);
         }

         g var105;
         if (aJ && (var105 = a[24]).e > 3 && aI) {
            aI = false;
            int var108;
            int var111 = (var108 = (cp - cr) * 32 + (co - cq)) * ab / ac;
            if (100 * ab / ac > 75) {
               var111 = var108;
            }

            int var114;
            ct = (var114 = cq + cr * 32 + var111) / 32;
            cs = var114 % 32 + 1;
         } else if (aJ && a[24].a() && (ct != cp || cs != co)) {
            int var107;
            int var110 = (var107 = (cp - cr) * 32 + (co - cq)) * ab / ac;
            if (100 * ab / ac > 75) {
               var110 = var107;
            }

            int var4 = cq + cr * 32 + var110;
            if (ct != var4 / 32 || cs != var4 % 32 + 1) {
               aI = true;
               a[24].a(66, 1);
            }
         }
      }

      if (var0 == 4) {
         an = true;
      }

      if (var0 == 2) {
         if (an) {
            int var53 = cx;
            int var52 = cw;
            b(b, 0, 0, var52, var53);
            b.setColor(0);
            int var73 = cx;
            int var72 = cw;
            c(b, 0, 0, var72, var73);
            H();
            if (f == 4) {
               int var126 = cw >> 1;
               int var11 = cx;
               int var10 = var126;
               Graphics var8 = b;
               g var102;
               (var102 = a[5]).a.a(var8, 110, var10, var11, 0, 0, 0);
            } else if (f != 1 && f != 3) {
               int var125 = (cw >> 1) - 0;
               int var23 = cx - 0;
               int var22 = var125;
               Graphics var20 = b;
               g var104;
               (var104 = a[5]).a.a(var20, 110, var22, var23, 0, 0, 0);
               ac();
            } else {
               boolean var1 = false;
               if (!aG && bZ <= 0) {
                  String var115;
                  if (ck == 6 && cj == 16) {
                     var115 = a(d(1114));
                  } else if (ck == -1) {
                     var115 = d(1113);
                  } else {
                     var115 = d(1109 + ck - 1);
                  }

                  h var119 = a[1];
                  String var26 = var115;
                  var119.a(var26, null);
                  int var118 = a[1].g;
                  int var48 = 9746124;
                  b.setColor(var48);
                  int var120 = 156 - var118 - 2;
                  int var88 = cw;
                  int var87 = var120;
                  c(b, 0, var87, var88, 2);
                  int var121 = 156 + var118;
                  int var92 = cw;
                  int var91 = var121;
                  c(b, 0, var91, var92, 2);
                  int var49 = 16777215;
                  b.setColor(var49);
                  int var122 = 156 - var118;
                  int var97 = var118 * 2;
                  int var96 = cw;
                  int var95 = var122;
                  c(b, 0, var95, var96, var97);
                  a(1, 0, var115, cw >> 1, 156, 3);
               } else {
                  int var46 = 9746124;
                  b.setColor(var46);
                  int var76 = cw;
                  c(b, 0, 53, var76, 2);
                  int var80 = cw;
                  c(b, 0, 120, var80, 2);
                  int var47 = 16777215;
                  b.setColor(var47);
                  int var84 = cw;
                  c(b, 0, 55, var84, 65);
                  if (ct == 5) {
                     int var39 = cs;
                     cs = Math.min(cs, 28);
                  } else if (ct == 1) {
                     int var41 = cs;
                     cs = Math.min(cs, 31);
                  } else {
                     int var43 = cs;
                     cs = Math.min(cs, 30);
                  }

                  boolean var5 = false;
                  int var6;
                  if (bZ > 0) {
                     var6 = bY;
                  } else {
                     var6 = 519 + (cj - 11);
                  }

                  String var112 = a(a[2], a(d(var6)), 117);
                  int var56 = cw;
                  b(b, 0, 55, var56, 65);
                  a(2, 0, var112, 10, 88, 6);
                  int var61 = cx;
                  int var60 = cw;
                  b(b, 0, 0, var60, var61);
               }

               int var116 = cx + -31;
               if (aG || bZ > 0) {
                  var116 = 185;
               }

               if (!f) {
                  if (!f) {
                     a(3, 0, d(36).toUpperCase(), cw >> 1, var116, 3);
                  }

                  int var10002 = (cw >> 1) - 0;
                  int var17 = cx - 0;
                  int var16 = var10002;
                  Graphics var14 = b;
                  g var103;
                  (var103 = a[5]).a.a(var14, 110, var16, var17, 0, 0, 0);
                  ac();
               }
            }

            if (f != 4) {
               an = false;
               return;
            }
         } else {
            ac();
            if (f == 1 || f == 3) {
               int var106 = cx + -31;
               if (aG || bZ > 0) {
                  var106 = 185;
               }

               if (f) {
                  String var109 = d(38);
                  a(a[3], var109);
                  int var113 = h.e + 0;
                  int var117 = h.f;
                  int var123 = (cw >> 1) - (var113 >> 1);
                  int var124 = var106 - (var117 >> 1) - 2;
                  int var65 = var117 + 5;
                  int var64 = var113;
                  int var63 = var124;
                  int var62 = var123;
                  b(b, var62, var63, var64, var65);
                  H();
                  if ((System.currentTimeMillis() & 256L) != 0L) {
                     a(3, 0, var109.toUpperCase(), cw >> 1, var106 + 0, 3);
                     int var69 = cx;
                     int var68 = cw;
                     b(b, 0, 0, var68, var69);
                  }
               }
            }
         }
      }
   }

   private static int o() {
      if (J == null) {
         J = new int[5];

         for (int var1 = 0; var1 < 5; var1++) {
            J[var1] = -1;
         }
      }

      int var0;
      boolean var3;
      do {
         var3 = false;
         var0 = a(0, 33);

         for (int var2 = 0; var2 < 5; var2++) {
            if (J[var2] == var0) {
               var3 = true;
            }
         }
      } while (var3);

      for (int var4 = 0; var4 < 4; var4++) {
         J[var4] = J[var4 + 1];
      }

      J[4] = -1;

      for (int var5 = 4; var5 >= 0; var5--) {
         if (J[var5] == -1) {
            J[var5] = var0;
            break;
         }
      }

      return var0;
   }

   private static void I(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, i, 5);
         a(-1, -3, false);
         H();
         if (r && bH != 0) {
            c(0, true);
         }

         a[0] = null;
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
            a(94, true);
         } else {
            n = 1;
            o = n;
         }

         switch (b.a()) {
            case -1:
               a(63, true);
               break;
            case 0:
               b(63, 1073741887);
               break;
            case 1:
               b(63, 1073741889);
               break;
            case 2:
               b(63, 1073741888);
         }

         if (!b.a()) {
            a(67, true);
         } else {
            b(67, 1073741891);
         }
      }

      if (var0 == 3) {
         d[0] = n;
      }

      if (var0 == 1) {
         if (l) {
            l = false;
            a = 0L;
            bC = 1;
            if (D == 39 && E == 1) {
               cv = -1;
               return;
            }
         } else {
            c();
            q();
            int var1;
            if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
               if ((f[n] & 268435455) == 94) {
                  s = 1;
                  g = 15;
                  f = 1;
                  V = true;
                  E();
                  C();
               } else if ((f[n] & 268435455) == 62) {
                  if (U) {
                     s = 4;
                     g = 24;
                     t = 6;
                  } else {
                     s = 4;
                     g = 7;
                     aD = true;
                     E();
                     aD = false;
                     cj = 11;
                     bB = 0;
                     d.u();
                  }
               } else if ((f[n] & 268435455) == 63 || (f[n] & 268435455) == 64 || (f[n] & 268435455) == 65) {
                  s = 4;
                  g = 25;
               } else if ((f[n] & 268435455) == 67) {
                  b.a();
                  az = true;
                  s = 4;
                  g = 25;
               } else if ((f[n] & 268435455) == 68) {
                  s = 4;
                  g = 8;
                  d[2] = 0;
               } else if ((f[n] & 268435455) == 130) {
                  s = 4;
                  g = 18;
               } else if ((f[n] & 268435455) == 69) {
                  s = 4;
                  g = 23;
               } else if ((f[n] & 268435455) == 71) {
                  s = 4;
                  g = 16;
               } else if ((f[n] & 268435455) == 73) {
                  s = 4;
                  g = 24;
                  t = 2;
               } else if ((f[n] & 268435455) == 74) {
                  s = 4;
                  g = 9;
                  aD = true;
                  E();
               } else if ((f[n] & 268435455) == 86) {
                  s = 4;
                  g = 22;
                  aD = true;
               }
            }
         }

         a(true);
      }

      if (var0 == 2) {
         if (ay) {
            ax = true;
            int var10000 = (cx >> 1) - 20 + j();
            int var7 = cw;
            int var6 = var10000;
            b(b, 0, var6, var7, 125);
            H();
            ay = false;
         }

         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            if (!k) {
               int var25 = cw >> 1;
               int var2 = (cx >> 1) - 20;
               if (d) {
                  int var12 = cx;
                  int var11 = cw;
                  b(b, 0, 0, var11, var12);
               } else {
                  int var26 = var25 - (cw >> 1);
                  int var10001 = var2 + j() - 10;
                  int var10002 = cw;
                  int var16 = k() + 20;
                  int var15 = var10002;
                  int var14 = var10001;
                  int var13 = var26;
                  b(b, var13, var14, var15, var16);
               }

               c(var25, var2);
               if (bC == 0) {
                  d = false;
               }

               a(3, 0, d(60).toUpperCase(), var25, var2 + h() + 4, 3);
               d(var2 + i(), 1);
               int var20 = cx;
               int var19 = cw;
               b(b, 0, 0, var19, var20);
            }

            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         int var24 = cx;
         int var23 = cw;
         b(b, 0, 0, var23, var24);
         H();
         d = true;
      }
   }

   private static void J(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, j, 9, 0);
         a(-4, -3, false);
         H();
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
         d = d.g == 0 ? d(560) : d(559);
         a[13].a(1, -1);
         g var10000 = a[13];
         int var49 = (cw >> 1) - 48;
         g var48 = var10000;
         var10000.a = var49;
         var48.b = 104;
         a[13].a.c(7);
         a[12].a(1, -1);
         var10000 = a[12];
         int var52 = (cw >> 1) + 48;
         g var51 = var10000;
         var10000.a = var52;
         var51.b = 104;
         a[12].a.c(3);
         a[14].a(42, -1);
         var10000 = a[14];
         int var55 = (cw >> 1) - 48;
         g var54 = var10000;
         var10000.a = var55;
         var54.b = 69;
         bL = 1;
         a[4].a(c[aG][d.g == 0 ? 1 : 0], 1);
         c = d(1119);
         bf = 3;
         aL = 6;
         aM = 158;
         a[2].c(0);
         a(a[2], c, 158, 69);
         a(h.a, 0, c, 0, 1000);
         aE = 69 / (a[2].h + a[2].g);
         aC = (c[0] - 1) / aE + 1;
         aD = 0;
         a(true, aD);
         Q = false;
      }

      if (var0 == 3) {
         I = false;
         Q = false;
      }

      if (var0 == 1) {
         a[13].b(cz);
         a[12].b(cz);
         a[14].b(cz);
         if (!I) {
            q();
         } else if (d.length() == 0) {
            a(-4, -1, false);
         } else if (d.length() == 1 && aQ == -1) {
            a(-6, -1, false);
         } else {
            a(-6, -3, false);
         }

         int var1;
         if ((var1 = p()) != -1) {
            ax = true;
         }

         if (n != o) {
            o = n;
            if ((f[n] & 268435455) == 0) {
               d.g = 0;
               g var67 = a[14];
               int var58 = (cw >> 1) - 48;
               g var57 = var67;
               var67.a = var58;
               var57.b = 69;
               c = d(1119);
               a(a[2], c, 158, 69);
               a(h.a, 0, c, 0, 1000);
               aE = 69 / (a[2].h + a[2].g);
               aC = (c[0] - 1) / aE + 1;
               aD = 0;
            } else if ((f[n] & 268435455) == 1) {
               d.g = 1;
               g var68 = a[14];
               int var61 = (cw >> 1) + 48;
               g var60 = var68;
               var68.a = var61;
               var60.b = 69;
               c = d(1120);
               a(a[2], c, 158, 69);
               a(h.a, 0, c, 0, 1000);
               aE = 69 / (a[2].h + a[2].g);
               aC = (c[0] - 1) / aE + 1;
               aD = 0;
            }

            a[4].a(c[aG][d.g == 0 ? 1 : 0], 1);
            d = d.g == 0 ? d(560) : d(559);
         } else if (var1 != 18 && var1 != 5 && var1 != 11) {
            if (var1 == 19) {
               if (I) {
                  if (d.length() == 0) {
                     a(-4, -3, false);
                     d = d.g == 0 ? d(560) : d(559);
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
         } else if (I && var1 != 11) {
            if (aQ != -1 && d.length() == 1) {
               aR = 801;
               R();
            }

            if (d.length() >= 2) {
               if (aQ != -1) {
                  aR = 801;
                  R();
               }

               I = false;
               s = 1;
               g = 15;
               f = 1;
               if (d.g == 0) {
                  P = a.o;
               } else if (d.g == 1) {
                  P = b.o;
               }
            }
         } else if (!I) {
            if (Z == aH) {
               I = true;
               d = d.g == 0 ? d(560) : d(559);
               c = d(1721) + "\\^" + d + "\\^";
               a(a[2], c, 158, 69);
               a(h.a, 0, c, 0, 1000);
               aE = 69 / (a[2].h + a[2].g);
               aC = (c[0] - 1) / aE + 1;
               aD = 0;
               return;
            }

            Z = aH;
            return;
         }

         if (I) {
            R();
            ax = true;
         }

         i(d.g == 0 ? 1 : 0);
         a(true);
      }

      if (var0 == 2 && (ax || aP)) {
         if (!k) {
            int var63 = cw >> 1;
            int var2 = (cx >> 2) - 4;
            if (I && !Q) {
               int var31 = cx - 138;
               int var30 = cw;
               b(b, 0, 138, var30, var31);
            } else {
               int var35 = cx;
               int var34 = cw;
               b(b, 0, 0, var34, var35);
            }

            c(var63, var2);
            a(3, 0, d(154).toUpperCase(), var63, var2 + h(), 3);
            a[13].b();
            a[12].b();
            a[14].b();
            if ((j[1] & -2147483648) == Integer.MIN_VALUE) {
               h var69 = a[9];
               int var9 = (cw >> 1) + 48;
               Graphics var7 = b;
               var69.a(var7, 102, var9, 69, 0, 0, 0);
            }

            int var39 = cx;
            int var38 = cw;
            b(b, 0, 0, var38, var39);
            a[2].c(0);
            a(d.g == 0 ? 7 : 0, a[17], 0, d.g == 0 ? 15 : 4, d.g == 0 ? 1 : 0);
            if (I) {
               String var3 = d(1721);
               if (J) {
                  var3 = var3 + "\\^";
               }

               var3 = var3 + d;
               if (J) {
                  var3 = var3 + "\\^";
               }

               if (!J && Z != aH) {
                  a(2, 0, var3, aL, 174, 6);
               }

               if ((System.currentTimeMillis() & 256L) != 0L && (!J || Z == aH) && d.length() + (aQ == -1 ? 0 : 1) < 8) {
                  int var4 = aQ;
                  if (d.length() > 0) {
                     var4 += 32;
                  }

                  if (var4 != -1) {
                     var3 = var3 + "\\^" + (char)var4 + "\\^";
                  }

                  a(a[2], var3);
                  int var5 = h.e;
                  b.setColor(0);
                  int var44 = aL + var5;
                  c(b, var44, 178, 6, 2);
               }
            }

            int var43 = cx;
            int var42 = cw;
            b(b, 0, 0, var42, var43);
         }

         if (aG == 2 && n == o) {
            ax = false;
         }
      }

      if (var0 == 4) {
         H();
         ax = true;
         Q = true;
         w();
      }
   }

   private static void K(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, q, 9);
         a(-4, -3, false);
         H();
         bC = 1;
         a = 0L;
         ax = true;
         d = true;
      }

      if (var0 == 3) {
         d[2] = n;
      }

      if (var0 == 1) {
         if (l) {
            l = false;
            a = 0L;
            bC = 1;
            if (D == 88 && E == 1) {
               z();
               b(d(89));
               k = true;
            }
         } else {
            q();
            int var1;
            if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
               if ((f[n] & 268435455) == 85) {
                  s = 4;
                  g = 24;
                  t = 5;
               } else if ((f[n] & 268435455) == 29) {
                  s = 4;
                  g = 11;
                  t = 1;
               } else if ((f[n] & 268435455) == 205) {
                  s = 4;
                  g = 11;
                  t = 4;
               }
            } else if (var1 == 19) {
               s = 4;
               g = 6;
            }
         }

         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            if (!k) {
               int var34 = cw >> 1;
               int var2 = (cx >> 1) - 20;
               if (d) {
                  int var11 = cx;
                  int var10 = cw;
                  b(b, 0, 0, var10, var11);
               } else {
                  g var32;
                  int var3 = (var32 = a[11]).a.c(2);
                  g var33;
                  (var33 = a[11]).a.d(2);
                  int var10000 = (cw - var3) / 2 - 2;
                  int var10001 = var2 + h() + 30;
                  int var14 = var3 + 4;
                  int var13 = var10001;
                  int var12 = var10000;
                  b(b, var12, var13, var14, 84);
               }

               c(var34, var2);
               if (bC == 0) {
                  d = false;
               }

               a(3, 0, d(68).toUpperCase(), var34, var2 + h() + 4, 3);
               int var35 = var34 - 73;
               int var36 = var2 + j();
               int var19 = k();
               int var17 = var36;
               int var16 = var35;
               b(b, var16, var17, 146, var19);
               d(var2 + i(), 1);
               int var23 = cx;
               int var22 = cw;
               b(b, 0, 0, var22, var23);
               int var27 = cx;
               int var26 = cw;
               b(b, 0, 0, var26, var27);
            }

            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         int var31 = cx;
         int var30 = cw;
         b(b, 0, 0, var30, var31);
         H();
         ax = true;
         d = true;
      }
   }

   private static void L(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, n, 5);
         a(-4, -3, false);
         H();
         bC = 1;
         a = 0L;
         ax = true;
         d = true;
         if (!A) {
            switch (bG) {
               case 0:
                  b(155, false);
               case 1:
                  b(156, false);
               case 2:
                  b(166, false);
               case 3:
                  b(157, false);
               case 4:
                  b(158, false);
               case 5:
                  b(159, false);
               case 6:
                  b(160, false);
               case 7:
                  b(161, false);
               case 8:
                  b(162, false);
               case 9:
                  b(163, false);
               case 10:
                  b(164, false);
               case 11:
                  if (!T) {
                     b(165, false);
                  }
            }
         }

         b(166, true);
      }

      if (var0 == 1) {
         q();
         int var1 = p();
         if ((f[n] & 536870912) != 536870912) {
            a(-4, -3, false);
         } else {
            a(-4, -1, false);
         }

         if ((f[n] & 536870912) != 536870912 && (var1 == 18 || var1 == 5 || var1 == 11)) {
            ca = 0;
            ai = false;
            bZ = 0;
            switch (f[n] & 268435455) {
               case 155:
                  bG = 0;
                  cj = 11;
                  ai = false;
                  break;
               case 156:
                  bG = 1;
                  cj = 11;
                  ai = true;
                  bD = 0;
                  break;
               case 157:
                  bG = 3;
                  cj = 12;
                  ai = false;
                  break;
               case 158:
                  bG = 4;
                  cj = 12;
                  ai = true;
                  bD = 1;
                  break;
               case 159:
                  bG = 5;
                  ca = i[1][3];
                  cj = 13;
                  ai = false;
                  break;
               case 160:
                  bG = 6;
                  cj = 13;
                  ai = true;
                  bD = 2;
                  break;
               case 161:
                  bG = 7;
                  ca = i[2][3];
                  cj = 14;
                  ai = false;
                  break;
               case 162:
                  bG = 8;
                  cj = 14;
                  ai = true;
                  bD = 3;
                  break;
               case 163:
                  bG = 9;
                  ca = i[3][3];
                  cj = 15;
                  ai = false;
                  break;
               case 164:
                  bG = 10;
                  cj = 15;
                  ai = true;
                  bD = 4;
                  break;
               case 165:
                  bG = 11;
                  ca = i[4][3];
                  cj = 16;
                  ai = false;
                  break;
               case 166:
                  bG = 2;
                  cj = 17;
                  ai = false;
                  ca = i[0][3];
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
            byte[] var2 = d.getBytes();
            if (d.g == 0) {
               P = a.o;
               if (var2[0] == 0) {
                  d = d(560);
               }
            } else if (d.g == 1) {
               P = b.o;
               if (var2[0] == 0) {
                  d = d(559);
               }
            }
         } else if (var1 == 19) {
            s = 4;
            g = 6;
         }

         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            if (!k) {
               int var40 = cw >> 1;
               int var41 = (cx >> 1) - 20;
               if (d) {
                  int var13 = cx;
                  int var12 = cw;
                  b(b, 0, 0, var12, var13);
                  H();
               } else {
                  int var3 = a[9].d(45) + 4;
                  int var10000 = cx - var3;
                  int var17 = var3;
                  int var16 = cw;
                  int var15 = var10000;
                  b(b, 0, var15, var16, var17);
                  H();
                  g var38;
                  int var4 = (var38 = a[11]).a.c(2);
                  g var39;
                  int var5 = (var39 = a[11]).a.d(2);
                  var10000 = (cw - var4) / 2 - 2;
                  int var10001 = var41 + h() + 15;
                  int var10002 = var4 + 4;
                  int var21 = var5 * 5 + 30;
                  int var20 = var10002;
                  int var19 = var10001;
                  int var18 = var10000;
                  b(b, var18, var19, var20, var21);
               }

               c(var40, var41);
               if (bC == 0) {
                  d = false;
               }

               a(3, 0, d(74).toUpperCase(), var40, var41 + h() + 4, 3);
               int var43 = var40 - 73;
               int var44 = var41 + j();
               int var25 = k();
               int var23 = var44;
               int var22 = var43;
               b(b, var22, var23, 146, var25);
               d(var41 + i(), 1);
               int var29 = cx;
               int var28 = cw;
               b(b, 0, 0, var28, var29);
               int var33 = cx;
               int var32 = cw;
               b(b, 0, 0, var32, var33);
            }

            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         int var37 = cx;
         int var36 = cw;
         b(b, 0, 0, var36, var37);
         H();
         ax = true;
         d = true;
      }
   }

   private static void M(int var0) throws Exception {
      if (var0 == 0) {
         switch (t) {
            case 1:
               d[3] = r ? 0 : 1;
               break;
            case 2:
               d[3] = s ? 0 : 1;
            case 3:
            default:
               break;
            case 4:
               d[3] = at ? 1 : 0;
         }

         a(3, o, 9);
         a(-4, -3, false);
         H();
         bC = 1;
         a = 0L;
         ax = true;
         d = true;
      }

      if (var0 == 1) {
         int var1;
         if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
            if ((f[n] & 268435455) == 34) {
               switch (t) {
                  case 1:
                     r = true;
                     B();
                     c(0, true);
                     break;
                  case 4:
                     at = false;
                     B();
               }
            } else if ((f[n] & 268435455) == 35) {
               switch (t) {
                  case 1:
                     K();
                     r = false;
                     B();
                     break;
                  case 4:
                     at = true;
                     B();
               }
            }

            s = 4;
            g = 8;
         } else if (var1 == 19) {
            s = 4;
            g = 8;
         }

         q();
         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            int var34 = cw >> 1;
            int var2 = (cx >> 1) + 0;
            if (d) {
               int var11 = cx;
               int var10 = cw;
               b(b, 0, 0, var10, var11);
            } else {
               g var32;
               int var3 = (var32 = a[11]).a.c(2);
               g var33;
               int var4 = (var33 = a[11]).a.d(2);
               int var10000 = (cw - var3) / 2 - 2;
               int var10001 = var2 + h() + 25;
               int var10002 = var3 + 4;
               int var15 = var4 * 2 + 15;
               int var14 = var10002;
               int var13 = var10001;
               int var12 = var10000;
               b(b, var12, var13, var14, var15);
            }

            c(var34, var2);
            if (bC == 0) {
               d = false;
            }

            String var35 = "";
            switch (t) {
               case 1:
                  var35 = d(29);
                  break;
               case 4:
                  var35 = d(205);
            }

            a(3, 0, var35.toUpperCase(), var34, var2 + h(), 3);
            int var36 = var34 - 73;
            int var37 = var2 + j();
            int var19 = k();
            int var17 = var37;
            int var16 = var36;
            b(b, var16, var17, 146, var19);
            d(var2 + i(), 1);
            int var23 = cx;
            int var22 = cw;
            b(b, 0, 0, var22, var23);
            int var27 = cx;
            int var26 = cw;
            b(b, 0, 0, var26, var27);
            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         switch (t) {
            case 4:
               n = 0;
               o = 0;
            default:
               int var31 = cx;
               int var30 = cw;
               b(b, 0, 0, var30, var31);
               H();
               ax = true;
               d = true;
         }
      }
   }

   private static void N(int var0) throws Exception {
      if (var0 == 0) {
         d[5] = 0;
         a(-1, l, 9);
         aL();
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
         a(-4, -3, false);
      }

      if (var0 == 3) {
         J = M;
         K = N;
         L = O;
         u = true;
         d[4] = n;
      }

      if (var0 == 1) {
         if (l) {
            l = false;
            a = 0L;
            bC = 1;
            if (D == 97 && E == 1) {
               f = 2;
               g = 6;
               a(4);
               return;
            }
         } else {
            if (!av) {
               q();
            }

            if (e == k && !av) {
               d[5] = n;
               I = n;
               a(-4, -3, false);
               a(-1, l, 5);
               bC = 0;
               a = 0L;
               ax = true;
               return;
            }

            if (!av) {
               a(true);
            }

            int var1;
            if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
               ax = true;
               if ((f[n] & 268435455) == 95) {
                  if (ar && bS >= 2) {
                     aL();
                     a(21);
                  } else {
                     a(15);
                  }

                  Z = false;
               } else if ((f[n] & 268435455) == 68) {
                  s = 4;
                  g = 13;
                  n = true;
               } else if ((f[n] & 268435455) == 69) {
                  s = 4;
                  g = 23;
                  n = true;
               } else if ((f[n] & 268435455) == 60) {
                  s = 4;
                  g = 24;
                  t = 4;
                  n = true;
               } else if ((f[n] & 268435455) == 73) {
                  s = 4;
                  g = 24;
                  t = 3;
                  n = true;
               }
            } else if (var1 == 19) {
               ax = true;
               if (av) {
                  av = false;
                  a(-4, -3, false);
               } else {
                  if (ar && bS >= 2) {
                     aL();
                     a(21);
                  } else {
                     a(15);
                  }

                  Z = false;
               }
            }
         }
      }

      if (var0 == 2 && (ax || aP)) {
         if (!d && !aP) {
            int var21 = cx - 140;
            int var20 = cw;
            b(b, 0, 140, var20, var21);
         } else {
            L();
            int var17 = cx;
            int var16 = cw;
            b(b, 0, 0, var16, var17);
         }

         h var10000 = a[9];
         int var8 = 128 + (I << 1);
         Graphics var7 = b;
         var10000.a(var7, var8, 88, 100, 0, 0, 0);
         int var12;
         a(3, 0, a(d(var12 = 1219 + I)).toUpperCase(), 88, 22, 3);
         d = false;
         int var2 = 0;
         int var3 = 0;
         String var4 = null;
         if (ax >= 0) {
            var4 = "- " + a(a(f[ax][0]));
         } else {
            var4 = "-";
         }

         var4 = a(a[2], var4, 120);
         if (ax >= 0) {
         }

         a(2, 0, var4, 29, 41, 20);
         a(a[2], var4);
         int var22 = h.f;
         var3 = 40 + var22 + 4;

         for (int var5 = 0; var5 < 3; var5++) {
            if (var5 != ax) {
               if (f[var5][0] > 0) {
                  var2 = var5;
                  var4 = "- " + a(a(f[var5][0]));
               } else {
                  var2 = -1;
                  var4 = "-";
               }

               var4 = a(a[2], var4, 120);
               if (var2 >= 0) {
               }

               a(2, 0, var4, 29, var3 + 1, 20);
               a(a[2], var4);
               var22 = h.f;
               var3 += var22 + 4;
            }
         }

         a(172, 4, 10);
      }

      if (var0 == 4) {
         w();
      }
   }

   private static void aC() {
      bm = 100;
      bn = 52 + bm;
      a = Image.createImage(176, 156);
      a = a.getGraphics();
      bo = bn;
      bp = h.i;
      bq = h.j;
      b.setColor(16777215);
      b.fillRect(0, 52, 176, bm);
   }

   private static boolean a(Graphics var0, int var1, int var2, int var3) {
      if (a == null) {
         return true;
      }

      int var5 = (bm / 20 + 1) * 20;
      int var6;
      if ((var6 = (bn - var1) / 20) >= h.a[0] + bn / 20) {
         return true;
      }

      int var7 = var6 * 20 % var5;
      a.setColor(16777215);
      a.fillRect(0, var7, 176, 20);
      h.i = var6 > 0 ? h.a[(var6 - 1) * 3 + 1] : 0;
      h.j = h.a[var6 * 3 + 1];
      a[2].a(a, i, 88, var7 + 2, 17, false);
      var7 = (var1 - var2) % var5;
      var0.drawImage(a, 0, var7 + var2, 20);
      if (var7 + var5 < var3) {
         var0.drawImage(a, 0, var7 + var2 + var5, 20);
      }

      return false;
   }

   private static void aD() {
      a = null;
      a = null;
      h.i = bp;
      h.j = bq;
   }

   private static void O(int var0) throws Exception {
      if (var0 == 0) {
         a(-4, -1, false);
         a[2].c(0);
         i = d(99);
         a[2].c(0);
         String var1;
         if ((var1 = a.getAppProperty("MIDlet-Version")) == null || var1.equals("")) {
            var1 = "0.0.1";
         }

         i = a(i, var1);
         a(a[2], i, cw, 9999);
         h var10000 = a[2];
         String var4 = i;
         var10000.a(var4, null);
         h = cx - 32;
         aC();
      }

      if (var0 == 1) {
         int var8 = b();
         byte var2 = 2;
         if (var8 == 19) {
            a(6);
            b(8);
         } else if (var8 == 5 || var8 == 11 || var8 == 14 || var8 == 2) {
            var2 = 4;
         }

         h -= var2;
         h var9 = a[2];
         String var6 = i;
         var9.a(var6, null);
         if (h < -h.f) {
            h = cx;
         }

         bo -= var2;
         if (R) {
            bo = bn;
         }
      }

      if (var0 == 3) {
         aD();
      }

      if (var0 == 2) {
         H();
         b.setColor(16777215);
         b.fillRect(0, 52, 176, bm);
         b.setClip(0, 52, 176, bm);
         a[2].c(0);
         R = a(b, bo, 52, bm);
         b.setClip(0, 0, 176, 208);
      }

      if (var0 == 4) {
         w();
      }
   }

   private static void P(int var0) throws Exception {
      if (var0 == 0) {
         d = true;
         c = true;
         a(-2, -1, false);
         f = 5;
         if (a != 12) {
            n(2);
         }

         if (bE != -1) {
            a(116, bE, -1, -1, -1);
            bE = -1;
         }

         w = true;
      }

      if (var0 == 1) {
         c();
         aw();
         M();
         if (c != null) {
            if (W) {
               W = false;
            } else {
               c.v();
            }
         }

         if ((p() == 19 || aP) && bL != 27 && !X) {
            Z = true;
            a(12);
            K();
         }

         if (av == 0 && m() > 0) {
            b(n(), true);
         }

         u = false;
      }

      if (var0 == 2) {
         L();
         ax();
      }
   }

   private static void Q(int var0) throws Exception {
      if (var0 == 0) {
         a = 0;
         if (ar) {
            a(-1, -1, false);
         } else {
            a(-1, -6, false);
         }

         ax = true;
         bk = g.a[0][2];
         bl = g.a[0][3];

         for (int var1 = 0; var1 < e.length; var1++) {
            if (e[var1].e[10] == 1) {
               int var9 = e[var1].e[8] / 12;
               int var8 = bk;
               bk = Math.min(bk, var9);
               int var11 = e[var1].e[9] / 12;
               int var10 = bl;
               bl = Math.min(bl, var11);
            }
         }

         if (bl * bj < 137) {
            cc = 0;
            P = true;
         } else {
            cc = 0 > (a(d.Q) - (cx >> 1)) / 12 ? 0 : (a(d.Q) - (cx >> 1)) / 12;
            P = false;
         }

         if (cc > bl * bj - 137) {
            cc = 0 > bl * bj - 137 ? 0 : bl * bj - 137;
         }

         if (bk * bj < 153) {
            cb = 0;
            O = true;
         } else {
            O = false;
            cb = 0 > (a(d.R) + (cw >> 1)) / 12 ? 0 : (a(d.R) + (cw >> 1)) / 12;
         }

         if (cb > bk * bj - 153) {
            cb = 0 > bk * bj - 153 ? 0 : bk * bj - 153;
         }
      }

      if (var0 == 1) {
         aA();
         ax = false;
      }

      if (var0 == 2) {
         if (a < 5) {
            ax = true;
            a++;
         }

         if (ax || aP) {
            L();
            ax = false;
         }

         aB();
         if (ar) {
            a(1024 + bS, a[bS][2] + 0, a[bS][3], a[bS][4] == 1, a[bS][5] == 1, a[bS][6]);
            h var10000 = a[9];
            Graphics var10001 = b;
            int var4 = (System.currentTimeMillis() & 256L) != 0L ? 40 : 41;
            Graphics var3 = var10001;
            var10000.a(var3, var4, 167, 180, 0, 0, 0);
         }
      }

      if (var0 == 4) {
         w();
      }
   }

   private static void R(int var0) throws Exception {
      if (var0 == 0) {
         a(-4, -3, false);
         bC = 1;
         a = 0L;
         ax = true;
         d();
         a("/DIA");
         a = new m[26];
         h = new int[26];
         int[] var1 = new int[26];

         for (int var2 = 0; var2 < 26; var2++) {
            a[var2] = new m();
            a[var2].a(var2);
            a[var2].b(0);
            var1[var2] = aU / 512;
            h[var2] = aU;
         }

         a(-1, h, 5, 1);
         String var16 = "/" + c(bs);

         for (int var3 = 0; var3 < 26; var3++) {
            if (!k(var1[var3])) {
               b(var16, var1[var3]);
            }
         }

         d();
         a("/6");
         a[15] = a(31, 1, true, true);
         H = new int[5];
         d.g = 0;
         i = false;
         n(0);
      }

      if (var0 == 3) {
         H = null;
         a = null;
         h = null;
      }

      if (var0 == 1) {
         if (!i) {
            q();
         }

         int var14;
         if ((var14 = p()) != 18 && var14 != 5 && var14 != 11) {
            if (var14 == 19) {
               if (i) {
                  i = false;
                  a(-4, -3, false);
                  n(0);
               } else {
                  s = 4;
                  g = 6;
               }
            } else if (var14 == 13 && !i) {
               if (d.g == 0 && (j[1] & -2147483648) != Integer.MIN_VALUE) {
                  d.g = 1;
               } else if (d.g == 1) {
                  d.g = 0;
               }
            }
         } else if (!i) {
            bL = 7;
            aG = 3;
            a[4].a(c[aG][1], 1);
            i = true;
            a(-4, -1, false);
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
            boolean var17 = false;
            n(5);
         }

         if (i) {
            i(1);
            P();
            d.o();
         }

         ab();
         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            H();
            if (i) {
               Q();
               ac();
            } else {
               int var15 = cw >> 1;
               int var18 = cx >> 1;
               a(3, 0, "Playing as " + (d.g == 0 ? a(d(570)) : a(d(563))), var15, var18 - (var18 >> 1) - (var18 >> 2), 33);
               a(3, 0, "Press 7 to change", var15, var18 - (var18 >> 1) - (var18 >> 2), 17);
               c(var15, var18);
               a(3, 0, "Conversations", var15, var18 + h(), 3);
               int var10000 = var15 - 73;
               int var10001 = var18 + j();
               int var9 = k();
               int var7 = var10001;
               int var6 = var10000;
               b(b, var6, var7, 146, var9);
               d(var18 + i(), 1);
            }

            int var13 = cx;
            int var12 = cw;
            b(b, 0, 0, var12, var13);
            ax = false;
         }
      }
   }

   private static void S(int var0) throws Exception {
      if (var0 == 0) {
         a(-4, -1, false);
         a(-1, 0);
         if (a != 12) {
            H();
         }

         h = 0;
         bC = 1;
         a = 0L;
         ax = true;
         c = true;
         d = true;
      }

      if (var0 == 1) {
         int var1;
         if ((var1 = p()) == 19) {
            s = 4;
            g = a;
            b(8);
         } else if (var1 != 12 && var1 != 4) {
            if (var1 == 10 || var1 == 3) {
               h--;
               if (h < 0) {
                  h = 0;
               } else {
                  b(8);
               }

               ax = true;
            }
         } else {
            h++;
            if (h >= 5) {
               h = 4;
            } else {
               b(8);
            }

            ax = true;
         }

         a(true);
      }

      if (var0 == 2 && (ax || aP)) {
         if (a == 12 && d) {
            L();
         }

         if (!k) {
            int var48 = cw >> 1;
            int var2 = (cx >> 1) - 20;
            if (d) {
               int var28 = cx;
               int var27 = cw;
               b(b, 0, 0, var27, var28);
            } else {
               g var45;
               int var3 = (var45 = a[0]).a.c(17);
               int var10000 = (cw - var3) / 2 - 2;
               int var10001 = var2 + h() + 30;
               int var31 = var3 + 4;
               int var30 = var10001;
               int var29 = var10000;
               b(b, var29, var30, var31, 110);
            }

            c(var48, var2);
            a(3, 0, d(69).toUpperCase(), var48, var2 + h() + 4, 3);
            int var23;
            i = d(var23 = 913 + h);
            i = a(a[2], i, 126);
            int var50 = var48 - 73;
            int var54 = var2 + j();
            int var36 = k();
            int var34 = var54;
            int var33 = var50;
            b(b, var33, var34, 146, var36);
            int var49 = a[2].g;
            h var18;
            (var18 = a[2]).g = 10;
            a(2, 0, i, var48 - 63 + 0, var2 + i() + -38 + 0, 20);
            h var51 = a[2];
            int var21 = var49;
            var51.g = var21;
            int var40 = cx;
            int var39 = cw;
            b(b, 0, 0, var39, var40);
            if (s == 0 && bC == 0 && !a) {
               a(2, 0, h + 1 + "/" + 5, var48, var2 + i() + 44, 17);
               if (h > 0) {
                  g var46;
                  h var52 = (var46 = a[14]).a;
                  Graphics var55 = b;
                  int var10002 = var48 - 63 + 0;
                  int var9 = var2 + i() + 51;
                  int var8 = var10002;
                  Graphics var5 = var55;
                  var52.a(var5, 41, 0, var8, var9, 0, 0, 0);
               }

               if (4 > h) {
                  g var47;
                  h var53 = (var47 = a[14]).a;
                  Graphics var56 = b;
                  int var57 = var48 + 63 - 0;
                  int var16 = var2 + i() + 51;
                  int var15 = var57;
                  Graphics var12 = var56;
                  var53.a(var12, 40, 0, var15, var16, 0, 0, 0);
               }
            }
         }

         ax = false;
      }

      if (var0 == 4) {
         w();
         int var44 = cx;
         int var43 = cw;
         b(b, 0, 0, var43, var44);
         H();
         ax = true;
         d = true;
      }
   }

   private static void T(int var0) throws Exception {
      if (var0 == 0) {
         if (t == 6) {
            a[24] = 0;
         } else {
            a[24] = 6;
         }

         d[8] = 1;
         a(8, p, 9);
         if (t == 1) {
            Image var45 = a[0];
            a(b, var45, 0, 0, 20);
         } else if (t != 4 && t != 3) {
            H();
         }

         if (t == 1) {
            a(-1, -3, false);
         } else {
            a(-4, -3, false);
         }

         bC = 1;
         a = 0L;
         ax = true;
         c = true;
         d = true;
      }

      if (var0 == 1) {
         if (l) {
            l = false;
            a = 0L;
            bC = 1;
            if (D == 89) {
               a(8);
               return;
            }
         } else {
            q();
            int var1 = p();
            if (s != 0) {
               var1 = 0;
            }

            if (var1 == 18 || var1 == 5 || var1 == 11) {
               if ((f[n] & 268435455) == 6) {
                  switch (t) {
                     case 1:
                        s = 4;
                        g = 3;
                        r = true;
                        c(0, true);
                        break;
                     case 2:
                        K();
                        cv = -1;
                        return;
                     case 3:
                        if (bL == 0 && av == 0 && m() == 0 && !X && bO == 0) {
                           aG = false;
                           aH = false;
                           ai = false;
                           B();
                           A();
                        }

                        cv = -1;
                        return;
                     case 4:
                        if (bL == 0 && av == 0 && m() == 0 && !X && bO == 0) {
                           aG = false;
                           aH = false;
                           ai = false;
                           B();
                           A();
                        }

                        f = 2;
                        g = 6;
                        a(4);
                        return;
                     case 5:
                        z();
                        s = 2;
                        f(89);
                        break;
                     case 6:
                        s = 4;
                        g = 7;
                        aD = true;
                        E();
                        aD = false;
                        cj = 11;
                        bB = 0;
                        d.u();
                  }
               } else if ((f[n] & 268435455) == 7) {
                  s = 4;
                  g = a;
                  if (t == 1) {
                     g = 3;
                  }
               }
            } else if (var1 == 19 && t != 1) {
               s = 4;
               g = a;
            }
         }

         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
            d = true;
         }

         if (ax || aP) {
            if (t == 1) {
               Image var49 = a[0];
               a(b, var49, 0, 0, 20);
            }

            if (t == 4 || t == 3) {
               L();
            }

            if (t == 5) {
               H();
            }

            if (!k) {
               int var59 = cw >> 1;
               int var2 = (cx >> 1) - 20;
               if (!d && a != 12) {
                  g var57;
                  (var57 = a[11]).a.c(2);
                  boolean var3 = false;
                  g var58;
                  int var4 = (var58 = a[11]).a.d(2);
                  int var32 = var4 * 2 + 20;
                  int var31 = cw;
                  b(b, 0, 120, var31, var32);
               } else {
                  int var28 = cx;
                  int var27 = cw;
                  b(b, 0, 0, var27, var28);
               }

               c(var59, var2 + 0);
               if (!a) {
                  String var60 = "";
                  String var61 = "";
                  switch (t) {
                     case 1:
                        var60 = d(29);
                        var61 = d(28);
                        break;
                     case 2:
                        var60 = d(73);
                        var61 = d(39);
                        break;
                     case 3:
                        var60 = d(73);
                        var61 = d(39);
                        break;
                     case 4:
                        var60 = d(60);
                        var61 = d(97);
                        break;
                     case 5:
                        var60 = d(85);
                        var61 = d(88);
                        break;
                     case 6:
                        var60 = d(62);
                        var61 = d(42);
                  }

                  a(3, 0, var60.toUpperCase(), var59, var2 + h() + 4, 3);
                  int var10000 = var59 - 73;
                  int var10001 = var2 + j();
                  int var36 = k() + 0;
                  int var34 = var10001;
                  int var33 = var10000;
                  b(b, var33, var34, 146, var36);
                  byte var5 = -29;
                  byte var6 = 24;
                  if (t == 6) {
                     var5 = -40;
                     var6 = 38;
                  } else if (t == 5) {
                     var5 = -43;
                  }

                  var61 = a(a[2], var61, 126);
                  int var7 = a[3].g;
                  h var8;
                  (var8 = a[3]).g = 10;
                  if (d || a == 12) {
                     a(2, 0, var61, var59, var2 + i() + var5 + 2, 17);
                  }

                  h var63 = a[3];
                  int var11 = var7;
                  var63.g = var11;
                  d(var2 + i() + var6 - 0, 1);
               }

               int var40 = cx;
               int var39 = cw;
               b(b, 0, 0, var39, var40);
            }

            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         n = 1;
         int var44 = cx;
         int var43 = cw;
         b(b, 0, 0, var43, var44);
         if (t == 1) {
            Image var53 = a[0];
            a(b, var53, 0, 0, 20);
         } else {
            H();
         }

         ax = true;
         d = true;
      }

      if (var0 == 5) {
         n = 1;
      }
   }

   private static void U(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, -1, false);
         bC = 1;
         a = 0L;
         B();
      }

      int var1;
      if (var0 == 1 && ((var1 = p()) == 5 || var1 == 11)) {
         a(6);
      }

      if (var0 == 2) {
         Image var17 = a[0];
         a(b, var17, 0, 0, 20);
         if (!k && (System.currentTimeMillis() & 512L) != 0L) {
            a(3, 4, d(38).toUpperCase(), cw >> 1, cx - 37, 3);
            a(3, 4, d(38).toUpperCase(), cw >> 1, cx - 39, 3);
            a(3, 4, d(38).toUpperCase(), (cw >> 1) + 1, cx - 38, 3);
            a(3, 4, d(38).toUpperCase(), (cw >> 1) - 1, cx - 38, 3);
            a(3, 0, d(38).toUpperCase(), cw >> 1, cx - 38, 3);
         }

         a(1, 4, d(100), (cw >> 1) - 1, cx - 5, 3);
         a(1, 4, d(100), (cw >> 1) + 1, cx - 5, 3);
         a(1, 4, d(100), cw >> 1, cx - 5 - 1, 3);
         a(1, 4, d(100), cw >> 1, cx - 5 + 1, 3);
         a(1, 0, d(100), cw >> 1, cx - 5, 3);
      }

      if (var0 == 4) {
         w();
      }
   }

   private static void V(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, q, 9);
         a(85, true);
         o = n;
         a(-4, -3, false);
         bC = 1;
         a = 0L;
         ax = true;
         c = true;
      }

      if (var0 == 3) {
         d[2] = n;
      }

      if (var0 == 1) {
         q();
         int var1;
         if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
            if ((f[n] & 268435455) == 29) {
               s = 4;
               g = 14;
               t = 1;
            } else if ((f[n] & 268435455) == 205) {
               s = 4;
               g = 14;
               t = 4;
            }
         } else if (var1 == 19) {
            s = 4;
            g = 12;
         }

         a(true);
      }

      if (var0 == 2) {
         ax = true;
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            L();
            int var17 = cw >> 1;
            int var2 = cx >> 1;
            c(var17, var2);
            a(3, 0, d(68).toUpperCase(), var17, var2 + h(), 3);
            int var10000 = var17 - 73;
            int var10001 = var2 + j();
            int var8 = k();
            int var6 = var10001;
            int var5 = var10000;
            b(b, var5, var6, 146, var8);
            d(var2 + i(), 1);
            int var12 = cx;
            int var11 = cw;
            b(b, 0, 0, var11, var12);
            int var16 = cx;
            int var15 = cw;
            b(b, 0, 0, var15, var16);
            ax = false;
         }
      }

      if (var0 == 4) {
         w();
      }
   }

   private static void W(int var0) throws Exception {
      if (var0 == 0) {
         switch (t) {
            case 1:
               d[3] = r ? 0 : 1;
               break;
            case 2:
               d[3] = s ? 0 : 1;
            case 3:
            default:
               break;
            case 4:
               d[3] = at ? 1 : 0;
         }

         a(3, o, 9);
         a(-4, -3, false);
         bC = 1;
         a = 0L;
         ax = true;
      }

      if (var0 == 1) {
         int var1;
         if ((var1 = p()) == 18 || var1 == 5 || var1 == 11) {
            if ((f[n] & 268435455) == 34) {
               switch (t) {
                  case 1:
                     r = true;
                     b(9);
                     B();
                     break;
                  case 4:
                     at = false;
                     B();
               }
            } else if ((f[n] & 268435455) == 35) {
               switch (t) {
                  case 1:
                     K();
                     r = false;
                     B();
                     break;
                  case 4:
                     at = true;
                     B();
               }
            }

            s = 4;
            g = 13;
         } else if (var1 == 19) {
            s = 4;
            g = 13;
         }

         q();
         a(true);
      }

      if (var0 == 2) {
         if (j && !a[11].a()) {
            ax = true;
         }

         if (ax || aP) {
            L();
            int var19 = cw >> 1;
            int var2 = (cx >> 1) + 0;
            c(var19, var2);
            String var3 = "";
            switch (t) {
               case 1:
                  var3 = d(29);
                  break;
               case 4:
                  var3 = d(205);
            }

            a(3, 0, var3.toUpperCase(), var19, var2 + h(), 3);
            int var10000 = var19 - 73;
            int var10001 = var2 + j();
            int var10 = k();
            int var8 = var10001;
            int var7 = var10000;
            b(b, var7, var8, 146, var10);
            d(var2 + i(), 1);
            int var14 = cx;
            int var13 = cw;
            b(b, 0, 0, var13, var14);
            int var18 = cx;
            int var17 = cw;
            b(b, 0, 0, var17, var18);
            ax = false;
         }
      }

      if (var0 == 4) {
         w();
         switch (t) {
            case 4:
               n = 0;
               o = 0;
         }
      }
   }

   private static void X(int var0) throws Exception {
      if (var0 == 0) {
         a(-1, -1, false);
         J();
         if (!az) {
            b.a(d(36), 0);
         }
      }

      if (var0 == 1) {
         int var1 = p();
         byte var2 = 0;
         switch (var1) {
            case 1:
            case 8:
               var2 = 21;
               break;
            case 2:
            case 14:
               var2 = 32;
               break;
            case 3:
            case 10:
               var2 = 23;
               break;
            case 4:
            case 12:
               var2 = 24;
               break;
            case 5:
            case 11:
            case 18:
               var2 = 25;
            case 6:
            case 7:
            case 9:
            case 13:
            case 15:
            case 16:
            case 17:
            default:
               break;
            case 19:
               var2 = 26;
         }

         if (b.a(var2)) {
            a(6);
            K();
         }
      }

      if (var0 == 2) {
         b.a(b);
      }

      if (var0 == 4) {
         b.a(false);
      }

      if (var0 == 5) {
         b.a(true);
      }
   }

   f(Object var1, Object var2) {
      Object var5 = var2;
      Object var4 = var1;
      f var3 = this;
      super();
      a = var3;
      cv = -1;
      aV = true;
      a = (MIDlet)var4;
      a = (Display)var5;
      var3.aH();
      aI();
      d = System.currentTimeMillis();
      var3.c = d;
      a(false, 50, 8);
      a(false, 52, 10);
      a(false, 54, 12);
      a(false, 56, 14);
      a(false, 53, 11);
      e();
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
      b();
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

      this.c();
   }

   static {
      a = c.a;
      b = c.b;
      int[][] var10000 = new int[][]{{29, 85, 21}, {51, 46, 13}, {58, 32, 12}};
      int[] var20 = new int[]{15};
      b = c.a;
      var10000 = new int[][]{{0, 0}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {0, 7}, {2, 7}, {1, 7}, {1, 7}, {1, 7}, {1, 15}, {0, 0}, {0, 15}};
      int[] var22 = new int[]{0, -5376, 1536, -2560, 4864, -2048, 2560, 512, 3328, 4352, 0, 2816, -3328, 4352, -2560, 512, -4864, -2048, -1536, -2560};
      int[] var23 = new int[]{
         785, 788, 791, 794, 797, 800, 803, 806, 809, 812, 815, 818, 821, 824, 827, 830, 833, 836, 839, 842, 845, 848, 851, 854, 857, 860, 863, 866, 869
      };
      int[] var24 = new int[]{563, 564, 565, 566, 567, 568, 569, 570, 571, 572, 573, 574, 575};
      int[] var25 = new int[]{1224, 1226, 1228, 1230, 1232, 1234, 1236, 1238, 1240, 1242, 1244, 1246, 1248, 1250, 1252, 1254, 1256, 1258, 1260, 1262, 1264};
      String[] var26 = new String[]{"/12", "/13", "/14", "/15", "/16", "/17", "/18", "/19", "/20", "/21", "/22", "/23", "/24", "/25"};
      int[] var27 = new int[]{5, 3, 2, 3, 3, 2, 2, 5, 2, 1, 2, 3, 3, 1};
      int[] var28 = new int[]{-1, -1, -1, -1, -1, -1, -1, -1};
      String[] var29 = new String[]{"null", "null", "null", "null", "null", "null", "null", "null"};
   }

   protected final void a() {
      if (cv < 0) {
         cw = 176;
         cx = 208;
         a(System.currentTimeMillis());
         cv = 0;
         new Thread(this).start();
      }
   }

   private static void aG() {
      a = (byte[][])null;
   }

   protected static void b() {
      if (!aO) {
         aO = true;
         g.c();
      }
   }

   protected final void c() {
      if (aO) {
         long var1;
         b = var1 = System.currentTimeMillis();
         d = var1;
         this.c = var1;
         aO = false;
         this.aH();
         aP = true;
         if (!aV) {
            this.repaint();
         }

         aL();
      }
   }

   public final void sizeChanged(int var1, int var2) {
      cw = var1;
      cx = var2;
   }

   private void aH() {
      if (a != null && a.getCurrent() != this) {
         a.setCurrent(this);
      }

      this.setFullScreenMode(true);
   }

   private static void aI() {
      aK();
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
               long var1 = System.currentTimeMillis();
               this.c = Math.min(this.c, var1);
               if (cy >= 0) {
                  if (cy == 0) {
                     Thread.yield();
                  } else {
                     Thread.sleep(cy);
                  }
               } else {
                  Thread.sleep(Math.max(1L, cY - (var1 - this.c)));
               }

               this.c = System.currentTimeMillis();
            } else {
               this.c = Math.min(this.c, System.currentTimeMillis());
               Thread.sleep(1L);
            }
         }
      } catch (Exception var3) {
         cv = -1;
      }

      aG();
      a.notifyDestroyed();
   }

   public final void paint(Graphics var1) {
      this.a(var1);
   }

   private void a(Graphics var1) {
      if (!aO && !aV) {
         aV = true;
         aJ();
         b = System.currentTimeMillis();
         cz = (int)(b - d);
         if (cz < 0) {
            cz = 0;
         }

         if (cz > 1000) {
            cz = 1000;
         }

         d = b;
         cA = cA + cz;
         cB++;

         try {
            if (aR && m()) {
               b = d = c;
            } else {
               d = var1;
               b = var1;
            }

            this.aE();
            if (aR && aT) {
               boolean var2 = false;
               if (m()) {
                  var1.drawImage(b, 0, 0, 20);
                  cS = 0;
               }
            }
         } catch (Exception var4) {
            cv = -1;
         }

         aV = false;
      }
   }

   protected final void keyPressed(int var1) {
      int var2 = 1 << b(var1);
      cG |= var2;
      cF |= var2;
   }

   protected final void keyReleased(int var1) {
      int var2 = 1 << b(var1);
      cH |= var2;
      cF &= ~var2;
   }

   private static void aJ() {
      cC = cG;
      cD = cH;
      cE = cF;
      cG = 0;
      cH = 0;
      if (cJ > 0) {
         if (cJ != Integer.MAX_VALUE) {
            cJ = cJ - cz;
         }

         aL();
      }
   }

   private static void aK() {
      b = new Hashtable();
      a = new Hashtable();
   }

   private static void a(boolean var0, int var1, int var2) {
      Hashtable var3 = null;
      Integer var4 = new Integer(var1);
      if (var0) {
         var3 = b;
      } else {
         var3 = a;
      }

      if ((Integer)var3.get(var4) != null) {
         var3.remove(var4);
      }

      var3.put(var4, new Integer(var2));
   }

   private static byte b(int var0) {
      Integer var1 = new Integer(var0);
      if (a == null) {
         return 0;
      } else {
         Integer var2;
         if ((var2 = (Integer)a.get(var1)) != null) {
            return var2.byteValue();
         } else {
            return (var2 = (Integer)b.get(var1)) != null ? var2.byteValue() : 0;
         }
      }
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
      int var0 = 24;

      while (--var0 >= 0) {
         if ((cE & 1 << var0) != 0) {
            return var0;
         }
      }

      return -1;
   }

   public static boolean b(int var0) {
      return (cE & 1 << var0) != 0;
   }

   public static int c() {
      if (cC == 0) {
         return -1;
      }

      int var0 = 24;

      while (--var0 >= 0) {
         if ((cC & 1 << var0) != 0) {
            return var0;
         }
      }

      return -1;
   }

   private static int p() {
      if (cD == 0) {
         return -1;
      }

      int var0 = 24;

      while (--var0 >= 0) {
         if ((cD & 1 << var0) != 0) {
            return var0;
         }
      }

      return -1;
   }

   private static boolean j(int var0) {
      return (cC & 1 << var0) != 0;
   }

   public static boolean c(int var0) {
      return (cD & 1 << var0) != 0;
   }

   static final int a(int var0) {
      return var0 + (cK >> 1) >> 8;
   }

   private static void a(long var0) {
      if (a == null) {
         a = new Random(var0);
      } else {
         a.setSeed(var0);
      }
   }

   static int a(int var0, int var1) {
      if (var1 != var0) {
         int var2;
         if ((var2 = a.nextInt()) < 0) {
            var2 *= -1;
         }

         return var0 + var2 % (var1 - var0);
      } else {
         return var1;
      }
   }

   private static int c(int var0, int var1) {
      return (int)((long)var0 * var1 + (cK >> 1) >> 8);
   }

   static int b(int var0, int var1) {
      return (int)(((long)var0 << 8 << 1) / var1 + 1L) >> 1;
   }

   private static InputStream a(String var0) {
      return "".getClass().getResourceAsStream(var0);
   }

   static void a(String var0) {
      cZ = 1;
      a(var0, null, 0);
   }

   private static void a(String var0, byte[] var1, int var2) {
      if (k == null || var0 == null || var0.compareTo(k) != 0) {
         d();
         k = var0;
         k = var1;
         da = var2;
         a = b(k);
         b = (short)e();
         c = (short)e();
         e = new short[c];

         for (int var3 = 0; var3 < c; var3++) {
            e[var3] = (short)e();
         }

         dc = 0;
         aM();
      }
   }

   private static InputStream b(String var0) {
      InputStream var1 = null;
      if (cZ == 3) {
         var1 = new ByteArrayInputStream(k, da, k.length - da);
      } else if (cZ != 2 && cZ == 1) {
         var1 = a(var0);
      }

      return var1;
   }

   private static void aM() {
      int var0;
      if (dc == c - 1) {
         var0 = b - e[dc];
      } else {
         var0 = e[dc + 1] - e[dc];
      }

      W = new int[var0 + 1];

      for (int var1 = 0; var1 < var0 + 1; var1++) {
         W[var1] = f();
      }
   }

   static void d() {
      aN();
      if (cZ == 3) {
         k = null;
      }
   }

   private static void aN() {
      if (a != null) {
         try {
            a.close();
         } catch (Exception var1) {
         }

         a = null;
      }

      db = 0;
   }

   static int b(int var0) {
      int var1 = c - 1;

      while (var1 >= 0 && e[var1] > var0) {
         var1--;
      }

      if (dc != var1) {
         dc = var1;
         d();
         if (dc == 0) {
            String var2 = k;
            k = null;
            a(var2);
         } else {
            a = b(k + "." + dc);
            aM();
         }
      } else if (a == null) {
         if (dc == 0) {
            String var5 = k;
            k = null;
            a(var5);
         } else {
            a = b(k + "." + dc);
         }
      }

      var0 -= e[dc];
      int var6 = W[var0];
      int var3 = W[var0 + 1] - W[var0];
      Y(var6);
      aW = false;
      if (var3 > 0) {
         cN = d() & 0xFF;
         var3--;
      }

      return var3;
   }

   static byte[] a(int var0) {
      int var1 = b(var0);
      B var2 = null;
      a((byte[])(var2 = new byte[var1]), 0, ((Object[])var2).length);
      return (byte[])var2;
   }

   private static void Y(int var0) {
      if (db != var0) {
         if (db > var0) {
            aN();
            if (dc == 0) {
               a = b(k);
            } else {
               a = b(k + "." + dc);
            }
         } else {
            var0 -= db;
         }

         Z(var0);
      }
   }

   private static void Z(int var0) {
      if (var0 != 0) {
         if (cZ == 3) {
            db += var0;

            try {
               while (var0 > 0) {
                  var0 = (int)(var0 - a.skip(var0));
               }
            } catch (Exception var2) {
            }
         } else {
            if (l == null) {
               l = new byte[256];
            }

            while (var0 > 256) {
               a(l, 0, 256);
               var0 -= 256;
            }

            if (var0 > 0) {
               a(l, 0, var0);
            }
         }
      }
   }

   static int d() {
      int var0 = 0;

      try {
         var0 = a.read();
      } catch (Exception var2) {
      }

      db++;
      return var0;
   }

   static int e() {
      return d() & 0xFF | (d() & 0xFF) << 8;
   }

   static int f() {
      return d() & 0xFF | (d() & 0xFF) << 8 | (d() & 0xFF) << 16 | (d() & 0xFF) << 24;
   }

   private static int a(byte[] var0, int var1, int var2) {
      int var3 = var1;
      int var4 = var2;
      int var5 = 0;

      try {
         while (var4 > 0) {
            var5 = a.read(var0, var3, var4);
            var4 -= var5;
            var3 += var5;
         }
      } catch (Exception var7) {
      }

      db += var2;
      return var2;
   }

   private static Object a(int var0) {
      b(var0);
      dd = 0;
      Object var2 = a(a);
      db = db + dd;
      return var2;
   }

   static final int a(Graphics var0) {
      return var0.getClipX();
   }

   static final int b(Graphics var0) {
      return var0.getClipY();
   }

   static final int c(Graphics var0) {
      return var0.getClipWidth();
   }

   static final int d(Graphics var0) {
      return var0.getClipHeight();
   }

   static final void a(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.clipRect(var1, var2, var3, var4);
   }

   static final void b(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.setClip(var1, var2, var3, var4);
   }

   static final boolean a(Graphics var0) {
      return var0 != null;
   }

   private static void f(int var0, int var1, int var2, int var3) {
      b.drawLine(var0, var1, var2, var3);
   }

   static final void c(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.fillRect(var1, var2, var3, var4);
   }

   static final void b(int var0, int var1, int var2, int var3) {
      b.drawRect(var0, var1, var2, var3);
   }

   private static void c(int var0, int var1, int var2, int var3, int var4, int var5) {
      b.drawRoundRect(var0, var1, var2, var3, var4, var5);
   }

   private static void d(int var0, int var1, int var2, int var3, int var4, int var5) {
      b.fillRoundRect(var0, var1, var2, var3, var4, var5);
   }

   private static void a(Graphics var0, Image var1, int var2, int var3, int var4) {
      try {
         var0.drawImage(var1, var2, var3, var4);
      } catch (Exception var19) {
      }
   }

   static final void a(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
      if (var10 != 0) {
         if ((var10 & 4) != 0) {
            var3 = var6;
            var6 = var7;
            var7 = var3;
            var3 = var6;
         }

         var1 = h.a(var1, var6, var7, var10);
      }

      int var11 = var0.getTranslateX();
      int var12 = var0.getTranslateY();
      var0.translate(-var11, -var12);
      var0.drawRGB(var1, var2, var3, var4 + var11, var5 + var12, var6, var7, var8);
      var0.translate(var11, var12);
   }

   private static int a(byte[] var0, int var1, short var2) {
      var0[var1++] = (byte)(var2 & 0xFF);
      var0[var1++] = (byte)(var2 >>> 8 & 0xFF);
      return var1;
   }

   private static byte a(byte[] var0, int var1) {
      return var0[var1];
   }

   static short a(byte[] var0, int var1) {
      return (short)(var0[var1++] & 0xFF | (var0[var1] & 255) << 8);
   }

   static void a(Object var0, int var1, Object var2, int var3, int var4) throws Exception {
      System.arraycopy(var0, var1, var2, var3, var4);
   }

   private static Object a(InputStream var0) {
      Object[] var1 = null;

      try {
         int var2;
         int var4 = (var2 = a(var0)) >> 4;
         int var5 = var2 & 7;
         int var3;
         if ((var2 & 8) != 0) {
            var3 = b(var0);
         } else {
            var3 = a(var0);
         }

         switch (var5) {
            case 0:
               byte[] var18 = new byte[var3];

               for (int var23 = 0; var23 < var3; var23++) {
                  var18[var23] = (byte)a(var0);
               }

               var1 = var18;
               break;
            case 1:
               short[] var17 = new short[var3];
               if (var4 == 0) {
                  for (int var22 = 0; var22 < var3; var22++) {
                     var17[var22] = (byte)a(var0);
                  }
               } else {
                  for (int var21 = 0; var21 < var3; var21++) {
                     var17[var21] = (short)b(var0);
                  }
               }

               var1 = var17;
               break;
            case 2:
               int[] var16 = new int[var3];
               if (var4 == 0) {
                  for (int var20 = 0; var20 < var3; var20++) {
                     var16[var20] = (byte)a(var0);
                  }
               } else if (var4 == 1) {
                  for (int var19 = 0; var19 < var3; var19++) {
                     var16[var19] = (short)b(var0);
                  }
               } else {
                  for (int var7 = 0; var7 < var3; var7++) {
                     var16[var7] = c(var0);
                  }
               }

               var1 = var16;
               break;
            default:
               Object[] var6;
               switch (var5 = var5 & 3) {
                  case 0:
                     if (var4 == 2) {
                        var6 = (Object[])(new byte[var3][]);
                     } else {
                        var6 = (Object[])(new byte[var3][][]);
                     }
                     break;
                  case 1:
                     if (var4 == 2) {
                        var6 = (Object[])(new short[var3][]);
                     } else {
                        var6 = (Object[])(new short[var3][][]);
                     }
                     break;
                  default:
                     if (var4 == 2) {
                        var6 = (Object[])(new int[var3][]);
                     } else {
                        var6 = (Object[])(new int[var3][][]);
                     }
               }

               for (int var13 = 0; var13 < var3; var13++) {
                  var6[var13] = a(var0);
               }

               var1 = var6;
         }
      } catch (Exception var14) {
      }

      return var1;
   }

   private static int a(InputStream var0) throws Exception {
      int var1;
      if ((var1 = var0.read()) >= 0) {
         dd++;
      }

      return var1;
   }

   private static int b(InputStream var0) throws Exception {
      return a(var0) & 0xFF | (a(var0) & 0xFF) << 8;
   }

   private static int c(InputStream var0) throws Exception {
      return a(var0) & 0xFF | (a(var0) & 0xFF) << 8 | (a(var0) & 0xFF) << 16 | (a(var0) & 0xFF) << 24;
   }

   private static int a(InputStream var0, byte[] var1, int var2, int var3) {
      int var4 = var2;
      int var5 = var3;
      int var6 = 0;

      try {
         while (var5 > 0) {
            var6 = var0.read(var1, var4, var5);
            var5 -= var6;
            var4 += var6;
         }
      } catch (Exception var8) {
      }

      dd += var3;
      return var3;
   }

   private static String c(int var0) {
      switch (var0) {
         case 0:
            return l;
         case 1:
            return m;
         case 2:
            return n;
         case 3:
            return o;
         case 4:
            return p;
         case 5:
            return q;
         case 6:
            return r;
         case 7:
            return s;
         case 8:
            return t;
         case 9:
            return u;
         case 10:
            return v;
         case 11:
            return w;
         case 12:
            return x;
         case 13:
            return y;
         case 14:
            return z;
         default:
            return null;
      }
   }

   private static int d(InputStream var0) {
      int var1 = 0;

      try {
         var1 = a(var0);
         V[var1] = c(var0);
         if (V[var1] > 512) {
            V[var1] = 512;
         }

         k[var1] = new int[V[var1] + 1];

         for (int var2 = 1; var2 < V[var1] + 1; var2++) {
            k[var1][var2] = c(var0);
         }

         b[var1] = new byte[k[var1][V[var1]]];
         a(var0, b[var1], 0, b[var1].length);
      } catch (Exception var3) {
         new StringBuffer().append("exception during loading ").append(var3);
      }

      return var1;
   }

   private static void a(String var0, int var1) {
      aa(var1);
      a(var0);
      b(var1);
      if (X == null) {
         X = new int[40];

         for (int var2 = 0; var2 < 40; var2++) {
            X[var2] = -1;
         }

         b = new byte[40][];
         k = new int[40][];
         V = new int[40];
      }

      X[var1] = d(a);
      d();
   }

   private static void b(String var0, int var1) {
      if (X != null && b != null) {
         a(var0);
         b(var1);
         X[var1] = d(a);
         d();
      }
   }

   private static String d(int var0) {
      int var1 = var0 >> 9;
      int var2 = var0 & 511;

      try {
         int var3;
         return (var3 = k[var1][var2 + 1] - k[var1][var2]) == 0 ? null : new String(b[var1], k[var1][var2], var3, j);
      } catch (Exception var4) {
         return null;
      }
   }

   private static void aa(int var0) {
      if (X != null) {
         int var1;
         if ((var1 = X[var0]) == -1) {
            return;
         }

         k[var1] = null;
         b[var1] = null;
         V[var1] = 0;
         X[var0] = -1;
      }
   }

   private static String a(String var0, String var1) {
      return a(var0, new String[]{var1});
   }

   private static String a(String var0, String[] var1) {
      String var5 = "";
      if (var0.indexOf(37) < 0) {
         return var0;
      }

      int var3 = 0;
      int var6 = 0;

      do {
         if ((var6 = var0.indexOf(37, var6)) < 0 || var6 == var0.length() - 1) {
            var5 = var5 + var0.substring(var3);
            var6 = -1;
         } else if (var0.charAt(var6 + 1) == 's') {
            int var4 = -1;
            if (var6 + 2 < var0.length()) {
               var4 = var0.charAt(var6 + 2) - '0';
            }

            if (var4 >= 0 && var4 <= 9) {
               var5 = var5 + var0.substring(var3, var6);
               var5 = var5 + var1[var4];
               var6 = var3 = var6 + 3;
            } else {
               var6++;
            }
         } else {
            var6++;
         }
      } while (var6 >= 0);

      return var5;
   }

   private static boolean k(int var0) {
      if (X == null) {
         return false;
      } else {
         return var0 >= 40 ? false : X[var0] >= 0;
      }
   }

   private static void aO() {
      if (a != null) {
         try {
            a.closeRecordStore();
         } catch (RecordStoreException var1) {
         }

         a = null;
      }
   }

   private static void c(String var0) throws RecordStoreException {
      a = RecordStore.openRecordStore(var0, true);
   }

   private static byte[] a(String var0) {
      return b(var0);
   }

   private static byte[] b(String var0) {
      byte[] var1 = null;

      try {
         c(var0);
         if (a.getNumRecords() > 0) {
            var1 = a.getRecord(1);
         }
      } catch (RecordStoreException var3) {
         new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var3);
         var1 = null;
      }

      aO();
      return var1;
   }

   private static void a(String var0, byte[] var1) {
      a(var0, var1, 0, var1.length);
   }

   private static void a(String var0, byte[] var1, int var2, int var3) {
      try {
         c(var0);
         if (a.getNumRecords() > 0) {
            a.setRecord(1, var1, var2, var3);
         } else {
            a.addRecord(var1, var2, var3);
         }
      } catch (RecordStoreException var5) {
      }

      aO();
   }

   public static void d(int var0) {
      if (var0 != de || Y == null) {
         de = var0;
         if (Y == null) {
            Y = new int[256];
         }

         int var1 = 256;

         while (var1 > 0) {
            Y[--var1] = var0;
         }
      }
   }

   public static void d(Graphics var0, int var1, int var2, int var3, int var4) {
      int var7 = a(var0);
      int var8 = b(var0);
      int var9 = c(var0);
      int var10 = d(var0);
      int var11 = var1 > var7 ? var1 : var7;
      int var12 = var2 > var8 ? var2 : var8;
      int var13 = (var1 + var3 < var7 + var9 ? var1 + var3 : var7 + var9) - var11;
      int var14 = (var2 + var4 < var8 + var10 ? var2 + var4 : var8 + var10) - var12;
      if (var13 > 0 && var14 > 0) {
         b(var0, var11, var12, var13, var14);
         if (var13 * var14 < 256) {
            int var22 = var14;
            int var21 = var13;
            int var20 = var12;
            int var19 = var11;
            int var18 = var13;
            int[] var16 = Y;
            a(var0, var16, 0, var18, var19, var20, var21, var22, true, true, 0);
         } else {
            var13 += var11;
            var14 += var12;

            for (int var5 = var11; var5 < var13; var5 += 16) {
               for (int var6 = var12; var6 < var14; var6 += 16) {
                  int var29 = var6;
                  int var28 = var5;
                  int[] var25 = Y;
                  a(var0, var25, 0, 16, var28, var29, 16, 16, true, true, 0);
               }
            }
         }

         b(var0, var7, var8, var9, var10);
      }
   }

   private static boolean m() {
      return cS != 0 || cR != 0;
   }

   static final int[] a(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
      aU = var7;
      cP = var4;
      cQ = var5;
      if ((cO & 3456) != 0) {
         if ((var6 & 4) != 0) {
            cP = var5;
            cQ = var4;
            var4 = cP;
            var5 = cQ;
         }

         var1 = h.a(var1, var4, var5, var6);
      }

      h.a(var1, var4, var5);
      return null;
   }
}
