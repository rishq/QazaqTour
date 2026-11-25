package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h1s extends OutputStream {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public h1s(FileOutputStream fileOutputStream) {
        this.c = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.b) {
            case 0:
                ((i1s) this.c).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                i1s i1sVar = (i1s) obj;
                if (!i1sVar.d) {
                    i1sVar.flush();
                }
                break;
            default:
                ((FileOutputStream) obj).flush();
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return ((i1s) this.c) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.b;
        Object obj = this.c;
        bArr.getClass();
        switch (b) {
            case 0:
                i1s i1sVar = (i1s) obj;
                if (!i1sVar.d) {
                    i1sVar.c.m417write(bArr, i, i2);
                    i1sVar.a();
                } else {
                    k530.n("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(bArr, i, i2);
                break;
        }
    }

    public h1s(i1s i1sVar) {
        this.c = i1sVar;
    }

    private final void a() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.b) {
            case 1:
                bArr.getClass();
                ((FileOutputStream) this.c).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                i1s i1sVar = (i1s) obj;
                if (!i1sVar.d) {
                    i1sVar.c.H((byte) i);
                    i1sVar.a();
                } else {
                    k530.n("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(i);
                break;
        }
    }
}
