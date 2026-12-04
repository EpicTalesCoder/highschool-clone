final class e {
   boolean a = false;
   boolean b = false;
   i[] a;
   private int[] a;
   private i[][] a;
   private boolean[] a;
   int a;
   private j a;

   static e[] a(j var0) {
      short var1;
      if ((var1 = (short)f.e()) <= 0) {
         return null;
      }

      e[] var2 = new e[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = new e(var0);
      }

      for (int var5 = 0; var5 < var1; var5++) {
         short var4 = (short)f.e();
         var2[var5].b(var4);
      }

      return var2;
   }

   private e(j var1) {
      this.a = var1;
   }

   private void d() {
      this.a = f.d() != 0;
      this.b = f.d() != 0;
   }

   private void b(int var1) {
      this.d();
      this.a = i.a(this.a);
      this.e();
   }

   private void e() {
      int var1;
      if ((var1 = f.d()) > 0) {
         this.a = 0;
         this.a = new int[var1];
         this.a = new i[var1][];
         this.a = new boolean[var1];

         for (int var2 = 0; var2 < var1; var2++) {
            this.a[var2] = (short)f.e();
            this.a[var2] = i.a(this.a);
         }
      }
   }

   final void a() {
      this.f();
      this.b();
   }

   final void a(boolean var1) {
      this.b(var1);
      if (var1) {
         this.b();
      } else {
         this.c();
      }
   }

   final void b() {
      i.b(this.a);
   }

   final void c() {
      i.a(this.a);
   }

   final void a(int var1) {
      this.a(var1).c();
   }

   final e a() {
      return this.a(0);
   }

   final e a(int var1) {
      if (this.a == null) {
         return null;
      }

      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      do {
         if (!this.a[var4]) {
            var2++;
         }

         var3 = var4++;
      } while (var4 < this.a.length && var3 - var2 < var1);

      return this.a[var3] >= 0 && this.a[var3] ? this.a.a(this.a[var3]) : null;
   }

   private void f() {
      this.a = 0;
      if (this.a != null) {
         for (int var1 = 0; var1 < this.a.length; var1++) {
            this.a[var1] = this.a[var1] != null ? i.b(this.a[var1]) : true;
            if (this.a[var1]) {
               this.a++;
            }
         }
      }
   }

   final void b(boolean var1) {
      this.a = 0;
      if (this.a != null) {
         for (int var2 = 0; var2 < this.a.length; var2++) {
            if (var1) {
               this.a[var2] = this.a[var2] != null ? i.b(this.a[var2]) : true;
            } else {
               this.a[var2] = this.a[var2] != null ? i.a(this.a[var2]) : true;
            }

            if (this.a[var2]) {
               this.a++;
            }
         }
      }
   }
}
