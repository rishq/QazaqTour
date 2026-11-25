package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v3g implements Closeable {
    public static final suv B;
    public final LinkedHashSet A;
    public final m3g b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final mey h;
    public final ley i;
    public final ley j;
    public final ley k;
    public final jy9 l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public final suv r;
    public suv s;
    public long t;
    public long u;
    public long v;
    public long w;
    public final Socket x;
    public final d4g y;
    public final i6 z;

    static {
        suv suvVar = new suv();
        suvVar.b(7, 65535);
        suvVar.b(5, 16384);
        B = suvVar;
    }

    public v3g(k3g k3gVar) {
        this.b = (m3g) k3gVar.h;
        String str = k3gVar.b;
        if (str == null) {
            Intrinsics.l("connectionName");
            throw null;
        }
        this.d = str;
        this.f = 3;
        mey meyVar = (mey) k3gVar.d;
        this.h = meyVar;
        ley leyVarD = meyVar.d();
        this.i = leyVarD;
        this.j = meyVar.d();
        this.k = meyVar.d();
        this.l = jy9.F;
        suv suvVar = new suv();
        suvVar.b(7, 16777216);
        this.r = suvVar;
        suv suvVar2 = B;
        this.s = suvVar2;
        this.w = suvVar2.a();
        Socket socket = (Socket) k3gVar.e;
        if (socket == null) {
            Intrinsics.l("socket");
            throw null;
        }
        this.x = socket;
        i1s i1sVar = (i1s) k3gVar.g;
        if (i1sVar == null) {
            Intrinsics.l("sink");
            throw null;
        }
        this.y = new d4g(i1sVar);
        j1s j1sVar = (j1s) k3gVar.f;
        if (j1sVar == null) {
            Intrinsics.l("source");
            throw null;
        }
        this.z = new i6(this, new y3g(j1sVar), (byte) 2);
        this.A = new LinkedHashSet();
        int i = k3gVar.c;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            leyVarD.c(new s3g(str.concat(" ping"), this, nanos, (byte) 0), nanos);
        }
    }

    public final void a(eta etaVar, eta etaVar2, IOException iOException) {
        int i;
        Object[] array;
        etaVar.getClass();
        etaVar2.getClass();
        byte[] bArr = ua20.a;
        try {
            e(etaVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.c.isEmpty()) {
                    array = null;
                } else {
                    array = this.c.values().toArray(new c4g[0]);
                    this.c.clear();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        c4g[] c4gVarArr = (c4g[]) array;
        if (c4gVarArr != null) {
            for (c4g c4gVar : c4gVarArr) {
                try {
                    c4gVar.c(etaVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.y.close();
        } catch (IOException unused3) {
        }
        try {
            this.x.close();
        } catch (IOException unused4) {
        }
        this.i.f();
        this.j.f();
        this.k.f();
    }

    public final synchronized c4g b(int i) {
        return (c4g) this.c.get(Integer.valueOf(i));
    }

    public final synchronized c4g c(int i) {
        c4g c4gVar;
        c4gVar = (c4g) this.c.remove(Integer.valueOf(i));
        notifyAll();
        return c4gVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(eta.NO_ERROR, eta.CANCEL, null);
    }

    public final void e(eta etaVar) {
        etaVar.getClass();
        synchronized (this.y) {
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                int i = this.e;
                Unit unit = Unit.a;
                this.y.e(i, etaVar, ua20.a);
            }
        }
    }

    public final synchronized void f(long j) {
        long j2 = this.t + j;
        this.t = j2;
        long j3 = j2 - this.u;
        if (j3 >= this.r.a() / 2) {
            i(0, j3);
            this.u += j3;
        }
    }

    public final void flush() {
        this.y.flush();
    }

    public final void g(int i, boolean z, fm3 fm3Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.y.b(z, i, fm3Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.v;
                            j3 = this.w;
                            if (j2 >= j3) {
                                if (!this.c.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.y.d);
                j4 = iMin;
                this.v += j4;
                Unit unit = Unit.a;
            }
            j -= j4;
            this.y.b(z && j == 0, i, fm3Var, iMin);
        }
    }

    public final void h(int i, eta etaVar) {
        etaVar.getClass();
        this.i.c(new t3g(this.d + '[' + i + "] writeSynReset", this, i, etaVar), 0L);
    }

    public final void i(int i, long j) {
        this.i.c(new u3g(this.d + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
