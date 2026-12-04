import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

public final class a {
   static Player[] a = new Player[15];
   static int a = -1;
   static String[] a = new String[15];

   static void a(String var0) {
      f.a(var0);
      if (a == null) {
         a = new Player[15];
      }

      for (int var1 = 0; var1 < 15; var1++) {
         byte[] var2;
         if ((var2 = f.a(var1)).length != 0) {
            if (var2[0] == 82) {
               a[var1] = "audio/x-wav";
            } else if (var2[0] == 77) {
               a[var1] = "audio/midi";
            }

            try {
               a[var1] = Manager.createPlayer(new ByteArrayInputStream(var2), a[var1]);
            } catch (Exception var4) {
            }
         }
      }

      f.d();
   }

   static void a(int var0, boolean var1) {
      try {
         if (a == -1 || a[a].getState() != 400) {
            a[var0].setLoopCount(var1 ? 100 : 1);
            a[var0].start();
            a = var0;
         }
      } catch (Exception var3) {
      }
   }

   static void a() {
      try {
         if (a != null && a != -1) {
            a[a].stop();
         }
      } catch (Exception var1) {
      }
   }
}
