import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class g implements Runnable {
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
   private static boolean b = false;
   private static Thread a;
   private static boolean c = false;
   private static int m = 4;
   private static int n = -1;
   private static int o = -1;
   private static int p = 0;
   static int[] a;
   static int[][] a;
   private static byte[][][] a;
   static Image[][] a;
   static Graphics[][] a;
   private static int[][][] a;
   private static int q;
   private static h[] a;
   private static final int r = 3;

   g() {
      this.a();
   }

   g(h var1, int var2, int var3) {
      this.a();
      this.a = var2;
      this.b = var3;
      this.a(var1);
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

   final void a(h var1) {
      this.a = var1;
      this.a(h, -1);
   }

   final void a(int var1, int var2, boolean var3) {
      if (var3) {
         this.a(h, 1);
      }

      this.a(var1, var2);
   }

   final void a(int var1, int var2) {
      if (this.a || var1 != this.d) {
         this.d = var1;
         this.a(0);
         this.j = var2 - 1;
         this.a = false;
      }
   }

   final int a(int var1) {
      if (this.d < 0) {
         return -1;
      }

      int var2 = this.b();

      while (var1 > var2) {
         var1 -= var2;
      }

      this.e = var1;
      this.f = 0;
      return var1;
   }

   final int a() {
      return this.a != null && this.d != h ? this.a.c(this.d, this.e) : -1;
   }

   final void a(int var1) {
      switch (var1) {
         case 0:
            this.c = 0;
            return;
         case 1:
            this.c = 2;
            return;
         case 2:
            this.c = 1;
            return;
         case 3:
            this.c = 3;
            return;
         case 4:
            this.c = 5;
         default:
            return;
         case 5:
            this.c = 4;
            return;
         case 6:
            this.c = 7;
            return;
         case 7:
            this.c = 6;
      }
   }

   final int b() {
      return this.d >= 0 ? this.a.a(this.d) : -1;
   }

   private int c() {
      return this.d >= 0 ? this.a.a(this.d, this.e) * k : 0;
   }

   final boolean a() {
      if (this.d < 0) {
         return true;
      } else {
         return this.j < 0 ? false : this.a;
      }
   }

   final void b() {
      if (this.d >= 0) {
         if (this.g != -1) {
            int var1 = this.a.s;
            this.a.c(this.g);
            this.a.a(f.b, this.d, this.e, this.a, this.b, this.c, 0, 0);
            this.a.c(var1);
         } else {
            this.a.a(f.b, this.d, this.e, this.a, this.b, this.c, 0, 0);
         }
      }
   }

   final void b(int var1) {
      if (!this.a && this.d >= 0) {
         for (int var2 = this.c(); this.f >= var2; var2 = this.c()) {
            this.f -= var2;
            if (this.e < this.a.a(this.d) - 1) {
               this.e++;
            } else {
               if (this.j == 0) {
                  this.a = true;
                  break;
               }

               if (this.j > 0) {
                  this.j--;
               }

               this.e = 0;
            }
         }

         this.f += var1;
      }
   }

   private static void e(int var0) {
   }

   static void c(int var0) throws Exception {
   }

   private static void d() {
   }

   public final void run() {
      while (a != null) {
         d();

         try {
            Thread.sleep(66);
         } catch (Exception var2) {
         }
      }
   }

   protected static boolean a(int var0) throws Exception {
      return false;
   }

   private static void e() {
      for (int var0 = 0; var0 < l; var0++) {
         e(var0);
      }

      if (f.aO) {
         d();
      }
   }

   static void c() {
      try {
         e();
         if (f.aO) {
            d();
         }
      } catch (Exception var1) {
      }
   }

   static void a(int var0, int var1, int var2, int var3) {
      a = new int[8];
      a = new int[m][15];
      a = new byte[m][2][];
      a = new Image[m][1];
      a = new Graphics[m][1];
      a = new h[m];
      a = new int[m][6][4];
      a[0] = var0;
      a[1] = var1;
      a[2] = var2;
      a[4] = 0;
      a[5] = var3;
      a[7] = 0;
      c = true;
   }

   private static final boolean a(int var0, int var1) {
      return (a[var0][14] & var1) != 0;
   }

   private static final void b(int var0, int var1, boolean var2) {
      if (var2) {
         a[var0][14] = a[var0][14] | var1;
      } else {
         a[var0][14] = a[var0][14] & ~var1;
      }
   }

   static void a(int var0, byte[] var1, byte[] var2, byte[] var3, h var4, boolean var5, int var6, int var7, int var8) {
      if (var5) {
         a(var0, var1, var2, var3, var4, var0, var6, var7, var8);
      } else {
         a(var0, var1, var2, var3, var4, -1, var6, var7, var8);
      }
   }

   private static void a(int var0, byte[] var1, byte[] var2, byte[] var3, h var4, int var5, int var6, int var7, int var8) {
      if (c) {
         a(var0, false);
         a[var0][0] = var2;
         a[var0][1] = var3;
         a[var0][2] = f.a(var1, 0);
         a[var0][3] = f.a(var1, 2);
         a[var0][4] = a[var0][2] * a[2];
         a[var0][5] = a[var0][3] * a[5];
         a[var0] = var4;
         if (var5 > -1) {
            try {
               int var9 = a[0] % a[2];
               int var10 = 1 + (var9 != 0 ? 1 : 0);
               a[var0][6] = a[0] - var9 + var10 * a[2];
               int var11 = a[1] % a[5];
               int var12 = 1 + (var11 != 0 ? 1 : 0);
               a[var0][7] = a[1] - var11 + var12 * a[5];
               if (var5 == var0) {
                  if (a[var0][0] == null || a[var0][0].getWidth() != a[var0][6] || a[var0][0].getHeight() != a[var0][7]) {
                     a[var0][0] = Image.createImage(a[var0][6], a[var0][7]);
                     a[var0][0] = a[var0][0].getGraphics();
                     b(var0, 64, true);
                  }
               } else {
                  a[var0][0] = a[var5][0];
                  a[var0][0] = a[var5][0];
               }

               b(var0, 4, true);
            } catch (Exception var13) {
            }
         }

         a[var0][8] = -1;
         a[var0][9] = -1;
         a[var0][10] = -1;
         a[var0][11] = -1;
         a[var0][0] = 1;
         a[var0][1] = 1;
         a[var0][12] = 0;
         a[var0][13] = 0;
         b(var0, 1, var7 == 1);
         b(var0, 16, var7 == 0);
         b(var0, 2, var8 == 1);
         b(var0, 32, var8 == 0);
         b(var0, 8, var6 == 32);
      }
   }

   static void d(int var0) {
      a(var0, true);
   }

   private static void a(int var0, boolean var1) {
      if (c) {
         a[var0] = new int[15];
         if (var1) {
            a[var0] = new Image[1];
            a[var0] = new Graphics[1];
         }

         a[var0] = new byte[2][];
         a[var0] = null;
      }
   }

   static void a(Graphics var0, int var1, int var2, int var3) {
      if (c) {
         int var4 = a[0];
         int var5 = a[1];
         if (var3 == -1) {
            for (int var26 = 0; var26 < m; var26++) {
               a(var0, var1, var2, var26);
            }
         } else {
            int[] var6;
            if ((var6 = a[var3])[0] == 1 && var6[1] == 1) {
               int var7 = var6[12];
               int var8 = var6[13];
               if (a(var3, 4)) {
                  int var27 = 0;
                  int var28 = 0;
                  int var29 = 0;
                  int var30 = 0;
                  if (f.a(var0)) {
                     var27 = f.a(var0);
                     var28 = f.b(var0);
                     var29 = f.c(var0);
                     var30 = f.d(var0);
                  }

                  int var17 = var7;
                  int var18 = var8;
                  if (var17 < 0) {
                     var17 -= a[2];
                  }

                  if (var18 < 0) {
                     var18 -= a[5];
                  }

                  int var31 = var17 / a[2];
                  int var32 = var18 / a[5];
                  int var33 = var31 + var6[6] / a[2] - 1;
                  int var34 = var32 + var6[7] / a[5] - 1;
                  int var19 = 0;
                  int var20 = 0;
                  if (var6[9] != var32 || var6[11] != var34) {
                     if (var6[9] >= var32 && var6[11] >= var34) {
                        if (var6[9] > var34) {
                           var19 = var32;
                           var20 = var34;
                        } else {
                           var19 = var32;
                           var20 = var6[9] - 1;
                        }
                     } else if (var6[11] < var32) {
                        var19 = var32;
                        var20 = var34;
                     } else {
                        var19 = var6[11] + 1;
                        var20 = var34;
                     }
                  }

                  if (a(var3, 64)) {
                     q = 0;
                  }

                  if (var6[8] != var31 || var6[10] != var33) {
                     if (var6[8] >= var31 && var6[10] >= var33) {
                        if (var6[8] > var33) {
                           var17 = var31;
                           var18 = var33;
                        } else {
                           var17 = var31;
                           var18 = var6[8] - 1;
                        }
                     } else if (var6[10] < var31) {
                        var17 = var31;
                        var18 = var33;
                     } else {
                        var17 = var6[10] + 1;
                        var18 = var33;
                     }

                     int var21 = var34 - var32;
                     int var22 = var32;
                     if (var6[9] != var32 || var6[11] != var34) {
                        if (var6[9] >= var32 && var6[11] >= var34) {
                           var21 -= var20 - var19 + 1;
                           var22 += var20 - var19 + 1;
                        } else {
                           var21 -= var20 - var19 + 1;
                        }
                     }

                     if (var21 >= 0) {
                        a(a[var3][0], var3, var17, var22, var18 - var17, var21, 0, 0);
                     }

                     var6[8] = var31;
                     var6[10] = var33;
                  }

                  if (var6[9] != var32 || var6[11] != var34) {
                     a(a[var3][0], var3, var31, var19, var33 - var31, var20 - var19, 0, 0);
                     var6[9] = var32;
                     var6[11] = var34;
                  }

                  if (var0 != null) {
                     boolean var37 = false;
                     if (!a(var3, 17)) {
                        if (var7 < 0) {
                           var1 -= var7;
                           var7 = 0;
                           var37 = true;
                        } else if (var7 > var6[4] - var4) {
                           var1 -= var7 - (var6[4] - var4);
                           var7 = var6[4] - var4;
                           var37 = true;
                        }
                     } else {
                        while (var7 < 0) {
                           var7 += var6[6];
                        }
                     }

                     if (!a(var3, 34)) {
                        if (var8 < 0) {
                           var2 -= var8;
                           var8 = 0;
                           var37 = true;
                        } else if (var8 > var6[5] - var5) {
                           var2 -= var8 - (var6[5] - var5);
                           var8 = var6[5] - var5;
                           var37 = true;
                        }
                     } else {
                        while (var8 < 0) {
                           var8 += var6[7];
                        }
                     }

                     int var38 = var7 % var6[6];
                     int var23 = var8 % var6[7];
                     int var24 = (var7 + var4) % var6[6];
                     int var25 = (var8 + var5) % var6[7];
                     f.b(var0, var27, var28, var29, var30);
                     if (var24 > var38) {
                        if (var25 > var23) {
                           a(var0, var3, var38, var23, var4, var5, 0 + var1, 0 + var2, var37);
                        } else {
                           a(var0, var3, var38, var23, var4, var5 - var25, 0 + var1, 0 + var2, var37);
                           f.b(var0, var27, var28, var29, var30);
                           a(var0, var3, var38, 0, var4, var25, 0 + var1, var5 - var25 + var2, var37);
                        }
                     } else if (var25 > var23) {
                        a(var0, var3, var38, var23, var4 - var24, var5, 0 + var1, 0 + var2, var37);
                        f.b(var0, var27, var28, var29, var30);
                        a(var0, var3, 0, var23, var24, var5, var4 - var24 + var1, 0 + var2, var37);
                     } else {
                        a(var0, var3, var38, var23, var4 - var24, var5 - var25, 0 + var1, 0 + var2, var37);
                        f.b(var0, var27, var28, var29, var30);
                        a(var0, var3, var38, 0, var4 - var24, var25, 0 + var1, var5 - var25 + var2, var37);
                        f.b(var0, var27, var28, var29, var30);
                        a(var0, var3, 0, var23, var24, var5 - var25, var4 - var24 + var1, 0 + var2, var37);
                        f.b(var0, var27, var28, var29, var30);
                        a(var0, var3, 0, 0, var24, var25, var4 - var24 + var1, var5 - var25 + var2, var37);
                     }

                     f.b(var0, var27, var28, var29, var30);
                  }
               } else {
                  if (var0 != null) {
                     int var15 = var7;
                     int var16 = var8;
                     if (var15 < 0) {
                        var15 -= a[2];
                     }

                     if (var16 < 0) {
                        var16 -= a[5];
                     }

                     int var9 = var15 / a[2];
                     int var10 = var16 / a[5];
                     int var11;
                     if ((var11 = var4 / a[2]) * a[2] < var4) {
                        var11++;
                     }

                     int var12;
                     if ((var12 = var5 / a[5]) * a[5] < var5) {
                        var12++;
                     }

                     int var13 = var9 * a[2] - var7;
                     int var14 = var10 * a[5] - var8;
                     a(var0, var3, var9, var10, var11, var12, var13 + var1, var14 + var2);
                  }
               }
            }
         }
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (var8) {
         if (var6 <= f.cw && var7 <= f.cx && var6 + var4 >= 0 && var7 + var5 >= 0) {
            f.a(var0, var6, var7, var4, var5);
            f.a(var0, 0, 0, f.cw, f.cx);
            var0.drawImage(a[var1][0], var6 - var2, var7 - var3, 0);
         }
      } else {
         f.a(var0, var6, var7, var4, var5);
         var0.drawImage(a[var1][0], var6 - var2, var7 - var3, 0);
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      boolean var8 = a(var1, 4);
      boolean var13 = a(var1, 1);
      boolean var14 = a(var1, 2);
      int var15 = a[var1][2];
      int var16 = a[var1][3];
      byte[] var17 = a[var1][0];
      byte[] var18 = a[var1][1];
      int var19 = a[2];
      int var20 = a[5];
      int var21;
      int var22;
      if (var8) {
         var21 = var2 * a[2] % a[var1][6] + var6;
         var22 = var3 * a[5] % a[var1][7] + var7;
         if (var21 < 0) {
            var21 += a[var1][6];
         }

         if (var22 < 0) {
            var22 += a[var1][7];
         }
      } else {
         var21 = var6;
         var22 = var7;
      }

      if (!var13) {
         if (!a(var1, 16)) {
            if (var2 < 0) {
               var21 -= var2 * var19;
               var4 += var2;
               var2 = 0;
               if (var8 && var21 >= a[var1][6]) {
                  var21 = 0;
               }
            }

            if (var2 + var4 >= var15) {
               var4 = var15 - var2 - 1;
            }

            if (var4 < 0) {
               return;
            }
         }
      } else {
         while (var2 < 0) {
            var2 += var15;
         }

         while (var2 >= var15) {
            var2 -= var15;
         }
      }

      if (!var14) {
         if (!a(var1, 32)) {
            if (var3 < 0) {
               var22 -= var3 * var20;
               var5 += var3;
               var3 = 0;
               if (var8 && var22 >= a[var1][7]) {
                  var22 = 0;
               }
            }

            if (var3 + var5 >= var16) {
               var5 = var16 - var3 - 1;
            }

            if (var5 < 0) {
               return;
            }
         }
      } else {
         while (var3 < 0) {
            var3 += var16;
         }

         while (var3 >= var16) {
            var3 -= var16;
         }
      }

      int var23 = var21;
      int var24 = var22;

      while (var5-- >= 0) {
         var23 = var21;
         int var25 = var4;
         int var26 = var2;

         while (var25-- >= 0) {
            int var27;
            int var28;
            if ((var27 = var26 + var3 * var15) < var17.length && (var28 = var17[var27] & 255) != 255) {
               int var29;
               if (var18 == null) {
                  var29 = 0;
               } else {
                  var29 = var18[var27] & 255;
               }

               if (a[var1].b() == 0) {
                  a[var1].a(var0, var28, var23, var24, var29);
               } else {
                  int var35 = var23;
                  int var36 = var24;
                  if ((var29 & 1) != 0) {
                     var35 += var19;
                  }

                  if ((var29 & 2) != 0) {
                     var36 += var20;
                  }

                  h var50 = a[var1];
                  int var46 = var29;
                  int var45 = var36;
                  int var44 = var35;
                  int var43 = var28;
                  Graphics var42 = var0;
                  var50.a(var42, var43, var44, var45, var46, 0, 0);
               }
            }

            var23 += var19;
            if (++var26 >= var15) {
               if (!var13) {
                  break;
               }

               var26 = 0;
            }

            if (var8 && var23 >= a[var1][6]) {
               var23 = 0;
            }
         }

         var24 += var20;
         if (++var3 >= var16) {
            if (!var14) {
               break;
            }

            var3 = 0;
         }

         if (var8 && var24 >= a[var1][7]) {
            var24 = 0;
         }
      }

      if (a(var1, 64)) {
         int var47;
         int var48;
         if (var23 > var21) {
            var47 = var23;
            var48 = 0;
         } else {
            var47 = a[var1][6];
            var48 = var23;
         }

         int var37;
         int var38;
         if (var24 > var22) {
            var37 = var24;
            var38 = 0;
         } else {
            var37 = a[var1][7];
            var38 = var24;
         }

         for (int var39 = 0; var39 < 4; var39++) {
            if ((var39 != 1 && var39 != 3 || var48 != 0) && (var39 != 2 && var39 != 3 || var38 != 0)) {
               int[] var40;
               (var40 = a[var1][q])[0] = var39 != 0 && var39 != 2 ? 0 : var21;
               var40[1] = var39 != 0 && var39 != 1 ? 0 : var22;
               var40[2] = var39 != 0 && var39 != 2 ? var48 : var47 - var21;
               var40[3] = var39 != 0 && var39 != 1 ? var38 : var37 - var22;
               q++;
            }
         }
      }
   }

   private static final int a(int var0, int var1) {
      return a(var0, 8) ? a[var0][5] - a[1] - var1 : var1;
   }

   static final void a(int var0, int var1, int var2) {
      a[var0][12] = var1;
      a[var0][13] = a(var0, var2);
      if (a(var0, 16)) {
         if (a[var0][12] < 0) {
            a[var0][12] = 0;
         } else if (a[var0][12] + a[0] > a[var0][4]) {
            a[var0][12] = a[var0][4] - a[0];
         }
      }

      if (a(var0, 32)) {
         if (a[var0][13] < 0) {
            a[var0][13] = 0;
            return;
         }

         if (a[var0][13] + a[1] > a[var0][5]) {
            a[var0][13] = a[var0][5] - a[1];
         }
      }
   }

   static final int b(int var0) {
      return a(var0, 8) ? a[var0][5] - a[1] - a[var0][13] : a[var0][13];
   }

   static final int a(int var0, int var1, int var2) {
      var2 = a(var0, var2);
      return a[var0][0][var2 * a[var0][2] + var1] & 0xFF;
   }

   static final int b(int var0, int var1, int var2) {
      var2 = a(var0, var2);
      return a[var0][1] == null ? 0 : a[var0][1][var2 * a[var0][2] + var1] & 0xFF;
   }

   static void a(int var0, h var1, int var2, int var3, int var4, int var5) {
      if (q != 0) {
         int[] var6 = a[var0];
         int var7 = var1.e(var2);
         int var8 = var1.f(var2);
         int var9 = var1.c(var2);
         int var10 = var1.d(var2);
         var4 = a(var0, var4);
         int var11 = var6[12];
         int var12 = var6[13];
         int var13 = var11 % a[2];
         int var14 = var12 % a[5];
         if (var11 < 0) {
            var13 += a[2];
         }

         if (var12 < 0) {
            var14 += a[5];
         }

         var11 -= var13;
         var12 -= var14;
         var3 -= var11;
         var4 -= var12;
         if (a(var0, 17) && var11 < 0) {
            var11 = var6[6] + var11 % var6[6];
         }

         if (a(var0, 34) && var12 < 0) {
            var12 = var6[7] + var12 % var6[7];
         }

         int var15 = var11 % var6[6];
         int var16 = var12 % var6[7];
         int var17 = var6[6] - var15;
         int var18 = var6[7] - var16;
         Graphics var19;
         int var20 = f.a(var19 = a[var0][0]);
         int var21 = f.b(var19);
         int var22 = f.c(var19);
         int var23 = f.d(var19);
         int var24 = 0;
         var24 = q;

         while (--var24 >= 0) {
            int[] var25;
            int var26 = (var25 = a[var0][var24])[0] - var15;
            if (var25[0] < var15) {
               var26 += var6[6];
            }

            int var27 = var26 + var25[2];
            if (var3 + var7 < var27 && var3 + var7 + var9 >= var26) {
               int var28 = var25[1] - var16;
               if (var25[1] < var16) {
                  var28 += var6[7];
               }

               int var29 = var28 + var25[3];
               if (var4 + var8 < var29 && var4 + var8 + var10 >= var28) {
                  if (var3 + var7 < var17) {
                     if (var4 + var8 < var18) {
                        f.b(var19, var20, var21, var22, var23);
                        f.a(var19, var15, var16, var17, var18);
                        f.a(var19, var25[0], var25[1], var25[2], var25[3]);
                        int var10003 = var15 + var3;
                        int var34 = var16 + var4;
                        int var33 = var10003;
                        int var32 = var2;
                        Graphics var31 = var19;
                        var1.a(var31, var32, var33, var34, 0, 0, 0);
                     }

                     if (var4 + var8 + var10 >= var18 && var16 != 0) {
                        f.b(var19, var20, var21, var22, var23);
                        f.a(var19, var15, 0, var17, var16);
                        f.a(var19, var25[0], var25[1], var25[2], var25[3]);
                        int var60 = var15 + var3;
                        int var40 = var4 - var18;
                        int var39 = var60;
                        int var38 = var2;
                        Graphics var37 = var19;
                        var1.a(var37, var38, var39, var40, 0, 0, 0);
                     }
                  }

                  if (var3 + var7 + var9 >= var17 && var15 != 0) {
                     if (var4 + var8 < var18) {
                        f.b(var19, var20, var21, var22, var23);
                        f.a(var19, 0, var16, var15, var18);
                        f.a(var19, var25[0], var25[1], var25[2], var25[3]);
                        int var61 = var3 - var17;
                        int var46 = var16 + var4;
                        int var45 = var61;
                        int var44 = var2;
                        Graphics var43 = var19;
                        var1.a(var43, var44, var45, var46, 0, 0, 0);
                     }

                     if (var4 + var8 + var10 >= var18 && var16 != 0) {
                        f.b(var19, var20, var21, var22, var23);
                        f.a(var19, 0, 0, var15, var16);
                        f.a(var19, var25[0], var25[1], var25[2], var25[3]);
                        int var62 = var3 - var17;
                        int var52 = var4 - var18;
                        int var51 = var62;
                        int var50 = var2;
                        Graphics var49 = var19;
                        var1.a(var49, var50, var51, var52, 0, 0, 0);
                     }
                  }
               }
            }
         }

         f.b(var19, var20, var21, var22, var23);
      }
   }
}
