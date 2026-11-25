package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pbt implements Closeable {
    public static final obt Companion = new obt();
    private Reader reader;

    @v39
    public static final pbt create(usk uskVar, cs3 cs3Var) {
        Companion.getClass();
        cs3Var.getClass();
        fm3 fm3Var = new fm3();
        fm3Var.G(cs3Var);
        return new z1s(uskVar, cs3Var.d(), fm3Var, (byte) 1);
    }

    public final InputStream byteStream() {
        return source().j1();
    }

    public final cs3 byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            k530.n(d6e.i(jContentLength, "Cannot buffer entire body for content length: "));
            return null;
        }
        ym3 ym3VarSource = source();
        try {
            cs3 cs3VarR0 = ym3VarSource.R0();
            ym3VarSource.close();
            int iD = cs3VarR0.d();
            if (jContentLength == -1 || jContentLength == iD) {
                return cs3VarR0;
            }
            StringBuilder sbN = yjx.n(jContentLength, "Content-Length (", ") and stream length (", iD);
            sbN.append(") disagree");
            throw new IOException(sbN.toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(ym3VarSource, th);
                throw th2;
            }
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            k530.n(d6e.i(jContentLength, "Cannot buffer entire body for content length: "));
            return null;
        }
        ym3 ym3VarSource = source();
        try {
            byte[] bArrV0 = ym3VarSource.v0();
            ym3VarSource.close();
            int length = bArrV0.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrV0;
            }
            StringBuilder sbN = yjx.n(jContentLength, "Content-Length (", ") and stream length (", length);
            sbN.append(") disagree");
            throw new IOException(sbN.toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(ym3VarSource, th);
                throw th2;
            }
        }
    }

    public final Reader charStream() {
        Charset charsetA;
        Reader nbtVar = this.reader;
        if (nbtVar == null) {
            ym3 ym3VarSource = source();
            usk uskVarContentType = contentType();
            if (uskVarContentType == null || (charsetA = uskVarContentType.a(Charsets.UTF_8)) == null) {
                charsetA = Charsets.UTF_8;
            }
            nbtVar = new nbt(ym3VarSource, charsetA);
            this.reader = nbtVar;
        }
        return nbtVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ua20.d(source());
    }

    public abstract long contentLength();

    public abstract usk contentType();

    public ym3 source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }

    public final String string() throws IOException {
        Charset charsetA;
        ym3 ym3VarSource = source();
        try {
            usk uskVarContentType = contentType();
            if (uskVarContentType == null || (charsetA = uskVarContentType.a(Charsets.UTF_8)) == null) {
                charsetA = Charsets.UTF_8;
            }
            String strN0 = ym3VarSource.N0(ua20.s(ym3VarSource, charsetA));
            ym3VarSource.close();
            return strN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(ym3VarSource, th);
                throw th2;
            }
        }
    }

    @v39
    public static final pbt create(usk uskVar, long j, ym3 ym3Var) {
        Companion.getClass();
        ym3Var.getClass();
        return new z1s(uskVar, j, ym3Var, (byte) 1);
    }

    @v39
    public static final pbt create(usk uskVar, String str) {
        Companion.getClass();
        str.getClass();
        return obt.a(str, uskVar);
    }

    @v39
    public static final pbt create(usk uskVar, byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return obt.b(bArr, uskVar);
    }

    public static final pbt create(String str, usk uskVar) {
        Companion.getClass();
        return obt.a(str, uskVar);
    }

    public static final pbt create(byte[] bArr, usk uskVar) {
        Companion.getClass();
        return obt.b(bArr, uskVar);
    }

    public static final pbt create(cs3 cs3Var, usk uskVar) {
        Companion.getClass();
        cs3Var.getClass();
        fm3 fm3Var = new fm3();
        fm3Var.G(cs3Var);
        return new z1s(uskVar, cs3Var.d(), fm3Var, (byte) 1);
    }

    public static final pbt create(ym3 ym3Var, usk uskVar, long j) {
        Companion.getClass();
        ym3Var.getClass();
        return new z1s(uskVar, j, ym3Var, (byte) 1);
    }
}
