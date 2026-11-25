package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.google.android.gms.internal.ads.zzhs;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jx2 implements xhx, epk, f560, js60 {
    public Object b;
    public boolean c;
    public boolean d;
    public Object e;
    public Object f;
    public Object g;

    @Override // defpackage.xhx
    public void a() {
        j6l j6lVar = (j6l) this.g;
        d74 d74Var = (d74) this.f;
        if (this.d) {
            si3.E(d74Var.f, new IllegalStateException("'onComplete' was called after the publisher already signalled being in a terminal state"));
            return;
        }
        this.d = true;
        if (this.c) {
            if (j6lVar == j6l.FIRST_OR_DEFAULT || j6lVar == j6l.FIRST || !(d74Var.p() instanceof q6n)) {
                return;
            }
            ect ectVar = gct.c;
            d74Var.resumeWith(this.b);
            return;
        }
        if (j6lVar == j6l.FIRST_OR_DEFAULT || j6lVar == j6l.SINGLE_OR_DEFAULT) {
            ect ectVar2 = gct.c;
            d74Var.resumeWith(null);
        } else if (d74Var.p() instanceof q6n) {
            ect ectVar3 = gct.c;
            d74Var.resumeWith(new fct(new NoSuchElementException("No value received via onNext for " + j6lVar)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.f560, defpackage.c060
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public lpi mo550b() {
        ck40 ck40Var;
        ck40 ck40VarA;
        hm50 hm50Var = (hm50) this.e;
        String str = (String) this.b;
        List list = (List) this.f;
        Bundle bundle = (Bundle) this.g;
        boolean z = this.c;
        boolean z2 = this.d;
        sp40 sp40Var = new sp40();
        if (z2) {
            if (((Boolean) qb40.d.c.a(xa40.D1)).booleanValue()) {
                try {
                    ck40VarA = hm50Var.g.a(str);
                } catch (RemoteException e) {
                    zvz.O("Couldn't create RTB adapter : ", e);
                    ck40Var = null;
                }
            } else {
                aj50 aj50Var = hm50Var.f;
                aj50Var.getClass();
                try {
                    aj50Var.a.put(str, aj50Var.b.a(str));
                } catch (RemoteException e2) {
                    zvz.O("Couldn't create RTB adapter : ", e2);
                }
                ConcurrentHashMap concurrentHashMap = hm50Var.f.a;
                ck40VarA = concurrentHashMap.containsKey(str) ? (ck40) concurrentHashMap.get(str) : null;
            }
            ck40Var = ck40VarA;
        } else {
            ck40VarA = hm50Var.g.a(str);
            ck40Var = ck40VarA;
        }
        if (ck40Var == null) {
            qa40 qa40Var = xa40.t1;
            qb40 qb40Var = qb40.d;
            if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                throw null;
            }
            int i = ej50.f;
            synchronized (ej50.class) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("name", str);
                        jSONObject.put("signal_error", "Adapter failed to instantiate");
                        if (((Boolean) qb40Var.c.a(xa40.z1)).booleanValue()) {
                            jSONObject.put("signal_error_code", 1);
                        }
                        sp40Var.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return sp40Var;
        }
        g470.A.getClass();
        ej50 ej50Var = new ej50(str, ck40Var, sp40Var, SystemClock.elapsedRealtime());
        qa40 qa40Var2 = xa40.y1;
        qb40 qb40Var2 = qb40.d;
        if (((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue()) {
            hm50Var.b.schedule(new kd50((Object) ej50Var, (byte) 3), ((Long) qb40Var2.c.a(xa40.r1)).longValue(), TimeUnit.MILLISECONDS);
        }
        if (z) {
            if (((Boolean) qb40Var2.c.a(xa40.F1)).booleanValue()) {
                hm50Var.a.a(new dm50(hm50Var, ck40Var, bundle, list, ej50Var, sp40Var));
                return sp40Var;
            }
            ck40Var.U0(new ngn(hm50Var.d), hm50Var.j, bundle, (Bundle) list.get(0), hm50Var.e.e, ej50Var);
            return sp40Var;
        }
        synchronized (ej50Var) {
            if (ej50Var.e) {
                return sp40Var;
            }
            try {
                if (((Boolean) qb40Var2.c.a(xa40.z1)).booleanValue()) {
                    ej50Var.c.put("signal_error_code", 0);
                }
            } catch (JSONException unused2) {
            }
            ej50Var.b.a(ej50Var.c);
            ej50Var.e = true;
            return sp40Var;
        }
    }

    @Override // defpackage.epk
    public boolean c() {
        if (this.c) {
            return false;
        }
        epk epkVar = (epk) this.g;
        epkVar.getClass();
        return epkVar.c();
    }

    @Override // defpackage.epk
    public khq d() {
        epk epkVar = (epk) this.g;
        return epkVar != null ? epkVar.d() : (khq) ((a2x) this.e).e;
    }

    @Override // defpackage.xhx
    public void e(bix bixVar) {
        if (((bix) this.e) != null) {
            synchronized (this) {
                bixVar.cancel();
                Unit unit = Unit.a;
            }
        } else {
            this.e = bixVar;
            ((d74) this.f).i(new z5(this, bixVar, (byte) 3));
            j6l j6lVar = (j6l) this.g;
            synchronized (this) {
                bixVar.request((j6lVar == j6l.FIRST || j6lVar == j6l.FIRST_OR_DEFAULT) ? 1L : Long.MAX_VALUE);
                Unit unit2 = Unit.a;
            }
        }
    }

    @Override // defpackage.epk
    public void f(khq khqVar) {
        epk epkVar = (epk) this.g;
        if (epkVar != null) {
            epkVar.f(khqVar);
            khqVar = ((epk) this.g).d();
        }
        ((a2x) this.e).f(khqVar);
    }

    @Override // defpackage.xhx
    public void g(Object obj) {
        bix bixVar = (bix) this.e;
        d74 d74Var = (d74) this.f;
        if (bixVar == null) {
            si3.E(d74Var.f, new IllegalStateException("'onNext' was called before 'onSubscribe'"));
            return;
        }
        if (this.d) {
            si3.E(d74Var.f, new IllegalStateException("'onNext' was called after the publisher already signalled being in a terminal state"));
            return;
        }
        int i = ix2.a[((j6l) this.g).ordinal()];
        if (i == 1 || i == 2) {
            if (this.c) {
                si3.E(((d74) this.f).f, new IllegalStateException("Only a single value was requested in '" + ((j6l) this.g) + "', but the publisher provided more"));
                return;
            }
            this.c = true;
            synchronized (this) {
                bixVar.cancel();
                Unit unit = Unit.a;
            }
            d74 d74Var2 = (d74) this.f;
            ect ectVar = gct.c;
            d74Var2.resumeWith(obj);
            return;
        }
        if (i != 3 && i != 4 && i != 5) {
            k530.a();
            return;
        }
        j6l j6lVar = (j6l) this.g;
        if ((j6lVar != j6l.SINGLE && j6lVar != j6l.SINGLE_OR_DEFAULT) || !this.c) {
            this.b = obj;
            this.c = true;
            return;
        }
        synchronized (this) {
            bixVar.cancel();
            Unit unit2 = Unit.a;
        }
        if (((d74) this.f).p() instanceof q6n) {
            d74 d74Var3 = (d74) this.f;
            ect ectVar2 = gct.c;
            d74Var3.resumeWith(new fct(new IllegalArgumentException("More than one onNext value for " + ((j6l) this.g))));
        }
    }

    @Override // defpackage.epk
    public long h() {
        if (this.c) {
            return ((a2x) this.e).h();
        }
        epk epkVar = (epk) this.g;
        epkVar.getClass();
        return epkVar.h();
    }

    @Override // defpackage.js60
    public ra40 i() {
        js60 js60Var = (js60) this.g;
        return js60Var != null ? js60Var.i() : (ra40) ((a2x) this.e).e;
    }

    @Override // defpackage.js60
    public boolean j() {
        if (this.c) {
            return false;
        }
        js60 js60Var = (js60) this.g;
        js60Var.getClass();
        return js60Var.j();
    }

    @Override // defpackage.js60
    public void k(ra40 ra40Var) {
        js60 js60Var = (js60) this.g;
        if (js60Var != null) {
            js60Var.k(ra40Var);
            ra40Var = ((js60) this.g).i();
        }
        ((a2x) this.e).k(ra40Var);
    }

    public void m(final int i, final long j, final ge geVar) {
        synchronized (this.b) {
            this.g = ((ScheduledExecutorService) this.f).schedule(new Runnable() { // from class: wy2
                @Override // java.lang.Runnable
                public final void run() {
                    ge geVar2 = geVar;
                    jx2 jx2Var = this.b;
                    boolean z = jx2Var.d;
                    xy2 xy2Var = (xy2) jx2Var.e;
                    if (z) {
                        return;
                    }
                    try {
                        geVar2.invoke();
                    } catch (Exception unused) {
                        int i2 = i + 1;
                        long j2 = i2;
                        xy2Var.getClass();
                        if (j2 < 8) {
                            jx2Var.m(i2, (long) Math.min(j * 1.5f, 10000.0f), geVar2);
                        }
                    }
                }
            }, j, TimeUnit.MILLISECONDS);
            Unit unit = Unit.a;
        }
    }

    public void n() {
        synchronized (this.b) {
            try {
                if (!this.d) {
                    this.d = true;
                    ScheduledFuture scheduledFuture = (ScheduledFuture) this.g;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(f63 f63Var) {
        epk epkVar;
        epk epkVarJ = f63Var.j();
        if (epkVarJ == null || epkVarJ == (epkVar = (epk) this.g)) {
            return;
        }
        if (epkVar != null) {
            throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.g = epkVarJ;
        this.f = f63Var;
        ((ipk) epkVarJ).f((khq) ((a2x) this.e).e);
    }

    @Override // defpackage.xhx
    public void onError(Throwable th) {
        d74 d74Var = (d74) this.f;
        if (this.d) {
            si3.E(d74Var.f, new IllegalStateException("'onError' was called after the publisher already signalled being in a terminal state"));
            return;
        }
        this.d = true;
        ect ectVar = gct.c;
        d74Var.resumeWith(hzg.p(th));
    }

    public void p(gm60 gm60Var) {
        js60 js60Var;
        js60 js60VarV = gm60Var.v();
        if (js60VarV == null || js60VarV == (js60Var = (js60) this.g)) {
            return;
        }
        if (js60Var != null) {
            throw new zzhs(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.g = js60VarV;
        this.f = gm60Var;
        ((q070) js60VarV).k((ra40) ((a2x) this.e).e);
    }

    @Override // defpackage.js60
    public long b() {
        if (this.c) {
            return ((a2x) this.e).b();
        }
        js60 js60Var = (js60) this.g;
        js60Var.getClass();
        return js60Var.b();
    }
}
