package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q5i implements ugm, ofm, qfm {
    public final gxj a;
    public WeakReference b;
    public p2d c;
    public final e1s d;
    public final g1s e;
    public final g1s f;
    public final g1s g;
    public final ycd h;
    public final ycd i;
    public final dm j;
    public final dm k;
    public final p2d l;
    public final e1s m;
    public final g1s n;
    public final g1s o;
    public final ycd p;
    public final g1s q;

    public q5i(gxj gxjVar) {
        gxjVar.getClass();
        this.a = gxjVar;
        this.d = gxjVar.A1;
        this.e = gxjVar.E1;
        this.f = gxjVar.y1;
        this.g = gxjVar.F1;
        this.h = gxjVar.D1;
        g1s g1sVar = gxjVar.J;
        this.i = j740.v(new w8b(g1sVar, (byte) 5));
        e1s e1sVar = gxjVar.M;
        this.j = new dm(new p2d(e1sVar, (byte) 14), (byte) 19);
        this.k = new dm(new p2d(e1sVar, (byte) 15), (byte) 20);
        this.l = new p2d(gxjVar.V, (byte) 16);
        this.m = gxjVar.C1;
        this.n = oo3.s(gxjVar.L1);
        this.o = gxjVar.J1;
        this.p = j740.v(new p2d(g1sVar, (byte) 17));
        this.q = gxjVar.F;
    }

    @Override // defpackage.ofm
    public final void A(boolean z) {
        gxj.H6(this.a, false, z, 1);
    }

    @Override // defpackage.qfm
    public final c6x B() {
        return this.q;
    }

    @Override // defpackage.ugm
    public final ycd C() {
        return this.h;
    }

    @Override // defpackage.qfm
    public final void D(wtj wtjVar) {
        wtjVar.getClass();
        this.a.M6(wtjVar);
    }

    @Override // defpackage.qfm
    public final void E(boolean z) {
        this.a.getClass();
    }

    @Override // defpackage.ofm
    public final c6x F() {
        return this.o;
    }

    @Override // defpackage.ugm
    public final void G(int i) {
        Object value;
        e6x e6xVar = this.a.I;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, hxj.a((hxj) value, false, null, null, null, null, null, false, false, Integer.valueOf(i), 1023)));
    }

    @Override // defpackage.ugm
    public final Object H(h8m h8mVar) {
        pvj pvjVarZ = Z();
        if (pvjVarZ == null) {
            return Unit.a;
        }
        Object objWaitForMapCameraIdle = pvjVarZ.waitForMapCameraIdle(h8mVar);
        return objWaitForMapCameraIdle == vo6.COROUTINE_SUSPENDED ? objWaitForMapCameraIdle : Unit.a;
    }

    @Override // defpackage.ugm
    public final void I(int i) {
        gxj gxjVar = this.a;
        e6x e6xVar = gxjVar.W;
        Integer numValueOf = Integer.valueOf(i);
        e6xVar.getClass();
        e6xVar.m(null, numValueOf);
        gxjVar.J6(new nqj(i));
    }

    @Override // defpackage.ugm
    public final ycd J() {
        return this.m;
    }

    @Override // defpackage.ugm
    public final void K(qoi qoiVar) {
        this.a.A = qoiVar;
    }

    @Override // defpackage.tgm
    public final void L(MapOptionsArgs.InitialTab initialTab, boolean z) {
        MapPageContext mapPageContext = MapPageContext.Navigator;
        gxj gxjVar = this.a;
        gxjVar.getClass();
        mapPageContext.getClass();
        gxjVar.p.c(mapPageContext, z);
        ln1.f0(a930.G(gxjVar), null, null, new gwj(gxjVar, mapPageContext, initialTab, null), 3);
    }

    @Override // defpackage.ugm
    public final ycd M() {
        return this.k;
    }

    @Override // defpackage.ofm
    public final void N() {
        gxj gxjVar = this.a;
        if (gxjVar.K1) {
            y.a("MapDisplayFragmentViewModel", "Tap anywhere menu closed, resuming user tracking");
            gxjVar.K1 = false;
            gxjVar.J6(tqj.a);
        }
    }

    @Override // defpackage.ofm
    public final void O() {
        gxj gxjVar = this.a;
        gxjVar.d.b(new hd5());
        ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 5), 3);
    }

    @Override // defpackage.ofm
    public final void P(int i) {
        this.a.J6(new uqj(i));
    }

    @Override // defpackage.qfm
    public final void Q(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        gxj gxjVar = this.a;
        gxjVar.D = boolValueOf;
        gxjVar.E6();
    }

    @Override // defpackage.tgm
    public final void R() {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 0), 3);
    }

    @Override // defpackage.ofm
    public final void S() {
        this.a.J6(qqj.a);
    }

    @Override // defpackage.ugm
    public final void T(qbw qbwVar) {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new oa0((Object) qbwVar, (Object) gxjVar, (Continuation) null, (byte) 23), 3);
    }

    @Override // defpackage.ugm
    public final void U(String str, k9d k9dVar) {
        str.getClass();
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new tqg(gxjVar, str, k9dVar, null, (byte) 8), 3);
    }

    @Override // defpackage.ugm
    public final ycd V() {
        return this.n;
    }

    @Override // defpackage.tgm
    public final void W(List list) {
        list.getClass();
        y.a("MapHostUIEvent", "OnUpdateMapDetails");
        pvj pvjVarZ = Z();
        if (pvjVarZ != null) {
            pvjVarZ.setOverlays(list, MapPageContext.Navigator);
        }
    }

    @Override // defpackage.tgm
    public final void X() {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 1), 3);
    }

    @Override // defpackage.ugm
    public final ycd Y() {
        return this.j;
    }

    public final pvj Z() {
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            return (pvj) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.ugm
    public final void b(int i) {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new f0(gxjVar, i, (Continuation) null), 3);
    }

    @Override // defpackage.ofm
    public final void c() {
        this.a.J6(tqj.a);
    }

    @Override // defpackage.tgm
    public final c6x d() {
        return this.e;
    }

    @Override // defpackage.ofm
    public final void e() {
        gxj gxjVar = this.a;
        g7 g7Var = gxjVar.i;
        y44 y44Var = y44.TILT_AND_PERSPECTIVE;
        g7Var.getClass();
        y44Var.getClass();
        ((e6x) ((l24) g7Var.b).a).m(null, y44Var);
        gxjVar.J6(new rqj(((Boolean) gxjVar.y.getValue(gxjVar, gxj.M1[1])).booleanValue()));
    }

    @Override // defpackage.ofm
    public final void g() {
        this.a.J6(tqj.a);
    }

    @Override // defpackage.tgm
    public final g1s h() {
        return this.f;
    }

    @Override // defpackage.tgm
    public final void i(String str, boolean z) {
        Object value;
        Set set;
        gxj gxjVar = this.a;
        gxjVar.getClass();
        e6x e6xVar = gxjVar.I1;
        do {
            value = e6xVar.getValue();
            set = (Set) value;
        } while (!e6xVar.k(value, z ? nuv.g(str, set) : nuv.e(str, set)));
    }

    @Override // defpackage.tgm
    public final List j() {
        pvj pvjVarZ = Z();
        List overlays = pvjVarZ != null ? pvjVarZ.getOverlays() : null;
        return overlays == null ? y9a.b : overlays;
    }

    @Override // defpackage.ofm
    public final void k() {
        this.a.J6(new xqj(true));
    }

    @Override // defpackage.qfm
    public final void l(List list, b40 b40Var) {
        list.getClass();
        this.a.B6(list, b40Var);
    }

    @Override // defpackage.ofm
    public final void m() {
        gxj gxjVar = this.a;
        g7 g7Var = gxjVar.i;
        y44 y44Var = y44.TILT_AND_PERSPECTIVE;
        g7Var.getClass();
        y44Var.getClass();
        ((e6x) ((l24) g7Var.b).a).m(null, y44Var);
        gxjVar.J6(new sqj(((Boolean) gxjVar.y.getValue(gxjVar, gxj.M1[1])).booleanValue()));
        gxjVar.J6(new xqj(false));
    }

    @Override // defpackage.qfm
    public final ycd n() {
        return this.p;
    }

    @Override // defpackage.ugm
    public final ycd o() {
        return this.i;
    }

    @Override // defpackage.ugm
    public final void p(vie vieVar, Double d, boolean z) {
        vieVar.getClass();
        Continuation continuation = null;
        gxj gxjVar = this.a;
        if (d == null) {
            gxjVar.getClass();
            ln1.f0(a930.G(gxjVar), null, null, new q93((Object) gxjVar, (Serializable) vieVar, z, continuation, (byte) 10), 3);
        } else {
            double dDoubleValue = d.doubleValue();
            gxjVar.getClass();
            ln1.f0(a930.G(gxjVar), null, null, new fwj(gxjVar, vieVar, dDoubleValue, z, null), 3);
        }
    }

    @Override // defpackage.ugm
    /* JADX INFO: renamed from: pixelForCoordinate-x-9fifI */
    public final z1o mo38pixelForCoordinatex9fifI(vie vieVar) {
        vieVar.getClass();
        pvj pvjVarZ = Z();
        if (pvjVarZ != null) {
            return pvjVarZ.mo56pixelForCoordinatex9fifI(vieVar);
        }
        return null;
    }

    @Override // defpackage.ugm
    public final c6x q() {
        return this.g;
    }

    @Override // defpackage.tgm
    public final void r(MapOptionsArgs.InitialTab initialTab) {
        MapPageContext mapPageContext = MapPageContext.Navigator;
        gxj gxjVar = this.a;
        gxjVar.getClass();
        mapPageContext.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new gwj(gxjVar, mapPageContext, initialTab, null), 3);
    }

    @Override // defpackage.qfm
    public final void s(List list) {
        list.getClass();
        gxj gxjVar = this.a;
        gxjVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = gxjVar.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (obj instanceof cf20) {
                arrayList.add(obj);
            }
        }
        cf20 cf20Var = (cf20) CollectionsKt.firstOrNull(arrayList);
        if (cf20Var != null) {
            ln1.f0(a930.G(gxjVar), null, null, new n0j(gxjVar, list, cf20Var, null, (byte) 8), 3);
        }
    }

    @Override // defpackage.ugm
    public final void setPanGestureEnabled(boolean z) {
        pvj pvjVarZ = Z();
        if (pvjVarZ != null) {
            pvjVarZ.setPanGestureEnabled(z);
        }
    }

    @Override // defpackage.ugm
    public final ycd t() {
        return this.l;
    }

    @Override // defpackage.ugm
    public final void u(int i) {
        gxj gxjVar = this.a;
        e6x e6xVar = gxjVar.Y;
        Integer numValueOf = Integer.valueOf(i);
        e6xVar.getClass();
        e6xVar.m(null, numValueOf);
        gxjVar.J6(new yqj(i));
    }

    @Override // defpackage.ofm
    public final void v() {
        gxj gxjVar = this.a;
        boolean zB = ((jrj) ((g1s) gxjVar.i.f).b.getValue()).k.b();
        gxjVar.K1 = zB;
        if (zB) {
            y.a("MapDisplayFragmentViewModel", "Tap anywhere menu opened, stopping user tracking");
            ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 10), 3);
        }
    }

    @Override // defpackage.ugm
    public final ycd w() {
        return this.c;
    }

    @Override // defpackage.ugm
    public final void x() {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        ln1.f0(a930.G(gxjVar), null, null, new cwj(gxjVar, null, (byte) 0), 3);
    }

    @Override // defpackage.ugm
    public final ycd y() {
        return this.d;
    }

    @Override // defpackage.ofm
    public final void z() {
        gxj gxjVar = this.a;
        gxjVar.getClass();
        gxj.H6(gxjVar, false, true, 1);
    }
}
