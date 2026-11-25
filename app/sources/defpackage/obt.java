package defpackage;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class obt {
    public static z1s a(String str, usk uskVar) {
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
        usk uskVar2 = uskVar;
        fm3 fm3Var = new fm3();
        charset.getClass();
        fm3Var.T(str, 0, str.length(), charset);
        return new z1s(uskVar2, fm3Var.c, fm3Var, (byte) 1);
    }

    public static z1s b(byte[] bArr, usk uskVar) {
        bArr.getClass();
        fm3 fm3Var = new fm3();
        fm3Var.m417write(bArr, 0, bArr.length);
        return new z1s(uskVar, bArr.length, fm3Var, (byte) 1);
    }
}
