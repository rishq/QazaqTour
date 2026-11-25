package defpackage;

import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kj50 {
    public static String a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        long jD = d(0, bArr) & 67108863;
        int i = 3;
        long jD2 = (d(3, bArr) >> 2) & 67108611;
        long jD3 = (d(6, bArr) >> 4) & 67092735;
        long jD4 = (d(9, bArr) >> 6) & 66076671;
        long jD5 = (d(12, bArr) >> 8) & 1048575;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = ((j10 >> 26) * 5) + j5;
                long j13 = j12 >> 26;
                long j14 = j12 & 67108863;
                long j15 = j14 + 5;
                long j16 = (j2 & 67108863) + j13;
                long j17 = j16 + (j15 >> 26);
                long j18 = j7 + (j17 >> 26);
                long j19 = j9 + (j18 >> 26);
                long j20 = (j11 + (j19 >> 26)) - 67108864;
                long j21 = j20 >> 63;
                long j22 = ~j21;
                long j23 = (j16 & j21) | (j17 & 67108863 & j22);
                long j24 = (j7 & j21) | (j18 & 67108863 & j22);
                long j25 = (j9 & j21) | (j19 & 67108863 & j22);
                long jD6 = d(16, bArr) + (((j15 & 67108863 & j22) | (j14 & j21) | (j23 << 26)) & 4294967295L);
                long jD7 = d(20, bArr);
                long jD8 = d(24, bArr);
                long jD9 = d(28, bArr) + (((j25 >> 18) | (((j11 & j21) | (j20 & j22)) << 8)) & 4294967295L);
                byte[] bArr4 = new byte[16];
                f(0, jD6 & 4294967295L, bArr4);
                long j26 = jD7 + (((j23 >> 6) | (j24 << 20)) & 4294967295L) + (jD6 >> 32);
                f(4, j26 & 4294967295L, bArr4);
                long j27 = jD8 + (((j25 << 14) | (j24 >> 12)) & 4294967295L) + (j26 >> 32);
                f(8, j27 & 4294967295L, bArr4);
                f(12, (jD9 + (j27 >> 32)) & 4294967295L, bArr4);
                return bArr4;
            }
            int iMin = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long j28 = jD5 * 5;
            long j29 = jD4 * 5;
            long j30 = jD3 * 5;
            long jD10 = j5 + (d(0, bArr3) & 67108863);
            long jD11 = j2 + ((d(i, bArr3) >> 2) & 67108863);
            long jD12 = j + ((d(6, bArr3) >> 4) & 67108863);
            long jD13 = j3 + ((d(9, bArr3) >> 6) & 67108863);
            long j31 = jD2;
            long jD14 = j4 + (((d(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j32 = jD11 * jD;
            long j33 = jD11 * j31;
            long j34 = jD12 * jD;
            long j35 = jD11 * jD3;
            long j36 = jD12 * j31;
            long j37 = jD13 * jD;
            long j38 = jD11 * jD4;
            long j39 = jD12 * jD3;
            long j40 = jD13 * j31;
            long j41 = jD14 * jD;
            long j42 = (jD2 * 5 * jD14) + (jD13 * j30) + (jD12 * j29) + (jD11 * j28) + (jD10 * jD);
            long j43 = j42 & 67108863;
            long j44 = jD13 * j29;
            long j45 = j30 * jD14;
            long j46 = j45 + j44 + (jD12 * j28) + (jD10 * j31) + j32 + (j42 >> 26);
            long j47 = j29 * jD14;
            long j48 = j47 + (jD13 * j28) + (jD10 * jD3) + j33 + j34 + (j46 >> 26);
            long j49 = (jD14 * j28) + (jD10 * jD4) + j35 + j36 + j37 + (j48 >> 26);
            long j50 = (jD10 * jD5) + j38 + j39 + j40 + j41 + (j49 >> 26);
            long j51 = ((j50 >> 26) * 5) + j43;
            j2 = (j46 & 67108863) + (j51 >> 26);
            i2 += 16;
            j = j48 & 67108863;
            j3 = j49 & 67108863;
            j4 = j50 & 67108863;
            j5 = j51 & 67108863;
            jD2 = j31;
            i = 3;
        }
    }

    public static boolean c(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static long d(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((long) (((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16))) & 4294967295L;
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void f(int i, long j, byte[] bArr) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
