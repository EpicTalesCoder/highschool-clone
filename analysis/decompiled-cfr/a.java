/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class a {
    static Player[] a = new Player[15];
    static int a = -1;
    static String[] a = new String[15];

    static void a(String string) {
        f.a(string);
        if (a == null) {
            a = new Player[15];
        }
        for (int i2 = 0; i2 < 15; ++i2) {
            byte[] byArray = f.a(i2);
            if (byArray.length == 0) continue;
            if (byArray[0] == 82) {
                a.a[i2] = "audio/x-wav";
            } else if (byArray[0] == 77) {
                a.a[i2] = "audio/midi";
            }
            try {
                a.a[i2] = Manager.createPlayer((InputStream)new ByteArrayInputStream(byArray), (String)a[i2]);
                continue;
            }
            catch (Exception exception) {}
        }
        f.d();
    }

    static void a(int n2, boolean bl) {
        try {
            if (a != -1 && a[a].getState() == 400) {
                return;
            }
            a[n2].setLoopCount(bl ? 100 : 1);
            a[n2].start();
            a = n2;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void a() {
        try {
            if (a != null && a != -1) {
                a[a].stop();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

