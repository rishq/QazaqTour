package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m1b extends InputStream {
    public final InputStream b;
    public int c = Pow2.MAX_POW2;

    public m1b(InputStream inputStream) {
        this.b = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.b.read();
        if (i == -1) {
            this.c = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.b.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.b.read(bArr);
        if (i == -1) {
            this.c = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.b.read(bArr, i, i2);
        if (i3 == -1) {
            this.c = 0;
        }
        return i3;
    }
}
