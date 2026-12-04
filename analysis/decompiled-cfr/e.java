/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class e {
    boolean a;
    boolean b = false;
    i[] a;
    private int[] a;
    private i[][] a;
    private boolean[] a;
    int a;
    private j a = false;

    static e[] a(j j2) {
        int n2;
        int n3 = f.e();
        if (n3 <= 0) {
            return null;
        }
        e[] eArray = new e[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            eArray[n2] = new e(j2);
        }
        for (n2 = 0; n2 < n3; ++n2) {
            short s = (short)f.e();
            eArray[n2].b(s);
        }
        return eArray;
    }

    private e(j j2) {
        this.a = j2;
    }

    private void d() {
        this.a = f.d() != 0;
        this.b = f.d() != 0;
    }

    private void b(int n2) {
        this.d();
        this.a = i.a(this.a);
        this.e();
    }

    private void e() {
        int n2 = f.d();
        if (n2 <= 0) {
            return;
        }
        this.a = 0;
        this.a = new int[n2];
        this.a = new i[n2][];
        this.a = new boolean[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a[i2] = (short)f.e();
            this.a[i2] = i.a(this.a);
        }
    }

    final void a() {
        this.f();
        this.b();
    }

    final void a(boolean bl) {
        this.b(bl);
        if (bl) {
            this.b();
            return;
        }
        this.c();
    }

    final void b() {
        i.b(this.a);
    }

    final void c() {
        i.a(this.a);
    }

    final void a(int n2) {
        this.a(n2).c();
    }

    final e a() {
        return this.a(0);
    }

    final e a(int n2) {
        if (this.a == null) {
            return null;
        }
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        do {
            if (!this.a[n5]) {
                ++n3;
            }
            n4 = n5++;
        } while (n5 < this.a.length && n4 - n3 < n2);
        if (this.a[n4] >= 0 && this.a[n4]) {
            return this.a.a(this.a[n4]);
        }
        return null;
    }

    private void f() {
        this.a = 0;
        if (this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            boolean bl = this.a[i2] = this.a[i2] != null ? i.b(this.a[i2]) : true;
            if (!this.a[i2]) continue;
            ++this.a;
        }
    }

    final void b(boolean bl) {
        this.a = 0;
        if (this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (bl) {
                this.a[i2] = this.a[i2] != null ? i.b(this.a[i2]) : true;
            } else {
                boolean bl2 = this.a[i2] = this.a[i2] != null ? i.a(this.a[i2]) : true;
            }
            if (!this.a[i2]) continue;
            ++this.a;
        }
    }
}

