package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import kotlin.Unit;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a4g implements tsw {
    public final long b;
    public boolean c;
    public final fm3 d = new fm3();
    public final fm3 e = new fm3();
    public boolean f;
    public final /* synthetic */ c4g g;

    public a4g(c4g c4gVar, long j, boolean z) {
        this.g = c4gVar;
        this.b = j;
        this.c = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        c4g c4gVar = this.g;
        synchronized (c4gVar) {
            this.f = true;
            fm3 fm3Var = this.e;
            j = fm3Var.c;
            fm3Var.a();
            c4gVar.notifyAll();
            Unit unit = Unit.a;
        }
        if (j > 0) {
            c4g c4gVar2 = this.g;
            byte[] bArr = ua20.a;
            c4gVar2.b.f(j);
        }
        this.g.a();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009e A[LOOP:0: B:4:0x000d->B:47:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:76:0x00a2 A[SYNTHETIC] */
    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws Throwable {
        eta etaVar;
        Throwable streamResetException;
        boolean z;
        long j2;
        long j3;
        fm3Var.getClass();
        long j4 = 0;
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        while (true) {
            c4g c4gVar = this.g;
            synchronized (c4gVar) {
                c4gVar.k.i();
                try {
                    synchronized (c4gVar) {
                        etaVar = c4gVar.m;
                    }
                    if (z) {
                        if (j3 != -1) {
                            return j3;
                        }
                        if (streamResetException == null) {
                            return -1L;
                        }
                        throw streamResetException;
                    }
                    j4 = j2;
                } catch (Throwable th) {
                    c4gVar.k.l();
                    throw th;
                }
            }
            if (etaVar != null && !this.c) {
                streamResetException = c4gVar.n;
                if (streamResetException == null) {
                    synchronized (c4gVar) {
                        eta etaVar2 = c4gVar.m;
                        etaVar2.getClass();
                        streamResetException = new StreamResetException(etaVar2);
                    }
                }
                throw th;
            }
            streamResetException = null;
            if (this.f) {
                throw new IOException("stream closed");
            }
            fm3 fm3Var2 = this.e;
            long j5 = fm3Var2.c;
            z = false;
            if (j5 > j4) {
                j3 = fm3Var2.read(fm3Var, Math.min(j, j5));
                long j6 = c4gVar.c + j3;
                c4gVar.c = j6;
                j2 = j4;
                long j7 = j6 - c4gVar.d;
                if (streamResetException == null && j7 >= c4gVar.b.r.a() / 2) {
                    c4gVar.b.i(c4gVar.a, j7);
                    c4gVar.d = c4gVar.c;
                }
            } else {
                j2 = j4;
                if (!this.c && streamResetException == null) {
                    try {
                        c4gVar.wait();
                        z = true;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                j3 = -1;
            }
            c4gVar.k.l();
            Unit unit = Unit.a;
            if (z) {
                if (j3 != -1) {
                    return j3;
                }
                if (streamResetException == null) {
                    return -1L;
                }
                throw streamResetException;
            }
            j4 = j2;
        }
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.g.k;
    }
}
