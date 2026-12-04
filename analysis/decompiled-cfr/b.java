/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 *  javax.microedition.rms.RecordStore
 */
import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b
implements Runnable,
CommandListener {
    public static String a = "2.1";
    public static String b = "IGP-Signature=" + a;
    private static String d = "";
    private static int c = 0;
    public static String c;
    private static Font a;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static boolean[] a;
    private static int[] a;
    private static int k;
    public static int a;
    public static int b;
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    private static int x;
    private static int y;
    private static int z;
    private static int A;
    private static int B;
    private static int C;
    private static int D;
    private static int E;
    private static int F;
    private static int G;
    private static int H;
    private static int I;
    private static int J;
    private static int K;
    private static int[] b;
    private static byte[][] a;
    private static int L;
    private static byte[] a;
    private static int M;
    private static int N;
    private static int O;
    private static int P;
    private static int Q;
    private static Image[] a;
    private static int R;
    private static int[] c;
    private static int S;
    private static int T;
    private static boolean a;
    private static final String[] b;
    private static String e;
    private static boolean b;
    private static boolean c;
    public static String[] a;
    private static String[] c;
    private static String[] d;
    private static String[] e;
    private static int U;
    private static int V;
    private static String[] f;
    private static short[] a;
    private static int W;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static long a;
    private static boolean h;
    static MIDlet a;
    private static Canvas a;
    private static String f;
    private static boolean i;
    private static CommandListener a;
    public static b a;
    private static boolean j;
    private static String g;
    private static boolean k;
    private static boolean l;
    private static int X;
    private static int Y;
    private static int Z;
    private static int aa;
    private static int ab;
    private static int ac;
    private static Image[] b;
    private static Image[] c;
    private static Image a;
    private static Image b;
    private static Image c;
    private static Image d;
    private static Image e;
    private static Image f;
    private static Image g;
    private static Image h;
    private static Image i;
    private static Image j;
    private static Image[] d;
    private static Image k;
    private static Image l;
    private static Image[][] a;
    private static String[][] a;
    private static int[][] a;
    private static int[][] b;
    private static int[] d;
    private static int ad;
    private static int ae;
    private static int af;
    private static int ag;
    private static int ah;
    private static int ai;
    private static int aj;
    private static int ak;
    private static int al;
    private static int am;
    private static int an;
    private static String[] g;
    private static int[] e;
    private static boolean[] b;
    private static int ao;
    private static int ap;
    private static boolean m;
    private static byte a;
    private static byte b;
    private static boolean n;
    private static int aq;
    private static int ar;
    private static int as;
    private static int at;
    private static int au;
    private static int av;
    private static String h;
    private static String i;
    private static String j;
    private static String k;
    private static int aw;
    private static int ax;
    private static int ay;
    private static int az;
    private static Command a;
    private static Command b;
    private static int aA;
    private static boolean o;
    private static boolean p;
    private static int aB;
    private static int aC;
    private static Hashtable a;
    private static boolean q;
    private static int aD;
    private static short[] b;

    private static boolean b() {
        b.b();
        try {
            InputStream inputStream = null;
            inputStream = b.a("/dataIGP");
            K = inputStream.read() & 0xFF;
            b = new int[K += (inputStream.read() & 0xFF) << 8];
            int n2 = 0;
            while (n2 < K) {
                b.b[n2] = inputStream.read() & 0xFF;
                int n3 = n2;
                b[n3] = b[n3] + ((inputStream.read() & 0xFF) << 8);
                int n4 = n2;
                b[n4] = b[n4] + ((inputStream.read() & 0xFF) << 16);
                int n5 = n2++;
                b[n5] = b[n5] + ((inputStream.read() & 0xFF) << 24);
            }
            inputStream.close();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private static void b() {
        b = null;
        a = null;
        K = 0;
        System.gc();
    }

    private static byte[] a(int n2) {
        if (n2 < 0 || n2 >= K - 1) {
            return null;
        }
        int n3 = b[n2 + 1] - b[n2];
        if (n3 == 0) {
            return null;
        }
        if (a != null) {
            return a[n2];
        }
        byte[] byArray = null;
        try {
            InputStream inputStream = null;
            inputStream = b.a("/dataIGP");
            inputStream.skip(2 + 4 * K + b[n2]);
            byArray = new byte[n3];
            for (int i2 = byArray.length; i2 > 0; i2 -= inputStream.read(byArray)) {
            }
            inputStream.close();
        }
        catch (Exception exception) {}
        return byArray;
    }

    private static int a(byte[] byArray) {
        return (byArray[L++] & 0xFF) + ((byArray[L++] & 0xFF) << 8);
    }

    private static byte[] a(byte[] byArray) {
        int n2 = b.a(byArray);
        byte[] byArray2 = new byte[n2];
        System.arraycopy(byArray, L, byArray2, 0, n2);
        L += n2;
        return byArray2;
    }

    private static Image a(byte[] byArray) {
        byte[] byArray2 = b.a(byArray);
        return Image.createImage((byte[])byArray2, (int)0, (int)byArray2.length);
    }

    private static Image a(byte[] byArray, int n2, int n3) {
        return Image.createImage((byte[])byArray, (int)n2, (int)n3);
    }

    private static String a(int n2) {
        return "" + f[n2];
    }

    private static int a(int n2, int n3) {
        if (aD != 0) {
            if (n3 == N || n3 == O) {
                int n4 = a[n2 * 6 + n3] & 0xFF;
                int n5 = a[n2 * 6 + n3 + 1] & 0xFF;
                int n6 = 0;
                n6 = 0 | (n5 & 0xFF) << 8;
                return n6 |= n4 & 0xFF;
            }
            int n7 = a[n2 * 6 + n3] & 0xFF;
            return n7;
        }
        return a[(n2 << 2) + n3] & 0xFF;
    }

    private static void a(int n2, Graphics graphics, int n3, int n4, int n5) {
        b.a(b.a(n2), graphics, aw, n3, n4, n5);
    }

    private static void a(String string, Graphics graphics, int n2, int n3, int n4, int n5) {
        b.a(string, graphics, n3, n4, n5);
    }

    private static void a(String string, Graphics graphics, int n2, int n3, int n4) {
        char c2;
        int n5;
        String string2 = string;
        b.c[0] = 0;
        T = 0;
        int n6 = 0;
        boolean bl = false;
        boolean bl2 = false;
        int n7 = string2.length();
        int n8 = 0;
        if (aw <= 176 && e[Z] == 4) {
            n8 += 2;
        }
        for (n5 = 0; n5 < n7; ++n5) {
            c2 = string2.charAt(n5);
            if (c2 == '\n' && n6 < 10 || c2 == '\\' && string2.charAt(++n5) == 'N') {
                int n9 = n6;
                c[n9] = c[n9] - j;
                if (c[n6] > T) {
                    T = c[n6];
                }
                b.c[++n6] = 0;
                continue;
            }
            if (c2 == '\u0000' || c2 == '\u0001') continue;
            int n10 = n6;
            c[n10] = c[n10] + (b.a(c2, P) + j);
        }
        int n11 = n6;
        c[n11] = c[n11] - j;
        if (c[n6] > T) {
            T = c[n6];
        }
        S = (n6 + 1) * M + n6 * (0 + n8);
        if (!a) {
            n3 += (0 + n8) * n6 / 2;
            n6 = 0;
            if ((n4 & 0x20) != 0) {
                n3 -= S;
            } else if ((n4 & 2) != 0) {
                n3 -= S >> 1;
            }
            int n12 = n2;
            bl = true;
            bl2 = false;
            b.b(graphics, 0, 0, aw, ax);
            for (n5 = 0; n5 < n7; ++n5) {
                c2 = string2.charAt(n5);
                if (bl) {
                    n12 = n2;
                    if ((n4 & 8) != 0) {
                        n12 -= c[n6];
                    } else if ((n4 & 1) != 0) {
                        n12 -= c[n6] >> 1;
                    }
                    bl = false;
                }
                if (c2 == '\n' && n6 < 10 || c2 == '\\' && string2.charAt(++n5) == 'N') {
                    n3 += M + 0 + n8 - 1;
                    ++n6;
                    bl = true;
                    bl2 = true;
                    continue;
                }
                if (bl2) {
                    bl2 = false;
                    char c3 = string2.charAt(n5 - 2);
                    if (c3 == ' ') {
                        n12 -= b.a(c3, P) + j >> 1;
                    }
                    if (c2 == ' ') {
                        n12 += b.a(c2, P) + j >> 1;
                        continue;
                    }
                }
                b.b(graphics, n12, n3, b.a(c2, P), b.a(c2, Q));
                b.a(graphics, a[R], b.a(c2, N), b.a(c2, O), b.a(c2, P), b.a(c2, Q), n12, n3);
                n12 += b.a(c2, P) + j;
            }
            b.b(graphics, 0, 0, aw, ax);
            R = 1;
            return;
        }
        a = false;
    }

    public static void a(MIDlet mIDlet, Canvas canvas, int n2, int n3) {
        b.a(mIDlet, canvas, n2, n3, null);
    }

    private static void a(MIDlet mIDlet, Canvas canvas, int n2, int n3, CommandListener commandListener) {
        new StringBuffer().append("initialize(midlet = ").append(mIDlet).append(", game = ").append(canvas).append(", screenWidth = ").append(n2).append(", screenHeight = ").append(n3).append(", cmdListener = ").append(commandListener).append(")");
        aw = n2;
        ax = n3;
        ay = aw >> 1;
        az = ax >> 1;
        g = ax * 5 / 100;
        h = ax / 2;
        i = ax * 93 / 100;
        if (2 > aw) {
            e = 2;
        }
        if (2 > aw) {
            f = 2;
        }
        if (a != null) {
            return;
        }
        if (canvas == null) {
            return;
        }
        if (commandListener != null) {
            i = true;
            if (a == null) {
                a = new b();
            }
            a = commandListener;
        }
        a = mIDlet;
        a = canvas;
        b.c();
        String string = b;
        new StringBuffer().append(string).append("");
    }

    private static boolean a(String string, int n2) {
        if (string == null) {
            return (n2 & 1) == 0;
        }
        string = string.trim();
        return !((n2 & 1) != 0 && string.length() == 0 || (n2 & 2) != 0 && string.toUpperCase().compareTo("DEL") == 0 || (n2 & 4) != 0 && (string.toUpperCase().compareTo("NO") == 0 || string.toUpperCase().compareTo("0") == 0));
    }

    private static String a(String string, String string2, String string3) {
        String string4 = "";
        try {
            if (string3 != null && string != null && string2 != null) {
                int n2 = string.indexOf(string2 + "=");
                string3 = string3.trim();
                if (n2 >= 0 && string3.length() > 0) {
                    int n3 = string.indexOf(";", n2 += string2.length() + 1);
                    if (n3 < 0) {
                        n3 = string.length();
                    }
                    string4 = string.substring(n2, n3);
                    if ((string4 = string4.trim()).length() == 0 || string4.compareTo("0") == 0 || string4.toUpperCase().compareTo("NO") == 0) {
                        string4 = "";
                    } else if (string4.toUpperCase().compareTo("DEL") != 0 && string2.compareTo("OP") != 0) {
                        int n4 = string3.indexOf("XXXX");
                        string4 = n4 >= 0 ? string3.substring(0, n4) + string4 + string3.substring(n4 + "XXXX".length()) : string3;
                    }
                }
            }
        }
        catch (Exception exception) {
            string4 = "";
        }
        return string4;
    }

    private static void a(int n2, String string, int n3, String string2, String string3) {
        try {
            String string4 = null;
            string4 = c ? b.a(b.a(string2), string, string3) : b.a("URL-" + string);
            boolean bl = b.a(string4, n3);
            if (bl && (string4.toUpperCase().compareTo("NO") != 0 || string4.toUpperCase().compareTo("0") != 0)) {
                b.b[n2] = true;
                b.g[n2] = string4;
                if (b[n2] && n2 != l) {
                    ++ao;
                    b.e[n2] = 4;
                    if (b) {
                        int n4 = n2;
                        g[n4] = g[n4] + "&ctg=SC" + (ao < 10 ? "0" : "") + ao;
                    }
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void a(int n2, String[] stringArray, int n3, String string) {
        int n4 = stringArray.length;
        b.a[n2] = new String[n4];
        b.a[n2] = new int[n4];
        b.b[n2] = new int[n4];
        int n5 = 0;
        if (a[0]) {
            return;
        }
        String string2 = "";
        if (c) {
            try {
                string = b.a(string);
                if (n2 != 2) {
                    string2 = e;
                } else if (j.length() > 0 && b) {
                    string2 = j + "&ctg=XXXX";
                } else if (j.length() > 0) {
                    string2 = j;
                }
            }
            catch (Exception exception) {}
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                int n6;
                String string3 = "";
                if (n2 != 2 && i2 == n4 - 1) {
                    if (!c) {
                        string3 = b.a(b[n2]);
                    } else if (j.length() > 0) {
                        String string4 = null;
                        string4 = b.a("IGP-CATEGORIES");
                        string3 = b.a(string4, stringArray[i2], j + (b ? "&ctg=XXXX" : ""));
                    }
                } else {
                    string3 = c ? (stringArray[i2].compareTo("GLDT") == 0 ? b.a(string, stringArray[i2], e) : (stringArray[i2].compareTo("CATALOG") == 0 ? j : b.a(string, stringArray[i2], string2))) : b.a(b[n2] + "-" + stringArray[i2]);
                }
                if (!b.a(string3, 7)) continue;
                b.a[n2][n5] = string3;
                b.a[n2][n5++] = i2;
                b.b[n2][i2] = n6 = n3 - (stringArray.length - 1) + i2;
                continue;
            }
            catch (Exception exception) {}
        }
        if (n5 > 0) {
            b.b[b.m + n2] = true;
            b.d[n2] = n5;
        }
    }

    private static String[] a(byte[] byArray) {
        String[] stringArray = new String[b.a(byArray)];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n2 = b.a(byArray);
            stringArray[i2] = new String(byArray, L, n2);
            L += n2;
        }
        return stringArray;
    }

    private static void a(String[] stringArray) {
        int n2 = (stringArray.length - 1 > 0 ? stringArray.length - 1 : 0) + 4;
        q = ++n2;
        r = q + 1;
        s = r + 1;
        t = s + 1;
        u = t + 1;
        v = u + 1;
        w = v + 1;
        x = w + 1;
        y = x + 1;
        z = y + 1;
        A = z + 1;
        B = A + 1;
        int n3 = C = B + 1;
        if (c.length > 1) {
            D = n3 + 1;
            E = D + (c.length - 1);
        } else {
            E = n3 + 1;
        }
        n3 = E;
        if (d.length > 1) {
            F = n3 + 1;
            G = F + (d.length - 1);
        } else {
            G = n3 + 1;
        }
        n3 = G;
        n3 = H = n3 + 1;
        I = n3 + 1;
    }

    private static void c() {
        String[] stringArray;
        Object object;
        int n2;
        try {
            int n3;
            n2 = b.b();
            if (n2 == 0) {
                k = false;
                return;
            }
            object = b.a(0);
            b.a(object);
            int n4 = b.a(object);
            L += n4;
            a = b.a(object);
            stringArray = b.a(object);
            c = b.a(object);
            d = b.a(object);
            e = b.a(object);
            for (n3 = 0; n3 < a.length; ++n3) {
                b.a[n3] = b.a(object) == 1;
            }
            try {
                n3 = b.a(object);
                d = new String((byte[])object, L, n3);
                if (d.equals("2.1z")) {
                    aD = 2;
                    O = 2;
                    P = 4;
                    Q = 5;
                }
                if (!d.startsWith(a)) {
                    new StringBuffer().append("Invalid dataIGP file, dataIGP file IGP Version : ").append(d);
                    new StringBuffer().append("IGP Class version : ").append(a);
                }
            }
            catch (Exception exception) {
                k = false;
            }
            b.b();
        }
        catch (Exception exception) {
            k = false;
            return;
        }
        b.a(stringArray);
        U = stringArray.length;
        d = new Image[U];
        V = U + 1 + 1 + 1 + 1 + (a[0] ? 1 : 0);
        for (n2 = 0; n2 < a.length; ++n2) {
            if (a[n2]) {
                b.a[n2] = ++b;
                continue;
            }
            ((int[])b.a--)[n2] = a;
        }
        k = ++b;
        g = new String[V];
        b = new boolean[V];
        e = new int[V];
        for (n2 = 0; n2 < b.length; ++n2) {
            b.b[n2] = false;
        }
        l = U;
        m = l + 1;
        n = m + 1;
        o = n + 1;
        p = o + 1;
        a = new String[3][];
        a = new int[3][];
        b = new int[3][];
        d = new int[3];
        try {
            e = b.a("URL-TEMPLATE-GAME").trim();
            c = true;
            if (e.indexOf("ingameads.gameloft.com/redir") != -1) {
                b = true;
            }
        }
        catch (Exception exception) {}
        for (n2 = 0; n2 < U; ++n2) {
            b.a(n2, stringArray[n2], 7, "IGP-PROMOS", e);
        }
        String string = null;
        try {
            string = b.a("URL-OPERATOR").trim();
            if (b.a(string, 7)) {
                j = string;
            }
            h = b.a("URL-PT");
        }
        catch (Exception exception) {}
        if (!a[0]) {
            if (c) {
                if (b.a(j, 7)) {
                    b.a(U, "PROMO", 7, "IGP-CATEGORIES", j + (b ? "&ctg=XXXX" : ""));
                }
            } else {
                String string2 = b.a("URL-PROMO");
                object = string2;
                if (string2 != null && b.a(b.a("URL-PROMO"), 7)) {
                    b.g[b.l] = object;
                    b.b[b.l] = true;
                    b.e[b.l] = 5;
                }
            }
        }
        b.a(0, c, E, "IGP-WN");
        b.a(1, d, G, "IGP-BS");
        if (!a[0]) {
            if (c) {
                String string3 = b.a("IGP-CATEGORIES");
                object = string3;
                if (b.a(b.a(string3, "OP", j), 7)) {
                    if (b.a(j, 7)) {
                        b.b[b.o] = true;
                    }
                    b.g[b.o] = j;
                }
            } else if (b.a(j, 7)) {
                b.g[b.o] = j;
                b.b[b.o] = true;
            }
            if (b[o] && b) {
                int n5 = o;
                g[n5] = g[n5] + "&ctg=CCTL";
            }
        }
        if (a[0]) {
            try {
                if (b.a(j, 7)) {
                    b.g[b.p] = j;
                    b.b[b.p] = true;
                }
            }
            catch (Exception exception) {}
        }
        if ((an = b.b()) > 0) {
            k = true;
        }
        new StringBuffer().append("isAvailable = ").append(k);
    }

    public static int a() {
        if (!k) {
            return -1;
        }
        if (b.b() > 0) {
            return 0;
        }
        return -1;
    }

    public static void a(String string, int n2) {
        new StringBuffer().append("enterIGP(loadingMsg = ").append(string).append(", appLanguage = ").append(n2).append(" (").append(a[n2]).append(")");
        q = false;
        b.b(string, n2);
        ac = 4;
        b.h();
        Z = b.c();
        if (i) {
            a.setCommandListener((CommandListener)a);
        }
    }

    public static void a() {
        q = true;
        if (!b.a()) {
            return;
        }
        X = 7;
        c = k;
    }

    public static boolean a() {
        block11: {
            boolean bl = false;
            for (int i2 = 0; i2 < a.length; ++i2) {
                if (!a[i2].equals("SP")) continue;
                bl = true;
            }
            if (!bl) {
                return false;
            }
            try {
                String string = b.a("IGP-CATEGORIES");
                if (string != null && string.indexOf("ZVIP") != -1) {
                    int n2 = string.indexOf("ZVIP") + "ZVIP".length() + 1;
                    int n3 = n2 + "ZVIP".length();
                    if (n3 >= string.length()) {
                        return false;
                    }
                    if (!string.substring(n2, n3).equals("ZVIP")) {
                        return false;
                    }
                    k = j;
                    if (b) {
                        int n4 = (k = k + "&ctg=XXXX").indexOf("XXXX");
                        if (n4 >= 0) {
                            k = k.substring(0, n4) + "ZVIP" + k.substring(n4 + "XXXX".length());
                        }
                        if (k.length() == 0) {
                            return false;
                        }
                    }
                    break block11;
                }
                k = b.a("URL-ZVIP");
                if (k == null) {
                    return false;
                }
                l = true;
                return true;
            }
            catch (Exception exception) {
                return false;
            }
        }
        l = true;
        return true;
    }

    private static void b(String string, int n2) {
        if (n2 < 0 || n2 >= a.length) {
            return;
        }
        av = n2 <= a.length ? n2 : 0;
        i = string;
        ab = -1;
        X = 0;
        aa = -1;
        Z = 0;
        ag = 0;
        ah = 0;
        c = new int[10];
        j = true;
        a = Font.getFont((int)0, (int)0, (int)8);
        a = 0;
        b = 0;
    }

    private static int b() {
        int n2 = 0;
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (!b[i2]) continue;
            ++n2;
        }
        return n2;
    }

    private static int a(int n2) {
        if (e[n2] == 4) {
            return e[n2];
        }
        if (n2 == l) {
            return 5;
        }
        if (n2 == m) {
            return 6;
        }
        if (n2 == n) {
            return 7;
        }
        if (n2 == o) {
            return 8;
        }
        if (n2 == p) {
            return a[0];
        }
        return -1;
    }

    private static int c() {
        for (int i2 = 0; i2 < b.length; ++i2) {
            if (!b[i2]) continue;
            return i2;
        }
        return -1;
    }

    private static void d() {
        if (h == null) {
            return;
        }
        int n2 = h.length();
        if (n2 <= 0) {
            h = null;
            return;
        }
        boolean bl = false;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 1;
        String string = "";
        h = h.toUpperCase();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = h.charAt(i2);
            if (c2 >= ' ' && c2 <= 'z' || c2 == '\u0082' || c2 == '\n') {
                if (c2 == '\n') {
                    bl = true;
                } else if (i2 < n2 - 1 && c2 == '\\' && (h.charAt(i2 + 1) == 'n' || h.charAt(i2 + 1) == 'N')) {
                    bl = true;
                    ++i2;
                }
                if (bl) {
                    if (string.length() > 0) {
                        if (++n6 == 3) {
                            string = null;
                            break;
                        }
                        string = string + '\n';
                        n4 = 0;
                    } else {
                        string = string + "";
                    }
                    bl = false;
                } else {
                    string = string + c2;
                    n4 += b.a(c2, P);
                    if (c2 == ' ') {
                        n3 = string.length() - 1;
                        n5 = n4;
                    }
                }
                if (n4 < aw) continue;
                if (n6 < 3) {
                    if (n3 == i2) {
                        string = string + "\n";
                        n4 = 0;
                    } else if (n3 != 0) {
                        string = string.substring(0, n3) + "\n" + string.substring(n3 + 1, string.length());
                        n4 -= n5;
                    } else {
                        string = null;
                        break;
                    }
                    ++n6;
                    continue;
                }
                string = null;
                break;
            }
            string = null;
            break;
        }
        if (string != null && !b.a(string, 7)) {
            string = null;
        }
        h = string;
    }

    private static void a(int n2) {
        byte[] byArray = null;
        L = 0;
        switch (n2) {
            case -1: {
                b = new Image[J];
                c = new Image[V];
                a = new Image[3][];
                b.a[0] = new Image[c.length];
                b.a[1] = new Image[d.length];
                b.a[2] = new Image[e.length];
                return;
            }
            case 0: {
                b.b();
                return;
            }
            case 1: {
                int n3;
                int n4;
                byArray = b.a(n2);
                for (int i2 = 0; i2 < av; ++i2) {
                    n4 = b.a(byArray);
                    L += n4;
                }
                b.a(byArray);
                n4 = b.a(byArray);
                f = new String[n4];
                byte[] byArray2 = new byte[n4];
                System.arraycopy(byArray, L, byArray2, 0, n4);
                L += n4;
                b.a(byArray);
                int n5 = byArray[L++] & 0xFF | (byArray[L++] & 0xFF) << 8;
                a = new short[n5];
                for (n3 = 0; n3 < n5 - 1; ++n3) {
                    b.a[n3] = (short)((byArray[L++] & 0xFF) + ((byArray[L++] & 0xFF) << 8));
                }
                b.a[n5 - 1] = (short)n4;
                for (n3 = 0; n3 < n5; ++n3) {
                    int n6 = n3 == 0 ? 0 : a[n3 - 1] & 0xFFFF;
                    int n7 = (a[n3] & 0xFFFF) - n6;
                    if (n7 == 0) continue;
                    try {
                        b.f[n3] = new String(byArray2, n6, n7, "UTF-8");
                        continue;
                    }
                    catch (Exception exception) {}
                }
                if (!i) break;
                a = new Command(b.a(w), 4, 1);
                b = new Command(b.a(x), 2, 1);
                b.a(true, true);
                return;
            }
            case 2: {
                a = new Image[3];
                byArray = b.a(n2);
                byte[] byArray3 = new byte[byArray.length];
                System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
                int n8 = b.a(byArray);
                L = 0;
                b.a[0] = b.a(byArray);
                b.a[1] = b.a(byArray3, 2, n8, 1, 46319);
                b.a[2] = b.a(byArray3, 2, n8, 1, 0xFF0000);
                int n9 = b.a(byArray);
                int n10 = b.a(byArray);
                a = new byte[(n10 + 1) * (4 + aD)];
                int n11 = n9 / (6 + aD);
                for (int i3 = 0; i3 < n11; ++i3) {
                    int n12 = b.a(byArray);
                    System.arraycopy(byArray, L, a, n12 *= 4 + aD, 4 + aD);
                    L += 4 + aD;
                }
                M = a[32 * (4 + aD) + Q];
                j = M == 13 ? 0 : -1;
                b.d();
                return;
            }
            case 3: {
                byArray = b.a(n2);
                for (int i4 = 0; i4 < J; ++i4) {
                    if (i4 == 13 || i4 == 12) continue;
                    b.b[i4] = b.a(byArray);
                }
                if (d != null) {
                    b.b[8] = d;
                    b.b[9] = c;
                }
                if (i != null) {
                    b.b[4] = g;
                    b.b[5] = i;
                    b.b[6] = h;
                    b.b[7] = j;
                }
                if (e != null) {
                    b.b[13] = f;
                    b.b[12] = e;
                }
                if (k != null) {
                    b.b[10] = k;
                }
                if (k == null) break;
                b.b[10] = k;
                return;
            }
            case 4: {
                byArray = b.a(n2);
                L = 0;
                for (int i5 = 0; i5 <= Z; ++i5) {
                    if (i5 == Z) {
                        b.c[b.Z] = b.a(byArray);
                        continue;
                    }
                    int n13 = b.a(byArray);
                    L += n13;
                }
                return;
            }
            case 5: {
                byArray = b.a(n2);
                byte[] byArray4 = b.a(byArray);
                b.c[b.l] = b.a(byArray4, 0, byArray4.length);
                for (int i6 = 0; i6 < av; ++i6) {
                    b.a(byArray);
                }
                a = b.a(byArray);
                return;
            }
            case 6: 
            case 7: {
                int n14 = (n2 == 6 ? c.length : d.length) - 1;
                int n15 = n2 == 6 ? 0 : 1;
                byArray = b.a(n2);
                for (int i7 = 0; i7 < n14; ++i7) {
                    b.a[n15][i7] = b.a(byArray);
                }
                b.a[n15][i7] = b[11];
                b.c[n2 == 6 ? b.m : b.n] = b[10];
                return;
            }
            case 8: {
                byArray = b.a(n2);
                b.c[b.o] = b.a(byArray);
                if (!a[av].equals("JP") && !a[av].equals("DOCOMO") || b != null) break;
                b = b.a(byArray);
                return;
            }
            default: {
                if (n2 == a[0]) {
                    byArray = b.a(n2);
                    b.c[b.p] = b.a(byArray);
                    return;
                }
                if (n2 != k) break;
                b.b();
            }
        }
    }

    private static void b(boolean bl) {
        int n2;
        for (n2 = 0; n2 < a.length; ++n2) {
            if (a[n2] == null) continue;
            for (int i2 = 0; i2 < a[n2].length; ++i2) {
                b.a[n2][i2] = null;
            }
        }
        for (n2 = 0; n2 < c.length; ++n2) {
            b.c[n2] = null;
        }
        a = null;
        b = null;
        if (bl) {
            b.b();
            a = null;
            a = null;
            for (n2 = 0; n2 < J; ++n2) {
                b.b[n2] = null;
            }
            b = null;
            a = null;
            f = null;
            c = null;
            i = null;
            c = null;
            a = null;
            c = null;
            d = null;
            e = null;
            f = null;
            g = null;
            h = null;
            i = null;
            j = null;
            k = null;
            for (n2 = 0; n2 < d.length; ++n2) {
                b.d[n2] = null;
            }
        }
        System.gc();
    }

    public static void a(boolean bl) {
        if (bl) {
            if (X == 0 || X == 2) {
                aa = X;
                X = 5;
            }
            return;
        }
        if (X == 5) {
            X = aa;
            ab = -1;
        }
    }

    public static boolean a(int n2) {
        block36: {
            if (q) {
                if (!l) {
                    return true;
                }
                return X == 4;
            }
            if (!k) {
                return true;
            }
            Y = n2;
            switch (X) {
                case 0: {
                    if (ab >= ac) {
                        b.j();
                        X = 1;
                        b.e();
                    } else {
                        b.a(ab);
                    }
                    ++ab;
                    break;
                }
                case 1: {
                    switch (Y) {
                        case 26: {
                            X = 4;
                            break;
                        }
                        case 23: {
                            if (an <= 1) break;
                            Z = Z == 0 ? V - 1 : --Z;
                            while (!b[Z]) {
                                if (Z == 0) {
                                    Z = V - 1;
                                    continue;
                                }
                                --Z;
                            }
                            d = true;
                        }
                        case 24: {
                            if (an <= 1) break;
                            if (!d) {
                                Z = Z == V - 1 ? 0 : ++Z;
                                while (!b[Z]) {
                                    if (Z == V - 1) {
                                        Z = 0;
                                        continue;
                                    }
                                    ++Z;
                                }
                                e = true;
                            }
                            ag = 0;
                            ah = 0;
                            b.e();
                            break;
                        }
                        case 32: {
                            if (n && ah < ae - 1 && ++ah - ag >= af) {
                                ++ag;
                                break;
                            }
                            break block36;
                        }
                        case 21: {
                            if (n && ah > 0 && --ah - ag < 0) {
                                --ag;
                                break;
                            }
                            break block36;
                        }
                        case 25: 
                        case 27: {
                            X = 6;
                        }
                    }
                    break;
                }
                case 6: {
                    String string = null;
                    string = g[Z];
                    if (n) {
                        string = a[ad][ah];
                    }
                    if (string == null || string.length() <= 0) break;
                    if (b) {
                        int n3 = string.indexOf("&lg=");
                        string = n3 == -1 ? string + "&lg=" + a[av] : string.substring(0, n3) + "&lg=" + a[av] + string.substring(n3 + "&lg=".length() + 2);
                    }
                    c = string;
                    break;
                }
                case 2: {
                    b.b(false);
                    b.b();
                    ab = b.a(Z);
                    b.a(ab);
                    b.b();
                    b.j();
                    X = 1;
                    break;
                }
                case 5: {
                    break;
                }
                case 3: {
                    switch (Y) {
                        case 26: {
                            X = 1;
                            f = null;
                            break;
                        }
                        case 25: {
                            c = f;
                        }
                    }
                    break;
                }
                case 4: {
                    b.b(true);
                    if (i) {
                        a.setCommandListener(a);
                        b.g();
                    }
                    j = false;
                    return true;
                }
            }
        }
        return false;
    }

    private static void e() {
        X = 2;
        ap = Z;
        ah = 0;
        ae = 0;
        ag = 0;
        n = false;
        boolean bl = m = g[Z] != null && g[Z].length() > 0 && g[Z].compareTo("DEL") != 0;
        if (Z == m) {
            ad = 0;
            n = true;
            m = false;
        }
        if (Z == n) {
            ad = 1;
            n = true;
            m = false;
        }
        if (Z == o || Z == p) {
            m = true;
        }
        aq = s;
        if (e[Z] == 4) {
            aq = t;
        }
        if (n) {
            ae = d[ad];
        }
    }

    public static void a(Graphics graphics) {
        if (!k && !q) {
            return;
        }
        if (c != null) {
            b.i();
            return;
        }
        if (q) {
            return;
        }
        Graphics graphics2 = graphics;
        b.b(graphics, 0, 0, aw, ax);
        b.b(graphics2, 0, 0, aw, ax);
        switch (X) {
            case 0: {
                graphics.setColor(0);
                graphics.fillRect(0, 0, aw, ax);
                b.a(graphics, az, aw * 3 / 4, ab, ac);
                if (i == null) break;
                if (i.trim().equals("")) {
                    return;
                }
                graphics.setColor(0xFFFFFF);
                graphics.setFont(a);
                graphics.drawString(i, ay, az - 5, 33);
                return;
            }
            case 1: {
                b.b(graphics2);
                if (System.currentTimeMillis() % 1000L <= 500L && (aA != 27 || p)) break;
                b.d(graphics);
                return;
            }
            case 2: {
                int n2 = a.getHeight();
                graphics.setColor(255);
                graphics.fillRect(0, az - n2 - 5, aw, n2 * 2);
                int n3 = R;
                R = 0;
                b.a(I, graphics, ay, az - n2, 65);
                R = n3;
                return;
            }
            case 5: {
                return;
            }
            case 3: {
                b.b(graphics2);
                int n4 = ax * 40 / 100;
                int n5 = aw;
                b.a(graphics, 0, n4, n5, ax - n4 * 2, -220209185);
                graphics.setColor(39423);
                graphics.drawRect(0, n4, n5 - 1, ax - n4 * 2 - 1);
                graphics.drawRect(1, n4 + 1, n5 - 3, ax - n4 * 2 - 3);
                b.a(C, graphics, ay, az, 3);
                b.e(graphics);
            }
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        int[] nArray = new int[n4 * n5];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = n6;
        }
        graphics.drawRGB(nArray, 0, n4, n2, n3, n4, n5, true);
    }

    private static void b(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        b.f();
        graphics.setColor(0xFFFFFF);
        if (a[0]) {
            graphics.setColor(0);
        }
        if (l != null) {
            graphics.drawImage(l, 0, 0, 0);
        } else {
            graphics.fillRect(0, 0, aw, ax);
        }
        if (n) {
            b.c(graphics);
        } else if (Z == p) {
            n8 = aw / 2;
            n7 = ax * 8 / 100;
            b.a(graphics, c[p], n8, n7, 17);
            a = true;
            b.a(q, null, 0, 0, 0);
            n6 = 0;
            c[Z].getHeight();
            n5 = 0;
            n4 = 0;
            if (a[0]) {
                R = 0;
            }
            b.a(b.a(r), graphics, aw - (b[4].getWidth() + 8) * 2, aw / 2, ax * 60 / 100, 3);
        } else if (Z == l) {
            n8 = ax >= 128 ? 1 : 0;
            n7 = h != null && h.length() > 0 ? 1 : 0;
            n6 = n8 != 0 ? b[10].getHeight() : 0;
            n5 = g + 3 * n6 / 5;
            if (c[l].getWidth() > 220) {
                graphics.setColor(0xCCCCCC);
                graphics.fillRect(ay + 20, n5, 3, 54);
                n5 += 54;
            } else if (c[l].getWidth() > 140) {
                graphics.setColor(0xD7D7D7);
                graphics.fillRect(ay + 14, n5, 2, 37);
                n5 += 37;
            } else if (c[l].getWidth() > 100) {
                graphics.setColor(14465464);
                graphics.fillRect(ay + 11, n5, 1, 26);
                n5 += 26;
            }
            b.a(graphics, c[l], ay, n5 += c[l].getHeight(), 33);
            b.a(graphics, a, ay + (c[l].getWidth() >> 1) + 1, n5, 40);
            if (n8 != 0) {
                b.a(graphics, b[10], ay, g, 17);
            }
            if (n7 != 0) {
                R = 2;
                n4 = au - n5;
                n3 = 3;
                if (M * 2 > n4) {
                    n5 += M / 3;
                    n3 = 17;
                } else {
                    n5 += n4 / 2;
                }
                b.a(h, graphics, aw, ay, n5, n3);
            }
        } else if (Z == o) {
            n8 = ax >= 128 ? 1 : 0;
            n7 = c[Z].getWidth() * 70 / 100;
            n6 = c[Z].getHeight() >> 1;
            n5 = (aw >> 1) - (n7 >> 1);
            n4 = (ax >> 1) - (n6 >> 1);
            n3 = n7;
            n2 = n6;
            b.a(graphics, n5, n4, n3, n2, 16437549, 15812117, false);
            int n9 = ax / 2;
            b.a(graphics, c[Z], ay, n9, 3);
            if (n8 != 0) {
                b.a(graphics, b[10], ay, g, 17);
            }
            if (b == null) {
                a = true;
                b.a(b.a(ap), null, 0, 0, 0, 0);
                int n10 = R;
                R = 0;
                b.a(b.a(ap), graphics, c[Z].getWidth() / 2, ay, n9 -= S / 2, 17);
                R = n10;
            } else {
                b.a(graphics, b, ay, ax / 2, 3);
            }
        } else {
            int n11;
            int n12;
            a = true;
            b.a(b.a(ap), graphics, 0, 0, 0, 0);
            n8 = c[Z].getHeight();
            n7 = 0;
            n6 = 0;
            n5 = 0;
            if (T > aw - b[9].getWidth() * 2) {
                n7 = b[9].getHeight();
            }
            n4 = n8 + S + n7;
            n3 = Math.max(0, ax - n4);
            int n13 = n2 = aw <= 176 ? 2 : 0;
            if (S > M * 2 + n2 && n3 / 3 > (M + n2) / 2) {
                n4 = n8 + M * 2 + n7;
                n3 = Math.max(0, ax - n4);
                n5 = 1;
            }
            int n14 = n3 / 3;
            if (n7 > 0) {
                int n15;
                n12 = ax - b[9].getHeight();
                n4 = n8 + S;
                n3 = Math.max(0, ax - n4);
                if (S > M * 2 + n2 && n3 / 3 > S - (M + n2) * 2) {
                    n4 = n8 + M * 2;
                    n3 = Math.max(0, ax - n4);
                    n5 = 1;
                }
                if ((n15 = 2 * (n11 = n3 / 3) + S + c[Z].getHeight()) < n12) {
                    n14 = n11;
                }
            }
            n11 = n12 = n14;
            b.a(graphics, c[Z], ay, n11, 17);
            n12 += n14 + c[Z].getHeight();
            if (a[0]) {
                R = 0;
            }
            if (n5 != 0) {
                n6 = -(M / 2);
            }
            b.a(b.a(ap), graphics, 0, ay, n12 + n6, 17);
        }
        b.e(graphics);
        if (an > 1) {
            n8 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
            n7 = 5;
            n6 = 7;
            n5 = 1;
            n4 = 3;
            if (d) {
                n7 = 4;
                n5 = 0;
                ++W;
            }
            if (e) {
                n6 = 6;
                n4 = 2;
                ++W;
            }
            n3 = 1 + n8 + b[n7].getWidth();
            n2 = n3 - b[n7].getWidth() * 20 / 100;
            b.a(graphics, b[n7], n3, az, 10);
            b.a(graphics, b[n5], n2, az, 10);
            b.a(graphics, b[n6], aw - n3, az, 6);
            b.a(graphics, b[n4], aw - n2, az, 6);
            if (W > 4) {
                d = false;
                e = false;
                W = 0;
            }
        }
    }

    private static void c(Graphics graphics) {
        int n2;
        int n3;
        int n4 = g;
        if (ax > 128) {
            b.a(graphics, c[Z], ay, g, 17);
            n4 += c[Z].getHeight();
        }
        int n5 = n4;
        R = 2;
        b.a(ap, graphics, ay, n5, 17);
        int n6 = Math.max(2 * M, a[ad][a[ad][0]].getHeight());
        a = true;
        b.a(ap, null, 0, 0, 0);
        int n7 = n5 + S;
        int n8 = n3 = ax * 7 / 100;
        int n9 = (ax / 2 - n7) * 2;
        int n10 = ax - b[8].getHeight() - 2 - n7;
        af = ae;
        if (n9 / n6 >= ae) {
            n7 = n7 + n9 / 2 - af * n6 / 2;
        } else {
            if (n10 / n6 < ae) {
                af = (n10 - 2 * n8) / n6;
            }
            n7 = n7 + n10 / 2 - af * n6 / 2;
        }
        int n11 = n7;
        if (af < ae) {
            n2 = 0xFFFFFF;
            if (ag > 0) {
                if (aA == 21) {
                    n2 = 46319;
                }
                b.a(graphics, ay, n11 - n8, n3, n2, true, false);
            }
            if (ag + af < ae) {
                if (aA == 32) {
                    n2 = 46319;
                }
                b.a(graphics, ay, n11 + af * n6 + n8, n3, n2, true, true);
            }
        }
        n11 = n7 + n6 / 2 + 1;
        al = aw - 3 * b[5].getWidth();
        if (aw > ax) {
            al -= b[5].getWidth() / 2;
        }
        aj = (aw >> 1) - (al >> 1);
        n2 = aw * 1 / 100;
        int n12 = aj + n2;
        int n13 = n12 + a[ad][0].getWidth() + n2;
        for (int i2 = ag; i2 < ag + af; ++i2) {
            int n14 = a[ad][i2];
            b.a(graphics, a[ad][n14], n12, n11, 6);
            if (ad == 2 || n14 == b[ad].length - 1) {
                R = 2;
            }
            b.a(b.a(b[ad][n14]), graphics, n13, n11, 6);
            n11 += n6;
        }
        ai = ah - ag;
        ak = n7 + n6 * ai;
        am = n6;
        graphics.setColor(16545540);
        graphics.drawRect(aj, ak, al, am);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, boolean bl, boolean bl2) {
        int n6;
        int n7 = n6 = bl2 ? -1 : 1;
        if (n4 % 2 == 0) {
            --n4;
        }
        graphics.setColor(46319);
        if (bl) {
            b.a(graphics, n2, n3, n2 - (n4 >> 1), n3 + n6 * (n4 >> 1), n2 + (n4 >> 1), n3 + n6 * (n4 >> 1));
        } else {
            b.a(graphics, n2, n3, n2 - n6 * (n4 >> 1), n3 - (n4 >> 1), n2 - n6 * (n4 >> 1), n3 + (n4 >> 1));
        }
        graphics.setColor(n5);
        if (bl) {
            b.a(graphics, n2, n3 + n6, n2 - (n4 >> 1) + 2, n3 + n6 * (n4 >> 1) - n6, n2 + (n4 >> 1) - 2, n3 + n6 * (n4 >> 1) - n6);
            return;
        }
        b.a(graphics, n2 - n6, n3, n2 - n6 * (n4 >> 1) + n6, n3 - (n4 >> 1) + 2, n2 - n6 * (n4 >> 1) + n6, n3 + (n4 >> 1) - 2);
    }

    private static void f() {
        a = true;
        b.a(aq, null, 0, 0, 3);
        int n2 = b.a(32, P) / 2;
        int n3 = b.a(32, Q) / 3;
        ar = T + n2;
        as = S + n3;
        if ((S + as) % 2 != 0) {
            ++as;
        }
        at = ay - ar / 2;
        if (e[Z] == 4 || Z == p) {
            au = h - as / 2;
        } else if (Z == l || Z == o) {
            au = i - as / 2;
        }
        if (a[0] && Z == p) {
            au = ax * 80 / 100;
        }
    }

    private static void d(Graphics graphics) {
        if (m) {
            graphics.setColor(d);
            if (a[0]) {
                graphics.setColor(0xFF7F00);
            }
            if (!p && aA == 27) {
                graphics.setColor(14588928);
                graphics.drawRect(at - 2, au - 2, ar + 3, as + 4);
                graphics.drawRect(at - 1, au - 1, ar + 1, as + 2);
                graphics.setColor(5767410);
            }
            R = 0;
            graphics.fillRect(at, au, ar, as + 1);
            b.a(aq, graphics, ay, au + (as >> 1), 3);
        }
    }

    private static void e(Graphics graphics) {
        int n2 = ax - 2;
        int n3 = e;
        int n4 = aw - f;
        if (i) {
            return;
        }
        a = (byte)(a | 1);
        if (((a = (byte)(a | 2)) & 1) != 0) {
            b.a(graphics, b[9], n3, n2, 36);
        }
        if ((a & 2) != 0) {
            b.a(graphics, b[8], n4, n2, 40);
        }
    }

    private static void a(boolean bl, boolean bl2) {
        if (b != null) {
            a.removeCommand(b);
        }
        if (a != null) {
            a.removeCommand(a);
        }
        if (bl) {
            a.addCommand(a);
        }
        if (bl2) {
            a.addCommand(b);
        }
    }

    private static void g() {
        if (b != null) {
            a.removeCommand(b);
            b = null;
        }
        if (a != null) {
            a.removeCommand(a);
            a = null;
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl) {
        if (n3 + n5 > ax) {
            n5 = ax - n3;
        }
        if (n2 + n4 > aw) {
            n4 = aw - n2;
        }
        int n8 = n6 >> 16;
        int n9 = n6 >> 8 & 0xFF;
        int n10 = n6 & 0xFF;
        int n11 = n7 >> 16;
        int n12 = n7 >> 8 & 0xFF;
        int n13 = n7 & 0xFF;
        int n14 = n11 - n8;
        int n15 = n12 - n9;
        int n16 = n13 - n10;
        int n17 = n8;
        int n18 = n9;
        int n19 = n10;
        int n20 = 0;
        for (int i2 = n3; i2 < n3 + n5; ++i2) {
            if (bl) {
                if (i2 < n5 / 2) {
                    n20 = i2;
                } else if (i2 == n5 / 2) {
                    n17 = n11;
                    n18 = n12;
                    n19 = n13;
                    n20 = 0;
                } else {
                    n20 = n5 / 2 - i2;
                }
                graphics.setColor(n17 + n14 * n20 / (ax / 2), n18 + n15 * n20 / (ax / 2), n19 + n16 * n20 / (ax / 2));
            } else {
                int n21 = n8 + (i2 - n3) * n14 / n5;
                int n22 = n9 + (i2 - n3) * n15 / n5;
                int n23 = n10 + (i2 - n3) * n16 / n5;
                graphics.setColor(n21, n22, n23);
            }
            graphics.drawLine(n2, i2, n2 + n4, i2);
        }
    }

    private static Image a(byte[] byArray, int n2, int n3, int n4, int n5) {
        long l2;
        int n6;
        int n7 = 0;
        for (int i2 = n2; n7 == 0 && i2 < n2 + n3; ++i2) {
            if ((byArray[i2] & 0xFF) != 80 || (byArray[i2 + 1] & 0xFF) != 76 || (byArray[i2 + 2] & 0xFF) != 84 || (byArray[i2 + 3] & 0xFF) != 69) continue;
            n7 = i2;
        }
        int n8 = (byArray[n7 - 4] << 24 & 0xFF000000) + (byArray[n7 - 3] << 16 & 0xFF0000) + (byArray[n7 - 2] << 8 & 0xFF00) + (byArray[n7 - 1] << 0 & 0xFF);
        byArray[n7 + 4 + 3 * n4] = (byte)((n5 & 0xFF0000) >> 16);
        byArray[n7 + 4 + 3 * n4 + 1] = (byte)((n5 & 0xFF00) >> 8);
        byArray[n7 + 4 + 3 * n4 + 2] = (byte)(n5 & 0xFF);
        byte[] byArray2 = new byte[n8 + 4];
        System.arraycopy(byArray, n7, byArray2, 0, n8 + 4);
        long[] lArray = new long[256];
        for (n6 = 0; n6 < 256; ++n6) {
            l2 = n6;
            for (int i3 = 0; i3 < 8; ++i3) {
                if ((l2 & 1L) == 1L) {
                    l2 = 0xEDB88320L ^ l2 >> 1;
                    continue;
                }
                l2 >>= 1;
            }
            lArray[n6] = l2;
        }
        l2 = 0xFFFFFFFFL;
        for (n6 = 0; n6 < byArray2.length; ++n6) {
            l2 = lArray[(int)(l2 ^ (long)byArray2[n6]) & 0xFF] ^ l2 >> 8;
        }
        byArray[n7 + 4 + n8] = (byte)(((l2 ^= 0xFFFFFFFFL) & 0xFFFFFFFFFF000000L) >> 24);
        byArray[n7 + 4 + n8 + 1] = (byte)((l2 & 0xFF0000L) >> 16);
        byArray[n7 + 4 + n8 + 2] = (byte)((l2 & 0xFF00L) >> 8);
        byArray[n7 + 4 + n8 + 3] = (byte)((l2 & 0xFFL) >> 0);
        System.gc();
        return b.a(byArray, n2, n3);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (n4 > n5) {
            n4 = n5;
        }
        int n6 = (aw - n3) / 2;
        graphics.setColor(0xFFFFFF);
        graphics.drawRect(n6, n2, n3, 6);
        int n7 = (n3 - 2 - 2) * n4 / n5 + 1;
        graphics.setColor(0xFF0000);
        graphics.fillRect(n6 + 1 + 1, n2 + 1 + 1, n7, 3);
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7) {
        graphics.fillTriangle(n2, n3, n4, n5, n6, n7);
    }

    private static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7) {
        graphics.drawRegion(image, n2, n3, n4, n5, 0, n6, n7, 20);
    }

    private static void a(Graphics graphics, Image image, int n2, int n3, int n4) {
        graphics.drawImage(image, n2, n3, n4);
    }

    private static void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        n2 = Math.max(n2, 0);
        n3 = Math.max(n3, 0);
        n4 = Math.min(n4, aw);
        n5 = Math.min(n5, ax);
        graphics.setClip(n2, n3, n4, n5);
    }

    public final void run() {
    }

    private static void h() {
        f = true;
        g = true;
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)"igp19", (boolean)false);
        }
        catch (Exception exception) {
            try {
                recordStore = RecordStore.openRecordStore((String)"igp19", (boolean)true);
            }
            catch (Exception exception2) {}
        }
        try {
            if (recordStore != null) {
                recordStore.closeRecordStore();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static boolean c() {
        if (k) {
            if (g) {
                return f;
            }
            try {
                RecordStore recordStore = null;
                recordStore = RecordStore.openRecordStore((String)"igp19", (boolean)false);
                recordStore.closeRecordStore();
                f = true;
            }
            catch (Exception exception) {}
            g = true;
        }
        return f;
    }

    private static void i() {
        if (c != null && c.length() > 0) {
            String string = c;
            c = null;
            new StringBuffer().append("urlPlatformRequest = ").append(string);
            try {
                String string2 = string;
                a.platformRequest(string2);
                Thread.sleep(200L);
            }
            catch (Exception exception) {}
            X = !q ? 1 : 4;
            a.notifyDestroyed();
        }
    }

    public static boolean a(Graphics graphics, Image image, int n2, int n3, int n4) {
        if (b.c()) {
            return false;
        }
        if (!k || image == null || graphics == null) {
            return false;
        }
        if (System.currentTimeMillis() - a > 800L) {
            h = !h;
            a = System.currentTimeMillis();
        }
        if (h) {
            b.a(graphics, image, n2, n3, n4);
            return true;
        }
        return true;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (i) {
            if (command == a) {
                b.a(25);
                return;
            }
            if (command == b) {
                b.a(26);
            }
        }
    }

    private static final String a(String string) {
        return a.getAppProperty(string);
    }

    private static InputStream a(String string) {
        return "a".getClass().getResourceAsStream(string);
    }

    private static void j() {
        int n2;
        int n3;
        int n4;
        int n5 = aw;
        try {
            n4 = aw - 3 * b[5].getWidth();
            if (aw > ax) {
                n4 -= b[5].getWidth() / 2;
            }
            n3 = (aw >> 1) - (n4 >> 1);
            n2 = aw * 1 / 100;
            int n6 = n3 + n2;
            int n7 = n6 + a[ad][0].getWidth() + n2;
            n5 = n3 + n4 - n7;
        }
        catch (Exception exception) {}
        try {
            for (n4 = 0; n4 < f.length; ++n4) {
                block12: {
                    int n8;
                    block10: {
                        block11: {
                            block9: {
                                if (f[n4] == null || n4 != s && n4 != u && n4 != y && n4 != r && n4 >= q && (n4 < D || n4 >= F + d.length)) continue;
                                n3 = aw;
                                n2 = 3;
                                if (!(c.length > 1 && n4 >= D && n4 < D + c.length || d.length > 1 && n4 >= F && n4 < F + d.length) && n4 != r) break block9;
                                n8 = n5;
                                break block10;
                            }
                            if (n4 != s && n4 != u && n4 != y) break block11;
                            n2 = 2;
                            n3 = aw - b[9].getWidth() * 2;
                            n8 = n3 - 8;
                            break block10;
                        }
                        if (n4 != q - 1) break block12;
                        n8 = c[o] != null ? c[o].getWidth() >> 1 : aw;
                    }
                    n3 = n8;
                }
                b.f[n4] = b.a(f[n4], n3, n2, true);
                b.f[n4] = b.c(f[n4]);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static String a(String string, int n2, int n3, boolean bl) {
        String string2 = "";
        int n4 = 0;
        int n5 = 0;
        if (bl) {
            string = b.b(string);
        }
        short[] sArray = b.a(string, n2, bl);
        for (int i2 = 0; i2 < sArray[0]; ++i2) {
            if (n4 != 0) {
                string2 = string2.trim();
                if (++n5 >= n3) break;
                string2 = string2 + "\n";
            }
            string2 = string2 + string.substring(n4, sArray[(i2 << 1) + 1]);
            n4 = sArray[(i2 << 1) + 1];
            if (string.length() == n4 || string.charAt(sArray[(i2 << 1) + 1]) != '\n') continue;
            ++n4;
        }
        return string2;
    }

    private static short[] a(String string, int n2, boolean bl) {
        int n3 = string.length();
        int n4 = 0;
        int n5 = 1;
        int n6 = 0;
        int n7 = 0;
        boolean bl2 = false;
        int n8 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n9;
            int n10;
            char c2 = string.charAt(i2);
            if (c2 == ' ') {
                n4 = (short)(n4 + b.a(c2, P));
                n7 = n6;
                n6 = i2;
                bl2 = true;
                n8 = 0;
                if (n6 == n3 - 2 && n4 + b.a(string.charAt(n6 + 1), P) > n2) {
                    n6 = n7;
                    int n11 = n5;
                    n5 = (short)(n5 + 1);
                    b.b[n11] = (short)(n6 + 1);
                    int n12 = n5;
                    n5 = (short)(n5 + 1);
                    b.b[n12] = (short)(n4 - 0);
                    n4 = 0;
                }
                if (n4 <= n2) continue;
                bl2 = false;
                for (n10 = (int)n6; n10 >= 0 && string.charAt(n10) == ' '; --n10) {
                    n4 = (short)(n4 - b.a(32, P));
                }
                n9 = 0;
                while (n6 < n3 && string.charAt(n6) == ' ') {
                    n6 = (short)(n6 + 1);
                    ++n9;
                }
                if (n9 == 1 && i2 == n3 - 2) {
                    n6 = n7;
                } else {
                    short s = (short)(n6 - 1);
                    n6 = s;
                    i2 = s;
                }
                int n13 = n5;
                n5 = (short)(n5 + 1);
                b.b[n13] = (short)(n6 + 1);
                int n14 = n5;
                n5 = (short)(n5 + 1);
                b.b[n14] = (short)(n4 - 0);
                n4 = 0;
                continue;
            }
            if (c2 == '|') {
                if (!bl) break;
                n4 = (short)(n4 + b.a(c2, P));
                n6 = (short)i2;
                bl2 = true;
                n8 = 0;
                if (n4 <= n2) continue;
                bl2 = false;
                for (n10 = (int)n6; n10 >= 0 && string.charAt(n10) == ' '; --n10) {
                    n4 = (short)(n4 - b.a(32, P));
                }
                while (n6 < n3 && string.charAt(n6) == ' ') {
                    n6 = (short)(n6 + 1);
                }
                n6 = n6 - 1;
                i2 = n6;
                int n15 = n5;
                n5 = (short)(n5 + 1);
                b.b[n15] = (short)(n6 + 1);
                int n16 = n5;
                n5 = (short)(n5 + 1);
                b.b[n16] = (short)(n4 - 0);
                n4 = 0;
                continue;
            }
            if (c2 == '\n') {
                int n17 = n5;
                n5 = (short)(n5 + 1);
                b.b[n17] = (short)i2;
                int n18 = n5;
                n5 = (short)(n5 + 1);
                b.b[n18] = n4;
                n4 = 0;
                n8 = 0;
                continue;
            }
            n10 = b.a(c2, P) + j;
            n8 = (short)(n8 + n10);
            short s = (short)(n4 + n10);
            n4 = s;
            if (s <= n2 || !bl2) continue;
            bl2 = false;
            for (n9 = n6; n9 >= 0 && string.charAt(n9) == ' '; --n9) {
                n4 = (short)(n4 - b.a(32, Q));
            }
            int n19 = n5;
            n5 = (short)(n5 + 1);
            b.b[n19] = (short)(n6 + 1);
            int n20 = n5;
            n5 = (short)(n5 + 1);
            b.b[n20] = (short)(n4 - n8);
            n4 = 0;
            i2 = n6;
        }
        if (n4 != 0) {
            int n21 = n5;
            n5 = (short)(n5 + 1);
            b.b[n21] = (short)n3;
            int n22 = n5;
            n5 = (short)(n5 + 1);
            b.b[n22] = n4;
        }
        b.b[0] = (short)(n5 / 2);
        return b;
    }

    private static String b(String string) {
        String string2 = "";
        char[] cArray = string.toCharArray();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (cArray[i2] == '\uff0c' || cArray[i2] == '\uff01' || cArray[i2] == '\uff1f' || cArray[i2] == '\uff1b' || cArray[i2] == '\uff1a') {
                string2 = string2 + cArray[i2];
                string2 = string2 + '|';
                continue;
            }
            string2 = cArray[i2] == '\b' ? string2 + '|' : (cArray[i2] == '\n' ? string2 + ' ' : string2 + cArray[i2]);
        }
        if (a[av].equals("ZH-TW") && string2.indexOf(124) == -1 && string2.indexOf(32) == -1 && string2.length() > 5) {
            string2 = string2.substring(0, string2.length() >> 1) + "|" + string2.substring(string2.length() >> 1, string2.length());
        }
        return string2;
    }

    private static String c(String string) {
        String string2 = "";
        char[] cArray = string.toCharArray();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (cArray[i2] == '|') continue;
            string2 = string2 + cArray[i2];
        }
        return string2;
    }

    static {
        d = 13568256;
        e = 2;
        f = 2;
        j = 0;
        a = new boolean[1];
        a = new int[1];
        a = -1;
        b = 8;
        J = 14;
        N = 0;
        O = 1;
        P = 2;
        Q = 3;
        b = new String[]{"URL-WN", "URL-BS", "URL"};
        a = new String[0];
        f = false;
        g = false;
        a = 0L;
        h = true;
        i = false;
        a = null;
        a = null;
        j = false;
        g = null;
        k = false;
        l = false;
        an = -1;
        ao = 0;
        j = "";
        aA = 0;
        o = false;
        p = false;
        aB = -1;
        aC = -1;
        a = new Hashtable();
        q = false;
        aD = 0;
        b = new short[50];
    }
}

