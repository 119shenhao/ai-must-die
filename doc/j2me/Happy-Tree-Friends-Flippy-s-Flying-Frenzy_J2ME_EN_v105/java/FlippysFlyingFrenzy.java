/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Alert
 *  javax.microedition.lcdui.AlertType
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Font
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Random;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FlippysFlyingFrenzy
extends MIDlet
implements Runnable {
    public static int a = 176;
    public static int b = 208;
    public static j a;
    public static e a;
    public static g a;
    public static i a;
    public static int[] a;
    public static int[] b;
    public static int[] c;
    public static int[] d;
    public static int[] e;
    public static int[] f;
    public static int[] g;
    public static int c;
    public static Random a;
    public static final Font a;
    public static final Font b;
    public static final Font c;
    public static a a;
    public static a b;
    public static a c;
    public static a d;

    public static boolean a(int n, int[] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != n) continue;
            return true;
        }
        return false;
    }

    public final void destroyApp(boolean bl) {
        Display.getDisplay((MIDlet)this).setCurrent(null);
        this.notifyDestroyed();
    }

    public static void a() {
        Runtime.getRuntime().gc();
        Runtime.getRuntime().totalMemory();
        Runtime.getRuntime().freeMemory();
    }

    public final void pauseApp() {
        if (a != null) {
            e.e();
        }
        this.notifyPaused();
    }

    public FlippysFlyingFrenzy() {
        try {
            System.out.println("constructor");
            k.a = this;
            f.a();
            if (!d.a()) {
                System.out.println("TEST 1");
                d.a("sound", 1);
                d.a("vibra", 1);
                for (int i2 = 0; i2 < 20; ++i2) {
                    if (i2 == 0) {
                        d.a("levellock" + i2, 1);
                        continue;
                    }
                    d.a("levellock" + i2, 0);
                }
                d.a();
                System.out.println("TEST 2");
            } else {
                d.a("sound");
            }
            a = new j();
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            FlippysFlyingFrenzy.a(exception2.getMessage());
        }
        System.gc();
    }

    private static void a(String string) {
        Alert alert = new Alert("Error", string, null, AlertType.ERROR);
        Display.getDisplay((MIDlet)k.a).setCurrent((Displayable)alert);
        try {
            Thread.sleep(5000L);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void startApp() {
        try {
            if (a == null) {
                Thread thread = new Thread(this);
                thread.start();
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            FlippysFlyingFrenzy.a(exception2.getMessage());
            return;
        }
    }

    public final void run() {
        try {
            a = new i();
            System.gc();
            Display.getDisplay((MIDlet)this).setCurrent((Displayable)a);
            try {
                b.a();
                Thread.sleep(500L);
                a.a();
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
            a = new g();
            a.b();
            c = -1;
            FlippysFlyingFrenzy.a.b = true;
            b.a(0);
            k.a(0);
            a = new e();
            FlippysFlyingFrenzy.a.b = false;
            FlippysFlyingFrenzy.a.a = true;
            a.b();
            b.a();
            a.a();
        }
        catch (Exception exception) {
            Exception exception3 = exception;
            exception.printStackTrace();
            FlippysFlyingFrenzy.a(exception3.getMessage());
        }
        this.destroyApp(true);
    }

    public static void b() {
        a.c();
        a = null;
    }

    static {
        a = new int[]{52, -3};
        b = new int[]{54, -4};
        c = new int[]{50, -1};
        d = new int[]{56, -2};
        e = new int[]{53, -5};
        f = new int[]{-6};
        g = new int[]{-7};
        c = 0;
        a = new Random();
        a = Font.getFont((int)0, (int)0, (int)8);
        b = Font.getFont((int)0, (int)1, (int)8);
        c = Font.getFont((int)0, (int)1, (int)16);
    }
}

