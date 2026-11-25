package bo.p000app;

import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
final class u0 {
    final String a;
    final long[] b;
    boolean c;
    o0.c d;
    long e;
    private final int f;
    private final File g;

    public u0(String str, int i, File file) {
        this.a = str;
        this.f = i;
        this.g = file;
        this.b = new long[i];
    }

    public File a(int i) {
        return new File(this.g, this.a + "." + i);
    }

    public File b(int i) {
        return new File(this.g, this.a + "." + i + DiskFileUpload.postfix);
    }

    public IOException a(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public void b(String[] strArr) throws IOException {
        if (strArr.length == this.f) {
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw a(strArr);
                }
            }
            return;
        }
        throw a(strArr);
    }
}
