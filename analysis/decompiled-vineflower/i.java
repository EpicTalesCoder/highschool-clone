final class i {
   private int[] a;
   private int[] b;
   private int a = 0;
   private boolean a;
   private static final int b = h(1);
   private static final int c = h(0);
   private static int d;
   private j a;

   static i[] a(j var0) {
      int var1;
      if ((var1 = f.d()) <= 0) {
         return null;
      }

      i[] var2 = new i[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = new i();
         var2[var3].a(var0);
      }

      return var2;
   }

   static boolean a(i[] var0) {
      if (var0 == null) {
         return true;
      }

      boolean var1 = true;

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1 = var0[var2].b() && var1;
      }

      return var1;
   }

   static boolean b(i[] var0) {
      if (var0 == null) {
         return true;
      }

      boolean var1 = true;

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1 = var0[var2].a() && var1;
      }

      return var1;
   }

   private void a(j var1) {
      this.a = var1;
      short var2 = (short)f.e();
      this.a = null;
      if (var2 > 0) {
         this.a = new int[var2];
         this.b = new int[this.a.length];
         if (this.a != null) {
            for (int var3 = 0; var3 < this.a.length; var3++) {
               this.a[var3] = f.f();
            }
         }
      }
   }

   private boolean a() {
      this.a = true;
      return this.c();
   }

   private boolean b() {
      this.a = false;
      return this.c();
   }

   private boolean c() {
      if (this.a == null) {
         return true;
      }

      int var1 = 0;

      for (this.a = 0; var1 < this.a.length; var1++) {
         int var2;
         if (a(var2 = this.a[var1])) {
            if (b(var2)) {
               this.b(this.e(var2));
            } else {
               int var3;
               if ((var3 = f(var2)) == 5 || var3 == 30 || var3 == 23 || var3 == 25) {
                  this.b(this.c(var3));
               } else if (var3 == 16) {
                  this.b(this.d(var3));
               } else {
                  this.b(this.b(var3));
               }
            }
         } else {
            this.b(var2);
         }
      }

      if (this.a != 1) {
         return true;
      } else if (this.b[0] != b && this.b[0] != c) {
         this.a();
         return true;
      } else {
         return this.a() == b;
      }
   }

   private void b(int var1) {
      this.b[this.a++] = var1;
   }

   private int a() {
      return this.b[--this.a];
   }

   private int a(int var1) {
      if (c(var1)) {
         return f(var1);
      } else if (e(var1)) {
         return this.a.a(f(var1)) ? 1 : 0;
      } else {
         return f(var1) ? this.a.a(f(var1)) : 0;
      }
   }

   private int a(int var1, int var2) {
      int var3 = f(var1);
      if (e(var1)) {
         if (this.a) {
            this.a.a(var3, var2 != 0);
         }

         return var2 != 0 ? b : c;
      } else if (f(var1)) {
         if (this.a) {
            this.a.a(var3, var2);
         }

         return g(var2);
      } else {
         return 0;
      }
   }

   private int b(int var1) {
      int var2 = this.a();
      int var3 = this.a();
      if (e(var2) && e(var3)) {
         boolean var6 = this.a(var2) != 0;
         boolean var7 = this.a(var3) != 0;
         if (var1 == 22) {
            if (var6 && var7) {
               return b;
            }

            return c;
         }

         if (var1 == 1) {
            if (!var6 && !var7) {
               return c;
            }

            return b;
         }

         if (var1 == 19) {
            if (var6 == var7) {
               return b;
            }

            return c;
         }

         if (var1 == 4) {
            if (var6 != var7) {
               return b;
            }

            return c;
         }

         if (var1 == 14 && d(var3)) {
            return this.a(var3, var6 ? 1 : 0);
         }
      } else if (f(var2) && f(var3)) {
         int var4 = this.a(var2);
         int var5 = this.a(var3);
         if (var1 == 19) {
            if (var5 == var4) {
               return b;
            }

            return c;
         }

         if (var1 == 4) {
            if (var5 != var4) {
               return b;
            }

            return c;
         }

         if (var1 == 17) {
            if (var5 > var4) {
               return b;
            }

            return c;
         }

         if (var1 == 0) {
            if (var5 >= var4) {
               return b;
            }

            return c;
         }

         if (var1 == 15) {
            if (var5 < var4) {
               return b;
            }

            return c;
         }

         if (var1 == 2) {
            if (var5 <= var4) {
               return b;
            }

            return c;
         }

         if (var1 == 9) {
            return g(var5 + var4);
         }

         if (var1 == 11) {
            return g(var5 - var4);
         }

         if (var1 == 10) {
            return g(var5 * var4);
         }

         if (var1 == 12) {
            return g(var5 / var4);
         }

         if (var1 == 6) {
            return g(var5 % var4);
         }

         if (var1 == 8) {
            return g(var5 & var4);
         }

         if (var1 == 28) {
            return g(var5 | var4);
         }

         if (var1 == 24) {
            return g(var5 ^ var4);
         }

         if (var1 == 14 && d(var3)) {
            return this.a(var3, var4);
         }

         if (var1 == 29 && d(var3)) {
            return this.a(var3, var5 + var4);
         }

         if (var1 == 27 && d(var3)) {
            return this.a(var3, var5 - var4);
         }

         if (var1 == 21 && d(var3)) {
            return this.a(var3, var5 & var4);
         }

         if (var1 == 20 && d(var3)) {
            return this.a(var3, var5 | var4);
         }

         if (var1 == 7 && d(var3)) {
            return this.a(var3, var5 ^ var4);
         }

         if (var1 == 18 && d(var3)) {
            return this.a(var3, var5 * var4);
         }

         if (var1 == 26 && d(var3)) {
            return this.a(var3, var5 / var4);
         }

         if (var1 == 3 && d(var3)) {
            return this.a(var3, var5 % var4);
         }
      }

      return b;
   }

   private int c(int var1) {
      int var2;
      if (e(var2 = this.a())) {
         if (var1 == 5) {
            if (this.a(var2) == 0) {
               return b;
            }

            return c;
         }
      } else if (f(var2)) {
         if (var1 == 30) {
            return g(~this.a(var2));
         }

         if (var1 == 25) {
            return g(-this.a(var2));
         }

         if (var1 == 23) {
            return var2;
         }
      }

      return b;
   }

   private int d(int var1) {
      int var2 = this.a();
      int var3 = this.a();
      int var4;
      if (e(var4 = this.a()) && var1 == 16) {
         return this.a(var4) != f(c) ? var3 : var2;
      } else {
         return b;
      }
   }

   private int e(int var1) {
      int var2 = f(var1);
      int var3 = (var1 & 0xFF0000) >> 16;
      d = b;
      this.a.a(var2, this.a(var3), this.a);
      return d;
   }

   private int[] a(int var1) {
      int[] var2 = new int[var1];
      int var3 = var1 - 1;

      for (int var4 = 0; var4 < var1; var4++) {
         var2[var3--] = this.a(this.a());
      }

      return var2;
   }

   private static boolean a(int var0) {
      return (var0 & 1073741824) != 0;
   }

   private static boolean b(int var0) {
      return (var0 & 1610612736) == 1610612736;
   }

   private static boolean c(int var0) {
      return !d(var0);
   }

   private static boolean d(int var0) {
      return (var0 & 536870912) != 0;
   }

   private static boolean e(int var0) {
      return !f(var0);
   }

   private static boolean f(int var0) {
      return (var0 & 268435456) != 0;
   }

   private static int f(int var0) {
      if (a(var0)) {
         return var0 & 65535;
      } else {
         return (var0 & -2147483648) != 0 ? var0 | 1879048192 : var0 & -1879048193;
      }
   }

   private static int g(int var0) {
      return var0 & -1879048193 | 268435456;
   }

   private static int h(int var0) {
      return var0 & -1879048193;
   }

   public static void a(int var0) {
      d = g(var0);
   }
}
