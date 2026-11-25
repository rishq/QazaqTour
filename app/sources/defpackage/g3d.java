package defpackage;

import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g3d implements ofy {
    public final z b;
    public boolean c;
    public final LinkedHashMap d = new LinkedHashMap();
    public final vo5 e = new vo5();

    public g3d(z zVar) {
        this.b = zVar;
    }

    @Override // defpackage.ofy
    public final void c(eaz eazVar) {
        eazVar.getClass();
        boolean z = this.c;
        z zVar = this.b;
        if (!z) {
            tfj.h(zVar, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " is being ended before user attributes could be applied", null, null, null, 28);
        }
        LinkedHashMap linkedHashMap = this.d;
        Trace trace = (Trace) linkedHashMap.remove(eazVar);
        if (trace != null) {
            trace.stop();
            tfj.i(zVar, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " successfully ended", null, 12);
        } else {
            tfj.h(zVar, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " attempted to stop but was never started", null, null, null, 28);
        }
        if (linkedHashMap.isEmpty()) {
            tfj.i(zVar, "FirebaseDelayedAuthPerformanceLogger", "All app onCreate traces successfully ended", null, 12);
        }
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
        if (lfyVar instanceof e3d) {
            e3d e3dVar = (e3d) lfyVar;
            this.c = true;
            for (Map.Entry entry : this.d.entrySet()) {
                eaz eazVar = (eaz) entry.getKey();
                Trace trace = (Trace) entry.getValue();
                xi50 xi50Var = e3dVar.a;
                xi50Var.getClass();
                trace.getClass();
                ws10 ws10Var = ((s9) xi50Var.c).a.k;
                ws10Var.getClass();
                if (ws10Var.t()) {
                    trace.putAttribute("UserId", String.valueOf(ws10Var.p()));
                    trace.putAttribute("UserIsPro", String.valueOf(!ws10Var.s()));
                }
                Unit unit = Unit.a;
                tfj.i(this.b, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " had user attributes applied", null, 12);
            }
        }
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        eazVar.getClass();
        boolean z = this.c;
        z zVar = this.b;
        if (z) {
            tfj.k(zVar, "FirebaseDelayedAuthPerformanceLogger", "Ignoring this request - app onCreate trace " + eazVar + " should be started in the PerformanceLogger defined in [AnalyticsModule] since DI is ready", f3d.b, null, null, 24);
            return new laz(this, eazVar);
        }
        z3d.a().getClass();
        Trace trace = new Trace(eazVar.getId(), ar00.t, new jy9((byte) 29), kp1.a(), GaugeManager.getInstance());
        trace.start();
        this.d.put(eazVar, trace);
        tfj.i(zVar, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " started", null, 12);
        return new laz(this, eazVar);
    }

    @Override // defpackage.ofy
    public final nfy h() {
        return fb20.h;
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        eazVar.getClass();
    }

    @Override // defpackage.ofy
    public final void j(eaz eazVar) {
        eazVar.getClass();
        tfj.k(this.b, "FirebaseDelayedAuthPerformanceLogger", "App onCreate trace " + eazVar + " attempted to cancel but cannot be cancelled (Default)", null, null, null, 28);
    }

    @Override // defpackage.ofy
    public final void m(dvp dvpVar, eaz eazVar) {
        dvpVar.getClass();
        eazVar.getClass();
        Trace trace = (Trace) this.d.get(eazVar);
        if (trace != null) {
            trace.putAttribute(dvpVar.a, dvpVar.b.toString());
        }
    }

    @Override // defpackage.ofy
    public final vfy o() {
        return this.e;
    }
}
