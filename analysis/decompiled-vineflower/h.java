import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class h {
   protected static final byte[] a = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   protected static final byte[] b = new byte[]{73, 72, 68, 82};
   protected static final byte[] c = new byte[]{80, 76, 84, 69};
   protected static final byte[] d = new byte[]{116, 82, 78, 83};
   protected static final byte[] e = new byte[]{73, 68, 65, 84};
   protected static final byte[] f = new byte[]{8, 3, 0, 0, 0};
   protected static final byte[] g = new byte[]{0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
   static final byte[] h = new byte[]{120, -100, 1};
   public static int[] a = new int[256];
   public static boolean a = false;
   public static boolean b = false;
   public static int a = 0;
   public static int b = 0;
   int c = -1;
   private int A = -1;
   private int B = -1;
   private byte[] C;
   private static final boolean i = false;
   private static int[] j = null;
   private boolean j = false;
   static int d;
   static int e;
   static int f;
   int g;
   int h;
   private int C;
   private int D;
   private int E;
   boolean c = false;
   boolean d = false;
   static byte[] i;
   byte[] j;
   short[][] a;
   private short b;
   private int F;
   private int[] k;
   static short[] a;
   static int i = -1;
   static int j = -1;
   static int k = -1;
   static int l = -1;
   static int m = -1;
   private static int G = 0;
   static int[] b;
   static int[] c;
   int n;
   short[] b;
   short[] c;
   byte[] k;
   byte[] l;
   short[] d;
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
   short[][] c;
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
   static final int[] d = new int[]{0, 2, 1, 3, 5, 7, 4, 6};
   static final int[] e = new int[]{1, 0, 3, 2, 6, 7, 4, 5};
   static final int[] f = new int[]{2, 3, 0, 1, 5, 4, 7, 6};
   static final int[] g = new int[]{4, 5, 6, 7, 3, 2, 1, 0};
   byte[] A;
   int[] h;
   byte[] B;
   static int v;
   static int w;
   static int x;
   static int y;
   static int[] i = new int[4];
   static boolean g = true;
   static boolean h = false;
   static int z;
   private static boolean k;
   private static char a;

   final void a(byte[] var1, int var2) {
      this.a(var1, var2, 16777215, 1, null);
   }

   private int a(int var1, byte[] var2) {
      this.n = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
      if (this.n > 0) {
         if ((this.p & 32) != 0) {
            this.b = new short[this.n];
            this.c = new short[this.n];
         }

         this.k = new byte[this.n];
         this.l = new byte[this.n];
         int var3 = 0;
         byte var4 = 0;
         short[][] var5 = (short[][])null;
         this.A = new byte[this.n];
         this.h = new int[this.n];
         boolean var6 = false;
         boolean var7 = false;
         boolean var8 = false;
         boolean var9 = false;
         boolean var10 = false;

         for (int var12 = 0; var12 < this.n; var12++) {
            var9 = false;
            var10 = false;
            if ((var2[var1] & 255) == 0) {
               var1++;
               this.A[var12] = 0;
               var6 = false;
               var7 = true;
               var8 = true;
            } else if ((var2[var1] & 255) == 255) {
               var1++;
               this.A[var12] = 1;
               var6 = true;
               var7 = false;
               var8 = true;
            } else if ((var2[var1] & 255) == 254) {
               var1++;
               this.A[var12] = 2;
               var6 = true;
               var7 = false;
               var8 = true;
            } else if ((var2[var1] & 255) == 253) {
               var1++;
               this.A[var12] = 5;
               var6 = false;
               var7 = false;
               var8 = true;
            } else if ((var2[var1] & 255) == 252) {
               var1++;
               this.A[var12] = 3;
               var6 = true;
               var7 = false;
               var8 = true;
               var9 = true;
            } else if ((var2[var1] & 255) == 251) {
               var1++;
               this.A[var12] = 4;
               var6 = true;
               var7 = false;
               var8 = true;
               var9 = true;
            } else if ((var2[var1] & 255) == 250) {
               var1++;
               this.A[var12] = 6;
               var6 = true;
               var7 = false;
               var8 = false;
               var10 = true;
            } else if ((var2[var1] & 255) == 249) {
               var1++;
               this.A[var12] = 7;
               var6 = true;
               var7 = false;
               var8 = false;
               var10 = true;
            }

            if (var6) {
               this.h[var12] = (var2[var1++] & 255) + ((var2[var1++] & 255) << 8) + ((var2[var1++] & 255) << 16) + ((var2[var1++] & 255) << 24);
            }

            if (var7 && (this.p & 32) != 0) {
               this.b[var12] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               this.c[var12] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
            }

            if (var8) {
               this.k[var12] = var2[var1++];
               this.l[var12] = var2[var1++];
            }

            if (var9) {
               if (var5 == null) {
                  var5 = new short[this.n][];
               }

               short[] var13;
               (var13 = new short[2])[0] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var13[1] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var5[var12] = var13;
               var3++;
               var4 += 2;
            }

            if (var10) {
               if (var5 == null) {
                  var5 = new short[this.n][];
               }

               short[] var39;
               (var39 = new short[4])[0] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var39[1] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var39[2] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var39[3] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               var5[var12] = var39;
               var3++;
               var4 += 4;
            }
         }

         if (var3 > 0) {
            this.d = new short[var4];
            this.e = new short[var3 << 1];
            int var38 = 0;
            short var40 = 0;

            for (short var15 = 0; var15 < this.n; var15++) {
               byte var14;
               if (this.A[var15] == 3 || this.A[var15] == 4) {
                  var14 = 2;
               } else if (this.A[var15] != 6 && this.A[var15] != 7) {
                  var14 = -1;
               } else {
                  var14 = 4;
               }

               if (var14 > 0) {
                  this.e[(var38 << 1) + 0] = var15;
                  this.e[(var38 << 1) + 1] = var40;

                  for (int var16 = 0; var16 < var14; var16++) {
                     this.d[var40] = var5[var15][var16];
                     var40++;
                  }

                  var5[var15] = null;
                  var38++;
               }
            }
         }
      }

      return var1;
   }

   private int b(int var1, byte[] var2) {
      short var3;
      if ((var3 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8))) > 0) {
         this.o = new byte[var3];
         this.q = new byte[var3];
         this.r = new byte[var3];
         this.p = new byte[var3];

         for (int var4 = 0; var4 < var3; var4++) {
            this.o[var4] = var2[var1++];
            this.q[var4] = var2[var1++];
            this.r[var4] = var2[var1++];
            this.p[var4] = var2[var1++];
         }
      }

      return var1;
   }

   private int c(int var1, byte[] var2) {
      short var3;
      if ((var3 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8))) > 0) {
         this.m = new byte[var3];
         this.f = new short[var3];

         for (int var6 = 0; var6 < var3; var6++) {
            this.m[var6] = var2[var1++];
            this.f[var6] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
         }
      }

      return var1;
   }

   private int d(int var1, byte[] var2) {
      short var3;
      if ((var3 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8))) > 0) {
         this.t = new byte[var3];
         this.u = new byte[var3];
         this.v = new byte[var3];
         this.w = new byte[var3];
         this.x = new byte[var3];

         for (int var4 = 0; var4 < var3; var4++) {
            this.t[var4] = var2[var1++];
            this.u[var4] = var2[var1++];
            this.v[var4] = var2[var1++];
            this.w[var4] = var2[var1++];
            this.x[var4] = var2[var1++];
         }
      }

      return var1;
   }

   private int e(int var1, byte[] var2) {
      short var3;
      if ((var3 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8))) > 0) {
         this.s = new byte[var3];
         this.h = new short[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            this.s[var5] = var2[var1++];
            this.h[var5] = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
         }
      }

      return var1;
   }

   private void a(byte[] var1, int var2, int var3, int var4, Image var5) {
      try {
         if (var1 != null) {
            if (g) {
               System.gc();
            }

            var2++;
            var2++;
            boolean var6 = false;
            this.p = (var1[var2++] & 255) + ((var1[var2++] & 255) << 8) + ((var1[var2++] & 255) << 16) + ((var1[var2++] & 255) << 24);
            var2 = this.a(var2, var1);
            var2 = this.b(var2, var1);
            var2 = this.c(var2, var1);
            var2 = this.d(var2, var1);
            var2 = this.e(var2, var1);
            if (this.n <= 0) {
               if (g) {
                  System.gc();
               }
            } else {
               if ((this.p & 16777216) != 0) {
                  this.a(var2, var1, var3, var4);
               }

               this.b = new short[55][];
               this.o = -1;
               int var7;
               if ((var7 = this.b()) > 0) {
                  int var8 = 0;
                  if ((this.p & 1024) == 0) {
                     this.n = new byte[var7 << 2];

                     for (int var9 = 0; var9 < var7; var9++) {
                        this.a(i, var9, 0, 0, 0);
                        this.n[var8++] = (byte)i[0];
                        this.n[var8++] = (byte)i[1];
                        this.n[var8++] = (byte)(i[2] - i[0]);
                        this.n[var8++] = (byte)(i[3] - i[1]);
                     }
                  } else {
                     this.g = new short[var7 << 2];

                     for (int var28 = 0; var28 < var7; var28++) {
                        this.a(i, var28, 0, 0, 0);
                        this.g[var8++] = (short)i[0];
                        this.g[var8++] = (short)i[1];
                        this.g[var8++] = (short)(i[2] - i[0]);
                        this.g[var8++] = (short)(i[3] - i[1]);
                     }
                  }
               }

               if (g) {
                  System.gc();
               }
            }
         }
      } catch (Exception var10) {
      }
   }

   final void a(boolean var1) {
      this.z = null;
      this.c = (short[][])null;
      this.a = (int[][])null;
      this.y = null;
      this.i = null;
      this.B = null;
      if (g) {
         System.gc();
      }
   }

   final void a(int var1, byte[] var2) {
      if (this.b[var1] == null) {
         this.b[var1] = new short[this.n];

         for (int var3 = 0; var3 < this.n; var3++) {
            this.b[var1][var3] = (short)var3;
         }
      }

      if (var2 != null) {
         int var6 = 0;

         while (var6 < var2.length) {
            int var4 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            int var5 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            this.b[var1][var4] = (short)var5;
         }
      }
   }

   final int a(int var1, int var2) {
      return this.u[this.h[var1] + var2] & 0xFF;
   }

   final int a(int var1) {
      return this.s[var1] & 0xFF;
   }

   private int g(int var1) {
      return this.m[var1] & 0xFF;
   }

   private int h(int var1) {
      return this.k[var1] & 0xFF;
   }

   final int b(int var1) {
      return this.l[var1] & 0xFF;
   }

   private int i(int var1) {
      return this.v[var1];
   }

   private int j(int var1) {
      return this.w[var1];
   }

   private int k(int var1) {
      return this.q[var1];
   }

   private int l(int var1) {
      return this.r[var1];
   }

   final int c(int var1) {
      return (this.p & 1024) == 0 ? this.n[(var1 << 2) + 2] & 0xFF : this.g[(var1 << 2) + 2] & 65535;
   }

   final int d(int var1) {
      return (this.p & 1024) == 0 ? this.n[(var1 << 2) + 3] & 0xFF : this.g[(var1 << 2) + 3] & 65535;
   }

   final int e(int var1) {
      return (this.p & 1024) == 0 ? this.n[(var1 << 2) + 0] : this.g[(var1 << 2) + 0];
   }

   final int f(int var1) {
      return (this.p & 1024) == 0 ? this.n[(var1 << 2) + 1] : this.g[(var1 << 2) + 1];
   }

   final int b(int var1, int var2) {
      int var3 = this.f[var1] + var2;
      int var4 = this.p[var3] & 255;
      return this.o[var3] & 0xFF | (var4 & 192) << 2;
   }

   private int d(int var1, int var2) {
      return this.k(this.f[var1] + var2);
   }

   private int e(int var1, int var2) {
      return this.l(this.f[var1] + var2);
   }

   final int c(int var1, int var2) {
      int var4 = this.h[var1] + var2;
      return this.t[var4] & 0xFF | (this.x[var4] & 192) << 2;
   }

   final void a(int[] var1, int var2, int var3, int var4, int var5, int var6) {
      v = Integer.MAX_VALUE;
      w = Integer.MAX_VALUE;
      x = Integer.MIN_VALUE;
      y = Integer.MIN_VALUE;
      G = 1;
      int var14 = var6;
      int var13 = var5;
      int var12 = var4;
      int var11 = var3;
      int var10 = var2;
      this.a((Graphics)null, var10, var11, var12, var13, var14, 0, 0);
      G = 0;
      var1[0] = v;
      var1[1] = w;
      var1[2] = x;
      var1[3] = y;
   }

   final void a(int[] var1, int var2, int var3, int var4, int var5) {
      v = Integer.MAX_VALUE;
      w = Integer.MAX_VALUE;
      x = Integer.MIN_VALUE;
      y = Integer.MIN_VALUE;
      G = 1;
      int var12 = var5;
      int var11 = var4;
      int var10 = var3;
      int var9 = var2;
      this.a(null, var9, var10, var11, var12, 0, 0);
      G = 0;
      var1[0] = v;
      var1[1] = w;
      var1[2] = x;
      var1[3] = y;
   }

   private Image a(int var1, int var2) {
      if (this.a != null && var2 >= 0 && var2 < this.a.length && this.a[var2] != null && var1 >= 0 && var1 < this.a[var2].length) {
         return this.a[var2][var1];
      } else {
         return this.a != null && var2 >= 0 && var2 < this.a.length && this.a[var2] != null && var1 >= 0 && var1 < this.a[var2].length
            ? this.a[var2][var1][0]
            : null;
      }
   }

   final int a() {
      return this.s == null ? 0 : this.s.length;
   }

   final int b() {
      return this.m == null ? 0 : this.m.length;
   }

   private boolean a(int var1) {
      return this.i == null ? false : this.y != null;
   }

   private byte[] a(int var1) {
      return this.y;
   }

   private int m(int var1) {
      return this.i[var1] & 65535;
   }

   public static int[] a(int[] var0) {
      if (var0 != null && var0 == b) {
         if (var0 != null && var0 == c) {
            return null;
         }

         if (c == null) {
            c = new int[1];
         }

         return c;
      } else {
         if (b == null) {
            b = new int[2048];
         }

         return b;
      }
   }

   private static boolean a() {
      return false;
   }

   final void b(boolean var1) {
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.h[var2] + var3;
      int var10 = this.t[var9] & 255 | (this.x[var9] & 192) << 2;
      int var12 = this.i(var9);
      int var13 = this.j(var9);
      int var14 = this.x[var9] & 15;
      if ((var6 & 1) != 0) {
         var14 = e[var14 & 7] | var14 & -8;
         var12 = -var12;
      }

      if ((var6 & 2) != 0) {
         var14 = f[var14 & 7] | var14 & -8;
         var13 = -var13;
      }

      if ((var6 & 4) != 0) {
         var14 = g[var14 & 7] | var14 & -8;
         int var11 = var12;
         var12 = -var13;
         var13 = var11;
      }

      this.a(var1, var10, var4 + var12, var5 + var13, var14, var7, var8);
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8;
      if ((var8 = this.g(var2)) > 0) {
         if (a()) {
            z = 268435455;
         }

         for (int var9 = 0; var9 < var8; var9++) {
            this.b(var1, var2, var9, var3, var4, var5, var6, var7);
         }

         if (a()) {
            z = 268435455;
         }
      }
   }

   private void b(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.f[var2] + var3;
      int var10 = this.p[var9] & 255;
      int var11;
      int var12 = var11 = this.o[var9] & 255 | (var10 & 192) << 2;
      if ((var10 & 16) == 0 && this.o >= 0) {
         var11 = this.b[this.o][var11];
      }

      int var14 = 0;
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;
      if ((var10 & 16) == 0) {
         var16 = this.h(var11);
         var17 = this.b(var11);
      }

      var14 = this.k(var9);
      var15 = this.l(var9);
      if ((var10 & 4) != 0) {
         int var13 = var16;
         var16 = var17;
         var17 = var13;
      }

      if ((var6 & 1) != 0) {
         var10 = e[var10 & 7] | var10 & -8;
         var14 = -var14 - var16;
      }

      if ((var6 & 2) != 0) {
         var10 = f[var10 & 7] | var10 & -8;
         var15 = -var15 - var17;
      }

      if ((var6 & 4) != 0) {
         var10 = g[var10 & 7] | var10 & -8;
         int var23 = var14;
         var14 = -var15 - var17;
         var15 = var23;
      }

      var4 += var14;
      var5 += var15;
      if ((var10 & 16) != 0) {
         this.a(var1, var11, var4, var5, var10 & 15, var7, var8);
      } else {
         this.a(var1, var12, var4, var5, var10 & 15);
      }
   }

   private int a(int var1, byte[] var2, int var3, int var4) {
      if ((this.p & 16777216) != 0) {
         if (var1 >= var2.length) {
            return var1;
         }

         short var5 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
         this.q = var2[var1++] & 255;
         this.r = var2[var1++] & 255;
         if (this.r == 0) {
            this.r = 256;
         }

         if (this.a == null) {
            this.a = new int[16][];
         }

         for (int var6 = 0; var6 < this.q; var6++) {
            this.a[var6] = new int[this.r];
            if (var5 == -30584) {
               for (int var42 = 0; var42 < this.r; var42++) {
                  int var47;
                  if (((var47 = (var2[var1++] & 255) + ((var2[var1++] & 255) << 8) + ((var2[var1++] & 255) << 16) + ((var2[var1++] & 255) << 24)) & 0xFF000000)
                     != -16777216) {
                     this.e = true;
                     if ((var47 & 0xFF000000) != 0) {
                        this.f = true;
                     }
                  }

                  this.a[var6][var42] = var47;
               }
            } else if (var5 == 17476) {
               for (int var41 = 0; var41 < this.r; var41++) {
                  short var46;
                  if (((var46 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8))) & '\uf000') != 61440) {
                     this.e = true;
                     if ((var46 & '\uf000') != 0) {
                        this.f = true;
                     }
                  }

                  this.a[var6][var41] = (var46 & '\uf000') << 16
                     | (var46 & '\uf000') << 12
                     | (var46 & 3840) << 12
                     | (var46 & 3840) << 8
                     | (var46 & 240) << 8
                     | (var46 & 240) << 4
                     | (var46 & 15) << 4
                     | var46 & 15;
               }
            } else if (var5 == 21781) {
               for (int var40 = 0; var40 < this.r; var40++) {
                  short var45 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
                  int var49 = -16777216;
                  if ((var45 & '耀') != 32768) {
                     var49 = 0;
                     this.e = true;
                  }

                  int var51;
                  if ((var51 = var49 | (var45 & 31744) << 9 | (var45 & 992) << 6 | (var45 & 31) << 3) == 16253176) {
                     var51 = 16711935;
                  }

                  this.a[var6][var40] = var51;
               }
            } else if (var5 == 25861) {
               for (int var7 = 0; var7 < this.r; var7++) {
                  short var8 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
                  int var9 = -16777216;
                  if ((var8 & '\uffff') == 63519) {
                     var9 = 0;
                     this.e = true;
                  }

                  int var10;
                  if ((var10 = var9 | (var8 & '\uf800') << 8 | (var8 & 2016) << 5 | (var8 & 31) << 3) == 16253176) {
                     var10 = 16711935;
                  }

                  this.a[var6][var7] = var10;
               }
            }
         }

         this.a = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
         if (this.a == 25840 || this.a == -22976) {
            int var37 = this.r - 1;
            this.t = 1;

            for (this.u = 0; var37 != 0; this.u++) {
               var37 >>= 1;
               this.t <<= 1;
            }

            this.t--;
         }

         if (this.n > 0) {
            this.i = new short[this.n];
            int var38 = 0;
            int var43 = var1;

            for (int var48 = 0; var48 < this.n; var48++) {
               int var50;
               if ((this.p & 128) != 0) {
                  var50 = (var2[var1++] & 255) + ((var2[var1++] & 255) << 8) + ((var2[var1++] & 255) << 16) + ((var2[var1++] & 255) << 24);
               } else {
                  var50 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               }

               this.i[var48] = (short)var38;
               var38 += var50;
               var1 += var50;
            }

            var1 = var43;
            this.y = new byte[var38];

            for (int var39 = 0; var39 < this.n; var39++) {
               if ((this.p & 128) != 0) {
                  var43 = (var2[var1++] & 255) + ((var2[var1++] & 255) << 8) + ((var2[var1++] & 255) << 16) + ((var2[var1++] & 255) << 24);
               } else {
                  var43 = (short)((var2[var1++] & 255) + ((var2[var1++] & 255) << 8));
               }

               System.arraycopy(var2, var1, this.a(var39), this.m(var39), var43);
               var1 += var43;
            }
         }
      }

      return var1;
   }

   final void a(int var1, int var2, int var3, int var4) {
      this.e(var1);
      if (i && j != null) {
         this.f(var1);
      }

      if (this.n != 0) {
         if (var3 == -1) {
            var3 = this.n - 1;
         }

         if ((this.p & 16777224) != 0) {
            if (var4 >= 0) {
               for (int var5 = var2; var5 <= var3; var5++) {
                  this.a[var1][var5] = this.a[var4][var5];
               }
            } else {
               int var8 = this.s;
               this.s = var1;
               if (g) {
                  System.gc();
               }

               for (int var9 = var2; var9 <= var3; var9++) {
                  if (this.A[var9] == 0) {
                     int var10 = this.h(var9);
                     int var11 = this.b(var9);
                     int[] var13;
                     if (var10 > 0 && var11 > 0 && (var13 = this.a(var9)) != null) {
                        if (i && j != null) {
                           this.c(var13, var10, var11, var1, var9);
                        } else {
                           this.b(var13, var10, var11, var1, var9);
                        }
                     }
                  }
               }

               if (g) {
                  System.gc();
               }

               this.s = var8;
            }
         }

         if (g) {
            System.gc();
         }
      }
   }

   private void b(int[] var1, int var2, int var3, int var4, int var5) {
      int var6 = var2 * var3;
      if (this.a[var4][var5] == null || this.a[var4][var5].length != var6) {
         this.a[var4][var5] = new int[var6];
      }

      System.arraycopy(var1, 0, this.a[var4][var5], 0, var6);
   }

   final void a(int var1) {
      boolean var2 = g;
      if (g) {
         System.gc();
         g = false;
      }

      int var3 = this.B.length;

      for (int var7 = 0; var7 < var3; var7++) {
         if (this.a(var7, var1) == null && this.B[var7] != 0) {
            int var6 = var7 + 1;

            while (var6 < var3 && this.a(var6, var1) == null && this.B[var6] != 0) {
               var6++;
            }

            this.a(var1, var7, var6 - 1, -1);
            var7 = var6;
         }
      }

      g = var2;
      if (g) {
         System.gc();
      }
   }

   final void b(int var1) {
      int var2 = this.B.length;

      for (int var3 = 0; var3 < var2; var3++) {
         if (this.a(var3, var1) != null && this.B[var3] == 0) {
            this.c(var1, var3);
         }
      }
   }

   private void a(Object var1) {
      this.a = (int[][][])var1;
   }

   final void a(h var1) {
      this.a(var1.a);
   }

   private void e(int var1) {
      if (this.a == null) {
         this.a = new int[this.q][][];
      }

      if (this.a[var1] == null) {
         this.a[var1] = new int[this.n][];
      }
   }

   private void c(int var1, int var2) {
      if (this.a != null && var1 < this.a.length) {
         if (var2 == -1) {
            this.a[var1] = (int[][])null;
            return;
         }

         if (this.a[var1] != null) {
            this.a[var1][var2] = null;
         }
      }
   }

   private int n(int var1) {
      if (this.e != null) {
         for (byte var2 = 0; var2 < this.e.length; var2 += 2) {
            if (this.e[var2] == var1) {
               return this.e[var2 + 1];
            }
         }
      }

      return -1;
   }

   final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.o >= 0) {
         var2 = this.b[this.o][var2];
      }

      if (G == 3) {
         this.B[var2] = (byte)(this.B[var2] | 1 << (var5 & 7));
      } else {
         int var6 = this.h(var2);
         int var7 = this.b(var2);
         int var8 = var6;
         int var9 = var7;
         if ((var5 & 4) != 0) {
            int var10 = var6;
            var6 = var7;
            var7 = var10;
         }

         if (this.A[var2] != 0 && var1 != null) {
            var1.setColor(this.h[var2]);
            switch (this.A[var2]) {
               case 1:
                  f.b(var3, var4, --var6, --var7);
                  return;
               case 2:
                  if ((this.h[var2] & 0xFF000000) != -16777216 && (this.h[var2] & 0xFF000000) != 0) {
                     f.d(this.h[var2]);
                     f.d(var1, var3, var4, var6, var7);
                     return;
                  }

                  f.c(var1, var3, var4, var6, var7);
                  return;
               case 3:
               case 4:
                  int var46;
                  if ((var46 = this.n(var2)) == -1) {
                     return;
                  }

                  int var49 = this.d[var46 + 0];
                  int var52 = this.d[var46 + 1];
                  if ((var5 & 1) != 0) {
                     var49 = 90 - var49;
                  }

                  if ((var5 & 2) != 0) {
                     var49 = -var49;
                     var52 = -var52;
                  }

                  if ((var5 & 4) != 0) {
                     var49 -= 90;
                  }

                  if (this.A[var2] != 3) {
                     var1.fillArc(var3, var4, var6, var7, var49, var52);
                     return;
                  }

                  var1.drawArc(var3, var4, var6, var7, var49, var52);
               case 5:
               default:
                  break;
               case 6:
               case 7:
                  int var45;
                  if ((var45 = this.n(var2)) != -1) {
                     short var48 = this.d[var45 + 0];
                     short var51 = this.d[var45 + 1];
                     short var54 = this.d[var45 + 2];
                     short var14 = this.d[var45 + 3];
                     if (this.A[var2] == 6) {
                        var1.drawLine(var3, var4, var3 + var48, var4 + var51);
                        var1.drawLine(var3 + var48, var4 + var51, var3 + var54, var4 + var14);
                        var1.drawLine(var3, var4, var3 + var54, var4 + var14);
                        return;
                     }

                     var1.fillTriangle(var3, var4, var3 + var48, var4 + var51, var3 + var54, var4 + var14);
                  }
            }
         } else if (G == 1) {
            if (var3 < v) {
               v = var3;
            }

            if (var4 < w) {
               w = var4;
            }

            if (var3 + var6 > x) {
               x = var3 + var6;
            }

            if (var4 + var7 > y) {
               y = var4 + var7;
            }
         } else {
            if (this.s == this.A && this.C != null && this.C[var2] != (byte)this.B) {
               boolean var42 = g;
               g = false;
               this.a(this.s, var2, var2, -1);
               g = var42;
               this.C[var2] = (byte)this.B;
            }

            if (var6 > 0 && var7 > 0) {
               if (f.a(var1)) {
                  int var43 = f.a(var1);
                  int var11 = f.b(var1);
                  int var12 = f.c(var1);
                  int var13 = f.d(var1);
                  if (var3 + var6 < var43 || var4 + var7 < var11 || var3 >= var43 + var12 || var4 >= var11 + var13) {
                     return;
                  }
               }

               int[] var44 = null;
               Object var47 = null;
               Object var50 = null;
               if ((this.p & 16777224) != 0) {
                  if (this.a != null && this.a[this.s] != null) {
                     var44 = this.a[this.s][var2];
                  }

                  boolean var53 = this.e;
                  if (var44 == null) {
                     var44 = this.a(var2);
                     if (a()) {
                        z = this.s << 16 | var2;
                     }
                  }

                  if (f.aS && (f.cO & 3552) != 0) {
                     if ((var44 = f.a(var1, var44, var3, var4, var8, var9, var5, var53, this.f)) == null) {
                        return;
                     }

                     var53 = f.aU;
                     var6 = f.cP;
                     var7 = f.cQ;
                     var5 = 0;
                     var8 = var6;
                     var9 = var7;
                  }

                  if (this.a(var44, var3, var4, var6, var7, var5, 0, 0)) {
                     f.a(var1, var44, 0, var8, var3, var4, var8, var9, var53, var53, var5);
                  }
               }
            }
         }
      }
   }

   private static void d() {
   }

   private void f(int var1) {
   }

   private void c(int[] var1, int var2, int var3, int var4, int var5) {
   }

   final Object a(int var1) {
      return this.a(var1);
   }

   private int[] a(int var1) {
      return this.a(var1) && this.a(this.a(var1), this.m(var1), this.h(var1), this.b(var1)) ? b : null;
   }

   private boolean a(byte[] var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var3 * var4;
      if (b == null) {
         b = new int[2048];
      }

      Object var8 = null;
      if (this.a == null) {
         return false;
      }

      if ((var8 = this.a[this.s]) == null) {
         return false;
      }

      int var9 = 0;
      if (this.a != 25840) {
         if (this.a == 10225) {
            while (var5 < var6) {
               int var45;
               if ((var45 = var1[var2++] & 255) > 127) {
                  int var13 = var1[var2++] & 255;
                  var9 = (int)((Object[])var8)[var13];
                  var45 -= 128;

                  while (var45-- > 0) {
                     b[var5++] = var9;
                  }
               } else {
                  b[var5++] = (int)((Object[])var8)[var45];
               }
            }
         } else if (this.a == 22258) {
            var2--;
            var5--;
            var6--;

            while (var5 < var6) {
               int var40;
               if ((var40 = var1[++var2]) < 0) {
                  var40 += 128;

                  while (true) {
                     b[++var5] = (int)((Object[])var8)[var1[++var2] & 0xFF];
                     if (--var40 <= 0) {
                        break;
                     }
                  }
               } else {
                  var9 = (int)((Object[])var8)[var1[++var2] & 0xFF];

                  while (true) {
                     b[++var5] = var9;
                     if (--var40 <= 0) {
                        break;
                     }
                  }
               }
            }
         } else if (this.a == 5632) {
            int var29;
            var6 = (var29 = var6 + ((var6 & 1) == 0 ? 0 : 2)) >> 1;

            while (--var6 >= 0) {
               byte var42 = var1[var2++];
               b[var5++] = (int)((Object[])var8)[var42 >> 4 & 15];
               b[var5++] = (int)((Object[])var8)[var42 & 15];
            }
         } else if (this.a == 1024) {
            int var31;
            var6 = (var31 = var6 + ((var6 & 3) == 0 ? 0 : 4)) >> 2;

            while (--var6 >= 0) {
               byte var43 = var1[var2++];
               b[var5++] = (int)((Object[])var8)[var43 >> 6 & 3];
               b[var5++] = (int)((Object[])var8)[var43 >> 4 & 3];
               b[var5++] = (int)((Object[])var8)[var43 >> 2 & 3];
               b[var5++] = (int)((Object[])var8)[var43 & 3];
            }
         } else if (this.a == 512) {
            int var33;
            var6 = (var33 = var6 + ((var6 & 7) == 0 ? 0 : 8)) >> 3;

            while (--var6 >= 0) {
               byte var44 = var1[var2++];
               b[var5++] = (int)((Object[])var8)[var44 >> 7 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 6 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 5 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 4 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 3 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 2 & 1];
               b[var5++] = (int)((Object[])var8)[var44 >> 1 & 1];
               b[var5++] = (int)((Object[])var8)[var44 & 1];
            }
         } else if (this.a == 22018) {
            while (--var6 >= 0) {
               b[var5++] = (int)((Object[])var8)[var1[var2++] & 0xFF];
            }
         }
      } else {
         while (var5 < var6) {
            int var12 = var1[var2++] & 255;
            var9 = (int)((Object[])var8)[var12 & this.t];
            var12 >>= this.u;

            while (var12-- >= 0) {
               b[var5++] = var9;
            }
         }
      }

      return true;
   }

   final void a(short[] var1) {
      this.b = var1[0];
      this.a = new short[this.b][];
      int var2 = 1;

      for (int var3 = 0; var3 < this.b; var3++) {
         this.a[var3] = new short[2];
         this.a[var3][0] = var1[var2++];
         this.a[var3][1] = var1[var2++];
      }

      int var9 = var2;

      while (var9 < var1.length) {
         short var4 = var1[var9++];
         short var5;
         short[] var6;
         (var6 = new short[(var5 = var1[var9++]) * 2 + 2])[0] = this.a[var4][0];
         var6[1] = this.a[var4][1];

         for (int var7 = 0; var7 < var5; var7++) {
            var6[var7 * 2 + 2] = var1[var9++];
            var6[var7 * 2 + 3] = var1[var9++];
         }

         this.a[var4] = var6;
      }

      this.e();
   }

   private int o(int var1) {
      if (this.a == null) {
         return 0;
      }

      int var2 = var1 % this.b;
      if (this.a[var2][0] == var1) {
         return this.a[var2][1];
      }

      byte var3 = 2;
      int var4 = this.a[var2].length;

      while (var3 < var4 && this.a[var2][var3] != var1) {
         var3 += 2;
      }

      return var3 >= var4 ? 1 : this.a[var2][var3 + 1];
   }

   private void e() {
      int var1 = 0;
      this.E = -this.e(0, 0);
      var1 = this.e(0, 1);
      this.g = this.E + var1;
      this.a();
      this.f();
   }

   final void a() {
      this.h = this.e(0, 2) - this.e(0, 1);
   }

   private void f() {
      this.D = this.d(this.o(32), 0);
   }

   final short[] a(String var1, int var2, boolean var3) {
      if (a == null) {
         a = new short[1000];
      }

      int var4 = var1.length();
      short var5 = 0;
      short var6 = 1;
      short var7 = 0;
      boolean var8 = this.d;
      boolean var9 = this.c;
      int var10 = this.s;
      boolean var11 = false;
      short var12 = 0;
      boolean var13 = this.d;
      boolean var14 = this.c;
      int var15 = this.s;
      int var16 = 0;
      var16 = (var16 = var15 & 4095) | (var13 ? 4096 : 0) | (var14 ? 8192 : 0);

      for (int var17 = 0; var17 < var4; var17++) {
         char var18;
         if ((var18 = var1.charAt(var17)) == 32 || k && var18 == a) {
            if (var18 == 32) {
               var5 = (short)(var5 + this.D);
            }

            var7 = (short)var17;
            var8 = var13;
            var11 = true;
            var12 = 0;
            var9 = var14;
            var10 = var15;
            if (var5 > var2 && !var3) {
               var11 = false;

               for (int var39 = var7; var39 >= 0 && (var1.charAt(var39) == ' ' || k && var18 == a); var39--) {
                  if (var1.charAt(var39) == ' ') {
                     var5 = (short)(var5 - this.D);
                  }
               }

               while (var7 < var4 && (var1.charAt(var7) == ' ' || k && var18 == a)) {
                  var7++;
               }

               var17 = --var7;
               var13 = var8;
               a[var6++] = (short)(var7 + 1);
               a[var6++] = (short)(var5 - 0);
               a[var6++] = (short)var16;
               var14 = var9;
               var15 = var10;
               var16 = (var16 = var10 & 4095) | (var8 ? 4096 : 0) | (var9 ? 8192 : 0);
               var5 = 0;
            }
         } else if (var18 == 92) {
            char var38;
            if ((var38 = var1.charAt(++var17)) == '^') {
               var13 = !var13;
            } else if (var38 == '_') {
               var14 = !var14;
            } else {
               var18 = var38 & 255;
               var18 -= 48;
               if (var18 < this.q) {
                  var15 = var18;
               }
            }
         } else if (var18 == 10) {
            a[var6++] = (short)var17;
            a[var6++] = var5;
            var5 = 0;
            var12 = 0;
            a[var6++] = (short)var16;
            var16 = (var16 = var15 & 4095) | (var13 ? 4096 : 0) | (var14 ? 8192 : 0);
         } else {
            if (var18 < 32) {
               if (var18 == 1) {
                  var17++;
                  continue;
               }

               if (var18 != 2) {
                  continue;
               }

               var18 = var1.charAt(++var17);
            } else {
               var18 = this.o(var18);
            }

            if (var18 > this.b()) {
               var18 = 0;
            }

            int var19 = this.p(var18) + this.C;
            if (var13) {
               var19++;
            }

            var12 = (short)(var12 + var19);
            if ((var5 = (short)(var5 + var19)) > var2 && (var11 || var3)) {
               if (var3) {
                  var5 = (short)(var5 - var19);
                  var7 = (short)(var17 - 1);
               }

               var11 = false;

               for (int var20 = var7; var20 >= 0 && (var1.charAt(var20) == ' ' || k && var18 == a); var20--) {
                  if (var1.charAt(var20) == ' ') {
                     var5 = (short)(var5 - this.D);
                  }
               }

               if (var3) {
                  var8 = var13;
                  var9 = var14;
                  var10 = var15;
                  var12 = 0;
               }

               a[var6++] = (short)(var7 + 1);
               a[var6++] = (short)(var5 - var12);
               a[var6++] = (short)var16;
               var14 = var9;
               var15 = var10;
               var16 = (var16 = var10 & 4095) | (var8 ? 4096 : 0) | (var9 ? 8192 : 0);
               var5 = 0;
               var17 = var7;
               var13 = var8;
            }
         }
      }

      a[var6++] = (short)var4;
      a[var6++] = var5;
      a[var6++] = (short)var16;
      a[0] = (short)(var6 / 3);
      return a;
   }

   final void a(Graphics var1, String var2, short[] var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      short var10 = var3[0];
      int var11 = this.g;
      if (var7 == -1) {
         var7 = var10;
      }

      if (var6 + var7 > var10) {
         var7 = var10 - var6;
      }

      int var12 = this.h + var11;
      if ((var8 & 32) != 0) {
         var5 -= var12 * (var7 - 1);
      } else if ((var8 & 2) != 0) {
         var5 -= var12 * (var7 - 1) >> 1;
      }

      d = this.s;
      boolean var13 = this.d;
      boolean var14 = this.c;
      if (var9 >= 0) {
         k = var6 > 0 ? var3[(var6 - 1) * 3 + 1] : 0;
         k += var9;
      }

      int var15 = 0;

      for (int var16 = var6; var16 < var10 && var15 <= var7 - 1; var15++) {
         i = var16 > 0 ? var3[(var16 - 1) * 3 + 1] : 0;
         j = var3[var16 * 3 + 1];
         if (i < var2.length() && var2.charAt(i) == '\n') {
            i++;
         }

         int var17 = var4;
         int var18 = var5 + var15 * var12;
         if ((var8 & 43) != 0) {
            if ((var8 & 8) != 0) {
               var17 -= var3[(var16 + 1) * 3 - 1];
            } else if ((var8 & 1) != 0) {
               var17 -= var3[(var16 + 1) * 3 - 1] >> 1;
            }

            if ((var8 & 32) != 0) {
               var18 -= this.g;
            } else if ((var8 & 2) != 0) {
               var18 -= this.g >> 1;
            }
         }

         short var19 = var3[(var16 + 1) * 3];
         this.d = (var19 & 4096) != 0;
         this.c = (var19 & 8192) != 0;
         this.c(var19 & 4095);
         this.a(var1, var2, var17, var18, 0, false);
         var16++;
      }

      i = -1;
      j = -1;
      k = -1;
      this.s = d;
      this.d = var13;
      this.c = var14;
   }

   final void a(String var1, char[] var2) {
      if (var1 != null || var2 != null) {
         e = 0;
         f = this.g;
         int var3 = 0;
         boolean var4 = var1 != null;
         int var5 = i >= 0 ? i : 0;
         int var6;
         if (var4) {
            var6 = j >= 0 ? j : var1.length();
         } else {
            var6 = j >= 0 ? j : var2.length;
         }

         boolean var7 = this.d;

         for (int var8 = var5; var8 < var6; var8++) {
            char var9;
            if ((var9 = var4 ? var1.charAt(var8) : var2[var8]) == 92) {
               var8++;
               if ((var4 ? var1.charAt(var8) : var2[var8]) == '^') {
                  var7 = !var7;
               }
            } else {
               int var10000;
               if (var9 > 32) {
                  if (k && var9 == a) {
                     continue;
                  }

                  var10000 = this.o(var9);
               } else {
                  if (var9 == 32) {
                     if (var9 == 32) {
                        var3 += this.D;
                     }
                     continue;
                  }

                  if (var9 == 32) {
                     var3 += this.D;
                     continue;
                  }

                  if (var9 == 10) {
                     if (var3 > e) {
                        e = var3;
                     }

                     var3 = 0;
                     f = f + this.h + this.g;
                     continue;
                  }

                  if (var9 == 1) {
                     var8++;
                     continue;
                  }

                  if (var9 != 2) {
                     continue;
                  }

                  var8++;
                  var10000 = var4 ? var1.charAt(var8) : var2[var8];
               }

               var9 = var10000;
               var3 += this.p(var9);
               if (var7) {
                  var3++;
               }
            }
         }

         if (var3 > e) {
            e = var3;
         }

         if (e > 0) {
            e = e - this.C;
         }
      }
   }

   final void a(Graphics var1, String var2, int var3, int var4, int var5, boolean var6) {
      this.a(var1, var2, null, var3, var4, var5, var6);
   }

   private void a(Graphics var1, String var2, char[] var3, int var4, int var5, int var6, boolean var7) {
      if (var2 != null || var3 != null) {
         var5 += this.E;
         boolean var8 = var2 != null;
         this.a(var2, var3);
         if ((var6 & 43) != 0) {
            if ((var6 & 8) != 0) {
               var4 -= e;
            } else if ((var6 & 1) != 0) {
               var4 -= e >> 1;
            }

            if ((var6 & 32) != 0) {
               var5 -= f;
            } else if ((var6 & 2) != 0) {
               var5 -= f >> 1;
            }
         }

         int var9 = var4;
         int var10 = var5;
         if (var7) {
            d = this.s;
         }

         int var13 = i >= 0 ? i : 0;
         int var14;
         if (var8) {
            var14 = j >= 0 ? j : var2.length();
         } else {
            var14 = j >= 0 ? j : var3.length;
         }

         if (k >= 0 && var14 > k) {
            var14 = k;
         }

         for (int var16 = var13; var16 < var14; var16++) {
            char var17;
            if ((var17 = var8 ? var2.charAt(var16) : var3[var16]) == 92) {
               var16++;
               char var18;
               if ((var18 = var8 ? var2.charAt(var16) : var3[var16]) == '_') {
                  this.c = !this.c;
               } else if (var18 == '^') {
                  this.d = !this.d;
               } else {
                  var17 = var18 & 255;
                  this.c(var17 - 48);
               }
            } else {
               int var10000;
               if (var17 > 32) {
                  if (k && var17 == a) {
                     continue;
                  }

                  var10000 = this.o(var17);
               } else {
                  if (var17 == 32) {
                     if (this.c) {
                        int var45 = this.o(95);
                        int var44 = var9 + (this.D - this.p(var45) >> 1);
                        int var23 = var10;
                        int var22 = var44;
                        int var21 = var45;
                        Graphics var20 = var1;
                        this.a(var20, var21, var22, var23, 0, 0, 0);
                     }

                     var9 += this.D;
                     continue;
                  }

                  if (var17 == 10) {
                     var9 = var4;
                     var10 += this.h + this.g;
                     continue;
                  }

                  if (var17 == 1) {
                     var16++;
                     char var48;
                     if ((var48 = var8 ? var2.charAt(var16) : var3[var16]) < this.q) {
                        this.c(var48);
                     }

                     if (var48 == 255) {
                        this.s = d;
                     }
                     continue;
                  }

                  if (var17 != 2) {
                     continue;
                  }

                  var16++;
                  var10000 = var8 ? var2.charAt(var16) : var3[var16];
               }

               var17 = var10000;
               int var29 = var10;
               int var28 = var9;
               int var27 = var17;
               Graphics var26 = var1;
               this.a(var26, var27, var28, var29, 0, 0, 0);
               if (this.c) {
                  int var12 = this.o(95);
                  int var11 = var9 + (this.p(var17) - this.p(var12) >> 1);
                  int var35 = var10;
                  int var34 = var11;
                  int var33 = var12;
                  Graphics var32 = var1;
                  this.a(var32, var33, var34, var35, 0, 0, 0);
               }

               if (this.d) {
                  var9++;
                  int var41 = var10;
                  int var40 = var9;
                  int var39 = var17;
                  Graphics var38 = var1;
                  this.a(var38, var39, var40, var41, 0, 0, 0);
               }

               var9 += this.p(var17) + this.C;
            }
         }

         if (var7) {
            this.s = d;
         }
      }
   }

   private static int a(String var0, int var1, int var2, char var3, int[] var4) {
      int var5 = 0;
      var4[0] = var1 - 1;

      for (int var6 = var1; var6 < var2; var6++) {
         if (var0.charAt(var6) == var3) {
            var4[++var5] = var6;
         }
      }

      var4[++var5] = var2;
      return var5;
   }

   final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      this.a(var1, var2, var3, var4, var5, 0, var2.length());
   }

   private void a(Graphics var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = 2;

      for (int var9 = var6; var9 < var7; var9++) {
         if (var2.charAt(var9) == '\n') {
            var8++;
         }
      }

      int[] var13 = new int[var8];
      var8 = a(var2, var6, var7, '\n', var13);
      int var10 = this.h + this.g;
      if ((var5 & 32) != 0) {
         var4 -= var10 * (var8 - 1);
      } else if ((var5 & 2) != 0) {
         var4 -= var10 * (var8 - 1) >> 1;
      }

      for (int var11 = 0; var11 < var8; var11++) {
         i = var13[var11] + 1;
         j = var13[var11 + 1];
         this.a(var1, var2, var3, var4 + var11 * var10, var5, false);
      }

      i = -1;
      j = -1;
   }

   final int a(char var1) {
      if (var1 == ' ') {
         return this.D;
      }

      int var2 = this.o(var1);
      return this.d(var2, 0);
   }

   private final int p(int var1) {
      return this.d(var1, 0);
   }

   final void c(int var1) {
      if (var1 < this.q && var1 >= 0) {
         this.s = var1;
      }
   }

   final void a(int var1, int var2) {
      this.a(var1, var2, this.e, this.f);
   }

   private void a(int var1, int var2, boolean var3, boolean var4) {
      int var5 = this.a[var1].length;
      if (var4) {
         for (int var11 = var5 - 1; var11 >= 0; var11--) {
            int var7 = ((this.a[var1][var11] >> 24 & 0xFF) * var2 >> 8 & 0xFF) << 24;
            this.a[var1][var11] = var7 | this.a[var1][var11] & 16777215;
         }
      } else if (var3) {
         var2 = (var2 & 0xFF) << 24;

         for (int var10 = var5 - 1; var10 >= 0; var10--) {
            if ((this.a[var1][var10] & 16777215) != 16711935 && this.a[var1][var10] >> 24 != 0) {
               this.a[var1][var10] = var2 | this.a[var1][var10] & 16777215;
            }
         }
      } else {
         var2 = (var2 & 0xFF) << 24;

         for (int var6 = var5 - 1; var6 >= 0; var6--) {
            this.a[var1][var6] = var2 | this.a[var1][var6] & 16777215;
         }
      }
   }

   private void d(int var1, int var2) {
      this.e = true;
      this.f = true;

      for (int var3 = 0; var3 < this.a[var1].length; var3++) {
         if ((this.a[var1][var3] & 16777215) != 16711935 && this.a[var1][var3] >> 24 != 0) {
            this.a[var1][var3] = this.a[var1][var3] & 16777215;
            this.a[var1][var3] = this.a[var1][var3] | (this.a[var2][var3] & 0xFF0000) << 8;
         }
      }
   }

   final void d(int var1) {
      this.d(var1, this.q - 1);
   }

   private boolean a(Object var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      return var1 != null;
   }

   final void b() {
      if (this.B == null) {
         this.B = new byte[this.n];
      } else {
         int var1 = this.n - 1;

         while (--var1 >= 0) {
            this.B[var1] = 0;
         }
      }
   }

   final void b(int var1, int var2) {
      G = 3;
      int var3 = this.b() - 1;
      var1 = 0 > var1 ? 0 : var1;
      var2 = var2 >= 0 && var2 < var3 ? var2 : var3;

      for (int var4 = var1; var4 <= var2; var4++) {
         int var7 = var4;
         this.a(null, var7, 0, 0, 0, 0, 0);
      }

      G = 0;
   }

   final void c() {
      this.B = null;
   }

   static final int[] a(int[] var0, int var1, int var2, int var3) {
      if ((var3 & 7) == 0) {
         return var0;
      }

      int[] var4 = a(var0, var1, var2);
      int var5 = 0;
      int var6 = 0;
      switch (var3 & 7) {
         case 1:
            var5 = var1 * var2;
            var6 = var1 * (var2 - 1);

            for (int var30 = var2; --var30 >= 0; var6 -= var1 << 1) {
               for (int var25 = var1; --var25 >= 0; var4[var5] = var0[var6++]) {
                  var5--;
               }
            }
            break;
         case 2:
            var5 = (var2 - 1) * var1;

            for (int var29 = var2; --var29 >= 0; var6 += var1) {
               System.arraycopy(var0, var6, var4, var5, var1);
               var5 -= var1;
            }
            break;
         case 3:
            var6 = var1 * var2 - 1;

            while (var6 >= 0) {
               var4[var5++] = var0[var6--];
            }
            break;
         case 4:
            var5 = var1 * var2;
            int var28 = var2;

            while (--var28 >= 0) {
               var6 = var28;

               for (int var24 = var1; --var24 >= 0; var6 += var2) {
                  var4[--var5] = var0[var6];
               }
            }
            break;
         case 5:
            var5 = var1 * var2;
            int var27 = var2;

            while (--var27 >= 0) {
               var6 = var2 - 1 - var27;

               for (int var23 = var1; --var23 >= 0; var6 += var2) {
                  var4[--var5] = var0[var6];
               }
            }
            break;
         case 6:
            int var31 = (var5 = var1 * var2) - 1;
            int var26 = var2;

            while (--var26 >= 0) {
               var6 = var31--;

               for (int var22 = var1; --var22 >= 0; var6 -= var2) {
                  var4[--var5] = var0[var6];
               }
            }
            break;
         case 7:
            int var9 = (var5 = var1 * var2) - var2;
            int var8 = var2;

            while (--var8 >= 0) {
               var6 = var9++;

               for (int var7 = var1; --var7 >= 0; var6 -= var2) {
                  var4[--var5] = var0[var6];
               }
            }
      }

      return var4;
   }

   static final int[] a(int[] var0, int var1, int var2) {
      I var3 = null;
      if ((var3 = a((int[])null)) == var0) {
         var3 = new int[var1 * var2];
      }

      return (int[])var3;
   }

   h() {
      this.j = i;
      this.F = -1;
      this.k = new int[4];
   }

   static {
      byte[] var10000 = new byte[]{73, 69, 78, 68};
      var10000 = new byte[]{8, 6, 0, 0, 0};
      d();
   }
}
