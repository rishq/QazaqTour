package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zna {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final j0f a;
    public final ir5 b;
    public final qnj c;
    public final ov9 d;
    public final gj e;
    public final yna f;
    public final t040 g;
    public final n640 h;

    public zna(qnj qnjVar, ykg ykgVar, i0f i0fVar, i0f i0fVar2, i0f i0fVar3, i0f i0fVar4) {
        this.c = qnjVar;
        yna ynaVar = new yna(ykgVar, (byte) 0);
        this.f = ynaVar;
        n640 n640Var = new n640((byte) 4);
        this.h = n640Var;
        synchronized (this) {
            synchronized (n640Var) {
                n640Var.f = this;
            }
        }
        this.b = new ir5();
        this.a = new j0f((byte) 1);
        ov9 ov9Var = new ov9();
        ov9Var.e = uwm.I(150, new kx50((Object) ov9Var, (byte) 19));
        ov9Var.b = i0fVar;
        ov9Var.c = i0fVar2;
        ov9Var.d = i0fVar3;
        ov9Var.f = i0fVar4;
        ov9Var.g = this;
        ov9Var.h = this;
        this.d = ov9Var;
        this.g = new t040(ynaVar);
        gj gjVar = new gj();
        gjVar.c = new Handler(Looper.getMainLooper(), new f73((byte) 2));
        this.e = gjVar;
        qnjVar.e = this;
    }

    public static void c(String str, long j, loa loaVar) {
        StringBuilder sbV = d6e.v(str, " in ");
        sbV.append(mfj.a(j));
        sbV.append("ms, key: ");
        sbV.append(loaVar);
        Log.v("Engine", sbV.toString());
    }

    public static void f(iat iatVar) {
        if (iatVar instanceof moa) {
            ((moa) iatVar).b();
        } else {
            k530.l("Cannot release anything but an EngineResource");
        }
    }

    public final mq50 a(e0f e0fVar, Object obj, wgh wghVar, int i2, int i3, Class cls, Class cls2, o5r o5rVar, kh9 kh9Var, uu3 uu3Var, boolean z, boolean z2, bbo bboVar, boolean z3, boolean z4, tfw tfwVar, Executor executor) {
        long jElapsedRealtimeNanos;
        if (i) {
            int i4 = mfj.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        loa loaVar = new loa(obj, wghVar, i2, i3, uu3Var, cls, cls2, bboVar);
        synchronized (this) {
            try {
                moa moaVarB = b(loaVar, z3, jElapsedRealtimeNanos);
                if (moaVarB == null) {
                    return g(e0fVar, obj, wghVar, i2, i3, cls, cls2, o5rVar, kh9Var, uu3Var, z, z2, bboVar, z3, z4, tfwVar, executor, loaVar, jElapsedRealtimeNanos);
                }
                tfwVar.i(moaVarB, c98.MEMORY_CACHE);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final moa b(loa loaVar, boolean z, long j) {
        moa moaVar;
        Object obj;
        zna znaVar;
        loa loaVar2;
        moa moaVar2;
        if (z) {
            n640 n640Var = this.h;
            synchronized (n640Var) {
                wd wdVar = (wd) ((HashMap) n640Var.d).get(loaVar);
                if (wdVar == null) {
                    moaVar = null;
                } else {
                    moaVar = (moa) wdVar.get();
                    if (moaVar == null) {
                        n640Var.p(wdVar);
                    }
                }
            }
            if (moaVar != null) {
                moaVar.a();
            }
            if (moaVar != null) {
                if (i) {
                    c("Loaded resource from active resources", j, loaVar);
                }
                return moaVar;
            }
            qnj qnjVar = this.c;
            synchronized (qnjVar) {
                nnj nnjVar = (nnj) ((LinkedHashMap) qnjVar.d).remove(loaVar);
                if (nnjVar == null) {
                    obj = null;
                } else {
                    qnjVar.c -= (long) nnjVar.b;
                    obj = nnjVar.a;
                }
            }
            iat iatVar = (iat) obj;
            if (iatVar == null) {
                znaVar = this;
                loaVar2 = loaVar;
                moaVar2 = null;
            } else if (iatVar instanceof moa) {
                moaVar2 = (moa) iatVar;
                znaVar = this;
                loaVar2 = loaVar;
            } else {
                znaVar = this;
                loaVar2 = loaVar;
                moaVar2 = new moa(iatVar, true, true, loaVar2, znaVar);
            }
            if (moaVar2 != null) {
                moaVar2.a();
                znaVar.h.k(loaVar2, moaVar2);
            }
            if (moaVar2 != null) {
                if (i) {
                    c("Loaded resource from cache", j, loaVar2);
                }
                return moaVar2;
            }
        }
        return null;
    }

    public final synchronized void d(koa koaVar, loa loaVar, moa moaVar) {
        if (moaVar != null) {
            try {
                if (moaVar.b) {
                    this.h.k(loaVar, moaVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        j0f j0fVar = this.a;
        j0fVar.getClass();
        koaVar.getClass();
        HashMap map = j0fVar.a;
        if (koaVar == map.get(loaVar)) {
            map.remove(loaVar);
        }
    }

    public final void e(wgh wghVar, moa moaVar) {
        n640 n640Var = this.h;
        synchronized (n640Var) {
            wd wdVar = (wd) ((HashMap) n640Var.d).remove(wghVar);
            if (wdVar != null) {
                wdVar.c = null;
                wdVar.clear();
            }
        }
        if (moaVar.b) {
        } else {
            this.e.f(moaVar, false);
        }
    }

    public final mq50 g(e0f e0fVar, Object obj, wgh wghVar, int i2, int i3, Class cls, Class cls2, o5r o5rVar, kh9 kh9Var, uu3 uu3Var, boolean z, boolean z2, bbo bboVar, boolean z3, boolean z4, tfw tfwVar, Executor executor, loa loaVar, long j) {
        i0f i0fVar;
        koa koaVar = (koa) this.a.a.get(loaVar);
        if (koaVar != null) {
            koaVar.a(tfwVar, executor);
            if (i) {
                c("Added to existing load", j, loaVar);
            }
            return new mq50(this, tfwVar, koaVar);
        }
        koa koaVar2 = (koa) ((ko40) this.d.e).acquire();
        synchronized (koaVar2) {
            koaVar2.k = loaVar;
            koaVar2.l = z3;
            koaVar2.m = z4;
        }
        t040 t040Var = this.g;
        rh8 rh8Var = (rh8) ((ko40) t040Var.e).acquire();
        int i4 = t040Var.d;
        t040Var.d = i4 + 1;
        nh8 nh8Var = rh8Var.b;
        yna ynaVar = rh8Var.e;
        nh8Var.c = e0fVar;
        nh8Var.d = obj;
        nh8Var.n = wghVar;
        nh8Var.e = i2;
        nh8Var.f = i3;
        nh8Var.p = kh9Var;
        nh8Var.g = cls;
        nh8Var.h = ynaVar;
        nh8Var.k = cls2;
        nh8Var.o = o5rVar;
        nh8Var.i = bboVar;
        nh8Var.j = uu3Var;
        nh8Var.q = z;
        nh8Var.r = z2;
        rh8Var.i = e0fVar;
        rh8Var.j = wghVar;
        rh8Var.k = o5rVar;
        rh8Var.l = loaVar;
        rh8Var.m = i2;
        rh8Var.n = i3;
        rh8Var.o = kh9Var;
        rh8Var.p = bboVar;
        rh8Var.q = koaVar2;
        rh8Var.r = i4;
        rh8Var.t = ph8.INITIALIZE;
        rh8Var.v = obj;
        j0f j0fVar = this.a;
        j0fVar.getClass();
        j0fVar.a.put(loaVar, koaVar2);
        koaVar2.a(tfwVar, executor);
        synchronized (koaVar2) {
            koaVar2.t = rh8Var;
            qh8 qh8VarH = rh8Var.h(qh8.INITIALIZE);
            if (qh8VarH == qh8.RESOURCE_CACHE || qh8VarH == qh8.DATA_CACHE) {
                i0fVar = koaVar2.g;
            } else {
                i0fVar = koaVar2.m ? koaVar2.i : koaVar2.h;
            }
            i0fVar.execute(rh8Var);
        }
        if (i) {
            c("Started new load", j, loaVar);
        }
        return new mq50(this, tfwVar, koaVar2);
    }
}
