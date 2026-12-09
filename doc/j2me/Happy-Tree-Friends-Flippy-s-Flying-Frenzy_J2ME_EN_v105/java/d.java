/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import java.util.Vector;
import javax.microedition.rms.RecordStore;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class d {
    private static String a = "Flippy_S60-K";
    private static Vector a = new Vector();
    private static Vector b = new Vector();

    private static boolean b() {
        String[] stringArray = RecordStore.listRecordStores();
        if (stringArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!a.equals(stringArray[i2])) continue;
            return true;
        }
        return false;
    }

    public static boolean a() {
        if (!d.b()) {
            return false;
        }
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)a, (boolean)true);
            int n = recordStore.getNumRecords();
            for (int i2 = 0; i2 < n >> 1; ++i2) {
                String string = new String(recordStore.getRecord((i2 << 1) + 0 + 1));
                byte[] byArray = recordStore.getRecord((i2 << 1) + 1 + 1);
                d.a(string, byArray);
            }
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public static void a() {
        try {
            byte[] byArray;
            byte[] byArray2;
            int n;
            RecordStore recordStore = RecordStore.openRecordStore((String)a, (boolean)true);
            int n2 = recordStore.getNumRecords();
            for (n = 0; n < n2 / 2; ++n) {
                byArray2 = ((String)a.elementAt(n)).getBytes();
                byArray = (byte[])b.elementAt(n);
                recordStore.setRecord(n * 2 + 0 + 1, byArray2, 0, byArray2.length);
                recordStore.setRecord(n * 2 + 1 + 1, byArray, 0, byArray.length);
            }
            for (n = 0; n < a.size() - n2; ++n) {
                byArray2 = ((String)a.elementAt(n + n2)).getBytes();
                byArray = (byte[])b.elementAt(n + n2);
                recordStore.addRecord(byArray2, 0, byArray2.length);
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            recordStore.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            System.out.println(exception);
            return;
        }
    }

    private static byte[] a(String string) {
        string = string.toLowerCase();
        for (int i2 = 0; i2 < a.size(); ++i2) {
            String string2 = (String)a.elementAt(i2);
            if (!string2.equals(string)) continue;
            return (byte[])b.elementAt(i2);
        }
        return null;
    }

    public static int a(String string) {
        byte[] byArray = d.a(string);
        if (byArray != null) {
            int n;
            int n2;
            int n3;
            int n4;
            int n5 = byArray[0] < 0 ? byArray[0] + 256 : byArray[0];
            int n6 = 15 - (n5 & 0xF) + (64 - ((n4 = byArray[1] < 0 ? byArray[1] + 256 : byArray[1]) & 0xF)) + (32 - ((n3 = byArray[2] < 0 ? byArray[2] + 256 : byArray[2]) & 0xF)) + (15 - ((n2 = byArray[3] < 0 ? byArray[3] + 256 : byArray[3]) & 0xF));
            if (n6 != (n = byArray[4] < 0 ? byArray[4] + 256 : byArray[4])) {
                System.out.println("CRC-fail in variable '" + string + "'");
                return 0;
            }
            return (n5 << 24) + (n4 << 16) + (n3 << 8) + (n2 << 0);
        }
        return 0;
    }

    public static void a(String string) {
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)a, (boolean)true);
            int n = recordStore.getNumRecords();
            for (int i2 = 0; i2 < n / 2; ++i2) {
                if (!a.elementAt(i2).equals(string)) continue;
                byte[] byArray = ((String)a.elementAt(i2)).getBytes();
                byte[] byArray2 = (byte[])b.elementAt(i2);
                recordStore.setRecord(i2 * 2 + 0 + 1, byArray, 0, byArray.length);
                recordStore.setRecord(i2 * 2 + 1 + 1, byArray2, 0, byArray2.length);
            }
            recordStore.closeRecordStore();
            return;
        }
        catch (Exception exception) {
            System.out.println(exception);
            return;
        }
    }

    public static void a(String string, int n) {
        int n2 = n >> 24 & 0xFF;
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n >> 0 & 0xFF;
        int n6 = 15 - (n2 & 0xF) + (64 - (n3 & 0xF)) + (32 - (n4 & 0xF)) + (15 - (n5 & 0xF)) & 0xFF;
        byte[] byArray = new byte[]{(byte)n2, (byte)n3, (byte)n4, (byte)n5, (byte)n6};
        d.a(string, byArray);
    }

    private static void a(String string, byte[] byArray) {
        string = string.toLowerCase();
        for (int i2 = 0; i2 < a.size(); ++i2) {
            String string2 = (String)a.elementAt(i2);
            if (!string2.equals(string)) continue;
            b.setElementAt(byArray, i2);
            return;
        }
        a.addElement(string);
        b.addElement(byArray);
    }
}

