package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mbt implements Closeable {
    public final int b;
    public final String c;
    public final HashMap d;
    public String e;
    public final InputStream f;
    public final Closeable[] g;
    public boolean h;

    public mbt(int i, String str, HashMap map, InputStream inputStream, Closeable... closeableArr) {
        this.b = i;
        this.c = str;
        this.d = map;
        this.f = inputStream;
        this.g = closeableArr;
    }

    public final String a() throws IOException {
        String str = this.e;
        if (str != null) {
            return str;
        }
        InputStream inputStream = this.f;
        if (inputStream == null) {
            return null;
        }
        if ("gzip".equals((String) this.d.get("Content-Encoding"))) {
            String strL = r9j.L(new GZIPInputStream(inputStream));
            this.e = strL;
            return strL;
        }
        String strL2 = r9j.L(inputStream);
        this.e = strL2;
        return strL2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.h) {
            return;
        }
        this.h = true;
    }

    public final String toString() {
        return "Response{code=" + this.b + ", message='" + this.c + "', body='" + this.e + "', headers=" + this.d + CoreConstants.CURLY_RIGHT;
    }
}
