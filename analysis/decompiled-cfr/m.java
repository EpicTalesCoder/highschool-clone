/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class m
extends j {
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

    final void b(int n2) {
        this.c();
        super.b(n2);
    }

    final int a() {
        if (this.a[4] != null) {
            return this.a[4][0];
        }
        return -1;
    }

    final void b(int n2, int[] nArray, boolean bl) {
        switch (n2) {
            case 1: 
            case 4: 
            case 13: 
            case 15: 
            case 16: 
            case 17: 
            case 21: {
                if (d != -1 && n2 != d) {
                    return;
                }
                this.a(n2, nArray);
                return;
            }
            case 0: {
                if (d != -1 && n2 != d) {
                    return;
                }
                if (d.g != 0) {
                    nArray[0] = nArray[1];
                }
                this.a(16, nArray);
                return;
            }
            case 3: {
                if (d != -1 && n2 != d) {
                    return;
                }
                if (d.g != 0) {
                    nArray[0] = nArray[1];
                }
                this.a(15, nArray);
                return;
            }
            case 10: {
                if (d != -1 && n2 != d) {
                    return;
                }
                d.aa = nArray[0];
                d.ab = nArray[0];
                return;
            }
            case 9: {
                if (d != -1 && n2 != d) {
                    return;
                }
                d.ac = nArray[0];
                return;
            }
            case 6: {
                if (d != -1 && n2 != d) {
                    return;
                }
                d.ad = nArray[0];
                return;
            }
            case 20: {
                if (d != -1 && n2 != d) {
                    return;
                }
                f.aU = nArray[0];
                return;
            }
            case 7: {
                if (d != -1 && n2 != d) {
                    return;
                }
                this.a(n2, nArray);
                this.a(0, this.a(0) + nArray[0]);
                this.a(0, 0 > this.a(0) ? 0 : this.a(0));
                this.a(0, 100 < this.a(0) ? 100 : this.a(0));
                if (!bl) break;
                d.aa += nArray[0];
                if (nArray[0] > 0) {
                    f.b(14);
                } else {
                    f.b(-1);
                }
                d.aa = 0 > d.aa ? 0 : d.aa;
                d.aa = d.aa < d.ac ? d.aa : d.ac;
                return;
            }
            case 8: {
                if (d != -1 && n2 != d) {
                    return;
                }
                if (!bl) break;
                try {
                    g.a(nArray[0]);
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
            case 23: {
                if (d != -1 && n2 != d) {
                    return;
                }
                if (!bl) break;
                try {
                    g.a(nArray[0]);
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
            case 5: {
                if (d != -1 && n2 != d) {
                    return;
                }
                if (!bl) break;
                return;
            }
            case 2: {
                if (d != -1 && n2 != d) {
                    return;
                }
            }
            case 11: {
                if (d != -1 && n2 != d) {
                    return;
                }
            }
            case 19: {
                j.c(d.aa);
                return;
            }
            case 12: {
                j.c(d.ad);
                return;
            }
            case 22: {
                j.c(d.g);
                return;
            }
            case 18: {
                j.c(f.N[nArray[0]]);
                return;
            }
            default: {
                new StringBuffer().append(">>>> Error: ExecuteFunction() - Missing Function Definition for ID: ").append(n2);
            }
        }
    }

    private void b(int n2, int n3) {
        if (this.a[n2] == null || this.a[n2].length != 1) {
            this.a[n2] = new int[1];
        }
        this.a[n2][0] = n3;
    }

    private void a(int n2, int[] nArray) {
        if (this.a[n2] == null || this.a[n2].length != nArray.length) {
            this.a[n2] = new int[nArray.length];
        }
        try {
            f.a(nArray, 0, this.a[n2], 0, nArray.length);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    final int b(int n2) {
        return this.a(n2, 0);
    }

    final int a(int n2, int n3) {
        if (this.a[n2] == null || this.a[n2].length <= n3) {
            return 0;
        }
        return this.a[n2][n3];
    }

    private int[] b(int n2) {
        if (this.a[n2] == null) {
            return null;
        }
        int[] nArray = new int[this.a[n2].length];
        try {
            f.a(this.a[n2], 0, nArray, 0, nArray.length);
        }
        catch (Exception exception) {}
        return nArray;
    }

    private void c() {
        d = -1;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (this.a[i2] == null) continue;
            for (int i3 = 0; i3 < this.a[i2].length; ++i3) {
                this.a[i2][i3] = 0;
            }
        }
    }

    final int[] a(int n2) {
        if (((j)this).a == null || !((j)this).a.a) {
            return null;
        }
        int[] nArray = new int[((j)this).a.a];
        int n3 = 0;
        for (int i2 = 0; i2 < ((j)this).a.a; ++i2) {
            this.b(n2, 0);
            ((j)this).a.a(i2).c();
            nArray[n3++] = this.b(n2) != null ? this.b(n2)[0] : 0;
        }
        ((j)this).a.c();
        return nArray;
    }

    final int b() {
        if (((j)this).a == null || !((j)this).a.a) {
            return 0;
        }
        return ((j)this).a.a;
    }

    final void d(int n2) {
        if (((j)this).a == null || n2 < 0 || n2 >= ((j)this).a.a || !((j)this).a.a) {
            return;
        }
        ((j)this).a.a(n2);
    }

    final boolean b(int n2) {
        if (((j)this).a == null || !((j)this).a.a || n2 < 0 || n2 >= ((j)this).a.a) {
            return false;
        }
        ((j)this).a = ((j)this).a.a(n2);
        ((j)this).a.a();
        return true;
    }

    public final void a(int n2, int n3, e e2, boolean bl) {
        ++f;
        if (e2 == null) {
            return;
        }
        ++e;
        d = n3;
        e2.a(bl);
        int n4 = e2.a;
        int[] nArray = this.a();
        for (int i2 = 0; i2 < n4; ++i2) {
            this.a(n2, n3, e2.a(i2), bl);
            if (nArray == null) continue;
            this.a(nArray);
            e2.b(bl);
        }
        d = -1;
        c = this.a(n2) < c ? this.a(n2) : c;
        b = this.a(n2) > b ? this.a(n2) : b;
        --e;
    }
}

