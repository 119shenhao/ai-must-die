/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class j {
    private String a = "FlippyS60.N";
    public static String[] a = new String[]{"Flippy", "Lifty", "Shifty", "Flaky", "Sniffles", "Petunia", "Nutty", "The Mole", "Pop", "Splendid"};
    public static String[] b = new String[]{"100", "90", "80", "70", "60", "50", "40", "30", "20", "10"};

    public j() {
        this.b();
    }

    private boolean b() {
        int n;
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)this.a, (boolean)false);
        }
        catch (Exception exception) {
            return false;
        }
        try {
            n = recordStore.getNumRecords();
        }
        catch (Exception exception) {
            return false;
        }
        byte[] byArray = new byte[14];
        if (n == b.length) {
            try {
                for (int i2 = 0; i2 < n; ++i2) {
                    recordStore.getRecord(i2 + 1, byArray, 0);
                    j.a[i2] = "";
                    for (int i3 = 0; i3 < 8; ++i3) {
                        if (byArray[i3] < 31) continue;
                        int n2 = i2;
                        a[n2] = a[n2] + (char)byArray[i3];
                    }
                    j.b[i2] = "" + Integer.parseInt("" + byArray[8] + byArray[9] + byArray[10] + byArray[11] + byArray[12]);
                }
            }
            catch (Exception exception) {
                return false;
            }
        }
        try {
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public final boolean a() {
        int n;
        int n2;
        RecordStore recordStore;
        try {
            RecordStore.deleteRecordStore((String)this.a);
        }
        catch (Exception exception) {}
        try {
            recordStore = RecordStore.openRecordStore((String)this.a, (boolean)true);
        }
        catch (Exception exception) {
            return false;
        }
        byte[][] byArray = new byte[b.length][13];
        for (n2 = 0; n2 < b.length; ++n2) {
            n = Integer.parseInt(b[n2]);
            for (int i2 = 0; i2 < a[n2].length(); ++i2) {
                byArray[n2][i2] = (byte)a[n2].charAt(i2);
            }
            byArray[n2][8] = (byte)(n / 10000);
            byArray[n2][9] = (byte)((n %= 10000) / 1000);
            byArray[n2][10] = (byte)((n %= 1000) / 100);
            byArray[n2][11] = (byte)((n %= 100) / 10);
            byArray[n2][12] = (byte)(n %= 10);
        }
        try {
            n2 = recordStore.getNumRecords();
        }
        catch (Exception exception) {
            return false;
        }
        if (n2 != 0) {
            try {
                for (n = 0; n < byArray.length; ++n) {
                    recordStore.setRecord(n + 1, byArray[n], 0, byArray[n].length);
                }
            }
            catch (Exception exception) {
                return false;
            }
        }
        try {
            for (n = 0; n < byArray.length; ++n) {
                recordStore.addRecord(byArray[n], 0, byArray[n].length);
            }
        }
        catch (Exception exception) {
            return false;
        }
        try {
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public static boolean a(int n) {
        return n >= Integer.parseInt(b[b.length - 1]);
    }

    public static void a(String string, int n) {
        j.b[j.b.length - 1] = "" + n;
        j.a[j.b.length - 1] = "" + string;
        for (int i2 = 0; i2 < b.length; ++i2) {
            for (int i3 = i2 + 1; i3 < b.length; ++i3) {
                if (Integer.parseInt(b[i2]) >= Integer.parseInt(b[i3])) continue;
                String string2 = b[i2];
                j.b[i2] = b[i3];
                j.b[i3] = string2;
                string2 = a[i2];
                j.a[i2] = a[i3];
                j.a[i3] = string2;
            }
        }
    }
}

