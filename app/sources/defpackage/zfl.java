package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zfl extends t6t {
    public static final usk e;
    public static final usk f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final cs3 a;
    public final List b;
    public final usk c;
    public long d;

    static {
        Pattern pattern = usk.e;
        e = eo1.s("multipart/mixed");
        eo1.s("multipart/alternative");
        eo1.s("multipart/digest");
        eo1.s("multipart/parallel");
        f = eo1.s(HttpHeaders.Values.MULTIPART_FORM_DATA);
        g = new byte[]{HttpConstants.COLON, HttpConstants.SP};
        h = new byte[]{HttpConstants.CR, 10};
        i = new byte[]{45, 45};
    }

    public zfl(cs3 cs3Var, usk uskVar, List list) {
        cs3Var.getClass();
        uskVar.getClass();
        list.getClass();
        this.a = cs3Var;
        this.b = list;
        Pattern pattern = usk.e;
        this.c = eo1.s(uskVar + "; boundary=" + cs3Var.r());
        this.d = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a(xm3 xm3Var, boolean z) throws EOFException {
        fm3 fm3Var;
        xm3 fm3Var2;
        if (z) {
            fm3Var2 = new fm3();
            fm3Var = fm3Var2;
        } else {
            fm3Var = 0;
            fm3Var2 = xm3Var;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            cs3 cs3Var = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                fm3Var2.getClass();
                fm3Var2.write(bArr);
                fm3Var2.F(cs3Var);
                fm3Var2.write(bArr);
                fm3Var2.write(bArr2);
                if (!z) {
                    return j;
                }
                fm3Var.getClass();
                long j2 = j + fm3Var.c;
                fm3Var.a();
                return j2;
            }
            yfl yflVar = (yfl) list.get(i2);
            vkf vkfVar = yflVar.a;
            t6t t6tVar = yflVar.b;
            fm3Var2.getClass();
            fm3Var2.write(bArr);
            fm3Var2.F(cs3Var);
            fm3Var2.write(bArr2);
            int size2 = vkfVar.size();
            for (int i3 = 0; i3 < size2; i3++) {
                fm3Var2.L(vkfVar.k(i3)).write(g).L(vkfVar.p(i3)).write(bArr2);
            }
            usk uskVarContentType = t6tVar.getContentType();
            if (uskVarContentType != null) {
                fm3Var2.L("Content-Type: ").L(uskVarContentType.a).write(bArr2);
            }
            long jContentLength = t6tVar.contentLength();
            if (jContentLength != -1) {
                fm3Var2.L("Content-Length: ").h0(jContentLength).write(bArr2);
            } else if (z) {
                fm3Var.getClass();
                fm3Var.a();
                return -1L;
            }
            fm3Var2.write(bArr2);
            if (z) {
                j += jContentLength;
            } else {
                t6tVar.writeTo(fm3Var2);
            }
            fm3Var2.write(bArr2);
            i2++;
        }
    }

    @Override // defpackage.t6t
    public final long contentLength() throws EOFException {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jA = a(null, true);
        this.d = jA;
        return jA;
    }

    @Override // defpackage.t6t
    /* JADX INFO: renamed from: contentType */
    public final usk getContentType() {
        return this.c;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) throws EOFException {
        a(xm3Var, false);
    }
}
