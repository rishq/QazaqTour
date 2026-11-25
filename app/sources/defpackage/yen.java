package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yen {
    static {
        new Long(0L);
        new Long(1L);
        new Long(-1L);
        new Integer(0);
        new Integer(1);
        new Integer(-1);
        new Short((short) 0);
        new Short((short) 1);
        new Short((short) -1);
        new Byte((byte) 0);
        new Byte((byte) 1);
        new Byte((byte) -1);
        new Double(0.0d);
        new Double(1.0d);
        new Double(-1.0d);
        new Float(0.0f);
        new Float(1.0f);
        new Float(-1.0f);
    }

    public static boolean a(String str) {
        boolean z;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        boolean z3 = true;
        int i = charArray[0] == '-' ? 1 : 0;
        int i2 = i + 1;
        char c = 'F';
        if (length > i2 && charArray[i] == '0' && charArray[i2] == 'x') {
            int i3 = i + 2;
            if (i3 == length) {
                return false;
            }
            while (i3 < charArray.length) {
                char c2 = charArray[i3];
                if ((c2 < '0' || c2 > '9') && ((c2 < 'a' || c2 > 'f') && (c2 < 'A' || c2 > 'F'))) {
                    return false;
                }
                i3++;
            }
            return true;
        }
        int i4 = length - 1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (true) {
            z = z2;
            boolean z8 = z3;
            if (i >= i4 && (i >= length || !z4 || z5)) {
                if (i >= charArray.length) {
                    return (z4 || !z5) ? z : z8;
                }
                char c3 = charArray[i];
                if (c3 >= '0' && c3 <= '9') {
                    return z8;
                }
                if (c3 != 'e' && c3 != 'E') {
                    if (c3 == '.') {
                        if (z7 || z6) {
                            return z;
                        }
                    } else if (z4 || (c3 != 'd' && c3 != 'D' && c3 != 'f' && c3 != c)) {
                        if ((c3 == 'l' || c3 == 'L') && z5 && !z6) {
                            return z8;
                        }
                    }
                    return z5;
                }
                return z;
            }
            char c4 = charArray[i];
            if (c4 >= '0' && c4 <= '9') {
                z5 = z8;
                z4 = z;
            } else if (c4 == '.') {
                if (z7 || z6) {
                    break;
                }
                z7 = z8;
            } else if (c4 == 'e' || c4 == 'E') {
                if (z6) {
                    return z;
                }
                if (!z5) {
                    return z;
                }
                z4 = z8;
                z6 = z4;
            } else {
                if (c4 != '+' && c4 != '-') {
                    return z;
                }
                if (!z4) {
                    return z;
                }
                z4 = z;
                z5 = z4;
            }
            i++;
            c = 'F';
            z3 = z8;
            z2 = z;
        }
        return z;
    }
}
