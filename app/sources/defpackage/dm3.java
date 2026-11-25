package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dm3 extends OutputStream {
    public final /* synthetic */ fm3 b;

    public dm3(fm3 fm3Var) {
        this.b = fm3Var;
    }

    public final String toString() {
        return this.b + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        this.b.m417write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.b.H(i);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
    }
}
