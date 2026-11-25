package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s6t {
    public static r6t a(usk uskVar, byte[] bArr, int i, int i2) {
        bArr.getClass();
        long length = bArr.length;
        long j = i;
        long j2 = i2;
        byte[] bArr2 = ua20.a;
        if ((j | j2) < 0 || j > length || length - j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return new r6t(uskVar, bArr, i2, i);
    }

    public static r6t b(String str, usk uskVar) {
        str.getClass();
        Charset charset = Charsets.UTF_8;
        if (uskVar != null) {
            Pattern pattern = usk.e;
            Charset charsetA = uskVar.a(null);
            if (charsetA == null) {
                try {
                    uskVar = eo1.s(uskVar + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    uskVar = null;
                }
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        return a(uskVar, bytes, 0, bytes.length);
    }

    public static /* synthetic */ r6t c(s6t s6tVar, byte[] bArr, usk uskVar, int i, int i2) {
        if ((i2 & 1) != 0) {
            uskVar = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int length = bArr.length;
        s6tVar.getClass();
        return a(uskVar, bArr, i, length);
    }
}
