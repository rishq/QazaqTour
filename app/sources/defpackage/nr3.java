package defpackage;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nr3 extends FilterInputStream {
    public final /* synthetic */ byte b = 1;
    public long c;
    public long d;

    public nr3(InputStream inputStream, long j) {
        super(inputStream);
        this.d = -1L;
        inputStream.getClass();
        oz50.j("limit must be non-negative", j >= 0);
        this.c = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        long jMin;
        switch (this.b) {
            case 0:
                jMin = Math.min(((FilterInputStream) this).in.available(), this.c);
                break;
            case 1:
            default:
                return super.available();
            case 2:
                jMin = Math.min(((FilterInputStream) this).in.available(), this.c);
                break;
        }
        return (int) jMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        switch (this.b) {
            case 0:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i);
                    this.d = this.c;
                }
                return;
            case 1:
            default:
                super.mark(i);
                return;
            case 2:
                synchronized (this) {
                    ((FilterInputStream) this).in.mark(i);
                    this.d = this.c;
                }
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        switch (this.b) {
            case 0:
                long j = this.c;
                if (j == 0) {
                    return -1;
                }
                int i3 = ((FilterInputStream) this).in.read(bArr, i, (int) Math.min(i2, j));
                if (i3 != -1) {
                    this.c -= (long) i3;
                }
                return i3;
            case 1:
                int i4 = super.read(bArr, i, i2);
                if (i4 != -1) {
                    this.d += (long) i4;
                }
                return i4;
            default:
                long j2 = this.c;
                if (j2 == 0) {
                    return -1;
                }
                int i5 = ((FilterInputStream) this).in.read(bArr, i, (int) Math.min(i2, j2));
                if (i5 != -1) {
                    this.c -= (long) i5;
                }
                return i5;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.b) {
            case 0:
                synchronized (this) {
                    if (!((FilterInputStream) this).in.markSupported()) {
                        throw new IOException("Mark not supported");
                    }
                    if (this.d == -1) {
                        throw new IOException("Mark not set");
                    }
                    ((FilterInputStream) this).in.reset();
                    this.c = this.d;
                }
                return;
            case 1:
            default:
                super.reset();
                return;
            case 2:
                synchronized (this) {
                    if (!((FilterInputStream) this).in.markSupported()) {
                        throw new IOException("Mark not supported");
                    }
                    if (this.d == -1) {
                        throw new IOException("Mark not set");
                    }
                    ((FilterInputStream) this).in.reset();
                    this.c = this.d;
                }
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        switch (this.b) {
            case 0:
                long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.c));
                this.c -= jSkip;
                return jSkip;
            case 1:
            default:
                return super.skip(j);
            case 2:
                long jSkip2 = ((FilterInputStream) this).in.skip(Math.min(j, this.c));
                this.c -= jSkip2;
                return jSkip2;
        }
    }

    public nr3(BufferedInputStream bufferedInputStream, long j) {
        super(bufferedInputStream);
        this.c = j;
    }

    public nr3(InputStream inputStream) {
        super(inputStream);
        this.d = -1L;
        this.c = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.b) {
            case 0:
                if (this.c == 0) {
                    return -1;
                }
                int i = ((FilterInputStream) this).in.read();
                if (i != -1) {
                    this.c--;
                }
                return i;
            case 1:
                int i2 = super.read();
                if (i2 != -1) {
                    this.d++;
                }
                return i2;
            default:
                if (this.c == 0) {
                    return -1;
                }
                int i3 = ((FilterInputStream) this).in.read();
                if (i3 != -1) {
                    this.c--;
                }
                return i3;
        }
    }
}
