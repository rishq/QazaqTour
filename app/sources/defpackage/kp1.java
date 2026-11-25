package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.fragment.app.q;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kp1 implements Application.ActivityLifecycleCallbacks {
    public static final b71 r = b71.d();
    public static volatile kp1 s;
    public final WeakHashMap b;
    public final WeakHashMap c;
    public final WeakHashMap d;
    public final WeakHashMap e;
    public final HashMap f;
    public final HashSet g;
    public final HashSet h;
    public final AtomicInteger i;
    public final ar00 j;
    public final ws5 k;
    public final jy9 l;
    public Timer m;
    public Timer n;
    public aq1 o;
    public boolean p;
    public boolean q;

    public kp1(ar00 ar00Var, jy9 jy9Var) {
        ws5 ws5VarE = ws5.e();
        b71 b71Var = l0e.e;
        this.b = new WeakHashMap();
        this.c = new WeakHashMap();
        this.d = new WeakHashMap();
        this.e = new WeakHashMap();
        this.f = new HashMap();
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new AtomicInteger(0);
        this.o = aq1.BACKGROUND;
        this.p = false;
        this.q = true;
        this.j = ar00Var;
        this.l = jy9Var;
        this.k = ws5VarE;
    }

    public static kp1 a() {
        if (s == null) {
            synchronized (kp1.class) {
                try {
                    if (s == null) {
                        s = new kp1(ar00.t, new jy9((byte) 29));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return s;
    }

    public final void b(String str) {
        synchronized (this.f) {
            try {
                Long l = (Long) this.f.get(str);
                HashMap map = this.f;
                if (l == null) {
                    map.put(str, 1L);
                } else {
                    map.put(str, Long.valueOf(l.longValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.h) {
            try {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    if (((a4d) it.next()) != null) {
                        try {
                            z3d.a();
                        } catch (IllegalStateException e) {
                            a4d.a.g("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Activity activity) {
        yao yaoVar;
        WeakHashMap weakHashMap = this.e;
        Trace trace = (Trace) weakHashMap.get(activity);
        if (trace == null) {
            return;
        }
        weakHashMap.remove(activity);
        l0e l0eVar = (l0e) this.c.get(activity);
        un8 un8Var = l0eVar.b;
        HashMap map = l0eVar.c;
        b71 b71Var = l0e.e;
        if (l0eVar.d) {
            if (!map.isEmpty()) {
                b71Var.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
                map.clear();
            }
            yao yaoVarA = l0eVar.a();
            try {
                un8Var.L(l0eVar.a);
            } catch (IllegalArgumentException | NullPointerException e) {
                if ((e instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                    throw e;
                }
                b71Var.g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e.toString());
                yaoVarA = new yao();
            }
            ((oh9) un8Var.c).c = new SparseIntArray[9];
            l0eVar.d = false;
            yaoVar = yaoVarA;
        } else {
            b71Var.a("Cannot stop because no recording was started");
            yaoVar = new yao();
        }
        if (yaoVar.b()) {
            vxu.a(trace, (k0e) yaoVar.a());
            trace.stop();
        } else {
            r.g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        }
    }

    public final void e(String str, Timer timer, Timer timer2) {
        if (this.k.o()) {
            gaz gazVarM = jaz.M();
            gazVarM.s(str);
            gazVarM.q(timer.b);
            gazVarM.r(timer.b(timer2));
            xup xupVarA = SessionManager.getInstance().perfSession().a();
            gazVarM.k();
            ((jaz) gazVarM.c).y(xupVarA);
            int andSet = this.i.getAndSet(0);
            synchronized (this.f) {
                try {
                    HashMap map = this.f;
                    gazVarM.k();
                    ((jaz) gazVarM.c).K().putAll(map);
                    if (andSet != 0) {
                        gazVarM.p(andSet, a76.TRACE_STARTED_NOT_STOPPED.toString());
                    }
                    this.f.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.j.c((jaz) gazVarM.i(), aq1.FOREGROUND_BACKGROUND);
        }
    }

    public final void f(Activity activity) {
        if (this.k.o()) {
            l0e l0eVar = new l0e(activity);
            this.c.put(activity, l0eVar);
            if (activity instanceof q) {
                ezd ezdVar = new ezd(this.l, this.j, this, l0eVar);
                this.d.put(activity, ezdVar);
                ((q) activity).getSupportFragmentManager().c0(ezdVar, true);
            }
        }
    }

    public final void g(aq1 aq1Var) {
        this.o = aq1Var;
        synchronized (this.g) {
            try {
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    jp1 jp1Var = (jp1) ((WeakReference) it.next()).get();
                    if (jp1Var != null) {
                        jp1Var.onUpdateAppState(this.o);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.c.remove(activity);
        WeakHashMap weakHashMap = this.d;
        if (weakHashMap.containsKey(activity)) {
            ((q) activity).getSupportFragmentManager().q0((swd) weakHashMap.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.b.isEmpty()) {
                this.m = new Timer();
                this.b.put(activity, Boolean.TRUE);
                if (this.q) {
                    g(aq1.FOREGROUND);
                    c();
                    this.q = false;
                } else {
                    e(b76.BACKGROUND_TRACE_NAME.toString(), this.n, this.m);
                    g(aq1.FOREGROUND);
                }
            } else {
                this.b.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        try {
            if (this.k.o()) {
                if (!this.c.containsKey(activity)) {
                    f(activity);
                }
                ((l0e) this.c.get(activity)).b();
                Trace trace = new Trace("_st_".concat(activity.getClass().getSimpleName()), this.j, this.l, this);
                trace.start();
                this.e.put(activity, trace);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        d(activity);
        if (this.b.containsKey(activity)) {
            this.b.remove(activity);
            if (this.b.isEmpty()) {
                this.n = new Timer();
                e(b76.FOREGROUND_TRACE_NAME.toString(), this.m, this.n);
                g(aq1.BACKGROUND);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
