import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftHUHS extends MIDlet {
   public static f a;
   public static GloftHUHS a;

   public GloftHUHS() {
      a = this;
   }

   public final void startApp() {
      if (a == null) {
         a = new f(this, Display.getDisplay(this));
         a.a();
      }

      a.c();
   }

   public final void pauseApp() {
      f.b();
   }

   public final void destroyApp(boolean var1) {
      if (a != null) {
         f.cv = -1;
      }
   }
}
