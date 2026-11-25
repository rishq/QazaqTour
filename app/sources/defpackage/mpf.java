package defpackage;

import kotlin.text.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mpf {
    public static final int[] a;
    public static final long[] b;

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        a = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        b = jArr;
    }

    public static final void a(int i, int i2, String str) {
        int i3 = i2 - i;
        if (i3 < 1) {
            str.getClass();
            StringBuilder sbM = yjx.m(i, "Expected at least 1 hexadecimal digits at index ", ", but was \"", str.substring(i, i2), "\" of length ");
            sbM.append(i3);
            throw new NumberFormatException(sbM.toString());
        }
        if (i3 > 16) {
            int i4 = (i3 + i) - 16;
            while (i < i4) {
                if (str.charAt(i) != '0') {
                    StringBuilder sbO = fbu.o(i, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    sbO.append(str.charAt(i));
                    sbO.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(sbO.toString());
                }
                i++;
            }
        }
    }

    public static final long b(String str, upf upfVar) {
        str.getClass();
        upfVar.getClass();
        int length = str.length();
        r3 r3Var = v3.b;
        int length2 = str.length();
        r3Var.getClass();
        int length3 = 0;
        r3.a(0, length, length2);
        tpf tpfVar = upfVar.c;
        if (tpfVar.b) {
            a(0, length, str);
            return c(0, length, str);
        }
        String str2 = tpfVar.a;
        boolean z = tpfVar.c;
        if (length - str2.length() <= 0) {
            throw new NumberFormatException(u.j("Expected a hexadecimal number with prefix \"", str2, "\" and suffix \"\", but was ", str.substring(0, length)));
        }
        if (str2.length() != 0) {
            int length4 = str2.length();
            for (int i = 0; i < length4; i++) {
                if (!a.b(str2.charAt(i), str.charAt(i), z)) {
                    int length5 = str2.length() + 0;
                    if (length5 <= length) {
                        length = length5;
                    }
                    str.getClass();
                    String strSubstring = str.substring(0, length);
                    StringBuilder sbW = rr4.w("Expected ", "prefix", " \"", str2, "\" at index ");
                    sbW.append(0);
                    sbW.append(", but was ");
                    sbW.append(strSubstring);
                    throw new NumberFormatException(sbW.toString());
                }
            }
            length3 = str2.length();
        }
        a(length3, length, str);
        return c(str2.length(), length, str);
    }

    public static final long c(int i, int i2, String str) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') == 0) {
                long j3 = b[cCharAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            StringBuilder sbO = fbu.o(i, "Expected a hexadecimal digit at index ", ", but was ");
            sbO.append(str.charAt(i));
            throw new NumberFormatException(sbO.toString());
        }
        return j;
    }
}
