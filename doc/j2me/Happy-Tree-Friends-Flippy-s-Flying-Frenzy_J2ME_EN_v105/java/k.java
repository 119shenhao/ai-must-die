/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Image
 *  javax.microedition.midlet.MIDlet
 */
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.InputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class k {
    private static int a = 0;
    public static FlippysFlyingFrenzy a = null;
    public static a[] a;
    public static String[][] a;
    private static String[] a;
    private static int b;
    private static int c;
    public static short[] a;

    private static int a(byte by) {
        if (by < 0) {
            return by + 256;
        }
        return by;
    }

    public static void a(int n) {
        a = null;
        System.gc();
        a = a[n];
        a = new a[a.length];
        String[] stringArray = new String[]{"/res/intro.dat", "/res/ingame.dat", "/res/giggles.dat", "/res/cuddles.dat", "/res/toothy.dat"};
        try {
            InputStream inputStream = "".getClass().getResourceAsStream(stringArray[n]);
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            byte[] byArray = new byte[8];
            a a2 = null;
            for (int i2 = 0; i2 < a.length; ++i2) {
                if (FlippysFlyingFrenzy.a != null) {
                    try {
                        ++FlippysFlyingFrenzy.c;
                        ++FlippysFlyingFrenzy.a.a;
                        FlippysFlyingFrenzy.a.b();
                        FlippysFlyingFrenzy.a();
                    }
                    catch (Exception exception) {}
                    Thread.yield();
                }
                if (n >= 1) {
                    ++FlippysFlyingFrenzy.a.v;
                    FlippysFlyingFrenzy.a.b();
                    try {
                        Thread.sleep(50L);
                    }
                    catch (Exception exception) {
                        System.out.println("Error during loading");
                    }
                }
                k.a(dataInputStream, byArray);
                if (k.a(byArray[3]) == 17) {
                    int n2 = k.a(byArray[2]);
                    int n3 = (k.a(byArray[4]) << 8) + k.a(byArray[5]);
                    int n4 = (k.a(byArray[6]) << 8) + k.a(byArray[7]);
                    a2 = new a();
                    new a().a = new Image[n2];
                    a2.c = n3;
                    a2.d = n4;
                    for (int i3 = 0; i3 < n2; ++i3) {
                        int n5 = (k.a((byte)inputStream.read()) << 24) + (k.a((byte)inputStream.read()) << 16) + (k.a((byte)inputStream.read()) << 8) + k.a((byte)inputStream.read());
                        byte[] byArray2 = new byte[n5];
                        k.a(dataInputStream, byArray2);
                        a2.a[i3] = Image.createImage((byte[])byArray2, (int)0, (int)byArray2.length);
                    }
                } else {
                    System.out.println("Unknown sprite");
                }
                k.a[i2] = a2;
            }
            k.a(dataInputStream);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static a a(String string) {
        int n;
        for (n = 0; n < a.length && !string.equals(a[n]); ++n) {
        }
        if (n < a.length) {
            return a[n];
        }
        System.out.println(string + " not found.");
        return null;
    }

    private static DataInputStream a(String string) {
        try {
            InputStream inputStream = "".getClass().getResourceAsStream("/res/" + string);
            return new DataInputStream(inputStream);
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static boolean a(DataInputStream dataInputStream) {
        try {
            dataInputStream.close();
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static boolean a(DataInputStream dataInputStream, byte[] byArray) {
        int n = 0;
        try {
            int n2;
            while ((n2 = dataInputStream.read(byArray, n, byArray.length - n)) != -1 && (n += n2) < byArray.length) {
            }
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static long a(long l2) {
        long l3 = 0L;
        for (long i2 = 0x40000000L; i2 != 0L; i2 >>= 2) {
            long l4 = l3 + i2;
            l3 >>= 1;
            if (l4 > l2) continue;
            l2 -= l4;
            l3 += i2;
        }
        return l3;
    }

    public static long b(long l2) {
        long l3 = l2 >> 1;
        for (int i2 = 0; i2 < b && l3 != 0L; ++i2) {
            l3 = l3 + (l2 << (c << 1)) / l3 >> 1;
        }
        return l3;
    }

    public static void a(int n, int n2) {
        if (d.a("vibra") == 0) {
            return;
        }
        try {
            if (n2 - a > 8) {
                Display.getDisplay((MIDlet)a).vibrate(n);
                a = n2;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static int a(DataInputStream dataInputStream) throws Exception {
        int n = 0;
        try {
            n = dataInputStream.readInt();
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            throw exception;
        }
        return n;
    }

    public static void b(int n) throws Exception {
        int n2;
        DataInputStream dataInputStream = k.a("REAL-LEVEL" + n);
        k.a(dataInputStream);
        l.h = n2 = k.a(dataInputStream);
        k.a(dataInputStream);
        k.a(dataInputStream);
        k.a(dataInputStream);
        k.a(dataInputStream);
        k.a(dataInputStream);
        int[] nArray = new int[6];
        int n3 = 0;
        boolean bl = false;
        while (true) {
            try {
                while (true) {
                    nArray[n3] = k.a(dataInputStream);
                    if (n3 == 1 && nArray[1] < 0) {
                        bl = true;
                    }
                    if (!bl && n3 == 2) {
                        if (nArray[0] == 101) {
                            l.c(nArray[1]);
                        } else {
                            l.a((byte)nArray[0], nArray[1], nArray[2], -1, -1);
                        }
                    }
                    if (bl && n3 == 5) {
                        l.a((byte)nArray[0], nArray[2], nArray[3], nArray[4], nArray[5]);
                    }
                    ++n3;
                    n3 = !bl ? (n3 %= 3) : (n3 %= 6);
                    if (n3 != 0) continue;
                    bl = false;
                }
            }
            catch (EOFException eOFException) {
                System.out.println("end of file reached");
                return;
            }
            catch (Exception exception) {
                System.out.println("ERROR during loading: " + exception.getMessage());
                exception.printStackTrace();
                continue;
            }
            break;
        }
    }

    static {
        a = new String[][]{{"arrow.kspr", "baloonBlue.kspr", "baloonPop.kspr", "baloonRed.kspr", "baloonYellow.kspr", "barbwire.kspr", "battery.kspr", "birdie.kspr", "bubble.kspr", "border_bot.kspr", "border_left.kspr", "border_right.kspr", "branches.kspr", "Bush.kspr", "clouds.kspr", "combo_off.kspr", "combo_on.kspr", "cuddlesIntro.kspr", "dust.kspr", "dynamite.kspr", "fan.kspr", "fanblade.kspr", "feather.kspr", "fire.kspr", "firespark.kspr", "fireworks.kspr", "flamethrower.kspr", "flippyBody.kspr", "flippyFace.kspr", "flippyHand.kspr", "flippyHead.kspr", "Flower.kspr", "FlowerCluster.kspr", "font.kspr", "gigglesIntro.kspr", "Grenade.kspr", "GroundBag.kspr", "GroundFront.kspr", "highscore_erase.kspr", "highscore_ok.kspr", "iron.kspr", "jackhammer.kspr", "knife.kspr", "lake.kspr", "laserGadget.kspr", "leafClusters.kspr", "leaves.kspr", "life.kspr", "loading.kspr", "lock_Locked.kspr", "log.kspr", "logs.kspr", "megafon.kspr", "menuCorner.kspr", "numbers.kspr", "button_back.kspr", "button_close.kspr", "button_ok.kspr", "powerline.kspr", "rock.kspr", "saw.kspr", "sign.kspr", "Sky.kspr", "smoke.kspr", "spikes.kspr", "talisman.kspr", "thundercloud.kspr", "toothyIntro.kspr", "torch.kspr", "trap.kspr", "Tree01.kspr", "Tree02.kspr", "Tree03.kspr", "TreesFarBack01.kspr", "TreesFarBack02.kspr", "TreesFarBack03.kspr", "TreeTopBack.kspr", "TreeTopFront.kspr", "TreeTopMid.kspr", "tripwire.kspr", "unlock.kspr"}, {"chopper.kspr", "chopperFaces.kspr", "chopperHead.kspr"}, {"gigglesBody01.kspr", "gigglesBody02.kspr", "gigglesBody03.kspr", "gigglesBody04.kspr", "gigglesBody05.kspr", "gigglesHeads01.kspr", "gigglesHeads02.kspr", "gigglesHeads03.kspr", "gigglesHeads04.kspr", "gigglesHeads05.kspr", "gore.kspr"}, {"cuddlesBody01.kspr", "cuddlesBody02.kspr", "cuddlesBody03.kspr", "cuddlesBody04.kspr", "cuddlesBody05.kspr", "cuddlesHeads01.kspr", "cuddlesHeads02.kspr", "cuddlesHeads03.kspr", "cuddlesHeads04.kspr", "cuddlesHeads05.kspr", "gore.kspr"}, {"toothyBody01.kspr", "toothyBody02.kspr", "toothyBody03.kspr", "toothyBody04.kspr", "toothyBody05.kspr", "toothyHeads01.kspr", "toothyHeads02.kspr", "toothyHeads03.kspr", "toothyHeads04.kspr", "toothyHeads05.kspr", "gore.kspr"}};
        b = 8;
        c = 32;
        a = new short[]{0, 4, 8, 13, 17, 22, 26, 31, 35, 39, 44, 48, 53, 57, 61, 65, 70, 74, 78, 83, 87, 91, 95, 99, 103, 107, 111, 115, 119, 123, 127, 131, 135, 138, 142, 146, 149, 153, 156, 160, 163, 167, 170, 173, 177, 180, 183, 186, 189, 192, 195, 198, 200, 203, 206, 208, 211, 213, 216, 218, 220, 223, 225, 227, 229, 231, 232, 234, 236, 238, 239, 241, 242, 243, 245, 246, 247, 248, 249, 250, 251, 251, 252, 253, 253, 254, 254, 254, 254, 254, 255, 254, 254, 254, 254, 254, 253, 253, 252, 251, 251, 250, 249, 248, 247, 246, 245, 243, 242, 241, 239, 238, 236, 234, 232, 231, 229, 227, 225, 223, 220, 218, 216, 213, 211, 208, 206, 203, 200, 198, 195, 192, 189, 186, 183, 180, 177, 173, 170, 167, 163, 160, 156, 153, 149, 146, 142, 138, 135, 131, 127, 123, 119, 115, 111, 107, 103, 99, 95, 91, 87, 83, 78, 74, 70, 65, 61, 57, 53, 48, 44, 39, 35, 31, 26, 22, 17, 13, 8, 4, 0, -4, -8, -13, -17, -22, -26, -31, -35, -39, -44, -48, -53, -57, -61, -65, -70, -74, -78, -83, -87, -91, -95, -99, -103, -107, -111, -115, -119, -123, -127, -131, -135, -138, -142, -146, -149, -153, -156, -160, -163, -167, -170, -173, -177, -180, -183, -186, -189, -192, -195, -198, -200, -203, -206, -208, -211, -213, -216, -218, -220, -223, -225, -227, -229, -231, -232, -234, -236, -238, -239, -241, -242, -243, -245, -246, -247, -248, -249, -250, -251, -251, -252, -253, -253, -254, -254, -254, -254, -254, -255, -254, -254, -254, -254, -254, -253, -253, -252, -251, -251, -250, -249, -248, -247, -246, -245, -243, -242, -241, -239, -238, -236, -234, -232, -231, -229, -227, -225, -223, -220, -218, -216, -213, -211, -208, -206, -203, -200, -198, -195, -192, -189, -186, -183, -180, -177, -173, -170, -167, -163, -160, -156, -153, -149, -146, -142, -138, -135, -131, -127, -123, -119, -115, -111, -107, -103, -99, -95, -91, -87, -83, -78, -74, -70, -65, -61, -57, -53, -48, -44, -39, -35, -31, -26, -22, -17, -13, -8, -4};
    }
}

