package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f98 extends InputStream {
    public final d98 b;
    public final j98 c;
    public boolean e = false;
    public boolean f = false;
    public final byte[] d = new byte[1];

    public f98(d98 d98Var, j98 j98Var) {
        this.b = d98Var;
        this.c = j98Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f) {
            return;
        }
        this.b.close();
        this.f = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ln1.F(!this.f);
        boolean z = this.e;
        d98 d98Var = this.b;
        if (!z) {
            d98Var.e(this.c);
            this.e = true;
        }
        int i3 = d98Var.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.d;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
