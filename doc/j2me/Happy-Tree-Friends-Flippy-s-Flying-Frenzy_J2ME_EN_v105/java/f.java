/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.util.Vector;

public final class f {
    private static Vector a = new Vector();
    private static Vector b = new Vector();

    public static void a() {
        try {
            String string = "/res/language.txt";
            DataInputStream dataInputStream = new DataInputStream(string.getClass().getResourceAsStream(string));
            int n = dataInputStream.readUnsignedShort();
            if (n != 65534) {
                System.out.println("Not a valid UNICODE file.");
            } else {
                boolean bl = false;
                while (!bl) {
                    boolean bl2 = true;
                    String string2 = "";
                    Character c2 = null;
                    while (bl2) {
                        try {
                            Character c3 = new Character((char)(dataInputStream.readUnsignedByte() + (dataInputStream.readUnsignedByte() << 8)));
                            if (c2 == null) {
                                c2 = c3;
                            }
                            if (c3.charValue() != '\n' && c3.charValue() != '\r') {
                                if (c3.charValue() == 'n' && string2.charAt(string2.length() - 1) == '\\') {
                                    string2 = string2.substring(0, string2.length() - 1);
                                    string2 = string2 + "\n";
                                } else {
                                    string2 = string2 + c3;
                                }
                            }
                            if (c3.charValue() == '\n' && c2.charValue() == '\r') {
                                bl2 = false;
                            }
                            c2 = c3;
                        }
                        catch (Exception exception) {
                            bl2 = false;
                            bl = true;
                        }
                    }
                    if (string2 == null) continue;
                    String string3 = string2;
                    string3.trim();
                    if (string3.equals("")) continue;
                    String string4 = string3.substring(0, string3.indexOf("=")).trim();
                    String string5 = string3.substring(string3.indexOf("=") + 1, string3.length()).trim();
                    string5 = string5.substring(1, string5.length() - 1);
                    a.addElement(string4);
                    b.addElement(string5);
                }
            }
            return;
        }
        catch (Exception exception) {
            System.out.println(exception);
            return;
        }
    }

    public static String a(String string) {
        int n = a.size();
        for (int i2 = 0; i2 < n; ++i2) {
            String string2 = (String)a.elementAt(i2);
            if (!string2.equals(string)) continue;
            if ((String)b.elementAt(i2) == null) {
                System.out.println("Could not find '" + string + "'");
            }
            return (String)b.elementAt(i2);
        }
        System.out.println("Could not find '" + string + "'");
        return string;
    }
}

