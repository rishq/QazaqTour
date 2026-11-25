package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import io.embrace.android.embracesdk.Severity;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y6a implements hij, yaz {
    public final /* synthetic */ hpk b;
    public final cal c;
    public final c9j d;
    public final yq10 e;
    public final a620 f;
    public final dym g;
    public final nij h;
    public final s39 i;
    public final n1v j;
    public final dgn k;
    public final zk3 l;
    public final ptg m;
    public final Object n;
    public volatile Long o;

    public y6a() {
        a4a a4aVar = a4a.a;
        byte b = 0;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-bootstrapper-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            cal calVar = new cal();
            h18.p(jElapsedRealtime, a4a.a(), "bootstrapper-init");
            if (z) {
                Trace.endSection();
            }
            c9j c9jVar = new c9j(((blg) calVar.g()).c(), ((blg) calVar.g()).d());
            yq10 yq10Var = new yq10(calVar, c9jVar);
            a620 a620Var = new a620(calVar, c9jVar);
            dym dymVar = new dym(calVar, c9jVar);
            nij nijVar = new nij(calVar, c9jVar);
            s39 s39Var = new s39((Object) calVar, (Object) c9jVar, (byte) 25);
            n1v n1vVar = new n1v(calVar, c9jVar);
            dgn dgnVar = new dgn(calVar, c9jVar, b);
            zk3 zk3Var = new zk3(calVar, c9jVar);
            ptg ptgVar = new ptg(calVar, c9jVar);
            this.b = ((d9o) calVar.m()).c();
            this.c = calVar;
            this.d = c9jVar;
            this.e = yq10Var;
            this.f = a620Var;
            this.g = dymVar;
            this.h = nijVar;
            this.i = s39Var;
            this.j = n1vVar;
            this.k = dgnVar;
            this.l = zk3Var;
            this.m = ptgVar;
            v2y v2yVar = z6a.a;
            this.n = new Object();
        } catch (Throwable th) {
            h18.p(jElapsedRealtime, a4a.a(), "bootstrapper-init");
            if (z) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public final void a(nwm nwmVar) {
        cal calVar = this.c;
        try {
            if (nwmVar.b()) {
                a4a a4aVar = a4a.a;
                boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
                if (z) {
                    Trace.beginSection("emb-huc-init");
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Class<?> cls = Class.forName("io.embrace.android.embracesdk.instrumentation.huc.HttpUrlConnectionTracker");
                    Object obj = cls.getDeclaredField("INSTANCE").get(null);
                    Method declaredMethod = cls.getDeclaredMethod("registerUrlStreamHandlerFactory", Boolean.TYPE, qtg.class, hym.class, twm.class);
                    ijc ijcVarD = calVar.d();
                    Boolean boolValueOf = Boolean.valueOf(nwmVar.c());
                    qtg qtgVarH = ijcVarD.h();
                    stg stgVarI = ijcVarD.i();
                    uos uosVar = tos.a;
                    declaredMethod.invoke(obj, boolValueOf, qtgVarH, stgVarI.b(uosVar.b(hym.class)), ijcVarD.i().b(uosVar.b(twm.class)));
                } finally {
                    a4a.a().b(SystemClock.elapsedRealtime() - jElapsedRealtime, "huc-init");
                    if (z) {
                        Trace.endSection();
                    }
                }
            }
        } catch (Throwable th) {
            ((zxg) ((blg) calVar.g()).c()).c(twg.d, th);
        }
    }

    public final void b(Context context) {
        context.getClass();
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        boolean z2 = i >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-sdk-start");
        }
        try {
            synchronized (this.n) {
                try {
                    if (!cal.a(this.c, context)) {
                        if (z2) {
                            Trace.endSection();
                            return;
                        }
                        return;
                    }
                    j61.i0(this.c);
                    a4a a4aVar2 = a4a.a;
                    if (i >= 29 && Trace.isEnabled()) {
                        z = true;
                    }
                    if (z) {
                        Trace.beginSection("emb-post-services-setup");
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        new kvf(this.c.g(), this.c.o(), this.c.n(), this, this.c);
                        ((AtomicBoolean) this.d.e).set(true);
                        j61.l0(this.c);
                        j61.f0(this.c);
                        a(((zs5) this.c.o()).b());
                        j61.j0(this.c);
                        j61.A0(this.c);
                        Unit unit = Unit.a;
                        a4a.a().b(SystemClock.elapsedRealtime() - jElapsedRealtime, "post-services-setup");
                        if (z) {
                            Trace.endSection();
                        }
                        j61.g0(this.c, a4a.a().a());
                    } finally {
                        a4a.a().b(SystemClock.elapsedRealtime() - jElapsedRealtime, "post-services-setup");
                        if (z) {
                            Trace.endSection();
                        }
                    }
                } catch (Throwable th) {
                    Log.w("Embrace", "Failed to initialize Embrace SDK", th);
                }
                if (z2) {
                }
            }
        } catch (Throwable th2) {
            if (!z2) {
                throw th2;
            }
            Trace.endSection();
            throw th2;
        }
    }

    @Override // defpackage.hij
    public final void logMessage(String str, Severity severity, Map map) {
        str.getClass();
        severity.getClass();
        map.getClass();
        this.h.logMessage(str, severity, map);
    }

    @Override // defpackage.yaz
    public final v7a startSpan(String str, v7a v7aVar, Long l, nq2 nq2Var) {
        str.getClass();
        nq2Var.getClass();
        return this.b.startSpan(str, v7aVar, l, nq2Var);
    }
}
