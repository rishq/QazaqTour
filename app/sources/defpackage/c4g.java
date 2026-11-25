package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;
import kotlin.Unit;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c4g {
    public final int a;
    public final v3g b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final a4g i;
    public final z3g j;
    public final b4g k;
    public final b4g l;
    public eta m;
    public IOException n;

    public c4g(int i, v3g v3gVar, boolean z, boolean z2, vkf vkfVar) {
        v3gVar.getClass();
        this.a = i;
        this.b = v3gVar;
        this.f = v3gVar.s.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new a4g(this, v3gVar.r.a(), z2);
        this.j = new z3g(this, z);
        this.k = new b4g(this);
        this.l = new b4g(this);
        if (vkfVar == null) {
            if (g()) {
                return;
            }
            k530.f("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            k530.f("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(vkfVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = ua20.a;
        synchronized (this) {
            try {
                a4g a4gVar = this.i;
                if (a4gVar.c || !a4gVar.f) {
                    z = false;
                } else {
                    z3g z3gVar = this.j;
                    if (z3gVar.b || z3gVar.d) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(eta.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.b.c(this.a);
        }
    }

    public final void b() throws IOException {
        z3g z3gVar = this.j;
        if (z3gVar.d) {
            k530.n("stream closed");
            return;
        }
        if (z3gVar.b) {
            k530.n("stream finished");
            return;
        }
        eta etaVar = this.m;
        if (etaVar != null) {
            IOException iOException = this.n;
            if (iOException == null) {
                throw new StreamResetException(etaVar);
            }
        }
    }

    public final void c(eta etaVar, IOException iOException) {
        etaVar.getClass();
        if (d(etaVar, iOException)) {
            v3g v3gVar = this.b;
            v3gVar.getClass();
            v3gVar.y.h(this.a, etaVar);
        }
    }

    public final boolean d(eta etaVar, IOException iOException) {
        byte[] bArr = ua20.a;
        synchronized (this) {
            if (this.m != null) {
                return false;
            }
            this.m = etaVar;
            this.n = iOException;
            notifyAll();
            if (this.i.c && this.j.b) {
                return false;
            }
            Unit unit = Unit.a;
            this.b.c(this.a);
            return true;
        }
    }

    public final void e(eta etaVar) {
        etaVar.getClass();
        if (d(etaVar, null)) {
            this.b.h(this.a, etaVar);
        }
    }

    public final z3g f() {
        synchronized (this) {
            try {
                if (!this.h && !g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != null) {
                return false;
            }
            a4g a4gVar = this.i;
            if (a4gVar.c || a4gVar.f) {
                z3g z3gVar = this.j;
                if ((z3gVar.b || z3gVar.d) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(vkf vkfVar, boolean z) {
        boolean zH;
        vkfVar.getClass();
        byte[] bArr = ua20.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(vkfVar);
                }
                if (z) {
                    this.i.c = true;
                }
                zH = h();
                notifyAll();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.c(this.a);
    }
}
