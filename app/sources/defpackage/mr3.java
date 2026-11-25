package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mr3 extends OutputStream {
    public final /* synthetic */ byte b;

    public final String toString() {
        switch (this.b) {
        }
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        switch (this.b) {
            case 0:
                bArr.getClass();
                ln1.D(i, i2 + i, bArr.length);
                break;
            default:
                bArr.getClass();
                oz50.n(i, i2 + i, bArr.length);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.b) {
            case 0:
                bArr.getClass();
                break;
            default:
                bArr.getClass();
                break;
        }
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        byte b = this.b;
    }
}
