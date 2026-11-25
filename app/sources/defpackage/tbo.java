package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tbo {
    public static final char[] a;
    public static final byte[] b;
    public static final boolean[] c;

    static {
        char[] cArr = new char[512];
        for (int i = 0; i < 256; i++) {
            cArr[i] = "0123456789abcdef".charAt(i >>> 4);
            cArr[i | 256] = "0123456789abcdef".charAt(i & 15);
        }
        a = cArr;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i2 = 0; i2 < 16; i2++) {
            bArr["0123456789abcdef".charAt(i2)] = (byte) i2;
        }
        b = bArr;
        boolean[] zArr = new boolean[65535];
        int i3 = 48;
        while (i3 < 103) {
            zArr[i3] = i3 <= 57 || 97 <= i3;
            i3++;
        }
        c = zArr;
    }

    public static void a(byte b2, char[] cArr, int i) {
        int i2 = b2 & 255;
        char[] cArr2 = a;
        cArr[i] = cArr2[i2];
        cArr[i + 1] = cArr2[i2 | 256];
    }

    public static void b(long j, char[] cArr, int i) {
        a((byte) ((j >> 56) & 255), cArr, i);
        a((byte) ((j >> 48) & 255), cArr, i + 2);
        a((byte) ((j >> 40) & 255), cArr, i + 4);
        a((byte) ((j >> 32) & 255), cArr, i + 6);
        a((byte) ((j >> 24) & 255), cArr, i + 8);
        a((byte) ((j >> 16) & 255), cArr, i + 10);
        a((byte) ((j >> 8) & 255), cArr, i + 12);
        a((byte) (j & 255), cArr, i + 14);
    }
}
