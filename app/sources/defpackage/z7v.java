package defpackage;

import java.util.Base64;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z7v {
    public static final edx a = new edx();

    public static String a(String str) {
        edx edxVar = a;
        edxVar.getClass();
        byte[] bArrDecode = Base64.getDecoder().decode(str);
        bArrDecode.getClass();
        int length = bArrDecode.length;
        byte[] bArr = new byte[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            byte b2 = bArrDecode[i2];
            byte[] bArr2 = edxVar.a;
            bArr[i2] = (byte) (b2 ^ bArr2[i2 % bArr2.length]);
            i++;
            i2++;
        }
        return new String(bArr, Charsets.UTF_8);
    }
}
