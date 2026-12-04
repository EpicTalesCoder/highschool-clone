/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class GloftHUHS
extends MIDlet {
    public static f a;
    public static GloftHUHS a;

    public GloftHUHS() {
        a = this;
    }

    public final void startApp() {
        if (a == null) {
            a = new f((Object)this, Display.getDisplay((MIDlet)this));
            a.a();
        }
        a.c();
    }

    public final void pauseApp() {
        f.b();
    }

    public final void destroyApp(boolean bl) {
        if (a != null) {
            f.cv = -1;
        }
    }
}

