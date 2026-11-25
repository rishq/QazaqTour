package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xb6 extends FilterInputStream {
    public final long b;
    public int c;

    public xb6(InputStream inputStream, long j) {
        super(inputStream);
        this.b = j;
    }

    public final void a(int i) throws IOException {
        int i2 = this.c;
        if (i >= 0) {
            this.c = i2 + i;
            return;
        }
        long j = this.b;
        if (j - ((long) i2) <= 0) {
            return;
        }
        StringBuilder sbP = fbu.p(j, "Failed to read all expected data, expected: ", ", but read: ");
        sbP.append(this.c);
        throw new IOException(sbP.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.b - ((long) this.c), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        i = super.read();
        a(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        a(i3);
        return i3;
    }
}
