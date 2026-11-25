package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class as4 extends q2j {
    public static final char[] d;
    public static final char[] e = {'T', 'N', GMTDateParser.ANY, 'E'};
    public static final char[] f = {'/', CoreConstants.COLON_CHAR, '+', CoreConstants.DOT};
    public static final char g;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        d = cArr;
        g = cArr[0];
    }

    @Override // defpackage.q2j
    public final boolean[] K(String str) {
        int i;
        int length = str.length();
        char c = g;
        if (length < 2) {
            str = c + str + c;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = d;
            boolean zT = zr4.T(cArr, upperCase);
            boolean zT2 = zr4.T(cArr, upperCase2);
            char[] cArr2 = e;
            boolean zT3 = zr4.T(cArr2, upperCase);
            boolean zT4 = zr4.T(cArr2, upperCase2);
            if (zT) {
                if (!zT2) {
                    k530.l("Invalid start/end guards: ".concat(str));
                    return null;
                }
            } else if (!zT3) {
                if (zT2 || zT4) {
                    k530.l("Invalid start/end guards: ".concat(str));
                    return null;
                }
                str = c + str + c;
            } else if (!zT4) {
                k530.l("Invalid start/end guards: ".concat(str));
                return null;
            }
        }
        int i2 = 20;
        for (int i3 = 1; i3 < str.length() - 1; i3++) {
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '-' || str.charAt(i3) == '$') {
                i2 += 9;
            } else {
                if (!zr4.T(f, str.charAt(i3))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                i2 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i2];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i6 = 0;
            while (true) {
                char[] cArr3 = zr4.c;
                if (i6 >= 20) {
                    i = 0;
                    break;
                }
                if (upperCase3 == cArr3[i6]) {
                    i = zr4.d[i6];
                    break;
                }
                i6++;
            }
            int i7 = 0;
            int i8 = 0;
            boolean z = true;
            while (i7 < 7) {
                zArr[i4] = z;
                i4++;
                if (((i >> (6 - i7)) & 1) == 0 || i8 == 1) {
                    z = !z;
                    i7++;
                    i8 = 0;
                } else {
                    i8++;
                }
            }
            if (i5 < str.length() - 1) {
                zArr[i4] = false;
                i4++;
            }
        }
        return zArr;
    }
}
