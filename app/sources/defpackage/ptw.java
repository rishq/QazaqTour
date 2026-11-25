package defpackage;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ptw extends InputStream {
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ ssw c;

    public ptw(Function0 function0, ssw sswVar) {
        this.b = function0;
        this.c = sswVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (!((Boolean) this.b.invoke()).booleanValue()) {
            return (int) Math.min(this.c.getBuffer().d, 2147483647L);
        }
        k530.n("Underlying source is closed.");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        this.c.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        if (((Boolean) this.b.invoke()).booleanValue()) {
            k530.n("Underlying source is closed.");
            return 0;
        }
        eg4.B(bArr.length, i, i2);
        return this.c.z0(bArr, i, i2 + i);
    }

    public final String toString() {
        return this.c + ".asInputStream()";
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!((Boolean) this.b.invoke()).booleanValue()) {
            ssw sswVar = this.c;
            if (sswVar.x0()) {
                return -1;
            }
            return sswVar.readByte() & 255;
        }
        k530.n("Underlying source is closed.");
        return 0;
    }
}
