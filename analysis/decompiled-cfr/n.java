/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class n {
    int a;
    private int b = -1;
    private j a = -1;

    static n[] a(j j2) {
        int n2 = f.d();
        if (n2 <= 0) {
            return null;
        }
        n[] nArray = new n[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[i2] = new n();
            nArray[i2].a(j2);
        }
        return nArray;
    }

    private n() {
    }

    private void a(j j2) {
        this.a();
        this.a = j2;
    }

    private void a() {
        this.a = f.f();
        this.b = (short)f.e();
    }

    final e a() {
        return this.a.a(this.b);
    }
}

