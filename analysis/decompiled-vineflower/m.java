public final class m extends j {
   private int[][] a = new int[24][];
   static int b;
   static int c;
   static int d;
   private static int e;
   private static int f;

   m() {
   }

   final void a() {
      super.a();
      this.c();
   }

   final void b(int var1) {
      this.c();
      super.b(var1);
   }

   final int a() {
      return this.a[4] != null ? this.a[4][0] : -1;
   }

   final void b(int var1, int[] var2, boolean var3) {
      switch (var1) {
         case 0:
            if (d != -1 && var1 != d) {
               return;
            }

            if (d.g != 0) {
               var2[0] = var2[1];
            }

            this.a(16, var2);
            return;
         case 1:
         case 4:
         case 13:
         case 15:
         case 16:
         case 17:
         case 21:
            if (d != -1 && var1 != d) {
               return;
            }

            this.a(var1, var2);
            return;
         case 2:
            if (d != -1 && var1 != d) {
               return;
            }
         case 11:
            if (d != -1 && var1 != d) {
               return;
            }
         case 19:
            j.c(d.aa);
            return;
         case 3:
            if (d != -1 && var1 != d) {
               return;
            }

            if (d.g != 0) {
               var2[0] = var2[1];
            }

            this.a(15, var2);
            return;
         case 5:
            if (d != -1 && var1 != d) {
               return;
            }

            if (var3) {
               return;
            }
            break;
         case 6:
            if (d != -1 && var1 != d) {
               return;
            }

            d.ad = var2[0];
            return;
         case 7:
            if (d != -1 && var1 != d) {
               return;
            }

            this.a(var1, var2);
            this.a(0, this.a(0) + var2[0]);
            this.a(0, 0 > this.a(0) ? 0 : this.a(0));
            this.a(0, 100 < this.a(0) ? 100 : this.a(0));
            if (var3) {
               d.aa = d.aa + var2[0];
               if (var2[0] > 0) {
                  f.b(14);
               } else {
                  f.b(-1);
               }

               d.aa = 0 > d.aa ? 0 : d.aa;
               d.aa = d.aa < d.ac ? d.aa : d.ac;
               return;
            }
            break;
         case 8:
            if (d != -1 && var1 != d) {
               return;
            }

            if (var3) {
               try {
                  g.a(var2[0]);
                  return;
               } catch (Exception var6) {
                  return;
               }
            }
            break;
         case 9:
            if (d != -1 && var1 != d) {
               return;
            }

            d.ac = var2[0];
            return;
         case 10:
            if (d != -1 && var1 != d) {
               return;
            }

            d.aa = var2[0];
            d.ab = var2[0];
            return;
         case 12:
            j.c(d.ad);
            return;
         case 14:
         default:
            new StringBuffer().append(">>>> Error: ExecuteFunction() - Missing Function Definition for ID: ").append(var1);
            break;
         case 18:
            j.c(f.N[var2[0]]);
            return;
         case 20:
            if (d != -1 && var1 != d) {
               return;
            }

            f.aU = var2[0];
            return;
         case 22:
            j.c(d.g);
            return;
         case 23:
            if (d != -1 && var1 != d) {
               return;
            }

            if (var3) {
               try {
                  g.a(var2[0]);
                  return;
               } catch (Exception var5) {
                  return;
               }
            }
      }
   }

   private void b(int var1, int var2) {
      if (this.a[var1] == null || this.a[var1].length != 1) {
         this.a[var1] = new int[1];
      }

      this.a[var1][0] = var2;
   }

   private void a(int var1, int[] var2) {
      if (this.a[var1] == null || this.a[var1].length != var2.length) {
         this.a[var1] = new int[var2.length];
      }

      try {
         f.a(var2, 0, this.a[var1], 0, var2.length);
      } catch (Exception var4) {
      }
   }

   final int b(int var1) {
      return this.a(var1, 0);
   }

   final int a(int var1, int var2) {
      return this.a[var1] != null && this.a[var1].length > var2 ? this.a[var1][var2] : 0;
   }

   private int[] b(int var1) {
      if (this.a[var1] == null) {
         return null;
      }

      int[] var2 = new int[this.a[var1].length];

      try {
         f.a(this.a[var1], 0, var2, 0, var2.length);
      } catch (Exception var4) {
      }

      return var2;
   }

   private void c() {
      d = -1;

      for (int var1 = 0; var1 < this.a.length; var1++) {
         if (this.a[var1] != null) {
            for (int var2 = 0; var2 < this.a[var1].length; var2++) {
               this.a[var1][var2] = 0;
            }
         }
      }
   }

   final int[] a(int var1) {
      if (super.a != null && super.a.a) {
         int[] var2 = new int[super.a.a];
         int var3 = 0;

         for (int var4 = 0; var4 < super.a.a; var4++) {
            this.b(var1, 0);
            super.a.a(var4).c();
            if (this.b(var1) != null) {
               var2[var3++] = this.b(var1)[0];
            } else {
               var2[var3++] = 0;
            }
         }

         super.a.c();
         return var2;
      } else {
         return null;
      }
   }

   final int b() {
      return super.a != null && super.a.a ? super.a.a : 0;
   }

   final void d(int var1) {
      if (super.a != null && var1 >= 0 && var1 < super.a.a && super.a.a) {
         super.a.a(var1);
      }
   }

   final boolean b(int var1) {
      if (super.a != null && super.a.a && var1 >= 0 && var1 < super.a.a) {
         super.a = super.a.a(var1);
         super.a.a();
         return true;
      } else {
         return false;
      }
   }

   public final void a(int var1, int var2, e var3, boolean var4) {
      f++;
      if (var3 != null) {
         e++;
         d = var2;
         var3.a(var4);
         int var5 = var3.a;
         int[] var6 = this.a();

         for (int var7 = 0; var7 < var5; var7++) {
            this.a(var1, var2, var3.a(var7), var4);
            if (var6 != null) {
               this.a(var6);
               var3.b(var4);
            }
         }

         d = -1;
         c = this.a(var1) < c ? this.a(var1) : c;
         b = this.a(var1) > b ? this.a(var1) : b;
         e--;
      }
   }
}
