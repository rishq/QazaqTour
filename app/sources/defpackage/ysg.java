package defpackage;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ysg extends InputStream {
    public final InputStream b;
    public final pym c;
    public final Timer d;
    public long f;
    public long e = -1;
    public long g = -1;

    public ysg(InputStream inputStream, pym pymVar, Timer timer) {
        this.d = timer;
        this.b = inputStream;
        this.c = pymVar;
        this.f = ((oym) pymVar.e.c).H();
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        try {
            return this.b.available();
        } catch (IOException e) {
            Timer timer = this.d;
            pym pymVar = this.c;
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        pym pymVar = this.c;
        Timer timer = this.d;
        long jA = timer.a();
        if (this.g == -1) {
            this.g = jA;
        }
        try {
            this.b.close();
            long j = this.e;
            if (j != -1) {
                pymVar.j(j);
            }
            long j2 = this.f;
            if (j2 != -1) {
                kym kymVar = pymVar.e;
                kymVar.k();
                ((oym) kymVar.c).b0(j2);
            }
            pymVar.k(this.g);
            pymVar.b();
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.b.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.b.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        Timer timer = this.d;
        pym pymVar = this.c;
        try {
            int i = this.b.read();
            long jA = timer.a();
            if (this.f == -1) {
                this.f = jA;
            }
            if (i == -1 && this.g == -1) {
                this.g = jA;
                pymVar.k(jA);
                pymVar.b();
                return i;
            }
            long j = this.e + 1;
            this.e = j;
            pymVar.j(j);
            return i;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        try {
            this.b.reset();
        } catch (IOException e) {
            Timer timer = this.d;
            pym pymVar = this.c;
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        Timer timer = this.d;
        pym pymVar = this.c;
        try {
            long jSkip = this.b.skip(j);
            long jA = timer.a();
            if (this.f == -1) {
                this.f = jA;
            }
            if (jSkip == -1 && this.g == -1) {
                this.g = jA;
                pymVar.k(jA);
                return jSkip;
            }
            long j2 = this.e + jSkip;
            this.e = j2;
            pymVar.j(j2);
            return jSkip;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        Timer timer = this.d;
        pym pymVar = this.c;
        try {
            int i3 = this.b.read(bArr, i, i2);
            long jA = timer.a();
            if (this.f == -1) {
                this.f = jA;
            }
            if (i3 == -1 && this.g == -1) {
                this.g = jA;
                pymVar.k(jA);
                pymVar.b();
                return i3;
            }
            long j = this.e + ((long) i3);
            this.e = j;
            pymVar.j(j);
            return i3;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        Timer timer = this.d;
        pym pymVar = this.c;
        try {
            int i = this.b.read(bArr);
            long jA = timer.a();
            if (this.f == -1) {
                this.f = jA;
            }
            if (i == -1 && this.g == -1) {
                this.g = jA;
                pymVar.k(jA);
                pymVar.b();
                return i;
            }
            long j = this.e + ((long) i);
            this.e = j;
            pymVar.j(j);
            return i;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }
}
