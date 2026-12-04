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

public final class b implements Runnable, CommandListener {
   public static String a = "2.1";
   public static String b;
   private static String d = "";
   private static int c = 0;
   public static String c;
   private static Font a;
   private static int d = 13568256;
   private static int e = 2;
   private static int f = 2;
   private static int g;
   private static int h;
   private static int i;
   private static int j = 0;
   private static boolean[] a = new boolean[1];
   private static int[] a = new int[1];
   private static int k;
   public static int a = -1;
   public static int b = 8;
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
   private static int J = 14;
   private static int K;
   private static int[] b;
   private static byte[][] a;
   private static int L;
   private static byte[] a;
   private static int M;
   private static int N = 0;
   private static int O = 1;
   private static int P = 2;
   private static int Q = 3;
   private static Image[] a;
   private static int R;
   private static int[] c;
   private static int S;
   private static int T;
   private static boolean a;
   private static final String[] b = new String[]{"URL-WN", "URL-BS", "URL"};
   private static String e;
   private static boolean b;
   private static boolean c;
   public static String[] a = new String[0];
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
   private static boolean f = false;
   private static boolean g = false;
   private static long a = 0L;
   private static boolean h = true;
   static MIDlet a;
   private static Canvas a;
   private static String f;
   private static boolean i = false;
   private static CommandListener a = null;
   public static b a = null;
   private static boolean j = false;
   private static String g = null;
   private static boolean k = false;
   private static boolean l = false;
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
   private static int an = -1;
   private static String[] g;
   private static int[] e;
   private static boolean[] b;
   private static int ao = 0;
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
   private static String j = "";
   private static String k;
   private static int aw;
   private static int ax;
   private static int ay;
   private static int az;
   private static Command a;
   private static Command b;
   private static int aA = 0;
   private static boolean o = false;
   private static boolean p = false;
   private static int aB = -1;
   private static int aC = -1;
   private static Hashtable a = new Hashtable();
   private static boolean q = false;
   private static int aD = 0;
   private static short[] b = new short[50];

   private static boolean b() {
      b();

      try {
         InputStream var0 = null;
         K = (var0 = a("/dataIGP")).read() & 0xFF;
         K = K + ((var0.read() & 0xFF) << 8);
         b = new int[K];

         for (int var1 = 0; var1 < K; var1++) {
            b[var1] = var0.read() & 0xFF;
            b[var1] = b[var1] + ((var0.read() & 0xFF) << 8);
            b[var1] = b[var1] + ((var0.read() & 0xFF) << 16);
            b[var1] = b[var1] + ((var0.read() & 0xFF) << 24);
         }

         var0.close();
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   private static void b() {
      b = null;
      a = (byte[][])null;
      K = 0;
      System.gc();
   }

   private static byte[] a(int var0) {
      if (var0 >= 0 && var0 < K - 1) {
         int var1;
         if ((var1 = b[var0 + 1] - b[var0]) == 0) {
            return null;
         }

         if (a != null) {
            return a[var0];
         }

         byte[] var2 = null;

         try {
            InputStream var3 = null;
            (var3 = a("/dataIGP")).skip(2 + 4 * K + b[var0]);
            int var4 = (var2 = new byte[var1]).length;

            while (var4 > 0) {
               var4 -= var3.read(var2);
            }

            var3.close();
         } catch (Exception var5) {
         }

         return var2;
      } else {
         return null;
      }
   }

   private static int a(byte[] var0) {
      return (var0[L++] & 0xFF) + ((var0[L++] & 0xFF) << 8);
   }

   private static byte[] a(byte[] var0) {
      int var1;
      byte[] var2 = new byte[var1 = a(var0)];
      System.arraycopy(var0, L, var2, 0, var1);
      L += var1;
      return var2;
   }

   private static Image a(byte[] var0) {
      byte[] var1;
      return Image.createImage(var1 = a(var0), 0, var1.length);
   }

   private static Image a(byte[] var0, int var1, int var2) {
      return Image.createImage(var0, var1, var2);
   }

   private static String a(int var0) {
      return "" + f[var0];
   }

   private static int a(int var0, int var1) {
      if (aD != 0) {
         if (var1 != N && var1 != O) {
            return a[var0 * 6 + var1] & 0xFF;
         }

         int var2 = a[var0 * 6 + var1] & 255;
         int var3 = a[var0 * 6 + var1 + 1] & 255;
         int var4 = 0;
         return (var4 = 0 | (var3 & 0xFF) << 8) | var2 & 0xFF;
      } else {
         return a[(var0 << 2) + var1] & 0xFF;
      }
   }

   private static void a(int var0, Graphics var1, int var2, int var3, int var4) {
      a(a(var0), var1, aw, var2, var3, var4);
   }

   private static void a(String var0, Graphics var1, int var2, int var3, int var4, int var5) {
      a(var0, var1, var3, var4, var5);
   }

   private static void a(String var0, Graphics var1, int var2, int var3, int var4) {
      String var5 = var0;
      c[0] = 0;
      T = 0;
      int var6 = 0;
      boolean var9 = false;
      boolean var10 = false;
      int var11 = var5.length();
      byte var12 = 0;
      if (aw <= 176 && e[Z] == 4) {
         var12 += 2;
      }

      for (int var8 = 0; var8 < var11; var8++) {
         char var7;
         if ((var7 = var5.charAt(var8)) != '\n' || var6 >= 10) {
            if (var7 != '\\' || var5.charAt(++var8) != 'N') {
               if (var7 != 0 && var7 != 1) {
                  c[var6] = c[var6] + a(var7, P) + j;
               }
               continue;
            }
         }

         c[var6] = c[var6] - j;
         if (c[var6] > T) {
            T = c[var6];
         }

         c[++var6] = 0;
      }

      c[var6] = c[var6] - j;
      if (c[var6] > T) {
         T = c[var6];
      }

      S = (var6 + 1) * M + var6 * (0 + var12);
      if (a) {
         a = false;
      } else {
         var3 += (0 + var12) * var6 / 2;
         var6 = 0;
         if ((var4 & 32) != 0) {
            var3 -= S;
         } else if ((var4 & 2) != 0) {
            var3 -= S >> 1;
         }

         int var13 = var2;
         var9 = true;
         var10 = false;
         b(var1, 0, 0, aw, ax);

         for (int var18 = 0; var18 < var11; var18++) {
            char var17 = var5.charAt(var18);
            if (var9) {
               var13 = var2;
               if ((var4 & 8) != 0) {
                  var13 -= c[var6];
               } else if ((var4 & 1) != 0) {
                  var13 -= c[var6] >> 1;
               }

               var9 = false;
            }

            label82:
            if (var17 != '\n' || var6 >= 10) {
               if (var17 == '\\') {
                  if (var5.charAt(++var18) == 'N') {
                     break label82;
                  }
               }

               if (var10) {
                  var10 = false;
                  char var14;
                  if ((var14 = var5.charAt(var18 - 2)) == ' ') {
                     var13 -= a(var14, P) + j >> 1;
                  }

                  if (var17 == ' ') {
                     var13 += a(var17, P) + j >> 1;
                     continue;
                  }
               }

               b(var1, var13, var3, a(var17, P), a(var17, Q));
               a(var1, a[R], a(var17, N), a(var17, O), a(var17, P), a(var17, Q), var13, var3);
               var13 += a(var17, P) + j;
               continue;
            }

            var3 += M + 0 + var12 - 1;
            var6++;
            var9 = true;
            var10 = true;
         }

         b(var1, 0, 0, aw, ax);
         R = 1;
      }
   }

   public static void a(MIDlet var0, Canvas var1, int var2, int var3) {
      a(var0, var1, var2, var3, null);
   }

   private static void a(MIDlet var0, Canvas var1, int var2, int var3, CommandListener var4) {
      new StringBuffer()
         .append("initialize(midlet = ")
         .append(var0)
         .append(", game = ")
         .append(var1)
         .append(", screenWidth = ")
         .append(var2)
         .append(", screenHeight = ")
         .append(var3)
         .append(", cmdListener = ")
         .append(var4)
         .append(")");
      aw = var2;
      ax = var3;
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

      if (a == null) {
         if (var1 != null) {
            if (var4 != null) {
               i = true;
               if (a == null) {
                  a = new b();
               }

               a = var4;
            }

            a = var0;
            a = var1;
            c();
            String var5 = b;
            new StringBuffer().append(var5).append("");
         }
      }
   }

   private static boolean a(String var0, int var1) {
      if (var0 == null) {
         return (var1 & 1) == 0;
      }

      var0 = var0.trim();
      return ((var1 & 1) == 0 || var0.length() != 0)
         && ((var1 & 2) == 0 || var0.toUpperCase().compareTo("DEL") != 0)
         && ((var1 & 4) == 0 || var0.toUpperCase().compareTo("NO") != 0 && var0.toUpperCase().compareTo("0") != 0);
   }

   private static String a(String var0, String var1, String var2) {
      String var3 = "";

      try {
         if (var2 != null && var0 != null && var1 != null) {
            int var4 = var0.indexOf(var1 + "=");
            var2 = var2.trim();
            if (var4 >= 0 && var2.length() > 0) {
               var4 += var1.length() + 1;
               int var5;
               if ((var5 = var0.indexOf(";", var4)) < 0) {
                  var5 = var0.length();
               }

               if ((var3 = var0.substring(var4, var5).trim()).length() == 0 || var3.compareTo("0") == 0 || var3.toUpperCase().compareTo("NO") == 0) {
                  var3 = "";
               } else if (var3.toUpperCase().compareTo("DEL") != 0 && var1.compareTo("OP") != 0) {
                  int var6;
                  if ((var6 = var2.indexOf("XXXX")) >= 0) {
                     var3 = var2.substring(0, var6) + var3 + var2.substring(var6 + "XXXX".length());
                  } else {
                     var3 = var2;
                  }
               }
            }
         }
      } catch (Exception var7) {
         var3 = "";
      }

      return var3;
   }

   private static void a(int var0, String var1, int var2, String var3, String var4) {
      try {
         String var5 = null;
         if (c) {
            var5 = a(a(var3), var1, var4);
         } else {
            var5 = a("URL-" + var1);
         }

         if (a(var5, var2) && (var5.toUpperCase().compareTo("NO") != 0 || var5.toUpperCase().compareTo("0") != 0)) {
            b[var0] = true;
            g[var0] = var5;
            if (b[var0] && var0 != l) {
               ao++;
               e[var0] = 4;
               if (b) {
                  g[var0] = g[var0] + "&ctg=SC" + (ao < 10 ? "0" : "") + ao;
               }
            }
         }
      } catch (Exception var7) {
      }
   }

   private static void a(int var0, String[] var1, int var2, String var3) {
      int var4 = var1.length;
      a[var0] = new String[var4];
      a[var0] = new int[var4];
      b[var0] = new int[var4];
      int var5 = 0;
      if (!a[0]) {
         String var6 = "";
         if (c) {
            try {
               var3 = a(var3);
               if (var0 != 2) {
                  var6 = e;
               } else if (j.length() > 0 && b) {
                  var6 = j + "&ctg=XXXX";
               } else if (j.length() > 0) {
                  var6 = j;
               }
            } catch (Exception var11) {
            }
         }

         for (int var7 = 0; var7 < var1.length; var7++) {
            try {
               String var8 = "";
               if (var0 != 2 && var7 == var4 - 1) {
                  if (!c) {
                     var8 = a(b[var0]);
                  } else if (j.length() > 0) {
                     Object var9 = null;
                     var8 = a(a("IGP-CATEGORIES"), var1[var7], j + (b ? "&ctg=XXXX" : ""));
                  }
               } else if (c) {
                  if (var1[var7].compareTo("GLDT") == 0) {
                     var8 = a(var3, var1[var7], e);
                  } else if (var1[var7].compareTo("CATALOG") == 0) {
                     var8 = j;
                  } else {
                     var8 = a(var3, var1[var7], var6);
                  }
               } else {
                  var8 = a(b[var0] + "-" + var1[var7]);
               }

               if (a(var8, 7)) {
                  a[var0][var5] = var8;
                  a[var0][var5++] = var7;
                  int var12 = var2 - (var1.length - 1) + var7;
                  b[var0][var7] = var12;
               }
            } catch (Exception var10) {
            }
         }

         if (var5 > 0) {
            b[m + var0] = true;
            d[var0] = var5;
         }
      }
   }

   private static String[] a(byte[] var0) {
      String[] var1 = new String[a(var0)];

      for (int var2 = 0; var2 < var1.length; var2++) {
         int var3 = a(var0);
         var1[var2] = new String(var0, L, var3);
         L += var3;
      }

      return var1;
   }

   private static void a(String[] var0) {
      int var1 = (var0.length - 1 > 0 ? var0.length - 1 : 0) + 4;
      q = ++var1;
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
      C = B + 1;
      int var2 = C;
      if (c.length > 1) {
         D = var2 + 1;
         E = D + (c.length - 1);
      } else {
         E = var2 + 1;
      }

      var2 = E;
      if (d.length > 1) {
         F = var2 + 1;
         G = F + (d.length - 1);
      } else {
         G = var2 + 1;
      }

      var2 = G;
      H = G + 1;
      var2 = H;
      I = H + 1;
   }

   private static void c() {
      String[] var0;
      try {
         if (!b()) {
            k = false;
            return;
         }

         byte[] var2;
         a(var2 = a(0));
         int var3 = a(var2);
         L += var3;
         a = a(var2);
         var0 = a(var2);
         c = a(var2);
         d = a(var2);
         e = a(var2);

         for (int var4 = 0; var4 < a.length; var4++) {
            a[var4] = a(var2) == 1;
         }

         try {
            int var15 = a(var2);
            d = new String(var2, L, var15);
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
         } catch (Exception var8) {
            k = false;
         }

         b();
      } catch (Exception var9) {
         k = false;
         return;
      }

      a(var0);
      U = var0.length;
      d = new Image[U];
      V = U + 1 + 1 + 1 + 1 + (a[0] ? 1 : 0);

      for (int var1 = 0; var1 < a.length; var1++) {
         if (a[var1]) {
            a[var1] = ++b;
         } else {
            a[var1] = --a;
         }
      }

      k = ++b;
      g = new String[V];
      b = new boolean[V];
      e = new int[V];

      for (int var10 = 0; var10 < b.length; var10++) {
         b[var10] = false;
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
         e = a("URL-TEMPLATE-GAME").trim();
         c = true;
         if (e.indexOf("ingameads.gameloft.com/redir") != -1) {
            b = true;
         }
      } catch (Exception var7) {
      }

      for (int var11 = 0; var11 < U; var11++) {
         a(var11, var0[var11], 7, "IGP-PROMOS", e);
      }

      Object var12 = null;

      try {
         if (a((String)(var12 = a("URL-OPERATOR").trim()), 7)) {
            j = (String)var12;
         }

         h = a("URL-PT");
      } catch (Exception var6) {
      }

      if (!a[0]) {
         if (c) {
            if (a(j, 7)) {
               a(U, "PROMO", 7, "IGP-CATEGORIES", j + (b ? "&ctg=XXXX" : ""));
            }
         } else {
            String var14;
            if ((var14 = a("URL-PROMO")) != null && a(a("URL-PROMO"), 7)) {
               g[l] = var14;
               b[l] = true;
               e[l] = 5;
            }
         }
      }

      a(0, c, E, "IGP-WN");
      a(1, d, G, "IGP-BS");
      if (!a[0]) {
         if (c) {
            if (a(a(a("IGP-CATEGORIES"), "OP", j), 7)) {
               if (a(j, 7)) {
                  b[o] = true;
               }

               g[o] = j;
            }
         } else if (a(j, 7)) {
            g[o] = j;
            b[o] = true;
         }

         if (b[o] && b) {
            g[o] = g[o] + "&ctg=CCTL";
         }
      }

      if (a[0]) {
         try {
            if (a(j, 7)) {
               g[p] = j;
               b[p] = true;
            }
         } catch (Exception var5) {
         }
      }

      an = b();
      if (an > 0) {
         k = true;
      }

      new StringBuffer().append("isAvailable = ").append(k);
   }

   public static int a() {
      if (!k) {
         return -1;
      } else {
         return b() > 0 ? 0 : -1;
      }
   }

   public static void a(String var0, int var1) {
      new StringBuffer().append("enterIGP(loadingMsg = ").append(var0).append(", appLanguage = ").append(var1).append(" (").append(a[var1]).append(")");
      q = false;
      b(var0, var1);
      ac = 4;
      h();
      Z = c();
      if (i) {
         a.setCommandListener(a);
      }
   }

   public static void a() {
      q = true;
      if (a()) {
         X = 7;
         c = k;
      }
   }

   public static boolean a() {
      boolean var0 = false;

      for (int var1 = 0; var1 < a.length; var1++) {
         if (a[var1].equals("SP")) {
            var0 = true;
         }
      }

      if (!var0) {
         return false;
      }

      try {
         String var6;
         if ((var6 = a("IGP-CATEGORIES")) == null || var6.indexOf("ZVIP") == -1) {
            k = a("URL-ZVIP");
            if (k == null) {
               return false;
            }

            l = true;
            return true;
         }

         int var2;
         int var3;
         if ((var3 = (var2 = var6.indexOf("ZVIP") + "ZVIP".length() + 1) + "ZVIP".length()) >= var6.length()) {
            return false;
         }

         if (!var6.substring(var2, var3).equals("ZVIP")) {
            return false;
         }

         k = j;
         if (b) {
            k = k + "&ctg=XXXX";
            int var4;
            if ((var4 = k.indexOf("XXXX")) >= 0) {
               k = k.substring(0, var4) + "ZVIP" + k.substring(var4 + "XXXX".length());
            }

            if (k.length() == 0) {
               return false;
            }
         }
      } catch (Exception var5) {
         return false;
      }

      l = true;
      return true;
   }

   private static void b(String var0, int var1) {
      if (var1 >= 0 && var1 < a.length) {
         av = var1 <= a.length ? var1 : 0;
         i = var0;
         ab = -1;
         X = 0;
         aa = -1;
         Z = 0;
         ag = 0;
         ah = 0;
         c = new int[10];
         j = true;
         a = Font.getFont(0, 0, 8);
         a = 0;
         b = 0;
      }
   }

   private static int b() {
      int var0 = 0;

      for (int var1 = 0; var1 < b.length; var1++) {
         if (b[var1]) {
            var0++;
         }
      }

      return var0;
   }

   private static int a(int var0) {
      if (e[var0] == 4) {
         return e[var0];
      } else if (var0 == l) {
         return 5;
      } else if (var0 == m) {
         return 6;
      } else if (var0 == n) {
         return 7;
      } else if (var0 == o) {
         return 8;
      } else {
         return var0 == p ? a[0] : -1;
      }
   }

   private static int c() {
      for (int var0 = 0; var0 < b.length; var0++) {
         if (b[var0]) {
            return var0;
         }
      }

      return -1;
   }

   private static void d() {
      if (h != null) {
         int var0;
         if ((var0 = h.length()) <= 0) {
            h = null;
         } else {
            boolean var1 = false;
            int var2 = 0;
            int var3 = 0;
            int var4 = 0;
            int var5 = 1;
            String var6 = "";
            h = h.toUpperCase();

            for (int var7 = 0; var7 < var0; var7++) {
               char var8;
               if (((var8 = h.charAt(var7)) < ' ' || var8 > 'z') && var8 != 130 && var8 != '\n') {
                  var6 = null;
                  break;
               }

               if (var8 == '\n') {
                  var1 = true;
               } else if (var7 < var0 - 1 && var8 == '\\' && (h.charAt(var7 + 1) == 'n' || h.charAt(var7 + 1) == 'N')) {
                  var1 = true;
                  var7++;
               }

               if (var1) {
                  if (var6.length() > 0) {
                     if (++var5 == 3) {
                        var6 = null;
                        break;
                     }

                     var6 = var6 + '\n';
                     var3 = 0;
                  } else {
                     var6 = var6 + "";
                  }

                  var1 = false;
               } else {
                  var6 = var6 + var8;
                  var3 += a(var8, P);
                  if (var8 == ' ') {
                     var2 = var6.length() - 1;
                     var4 = var3;
                  }
               }

               if (var3 >= aw) {
                  if (var5 >= 3) {
                     var6 = null;
                     break;
                  }

                  if (var2 == var7) {
                     var6 = var6 + "\n";
                     var3 = 0;
                  } else {
                     if (var2 == 0) {
                        var6 = null;
                        break;
                     }

                     var6 = var6.substring(0, var2) + "\n" + var6.substring(var2 + 1, var6.length());
                     var3 -= var4;
                  }

                  var5++;
               }
            }

            if (var6 != null && !a(var6, 7)) {
               var6 = null;
            }

            h = var6;
         }
      }
   }

   private static void a(int var0) {
      byte[] var1 = null;
      L = 0;
      switch (var0) {
         case -1:
            b = new Image[J];
            c = new Image[V];
            a = new Image[3][];
            a[0] = new Image[c.length];
            a[1] = new Image[d.length];
            a[2] = new Image[e.length];
            return;
         case 0:
            b();
            return;
         case 1:
            var1 = a(var0);

            for (int var3 = 0; var3 < av; var3++) {
               int var2 = a(var1);
               L += var2;
            }

            a(var1);
            int var24;
            f = new String[var24 = a(var1)];
            byte[] var25 = new byte[var24];
            System.arraycopy(var1, L, var25, 0, var24);
            L += var24;
            a(var1);
            int var4;
            a = new short[var4 = var1[L++] & 0xFF | (var1[L++] & 255) << 8];

            for (int var26 = 0; var26 < var4 - 1; var26++) {
               a[var26] = (short)((var1[L++] & 255) + ((var1[L++] & 255) << 8));
            }

            a[var4 - 1] = (short)var24;

            for (int var27 = 0; var27 < var4; var27++) {
               int var29 = var27 == 0 ? 0 : a[var27 - 1] & 65535;
               int var30;
               if ((var30 = (a[var27] & '\uffff') - var29) != 0) {
                  try {
                     f[var27] = new String(var25, var29, var30, "UTF-8");
                  } catch (Exception var15) {
                  }
               }
            }

            if (i) {
               a = new Command(a(w), 4, 1);
               b = new Command(a(x), 2, 1);
               a(true, true);
               return;
            }
            break;
         case 2:
            a = new Image[3];
            byte[] var5 = new byte[(var1 = a(var0)).length];
            System.arraycopy(var1, 0, var5, 0, var1.length);
            int var28 = a(var1);
            L = 0;
            a[0] = a(var1);
            a[1] = a(var5, 2, var28, 1, 46319);
            a[2] = a(var5, 2, var28, 1, 16711680);
            int var7 = a(var1);
            a = new byte[(a(var1) + 1) * (4 + aD)];
            int var9 = var7 / (6 + aD);

            for (int var33 = 0; var33 < var9; var33++) {
               int var10 = a(var1) * (4 + aD);
               System.arraycopy(var1, L, a, var10, 4 + aD);
               L = L + 4 + aD;
            }

            M = a[32 * (4 + aD) + Q];
            j = M == 13 ? 0 : -1;
            d();
            return;
         case 3:
            var1 = a(var0);

            for (int var32 = 0; var32 < J; var32++) {
               if (var32 != 13 && var32 != 12) {
                  b[var32] = a(var1);
               }
            }

            if (d != null) {
               b[8] = d;
               b[9] = c;
            }

            if (i != null) {
               b[4] = g;
               b[5] = i;
               b[6] = h;
               b[7] = j;
            }

            if (e != null) {
               b[13] = f;
               b[12] = e;
            }

            if (k != null) {
               b[10] = k;
            }

            if (k != null) {
               b[10] = k;
               return;
            }
            break;
         case 4:
            var1 = a(var0);
            L = 0;

            for (int var31 = 0; var31 <= Z; var31++) {
               if (var31 == Z) {
                  c[Z] = a(var1);
               } else {
                  int var6 = a(var1);
                  L += var6;
               }
            }

            return;
         case 5:
            byte[] var11 = a(var1 = a(var0));
            c[l] = a(var11, 0, var11.length);

            for (int var34 = 0; var34 < av; var34++) {
               a(var1);
            }

            a = a(var1);
            return;
         case 6:
         case 7:
            int var12 = (var0 == 6 ? c.length : d.length) - 1;
            int var13 = var0 == 6 ? 0 : 1;
            var1 = a(var0);

            int var14;
            for (var14 = 0; var14 < var12; var14++) {
               a[var13][var14] = a(var1);
            }

            a[var13][var14] = b[11];
            c[var0 == 6 ? m : n] = b[10];
            return;
         case 8:
            var1 = a(var0);
            c[o] = a(var1);
            if ((a[av].equals("JP") || a[av].equals("DOCOMO")) && b == null) {
               b = a(var1);
               return;
            }
            break;
         default:
            if (var0 == a[0]) {
               var1 = a(var0);
               c[p] = a(var1);
               return;
            }

            if (var0 == k) {
               b();
            }
      }
   }

   private static void b(boolean var0) {
      for (int var1 = 0; var1 < a.length; var1++) {
         if (a[var1] != null) {
            for (int var2 = 0; var2 < a[var1].length; var2++) {
               a[var1][var2] = null;
            }
         }
      }

      for (int var3 = 0; var3 < c.length; var3++) {
         c[var3] = null;
      }

      a = null;
      b = null;
      if (var0) {
         b();
         a = null;
         a = null;

         for (int var4 = 0; var4 < J; var4++) {
            b[var4] = null;
         }

         b = null;
         a = null;
         f = null;
         c = null;
         i = null;
         c = null;
         a = (Image[][])null;
         c = null;
         d = null;
         e = null;
         f = null;
         g = null;
         h = null;
         i = null;
         j = null;
         k = null;

         for (int var5 = 0; var5 < d.length; var5++) {
            d[var5] = null;
         }
      }

      System.gc();
   }

   public static void a(boolean var0) {
      if (!var0) {
         if (X == 5) {
            X = aa;
            ab = -1;
         }
      } else {
         if (X == 0 || X == 2) {
            aa = X;
            X = 5;
         }
      }
   }

   public static boolean a(int var0) {
      if (q) {
         return !l ? true : X == 4;
      }

      if (!k) {
         return true;
      }

      Y = var0;
      switch (X) {
         case 0:
            if (ab >= ac) {
               j();
               X = 1;
               e();
            } else {
               a(ab);
            }

            ab++;
            break;
         case 1:
            switch (Y) {
               case 21:
                  if (n && ah > 0) {
                     ah--;
                     if (ah - ag < 0) {
                        ag--;
                        return false;
                     }
                  }

                  return false;
               case 22:
               case 28:
               case 29:
               case 30:
               case 31:
               default:
                  return false;
               case 23:
                  if (an <= 1) {
                     return false;
                  }

                  if (Z == 0) {
                     Z = V - 1;
                  } else {
                     Z--;
                  }

                  while (!b[Z]) {
                     if (Z == 0) {
                        Z = V - 1;
                     } else {
                        Z--;
                     }
                  }

                  d = true;
               case 24:
                  if (an > 1) {
                     if (!d) {
                        if (Z == V - 1) {
                           Z = 0;
                        } else {
                           Z++;
                        }

                        while (!b[Z]) {
                           if (Z == V - 1) {
                              Z = 0;
                           } else {
                              Z++;
                           }
                        }

                        e = true;
                     }

                     ag = 0;
                     ah = 0;
                     e();
                  }

                  return false;
               case 25:
               case 27:
                  X = 6;
                  return false;
               case 26:
                  X = 4;
                  return false;
               case 32:
                  if (n && ah < ae - 1) {
                     ah++;
                     if (ah - ag >= af) {
                        ag++;
                        return false;
                     }
                  }

                  return false;
            }
         case 2:
            b(false);
            b();
            ab = a(Z);
            a(ab);
            b();
            j();
            X = 1;
            break;
         case 3:
            switch (Y) {
               case 25:
                  c = f;
                  return false;
               case 26:
                  X = 1;
                  f = null;
                  return false;
               default:
                  return false;
            }
         case 4:
            b(true);
            if (i) {
               a.setCommandListener(a);
               g();
            }

            j = false;
            return true;
         case 5:
         default:
            break;
         case 6:
            String var1 = null;
            var1 = g[Z];
            if (n) {
               var1 = a[ad][ah];
            }

            if (var1 != null && var1.length() > 0) {
               if (b) {
                  int var2;
                  if ((var2 = var1.indexOf("&lg=")) == -1) {
                     var1 = var1 + "&lg=" + a[av];
                  } else {
                     var1 = var1.substring(0, var2) + "&lg=" + a[av] + var1.substring(var2 + "&lg=".length() + 2);
                  }
               }

               c = var1;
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
      m = g[Z] != null && g[Z].length() > 0 && g[Z].compareTo("DEL") != 0;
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

   public static void a(Graphics var0) {
      if (k || q) {
         if (c != null) {
            i();
         } else if (!q) {
            Graphics var1 = var0;
            b(var0, 0, 0, aw, ax);
            b(var1, 0, 0, aw, ax);
            switch (X) {
               case 0:
                  var0.setColor(0);
                  var0.fillRect(0, 0, aw, ax);
                  a(var0, az, aw * 3 / 4, ab, ac);
                  if (i != null) {
                     if (i.trim().equals("")) {
                        return;
                     }

                     var0.setColor(16777215);
                     var0.setFont(a);
                     var0.drawString(i, ay, az - 5, 33);
                     return;
                  }
                  break;
               case 1:
                  b(var1);
                  if (System.currentTimeMillis() % 1000L > 500L || aA == 27 && !p) {
                     d(var0);
                     return;
                  }
                  break;
               case 2:
                  int var2 = a.getHeight();
                  var0.setColor(255);
                  var0.fillRect(0, az - var2 - 5, aw, var2 * 2);
                  int var3 = R;
                  R = 0;
                  a(I, var0, ay, az - var2, 65);
                  R = var3;
                  return;
               case 3:
                  b(var1);
                  int var4 = ax * 40 / 100;
                  int var5 = aw;
                  a(var0, 0, var4, var5, ax - var4 * 2, -220209185);
                  var0.setColor(39423);
                  var0.drawRect(0, var4, var5 - 1, ax - var4 * 2 - 1);
                  var0.drawRect(1, var4 + 1, var5 - 3, ax - var4 * 2 - 3);
                  a(C, var0, ay, az, 3);
                  e(var0);
               case 4:
               default:
                  break;
               case 5:
                  return;
            }
         }
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
      int[] var6 = new int[var3 * var4];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = var5;
      }

      var0.drawRGB(var6, 0, var3, var1, var2, var3, var4, true);
   }

   private static void b(Graphics var0) {
      f();
      var0.setColor(16777215);
      if (a[0]) {
         var0.setColor(0);
      }

      if (l != null) {
         var0.drawImage(l, 0, 0, 0);
      } else {
         var0.fillRect(0, 0, aw, ax);
      }

      if (n) {
         c(var0);
      } else if (Z == p) {
         int var1 = aw / 2;
         int var2 = ax * 8 / 100;
         a(var0, c[p], var1, var2, 17);
         a = true;
         a(q, null, 0, 0, 0);
         boolean var3 = false;
         c[Z].getHeight();
         boolean var4 = false;
         boolean var5 = false;
         if (a[0]) {
            R = 0;
         }

         a(a(r), var0, aw - (b[4].getWidth() + 8) * 2, aw / 2, ax * 60 / 100, 3);
      } else if (Z == l) {
         boolean var12 = ax >= 128;
         boolean var16 = h != null && h.length() > 0;
         int var20 = var12 ? b[10].getHeight() : 0;
         int var24 = g + 3 * var20 / 5;
         if (c[l].getWidth() > 220) {
            var0.setColor(13421772);
            var0.fillRect(ay + 20, var24, 3, 54);
            var24 += 54;
         } else if (c[l].getWidth() > 140) {
            var0.setColor(14145495);
            var0.fillRect(ay + 14, var24, 2, 37);
            var24 += 37;
         } else if (c[l].getWidth() > 100) {
            var0.setColor(14465464);
            var0.fillRect(ay + 11, var24, 1, 26);
            var24 += 26;
         }

         var24 += c[l].getHeight();
         a(var0, c[l], ay, var24, 33);
         a(var0, a, ay + (c[l].getWidth() >> 1) + 1, var24, 40);
         if (var12) {
            a(var0, b[10], ay, g, 17);
         }

         if (var16) {
            R = 2;
            int var30 = au - var24;
            byte var6 = 3;
            if (M * 2 > var30) {
               var24 += M / 3;
               var6 = 17;
            } else {
               var24 += var30 / 2;
            }

            a(h, var0, aw, ay, var24, var6);
         }
      } else if (Z == o) {
         boolean var13 = ax >= 128;
         int var17 = c[Z].getWidth() * 70 / 100;
         int var21 = c[Z].getHeight() >> 1;
         int var27 = (aw >> 1) - (var17 >> 1);
         int var31 = (ax >> 1) - (var21 >> 1);
         int var37 = var17;
         int var7 = var21;
         a(var0, var27, var31, var37, var7, 16437549, 15812117, false);
         int var8 = ax / 2;
         a(var0, c[Z], ay, var8, 3);
         if (var13) {
            a(var0, b[10], ay, g, 17);
         }

         if (b == null) {
            a = true;
            a(a(ap), null, 0, 0, 0, 0);
            var8 -= S / 2;
            int var9 = R;
            R = 0;
            a(a(ap), var0, c[Z].getWidth() / 2, ay, var8, 17);
            R = var9;
         } else {
            a(var0, b, ay, ax / 2, 3);
         }
      } else {
         a = true;
         a(a(ap), var0, 0, 0, 0, 0);
         int var14 = c[Z].getHeight();
         int var18 = 0;
         int var22 = 0;
         boolean var28 = false;
         if (T > aw - b[9].getWidth() * 2) {
            var18 = b[9].getHeight();
         }

         int var32 = var14 + S + var18;
         int var38 = Math.max(0, ax - var32);
         int var41 = aw <= 176 ? 2 : 0;
         if (S > M * 2 + var41 && var38 / 3 > (M + var41) / 2) {
            var32 = var14 + M * 2 + var18;
            var38 = Math.max(0, ax - var32);
            var28 = true;
         }

         int var44 = var38 / 3;
         if (var18 > 0) {
            int var45 = ax - b[9].getHeight();
            var32 = var14 + S;
            var38 = Math.max(0, ax - var32);
            if (S > M * 2 + var41 && var38 / 3 > S - (M + var41) * 2) {
               var32 = var14 + M * 2;
               var38 = Math.max(0, ax - var32);
               var28 = true;
            }

            int var10 = var38 / 3;
            if (2 * var10 + S + c[Z].getHeight() < var45) {
               var44 = var10;
            }
         }

         int var46 = var44;
         int var48 = var44;
         a(var0, c[Z], ay, var48, 17);
         var46 += var44 + c[Z].getHeight();
         if (a[0]) {
            R = 0;
         }

         if (var28) {
            var22 = -(M / 2);
         }

         a(a(ap), var0, 0, ay, var46 + var22, 17);
      }

      e(var0);
      if (an > 1) {
         int var15 = Math.abs((int)(System.currentTimeMillis() / 80L % 8L) - 4);
         byte var19 = 5;
         byte var23 = 7;
         byte var29 = 1;
         byte var36 = 3;
         if (d) {
            var19 = 4;
            var29 = 0;
            W++;
         }

         if (e) {
            var23 = 6;
            var36 = 2;
            W++;
         }

         int var40;
         int var42 = (var40 = 1 + var15 + b[var19].getWidth()) - b[var19].getWidth() * 20 / 100;
         a(var0, b[var19], var40, az, 10);
         a(var0, b[var29], var42, az, 10);
         a(var0, b[var23], aw - var40, az, 6);
         a(var0, b[var36], aw - var42, az, 6);
         if (W > 4) {
            d = false;
            e = false;
            W = 0;
         }
      }
   }

   private static void c(Graphics var0) {
      int var1 = g;
      if (ax > 128) {
         a(var0, c[Z], ay, g, 17);
         var1 += c[Z].getHeight();
      }

      int var2 = var1;
      R = 2;
      a(ap, var0, ay, var2, 17);
      int var3 = Math.max(2 * M, a[ad][a[ad][0]].getHeight());
      a = true;
      a(ap, null, 0, 0, 0);
      int var4 = var2 + S;
      int var5;
      int var6 = var5 = ax * 7 / 100;
      int var7 = (ax / 2 - var4) * 2;
      int var8 = ax - b[8].getHeight() - 2 - var4;
      af = ae;
      if (var7 / var3 >= ae) {
         var4 = var4 + var7 / 2 - af * var3 / 2;
      } else {
         if (var8 / var3 < ae) {
            af = (var8 - 2 * var6) / var3;
         }

         var4 = var4 + var8 / 2 - af * var3 / 2;
      }

      int var9 = var4;
      if (af < ae) {
         int var10 = 16777215;
         if (ag > 0) {
            if (aA == 21) {
               var10 = 46319;
            }

            a(var0, ay, var9 - var6, var5, var10, true, false);
         }

         if (ag + af < ae) {
            if (aA == 32) {
               var10 = 46319;
            }

            a(var0, ay, var9 + af * var3 + var6, var5, var10, true, true);
         }
      }

      var9 = var4 + var3 / 2 + 1;
      al = aw - 3 * b[5].getWidth();
      if (aw > ax) {
         al = al - b[5].getWidth() / 2;
      }

      aj = (aw >> 1) - (al >> 1);
      int var18 = aw * 1 / 100;
      int var11;
      int var12 = (var11 = aj + var18) + a[ad][0].getWidth() + var18;

      for (int var14 = ag; var14 < ag + af; var14++) {
         int var15 = a[ad][var14];
         a(var0, a[ad][var15], var11, var9, 6);
         if (ad == 2 || var15 == b[ad].length - 1) {
            R = 2;
         }

         a(a(b[ad][var15]), var0, var12, var9, 6);
         var9 += var3;
      }

      ai = ah - ag;
      ak = var4 + var3 * ai;
      am = var3;
      var0.setColor(16545540);
      var0.drawRect(aj, ak, al, am);
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      int var7 = var6 ? -1 : 1;
      if (var3 % 2 == 0) {
         var3--;
      }

      var0.setColor(46319);
      if (var5) {
         a(var0, var1, var2, var1 - (var3 >> 1), var2 + var7 * (var3 >> 1), var1 + (var3 >> 1), var2 + var7 * (var3 >> 1));
      } else {
         a(var0, var1, var2, var1 - var7 * (var3 >> 1), var2 - (var3 >> 1), var1 - var7 * (var3 >> 1), var2 + (var3 >> 1));
      }

      var0.setColor(var4);
      if (var5) {
         a(var0, var1, var2 + var7, var1 - (var3 >> 1) + 2, var2 + var7 * (var3 >> 1) - var7, var1 + (var3 >> 1) - 2, var2 + var7 * (var3 >> 1) - var7);
      } else {
         a(var0, var1 - var7, var2, var1 - var7 * (var3 >> 1) + var7, var2 - (var3 >> 1) + 2, var1 - var7 * (var3 >> 1) + var7, var2 + (var3 >> 1) - 2);
      }
   }

   private static void f() {
      a = true;
      a(aq, null, 0, 0, 3);
      int var0 = a(32, P) / 2;
      int var1 = a(32, Q) / 3;
      ar = T + var0;
      as = S + var1;
      if ((S + as) % 2 != 0) {
         as++;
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

   private static void d(Graphics var0) {
      if (m) {
         var0.setColor(d);
         if (a[0]) {
            var0.setColor(16744192);
         }

         if (!p && aA == 27) {
            var0.setColor(14588928);
            var0.drawRect(at - 2, au - 2, ar + 3, as + 4);
            var0.drawRect(at - 1, au - 1, ar + 1, as + 2);
            var0.setColor(5767410);
         }

         R = 0;
         var0.fillRect(at, au, ar, as + 1);
         a(aq, var0, ay, au + (as >> 1), 3);
      }
   }

   private static void e(Graphics var0) {
      int var1 = ax - 2;
      int var2 = e;
      int var3 = aw - f;
      if (!i) {
         a = (byte)(a | 1);
         a = (byte)(a | 2);
         if ((a & 1) != 0) {
            a(var0, b[9], var2, var1, 36);
         }

         if ((a & 2) != 0) {
            a(var0, b[8], var3, var1, 40);
         }
      }
   }

   private static void a(boolean var0, boolean var1) {
      if (b != null) {
         a.removeCommand(b);
      }

      if (a != null) {
         a.removeCommand(a);
      }

      if (var0) {
         a.addCommand(a);
      }

      if (var1) {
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

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (var2 + var4 > ax) {
         var4 = ax - var2;
      }

      if (var1 + var3 > aw) {
         var3 = aw - var1;
      }

      int var8 = var5 >> 16;
      int var9 = var5 >> 8 & 0xFF;
      int var10 = var5 & 0xFF;
      int var11 = var6 >> 16;
      int var12 = var6 >> 8 & 0xFF;
      int var13 = var6 & 0xFF;
      int var14 = var11 - var8;
      int var15 = var12 - var9;
      int var16 = var13 - var10;
      int var17 = var8;
      int var18 = var9;
      int var19 = var10;
      int var20 = 0;

      for (int var21 = var2; var21 < var2 + var4; var21++) {
         if (var7) {
            if (var21 < var4 / 2) {
               var20 = var21;
            } else if (var21 == var4 / 2) {
               var17 = var11;
               var18 = var12;
               var19 = var13;
               var20 = 0;
            } else {
               var20 = var4 / 2 - var21;
            }

            var0.setColor(var17 + var14 * var20 / (ax / 2), var18 + var15 * var20 / (ax / 2), var19 + var16 * var20 / (ax / 2));
         } else {
            int var22 = var8 + (var21 - var2) * var14 / var4;
            int var23 = var9 + (var21 - var2) * var15 / var4;
            int var24 = var10 + (var21 - var2) * var16 / var4;
            var0.setColor(var22, var23, var24);
         }

         var0.drawLine(var1, var21, var1 + var3, var21);
      }
   }

   private static Image a(byte[] var0, int var1, int var2, int var3, int var4) {
      int var5 = 0;

      for (int var6 = var1; var5 == 0 && var6 < var1 + var2; var6++) {
         if ((var0[var6] & 255) == 80 && (var0[var6 + 1] & 255) == 76 && (var0[var6 + 2] & 255) == 84 && (var0[var6 + 3] & 255) == 69) {
            var5 = var6;
         }
      }

      int var9 = (var0[var5 - 4] << 24 & 0xFF000000) + (var0[var5 - 3] << 16 & 0xFF0000) + (var0[var5 - 2] << 8 & 0xFF00) + (var0[var5 - 1] << 0 & 0xFF);
      var0[var5 + 4 + 3 * var3] = (byte)((var4 & 0xFF0000) >> 16);
      var0[var5 + 4 + 3 * var3 + 1] = (byte)((var4 & 0xFF00) >> 8);
      var0[var5 + 4 + 3 * var3 + 2] = (byte)(var4 & 0xFF);
      byte[] var10 = new byte[var9 + 4];
      System.arraycopy(var0, var5, var10, 0, var9 + 4);
      long[] var11 = new long[256];

      for (int var12 = 0; var12 < 256; var12++) {
         long var7 = var12;

         for (int var13 = 0; var13 < 8; var13++) {
            if ((var7 & 1L) == 1L) {
               var7 = 3988292384L ^ var7 >> 1;
            } else {
               var7 >>= 1;
            }
         }

         var11[var12] = var7;
      }

      long var14 = 4294967295L;

      for (int var16 = 0; var16 < var10.length; var16++) {
         var14 = var11[(int)(var14 ^ var10[var16]) & 0xFF] ^ var14 >> 8;
      }

      var14 ^= 4294967295L;
      var0[var5 + 4 + var9] = (byte)((var14 & -16777216L) >> 24);
      var0[var5 + 4 + var9 + 1] = (byte)((var14 & 16711680L) >> 16);
      var0[var5 + 4 + var9 + 2] = (byte)((var14 & 65280L) >> 8);
      var0[var5 + 4 + var9 + 3] = (byte)((var14 & 255L) >> 0);
      System.gc();
      return a(var0, var1, var2);
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4) {
      if (var3 > var4) {
         var3 = var4;
      }

      int var5 = (aw - var2) / 2;
      var0.setColor(16777215);
      var0.drawRect(var5, var1, var2, 6);
      int var6 = (var2 - 2 - 2) * var3 / var4 + 1;
      var0.setColor(16711680);
      var0.fillRect(var5 + 1 + 1, var1 + 1 + 1, var6, 3);
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0.fillTriangle(var1, var2, var3, var4, var5, var6);
   }

   private static void a(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.drawRegion(var1, var2, var3, var4, var5, 0, var6, var7, 20);
   }

   private static void a(Graphics var0, Image var1, int var2, int var3, int var4) {
      var0.drawImage(var1, var2, var3, var4);
   }

   private static void b(Graphics var0, int var1, int var2, int var3, int var4) {
      var1 = Math.max(var1, 0);
      var2 = Math.max(var2, 0);
      var3 = Math.min(var3, aw);
      var4 = Math.min(var4, ax);
      var0.setClip(var1, var2, var3, var4);
   }

   public final void run() {
   }

   private static void h() {
      f = true;
      g = true;
      RecordStore var0 = null;

      try {
         var0 = RecordStore.openRecordStore("igp19", false);
      } catch (Exception var5) {
         try {
            var0 = RecordStore.openRecordStore("igp19", true);
         } catch (Exception var4) {
         }
      }

      try {
         if (var0 != null) {
            var0.closeRecordStore();
         }
      } catch (Exception var3) {
      }
   }

   private static boolean c() {
      if (k) {
         if (g) {
            return f;
         }

         try {
            Object var0 = null;
            RecordStore.openRecordStore("igp19", false).closeRecordStore();
            f = true;
         } catch (Exception var1) {
         }

         g = true;
      }

      return f;
   }

   private static void i() {
      if (c != null && c.length() > 0) {
         String var0 = c;
         c = null;
         new StringBuffer().append("urlPlatformRequest = ").append(var0);

         try {
            String var2 = var0;
            a.platformRequest(var2);
            Thread.sleep(200L);
         } catch (Exception var3) {
         }

         if (!q) {
            X = 1;
         } else {
            X = 4;
         }

         a.notifyDestroyed();
      }
   }

   public static boolean a(Graphics var0, Image var1, int var2, int var3, int var4) {
      if (c()) {
         return false;
      }

      if (k && var1 != null && var0 != null) {
         if (System.currentTimeMillis() - a > 800L) {
            h = !h;
            a = System.currentTimeMillis();
         }

         if (h) {
            a(var0, var1, var2, var3, var4);
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (i) {
         if (var1 == a) {
            a(25);
            return;
         }

         if (var1 == b) {
            a(26);
         }
      }
   }

   private static final String a(String var0) {
      return a.getAppProperty(var0);
   }

   private static InputStream a(String var0) {
      return "a".getClass().getResourceAsStream(var0);
   }

   private static void j() {
      int var0 = aw;

      try {
         int var1 = aw - 3 * b[5].getWidth();
         if (aw > ax) {
            var1 -= b[5].getWidth() / 2;
         }

         int var2 = (aw >> 1) - (var1 >> 1);
         int var3 = aw * 1 / 100;
         int var4;
         int var5 = (var4 = var2 + var3) + a[ad][0].getWidth() + var3;
         var0 = var2 + var1 - var5;
      } catch (Exception var6) {
      }

      try {
         for (int var8 = 0; var8 < f.length; var8++) {
            if (f[var8] != null && (var8 == s || var8 == u || var8 == y || var8 == r || var8 < q || var8 >= D && var8 < F + d.length)) {
               int var9;
               byte var10;
               label99: {
                  var9 = aw;
                  var10 = 3;
                  int var10000;
                  if ((c.length <= 1 || var8 < D || var8 >= D + c.length) && (d.length <= 1 || var8 < F || var8 >= F + d.length) && var8 != r) {
                     if (var8 != s && var8 != u && var8 != y) {
                        if (var8 != q - 1) {
                           break label99;
                        }

                        var10000 = c[o] != null ? c[o].getWidth() >> 1 : aw;
                     } else {
                        var10 = 2;
                        var10000 = aw - b[9].getWidth() * 2 - 8;
                     }
                  } else {
                     var10000 = var0;
                  }

                  var9 = var10000;
               }

               f[var8] = a(f[var8], var9, var10, true);
               f[var8] = c(f[var8]);
            }
         }
      } catch (Exception var7) {
      }
   }

   private static String a(String var0, int var1, int var2, boolean var3) {
      String var4 = "";
      int var5 = 0;
      int var6 = 0;
      if (var3) {
         var0 = b(var0);
      }

      short[] var7 = a(var0, var1, var3);

      for (int var8 = 0; var8 < var7[0]; var8++) {
         if (var5 != 0) {
            var6++;
            var4 = var4.trim();
            if (var6 >= var2) {
               break;
            }

            var4 = var4 + "\n";
         }

         var4 = var4 + var0.substring(var5, var7[(var8 << 1) + 1]);
         var5 = var7[(var8 << 1) + 1];
         if (var0.length() != var5 && var0.charAt(var7[(var8 << 1) + 1]) == '\n') {
            var5++;
         }
      }

      return var4;
   }

   private static short[] a(String var0, int var1, boolean var2) {
      int var3 = var0.length();
      short var4 = 0;
      short var5 = 1;
      short var6 = 0;
      short var7 = 0;
      boolean var8 = false;
      short var9 = 0;

      for (int var10 = 0; var10 < var3; var10++) {
         char var11;
         if ((var11 = var0.charAt(var10)) == ' ') {
            var4 = (short)(var4 + a(var11, P));
            var7 = var6;
            var6 = (short)var10;
            var8 = true;
            var9 = 0;
            if (var6 == var3 - 2 && var4 + a(var0.charAt(var6 + 1), P) > var1) {
               var6 = var7;
               b[var5++] = (short)(var6 + 1);
               b[var5++] = (short)(var4 - 0);
               var4 = 0;
            }

            if (var4 > var1) {
               var8 = false;

               for (int var12 = var6; var12 >= 0 && var0.charAt(var12) == ' '; var4 = (short)(var4 - a(32, P))) {
                  var12--;
               }

               int var13;
               for (var13 = 0; var6 < var3 && var0.charAt(var6) == ' '; var13++) {
                  var6++;
               }

               if (var13 == 1 && var10 == var3 - 2) {
                  var6 = var7;
               } else {
                  var10 = --var6;
               }

               b[var5++] = (short)(var6 + 1);
               b[var5++] = (short)(var4 - 0);
               var4 = 0;
            }
         } else if (var11 == '|') {
            if (!var2) {
               break;
            }

            var4 = (short)(var4 + a(var11, P));
            var6 = (short)var10;
            var8 = true;
            var9 = 0;
            if (var4 > var1) {
               var8 = false;

               for (int var21 = var6; var21 >= 0 && var0.charAt(var21) == ' '; var4 = (short)(var4 - a(32, P))) {
                  var21--;
               }

               while (var6 < var3 && var0.charAt(var6) == ' ') {
                  var6++;
               }

               var10 = --var6;
               b[var5++] = (short)(var6 + 1);
               b[var5++] = (short)(var4 - 0);
               var4 = 0;
            }
         } else if (var11 == '\n') {
            b[var5++] = (short)var10;
            b[var5++] = var4;
            var4 = 0;
            var9 = 0;
         } else {
            int var22 = a(var11, P) + j;
            var9 = (short)(var9 + var22);
            if ((var4 = (short)(var4 + var22)) > var1 && var8) {
               var8 = false;

               for (int var23 = var6; var23 >= 0 && var0.charAt(var23) == ' '; var4 = (short)(var4 - a(32, Q))) {
                  var23--;
               }

               b[var5++] = (short)(var6 + 1);
               b[var5++] = (short)(var4 - var9);
               var4 = 0;
               var10 = var6;
            }
         }
      }

      if (var4 != 0) {
         b[var5++] = (short)var3;
         b[var5++] = var4;
      }

      b[0] = (short)(var5 / 2);
      return b;
   }

   private static String b(String var0) {
      String var1 = "";
      char[] var2 = var0.toCharArray();

      for (int var3 = 0; var3 < var0.length(); var3++) {
         if (var2[var3] == '，' || var2[var3] == '！' || var2[var3] == '？' || var2[var3] == '；' || var2[var3] == '：') {
            var1 = var1 + var2[var3];
            var1 = var1 + '|';
         } else if (var2[var3] == '\b') {
            var1 = var1 + '|';
         } else if (var2[var3] == '\n') {
            var1 = var1 + ' ';
         } else {
            var1 = var1 + var2[var3];
         }
      }

      if (a[av].equals("ZH-TW") && var1.indexOf(124) == -1 && var1.indexOf(32) == -1 && var1.length() > 5) {
         var1 = var1.substring(0, var1.length() >> 1) + "|" + var1.substring(var1.length() >> 1, var1.length());
      }

      return var1;
   }

   private static String c(String var0) {
      String var1 = "";
      char[] var2 = var0.toCharArray();

      for (int var3 = 0; var3 < var0.length(); var3++) {
         if (var2[var3] != '|') {
            var1 = var1 + var2[var3];
         }
      }

      return var1;
   }

   static {
      b = "IGP-Signature=" + a;
   }
}
