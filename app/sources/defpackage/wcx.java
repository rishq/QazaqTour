package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wcx extends ByteArrayOutputStream {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public wcx(t040 t040Var, int i) {
        this.c = t040Var;
        ((ByteArrayOutputStream) this).buf = t040Var.E(Math.max(i, 256));
    }

    public void a(int i) {
        t040 t040Var = (t040) this.c;
        int i2 = ((ByteArrayOutputStream) this).count;
        if (i2 + i <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i3 = i2 + i;
        byte[] bArrE = t040Var.E(i3 + i3);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrE, 0, ((ByteArrayOutputStream) this).count);
        t040Var.B(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrE;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.b) {
            case 1:
                ((t040) this.c).B(((ByteArrayOutputStream) this).buf);
                ((ByteArrayOutputStream) this).buf = null;
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.b) {
            case 1:
                ((t040) this.c).B(((ByteArrayOutputStream) this).buf);
                break;
            default:
                super.finalize();
                break;
        }
    }

    @Override // java.io.ByteArrayOutputStream
    public String toString() {
        switch (this.b) {
            case 0:
                int i = ((ByteArrayOutputStream) this).count;
                if (i > 0) {
                    int i2 = i - 1;
                    if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                        i = i2;
                    }
                }
                try {
                    return new String(((ByteArrayOutputStream) this).buf, 0, i, ((xcx) this.c).c.name());
                } catch (UnsupportedEncodingException e) {
                    k530.h(e);
                    return null;
                }
            default:
                return super.toString();
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i) {
        switch (this.b) {
            case 1:
                synchronized (this) {
                    a(1);
                    super.write(i);
                }
                return;
            default:
                super.write(i);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wcx(xcx xcxVar, int i) {
        super(i);
        this.c = xcxVar;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        switch (this.b) {
            case 1:
                synchronized (this) {
                    a(i2);
                    super.write(bArr, i, i2);
                }
                return;
            default:
                super.write(bArr, i, i2);
                return;
        }
    }
}
