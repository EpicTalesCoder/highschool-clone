/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
final class i {
    private int[] a;
    private int[] b;
    private int a;
    private boolean a;
    private static final int b = i.h(1);
    private static final int c = i.h(0);
    private static int d;
    private j a = 0;

    static i[] a(j j2) {
        int n2 = f.d();
        if (n2 <= 0) {
            return null;
        }
        i[] iArray = new i[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            iArray[i2] = new i();
            iArray[i2].a(j2);
        }
        return iArray;
    }

    static boolean a(i[] iArray) {
        if (iArray == null) {
            return true;
        }
        boolean bl = true;
        for (int i2 = 0; i2 < iArray.length; ++i2) {
            bl = iArray[i2].b() && bl;
        }
        return bl;
    }

    static boolean b(i[] iArray) {
        if (iArray == null) {
            return true;
        }
        boolean bl = true;
        for (int i2 = 0; i2 < iArray.length; ++i2) {
            bl = iArray[i2].a() && bl;
        }
        return bl;
    }

    i() {
    }

    private void a(j j2) {
        this.a = j2;
        short s = (short)f.e();
        this.a = null;
        if (s > 0) {
            this.a = new int[s];
            this.b = new int[this.a.length];
            if (this.a != null) {
                for (int i2 = 0; i2 < this.a.length; ++i2) {
                    this.a[i2] = f.f();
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
        this.a = 0;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int n2 = this.a[i2];
            if (i.a(n2)) {
                if (i.b(n2)) {
                    this.b(this.e(n2));
                    continue;
                }
                int n3 = i.f(n2);
                if (n3 == 5 || n3 == 30 || n3 == 23 || n3 == 25) {
                    this.b(this.c(n3));
                    continue;
                }
                if (n3 == 16) {
                    this.b(this.d(n3));
                    continue;
                }
                this.b(this.b(n3));
                continue;
            }
            this.b(n2);
        }
        if (this.a == 1) {
            if (this.b[0] == b || this.b[0] == c) {
                return this.a() == b;
            }
            this.a();
            return true;
        }
        return true;
    }

    private void b(int n2) {
        this.b[this.a++] = n2;
    }

    private int a() {
        return this.b[--this.a];
    }

    private int a(int n2) {
        if (i.c(n2)) {
            return i.f(n2);
        }
        if (i.e(n2)) {
            if (this.a.a(i.f(n2))) {
                return 1;
            }
            return 0;
        }
        if (i.f(n2)) {
            return this.a.a(i.f(n2));
        }
        return 0;
    }

    private int a(int n2, int n3) {
        int n4 = i.f(n2);
        if (i.e(n2)) {
            if (this.a) {
                this.a.a(n4, n3 != 0);
            }
            if (n3 != 0) {
                return b;
            }
            return c;
        }
        if (i.f(n2)) {
            if (this.a) {
                this.a.a(n4, n3);
            }
            return i.g(n3);
        }
        return 0;
    }

    private int b(int n2) {
        int n3 = this.a();
        int n4 = this.a();
        if (i.e(n3) && i.e(n4)) {
            boolean bl;
            boolean bl2 = this.a(n3) != 0;
            boolean bl3 = bl = this.a(n4) != 0;
            if (n2 == 22) {
                if (bl2 && bl) {
                    return b;
                }
                return c;
            }
            if (n2 == 1) {
                if (bl2 || bl) {
                    return b;
                }
                return c;
            }
            if (n2 == 19) {
                if (bl2 == bl) {
                    return b;
                }
                return c;
            }
            if (n2 == 4) {
                if (bl2 != bl) {
                    return b;
                }
                return c;
            }
            if (n2 == 14 && i.d(n4)) {
                return this.a(n4, bl2 ? 1 : 0);
            }
        } else if (i.f(n3) && i.f(n4)) {
            int n5 = this.a(n3);
            int n6 = this.a(n4);
            if (n2 == 19) {
                if (n6 == n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 4) {
                if (n6 != n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 17) {
                if (n6 > n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 0) {
                if (n6 >= n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 15) {
                if (n6 < n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 2) {
                if (n6 <= n5) {
                    return b;
                }
                return c;
            }
            if (n2 == 9) {
                return i.g(n6 + n5);
            }
            if (n2 == 11) {
                return i.g(n6 - n5);
            }
            if (n2 == 10) {
                return i.g(n6 * n5);
            }
            if (n2 == 12) {
                return i.g(n6 / n5);
            }
            if (n2 == 6) {
                return i.g(n6 % n5);
            }
            if (n2 == 8) {
                return i.g(n6 & n5);
            }
            if (n2 == 28) {
                return i.g(n6 | n5);
            }
            if (n2 == 24) {
                return i.g(n6 ^ n5);
            }
            if (n2 == 14 && i.d(n4)) {
                return this.a(n4, n5);
            }
            if (n2 == 29 && i.d(n4)) {
                return this.a(n4, n6 + n5);
            }
            if (n2 == 27 && i.d(n4)) {
                return this.a(n4, n6 - n5);
            }
            if (n2 == 21 && i.d(n4)) {
                return this.a(n4, n6 & n5);
            }
            if (n2 == 20 && i.d(n4)) {
                return this.a(n4, n6 | n5);
            }
            if (n2 == 7 && i.d(n4)) {
                return this.a(n4, n6 ^ n5);
            }
            if (n2 == 18 && i.d(n4)) {
                return this.a(n4, n6 * n5);
            }
            if (n2 == 26 && i.d(n4)) {
                return this.a(n4, n6 / n5);
            }
            if (n2 == 3 && i.d(n4)) {
                return this.a(n4, n6 % n5);
            }
        }
        return b;
    }

    private int c(int n2) {
        int n3 = this.a();
        if (i.e(n3)) {
            if (n2 == 5) {
                if (this.a(n3) == 0) {
                    return b;
                }
                return c;
            }
        } else if (i.f(n3)) {
            if (n2 == 30) {
                return i.g(~this.a(n3));
            }
            if (n2 == 25) {
                return i.g(-this.a(n3));
            }
            if (n2 == 23) {
                return n3;
            }
        }
        return b;
    }

    private int d(int n2) {
        int n3 = this.a();
        int n4 = this.a();
        int n5 = this.a();
        if (i.e(n5) && n2 == 16) {
            if (this.a(n5) != i.f(c)) {
                return n4;
            }
            return n3;
        }
        return b;
    }

    private int e(int n2) {
        int n3 = i.f(n2);
        int n4 = (n2 & 0xFF0000) >> 16;
        d = b;
        this.a.a(n3, this.a(n4), this.a);
        return d;
    }

    private int[] a(int n2) {
        int[] nArray = new int[n2];
        int n3 = n2 - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[n3--] = this.a(this.a());
        }
        return nArray;
    }

    private static boolean a(int n2) {
        return (n2 & 0x40000000) != 0;
    }

    private static boolean b(int n2) {
        return (n2 & 0x60000000) == 0x60000000;
    }

    private static boolean c(int n2) {
        return !i.d(n2);
    }

    private static boolean d(int n2) {
        return (n2 & 0x20000000) != 0;
    }

    private static boolean e(int n2) {
        return !i.f(n2);
    }

    private static boolean f(int n2) {
        return (n2 & 0x10000000) != 0;
    }

    private static int f(int n2) {
        if (i.a(n2)) {
            return n2 & 0xFFFF;
        }
        if ((n2 & Integer.MIN_VALUE) != 0) {
            return n2 | 0x70000000;
        }
        return n2 & 0x8FFFFFFF;
    }

    private static int g(int n2) {
        return n2 & 0x8FFFFFFF | 0x10000000;
    }

    private static int h(int n2) {
        return n2 & 0x8FFFFFFF;
    }

    public static void a(int n2) {
        d = i.g(n2);
    }
}

