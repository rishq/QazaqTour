package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wbr {
    public static final String l = tgj.f("Processor");
    public final Context b;
    public final kt5 c;
    public final i930 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public wbr(Context context, kt5 kt5Var, i930 i930Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = kt5Var;
        this.d = i930Var;
        this.e = workDatabase;
    }

    public static boolean d(String str, la30 la30Var, int i) {
        if (la30Var == null) {
            tgj.d().a(l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        la30Var.r = i;
        la30Var.h();
        la30Var.q.cancel(true);
        if (la30Var.f == null || !(la30Var.q.b instanceof p2)) {
            tgj.d().a(la30.s, "WorkSpec " + la30Var.e + " is already done. Not interrupting.");
        } else {
            la30Var.f.stop(i);
        }
        tgj.d().a(l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(a0b a0bVar) {
        synchronized (this.k) {
            this.j.add(a0bVar);
        }
    }

    public final la30 b(String str) {
        la30 la30Var = (la30) this.f.remove(str);
        boolean z = la30Var != null;
        if (!z) {
            la30Var = (la30) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        try {
                            this.b.startService(j3y.e(this.b));
                        } catch (Throwable th) {
                            tgj.d().c(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return la30Var;
    }

    public final la30 c(String str) {
        la30 la30Var = (la30) this.f.get(str);
        return la30Var == null ? (la30) this.g.get(str) : la30Var;
    }

    public final void e(a0b a0bVar) {
        synchronized (this.k) {
            this.j.remove(a0bVar);
        }
    }

    public final void f(r830 r830Var) {
        this.d.d.execute(new c9i(this, r830Var, (byte) 27));
    }

    public final void g(String str, cud cudVar) {
        synchronized (this.k) {
            try {
                tgj.d().e(l, "Moving WorkSpec (" + str + ") to the foreground");
                la30 la30Var = (la30) this.g.remove(str);
                if (la30Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = nq20.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f.put(str, la30Var);
                    uf30.H(this.b, j3y.c(this.b, ghz.c(la30Var.e), cudVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(o4x o4xVar, c9j c9jVar) {
        boolean z;
        r830 r830Var = o4xVar.a;
        final String str = r830Var.a;
        final ArrayList arrayList = new ArrayList();
        t930 t930Var = (t930) this.e.w(new de1(new Callable() { // from class: vbr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = this.b.e;
                z930 z930VarF = workDatabase.F();
                String str2 = str;
                arrayList.addAll(z930VarF.m(str2));
                return workDatabase.E().m(str2);
            }
        }, (byte) 17));
        if (t930Var == null) {
            tgj.d().g(l, "Didn't find WorkSpec for id " + r830Var);
            f(r830Var);
            return false;
        }
        synchronized (this.k) {
            try {
                synchronized (this.k) {
                    z = c(str) != null;
                }
                if (z) {
                    Set set = (Set) this.h.get(str);
                    if (((o4x) set.iterator().next()).a.b == r830Var.b) {
                        set.add(o4xVar);
                        tgj.d().a(l, "Work " + r830Var + " is already enqueued for processing");
                    } else {
                        f(r830Var);
                    }
                    return false;
                }
                if (t930Var.t != r830Var.b) {
                    f(r830Var);
                    return false;
                }
                dr5 dr5Var = new dr5(this.b, this.c, this.d, this, this.e, t930Var, arrayList);
                if (c9jVar != null) {
                    dr5Var.h = c9jVar;
                }
                la30 la30Var = new la30(dr5Var);
                puv puvVar = la30Var.p;
                puvVar.k(new er5(this, puvVar, la30Var, (byte) 6), this.d.d);
                this.g.put(str, la30Var);
                HashSet hashSet = new HashSet();
                hashSet.add(o4xVar);
                this.h.put(str, hashSet);
                this.d.a.execute(la30Var);
                tgj.d().a(l, wbr.class.getSimpleName() + ": processing " + r830Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
