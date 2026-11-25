package defpackage;

import io.netty.handler.codec.http.multipart.DefaultHttpDataFactory;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z3g implements ygw {
    public final boolean b;
    public final fm3 c = new fm3();
    public boolean d;
    public final /* synthetic */ c4g e;

    public z3g(c4g c4gVar, boolean z) {
        this.e = c4gVar;
        this.b = z;
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws SocketTimeoutException {
        fm3Var.getClass();
        byte[] bArr = ua20.a;
        fm3 fm3Var2 = this.c;
        fm3Var2.S(fm3Var, j);
        while (fm3Var2.c >= DefaultHttpDataFactory.MINSIZE) {
            a(false);
        }
    }

    public final void a(boolean z) throws SocketTimeoutException {
        long jMin;
        boolean z2;
        c4g c4gVar = this.e;
        synchronized (c4gVar) {
            try {
                c4gVar.l.i();
                while (c4gVar.e >= c4gVar.f && !this.b && !this.d) {
                    try {
                        synchronized (c4gVar) {
                            eta etaVar = c4gVar.m;
                            if (etaVar != null) {
                                break;
                            }
                            try {
                                c4gVar.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                    } catch (Throwable th) {
                        c4gVar.l.l();
                        throw th;
                    }
                }
                c4gVar.l.l();
                c4gVar.b();
                jMin = Math.min(c4gVar.f - c4gVar.e, this.c.c);
                c4gVar.e += jMin;
                z2 = z && jMin == this.c.c;
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.e.l.i();
        try {
            c4g c4gVar2 = this.e;
            c4gVar2.b.g(c4gVar2.a, z2, this.c, jMin);
        } finally {
            this.e.l.l();
        }
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws SocketTimeoutException {
        boolean z;
        c4g c4gVar = this.e;
        byte[] bArr = ua20.a;
        synchronized (c4gVar) {
            if (this.d) {
                return;
            }
            synchronized (c4gVar) {
                z = c4gVar.m == null;
                Unit unit = Unit.a;
            }
            c4g c4gVar2 = this.e;
            if (!c4gVar2.j.b) {
                if (this.c.c > 0) {
                    while (this.c.c > 0) {
                        a(true);
                    }
                } else if (z) {
                    c4gVar2.b.g(c4gVar2.a, true, null, 0L);
                }
            }
            synchronized (this.e) {
                this.d = true;
                Unit unit2 = Unit.a;
            }
            this.e.b.flush();
            this.e.a();
        }
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final void flush() throws SocketTimeoutException {
        c4g c4gVar = this.e;
        byte[] bArr = ua20.a;
        synchronized (c4gVar) {
            c4gVar.b();
            Unit unit = Unit.a;
        }
        while (this.c.c > 0) {
            a(false);
            this.e.b.flush();
        }
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return this.e.l;
    }
}
