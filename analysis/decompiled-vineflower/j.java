public class j {
   protected e[] a;
   protected e a;
   protected e b;
   protected n[] a;
   protected n a;
   protected int a;
   protected boolean[] a = new boolean[1];
   protected int[] a = new int[1];
   protected boolean a = true;
   protected int[] b;

   j() {
   }

   void a() {
      this.a = null;
      this.a = null;
      this.a = null;
      this.a = null;
      this.a = -1;
   }

   final void a(int var1) {
      this.a();
      f.b(var1);
      this.a = e.a(this);
      this.b = this.a((short)f.e());
      this.a = n.a(this);
   }

   final void a(int var1, boolean var2) {
      this.a[var1] = var2;
   }

   final boolean a(int var1) {
      return this.a[var1];
   }

   final void a(int var1, int var2) {
      this.a[var1] = var2;
   }

   final int a(int var1) {
      return this.a[var1];
   }

   void b(int var1) {
      if (this.b != null && this.a < 0) {
         this.b.b();
      }

      this.a = this.a(var1);
      this.a = null;

      for (e var2 = this.a.a(); var2 != null && var2.b; var2 = this.a.a()) {
         this.a = var2;
         this.a.a();
      }

      this.a = -1;
   }

   final boolean a() {
      if (this.a == null) {
         return false;
      }

      do {
         if (this.a == null) {
            this.a = this.a.a();
            if (this.a == null) {
               return false;
            }
         } else {
            if (this.a.a) {
               return false;
            }

            e var1;
            if ((var1 = this.a.a()) == null) {
               if (this.a <= 0) {
                  return false;
               }

               this.b(this.a);
            } else {
               this.a = var1;
            }
         }

         this.a.a();
      } while (this.a.b);

      return true;
   }

   final void b() {
      this.a.c();
   }

   final e a(int var1) {
      return var1 >= 0 && var1 < this.a.length ? this.a[var1] : null;
   }

   final n a(int var1) {
      for (int var2 = 0; var2 < this.a.length; var2++) {
         if (var1 == this.a[var2].a) {
            return this.a[var2];
         }
      }

      return null;
   }

   final int[] a() {
      int[] var1 = new int[this.a.length + this.a.length];

      try {
         f.a(this.a, 0, var1, 0, this.a.length);
      } catch (Exception var3) {
      }

      for (int var2 = 0; var2 < this.a.length; var2++) {
         var1[var2 + this.a.length] = this.a[var2] ? 1 : 0;
      }

      return var1;
   }

   final void a(int[] var1) {
      try {
         f.a(var1, 0, this.a, 0, this.a.length);
      } catch (Exception var3) {
      }

      for (int var2 = 0; var2 < this.a.length; var2++) {
         this.a[var2] = var1[var2 + this.a.length] == 1;
      }
   }

   public final void a(int var1, int[] var2, boolean var3) {
      boolean var4 = this.a;
      int var5 = 0;

      while (!var4 && this.b != null && var5 < this.b.length) {
         var4 = this.b[var5++] == var1;
      }

      if (var4) {
         this.b(var1, var2, var3);
      }
   }

   void b(int var1, int[] var2, boolean var3) {
      new StringBuffer().append(">>>> Error: ExecuteFunction() - Missing Function Definition for ID: ").append(var1);
   }

   protected static void c(int var0) {
      i.a(var0);
   }
}
