package defpackage;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zsg extends OutputStream {
    public final OutputStream b;
    public final Timer c;
    public final pym d;
    public long e = -1;

    public zsg(OutputStream outputStream, pym pymVar, Timer timer) {
        this.b = outputStream;
        this.d = pymVar;
        this.c = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        long j = this.e;
        pym pymVar = this.d;
        if (j != -1) {
            pymVar.g(j);
        }
        Timer timer = this.c;
        long jA = timer.a();
        kym kymVar = pymVar.e;
        kymVar.k();
        ((oym) kymVar.c).Z(jA);
        try {
            this.b.close();
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.b.flush();
        } catch (IOException e) {
            Timer timer = this.c;
            pym pymVar = this.d;
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        pym pymVar = this.d;
        try {
            this.b.write(i);
            long j = this.e + 1;
            this.e = j;
            pymVar.g(j);
        } catch (IOException e) {
            rr4.A(this.c, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        pym pymVar = this.d;
        try {
            this.b.write(bArr);
            long length = this.e + ((long) bArr.length);
            this.e = length;
            pymVar.g(length);
        } catch (IOException e) {
            rr4.A(this.c, pymVar, pymVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        pym pymVar = this.d;
        try {
            this.b.write(bArr, i, i2);
            long j = this.e + ((long) i2);
            this.e = j;
            pymVar.g(j);
        } catch (IOException e) {
            rr4.A(this.c, pymVar, pymVar);
            throw e;
        }
    }
}
