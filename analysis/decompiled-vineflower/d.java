import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class d implements l {
   static h[] a = null;
   static boolean[] a = null;
   static h[] b = null;
   static boolean[][] a = (boolean[][])null;
   static boolean[][] b = (boolean[][])null;
   static h[] c = null;
   public static int a;
   static int b;
   static int c = 0;
   static int d = 0;
   static int e = 0;
   static int f = 0;
   static int g;
   static int[] a;
   static int h;
   static boolean a = false;
   static int i;
   static boolean b;
   static int[][] a = new int[][]{
      {6, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 20, 21, 43, 44, 45, 46, 47, 48, 48, 50, 51, 52, 53, 56, 57, 58, 59},
      {4, 0, 15, 4, 16, 23},
      {5, 0, 10, 3},
      {15, 17, 38, 4},
      {7, 0},
      {8, 0, 3, 5, 8},
      {11, 0, 1, 2, 3, 6},
      {16, 0, 3, 4},
      {10, 0, 1, 9},
      {12, 1, 2, 3, 4, 5, 12},
      {13, 0},
      {3, 0, 1, 3, 12, 38, 9, 20, 49, 30, 57, 2, 32, 22, 52, 54, 21, 14, 15, 51, 10, 35, 13}
   };
   static int[][] b = new int[][]{{6, 7}};
   static Image[][] a;
   static Image[][] b;
   static d[] a = new d[5];
   static int[][] c = new int[20][4];
   static int j;
   public d a = null;
   public int k;
   public int l;
   public int m;
   public int n;
   public int o;
   static int[] b = null;
   public int p;
   public int q;
   public int r;
   public int s;
   static int t = 0;
   static int u = 2304;
   static int v = 0;
   static int w = 0;
   static int x;
   static int y;
   static int z;
   static boolean c;
   static boolean d;
   static boolean e;
   static boolean f;
   public d[] b;
   public static int A;
   public static int B = 6;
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
   public static int J = 100;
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
   public static int[] f = new int[]{100, 200, 300, 400, 500, 600, 700, 800, 900, 1000, 1100, 1200, 1300, 1400, 1500, 1600, 1700, 1800, 1900, 2000, 9999};
   public static int[][] d = new int[][]{{0, 41}, {11, 42}, {12, 43}, {13, 44}, {27, 45}, {0, 45}, {12, 46}, {13, 52}, {14, 53}, {27, 47}};
   public static int aa;
   public static int ab;
   public static int ac;
   public static int ad;
   g a;
   g b;
   public static int[] g = new int[4];
   public static boolean h;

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
      a = (boolean[][])null;
      b = (boolean[][])null;
      c = null;
   }

   static boolean a(int var0) {
      if (a[var0] && a[var0] == null) {
         int var1 = 0;
         if (var0 == 6) {
            var1 = f.cm;
         }

         a[var0] = f.a(var0, 1 << var1, true, true);
         if (a[var0] != null) {
            a[var0].c(var1);
         }

         return false;
      } else {
         return true;
      }
   }

   static void a(int var0) {
      if (a[var0] != null && var0 < 21) {
         a[var0].a(0, f.a(0 + var0 * 2));
         a[var0].a(1, f.a(1 + var0 * 2));
         a[var0].o = 0;
      }
   }

   static void d() {
      for (int var0 = 0; var0 < 21; var0++) {
         if (!a[var0] || var0 == 6) {
            a[var0] = null;
         }
      }
   }

   static boolean b(int var0) {
      for (int var1 = 0; var1 < 55; var1++) {
         if (a[var0][var1]) {
            if (b[var0] == null) {
               b[var0] = new h();
               b[var0] = f.a(var0, d(var0), false, false);
            } else {
               c[var0] = new h();
               c[var0] = f.a(var0, d(var0), false, false);
               c[var0].a(b[var0]);
            }

            return false;
         }
      }

      return true;
   }

   static boolean a(int var0, boolean var1, boolean var2) {
      if (b[var0] == null) {
         return true;
      }

      f.d();
      f.a(f.a[var0]);

      h var7;
      for (int var3 = 0; var3 < (var7 = b[var0]).q; var3++) {
         if (c[var0] == null) {
            b[var0].b();
         } else {
            c[var0].b();
         }

         for (int var4 = 0; var4 < f.R[var0]; var4++) {
            if (c(var0, var4) == var3 && a[var0][var4]) {
               if (c[var0] == null) {
                  b[var0].c(c(var0, var4));
                  b[var0].a(var4, f.a(var4));
               } else {
                  b[var0].c(c(var0, var4));
                  b[var0].a(var4, f.a(var4));
                  c[var0].c(c(var0, var4));
                  c[var0].a(var4, f.a(var4));
               }

               if (var1) {
                  if (c[var0] == null) {
                     b[var0].o = var4;
                     b[var0].b(0, -1);
                  } else {
                     c[var0].o = var4;
                     c[var0].b(0, -1);
                  }
               }
            }
         }

         if (c[var0] == null) {
            b[var0].b(var3);
            b[var0].a(var3);
            b[var0].c();
         } else {
            c[var0].b(var3);
            c[var0].a(var3);
            c[var0].c();
            b[var0].a(c[var0]);
         }
      }

      if (var1 && var2) {
         if (c[var0] != null) {
            h var5;
            (var5 = c[var0]).a(true);
         }

         h var6;
         (var6 = b[var0]).a(true);
      }

      c[var0] = null;
      return false;
   }

   public static void e() {
      a = new Image[a.length][];

      for (int var0 = 0; var0 < a.length; var0++) {
         a[var0] = new Image[a[var0].length];
      }

      b = new Image[b.length][];

      for (int var1 = 0; var1 < b.length; var1++) {
         b[var1] = new Image[b[var1].length];
      }
   }

   private void C() {
      this.k();
      switch (this.G) {
         case 4:
            if (this.a == null) {
               this.a = new g(b[this.L], this.S, this.T);
               this.a.a(this.M, -1);
               return;
            }
            break;
         case 6:
            this.e[5] = 0;
            this.e[6] = 0;
            if (this.a == null) {
               this.a = new g(a[this.L], this.S, this.T);
               this.a.a(this.M, 1);
               this.a.a(this.a.b() - 1);
            }

            f.b(this);
            return;
         case 10:
            return;
         case 15:
            if (this.a == null) {
               this.a = new g(b[this.L], this.S, this.T);
               this.a.a(this.M, -1);
            }

            a(0, this);
            e = false;
            f = false;
            if (f.P != this.e[1] && f.cj == 16 && (f.ck == 5 || f.ck == 3)) {
               this.e[1] = f.P;
               this.e[4] = f.Q;
               return;
            }
            break;
         case 16:
            if (this.a == null) {
               if (a[this.L] == null) {
                  return;
               }

               this.a = new g(a[this.L], this.S, this.T);
            }

            if (this.e[5] == 1) {
               this.g = true;
            }

            if (!this.g) {
               f.b(this);
               return;
            }
            break;
         case 17:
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
         case 18:
            if (this.a == null) {
               this.a = new g(f.a[9], 0, 0);
               return;
            }
            break;
         case 26:
            if (this.a == null) {
               this.a = new g(a[this.L], this.S, this.T);
               this.a.a(this.M, -1);
               return;
            }
            break;
         case 51:
            if (this.a == null) {
               this.a = new g(f.a[6], f.a(this.R), f.a(this.Q));
               return;
            }
            break;
         case 53:
            this.e[4] = 1;
      }
   }

   static void f() {
      for (int var0 = 0; var0 < 5; var0++) {
         f(var0);
      }
   }

   private static void f(int var0) {
      d var1 = a[var0];
      Object var2 = null;

      while (var1 != null) {
         label48: {
            var2 = var1.b;
            if (var1.G == 16
               || var1.G == 4
               || var1.G == 6
               || var1.G == 17
               || var1.G == 25
               || var1.G == 26
               || var1.G == 27
               || var1.G == 14
               || var1.G == 5
               || var1.G == 19
               || var1.G == 22
               || var1.G == 23
               || var1.G == 2) {
               var1.k();
               if (!var1.c()) {
                  break label48;
               }
            }

            var1.j();
         }

         var1 = (d)var2;
      }
   }

   static d a(int var0) {
      if (var0 == -2) {
         return f.d;
      }

      for (int var1 = 0; var1 < 5; var1++) {
         d var2;
         if ((var2 = a(var0, var1)) != null) {
            return var2;
         }
      }

      return null;
   }

   static d a(int var0, int var1) {
      if (var0 == -2) {
         return f.d;
      }

      for (d var2 = a[var1]; var2 != null; var2 = var2.b) {
         if (var2.H == var0) {
            return var2;
         }
      }

      return null;
   }

   static void g() {
      for (int var0 = 0; var0 < 5; var0++) {
         g(var0);
      }
   }

   private static void g(int var0) {
      d var1 = a[var0];
      if (f.af) {
         for (j = 0; var1 != null; var1 = var1.b) {
            if (var1.G == 10) {
               for (int var2 = 0; var2 < f.T[f.ck]; var2++) {
                  g.a(null, 0, 30, var2);
               }
            }

            if (var1.G == 16 && var1.e[6] == 0) {
               var1.W |= 4;
               var1.E();
               var1.W &= -5;
            }
         }
      }

      for (d var3 = a[var0]; var3 != null; var3 = var3.b) {
         if (var3.G == 10) {
            for (int var4 = 0; var4 < f.T[f.ck]; var4++) {
               g.a(null, 0, 30, var4);
            }
         }

         var3.E();
      }
   }

   static void h() {
      for (int var0 = 0; var0 < 5; var0++) {
         h(var0);
      }
   }

   private static void h(int var0) {
      while (a[var0] != null) {
         a[var0].a = null;
         a[var0].D();
      }

      a[var0] = null;
   }

   private static void a(d var0, int var1) {
      var0.F = var1;
      d var2 = null;

      d var3;
      for (var3 = a[var1]; var3 != null && var0.c() > var3.c(); var3 = var3.b) {
         var2 = var3;
      }

      var0.c = var2;
      var0.b = var3;
      if (var2 == null) {
         a[var1] = var0;
      } else {
         var2.b = var0;
      }

      if (var3 != null) {
         var3.c = var0;
      }
   }

   static void b(int var0) {
      for (d var1 = a[var0]; var1 != null; var1 = var1.b) {
         if ((var1.W & 1) != 0) {
            a(var1);
            var1.W &= -2;
         }
      }
   }

   static void a(d var0) {
      if (var0.b != null && var0.c() > var0.b.c() || var0.c != null && var0.c() < var0.c.c()) {
         int var1 = var0.F;
         var0.D();
         a(var0, var1);
      }
   }

   private void D() {
      if (this.c != null) {
         this.c.b = this.b;
      } else {
         a[this.F] = this.b;
      }

      if (this.b != null) {
         this.b.c = this.c;
      }

      this.F = -1;
      this.b = null;
      this.c = null;
   }

   static void i() {
      for (int var0 = 0; var0 < 5; var0++) {
         i(var0);
      }
   }

   private static void i(int var0) {
      for (d var1 = a[var0]; var1 != null; var1 = var1.b) {
         var1.C();
      }
   }

   private void a(int[] var1) {
      this.G = var1[0];
      this.H = var1[1];
      int var6;
      this.R = (var6 = var1[2]) << 8;
      int var7;
      this.Q = (var7 = var1[3]) << 8;
      this.L = -1;
      this.N = -1;
      switch (this.G) {
         case 1:
         case 21:
            break;
         case 2:
         case 7:
         case 8:
         case 9:
         case 11:
         case 12:
         case 14:
         case 22:
         case 24:
         case 25:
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
         default:
            this.G = -1;
            break;
         case 3:
            this.e = new int[13];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            this.e[6] = var1[10];
            this.e[7] = var1[11];
            this.e[8] = var1[12];
            this.e[9] = var1[13];
            this.e[10] = var1[14];
            this.e[11] = var1[15];
            this.e[12] = var1[16];
            break;
         case 4:
            this.e = new int[27];
            this.e[13] = 0;
            if (g == 0 && var1[6] != -1) {
               this.e[1] = var1[6];
               this.e[2] = var1[7];
               this.e[3] = var1[8];
               this.e[0] = var1[5];
               this.e[4] = var1[24];
               this.L = var1[4];
            } else if (g == 1 && var1[11] != -1) {
               this.e[1] = var1[11];
               this.e[2] = var1[12];
               this.e[3] = var1[13];
               this.e[0] = var1[10];
               this.e[4] = var1[25];
               this.L = var1[9];
            }

            this.e[24] = var1[22];
            this.e[5] = var1[19];
            this.e[6] = var1[14];
            this.e[7] = var1[15];
            this.e[8] = var1[16];
            this.e[15] = var1[17];
            this.e[17] = var1[18];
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
            this.e[21] = var1[20];
            this.e[22] = var1[21];
            this.e[25] = var1[23] - 1;
            if (this.e[25] >= 0) {
               if (f.a(4, this.e[25])) {
                  this.g = true;
               } else {
                  this.e[17] = 1;
               }
            }

            if (this.e[25] < 0 && this.e[7] > 0) {
               j(this.H);
            }
            break;
         case 5:
            this.e = new int[6];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            break;
         case 6:
            this.P = 100;
            this.L = var1[4];
            this.g = false;
            this.e = new int[7];
            this.e[0] = var1[5];
            this.e[1] = var1[6];
            this.e[2] = var1[7];
            this.e[3] = var1[8];
            this.e[4] = var1[9];
            this.e[5] = 0;
            this.M = this.e[1];
            break;
         case 10:
            this.P = 0;

            for (int var5 = 0; var5 < f.T[f.ck]; var5++) {
               g.a(var5, f.a(this.R), f.a(this.Q));
            }
            break;
         case 13:
            this.P = 100;
            b = new int[4];
            this.b(f.d);
            break;
         case 15:
            this.e = new int[7];
            this.P = 100;
            this.M = 0;
            this.O = 0;
            this.g = false;
            if (g == 0) {
               this.e[1] = var1[5];
               this.e[2] = var1[6];
               this.e[3] = var1[7];
               this.e[4] = var1[8];
               this.L = var1[4];
            } else if (g == 1) {
               this.e[1] = var1[10];
               this.e[2] = var1[11];
               this.e[3] = var1[12];
               this.e[4] = var1[13];
               this.L = var1[9];
            }

            this.N = this.e[2];
            this.b = new d[8];
            break;
         case 16:
            if (var1[13] == 1) {
               this.G = -1;
               return;
            }

            this.L = var1[5];
            this.P = var1[8];
            this.g = var1[4] == 0;
            this.e = new int[7];
            this.e[0] = var1[6];
            this.e[1] = var1[7];
            this.e[2] = var1[9] + (this.H > 10000 ? 10000 : 0);
            this.e[3] = var1[10];
            this.e[4] = var1[11];
            this.e[5] = var1[12];
            this.e[6] = var1[14];
            if (this.P > 100) {
               this.e[6] = 1;
            }

            int var8;
            this.Q = this.Q + ((var8 = this.e[4]) << 8);
            break;
         case 17:
            if (var1[13] == 1) {
               this.G = -1;
               return;
            }

            this.P = var1[8];
            this.L = var1[5];
            this.M = var1[6];
            this.g = var1[4] == 0;
            this.e = new int[7];
            this.e[0] = var1[7];
            this.e[2] = var1[10] + (this.H > 10000 ? 10000 : 0);
            this.e[3] = var1[11];
            this.e[1] = var1[9] + 10000;
            this.e[4] = var1[12];
            this.e[5] = -1;
            int var9;
            this.Q = this.Q + ((var9 = this.e[4]) << 8);
            break;
         case 18:
            this.P = 100;
            this.e = new int[6];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.g = false;
            i = 150;
            b = true;
            break;
         case 19:
            this.e = new int[2];
            this.e[1] = var1[5];
            this.e[0] = var1[4];
            break;
         case 20:
            this.e = new int[17];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            this.e[6] = var1[10];
            this.e[7] = var1[11];
            this.e[8] = var1[12];
            this.e[9] = var1[13];
            this.e[10] = var1[14];
            this.e[11] = var1[15];
            this.e[12] = var1[16];
            this.e[13] = var1[17];
            this.e[14] = var1[18];
            this.e[15] = var1[19];
            this.e[16] = var1[20];
            break;
         case 23:
            this.e = new int[1];
            this.e[0] = var1[4];
            this.P = 1000;
            break;
         case 26:
            this.P = var1[11];
            this.L = var1[5];
            this.M = var1[8];
            this.g = var1[4] == 0;
            this.e = new int[8];
            this.e[0] = var1[6];
            this.e[1] = var1[7] - 1;
            this.e[2] = var1[8];
            this.e[3] = var1[9];
            this.e[4] = var1[10];
            this.e[5] = var1[12];
            this.e[6] = var1[13];
            if (f.a(this.e[0], this.e[1])) {
               if (f.h[this.e[0]][8] == 1) {
                  this.e[7] = 1;
                  this.M = this.e[3];
               } else {
                  this.G = -1;
                  this.g = true;
               }
            }
            break;
         case 51:
            this.e = new int[2];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.g = false;
            this.P = 100;
            break;
         case 52:
            this.e = new int[11];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            this.e[6] = var1[10];
            this.e[7] = var1[11];
            this.e[8] = var1[12];
            this.e[9] = var1[13];
            this.e[10] = var1[14];
            break;
         case 53:
            if (var1[8] == 1) {
               this.G = -1;
               return;
            }

            this.e = new int[5];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            break;
         case 54:
            this.e = new int[5];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            break;
         case 55:
            this.e = new int[6];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            break;
         case 56:
            this.e = new int[10];
            this.e[0] = var1[4];
            this.e[1] = var1[5];
            this.e[2] = var1[6];
            this.e[3] = var1[7];
            this.e[4] = var1[8];
            this.e[5] = var1[9];
            this.e[6] = var1[10];
            this.e[7] = var1[11];
            this.e[8] = var1[12];
      }

      if (this.L > -1 && this.G != 15 && this.G != 4 && this.L < 21) {
         a[this.L] = true;
      }

      this.W |= 1;
   }

   final void j() {
      if (this.a != null) {
         if (this.G == 15) {
            this.a.b(f.cz * J / 100);
         } else {
            this.a.b(f.cz);
         }
      }

      if ((this.U != this.R || this.V != this.Q) && !this.b()) {
         this.W |= 1;
      }

      this.U = this.R;
      this.V = this.Q;
      switch (this.G) {
         case -1:
            this.D();
            break;
         case 4:
            if (f.bL == 0) {
               f.a(this, 1);
            }

            if (f.bL != 1 || f.aF != this.H) {
               this.J();
            }

            if (f.bL == 0 && !this.g) {
               f.a(this, 0);
               return;
            }
            break;
         case 6:
            this.N();
            return;
         case 10:
            return;
         case 13:
            return;
         case 15:
            c = c - f.cz;
            c = c > 0 ? c : 0;
            if (f.aK) {
               return;
            }

            if (f.av != 0 && !f.ad) {
               return;
            }

            if (f.bO != 0) {
               return;
            }

            if (f.ad && C != this.H && C != -2) {
               return;
            }

            g(this);
            f(this);
            return;
         case 16:
            if (this.e[5] == 1 && a(this.R, this.Q, f.d.R, f.d.Q) <= 7680) {
               this.g = false;
               this.e[5] = 0;
               return;
            }
            break;
         case 17:
            this.e[5] = this.M;
            return;
         case 18:
            if (f.bL != 0) {
               this.g = true;
            } else if (f.ax < 0) {
               this.g = true;
            } else if (f.f[f.ax][5] == 1) {
               this.g = true;
            } else {
               this.g = false;
            }

            if (f.ae) {
               this.g = false;
            }

            if (this.g) {
               return;
            }

            label190: {
               if ((this.S - f.d.S < 0 ? -(this.S - f.d.S) : this.S - f.d.S) < 40 && (this.T - f.d.T < 0 ? -(this.T - f.d.T) : this.T - f.d.T) < 40) {
                  if (b) {
                     i = i - f.cz;
                     if (i < 0) {
                        i = 0;
                        b = false;
                     }
                     break label190;
                  }

                  i = i + f.cz;
                  if (i <= 150) {
                     break label190;
                  }
               }

               i = 150;
               b = true;
            }

            if (f.ae) {
               this.R = f.bv;
               this.Q = f.bw;
            } else {
               for (int var1 = 0; var1 < 5; var1++) {
                  int var2 = 2;
                  if (var1 > 0) {
                     var2 = 6 + 3 * (var1 - 1);
                  }

                  if (f.f[f.ax][var2] >= 0) {
                     this.R = f.f[f.ax][18 + (var1 << 1) + 0] << 8;
                     this.Q = f.f[f.ax][18 + (var1 << 1) + 1] << 8;
                     break;
                  }
               }
            }

            this.k();
            if (this.c()) {
               this.a.a(28, -1);
               if (this.F != 1) {
                  this.D();
                  a(this, 1);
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
                  a(this, 2);
               }
            }

            int var8 = this.T;
            int var7 = this.S;
            g var6 = this.a;
            this.a.a = var7;
            var6.b = var8;
            return;
         case 56:
            if (this.e[0] == 1) {
               d(this);
               return;
            }
      }
   }

   private boolean b() {
      return this.G == 27 || this.G == 102;
   }

   private void E() {
      if (this.G != 52
         && this.G != 13
         && this.G != 55
         && this.G != 53
         && this.G != 54
         && this.G != 5
         && this.G != 3
         && this.G != 20
         && this.G != 1
         && this.G != -1
         && (this.G != 24 || this.e[0] == 0)
         && this.G != 23
         && this.G != 25
         && this.G != 100
         && this.G != 101
         && this.G != 102
         && this.G != 200
         && this.G != 201
         && this.G != 2
         && this.G != 7
         && this.G != 27
         && this.G != 19) {
         if (this.G != 18) {
            this.k();
         }

         label206:
         if (this.G == 18) {
            this.k();
            if (this.a != null) {
               g var51 = this.a;
               if (this.a.d == 28) {
                  int var23 = this.T;
                  int var22 = this.S;
                  g var21 = this.a;
                  this.a.a = var22;
                  var21.b = var23;
                  break label206;
               }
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

            int var26 = this.T;
            int var25 = this.S;
            g var24 = this.a;
            this.a.a = var25;
            var24.b = var26;
         }

         if ((this.G == 10 || this.G == 18 || this.G == 100 || this.c()) && !this.g) {
            switch (this.G) {
               case 4:
                  if (f.bL == 24 && this.Q > f.d.Q && this.H > 0) {
                     return;
                  }

                  if (this.a != null) {
                     if (this.e[9] != 6) {
                        g var41 = this.a;
                        this.a.a.c(c(this.L, this.e[1]));
                        g var42 = this.a;
                        this.a.a.o = this.e[1];
                     } else {
                        g var43 = this.a;
                        g var54 = this.a;
                        this.a.a.c(this.a.e);
                     }

                     int var32 = this.T;
                     int var31 = this.S;
                     g var30 = this.a;
                     this.a.a = var31;
                     var30.b = var32;
                     if (f.bL == 2) {
                        g[0] = this.S - 10;
                        g[1] = this.T - 50;
                        g[2] = this.S + 12;
                        g[3] = this.T + 5;
                        f.a(g, false);
                     }

                     if (f.bL == 2) {
                        this.a.b();
                     } else {
                        g var44 = this.a;
                        g var52 = this.a;
                        int var14 = this.a.c;
                        int var13 = this.a.b;
                        int var12 = this.a.a;
                        int var10 = this.a.d;
                        Graphics var9 = f.b;
                        h var8 = this.a.a;
                        this.a.a.a(var9, var10, 0, var12, var13, var14, 0, 0);
                     }

                     if (f.bL == 2) {
                        if (f.a(g, false) || f.a(g, true)) {
                           g[0] = g[0] - 11;
                           g[1] = g[1] - 11;
                           g[2] = g[2] + 11;
                           g[3] = g[3] + 11;
                        }

                        if (f.af) {
                           b(g);
                           return;
                        }
                     }
                  }
                  break;
               case 10:
                  g.a(f.b, 0, 30, 0);
                  if (f.am) {
                     return;
                  }
                  break;
               case 15:
                  if (this.a == null) {
                     this.a = new g(b[this.L], this.S, this.T);
                     a(this.a);
                     a(0, this);
                  }

                  if (this.a != null) {
                     int var1 = this.e[1];
                     int var2 = this.L;
                     if (e) {
                        byte var3 = 0;
                        byte var4 = 5;
                        if (g == 0) {
                           var3 += 5;
                           var4 += 5;
                        }

                        for (int var5 = var3; var5 < var4; var5++) {
                           int var6 = d[var5][0];
                           int var7 = d[var5][1];
                           var6 = b(var2, var6);
                           var7 = b(var2, var7);
                           if (var6 == var1) {
                              var1 = var7;
                              break;
                           }
                        }
                     } else if (f) {
                        var2 = 2;
                        byte var56;
                        if (g == 0) {
                           var56 = 26;
                        } else {
                           var56 = 25;
                        }

                        var1 = b(2, var56);
                     }

                     g var39 = this.a;
                     this.a.a.c(c(var2, var1));
                     g var40 = this.a;
                     this.a.a.o = var1;
                     int var29 = this.T;
                     int var28 = this.S;
                     g var27 = this.a;
                     this.a.a = var28;
                     var27.b = var29;
                     g[0] = this.S - 10;
                     g[1] = this.T - 50;
                     g[2] = this.S + 10;
                     g[3] = this.T + 2;
                     this.a.b();
                     boolean var57 = false;
                     if (f.a(g, false)) {
                        var57 = true;
                     }

                     if (f.a(g, true)) {
                        var57 = true;
                     }

                     if (var57) {
                        g[0] = g[0] - 17;
                        g[1] = g[1] - 17;
                        g[2] = g[2] + 17;
                        g[3] = g[3] + 17;
                     }

                     if (f.af) {
                        b(g);
                        return;
                     }
                  }
                  break;
               case 16:
                  if (f.af && this.e[6] == 0) {
                     if ((this.W & 4) != 0) {
                        g var45 = this.a;
                        this.a.a.o = 0;
                        g var46 = this.a;
                        g.a(0, this.a.a, this.e[0], f.a(this.R), f.a(this.Q) - this.e[4], 0);
                     }
                  } else if (this.a != null) {
                     g var47 = this.a;
                     this.a.a.o = 0;
                     g var48 = this.a;
                     int var10002 = this.e[0];
                     int var19 = this.T - this.e[4];
                     int var18 = this.S;
                     int var17 = var10002;
                     Graphics var16 = f.b;
                     h var15 = this.a.a;
                     this.a.a.a(var16, var17, var18, var19, 0, 0, 0);
                  }

                  if (f.af && this.e[6] == 1) {
                     g var49 = this.a;
                     this.a.a.a(g, this.e[0], this.S, this.T, 0);
                     b(g);
                     return;
                  }
                  break;
               case 17:
                  return;
               case 18:
                  if (f.at) {
                     return;
                  }

                  if (this.a != null && f.d > 1) {
                     this.a.b();
                  }
                  break;
               case 19:
                  return;
               case 26:
                  if (this.a != null) {
                     int var35 = this.T - this.e[5];
                     int var34 = this.S;
                     g var33 = this.a;
                     this.a.a = var34;
                     var33.b = var35;
                     this.a.b();
                     if (f.af) {
                        g var50 = this.a;
                        g var53 = this.a;
                        g var55 = this.a;
                        this.a.a.a(g, this.a.d, this.a.e, this.S, this.T, 0);
                        b(g);
                        return;
                     }
                  }
                  break;
               case 51:
                  if (this.e[0] == 1) {
                     int var38 = this.T;
                     int var37 = this.S;
                     g var36 = this.a;
                     this.a.a = var37;
                     var36.b = var38;
                     this.a.b();
                     return;
                  }
                  break;
               case 56:
                  return;
            }
         }
      }
   }

   private boolean c() {
      if (this.G != 56 && this.G != 27 && this.G != 102) {
         if (this.a != null) {
            g var1 = this.a;
            if (this.a.a != null) {
               if (this.G != 16) {
                  if (this.G != 4 && this.G != 15) {
                     if (this.T + 0 < 30 || this.T - 0 > f.cf || this.S + 0 < 0 || this.S - 0 > f.ce) {
                        return false;
                     }
                  } else if (this.T < 30 || this.T - 50 > f.cf || this.S + 15 < 0 || this.S - 15 > f.ce) {
                     return false;
                  }
               }

               if (this.G == 16) {
                  g[0] = this.S - 40;
                  g[1] = this.T - 50;
                  g[2] = this.S + 40;
                  g[3] = this.T + 50;
               } else {
                  if (this.G != 18) {
                     return true;
                  }

                  g[0] = this.S - 27;
                  g[1] = this.T - 27;
                  g[2] = this.S + 27;
                  g[3] = this.T + 27;
               }

               if (g[3] >= 18 && g[1] <= f.cf + 12 && g[2] >= -12 && g[0] <= f.ce + 12) {
                  return true;
               }

               return false;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static void b(int[] var0) {
      if (var0[0] <= f.cw && var0[2] >= 0) {
         if (var0[1] <= f.cx && var0[3] >= 0) {
            if (var0[0] < 0) {
               var0[0] = 0;
            }

            if (var0[2] > f.cw) {
               var0[2] = f.cw;
            }

            if (var0[1] < 0) {
               var0[1] = 0;
            }

            if (var0[3] > f.cf) {
               var0[3] = f.cf;
            }

            for (int var1 = 0; var1 < 4; var1++) {
               c[j][var1] = var0[var1];
            }

            j++;
         }
      }
   }

   final void k() {
      this.S = f.a(this.R) - g.a[0][12];
      this.T = f.a(this.Q) - g.b(0) + 30;
   }

   private int c() {
      return (this.P << 20) + (f.a(this.Q) << 10) + f.a(this.R);
   }

   final void a(int var1, int var2) {
      switch (var1) {
         case 20:
            this.g = false;
            return;
         case 21:
            this.g = true;
            f.c(this);
            return;
         case 22:
            return;
         case 23:
            return;
         case 24:
            this.G = -1;
            return;
         case 25:
            this.P = var2;
            this.W |= 1;
      }
   }

   private static void F() {
      if (f.b() != -1) {
         D = c(f.b());
      } else {
         D = 0;
      }

      if (f.c() != -1) {
         E = c(f.c());
      } else {
         E = 0;
      }
   }

   private static int c(int var0) {
      switch (var0) {
         case 1:
         case 8:
            return 1024;
         case 2:
         case 14:
            return 2048;
         case 3:
         case 10:
            return 4096;
         case 4:
         case 12:
            return 8192;
         case 5:
            return 16384;
         case 6:
            return 1;
         case 7:
            return 2;
         case 9:
            return 8;
         case 11:
            return 32;
         case 13:
            return 128;
         case 15:
            return 512;
         case 16:
            return 262144;
         case 17:
            return 524288;
         case 18:
            return 65536;
         case 19:
            return 32768;
         default:
            return 0;
      }
   }

   private static int a(int var0, int var1, int var2, int var3) {
      int var4 = var0 - var2;
      int var5 = var1 - var3;
      if (var4 < 0) {
         var4 = -var4;
      }

      if (var5 < 0) {
         var5 = -var5;
      }

      if (var5 >= var4) {
         return var5 == 0 ? 0 : var5 + (var4 * var4 * 110 / var5 >> 8);
      } else {
         return var4 == 0 ? 0 : var4 + (var5 * var5 * 110 / var4 >> 8);
      }
   }

   public static void l() {
      c = new int[15];
      d = new int[7];

      for (int var0 = 0; var0 < 15; var0++) {
         c[var0] = -1;
      }

      for (int var1 = 0; var1 < 7; var1++) {
         d[var1] = -1;
      }
   }

   public static void c(int var0) {
      int var1 = 0;

      while (c[var1] > -1) {
         if (c[var1] == var0) {
            I = var1;
            G();
            return;
         }

         if (++var1 >= 15) {
            return;
         }
      }

      c[var1] = var0;
      I = var1;
      G();
   }

   public static void d(int var0) {
      int var2 = 0;

      while (var2 < 15 && c[var2] != var0) {
         var2++;
      }

      for (int var3 = var2; var3 < 14; var3++) {
         c[var3] = c[var3 + 1];
      }

      I = 0;
      G();
   }

   public static boolean c(int var0) {
      for (int var1 = 0; var1 < 15; var1++) {
         if (c[var1] == var0) {
            return true;
         }
      }

      return false;
   }

   public static boolean a() {
      for (int var0 = 0; var0 < 15; var0++) {
         if (c[var0] > -1) {
            return false;
         }
      }

      return true;
   }

   public static int a() {
      for (int var0 = 0; var0 < 14; var0++) {
         if (c[var0] == -1) {
            return var0;
         }
      }

      return 15;
   }

   private static void G() {
      for (int var0 = 0; var0 < 7; var0++) {
         d[var0] = -1;
      }

      int var1;
      if ((var1 = a()) != 0) {
         d[0] = c[I];
         if (var1 != 1) {
            d[1] = c[(I + 1) % var1];
            if (var1 != 2) {
               d[6] = c[(I + (var1 - 1)) % var1];
               if (var1 != 3) {
                  d[2] = c[(I + 2) % var1];
                  if (var1 != 4) {
                     d[5] = c[(I + (var1 - 2)) % var1];
                     if (var1 != 5) {
                        d[3] = c[(I + 3) % var1];
                        if (var1 != 6) {
                           d[4] = c[(I + (var1 - 3)) % var1];
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void m() {
      int var0;
      if ((var0 = f.a()) != 152 && var0 != 155) {
         if (f.bL != 9) {
            if (f.aM) {
               if (f.aL) {
                  f.aL = false;
                  f.b(14);
               }

               if (Y < X) {
                  Y += 2;
                  if (Y > f[19]) {
                     Y = f[19];
                     X = f[19];
                  }
               }

               if (Y > X) {
                  Y = X;
               }

               if (Y >= f[Z] && Z < 20) {
                  Y = f[Z];
                  f.c(9);
               }
            }
         }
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
         ab = ab + (40 * f.cz >> 10);
         if (ab > aa) {
            ab = aa;
         }
      } else {
         if (ab > aa) {
            ab = ab - (40 * f.cz >> 10);
            if (ab < aa) {
               ab = aa;
            }
         }
      }
   }

   public static void p() {
      if (ab < ad) {
         if (!f.ao) {
            return;
         }

         f.bK = f.bK - (f.cz * 75 >> 10);
         if (f.bK < 0) {
            f.bK = 0;
            f.ao = false;
            return;
         }
      } else {
         f.ao = true;
         int var10001 = 100 * (ab - ad);
         int var2 = ac - ad;
         int var0 = 50 + (var10001 / Math.max(1, var2) >> 1);
         f.bK = f.bK + (f.cz * 75 >> 10);
         if (f.bK > var0) {
            f.bK = var0;
         }
      }
   }

   private static void j(int var0) {
      if (h < 30) {
         a[h++] = var0;
      }
   }

   public static void q() {
      if (a == null) {
         a = new int[30];
      }

      for (int var0 = 0; var0 < 30; var0++) {
         a[var0] = 0;
      }

      h = 0;
   }

   public static void r() {
      int var0 = h / 5;

      for (int var3 = 0; var3 < var0; var3++) {
         int var1 = f.a(0, h);
         d var2;
         if ((var2 = a(a[var1])).G != 4) {
            var3--;
         } else if (var2.e[18] == 1) {
            var3--;
         } else {
            d var4;
            if ((var4 = a(var2.e[18])) != null && (var4.G == 3 || var4.G == 5) || f.a(var2.e[18])) {
               var2.e[18] = 1;
            }
         }
      }

      a = null;
      h = 0;
   }

   public static void s() {
      K = -1;
   }

   public final void t() {
      if (K >= 0) {
         K = K - f.cz;
         if (f.ax >= 0 && K >= 0) {
            f.a(f.f[f.ax][0] + 1, this.S, this.T - 70, false, false, 0, true);
         }
      }
   }

   public static int a(boolean var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < 15; var2++) {
         if (c[var2] != -1 && (var0 ? c[var2] < 100 : c[var2] >= 100)) {
            var1 |= 1 << (var0 ? c[var2] : c[var2] % 100);
         }
      }

      return var1;
   }

   public static void a(int var0, boolean var1) {
      for (int var2 = 0; var2 < 30; var2++) {
         if ((var0 >> var2 & 1) == 1) {
            c(var1 ? var2 : var2 + 100 * (f.cj - 11 + 1));
         }
      }
   }

   public static void u() {
      for (int var0 = 0; var0 < 5; var0++) {
         f.Q[var0] = -1;
      }
   }

   public static int a(int var0, int var1) {
      switch (var0) {
         case 0:
            switch (var1) {
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 1:
            switch (var1) {
               case 1:
                  return 0;
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 2:
            switch (var1) {
               case 1:
                  return 0;
               default:
                  return var1;
            }
         case 3:
            switch (var1) {
               case 1:
                  return 0;
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 4:
            switch (var1) {
               case 1:
                  return 0;
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 5:
            switch (var1) {
               case 1:
                  return 0;
               default:
                  return var1;
            }
         case 6:
            switch (var1) {
               case 1:
                  return 0;
               default:
                  return var1;
            }
         case 7:
            switch (var1) {
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 8:
            switch (var1) {
               case 1:
                  return 0;
               default:
                  return var1;
            }
         case 9:
            return var1;
         case 10:
            switch (var1) {
               case 1:
                  return 0;
               default:
                  return var1;
            }
         case 11:
            switch (var1) {
               case 1:
                  return 0;
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 12:
            switch (var1) {
               case 1:
                  return 0;
               case 2:
                  return 0;
               default:
                  return var1;
            }
         case 13:
            return var1;
         default:
            return var1;
      }
   }

   public static int b(int var0, int var1) {
      switch (var0) {
         case 2:
            switch (var1) {
               case 8:
                  return 3;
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
               case 21:
               case 24:
               case 25:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               default:
                  return var1;
               case 22:
                  return 17;
               case 23:
                  return 20;
               case 26:
                  return 25;
               case 27:
                  return 0;
               case 28:
                  return 1;
               case 29:
                  return 2;
               case 30:
                  return 3;
               case 31:
                  return 4;
               case 32:
                  return 5;
               case 33:
                  return 6;
               case 34:
                  return 7;
               case 35:
                  return 3;
               case 36:
                  return 9;
               case 37:
                  return 10;
               case 38:
                  return 11;
               case 45:
                  return 41;
               case 46:
                  return 42;
               case 47:
                  return 0;
               case 48:
                  return 0;
               case 49:
                  return 12;
            }
         case 3:
            switch (var1) {
               case 27:
                  return 0;
               case 28:
                  return 12;
               case 29:
                  return 1;
               case 30:
                  return 2;
               case 31:
                  return 3;
               case 32:
                  return 4;
               case 33:
                  return 5;
               case 34:
                  return 6;
               case 35:
                  return 7;
               case 36:
                  return 8;
               case 37:
                  return 9;
               case 38:
                  return 10;
               case 39:
                  return 11;
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               default:
                  return var1;
               case 47:
                  return 45;
               case 48:
                  return 46;
               case 49:
                  return 45;
               case 50:
                  return 8;
               case 51:
                  return 10;
               case 52:
                  return 13;
               case 53:
                  return 14;
            }
         case 4:
            switch (var1) {
               case 7:
                  return 1;
               case 8:
                  return 1;
               default:
                  return var1;
            }
         case 5:
            switch (var1) {
               case 21:
                  return 0;
               case 22:
                  return 1;
               case 23:
                  return 2;
               case 24:
                  return 3;
               case 25:
                  return 4;
               case 26:
                  return 5;
               case 27:
                  return 6;
               case 28:
                  return 7;
               case 29:
                  return 8;
               case 30:
                  return 9;
               case 31:
                  return 10;
               case 32:
                  return 11;
               case 33:
                  return 19;
               default:
                  return var1;
            }
         case 6:
            switch (var1) {
               case 2:
                  return 0;
               default:
                  return var1;
            }
         default:
            return var1;
      }
   }

   public static int c(int var0, int var1) {
      switch (var0) {
         case 2:
            switch (var1) {
               case 0:
               case 27:
               case 39:
               case 40:
               case 41:
               case 45:
               case 47:
               case 48:
                  return 0;
               case 1:
               case 14:
               case 28:
                  return 1;
               case 2:
               case 15:
               case 16:
               case 29:
                  return 2;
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
               case 36:
                  return 5;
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
               case 37:
                  return 6;
               case 11:
               case 38:
               case 42:
               case 46:
                  return 3;
               case 12:
               case 13:
               case 43:
               case 44:
               case 49:
                  return 4;
               default:
                  return 0;
            }
         case 3:
            switch (var1) {
               case 0:
               case 27:
               case 45:
               case 47:
               case 49:
                  return 8;
               case 1:
               case 15:
               case 29:
                  return 0;
               case 2:
               case 16:
               case 17:
               case 30:
                  return 1;
               case 3:
               case 18:
               case 31:
                  return 2;
               case 4:
               case 19:
               case 32:
                  return 3;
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
               case 50:
                  return 4;
               case 6:
               case 8:
               case 10:
               case 21:
               case 23:
               case 25:
               case 34:
               case 36:
               case 38:
               case 51:
                  return 5;
               case 12:
               case 28:
               case 46:
               case 48:
                  return 7;
               case 13:
               case 14:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 52:
               case 53:
                  return 6;
               default:
                  return 0;
            }
         case 4:
            switch (var1) {
               case 0:
               case 4:
                  return 0;
               case 1:
               case 2:
               case 3:
               case 5:
               case 6:
               case 7:
               case 8:
                  return 1;
               default:
                  return 0;
            }
         case 5:
            switch (var1) {
               case 0:
               case 14:
               case 21:
                  return 1;
               case 1:
               case 15:
               case 22:
                  return 2;
               default:
                  return 0;
            }
         case 6:
            switch (var1) {
               case 0:
               case 2:
                  return 1;
               case 1:
                  return 0;
               default:
                  return 0;
            }
         default:
            return 0;
      }
   }

   private static int d(int var0) {
      switch (var0) {
         case 2:
            return 63;
         case 3:
            return 255;
         case 4:
            return 3;
         case 5:
            return 7;
         case 6:
            return 3;
         default:
            return 1;
      }
   }

   public final void b(d var1) {
      if (var1 != null) {
         this.a = var1;
         this.k = 1;
      }
   }

   public final void v() {
      if (!h) {
         if (this.a != null) {
            if (f.bL == 2) {
               if (!f.aq && this.a.H == -1) {
                  int var10;
                  this.R = this.a.R - ((var10 = f.cw >> 1) << 8);
                  int var11;
                  this.Q = this.a.Q - ((var11 = f.cx >> 1) << 8);
               } else {
                  int var7;
                  this.R = this.a.R - ((var7 = f.cw >> 1) << 8);
                  int var8;
                  this.Q = this.a.Q - ((var8 = f.cx >> 1) << 8);
                  if (this.a.H == f.d.H) {
                     this.Q -= 0;
                  }
               }

               if (this.R >= 0 && this.Q >= 0) {
                  for (int var39 = 0; var39 < f.T[f.ck]; var39++) {
                     if (!f.X) {
                        g.a(var39, f.a(this.R), f.a(this.Q));
                     }
                  }

                  return;
               }

               return;
            }

            int var1 = 0;
            int var2 = 0;
            int var3 = f.a(this.R) + this.l + this.n;
            int var4 = f.a(this.Q) + this.m + this.o;
            int var12;
            this.R = this.a.R - ((var12 = f.cw >> 1) << 8);
            this.Q = this.a.Q - (f.cx - 30 >> 1 << 8);
            if (this.a == f.d) {
               this.Q -= 0;
            }

            int var15 = this.n;
            this.R = this.R - (this.n << 8);
            int var16 = this.o;
            this.Q = this.Q - (this.o << 8);
            this.H();
            int var17 = this.n;
            this.R = this.R + (this.n << 8);
            int var18 = this.o;
            this.Q = this.Q + (this.o << 8);
            int var5 = f.cz;
            switch (this.k) {
               case 0:
                  this.l = this.l + (f.a(this.R) - var3);
                  this.m = this.m + (f.a(this.Q) - var4);
                  if (this.p >= 0 && this.p < this.q) {
                     int var6 = this.q - this.p > 0 ? this.q - this.p : 1;
                     var1 = Math.abs(this.r - f.a(this.R) + this.n) * var5 / var6;
                     var2 = Math.abs(this.s - f.a(this.Q) + this.o) * var5 / var6;
                  } else {
                     int var31 = this.l;
                     var1 = Math.abs(this.l);
                     int var32 = this.m;
                     var2 = Math.abs(this.m);
                  }

                  this.p += var5;
                  if (this.l == 0 && this.m == 0 || this.p >= this.q) {
                     this.k = 1;
                  }
                  break;
               case 1:
                  var1 = 3 * var5 / 70;
                  var2 = 4 * var5 / 70;
            }

            if (this.m > 0) {
               this.m = this.m - var2 > 0 ? this.m - var2 : 0;
            }

            if (this.m < 0) {
               this.m = this.m + var2 < 0 ? this.m + var2 : 0;
            }

            if (this.l > 0) {
               this.l = this.l - var1 > 0 ? this.l - var1 : 0;
            }

            if (this.l < 0) {
               this.l = this.l + var1 < 0 ? this.l + var1 : 0;
            }

            int var19;
            this.R = this.R - ((var19 = this.l + this.n) << 8);
            int var20;
            this.Q = this.Q - ((var20 = this.m + this.o) << 8);
            if (f.bT > 0) {
               f.bT--;
               f.bU = f.a(0, f.bW * 2) - f.bW << 8;
               f.bV = f.a(0, f.bW * 2) - f.bW << 8;
            } else {
               f.bU = 0;
               f.bV = 0;
            }

            this.R = this.R + f.bU;
            this.Q = this.Q + f.bV;
            if (this.k == 1) {
               this.H();
            }

            if (this.R < 0) {
               this.R = 0;
            }

            int var23 = f.cw;
            if (this.R + (f.cw << 8) > g.a[0][4] << 8) {
               this.R = g.a[0][4] - f.cw << 8;
            }

            if (this.Q < 0) {
               this.Q = 0;
            }

            int var26 = f.cx;
            if (this.Q + (f.cx << 8) > g.a[0][5] << 8) {
               this.Q = g.a[0][5] - f.cx + 30 << 8;
            }
         }

         for (int var38 = 0; var38 < f.T[f.ck]; var38++) {
            try {
               if (!f.X) {
                  g.a(var38, f.a(this.R), f.a(this.Q));
               }
            } catch (Exception var37) {
               f.g = f.g + " " + var37;
            }
         }
      }
   }

   public static void a(int var0, int var1, int var2, int var3) {
      b[0] = var0;
      b[1] = var1;
      b[2] = var2;
      b[3] = var3;
   }

   private void H() {
      if (f.at != -1) {
         if (f.e[f.at].e[10] == 0) {
            f.at = f.au;
            if (f.at == -1) {
               return;
            }
         }

         int var1 = f.a(f.e[f.at].R) + f.e[f.at].e[2];
         int var2 = f.a(f.e[f.at].Q) + f.e[f.at].e[3] - b[1];
         int var3 = f.e[f.at].e[0];
         int var4 = f.e[f.at].e[1] + b[1];
         int var7 = f.cw - b[2];
         int var8;
         if ((var8 = f.cx - b[3]) >= var4) {
            int var9;
            this.Q = (var9 = var2 + (var4 - var8 >> 1)) << 8;
         } else if (this.Q < var2 << 8) {
            this.Q = var2 << 8;
         } else {
            int var13;
            if (this.Q + (var8 << 8) > (var13 = var2 + var4) << 8) {
               this.Q = var2 + var4 - var8 << 8;
            }
         }

         if (var7 >= var3) {
            int var15;
            this.R = (var15 = var1 + (var3 - var7 >> 1)) << 8;
            return;
         }

         if (this.R < var1 << 8) {
            this.R = var1 << 8;
            return;
         }

         int var19;
         if (this.R + (var7 << 8) > (var19 = var1 + var3) << 8) {
            this.R = var1 + var3 - var7 << 8;
         }
      }
   }

   private static int e(int var0) {
      if ((var0 & u) != 0) {
         var0 &= u;
      } else if ((var0 & 1028) != 0) {
         var0 = 1028;
      } else if ((var0 & 2304) != 0) {
         var0 = 2304;
      } else if ((var0 & 4242) != 0) {
         var0 = 4242;
      } else if ((var0 & 8776) != 0) {
         var0 = 8776;
      }

      return var0;
   }

   private static void f(d var0) {
      J = 110;
      g var1 = var0.a;
      F();
      int var2 = e(D & 16350);
      switch (t) {
         case 0:
            if (!f.au) {
               if (var2 != 0) {
                  if ((u & var2) == 0) {
                     k(var2);
                  }

                  a(1, var0);
               } else if (f.c(5) || f.c(11)) {
                  h(var0);
               } else if ((E & 65536) != 0 && !a()) {
                  f.a(21);
               } else {
                  I();
               }
            }
            break;
         case 1:
            if (var2 == 0) {
               y = 0;
               A = 0;
               a(0, var0);
            } else {
               if ((u & var2) == 0) {
                  k(var2);
                  y = 0;
               } else {
                  x = x + f.cz;
                  y = y + f.cz;
               }

               if (y >= 100) {
                  a(1, var0);
               } else {
                  a(1, var0);
               }
            }
         case 2:
         case 5:
         default:
            break;
         case 3:
            y = 0;
            if (var2 != 0 && (u & v) != 0) {
               if ((u & var2) == 0) {
                  if (((var2 | u) ^ 3332) != 0 && ((var2 | u) ^ 13018) != 0) {
                     k(var2);
                     break;
                  }
               } else if ((u & var2) != 0) {
                  if (d > 150) {
                     a(1, var0);
                     d = 0;
                     break;
                  }

                  d = d + f.cz;
               }
            } else if ((u & var2) != 0) {
               if (d > 150) {
                  a(1, var0);
                  d = 0;
                  break;
               }

               d = d + f.cz;
            }

            a(3, var0);
            if (w == 0) {
               a(0, var0);
            }
            break;
         case 4:
            int var4 = var1.d;
            if (var1.d != 12 && var4 != 13 && var4 != 14 && var4 != 15) {
               a(0, var0);
            }

            if (var1.a()) {
               a(0, var0);
            } else {
               a(4, var0);
            }
            break;
         case 6:
            if (var0.d()) {
               return;
            }
      }

      int var7 = w;
      int var5 = u;
      switch (t) {
         case 4:
            var7 = -var7;
         default:
            a(var0, var5, var7);
      }
   }

   private static void g(d var0) {
      if (!f.ap) {
         z = 0;

         for (int var1 = 0; var1 < 8; var1++) {
            var0.b[var1] = null;
         }

         d var12 = a[1];

         while (var12 != null) {
            int var2;
            if ((var2 = f(var12.G)) >= 0 && !var12.g) {
               switch (var12.G) {
                  case 4:
                     if (var12.e[5] > 0 || var12.e[6] > 0) {
                        int var14 = var0.R - var12.R < 0 ? -(var0.R - var12.R) : var0.R - var12.R;
                        int var15 = var0.Q - var12.Q < 0 ? -(var0.Q - var12.Q) : var0.Q - var12.Q;
                        if (var14 <= 11520 && var15 <= 11520 && a(f.d, var12)) {
                           int var16 = a(var0.R, var0.Q, var12.R, var12.Q);
                           if (var0.b[var2] == null || a(var0.R, var0.Q, var0.b[var2].R, var0.b[var2].Q) >= var16) {
                              var0.b[var2] = var12;
                           }
                        }
                     }
                     break;
                  case 6:
                     if (var12.e() && (var12.e[2] != 0 || var12.e[4] > Z)) {
                        var0.b[var2] = var12;
                     }
                     break;
                  case 16:
                     int var13;
                     if ((var12.e[3] > 0 || (var12.e[2] > 0 || var12.H >= 10000) && (var12.e[2] > 10000 || var12.H < 10000))
                        && (var13 = a(var0.R, var0.Q, var12.R, var12.Q)) <= 11520
                        && (var12.L != 12 || var0.Q >= var12.Q)
                        && (var0.b[var2] == null || a(var0.R, var0.Q, var0.b[var2].R, var0.b[var2].Q) >= var13)) {
                        var0.b[var2] = var12;
                     }
                     break;
                  case 17:
                     if ((var12.e[3] > 0 || (var12.e[2] > 0 || var12.H >= 10000) && (var12.e[2] > 10000 || var12.H < 10000))
                        && a(var0.R, var0.Q, var12.R, var12.Q) <= 11520) {
                        var0.b[var2] = var12;
                     }
                     break;
                  case 26:
                     if (var12.e[7] != 1 && a(var0.R, var0.Q, var12.R, var12.Q) <= 11520) {
                        var0.b[var2] = var12;
                     }
                     break;
                  case 55:
                     if (var12.e[0] != 0) {
                        int var3 = f.a(var12.R);
                        int var4 = f.a(var12.Q);
                        int var5 = var3 + var12.e[3];
                        int var6 = var4 + var12.e[4];
                        if (f.a(var0.Q) >= var4 && var6 > f.a(var0.Q) && f.a(var0.R) >= var3 && var5 > f.a(var0.R)) {
                           var0.b[var2] = var12;
                        }
                     }
                     break;
                  case 56:
                     if (var12.f() && (var12.G != 56 || var12.e[3] != -1)) {
                        var0.b[var2] = var12;
                     }
               }

               if (z < var2) {
                  z = var2;
               }

               var12 = var12.b;
            } else {
               var12 = var12.b;
            }
         }
      }
   }

   private static int f(int var0) {
      switch (var0) {
         case 4:
            return 3;
         case 6:
            return 7;
         case 16:
            return 5;
         case 17:
            return 4;
         case 26:
            return 2;
         case 55:
            return 0;
         case 56:
            return 6;
         default:
            return -1;
      }
   }

   public static final int a(int var0) {
      switch (var0) {
         case 0:
            return 55;
         case 1:
            return 22;
         case 2:
            return 26;
         case 3:
            return 4;
         case 4:
            return 17;
         case 5:
            return 16;
         case 6:
            return 56;
         case 7:
            return 6;
         default:
            return -1;
      }
   }

   static void a(int var0, d var1) {
      if (t != var0 || (v & u) == 0) {
         t = var0;
         if (var0 != 3) {
            v = u;
         }

         if (var1.a != null) {
            a(var1.a);
         }
      }

      int var12 = f.cz;
      int var2 = Math.min(75, var12);
      switch (t) {
         case 0:
            y = 0;
            w = 0;
            return;
         case 1:
            int var9;
            w = w + ((var9 = 3 * var2) << 8) / 4900;
            if (w > 43) {
               w = 43;
               return;
            }
         case 2:
         case 5:
         default:
            break;
         case 3:
         case 4:
            y = 0;
            int var10;
            w = w - ((var10 = 3 * var2) << 8) / 4900;
            if (w < 0) {
               w = 0;
            }
            break;
         case 6:
            y = 0;
            w = 0;
            return;
      }
   }

   private static void k(int var0) {
      u = var0;
   }

   static void a(g var0) {
      byte var1 = 0;
      byte var2 = -1;
      if (t != 3) {
         v = u;
      }

      switch (u) {
         case 1028:
            var1 = 0;
            break;
         case 2304:
            var1 = 1;
            break;
         case 4242:
            var1 = 2;
            break;
         case 8776:
            var1 = 3;
      }

      switch (t) {
         case 0:
         case 2:
         case 5:
         default:
            break;
         case 1:
         case 6:
            var1 += 4;
            break;
         case 3:
            var1 += 16;
            break;
         case 4:
            var2 = 1;
            var1 += 12;
      }

      if (var1 != var0.d && (var0.a == null || var1 < var0.a.a()) && !f.aK) {
         var0.a(var1, var2);
      }
   }

   private static boolean a(d var0, int var1, int var2) {
      int var76 = f.cz;
      int var3 = Math.min(75, var76);
      if (t == 3 && (u & v) == 0) {
         var2 >>= 1;
      }

      d = false;
      int var4 = var2 * var3 * J / 100;
      boolean var5 = true;

      while (var4 > 0) {
         boolean var6 = false;
         boolean var7 = false;
         int var8 = f.a(var0.R);
         int var9 = f.a(var0.Q);
         int var11;
         int var12 = (var11 = var4 > 2048 ? 2048 : var4) * 71 / 100;
         switch (var1) {
            case 1028:
               if (f.b(7) || f.b(3) || f.b(10)) {
                  d = true;
                  int var83 = f.a(var0.R) / 12;
                  int var57 = B;
                  if (!f.b(var83, f.a(var0.Q - (var12 + (B << 8))) / 12)) {
                     var0.Q -= var12;
                  }

                  int var58 = B;
                  if (!f.b(f.a(var0.R - (var12 + (B << 8))) / 12, f.a(var0.Q) / 12)) {
                     var0.R -= var12;
                  }
               } else if (!f.b(9) && !f.b(4) && !f.b(12)) {
                  var0.Q -= var11;
                  int var51;
                  var9 = (var51 = var9 / 12) * 12 + B + 1;
                  var7 = true;
               } else {
                  d = true;
                  int var82 = f.a(var0.R) / 12;
                  int var59 = B;
                  if (!f.b(var82, f.a(var0.Q - (var12 + (B << 8))) / 12)) {
                     var0.Q -= var12;
                  }

                  int var60 = B;
                  if (!f.b(f.a(var0.R + var12 + (B << 8)) / 12, f.a(var0.Q) / 12)) {
                     var0.R += var12;
                  }
               }
               break;
            case 2304:
               if (f.b(15) || f.b(4) || f.b(12)) {
                  d = true;
                  int var81 = f.a(var0.R) / 12;
                  int var61 = B;
                  if (!f.b(var81, f.a(var0.Q + var12 + (B << 8)) / 12)) {
                     var0.Q += var12;
                  }

                  int var62 = B;
                  if (!f.b(f.a(var0.R + var12 + (B << 8)) / 12, f.a(var0.Q) / 12)) {
                     var0.R += var12;
                  }
               } else if (!f.b(13) && !f.b(3) && !f.b(10)) {
                  var0.Q += var11;
                  int var52;
                  var9 = (var52 = var9 / 12) * 12 + B + 1;
                  var7 = true;
               } else {
                  d = true;
                  int var80 = f.a(var0.R) / 12;
                  int var63 = B;
                  if (!f.b(var80, f.a(var0.Q + var12 + (B << 8)) / 12)) {
                     var0.Q += var12;
                  }

                  int var64 = B;
                  if (!f.b(f.a(var0.R - (var12 + (B << 8))) / 12, f.a(var0.Q) / 12)) {
                     var0.R -= var12;
                  }
               }
               break;
            case 4242:
               if (f.b(7) || f.b(1) || f.b(8)) {
                  d = true;
                  int var79 = f.a(var0.R) / 12;
                  int var65 = B;
                  if (!f.b(var79, f.a(var0.Q - (var12 + (B << 8))) / 12)) {
                     var0.Q -= var12;
                  }

                  int var66 = B;
                  if (!f.b(f.a(var0.R - (var12 + (B << 8))) / 12, f.a(var0.Q) / 12)) {
                     var0.R -= var12;
                  }
               } else if (!f.b(13) && !f.b(2) && !f.b(14)) {
                  var0.R -= var11;
                  var6 = true;
               } else {
                  d = true;
                  int var78 = f.a(var0.R) / 12;
                  int var67 = B;
                  if (!f.b(var78, f.a(var0.Q + var12 + (B << 8)) / 12)) {
                     var0.Q += var12;
                  }

                  int var68 = B;
                  if (!f.b(f.a(var0.R - (var12 + (B << 8))) / 12, f.a(var0.Q) / 12)) {
                     var0.R -= var12;
                  }
               }

               if ((u & 3332) == 0) {
                  int var53;
                  var8 = (var53 = var8 / 12) * 12 + B + 1;
               }
               break;
            case 8776:
               if (f.b(9) || f.b(1) || f.b(8)) {
                  d = true;
                  int var77 = f.a(var0.R) / 12;
                  int var69 = B;
                  if (!f.b(var77, f.a(var0.Q - (var12 + (B << 8))) / 12)) {
                     var0.Q -= var12;
                  }

                  int var70 = B;
                  if (!f.b(f.a(var0.R + var12 + (B << 8)) / 12, f.a(var0.Q) / 12)) {
                     var0.R += var12;
                  }
               } else if (!f.b(15) && !f.b(2) && !f.b(14)) {
                  var0.R += var11;
                  var6 = true;
               } else {
                  d = true;
                  int var10000 = f.a(var0.R) / 12;
                  int var71 = B;
                  if (!f.b(var10000, f.a(var0.Q + var12 + (B << 8)) / 12)) {
                     var0.Q += var12;
                  }

                  int var72 = B;
                  if (!f.b(f.a(var0.R + var12 + (B << 8)) / 12, f.a(var0.Q) / 12)) {
                     var0.R += var12;
                  }
               }

               if ((u & 3332) == 0) {
                  int var54;
                  var8 = (var54 = var8 / 12) * 12 + B + 1;
               }
         }

         if (t == 3) {
            int var13 = var0.R;
            int var14 = var0.Q;
            switch (var1) {
               case 1028:
               case 2304:
                  if ((v & 8776) != 0) {
                     var0.R += var11;
                  }

                  if ((v & 4242) != 0) {
                     var0.R -= var11;
                  }
                  break;
               case 4242:
               case 8776:
                  if ((v & 1028) != 0) {
                     var0.Q -= var11;
                  }

                  if ((v & 2304) != 0) {
                     var0.Q += var11;
                  }
            }

            if (b(var0, v, false, B, false)) {
               var0.R = var13;
               var0.Q = var14;
            }
         }

         if (a(var0, var1, false, var5)) {
            if (var6) {
               var0.R = var8 << 8;
            }

            if (var7) {
               var0.Q = var9 << 8;
            }

            return false;
         }

         var5 = false;
         var4 -= var11;
      }

      return true;
   }

   private static boolean a(d var0, int var1, boolean var2, int var3, boolean var4) {
      int var5 = 0;
      int var7 = f.a(var0.R);
      int var8 = f.a(var0.Q);
      int var11 = var3;
      if (var4) {
         c = false;
      }

      if (var2) {
         int var97 = f.cz;
         int var12 = Math.min(75, var97);
         var11 += f.a(w * var12);
      }

      if ((var1 & 3332) != 0) {
         var5 = B - f.a(k.a);
         if ((var1 & 1028) != 0) {
            var8 -= var11;
         } else {
            var8 += var11 - 1;
         }

         if (var4) {
            int var13;
            int var15;
            int var17;
            if (!f.b((var13 = var7 + B) / 12, var8 / 12) || f.b((var15 = var7 - 12) / 12, var8 / 12) && f.b((var17 = var7 - var5) / 12, var8 / 12)) {
               int var22;
               int var24;
               int var26;
               if ((!f.b((var22 = var7 + 12) / 12, var8 / 12) || !f.b((var24 = var7 + var5) / 12, var8 / 12)) && f.b((var26 = var7 - B) / 12, var8 / 12)) {
                  int var28;
                  if (!f.b((var28 = var7 + 12) / 12, f.a(f.d.Q) / 12)) {
                     var0.R = var0.R + k.a;
                     var7 = f.a(var0.R);
                  } else {
                     int var88;
                     var0.R = (var88 = var7 / 12) * 12 + B << 8;
                     var5 = 0;
                  }

                  c = true;
               } else {
                  int var31;
                  if (f.b((var31 = var7 - B) / 12, var8 / 12) && !d) {
                     if (A == 3 && !f.b(f.a(var0.R - k.b) / 12, f.a(var0.Q) / 12)) {
                        var0.R = var0.R - k.a;
                     } else if (A == 4 && !f.b(f.a(var0.R + k.b) / 12, f.a(var0.Q) / 12)) {
                        var0.R = var0.R + k.a;
                     } else if (f.a(var0.R) / 12 > g.a[0][2] >> 1 && !f.b(f.a(var0.R - k.b) / 12, f.a(var0.Q) / 12)) {
                        A = 3;
                        var0.R = var0.R - k.a;
                     } else if (!f.b(f.a(var0.R + k.b) / 12, f.a(var0.Q) / 12)) {
                        A = 4;
                        var0.R = var0.R + k.a;
                     } else {
                        A = 0;
                     }

                     var7 = f.a(var0.R);
                  }
               }
            } else {
               int var19;
               if (!f.b((var19 = var7 - 12) / 12, f.a(f.d.Q) / 12)) {
                  var0.R = var0.R - k.a;
                  int var91 = var0.R;
                  var7 = var0.R << 8;
               } else {
                  int var87;
                  var0.R = (var87 = var7 / 12) * 12 + B << 8;
                  var5 = 0;
               }

               c = true;
            }
         }
      } else if ((var1 & 13018) != 0) {
         if ((var1 & 8776) != 0) {
            var7 += var11 - 1;
         } else {
            var7 -= var11;
         }

         if (var4) {
            int var45;
            int var47;
            if (!f.b(var7 / 12, var8 / 12) || f.b(var7 / 12, (var45 = var8 - 8) / 12) && f.b(var7 / 12, (var47 = var8 - 0) / 12)) {
               int var54;
               int var56;
               if ((!f.b(var7 / 12, var8 / 12) || !f.b(var7 / 12, (var54 = var8 + 0) / 12)) && f.b(var7 / 12, (var56 = var8 - B) / 12)) {
                  int var58;
                  if (!f.b(f.a(f.d.R) / 12, (var58 = var8 + 12) / 12)) {
                     var0.Q = var0.Q + k.a;
                     var8 = f.a(var0.Q);
                  } else {
                     int var90;
                     var0.Q = (var90 = var8 / 12) * 12 + B << 8;
                  }

                  c = true;
               } else {
                  int var61;
                  if (f.b(var7 / 12, (var61 = var8 - B) / 12) && !d) {
                     if (A == 1 && !f.b(f.a(var0.R) / 12, f.a(var0.Q - k.b) / 12)) {
                        var0.Q = var0.Q - k.a;
                     } else if (A == 2 && !f.b(f.a(var0.R) / 12, f.a(var0.Q + k.b) / 12)) {
                        var0.Q = var0.Q + k.a;
                     } else if (f.a(var0.Q) / 12 > g.a[0][3] >> 1 && !f.b(f.a(var0.R) / 12, f.a(var0.Q - k.b) / 12)) {
                        A = 1;
                        var0.Q = var0.Q - k.a;
                     } else if (!f.b(f.a(var0.R) / 12, f.a(var0.Q + k.b) / 12)) {
                        A = 2;
                        var0.Q = var0.Q + k.a;
                     } else {
                        A = 0;
                     }

                     var8 = f.a(var0.Q);
                  }
               }
            } else {
               int var49;
               if (!f.b(f.a(f.d.R) / 12, (var49 = var8 - 8) / 12)) {
                  var0.Q = var0.Q - k.a;
                  var8 = f.a(var0.Q);
               } else {
                  int var89;
                  var0.Q = ((var89 = var8 / 12) * 12 + B << 8) + 1;
               }

               c = true;
            }
         }
      }

      int var79;
      int var80;
      int var81;
      int var82;
      int var83;
      int var84;
      int var85;
      int var86;
      return f.b(var7 / 12, var8 / 12)
         || f.b((var79 = var7 + var5) / 12, (var80 = var8 + 0) / 12)
         || f.b((var81 = var7 - var5) / 12, (var82 = var8 - 0) / 12)
         || f.b((var83 = var7 + var5) / 12, (var84 = var8 - 0) / 12)
         || f.b((var85 = var7 - var5) / 12, (var86 = var8 - 0) / 12);
   }

   private static boolean b(d var0, int var1, boolean var2, int var3, boolean var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = f.a(var0.R);
      int var8 = f.a(var0.Q);
      int var11 = var3;
      if (var4) {
         c = false;
      }

      if (var2) {
         int var75 = f.cz;
         int var12 = Math.min(75, var75);
         var11 += f.a(w * var12);
      }

      if ((var1 & 3332) != 0) {
         var5 = B - f.a(k.a);
         if ((var1 & 1028) != 0) {
            var8 -= var11;
         } else {
            var8 += var11 - 1;
         }

         if (var4) {
            int var13;
            int var15;
            int var17;
            if (!f.b((var13 = var7 + B) / 12, var8 / 12) || f.b((var15 = var7 - 12) / 12, var8 / 12) && f.b((var17 = var7 - var5) / 12, var8 / 12)) {
               int var22;
               int var24;
               int var26;
               if ((!f.b((var22 = var7 + 12) / 12, var8 / 12) || !f.b((var24 = var7 + var5) / 12, var8 / 12)) && f.b((var26 = var7 - B) / 12, var8 / 12)) {
                  int var28;
                  if (!f.b((var28 = var7 + 12) / 12, var8 / 12)) {
                     var0.R = var0.R + k.a;
                     var7 = f.a(var0.R);
                  } else {
                     int var66;
                     var0.R = (var66 = var7 / 12) * 12 + B << 8;
                     var5 = 0;
                  }

                  c = true;
               }
            } else {
               int var19;
               if (!f.b((var19 = var7 - 12) / 12, var8 / 12)) {
                  var0.R = var0.R - k.a;
                  int var69 = var0.R;
                  var7 = var0.R << 8;
               } else {
                  int var65;
                  var0.R = (var65 = var7 / 12) * 12 + B << 8;
                  var5 = 0;
               }

               c = true;
            }
         }
      } else if ((var1 & 13018) != 0) {
         var6 = B - f.a(k.a);
         if ((var1 & 8776) != 0) {
            var7 += var11 - 1;
         } else {
            var7 -= var11;
         }

         if (var4) {
            int var32;
            int var34;
            int var36;
            if (!f.b(var7 / 12, (var32 = var8 + B) / 12) || f.b(var7 / 12, (var34 = var8 - 12) / 12) && f.b(var7 / 12, (var36 = var8 - var6) / 12)) {
               int var41;
               int var43;
               int var45;
               if ((!f.b(var7 / 12, (var41 = var8 + 12) / 12) || !f.b(var7 / 12, (var43 = var8 + var6) / 12)) && f.b(var7 / 12, (var45 = var8 - B) / 12)) {
                  int var47;
                  if (!f.b(var7 / 12, (var47 = var8 + 12) / 12)) {
                     var0.Q = var0.Q + k.a;
                     var8 = f.a(var0.Q);
                  } else {
                     int var68;
                     var0.Q = (var68 = var8 / 12) * 12 + B << 8;
                     var6 = 0;
                  }

                  c = true;
               }
            } else {
               int var38;
               if (!f.b(var7 / 12, (var38 = var8 - 12) / 12)) {
                  var0.Q = var0.Q - k.a;
                  var8 = f.a(var0.Q);
               } else {
                  int var67;
                  var0.Q = (var67 = var8 / 12) * 12 + B << 8;
                  var6 = 0;
               }

               c = true;
            }
         }
      }

      int var57;
      int var58;
      int var59;
      int var60;
      int var61;
      int var62;
      int var63;
      int var64;
      return f.b(var7 / 12, var8 / 12)
         || f.b((var57 = var7 + var5) / 12, (var58 = var8 + var6) / 12)
         || f.b((var59 = var7 - var5) / 12, (var60 = var8 - var6) / 12)
         || f.b((var61 = var7 + var5) / 12, (var62 = var8 - var6) / 12)
         || f.b((var63 = var7 - var5) / 12, (var64 = var8 - var6) / 12);
   }

   private static boolean a(d var0, int var1, boolean var2, boolean var3) {
      boolean var4 = false;
      int var5 = B;
      switch (t) {
         case 4:
            var5 = -var5;
         default:
            return a(var0, var1, var2, var5, var3);
      }
   }

   private static void h(d var0) {
      if (!f.ap) {
         for (int var1 = 0; var1 < 8; var1++) {
            if (var0.b[var1] != null) {
               int var2 = a(var1);
               d var3;
               if ((var3 = var0.b[var1]).G == 26 && var3.e[7] == 1) {
                  var2 = -1;
               }

               switch (var2) {
                  case 4:
                     if (var1 < z && a(z) != 56 && !a(var0, var3)) {
                        break;
                     }

                     if (var3.e[9] == 6) {
                        return;
                     }

                     a(var0, var3);
                     if (var3.e[6] > 0) {
                        var3.e[13] = 1;
                        var3.L();
                        b = var3.H;
                        int var4 = var3.e[6];
                        if (var3.e[25] >= 0) {
                           if (f.a(4, var3.e[25])) {
                              var4 = var3.e[7];
                           } else {
                              var3.e[17] = 0;
                              f.a(var3);
                           }
                        }

                        if (var3.e[18] == 1) {
                           var4 = var3.e[7];
                        }

                        f.a(116, var4, -1, -1, -1);
                        return;
                     }

                     if (var3.e[5] > 0) {
                        var3.e[13] = 1;
                        var3.L();
                        f.a(103, var3.e[5], var3.H, -1, -1);
                     }

                     return;
                  case 6:
                     if (var3.e[2] == 1 || var3.e[4] > Z) {
                        a(var0, var3);
                     }

                     return;
                  case 16:
                     if (var1 < z && a(z) != 56 && !a(var0, var3)) {
                        break;
                     }

                     a(var0, var3);
                     if ((var3.e[2] <= 0 || var3.H >= 10000) && (var3.e[2] <= 10000 || var3.H < 10000)) {
                        if (var3.e[3] > 0) {
                           f.a(103, var3.e[3], var0.H, -1, -1);
                        }

                        return;
                     }

                     f.a(116, var3.e[2], -1, -1, -1);
                     return;
                  case 17:
                     if (var1 < z && a(z) != 56 && !a(var0, var3)) {
                        break;
                     }

                     a(var0, var3);
                     if ((var3.e[2] <= 0 || var3.H >= 10000) && (var3.e[2] <= 10000 || var3.H < 10000)) {
                        if (var3.e[3] > 0) {
                           f.a(103, var3.e[3], var0.H, -1, -1);
                        }

                        return;
                     }

                     f.a(116, var3.e[2], -1, -1, -1);
                     return;
                  case 26:
                     f.a(var3);
                     return;
                  case 55:
                     b(var0, -1);
                     return;
                  case 56:
               }
            }
         }

         K = 2000;
      }
   }

   private static void b(d var0, int var1) {
      int var2 = f(55);
      d var3;
      if ((var3 = var0.b[var2]) != null) {
         if (var3.e[5] > 0 && var3.e[1] > 0 && var3.e[1] != var1) {
            f.a(116, var3.e[5], -1, -1, -1);
            return;
         }

         if (var3.e[2] > 0 && var3.e[1] == var1) {
            f.a(116, var3.e[2], -1, -1, -1);
            return;
         }
      }

      int var4 = var1 / 100;
      int var5 = 0;
      switch (var4) {
         case 0:
            var5 = 785 + var1 % 100 * 3;
            break;
         case 1:
            var5 = 803 + var1 % 100 * 3;
            break;
         case 2:
            var5 = 815 + var1 % 100 * 3;
            break;
         case 3:
            var5 = 821 + var1 % 100 * 3;
            break;
         case 4:
            var5 = 833 + var1 % 100 * 3;
            break;
         case 5:
            var5 = 845 + var1 % 100 * 3;
            break;
         case 6:
            var5 = 863 + var1 % 100 * 3;
      }

      if (var1 == 0 && f.cj == 16 && f.ck == 6) {
         var5 = 4742;
      }

      if (var1 != 0 || f.cj == 16 && f.ck == 6) {
         if (var1 == 2) {
            var2 = f(4);
            d var6;
            if ((var6 = var0.b[var2]) != null) {
               a(0, var0);
               if (u != 1028 && u != 4242) {
                  var0.a.a(92, 1);
               } else {
                  var0.a.a(91, 1);
               }
            } else {
               f.a(var5, var0.H, 0, 0);
               a(0, var0);
            }
         } else if (var1 == 4) {
            e = !e;
            f = false;
            f.au = false;
            var0.a.a(b[var0.L]);
            a(var0.a);
            a(0, var0);
         } else if (var1 == 5) {
            f = !f;
            e = false;
            f.au = false;
            if (f) {
               var0.a.a(b[2]);
            } else {
               var0.a.a(b[var0.L]);
            }

            a(var0.a);
            a(0, var0);
         } else {
            f.a(var5, var0.H, 0, 0);
            a(0, var0);
         }
      } else {
         f.a(21);
      }
   }

   public static final boolean a(d var0, d var1) {
      switch (u) {
         case 1028:
            if (var0.Q > var1.Q) {
               return true;
            }

            return false;
         case 2304:
            if (var0.Q < var1.Q) {
               return true;
            }

            return false;
         case 4242:
            if (var0.R > var1.R) {
               return true;
            }

            return false;
         case 8776:
            if (var0.R < var1.R) {
               return true;
            }

            return false;
         default:
            return false;
      }
   }

   private static void a(d var0, d var1) {
      if (var0.Q > var1.Q) {
         k(1028);
      } else if (var0.R > var1.R) {
         k(4242);
      } else if (var0.Q < var1.Q) {
         k(2304);
      } else if (var0.R < var1.R) {
         k(8776);
      }

      a(var0.a);
   }

   public final void w() {
      int var1;
      this.R = (var1 = this.e[5]) << 8;
      int var2;
      this.Q = (var2 = this.e[6]) << 8;
   }

   private boolean d() {
      int var1 = f.a(this.R) / 12;
      int var2 = f.a(this.Q) / 12;
      int var8;
      int var3 = (var8 = this.e[5]) / 12;
      int var9;
      int var4 = (var9 = this.e[6]) / 12;
      if (var1 == var3 && var2 == var4) {
         a(0, this);
         a = true;
         return true;
      }

      int var15 = f.cz;
      int var5 = 75 * Math.min(75, var15) >> 10;
      if (var1 != var3) {
         if (var3 < var1) {
            this.R -= var5 << 8;
            u = 4242;
         } else {
            this.R += var5 << 8;
            u = 8776;
         }
      } else if (var4 < var2) {
         this.Q -= var5 << 8;
         u = 1028;
      } else {
         this.Q += var5 << 8;
         u = 2304;
      }

      a(this.a);
      return false;
   }

   private static void I() {
      x = x + f.cz;
   }

   public final void e(int var1) {
      if (this.e[9] != var1) {
         switch (var1) {
            case 0:
               this.b(0 + this.e[12], -1);
            case 1:
            case 2:
            default:
               this.e[26] = this.e[9];
               this.e[9] = var1;
         }
      }
   }

   private void J() {
      switch (this.e[9]) {
         case 0:
            this.M();
            return;
         case 1:
         case 2:
            this.K();
      }
   }

   public final void x() {
      int var1;
      this.R = (var1 = this.e[10]) << 8;
      int var2;
      this.Q = (var2 = this.e[11]) << 8;
   }

   private void K() {
      int var1 = f.a(this.R) / 12;
      int var2 = f.a(this.Q) / 12;
      int var3 = f.a(f.d.R) / 12;
      int var4 = f.a(f.d.Q) / 12;
      int var12;
      int var5 = (var12 = this.e[10]) / 12;
      int var13;
      int var6 = (var13 = this.e[11]) / 12;
      if (var1 == var5 && var2 == var6) {
         if (f.ad && this.H == C) {
            a = true;
         }

         this.e(0);
      } else {
         int var7 = -1;
         if (this.e[9] == 1) {
            var7 = 75 * f.cz >> 10;
         } else if (this.e[9] == 2) {
            var7 = 150 * f.cz >> 10;
         }

         f.a(this, 1);
         this.W |= 1;
         if (var1 != var5) {
            if (var5 < var1) {
               if ((var4 - var2 < 0 ? -(var4 - var2) : var4 - var2) < 2 && var3 < var1 && var1 - var3 <= 2 && (!f.ad || C != this.H)) {
                  this.e(4);
                  return;
               }

               this.R -= var7 << 8;
               this.e[12] = 2;
            } else {
               if ((var4 - var2 < 0 ? -(var4 - var2) : var4 - var2) < 2 && var3 > var1 && var3 - var1 <= 2 && (!f.ad || C != this.H)) {
                  this.e(4);
                  return;
               }

               this.R += var7 << 8;
               this.e[12] = 3;
            }
         } else if (var6 < var2) {
            if ((var3 - var1 < 0 ? -(var3 - var1) : var3 - var1) < 2 && var4 < var2 && var2 - var4 <= 2 && (!f.ad || C != this.H)) {
               this.e(4);
               return;
            }

            this.Q -= var7 << 8;
            this.e[12] = 0;
         } else {
            if ((var3 - var1 < 0 ? -(var3 - var1) : var3 - var1) < 2 && var4 > var2 && var4 - var2 <= 2 && (!f.ad || C != this.H)) {
               this.e(4);
               return;
            }

            this.Q += var7 << 8;
            this.e[12] = 1;
         }

         if (this.e[9] == 1) {
            g var18 = this.a;
            if (this.a.d != 4 + this.e[12]) {
               this.b(4 + this.e[12], -1);
               return;
            }
         }

         if (this.e[9] == 2) {
            g var19 = this.a;
            if (this.a.d != 8 + this.e[12]) {
               this.b(8 + this.e[12], -1);
            }
         }
      }
   }

   private void L() {
      byte var1 = 0;
      switch (u) {
         case 1028:
            var1 = 1;
            break;
         case 2304:
            var1 = 0;
            break;
         case 4242:
            var1 = 3;
            break;
         case 8776:
            var1 = 2;
      }

      this.a.a(var1, -1);
   }

   private void b(int var1, int var2) {
      this.a.a(var1, var2);
   }

   public final int b() {
      return this.G == 15 ? this.e[3] : this.e[3];
   }

   private void M() {
      if (this.e[13] == 1 && a(this.R, this.Q, f.d.R, f.d.Q) > 11520) {
         this.a.a(this.e[0], -1);
         this.e[13] = 0;
      }
   }

   public final void y() {
      if (this.e[0] == 0) {
         int var3 = 0;

         for (int var2 = 1; var2 < 13 && this.e[var2] != 0; var2++) {
            var3++;
         }

         int var4 = f.a(0, var3);
         if (f.a != null && f.a.G == 4) {
            var4 = f.a.H % var3;
         }

         f.a(116, this.e[1 + var4], -1, -1, -1);
      } else {
         int var1 = 0;
         switch (this.e[0]) {
            case 0:
               var1 = f.a(0, 100);
               break;
            case 1:
               var1 = f.cg;
               break;
            case 2:
               var1 = g;
               break;
            case 3:
               var1 = f.N[0];
               break;
            case 4:
               var1 = f.N[1];
               break;
            case 5:
               var1 = f.N[2];
               break;
            case 6:
               var1 = f.N[3];
               break;
            case 7:
               var1 = f.N[4];
               break;
            case 8:
               var1 = f.N[5];
               break;
            case 9:
               var1 = f.N[6];
            case 10:
            default:
               break;
            case 11:
               var1 = f.N[7];
               break;
            case 12:
               var1 = f.N[8];
               break;
            case 13:
               var1 = f.N[9];
               break;
            case 14:
               var1 = f.N[10];
               break;
            case 15:
               var1 = f.N[11];
               break;
            case 16:
               var1 = f.N[12];
               break;
            case 17:
               var1 = f.N[13];
               break;
            case 18:
               var1 = f.N[14];
               break;
            case 19:
               var1 = f.cj - 11 + 1;
               break;
            case 20:
               var1 = 1;
               break;
            case 21:
               var1 = f.N[15];
               break;
            case 22:
               var1 = f.N[16];
         }

         while (var1 >= 0) {
            if (this.e[1 + var1] != 0) {
               if (f.cj == 15 && this.H == 675 && f.ap) {
                  var1 = 0;
               }

               f.a(116, this.e[1 + var1], -1, -1, -1);
               break;
            }

            var1--;
         }
      }
   }

   public final void z() {
      int var1 = 0;
      int var2 = this.e[1];
      int var3 = this.e[2];
      int var4 = this.e[3];
      int var5 = this.e[4];
      int var6 = 0;
      switch (this.e[0]) {
         case 0:
            var1 = f.a(0, 100);
            break;
         case 1:
            var1 = f.cg;
            break;
         case 2:
            var1 = g;
            break;
         case 3:
            var1 = f.N[0];
            break;
         case 4:
            var1 = f.N[1];
            break;
         case 5:
            var1 = f.N[2];
            break;
         case 6:
            var1 = f.N[3];
            break;
         case 7:
            var1 = f.N[4];
            break;
         case 8:
            var1 = f.N[5];
            break;
         case 9:
            var1 = f.N[6];
            break;
         case 10:
            var1 = b(this.e[5]);
            break;
         case 11:
            var1 = f.N[7];
            break;
         case 12:
            var1 = f.N[8];
            break;
         case 13:
            var1 = f.N[9];
            break;
         case 14:
            var1 = f.N[10];
            break;
         case 15:
            var1 = f.N[11];
            break;
         case 16:
            var1 = f.N[12];
            break;
         case 17:
            var1 = f.N[13];
            break;
         case 18:
            var1 = f.N[14];
            break;
         case 19:
            var1 = f.cj - 11 + 1;
            break;
         case 20:
            var1 = 1;
            break;
         case 21:
            var1 = f.N[15];
            break;
         case 22:
            var1 = f.N[16];
      }

      switch (var2) {
         case 0:
            if (var1 == var3) {
               var6 = var4;
            } else {
               var6 = var5;
            }
            break;
         case 1:
            if (var1 != var3) {
               var6 = var4;
            } else {
               var6 = var5;
            }
            break;
         case 2:
            if (var1 < var3) {
               var6 = var4;
            } else {
               var6 = var5;
            }
            break;
         case 3:
            if (var1 > var3) {
               var6 = var4;
            } else {
               var6 = var5;
            }
      }

      if (var6 != 0) {
         f.a(116, var6, -1, -1, -1);
      }
   }

   public static int b(int var0) {
      return f.bu >> var0 & 1;
   }

   private void N() {
      switch (this.e[5]) {
         case 0:
            this.O();
            return;
         case 1:
            if (this.e[6] == 0) {
               this.P();
            }
         default:
            return;
         case 2:
            this.Q();
      }
   }

   private void O() {
      if (!f.ap) {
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

      if (this.Q > f.d.Q) {
         if (this.Q - f.d.Q > 10240) {
            return false;
         }
      } else if (f.d.Q - this.Q > 11520) {
         return false;
      }

      return true;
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

   static void c(d var0) {
      if (var0 != null) {
         switch (var0.G) {
            case 53:
               i(var0);
               return;
            case 54:
               l(var0);
               return;
            case 55:
               return;
            case 56:
               j(var0);
         }
      }
   }

   static void d(d var0) {
      if (var0 != null) {
         if (!f.ap
            || var0.H == 10201
            || var0.H == 10202
            || var0.H == 10203
            || var0.H == 10204
            || var0.H == 10299
            || var0.H == 10300
            || f.cj == 11 && var0.H == 283
            || f.cj == 12 && var0.H == 701
            || f.cj == 13 && var0.H == 701
            || f.cj == 15 && var0.H == 711) {
            if (f.bL != 2) {
               switch (var0.G) {
                  case 53:
                  case 56:
                     k(var0);
                     return;
                  case 54:
                     m(var0);
                  case 55:
               }
            }
         }
      }
   }

   private static void i(d var0) {
      if (var0 != null) {
         var0.e[4] = 1;
      }
   }

   private static void j(d var0) {
      if (var0 != null) {
         var0.e[9] = 1;
      }
   }

   private static void k(d var0) {
      if (var0 != null && f.bO == 0) {
         if (var0.G == 53 && var0.e[0] == 1 || var0.G == 56 && var0.e[0] == 1) {
            int var1;
            int var2;
            int var3;
            if (var0.G == 56) {
               var1 = var0.e[1];
               var2 = var0.e[2];
               var3 = var0.e[9];
            } else {
               var1 = var0.e[1];
               var2 = var0.e[2];
               var3 = var0.e[4];
            }

            int var4 = f.a(f.d.R);
            int var5 = f.a(f.d.Q);
            int var6 = f.a(var0.R);
            int var7 = f.a(var0.Q);
            int var8 = var6 + var1;
            int var9 = var7 + var2;
            boolean var10 = var5 >= var7 && var9 > var5 && var4 >= var6 && var8 > var4;
            boolean var11;
            if ((var11 = var3 == 1) && var10) {
               if (var0.G == 56) {
                  if (var0.e[3] == -1) {
                     var0.e[3] = f.ck;
                  }

                  f.a(var0.e[3], var0.e[4], var0.e[5], -1, 0, 0);
               } else if (var0.e[3] >= 0) {
                  f.a(116, var0.e[3], -1, -1, -1);
               }
            }

            if (var0.G == 56) {
               var0.e[9] = var10 ? 0 : 1;
               return;
            }

            var0.e[4] = var10 ? 0 : 1;
         }
      }
   }

   private static void l(d var0) {
      if (var0 != null) {
         var0.e[4] = -1;
      }
   }

   static void e(d var0) {
      if (var0 != null) {
         var0.e[0] = 1;
         var0.e[4] = var0.e[1] * 1000;
      }
   }

   private static void m(d var0) {
      if (var0 != null) {
         if (var0.e[0] == 1 && var0.e[4] >= 0) {
            var0.e[4] = var0.e[4] - f.cz;
            if (var0.e[4] <= 0) {
               var0.e[4] = -1;
               var0.e[0] = 0;
               if (var0.e[2] >= 0) {
                  f.a(116, var0.e[2], -1, -1, -1);
               }
            }
         }
      }
   }

   private boolean f() {
      int var2;
      int var5;
      return this.R - f.d.R > 10240 || f.d.R - (this.R + ((var2 = this.e[1]) << 8)) > 10240
         ? false
         : this.Q - f.d.Q <= 15360 && f.d.Q - (this.Q + ((var5 = this.e[2]) << 8)) <= 15360;
   }

   public static d a(int[] var0) {
      return a(1, var0);
   }

   public static d a(int var0, int[] var1) {
      d var2;
      (var2 = new d()).a(var1);
      a(var2, var0);
      return var2;
   }

   static {
      int[] var10000 = new int[]{-1, -1, -1, -1, -1};
   }
}
