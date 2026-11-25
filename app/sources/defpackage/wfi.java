package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wfi extends bl20 {
    public final sg6 c;
    public final g0r d;
    public final s9 e;
    public final ufi f;
    public final r7s g;
    public final qzi h;
    public final hz0 i;
    public final q0b j;
    public final gif k;
    public final lsj l;
    public final a64 m;
    public final ene n;
    public final al5 o;
    public final mgl p;
    public final mgl q;
    public final hpr r;
    public final nhn s;

    public wfi(sg6 sg6Var, g0r g0rVar, s9 s9Var, ufi ufiVar, r7s r7sVar, qzi qziVar, hz0 hz0Var, q0b q0bVar, gif gifVar, wku wkuVar, lsj lsjVar, a64 a64Var, ene eneVar) {
        g0rVar.getClass();
        s9Var.getClass();
        ufiVar.getClass();
        r7sVar.getClass();
        hz0Var.getClass();
        lsjVar.getClass();
        eneVar.getClass();
        this.c = sg6Var;
        this.d = g0rVar;
        this.e = s9Var;
        this.f = ufiVar;
        this.g = r7sVar;
        this.h = qziVar;
        this.i = hz0Var;
        this.j = q0bVar;
        this.k = gifVar;
        this.l = lsjVar;
        this.m = a64Var;
        this.n = eneVar;
        this.o = new al5();
        mgl mglVar = new mgl();
        this.p = mglVar;
        this.q = mglVar;
        hpr hprVar = new hpr();
        this.r = hprVar;
        this.s = new nhn(hprVar, (byte) 1);
    }

    public static cn0 D6(qzi qziVar) {
        if (qziVar.equals(hzi.INSTANCE)) {
            return cn0.Lists;
        }
        if (qziVar.equals(pzi.INSTANCE)) {
            return cn0.OfflineMaps;
        }
        if (qziVar.equals(ozi.INSTANCE)) {
            return cn0.NearbyTrails;
        }
        if (qziVar instanceof fzi) {
            return cn0.Lists;
        }
        return qziVar instanceof kzi ? cn0.Lists : cn0.Lists;
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.o.d();
    }

    public final ji6 B6(b40 b40Var, Context context, d4y d4yVar, boolean z, lxm lxmVar) {
        wq10 user;
        boolean zF = Intrinsics.f(b40Var.getPresentationType(), "track");
        qzi qziVar = this.h;
        g0r g0rVar = this.d;
        if (!zF) {
            return new li6(this.l.a(b40Var, context, g0rVar.e(), d4yVar.a(b40Var), qziVar instanceof fzi));
        }
        lvp lvpVarA = d4yVar.a(b40Var);
        boolean zE = g0rVar.e();
        ws10 ws10Var = this.e.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        tb20 tb20Var = ug.i;
        if ((qziVar.b || !(qziVar instanceof yyi)) && (jP == 0 || (user = b40Var.getUser()) == null || user.getRemoteId() != jP)) {
            tb20Var = vg.i;
        }
        return new ki6(uf30.A(b40Var, lvpVarA, context, zE, tb20Var, z, true, lxmVar));
    }

    public final void C6(yrj yrjVar, zz9 zz9Var, sgm sgmVar, boolean z) {
        zz9Var.getClass();
        sgmVar.getClass();
        long j = yrjVar.a;
        r7s r7sVar = this.g;
        r7sVar.getClass();
        this.o.a(cn1.h0(oo3.S(h.b, new ji1((Object) r7sVar, j, (Object) sgmVar, (Continuation) null, (byte) 19)).l(this.j).g(this.k), new vfi(this, (byte) 0), new vfi(this, (byte) 1)));
        zz9 zz9Var2 = zz9.MAP_TYPE_ACTIVITY;
        qzi qziVar = this.h;
        hz0 hz0Var = this.i;
        if (zz9Var == zz9Var2) {
            hz0Var.b(new bf(ae0.NavigatorRoutePickerLists, String.valueOf(j), null, 28));
        } else if (zz9Var == zz9.MAP_TYPE_MAP) {
            hz0Var.b(qziVar instanceof fzi ? new trj(2, Long.valueOf(j), null) : new trj(1, null, String.valueOf(j)));
        }
        if (z) {
            hz0Var.b(new s1m(Long.valueOf(j), D6(qziVar), 0L));
        } else {
            hz0Var.b(sao.Y(qziVar, Long.valueOf(j)));
        }
    }
}
