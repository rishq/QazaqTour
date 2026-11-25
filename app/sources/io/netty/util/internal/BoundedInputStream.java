package io.netty.util.internal;

import defpackage.i1f;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class BoundedInputStream extends FilterInputStream {
    private final int maxBytesRead;
    private int numRead;

    public BoundedInputStream(InputStream inputStream, int i) {
        super(inputStream);
        this.maxBytesRead = ObjectUtil.checkPositive(i, "maxRead");
    }

    private void checkMaxBytesRead() throws IOException {
        if (this.numRead <= this.maxBytesRead) {
            return;
        }
        i1f.f(this.numRead, "Maximum number of bytes read: ");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        checkMaxBytesRead();
        int i3 = super.read(bArr, i, Math.min(i2, (this.maxBytesRead - this.numRead) + 1));
        if (i3 != -1) {
            this.numRead += i3;
        }
        return i3;
    }

    public BoundedInputStream(InputStream inputStream) {
        this(inputStream, 8192);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        checkMaxBytesRead();
        int i = super.read();
        if (i != -1) {
            this.numRead++;
        }
        return i;
    }
}
