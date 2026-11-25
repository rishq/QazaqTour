package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bc3 {
    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        "true".equals(property);
    }

    public static byte[] a(String[] strArr) {
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                strArr2[0] = strArr2[0].substring(1);
                int length = 0;
                for (String str : strArr2) {
                    length += str.length();
                }
                byte[] bArr = new byte[length];
                int i = 0;
                for (String str2 : strArr2) {
                    int length2 = str2.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        bArr[i] = (byte) str2.charAt(i2);
                        i2++;
                        i++;
                    }
                }
                return bArr;
            }
            if (cCharAt == 65535) {
                strArr = (String[]) strArr.clone();
                strArr[0] = strArr[0].substring(1);
            }
        }
        int length3 = 0;
        for (String str3 : strArr) {
            length3 += str3.length();
        }
        byte[] bArr2 = new byte[length3];
        int i3 = 0;
        for (String str4 : strArr) {
            int length4 = str4.length();
            int i4 = 0;
            while (i4 < length4) {
                bArr2[i3] = (byte) str4.charAt(i4);
                i4++;
                i3++;
            }
        }
        for (int i5 = 0; i5 < length3; i5++) {
            bArr2[i5] = (byte) ((bArr2[i5] + 127) & ModuleDescriptor.MODULE_VERSION);
        }
        int i6 = (length3 * 7) / 8;
        byte[] bArr3 = new byte[i6];
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = i7 + 1;
            int i11 = i8 + 1;
            bArr3[i9] = (byte) (((bArr2[i7] & 255) >>> i8) + ((bArr2[i10] & ((1 << i11) - 1)) << (7 - i8)));
            if (i8 == 6) {
                i7 += 2;
                i8 = 0;
            } else {
                i7 = i10;
                i8 = i11;
            }
        }
        return bArr3;
    }
}
