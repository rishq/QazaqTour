package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rh8 implements o78, Runnable, Comparable, g9c {
    public c98 A;
    public n78 B;
    public volatile p78 C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;
    public final yna e;
    public final rvq f;
    public e0f i;
    public wgh j;
    public o5r k;
    public loa l;
    public int m;
    public int n;
    public kh9 o;
    public bbo p;
    public koa q;
    public int r;
    public qh8 s;
    public ph8 t;
    public long u;
    public Object v;
    public Thread w;
    public wgh x;
    public wgh y;
    public Object z;
    public final nh8 b = new nh8();
    public final ArrayList c = new ArrayList();
    public final t6x d = new t6x();
    public final mq50 g = new mq50((byte) 23);
    public final dd2 h = new dd2();

    public rh8(yna ynaVar, ko40 ko40Var) {
        this.e = ynaVar;
        this.f = ko40Var;
    }

    @Override // defpackage.o78
    public final void a(wgh wghVar, Exception exc, n78 n78Var, c98 c98Var) {
        n78Var.c();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class clsA = n78Var.a();
        glideException.c = wghVar;
        glideException.d = c98Var;
        glideException.e = clsA;
        this.c.add(glideException);
        if (Thread.currentThread() == this.w) {
            l();
            return;
        }
        this.t = ph8.SWITCH_TO_SOURCE_SERVICE;
        koa koaVar = this.q;
        (koaVar.m ? koaVar.i : koaVar.h).execute(this);
    }

    @Override // defpackage.g9c
    public final t6x b() {
        return this.d;
    }

    @Override // defpackage.o78
    public final void c(wgh wghVar, Object obj, n78 n78Var, c98 c98Var, wgh wghVar2) {
        this.x = wghVar;
        this.z = obj;
        this.B = n78Var;
        this.A = c98Var;
        this.y = wghVar2;
        this.F = wghVar != this.b.a().get(0);
        if (Thread.currentThread() == this.w) {
            f();
            return;
        }
        this.t = ph8.DECODE_DATA;
        koa koaVar = this.q;
        (koaVar.m ? koaVar.i : koaVar.h).execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        rh8 rh8Var = (rh8) obj;
        int iOrdinal = this.k.ordinal() - rh8Var.k.ordinal();
        return iOrdinal == 0 ? this.r - rh8Var.r : iOrdinal;
    }

    public final iat d(n78 n78Var, Object obj, c98 c98Var) {
        if (obj == null) {
            n78Var.c();
            return null;
        }
        try {
            int i = mfj.b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            iat iatVarE = e(obj, c98Var);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + iatVarE, null);
            }
            return iatVarE;
        } finally {
            n78Var.c();
        }
    }

    public final iat e(Object obj, c98 c98Var) {
        Class<?> cls = obj.getClass();
        nh8 nh8Var = this.b;
        x0j x0jVarC = nh8Var.c(cls);
        bbo bboVar = this.p;
        boolean z = c98Var == c98.RESOURCE_DISK_CACHE || nh8Var.r;
        xao xaoVar = dp9.i;
        Boolean bool = (Boolean) bboVar.c(xaoVar);
        if (bool == null || (bool.booleanValue() && !z)) {
            bboVar = new bbo();
            uu3 uu3Var = this.p.b;
            uu3 uu3Var2 = bboVar.b;
            uu3Var2.i(uu3Var);
            uu3Var2.put(xaoVar, Boolean.valueOf(z));
        }
        bbo bboVar2 = bboVar;
        x88 x88VarG = this.i.a().g(obj);
        try {
            return x0jVarC.a(this.m, this.n, x88VarG, bboVar2, new i550(this, c98Var));
        } finally {
            x88VarG.c();
        }
    }

    public final void f() {
        iat iatVarD;
        boolean zB;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.u, "Retrieved data", "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        ocj ocjVar = null;
        try {
            iatVarD = d(this.B, this.z, this.A);
        } catch (GlideException e) {
            wgh wghVar = this.y;
            c98 c98Var = this.A;
            e.c = wghVar;
            e.d = c98Var;
            e.e = null;
            this.c.add(e);
            iatVarD = null;
        }
        if (iatVarD == null) {
            l();
            return;
        }
        c98 c98Var2 = this.A;
        if (iatVarD instanceof flg) {
            ((flg) iatVarD).a();
        }
        boolean z = false;
        if (((ocj) this.g.e) != null) {
            ocjVar = (ocj) ocj.f.acquire();
            ocjVar.e = false;
            ocjVar.d = true;
            ocjVar.c = iatVarD;
            iatVarD = ocjVar;
        }
        n();
        koa koaVar = this.q;
        synchronized (koaVar) {
            koaVar.n = iatVarD;
            koaVar.o = c98Var2;
        }
        synchronized (koaVar) {
            try {
                koaVar.c.a();
                if (koaVar.u) {
                    koaVar.n.c();
                    koaVar.f();
                } else {
                    if (koaVar.b.c.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (koaVar.p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    koaVar.s = new moa(koaVar.n, koaVar.l, true, koaVar.k, koaVar.d);
                    koaVar.p = true;
                    ArrayList<ioa> arrayList = new ArrayList(koaVar.b.c);
                    koaVar.d(arrayList.size() + 1);
                    koaVar.f.d(koaVar, koaVar.k, koaVar.s);
                    for (ioa ioaVar : arrayList) {
                        ioaVar.b.execute(new a6e(koaVar, ioaVar.a, z, (byte) 6));
                    }
                    koaVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.s = qh8.ENCODE;
        try {
            mq50 mq50Var = this.g;
            if (((ocj) mq50Var.e) != null) {
                try {
                    this.e.a().a((wgh) mq50Var.c, new mq50(mq50Var.d, mq50Var.e, (Object) this.p, (byte) 22));
                    ((ocj) mq50Var.e).a();
                } catch (Throwable th2) {
                    ((ocj) mq50Var.e).a();
                    throw th2;
                }
            }
            if (ocjVar != null) {
                ocjVar.a();
            }
            dd2 dd2Var = this.h;
            synchronized (dd2Var) {
                dd2Var.b = true;
                zB = dd2Var.b();
            }
            if (zB) {
                k();
            }
        } catch (Throwable th3) {
            if (ocjVar == null) {
                throw th3;
            }
            ocjVar.a();
            throw th3;
        }
    }

    public final p78 g() {
        int i = oh8.b[this.s.ordinal()];
        nh8 nh8Var = this.b;
        if (i == 1) {
            return new kat(nh8Var, this);
        }
        if (i == 2) {
            return new a78(nh8Var.a(), nh8Var, this);
        }
        if (i == 3) {
            return new zsw(nh8Var, this);
        }
        if (i == 4) {
            return null;
        }
        bwm.w(this.s, "Unrecognized stage: ");
        return null;
    }

    public final qh8 h(qh8 qh8Var) {
        boolean z;
        boolean z2;
        int i = oh8.b[qh8Var.ordinal()];
        if (i == 1) {
            switch (this.o.a) {
                case 0:
                case 2:
                default:
                    z = true;
                    break;
                case 1:
                    z = false;
                    break;
            }
            return z ? qh8.DATA_CACHE : h(qh8.DATA_CACHE);
        }
        if (i == 2) {
            return qh8.SOURCE;
        }
        if (i == 3 || i == 4) {
            return qh8.FINISHED;
        }
        if (i != 5) {
            i1f.i(qh8Var, "Unrecognized stage: ");
            return null;
        }
        switch (this.o.a) {
            case 0:
            default:
                z2 = true;
                break;
            case 1:
            case 2:
                z2 = false;
                break;
        }
        return z2 ? qh8.RESOURCE_CACHE : h(qh8.RESOURCE_CACHE);
    }

    public final void i(long j, String str, String str2) {
        StringBuilder sbV = d6e.v(str, " in ");
        sbV.append(mfj.a(j));
        sbV.append(", load key: ");
        sbV.append(this.l);
        sbV.append(str2 != null ? ", ".concat(str2) : "");
        sbV.append(", thread: ");
        sbV.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbV.toString());
    }

    public final void j() {
        boolean zB;
        n();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.c));
        koa koaVar = this.q;
        synchronized (koaVar) {
            koaVar.q = glideException;
        }
        synchronized (koaVar) {
            try {
                koaVar.c.a();
                if (koaVar.u) {
                    koaVar.f();
                } else {
                    if (koaVar.b.c.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (koaVar.r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    koaVar.r = true;
                    loa loaVar = koaVar.k;
                    ArrayList<ioa> arrayList = new ArrayList(koaVar.b.c);
                    koaVar.d(arrayList.size() + 1);
                    koaVar.f.d(koaVar, loaVar, null);
                    for (ioa ioaVar : arrayList) {
                        ioaVar.b.execute(new d660(koaVar, ioaVar.a, false, (byte) 5));
                    }
                    koaVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dd2 dd2Var = this.h;
        synchronized (dd2Var) {
            dd2Var.c = true;
            zB = dd2Var.b();
        }
        if (zB) {
            k();
        }
    }

    public final void k() {
        dd2 dd2Var = this.h;
        synchronized (dd2Var) {
            dd2Var.b = false;
            dd2Var.a = false;
            dd2Var.c = false;
        }
        mq50 mq50Var = this.g;
        mq50Var.c = null;
        mq50Var.d = null;
        mq50Var.e = null;
        nh8 nh8Var = this.b;
        nh8Var.c = null;
        nh8Var.d = null;
        nh8Var.n = null;
        nh8Var.g = null;
        nh8Var.k = null;
        nh8Var.i = null;
        nh8Var.o = null;
        nh8Var.j = null;
        nh8Var.p = null;
        nh8Var.a.clear();
        nh8Var.l = false;
        nh8Var.b.clear();
        nh8Var.m = false;
        this.D = false;
        this.i = null;
        this.j = null;
        this.p = null;
        this.k = null;
        this.l = null;
        this.q = null;
        this.s = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.u = 0L;
        this.E = false;
        this.v = null;
        this.c.clear();
        this.f.a(this);
    }

    public final void l() {
        this.w = Thread.currentThread();
        int i = mfj.b;
        this.u = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.E && this.C != null && !(zB = this.C.b())) {
            this.s = h(this.s);
            this.C = g();
            if (this.s == qh8.SOURCE) {
                this.t = ph8.SWITCH_TO_SOURCE_SERVICE;
                koa koaVar = this.q;
                (koaVar.m ? koaVar.i : koaVar.h).execute(this);
                return;
            }
        }
        if ((this.s == qh8.FINISHED || this.E) && !zB) {
            j();
        }
    }

    public final void m() {
        int i = oh8.a[this.t.ordinal()];
        if (i == 1) {
            this.s = h(qh8.INITIALIZE);
            this.C = g();
            l();
        } else if (i == 2) {
            l();
        } else if (i == 3) {
            f();
        } else {
            bwm.w(this.t, "Unrecognized run reason: ");
        }
    }

    public final void n() {
        this.d.a();
        if (this.D) {
            i1f.n("Already notified", this.c.isEmpty() ? null : (Throwable) u.f(1, this.c));
        } else {
            this.D = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        n78 n78Var = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        j();
                        if (n78Var != null) {
                            n78Var.c();
                            return;
                        }
                        return;
                    }
                    m();
                    if (n78Var != null) {
                        n78Var.c();
                    }
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.s, th);
                    }
                    if (this.s != qh8.ENCODE) {
                        this.c.add(th);
                        j();
                    }
                    if (!this.E) {
                        throw th;
                    }
                    throw th;
                }
            } catch (lw3 e) {
                throw e;
            }
        } catch (Throwable th2) {
            if (n78Var != null) {
                n78Var.c();
            }
            throw th2;
        }
    }
}
