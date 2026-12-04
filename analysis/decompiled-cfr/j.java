/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class j {
    protected e[] a;
    protected e a;
    protected e b;
    protected n[] a;
    protected n a;
    protected int a;
    protected boolean[] a;
    protected int[] a;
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

    final void a(int n2) {
        this.a();
        f.b(n2);
        this.a = e.a(this);
        this.b = this.a((short)f.e());
        this.a = n.a(this);
    }

    final void a(int n2, boolean bl) {
        this.a[n2] = bl;
    }

    final boolean a(int n2) {
        return this.a[n2];
    }

    final void a(int n2, int n3) {
        this.a[n2] = n3;
    }

    final int a(int n2) {
        return this.a[n2];
    }

    void b(int n2) {
        if (this.b != null && this.a < 0) {
            this.b.b();
        }
        this.a = this.a(n2);
        this.a = null;
        e e2 = this.a.a();
        while (e2 != null && e2.b) {
            this.a = e2;
            this.a.a();
            e2 = this.a.a();
        }
        this.a = -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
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
                e e2 = this.a.a();
                if (e2 == null) {
                    if (this.a <= 0) return false;
                    this.b(this.a);
                } else {
                    this.a = e2;
                }
            }
            this.a.a();
        } while (this.a.b);
        return true;
    }

    final void b() {
        this.a.c();
    }

    final e a(int n2) {
        if (n2 >= 0 && n2 < this.a.length) {
            return this.a[n2];
        }
        return null;
    }

    final n a(int n2) {
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (n2 != this.a[i2].a) continue;
            return this.a[i2];
        }
        return null;
    }

    final int[] a() {
        int[] nArray = new int[this.a.length + this.a.length];
        try {
            f.a(this.a, 0, nArray, 0, this.a.length);
        }
        catch (Exception exception) {}
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            nArray[i2 + this.a.length] = this.a[i2] ? 1 : 0;
        }
        return nArray;
    }

    final void a(int[] nArray) {
        try {
            f.a(nArray, 0, this.a, 0, this.a.length);
        }
        catch (Exception exception) {}
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            this.a[i2] = nArray[i2 + this.a.length] == 1;
        }
    }

    public final void a(int n2, int[] nArray, boolean bl) {
        boolean bl2 = this.a;
        int n3 = 0;
        while (!bl2 && this.b != null && n3 < this.b.length) {
            bl2 = this.b[n3++] == n2;
        }
        if (bl2) {
            this.b(n2, nArray, bl);
        }
    }

    void b(int n2, int[] nArray, boolean bl) {
        new StringBuffer().append(">>>> Error: ExecuteFunction() - Missing Function Definition for ID: ").append(n2);
    }

    protected static void c(int n2) {
        i.a(n2);
    }
}

