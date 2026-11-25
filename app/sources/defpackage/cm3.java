package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cm3 extends InputStream {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ym3 c;

    public /* synthetic */ cm3(ym3 ym3Var, byte b) {
        this.b = b;
        this.c = ym3Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.b;
        ym3 ym3Var = this.c;
        switch (b) {
            case 0:
                return (int) Math.min(((fm3) ym3Var).c, 2147483647L);
            default:
                j1s j1sVar = (j1s) ym3Var;
                if (!j1sVar.d) {
                    return (int) Math.min(j1sVar.c.c, 2147483647L);
                }
                k530.n("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.b) {
            case 0:
                break;
            default:
                ((j1s) this.c).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b = this.b;
        ym3 ym3Var = this.c;
        switch (b) {
            case 0:
                fm3 fm3Var = (fm3) ym3Var;
                if (fm3Var.c > 0) {
                    return fm3Var.readByte() & 255;
                }
                return -1;
            default:
                j1s j1sVar = (j1s) ym3Var;
                fm3 fm3Var2 = j1sVar.c;
                if (j1sVar.d) {
                    k530.n("closed");
                    return 0;
                }
                if (fm3Var2.c == 0 && j1sVar.b.read(fm3Var2, 8192L) == -1) {
                    return -1;
                }
                return fm3Var2.readByte() & 255;
        }
    }

    public final String toString() {
        byte b = this.b;
        ym3 ym3Var = this.c;
        switch (b) {
            case 0:
                return ((fm3) ym3Var) + ".inputStream()";
            default:
                return ((j1s) ym3Var) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.b) {
            case 1:
                outputStream.getClass();
                j1s j1sVar = (j1s) this.c;
                fm3 fm3Var = j1sVar.c;
                if (j1sVar.d) {
                    k530.n("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (fm3Var.c == 0 && j1sVar.b.read(fm3Var, 8192L) == -1) {
                        return j;
                    }
                    long j2 = fm3Var.c;
                    j += j2;
                    o41.h(j2, 0L, j2);
                    pbv pbvVar = fm3Var.b;
                    while (j2 > 0) {
                        pbvVar.getClass();
                        int iMin = (int) Math.min(j2, pbvVar.c - pbvVar.b);
                        outputStream.write(pbvVar.a, pbvVar.b, iMin);
                        int i = pbvVar.b + iMin;
                        pbvVar.b = i;
                        long j3 = iMin;
                        fm3Var.c -= j3;
                        j2 -= j3;
                        if (i == pbvVar.c) {
                            pbv pbvVarA = pbvVar.a();
                            fm3Var.b = pbvVarA;
                            vcv.a(pbvVar);
                            pbvVar = pbvVarA;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    private final void a() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.b;
        ym3 ym3Var = this.c;
        bArr.getClass();
        switch (b) {
            case 0:
                return ((fm3) ym3Var).read(bArr, i, i2);
            default:
                j1s j1sVar = (j1s) ym3Var;
                fm3 fm3Var = j1sVar.c;
                if (!j1sVar.d) {
                    o41.h(bArr.length, i, i2);
                    if (fm3Var.c == 0 && j1sVar.b.read(fm3Var, 8192L) == -1) {
                        return -1;
                    }
                    return fm3Var.read(bArr, i, i2);
                }
                k530.n("closed");
                return 0;
        }
    }
}
