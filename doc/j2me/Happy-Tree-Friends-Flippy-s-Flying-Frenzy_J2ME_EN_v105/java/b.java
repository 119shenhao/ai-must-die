/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.Player
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b {
    public static Player a;
    public static Player[] a;

    public static void a() {
        try {
            a[0].stop();
            a[0].deallocate();
            a[0].close();
            b.a[0] = null;
            System.gc();
            InputStream inputStream = null;
            inputStream = "".getClass().getResourceAsStream("/res/sfx/trap.amr");
            if (inputStream != null) {
                b.a[0] = Manager.createPlayer((InputStream)inputStream, (String)"audio/AMR");
                a[0].realize();
                a[0].prefetch();
                inputStream.close();
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static boolean a() {
        System.out.println("LOAD AMR");
        try {
            InputStream inputStream = null;
            for (int i2 = 0; i2 < a.length; ++i2) {
                System.out.println("amr no: " + i2);
                if (i2 == 0) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/title.mid");
                }
                if (i2 == 1) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/metal01.amr");
                }
                if (i2 == 2) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/splash.amr");
                }
                if (i2 == 3) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/smash01.amr");
                }
                if (i2 == 4) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/oooaaahh.amr");
                }
                if (i2 == 5) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/giggle02.amr");
                }
                if (i2 == 6) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/explosion.amr");
                }
                if (i2 == 7) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/pling2.amr");
                }
                if (i2 == 8) {
                    inputStream = "".getClass().getResourceAsStream("/res/sfx/Electric.amr");
                }
                if (i2 != 0) {
                    if (inputStream != null) {
                        b.a[i2] = Manager.createPlayer((InputStream)inputStream, (String)"audio/AMR");
                    }
                } else if (inputStream != null) {
                    b.a[i2] = Manager.createPlayer((InputStream)inputStream, (String)"audio/midi");
                }
                if (a[i2] == null) continue;
                a[i2].realize();
                a[i2].prefetch();
                System.out.println("jingle: " + a[i2]);
                inputStream.close();
            }
        }
        catch (Exception exception) {
            System.out.println("ERROR!!!!");
            exception.printStackTrace();
        }
        return true;
    }

    public static boolean a(int n) {
        if (d.a("sound") == 0) {
            return false;
        }
        if (n < a.length) {
            try {
                if (a != null && a.getState() == 400) {
                    return false;
                }
                a[n].stop();
                a[n].start();
                a = a[n];
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return true;
    }

    static {
        a = new Player[9];
    }
}

