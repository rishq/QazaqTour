package defpackage;

import android.app.Application;
import android.location.Location;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.area.download.ui.alert.b;
import com.alltrails.model.filter.AroundPointFilter;
import com.alltrails.model.filter.BoundingBoxFilter;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import com.alltrails.model.filter.LocationFilter;
import com.alltrails.model.filter.conversion.SearchConfigToFilterKt;
import com.alltrails.model.filter.conversion.response.ExploreParkToLegacyExploreSearchItemConversionsKt;
import com.alltrails.model.filter.conversion.response.ExplorePoiToLegacyExploreSearchItemConversionsKt;
import com.alltrails.model.filter.conversion.response.ExploreTrailToLegacyExploreSearchItemConversionsKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q3c extends ta1 implements dio, ho8, a6x, xdb, jo5, fu20, qt20, st20, nr20, hu20, lv20, aoh, bib, zq1 {
    public static final long U2;
    public static final /* synthetic */ int V2 = 0;
    public final io6 A;
    public final g2k A1;
    public final aq8 A2;
    public final tab B;
    public final k3l B1;
    public final g1s B2;
    public final dgn C;
    public final vwh C1;
    public final g1s C2;
    public final zt9 D;
    public final l1q D1;
    public final g1s D2;
    public final ykg E;
    public final f000 E1;
    public final g1s E2;
    public final tfj F;
    public final vi F1;
    public final g1s F2;
    public final ecf G;
    public final nub G1;
    public final g1s G2;
    public final g830 H;
    public final lgb H1;
    public final g1s H2;
    public final g830 I;
    public final kx50 I1;
    public final g1s I2;
    public final ptb J;
    public final ktb J1;
    public final g1s J2;
    public final pw5 K;
    public final cwb K1;
    public final g1s K2;
    public final euw L;
    public final izb L1;
    public final g1s L2;
    public final fik M;
    public final hj3 M1;
    public final ycd M2;
    public final ene N;
    public final sm3 N1;
    public final g1s N2;
    public final z12 O;
    public final eh4 O1;
    public final g1s O2;
    public final ljo P;
    public final v2y P1;
    public final ycd P2;
    public final es00 Q;
    public final v2y Q1;
    public final g1s Q2;
    public final yif R;
    public final g1s R1;
    public final g1s R2;
    public final ofy S;
    public final e6x S1;
    public final g1s S2;
    public final l1q T;
    public my0 T1;
    public final Set T2;
    public final anc U;
    public final g1s U1;
    public final grf V;
    public final gc2 V1;
    public final n030 W;
    public final nw3 W1;
    public final z3s X;
    public boolean X1;
    public final iib Y;
    public boolean Y1;
    public final n030 Z;
    public final int Z1;
    public y1x a2;
    public y1x b2;
    public final /* synthetic */ lp3 c;
    public y1x c2;
    public final /* synthetic */ b6x d;
    public int d2;
    public final /* synthetic */ mo5 e;
    public int e2;
    public final /* synthetic */ st20 f;
    public boolean f2;
    public final /* synthetic */ lv20 g;
    public final int g2;
    public final /* synthetic */ d9b h;
    public ai0 h2;
    public final /* synthetic */ znh i;
    public final p0c i1;
    public boolean i2;
    public final /* synthetic */ yq1 j;
    public oj0 j2;
    public final tbb k;
    public final e6x k2;
    public final ug5 l;
    public Pair l2;
    public final xak m;
    public Filter m2;
    public final hz0 n;
    public final e6x n2;
    public final x930 o;
    public final ced o2;
    public final nvb p;
    public HomepageState p2;
    public final c66 q;
    public final e6x q2;
    public final a3s r;
    public final g1s r2;
    public final i3v s;
    public final e6x s2;
    public final s0o t;
    public final g1s t2;
    public final aue u;
    public final e6x u2;
    public final v7b v;
    public final g1s v2;
    public final mlq w;
    public final e6x w2;
    public final un8 x;
    public boolean x2;
    public final s39 y;
    public final xu6 y1;
    public final e6x y2;
    public final io6 z;
    public final ko40 z1;
    public float z2;

    static {
        vu9 vu9Var = wu9.c;
        U2 = bb20.G0(2, cv9.SECONDS);
    }

    public q3c(Application application, jpi jpiVar, hm2 hm2Var, tbb tbbVar, ug5 ug5Var, xak xakVar, hz0 hz0Var, x930 x930Var, nvb nvbVar, c66 c66Var, a3s a3sVar, i3v i3vVar, s0o s0oVar, aue aueVar, v7b v7bVar, mlq mlqVar, un8 un8Var, s39 s39Var, io6 io6Var, io6 io6Var2, tab tabVar, dgn dgnVar, zt9 zt9Var, ykg ykgVar, tfj tfjVar, ecf ecfVar, xdb xdbVar, g830 g830Var, g830 g830Var2, ptb ptbVar, pw5 pw5Var, euw euwVar, fik fikVar, ene eneVar, z12 z12Var, g0r g0rVar, ljo ljoVar, es00 es00Var, yif yifVar, ofy ofyVar, l1q l1qVar, anc ancVar, grf grfVar, lp3 lp3Var, mo5 mo5Var, n030 n030Var, z3s z3sVar, iib iibVar, n030 n030Var2, p0c p0cVar, xu6 xu6Var, ko40 ko40Var, g2k g2kVar, xim ximVar, k3l k3lVar, vwh vwhVar, l1q l1qVar2, f000 f000Var, vi viVar, st20 st20Var, lv20 lv20Var, d9b d9bVar, znh znhVar, nub nubVar, lgb lgbVar, kx50 kx50Var, ktb ktbVar, cwb cwbVar, izb izbVar, hj3 hj3Var, yq1 yq1Var) {
        jpiVar.getClass();
        hm2Var.getClass();
        tbbVar.getClass();
        xakVar.getClass();
        hz0Var.getClass();
        nvbVar.getClass();
        i3vVar.getClass();
        s0oVar.getClass();
        v7bVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        tfjVar.getClass();
        xdbVar.getClass();
        g830Var.getClass();
        g830Var2.getClass();
        ptbVar.getClass();
        eneVar.getClass();
        g0rVar.getClass();
        es00Var.getClass();
        yifVar.getClass();
        ofyVar.getClass();
        z3sVar.getClass();
        p0cVar.getClass();
        st20Var.getClass();
        lv20Var.getClass();
        nubVar.getClass();
        lgbVar.getClass();
        ktbVar.getClass();
        cwbVar.getClass();
        izbVar.getClass();
        hj3Var.getClass();
        this.c = lp3Var;
        y9a y9aVar = y9a.b;
        nsb nsbVar = new nsb(null, "");
        msw mswVar = new msw(false, ovb.BestMatch, new bpy(R.string.best_match), false);
        s0d s0dVar = new s0d(false, g1d.ALL);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        b6x b6xVar = new b6x(new r3c(y9aVar, y9aVar, y9aVar, nsbVar, false, mswVar, s0dVar, false, false, y9aVar, aaaVar, fap.a, new rvb(false, false, false, false, true), false, false, jxm.c, false, false, false, false, f230.a, null, null, v6d.d));
        this.d = b6xVar;
        this.e = mo5Var;
        this.f = st20Var;
        this.g = lv20Var;
        this.h = d9bVar;
        this.i = znhVar;
        this.j = yq1Var;
        this.k = tbbVar;
        this.l = ug5Var;
        this.m = xakVar;
        this.n = hz0Var;
        this.o = x930Var;
        this.p = nvbVar;
        this.q = c66Var;
        this.r = a3sVar;
        this.s = i3vVar;
        this.t = s0oVar;
        this.u = aueVar;
        this.v = v7bVar;
        this.w = mlqVar;
        this.x = un8Var;
        this.y = s39Var;
        this.z = io6Var;
        this.A = io6Var2;
        this.B = tabVar;
        this.C = dgnVar;
        this.D = zt9Var;
        this.E = ykgVar;
        this.F = tfjVar;
        this.G = ecfVar;
        this.H = g830Var;
        this.I = g830Var2;
        this.J = ptbVar;
        this.K = pw5Var;
        this.L = euwVar;
        this.M = fikVar;
        this.N = eneVar;
        this.O = z12Var;
        this.P = ljoVar;
        this.Q = es00Var;
        this.R = yifVar;
        this.S = ofyVar;
        this.T = l1qVar;
        this.U = ancVar;
        this.V = grfVar;
        this.W = n030Var;
        this.X = z3sVar;
        this.Y = iibVar;
        this.Z = n030Var2;
        this.i1 = p0cVar;
        this.y1 = xu6Var;
        this.z1 = ko40Var;
        this.A1 = g2kVar;
        this.B1 = k3lVar;
        this.C1 = vwhVar;
        this.D1 = l1qVar2;
        this.E1 = f000Var;
        this.F1 = viVar;
        this.G1 = nubVar;
        this.H1 = lgbVar;
        this.I1 = kx50Var;
        this.J1 = ktbVar;
        this.K1 = cwbVar;
        this.L1 = izbVar;
        this.M1 = hj3Var;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.N1 = sm3VarI;
        this.O1 = j740.S(sm3VarI);
        this.P1 = myh.b(new p2a(jpiVar, hm2Var, (byte) 16));
        this.Q1 = myh.b(new hhb(this, (byte) 4));
        g1s g1sVarS = oo3.s(al6.O(4));
        this.R1 = g1sVarS;
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO = al6.O(bool);
        this.S1 = e6xVarO;
        this.T1 = my0.OverflowMenu;
        this.U1 = oo3.s(e6xVarO);
        this.V1 = new gc2();
        this.W1 = cn1.i(new qin(((dab) tbbVar).c(), new au6(new rjb((byte) 14), (byte) 29), (byte) 0));
        this.Z1 = -1;
        this.g2 = -1;
        this.k2 = al6.O(jaa.b);
        Boolean bool2 = Boolean.TRUE;
        e6x e6xVarO2 = al6.O(bool2);
        this.n2 = e6xVarO2;
        byte b = 2;
        this.o2 = new ced(e6xVarO2, new gs(b, null, b), b);
        e6x e6xVarO3 = al6.O(HomepageState.Default.c);
        this.q2 = e6xVarO3;
        g1s g1sVarS2 = oo3.s(e6xVarO3);
        this.r2 = g1sVarS2;
        e6x e6xVarO4 = al6.O(0);
        this.s2 = e6xVarO4;
        this.t2 = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(0);
        this.u2 = e6xVarO5;
        this.v2 = oo3.s(e6xVarO5);
        this.w2 = al6.O(null);
        this.x2 = true;
        this.y2 = al6.O(null);
        this.A2 = new aq8("satellite_iam", wl6.d, g0rVar);
        g1s g1sVar = ktbVar.b;
        g1s g1sVar2 = b6xVar.d;
        ycd ycdVarV = j740.v(new gvb(oo3.U(j740.v(new nfd(g1sVar, j740.v(new gvb(g1sVar2, (byte) 8)), new fd(3, (Continuation) null, (byte) 15))), a930.G(this), i5w.a(2), isg.H(new l6i[0])), (byte) 9));
        mr4 mr4VarG = a930.G(this);
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(ycdVarV, mr4VarG, c56Var, bool);
        this.B2 = g1sVarU;
        g1s g1sVarU2 = oo3.U(j740.v(new qz(g1sVar, (byte) 26)), a930.G(this), c56Var, null);
        this.C2 = g1sVarU2;
        g1s g1sVarU3 = oo3.U(j740.v(new gvb(g1sVarU2, (byte) 10)), a930.G(this), c56Var, bool);
        this.D2 = g1sVarU3;
        g1s g1sVarU4 = oo3.U(j740.v(new qz(g1sVar, (byte) 27)), a930.G(this), c56Var, null);
        this.E2 = g1sVarU4;
        g1s g1sVarU5 = oo3.U(j740.v(new gvb(g1sVarU4, (byte) 11)), a930.G(this), c56Var, bool);
        this.F2 = g1sVarU5;
        g1s g1sVarU6 = oo3.U(j740.v(new gvb(g1sVar, (byte) 12)), a930.G(this), c56Var, bool);
        this.G2 = g1sVarU6;
        Continuation continuation = null;
        byte b2 = 14;
        this.H2 = oo3.U(j740.v(new nfd(g1sVarU2, j740.v(new gvb(g1sVar2, HttpConstants.CR)), new fd(3, continuation, b2))), a930.G(this), i5w.a(2), null);
        byte b3 = 7;
        int i = 3;
        this.I2 = oo3.U(j740.v(new nfd(g1sVarU, j740.v(new gvb(g1sVar2, b2)), new x00(i, continuation, b3))), a930.G(this), i5w.a(2), bool);
        this.J2 = oo3.U(j740.v(new nfd(g1sVarU, g1sVarU3, new x00(i, continuation, (byte) 9))), a930.G(this), i5w.a(2), bool);
        this.K2 = oo3.U(j740.v(ut3.e0(g1sVarU, g1sVarU3, g1sVarU5, new gvb(g1sVar2, (byte) 15), g1sVarS2, s0c.b)), a930.G(this), i5w.a(3), dy2.f);
        this.L2 = g1sVarU6;
        this.M2 = j740.v(new nfd(g1sVarU, j740.v(new gvb(g1sVar2, (byte) 16)), new x00(3, null, (byte) 8)));
        this.N2 = oo3.U(ximVar.a(ggc.WaypointCommunity), a930.G(this), c56Var, bool);
        byte b4 = 3;
        this.O2 = oo3.U(j740.v(new nfd(j740.v(new gvb(g1sVar2, (byte) 4)), j740.v(new gvb(nubVar.e, b4)), new v61((int) b4, (Continuation) null, (byte) 6))), a930.G(this), i5w.a(2), bool);
        byte b5 = 5;
        this.P2 = j740.v(new gvb(g1sVar2, b5));
        g1s g1sVar3 = (g1s) lp3Var.e;
        this.Q2 = oo3.U(new gvb(g1sVar3, (byte) 6), a930.G(this), c56Var, y9aVar);
        this.R2 = oo3.U(ut3.g0(znhVar.e, g1sVar3, j740.v(new gvb(g1sVar2, b3)), new ar1(4, null, (byte) 1)), a930.G(this), c56Var, uor.c);
        this.S2 = oo3.U(new wn7(lv20Var.j4(), (byte) 27), a930.G(this), c56Var, bool);
        this.T2 = w52.a0(new bib[]{nubVar, lgbVar, cwbVar});
        nubVar.d4(a930.G(this));
        lgbVar.d4(a930.G(this));
        cwbVar.d4(a930.G(this));
        izbVar.d4(a930.G(this));
        Continuation continuation2 = null;
        ln1.f0(a930.G(this), io6Var, null, new o0c(this, continuation2, (byte) 17), 2);
        uq50.O(new ced(o41.t(g1sVarS, 1000L), new go3(this, continuation2, (byte) 3), b), a930.G(this));
        uq50.O(p45.G(new ced(o41.t(new w8b(j740.v((m4w) s39Var.d), (byte) 0), 500L), new y61(2, v7bVar, v7b.class, "logExploreCardViewed", "logExploreCardViewed(Lcom/alltrails/explore/ui/analytics/ExploreCardViewedData;)V", 4, (byte) 6), (byte) 2), io6Var), a930.G(this));
        Continuation continuation3 = null;
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation3, (byte) 14), 3);
        uq50.O(new ced(j740.v(new qm(new Pair(bool2, bool2), s0oVar.b(2000L), new n1c(3, continuation3, (byte) 0), b5)), new i1c(this, continuation3, (byte) 1), (byte) 2), a930.G(this));
        for (qlo qloVar : nuv.f(nuv.f(g2k.c, g2k.d), g2k.e)) {
            g2k g2kVar2 = this.A1;
            g2kVar2.getClass();
            qloVar.getClass();
            uq50.O(new ced(j740.v(new e2k(g2kVar2.a.getData(), g2kVar2, qloVar, continuation3, (byte) 0)), new v6b((Object) this, (Object) qloVar, continuation3, (byte) 19), (byte) 2), a930.G(this));
        }
        byte b6 = 2;
        Class<q3c> cls = q3c.class;
        uq50.O(new ced(j740.v(new gvb((g1s) this.c.e, b6)), new jv1(2, this, cls, "applyYourWaypointsOverlayState", "applyYourWaypointsOverlayState(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22), b6), a930.G(this));
        lp3Var.n(a930.G(this));
        this.f.O5(a930.G(this));
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation3, (byte) 0), 3);
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation3, (byte) 10), 3);
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation3, (byte) 9), 3);
        uq50.O(p45.G(new ced(new wn7(j740.v(new gvb((g1s) this.c.e, (byte) 1)), (byte) 26), new o0c(this, continuation3, (byte) 15), (byte) 2), this.A), a930.G(this));
        uq50.O(new ced(j740.v(((ozq) this.C1.c).b(zcq.TrailPinTargetsEnabled, Boolean.FALSE)), new o0c(this, continuation3, (byte) 18), (byte) 2), a930.G(this));
        ozq ozqVar = this.D1.a;
        zcq zcqVar = zcq.CollapsedOffsetX;
        mf00 mf00Var = mf00.e;
        ycd ycdVarB = ozqVar.b(zcqVar, Float.valueOf((float) ((Number) mf00Var.a.b.get(0)).doubleValue()));
        ycd ycdVarB2 = ozqVar.b(zcq.CollapsedOffsetY, Float.valueOf((float) ((Number) mf00Var.a.b.get(1)).doubleValue()));
        zcq zcqVar2 = zcq.WholePillOffsetX;
        tfg tfgVar = mf00Var.b;
        ycd ycdVarB3 = ozqVar.b(zcqVar2, Float.valueOf((float) ((Number) tfgVar.b.get(0)).doubleValue()));
        ycd ycdVarB4 = ozqVar.b(zcq.WholePillOffsetY, Float.valueOf((float) ((Number) tfgVar.b.get(1)).doubleValue()));
        zcq zcqVar3 = zcq.TextWithinPillOffsetX;
        List list = mf00Var.c.b;
        ycd ycdVarB5 = ozqVar.b(zcqVar3, Float.valueOf((float) ((Number) list.get(0)).doubleValue()));
        ycd ycdVarB6 = ozqVar.b(zcq.TextWithinPillOffsetY, Float.valueOf((float) ((Number) list.get(1)).doubleValue()));
        zcq zcqVar4 = zcq.TrailingStatePillOffsetX;
        tfg tfgVar2 = mf00Var.d;
        ycd[] ycdVarArr = {ycdVarB, ycdVarB2, ycdVarB3, ycdVarB4, ycdVarB5, ycdVarB6, ozqVar.b(zcqVar4, Float.valueOf((float) ((Number) tfgVar2.b.get(0)).doubleValue())), ozqVar.b(zcq.TrailingStatePillOffsetY, Float.valueOf((float) ((Number) tfgVar2.b.get(1)).doubleValue()))};
        byte b7 = 2;
        uq50.O(new ced(j740.v(new vz2(ycdVarArr, (byte) 11)), new i1c(this, continuation3, (byte) 4), b7), a930.G(this));
        uq50.O(new ced(new w8b(this.y2, (byte) 3), new i1c(this, continuation3, b5), b7), a930.G(this));
        byte b8 = 2;
        uq50.O(new ced(eo1.q(this.J1.b, 1), new y61(2, this, cls, "onSelectionChanged", "onSelectionChanged(Lcom/alltrails/explore/ui/state/ExploreSelection;)V", 4, (byte) 7), b8), a930.G(this));
        uq50.O(new ced(this.L1.d, new mf9(this, continuation3, HttpConstants.CR), b8), a930.G(this));
    }

    public static void d7(q3c q3cVar, boolean z) {
        g1d g1dVar = g1d.ALL;
        q3cVar.getClass();
        g1dVar.getClass();
        q3cVar.d.I4(new e43(q3cVar, z, g1dVar));
    }

    @Override // defpackage.nr20
    public final void A3(boolean z) {
        p6(z);
    }

    @Override // defpackage.lv20
    public final void A5(h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.g.A5(h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.lv20
    public final void B0(String str) {
        this.g.B0(str);
    }

    public final void B6(boolean z) {
        ktb ktbVar = this.J1;
        ktbVar.getClass();
        byte b = 0;
        Continuation continuation = null;
        if (ktbVar.b.b.getValue() instanceof ctb) {
            this.i2 = false;
            ln1.f0(a930.G(this), null, null, new u0c(this, continuation, z, b), 3);
        } else if (psg.T(ktbVar)) {
            ln1.f0(a930.G(this), null, null, new u0c(this, continuation, z, (byte) 1), 3);
        } else if (((dab) this.k).d().getNlsQuery() != null) {
            ln1.f0(a930.G(this), null, null, new u0c(this, continuation, z, (byte) 2), 3);
        }
        ln1.f0(a930.G(this), null, null, new v0c(this, continuation, b), 3);
    }

    @Override // defpackage.lv20
    public final c6x C3() {
        return this.g.C3();
    }

    @Override // defpackage.lv20
    public final void C4(h50 h50Var, or20 or20Var) {
        h50Var.getClass();
        or20Var.getClass();
        this.g.C4(h50Var, or20Var);
    }

    public final void C6() {
        tbb tbbVar = this.k;
        Filter filterD = ((dab) tbbVar).d();
        Pair pair = this.l2;
        Integer num = pair != null ? (Integer) pair.b : null;
        rje rjeVar = pair != null ? (rje) pair.c : null;
        LocationFilter location = filterD.getLocation();
        tbb.a(tbbVar, Filter.copy$default(filterD, null, null, false, location != null ? LocationFilter.copy$default(location, null, null, null, null, null, false, 57, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, num, rjeVar, false, false, 27262967, null), 6);
        this.l2 = null;
    }

    public final void D6() {
        b6();
        S4();
        ln1.f0(a930.G(this), null, null, new o0c(this, null, (byte) 2), 3);
        N();
        k3(lpb.a);
    }

    @Override // defpackage.zq1
    public final void E5(qlo qloVar) {
        qloVar.getClass();
        this.j.E5(qloVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public final void E6() {
        Object value;
        ftb zsbVar;
        e6x e6xVar = this.J1.a;
        do {
            value = e6xVar.getValue();
            ftb ftbVar = (ftb) value;
            if (ftbVar instanceof btb) {
                btb btbVar = (btb) ftbVar;
                if (btbVar.a().isEmpty()) {
                    ftbVar.getClass();
                    if (ftbVar instanceof zsb) {
                        ftbVar = ((zsb) ftbVar).a;
                    }
                    zsbVar = new zsb(ftbVar);
                } else {
                    zsbVar = btbVar.b(y9a.b);
                }
            } else {
                ftbVar.getClass();
                if (ftbVar instanceof zsb) {
                    ftbVar = ((zsb) ftbVar).a;
                }
                zsbVar = new zsb(ftbVar);
            }
        } while (!e6xVar.k(value, zsbVar));
    }

    @Override // defpackage.qt20
    public final void F0() {
        O4(true);
    }

    @Override // defpackage.qt20
    public final void F1() {
        O4(false);
    }

    @Override // defpackage.lv20
    public final tfg F3() {
        return this.g.F3();
    }

    @Override // defpackage.lv20
    public final void F5(boolean z) {
        this.g.F5(z);
    }

    public final void F6() {
        ftb ftbVar = (ftb) this.J1.b.b.getValue();
        ftbVar.getClass();
        if (!(ftbVar instanceof etb) || ((etb) ftbVar).a().isEmpty()) {
            return;
        }
        E6();
    }

    @Override // defpackage.lv20
    public final void G0(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.g.G0(qv20Var, h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.st20
    public final void G2(h50 h50Var, boolean z, boolean z2) {
        this.f.G2(h50Var, z, z2);
    }

    @Override // defpackage.fu20
    public final boolean G4(eu20 eu20Var) {
        h50 h50VarN1;
        t2();
        Continuation continuation = null;
        byte b = 3;
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 2), 3);
        long j = eu20Var.i;
        lv20 lv20Var = this.g;
        if (!d50.a(j, lv20Var.l5()) && (h50VarN1 = lv20Var.n1(j)) != null) {
            E6();
            P(h50VarN1, true, false);
            A5(h50VarN1, gy0.Explore, my0.MapPin);
            k3(x3c.a);
            ln1.f0(a930.G(this), null, null, new h2c(this, continuation, b), 3);
        }
        return true;
    }

    public final void G6(boolean z) {
        Object value;
        Continuation continuation = null;
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 3), 3);
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 4), 3);
        b6x b6xVar = this.d;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((r3c) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, ug5.g(this.l, U4(), false, false, false, false, 20)));
        if (z) {
            b bVar = (b) this.Q;
            bVar.getClass();
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.r;
            String string = bVar.a.getString(R.string.download_area_ui_alert_started);
            string.getClass();
            bVar.b.a(w02.b, new b810(dx8Var, string, a810.Info, null, null, 242));
        }
    }

    @Override // defpackage.nr20
    public final void H(ev20 ev20Var, or20 or20Var) {
        or20Var.getClass();
        lv20 lv20Var = this.g;
        qv20 qv20Var = (qv20) lv20Var.j4().getValue();
        h50 h50VarT3 = lv20Var.T3(ev20Var);
        if (h50VarT3 != null) {
            W1(qv20Var, h50VarT3, gy0.Explore, my0.EditForm);
            k3(lpb.a);
            Continuation continuation = null;
            ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 27), 3);
            G2(h50VarT3, true, false);
            ln1.f0(a930.G(this), null, null, new d2c(this, h50VarT3, continuation, (byte) 0), 3);
            ln1.f0(a930.G(this), null, null, new d2c(this, null, h50VarT3), 3);
        }
    }

    @Override // defpackage.hu20
    public final void H2(long j, or20 or20Var) {
        or20Var.getClass();
        k3(w3c.a);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: H6, reason: merged with bridge method [inline-methods] */
    public final r3c U4() {
        return (r3c) this.d.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    public final g1s I6() {
        return this.r2;
    }

    /* JADX WARN: Code duplicated, block: B:269:0x0595  */
    /* JADX WARN: Code duplicated, block: B:285:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:304:0x067f  */
    /* JADX WARN: Code duplicated, block: B:308:0x068d A[LOOP:2: B:296:0x065d->B:308:0x068d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:321:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:324:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:327:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:331:0x06df A[LOOP:3: B:319:0x06af->B:331:0x06df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x0692 A[EDGE_INSN: B:341:0x0692->B:310:0x0692 BREAK  A[LOOP:2: B:296:0x065d->B:308:0x068d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x06e2 A[EDGE_INSN: B:342:0x06e2->B:332:0x06e2 BREAK  A[LOOP:3: B:319:0x06af->B:331:0x06df], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v7 */
    public final Object J6(upb upbVar, boolean z, wc5 wc5Var, yk6 yk6Var) {
        x0c x0cVar;
        tbb tbbVar;
        ArrayList arrayList;
        boolean z2;
        Object obj;
        wc5 wc5Var2;
        vrb vrbVar;
        wrb wrbVar;
        ArrayList arrayList2;
        Filter filter;
        List<String> activityUids;
        v30 v30Var;
        v30 v30Var2;
        y60 y60Var;
        boolean zF;
        BoundingBoxFilter boundingBox;
        qbw simpleBounds;
        yob legacyExploreSearchItem;
        int i;
        int i2;
        String str;
        ArrayList arrayList3;
        int i3;
        ?? r15;
        String str2;
        String str3;
        String str4;
        int i4;
        Continuation continuation;
        veb vebVar;
        ktb ktbVar;
        cj3 cj3Var;
        e6x e6xVar;
        Object value;
        Object atbVar;
        vrb vrbVar2;
        wrb wrbVar2;
        veb exploreLocation;
        psb psbVar;
        ovb ovbVar;
        u2v u2vVar;
        q3c q3cVar = this;
        upb upbVar2 = upbVar;
        if (yk6Var instanceof x0c) {
            x0cVar = (x0c) yk6Var;
            int i5 = x0cVar.o;
            if ((i5 & Level.ALL_INT) != 0) {
                x0cVar.o = i5 - Level.ALL_INT;
            } else {
                x0cVar = new x0c(q3cVar, yk6Var);
            }
        } else {
            x0cVar = new x0c(q3cVar, yk6Var);
        }
        x0c x0cVar2 = x0cVar;
        Object obj2 = x0cVar2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i6 = x0cVar2.o;
        ktb ktbVar2 = q3cVar.J1;
        tbb tbbVar2 = q3cVar.k;
        byte b = 1;
        if (i6 == 0) {
            hzg.W(obj2);
            q3cVar.i2 = false;
            ArrayList<jsb> arrayList4 = upbVar2.c;
            String str5 = upbVar2.d;
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            for (jsb jsbVar : arrayList4) {
                jsbVar.getClass();
                if (jsbVar instanceof isb) {
                    legacyExploreSearchItem = ExploreTrailToLegacyExploreSearchItemConversionsKt.m62toLegacyExploreSearchItems6hngqI((isb) jsbVar, str5);
                } else if (jsbVar instanceof vrb) {
                    legacyExploreSearchItem = ExploreParkToLegacyExploreSearchItemConversionsKt.toLegacyExploreSearchItem((vrb) jsbVar);
                } else {
                    if (!(jsbVar instanceof wrb)) {
                        k530.a();
                        return null;
                    }
                    legacyExploreSearchItem = ExplorePoiToLegacyExploreSearchItemConversionsKt.toLegacyExploreSearchItem((wrb) jsbVar);
                }
                arrayList5.add(legacyExploreSearchItem);
            }
            tpb tpbVar = upbVar2.a;
            dab dabVar = (dab) tbbVar2;
            if (FilterKt.isDistanceAwayApplied(dabVar.d()) && tpbVar == null) {
                arrayList = new ArrayList();
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Location locationA = ((yob) next).a();
                    if (locationA != null) {
                        lcw lcwVar = new lcw(locationA.getLatitude(), locationA.getLongitude());
                        LocationFilter location = dabVar.d().getLocation();
                        zF = Intrinsics.f((location == null || (boundingBox = location.getBoundingBox()) == null || (simpleBounds = FilterKt.toSimpleBounds(boundingBox)) == null) ? null : Boolean.valueOf(lcwVar.getLatitude() >= simpleBounds.getSouthwest().getLatitude() && lcwVar.getLatitude() <= simpleBounds.getNortheast().getLatitude() && ((simpleBounds.getNortheast().getLongitude() > simpleBounds.getSouthwest().getLongitude() ? 1 : (simpleBounds.getNortheast().getLongitude() == simpleBounds.getSouthwest().getLongitude() ? 0 : -1)) >= 0 ? !((lcwVar.getLongitude() > simpleBounds.getSouthwest().getLongitude() ? 1 : (lcwVar.getLongitude() == simpleBounds.getSouthwest().getLongitude() ? 0 : -1)) < 0 || (lcwVar.getLongitude() > simpleBounds.getNortheast().getLongitude() ? 1 : (lcwVar.getLongitude() == simpleBounds.getNortheast().getLongitude() ? 0 : -1)) > 0) : !((lcwVar.getLongitude() > simpleBounds.getSouthwest().getLongitude() ? 1 : (lcwVar.getLongitude() == simpleBounds.getSouthwest().getLongitude() ? 0 : -1)) < 0 && (lcwVar.getLongitude() > simpleBounds.getNortheast().getLongitude() ? 1 : (lcwVar.getLongitude() == simpleBounds.getNortheast().getLongitude() ? 0 : -1)) > 0))), Boolean.FALSE);
                    } else {
                        zF = false;
                    }
                    if (!zF) {
                        arrayList.add(next);
                    }
                    it = it;
                    tbbVar2 = tbbVar2;
                }
                tbbVar = tbbVar2;
            } else {
                tbbVar = tbbVar2;
                arrayList = arrayList5;
            }
            if ((ktbVar2.b.b.getValue() instanceof etb) && (v30Var = (v30) q3cVar.L1.d.b.getValue()) != null) {
                long j = v30Var.a;
                if (arrayList.isEmpty()) {
                    q3cVar.E6();
                    break;
                }
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        q3cVar.E6();
                        break;
                    }
                    ysb ysbVar = ((yob) it2.next()).d;
                    v30Var2 = (ysbVar == null || (y60Var = ysbVar.c) == null) ? null : new v30(y60Var.b);
                } while (!(v30Var2 == null ? false : v30.b(v30Var2.a, j)));
            }
            jsb jsbVar2 = upbVar2.f;
            vrb vrbVar3 = jsbVar2 instanceof vrb ? (vrb) jsbVar2 : null;
            if (vrbVar3 == null || !vrbVar3.e) {
                vrbVar3 = null;
            }
            wrb wrbVar3 = jsbVar2 instanceof wrb ? (wrb) jsbVar2 : null;
            ftb ftbVar = (ftb) ktbVar2.b.b.getValue();
            etb etbVar = ftbVar instanceof etb ? (etb) ftbVar : null;
            List listA = etbVar != null ? etbVar.a() : null;
            v2y v2yVarB = myh.b(new gf4(arrayList, b));
            if (listA != null) {
                if (z) {
                    List list = listA;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                v30 v30Var3 = (v30) it3.next();
                                long j2 = v30Var3.a;
                                if (((Set) v2yVarB.getValue()).contains(v30Var3)) {
                                }
                            }
                        }
                    }
                    z2 = false;
                }
                z2 = true;
            } else {
                z2 = false;
            }
            q3cVar.k3((upbVar2.l == null || z2) ? new opb(arrayList) : npb.a);
            dabVar.getClass();
            an.a aVar = an.Companion;
            sbb sbbVar = (sbb) dabVar.b.s();
            aVar.valueById((sbbVar == null || (filter = sbbVar.a) == null || (activityUids = filter.getActivityUids()) == null) ? null : (String) CollectionsKt.firstOrNull(activityUids));
            boolean z3 = upbVar2.h;
            boolean z4 = upbVar2.k;
            nsb nsbVar = upbVar2.i;
            rie rieVar = upbVar2.b;
            x0cVar2.h = upbVar2;
            x0cVar2.i = wc5Var;
            x0cVar2.j = arrayList;
            x0cVar2.k = vrbVar3;
            x0cVar2.l = wrbVar3;
            x0cVar2.o = 1;
            wrb wrbVar4 = wrbVar3;
            vrb vrbVar4 = vrbVar3;
            obj = null;
            if (q3cVar.j7(arrayList, vrbVar4, wrbVar4, z3, z4, nsbVar, rieVar, wc5Var, x0cVar2) == vo6Var) {
                return vo6Var;
            }
            wc5Var2 = wc5Var;
            vrbVar = vrbVar4;
            wrbVar = wrbVar4;
            arrayList2 = arrayList;
        } else {
            if (i6 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wrb wrbVar5 = x0cVar2.l;
            vrbVar = x0cVar2.k;
            ArrayList arrayList6 = x0cVar2.j;
            wc5Var2 = x0cVar2.i;
            upb upbVar3 = x0cVar2.h;
            hzg.W(obj2);
            wrbVar = wrbVar5;
            obj = null;
            upbVar2 = upbVar3;
            tbbVar = tbbVar2;
            arrayList2 = arrayList6;
        }
        w2v w2vVar = upbVar2.j;
        tpb tpbVar2 = upbVar2.a;
        dab dabVar2 = (dab) tbbVar;
        Filter filterD = dabVar2.d();
        Filter filterApplyToFilter = (w2vVar == null || (u2vVar = w2vVar.a) == null) ? filterD : SearchConfigToFilterKt.applyToFilter(u2vVar, filterD);
        if (filterApplyToFilter.isNls()) {
            filterApplyToFilter = Filter.copy$default(filterApplyToFilter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554427, null);
        }
        Filter filter2 = filterApplyToFilter;
        String str6 = "ExploreFilterProvider";
        Object obj3 = obj;
        if (!Intrinsics.f(filter2, filterD)) {
            filter2.getClass();
            y.e("ExploreFilterProvider", "Emitting filter from SearchConfig (no re-search)");
            dabVar2.b.g(new sbb(filter2, false, false, 4));
        }
        if (w2vVar != null && (psbVar = w2vVar.b) != null) {
            int i7 = pvb.b[psbVar.ordinal()];
            if (i7 == 1) {
                ovbVar = ovb.BestMatch;
            } else if (i7 == 2) {
                ovbVar = ovb.Closest;
            } else if (i7 == 3) {
                ovbVar = ovb.MostPopular;
            } else if (i7 == 4) {
                ovbVar = ovb.NewlyAdded;
            } else {
                if (i7 != 5) {
                    k530.a();
                    return obj3;
                }
                ovbVar = ovb.Seasonal;
            }
            if (ovbVar != null) {
                nvb nvbVar = q3cVar.p;
                nvbVar.getClass();
                nvbVar.a.m(obj3, new psw(ovbVar, 4));
            }
        }
        y.a("ExploreViewModel", "Trail list update: " + arrayList2.size() + " results");
        q3cVar.e2 = arrayList2.size() + q3cVar.e2;
        if (q3cVar.f2) {
            int i8 = q3cVar.d2;
            q3cVar.d2 = i8 + 1;
            new Integer(i8);
            str2 = "Emitting filter from SearchConfig (no re-search)";
            r15 = 0;
            str4 = "ExploreFilterProvider";
            str3 = "ExploreViewModel";
            i4 = 3;
        } else {
            uc5 uc5Var = wc5Var2 instanceof uc5 ? (uc5) wc5Var2 : null;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : arrayList2) {
                yob yobVar = (yob) obj4;
                if (yobVar.b == dpb.TRAIL && yobVar.d != null) {
                    arrayList7.add(obj4);
                }
            }
            if (arrayList7.isEmpty()) {
                i = 0;
            } else {
                Iterator it4 = arrayList7.iterator();
                i = 0;
                while (it4.hasNext()) {
                    ysb ysbVar2 = ((yob) it4.next()).d;
                    if (ysbVar2 != null && uc5Var != null) {
                        y60 y60Var2 = ysbVar2.c;
                        y60Var2.getClass();
                        if (xc5.c(uc5Var).c(y60Var2) && (i = i + 1) < 0) {
                            iz4.o();
                            throw null;
                        }
                    }
                }
            }
            long j3 = i;
            if (arrayList7.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it5 = arrayList7.iterator();
                i2 = 0;
                while (it5.hasNext()) {
                    ysb ysbVar3 = ((yob) it5.next()).d;
                    if (ysbVar3 == null || uc5Var == null) {
                        str = str6;
                        arrayList3 = arrayList2;
                    } else {
                        str = str6;
                        arrayList3 = arrayList2;
                        if (uc5Var.a(ysbVar3.c.b) && (i2 = i2 + 1) < 0) {
                            iz4.o();
                            throw null;
                        }
                    }
                    str6 = str;
                    arrayList2 = arrayList3;
                }
            }
            String str7 = str6;
            ArrayList arrayList8 = arrayList2;
            long j4 = i2;
            if (arrayList7.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it6 = arrayList7.iterator();
                i3 = 0;
                while (it6.hasNext()) {
                    if (((yob) it6.next()).r && (i3 = i3 + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            r15 = 0;
            mr4 mr4VarG = a930.G(this);
            str2 = "Emitting filter from SearchConfig (no re-search)";
            str3 = "ExploreViewModel";
            str4 = str7;
            a1c a1cVar = new a1c(this, null, arrayList8, j3, j4, i3);
            q3cVar = this;
            i4 = 3;
            ln1.f0(mr4VarG, null, null, a1cVar, 3);
        }
        if (r16 != 0) {
            y.a(str3, "Sending event to zoom to newly received map bounds");
            ln1.f0(a930.G(q3cVar), r15, r15, new v6b((Object) q3cVar, (Continuation) r15, (Object) tpbVar2, (byte) 26), i4);
        }
        if (r16 == 0) {
            LocationFilter location2 = dabVar2.d().getLocation();
            boolean zIsDistanceAwayApplied = FilterKt.isDistanceAwayApplied(dabVar2.d());
            if (location2 == null || !FilterKt.hasNoBoundingBox(location2) || zIsDistanceAwayApplied) {
                continuation = null;
            } else {
                List list2 = q3cVar.U4().c;
                ArrayList<ysb> arrayList9 = new ArrayList(jz4.q(10, list2));
                Iterator it7 = list2.iterator();
                while (it7.hasNext()) {
                    arrayList9.add(((l6i) it7.next()).a);
                }
                q3cVar.r.getClass();
                y.a("ReboundMapBasedOnTrailResultsUseCase", "Setting new bounds");
                ArrayList arrayList10 = new ArrayList(jz4.q(10, arrayList9));
                for (ysb ysbVar4 : arrayList9) {
                    arrayList10.add(new lcw(ysbVar4.b().b().b, ysbVar4.b().b().c));
                }
                qbw qbwVarJ0 = bb20.J0(arrayList10);
                ufb ufbVar = qbwVarJ0 != null ? new ufb(qbwVarJ0, false) : null;
                if (ufbVar != null) {
                    continuation = null;
                    ln1.f0(a930.G(q3cVar), null, null, new f2c(q3cVar, continuation, ufbVar, (byte) 1), 3);
                } else {
                    continuation = null;
                }
            }
        } else {
            continuation = null;
        }
        wpb wpbVar = upbVar2.g;
        Filter filterD2 = dabVar2.d();
        LocationFilter location3 = filterD2.getLocation();
        if (location3 == null || (exploreLocation = location3.getExploreLocation()) == null || exploreLocation.i != dpb.PLACE || !StringsKt.T(exploreLocation.b)) {
            vebVar = continuation;
        } else if (Intrinsics.f(exploreLocation.a, wpbVar != null ? Long.valueOf(wpbVar.a) : continuation)) {
            vebVar = exploreLocation;
        } else {
            vebVar = continuation;
        }
        if (wpbVar != null && vebVar != 0) {
            LocationFilter location4 = filterD2.getLocation();
            Filter filterCopy$default = Filter.copy$default(filterD2, null, null, false, location4 != null ? LocationFilter.copy$default(location4, null, null, veb.a(vebVar, wpbVar.b, null, wpbVar.c, wpbVar.d, 118781), null, null, false, 59, null) : continuation, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null);
            filterCopy$default.getClass();
            y.e(str4, str2);
            dabVar2.b.g(new sbb(filterCopy$default, false, false, 4));
        }
        if (wrbVar != 0) {
            ktbVar2.getClass();
            ktbVar = ktbVar2;
            e6x e6xVar2 = ktbVar.a;
            while (true) {
                Object value2 = e6xVar2.getValue();
                Object ctbVar = (ftb) value2;
                if (ctbVar instanceof ctb) {
                    wrbVar2 = wrbVar;
                    if (!ulq.b(((ctb) ctbVar).a.a, wrbVar2.a)) {
                    }
                    if (ctbVar == null) {
                        ctbVar = new ctb(wrbVar2, y9a.b);
                    }
                    if (e6xVar2.k(value2, ctbVar)) {
                        break;
                    }
                    wrbVar = wrbVar2;
                } else {
                    wrbVar2 = wrbVar;
                }
                ctbVar = continuation;
                if (ctbVar == null) {
                    ctbVar = new ctb(wrbVar2, y9a.b);
                }
                if (e6xVar2.k(value2, ctbVar)) {
                    break;
                    break;
                }
                wrbVar = wrbVar2;
            }
        } else {
            ktbVar = ktbVar2;
        }
        if (vrbVar != 0) {
            String str8 = upbVar2.e;
            hj3 hj3Var = q3cVar.M1;
            if (str8 != null) {
                gj3 gj3VarA = hj3Var.a(str8);
                if (gj3VarA != null) {
                    cj3Var = new cj3(gj3VarA);
                }
                ktbVar.getClass();
                e6xVar = ktbVar.a;
                while (true) {
                    value = e6xVar.getValue();
                    atbVar = (ftb) value;
                    if (atbVar instanceof atb) {
                        vrbVar2 = vrbVar;
                        if (!q6p.b(((atb) atbVar).a.a, vrbVar2.a)) {
                        }
                        if (atbVar == null) {
                            atbVar = new atb(vrbVar2, cj3Var, y9a.b);
                        }
                        if (e6xVar.k(value, atbVar)) {
                            break;
                        }
                        vrbVar = vrbVar2;
                    } else {
                        vrbVar2 = vrbVar;
                    }
                    atbVar = continuation;
                    if (atbVar == null) {
                        atbVar = new atb(vrbVar2, cj3Var, y9a.b);
                    }
                    if (e6xVar.k(value, atbVar)) {
                        break;
                        break;
                    }
                    vrbVar = vrbVar2;
                }
            } else {
                hj3Var.getClass();
            }
            cj3Var = continuation;
            ktbVar.getClass();
            e6xVar = ktbVar.a;
            while (true) {
                value = e6xVar.getValue();
                atbVar = (ftb) value;
                if (atbVar instanceof atb) {
                    vrbVar2 = vrbVar;
                    if (!q6p.b(((atb) atbVar).a.a, vrbVar2.a)) {
                    }
                    if (atbVar == null) {
                        atbVar = new atb(vrbVar2, cj3Var, y9a.b);
                    }
                    if (e6xVar.k(value, atbVar)) {
                        break;
                        break;
                    }
                    vrbVar = vrbVar2;
                } else {
                    vrbVar2 = vrbVar;
                }
                atbVar = continuation;
                if (atbVar == null) {
                    atbVar = new atb(vrbVar2, cj3Var, y9a.b);
                }
                if (e6xVar.k(value, atbVar)) {
                    break;
                    break;
                }
                vrbVar = vrbVar2;
            }
        }
        rie rieVar2 = upbVar2.b;
        q3cVar.d.I4(new b6a((Object) q3cVar, (!((Boolean) q3cVar.T.a.a(kdk.MapServerBoundingBoxEnabled, Boolean.FALSE, kzq.Apply)).booleanValue() || rieVar2 == null) ? continuation : new se8(rieVar2.a, rieVar2.b, rieVar2.c, rieVar2.d), (byte) 18));
        return Unit.a;
    }

    @Override // defpackage.zq1
    public final void K4(qlo qloVar) {
        this.j.K4(qloVar);
    }

    public final void K6() {
        this.h.i();
    }

    @Override // defpackage.aoh
    public final void L1() {
        this.i.L1();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L6(yk6 yk6Var) {
        y0c y0cVar;
        boolean z;
        if (yk6Var instanceof y0c) {
            y0cVar = (y0c) yk6Var;
            int i = y0cVar.j;
            if ((i & Level.ALL_INT) != 0) {
                y0cVar.j = i - Level.ALL_INT;
            } else {
                y0cVar = new y0c(this, yk6Var);
            }
        } else {
            y0cVar = new y0c(this, yk6Var);
        }
        Object objB = y0cVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y0cVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            yif yifVar = this.I.a;
            ree reeVar = ree.b;
            y0cVar.j = 1;
            objB = ((zif) yifVar).b(reeVar, y0cVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            ljo ljoVar = this.P;
            z = ((Boolean) ljoVar.e.getValue(ljoVar, ljo.f[0])).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.lv20
    public final void M4(boolean z) {
        this.g.M4(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M6(yk6 yk6Var) {
        z0c z0cVar;
        if (yk6Var instanceof z0c) {
            z0cVar = (z0c) yk6Var;
            int i = z0cVar.j;
            if ((i & Level.ALL_INT) != 0) {
                z0cVar.j = i - Level.ALL_INT;
            } else {
                z0cVar = new z0c(this, yk6Var);
            }
        } else {
            z0cVar = new z0c(this, yk6Var);
        }
        Object objH = z0cVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z0cVar.j;
        if (i2 == 0) {
            hzg.W(objH);
            z0cVar.j = 1;
            objH = this.G.h(z0cVar);
            if (objH != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objH);
                return objH;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objH);
        if (!((Boolean) objH).booleanValue()) {
            return Boolean.FALSE;
        }
        yif yifVar = this.I.a;
        xee xeeVar = xee.b;
        z0cVar.j = 2;
        Object objB = ((zif) yifVar).b(xeeVar, z0cVar);
        return objB == vo6Var ? vo6Var : objB;
    }

    @Override // defpackage.lv20
    public final void N() {
        this.g.N();
    }

    @Override // defpackage.nr20
    public final void N3(String str) {
        this.g.X1(str);
    }

    @Override // defpackage.zq1
    public final c6x N4() {
        return this.j.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object N6(long j, lqq lqqVar, i43 i43Var, List list, yk6 yk6Var) {
        b1c b1cVar;
        al0 al0Var;
        al0 al0Var2;
        lqq lqqVar2;
        long j2;
        ArrayList arrayList;
        mlq mlqVar;
        bqq bqqVar;
        if (yk6Var instanceof b1c) {
            b1cVar = (b1c) yk6Var;
            int i = b1cVar.p;
            if ((i & Level.ALL_INT) != 0) {
                b1cVar.p = i - Level.ALL_INT;
            } else {
                b1cVar = new b1c(this, yk6Var);
            }
        } else {
            b1cVar = new b1c(this, yk6Var);
        }
        Object obj = b1cVar.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b1cVar.p;
        if (i2 == 0) {
            hzg.W(obj);
            i43Var.getClass();
            switch (cz0.c[(i43Var.isLegacyType() ? i43Var.fromLegacyEquivalent() : i43Var).ordinal()]) {
                case 1:
                    al0Var = al0.Alltrailsv2;
                    break;
                case 2:
                    al0Var = al0.Osm;
                    break;
                case 3:
                    al0Var = al0.Ocm;
                    break;
                case 4:
                    al0Var = al0.Road;
                    break;
                case 5:
                    al0Var = al0.Satellite;
                    break;
                case 6:
                    al0Var = al0.Topo;
                    break;
                case 7:
                    al0Var = al0.Terrain;
                    break;
                case 8:
                    al0Var = al0.Worldtopo;
                    break;
                case 9:
                    al0Var = al0.IgnPlan;
                    break;
                case 10:
                    al0Var = al0.IgnScan25;
                    break;
                case 11:
                    al0Var = al0.BritishOs;
                    break;
                default:
                    al0Var = al0.Unknown;
                    break;
            }
            al0Var2 = al0Var;
            ArrayList arrayListV = list != null ? j62.V(list) : null;
            ktb ktbVar = this.J1;
            ktbVar.getClass();
            bqq bqqVar2 = ktbVar.b.b.getValue() instanceof ctb ? aqq.b : zpq.b;
            mlq mlqVar2 = this.w;
            b1cVar.i = mlqVar2;
            lqqVar2 = lqqVar;
            b1cVar.j = lqqVar2;
            b1cVar.k = al0Var2;
            b1cVar.l = arrayListV;
            b1cVar.m = bqqVar2;
            j2 = j;
            b1cVar.h = j2;
            b1cVar.p = 1;
            Object objO = cn3.O(this.W1, b1cVar);
            if (objO == vo6Var) {
                return vo6Var;
            }
            arrayList = arrayListV;
            mlqVar = mlqVar2;
            obj = objO;
            bqqVar = bqqVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = b1cVar.h;
            bqqVar = b1cVar.m;
            ArrayList arrayList2 = b1cVar.l;
            al0Var2 = b1cVar.k;
            lqq lqqVar3 = b1cVar.j;
            mlqVar = b1cVar.i;
            hzg.W(obj);
            j2 = j3;
            arrayList = arrayList2;
            lqqVar2 = lqqVar3;
        }
        al0 al0Var3 = al0Var2;
        Filter filter = (Filter) obj;
        ArrayList arrayListD = filter != null ? nyc.d(filter) : null;
        mlqVar.getClass();
        lqqVar2.getClass();
        bqqVar.getClass();
        mp0 mp0Var = mp0.Tap;
        mlqVar.a.b(new kro(null, null, arrayListD, null, al0Var3, arrayList, mp0Var, null, null, null, null, null, mlq.a(bqqVar), Long.valueOf(j2), op0.ExploreMap, shj.Y(lqqVar2), null, null, 30537967));
        return Unit.a;
    }

    @Override // defpackage.st20
    public final void O4(boolean z) {
        this.f.O4(z);
    }

    @Override // defpackage.st20
    public final void O5(mr4 mr4Var) {
        this.f.O5(mr4Var);
    }

    public final void O6() {
        HomepageState homepageState = (HomepageState) this.q2.getValue();
        if (homepageState instanceof HomepageState.InputMode) {
            k7(((HomepageState.InputMode) homepageState).c);
        } else {
            k7(this.p2);
        }
    }

    @Override // defpackage.st20
    public final void P(h50 h50Var, boolean z, boolean z2) {
        this.f.P(h50Var, z, z2);
    }

    public final void P6(long j, int i, dpb dpbVar) {
        dpbVar.getClass();
        ln1.f0(a930.G(this), this.z, null, new y1c(this, dpbVar, j, i, null), 2);
    }

    @Override // defpackage.qt20
    public final void Q2(long j) {
        Object next;
        Iterator it = this.g.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            or20 or20Var = or20.Editing;
            C4(h50Var, or20Var);
            b1(h50Var, or20Var, gy0.Explore);
            k3(w3c.a);
        }
    }

    public final void Q6() {
        Continuation continuation = null;
        if (!this.t.isConnected()) {
            ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 23), 3);
            return;
        }
        this.n.b(new r02(null, kh0.AreaMap, Long.valueOf(U4().c.size()), 1));
        ln1.f0(a930.G(this), null, null, new f0((bl20) this, continuation, (byte) 1), 3);
    }

    @Override // defpackage.lv20
    public final Object R0(Long l, vie vieVar, yk6 yk6Var) {
        return this.g.R0(l, vieVar, yk6Var);
    }

    @Override // defpackage.dio
    public final List R3() {
        return this.c.R3();
    }

    public final void R6(long j) {
        this.n.b(new vnp(uo0.ExploreListView, ae0.ExploreTabListView, String.valueOf(j)));
        ln1.f0(a930.G(this), null, null, new a2c(this, null, j), 3);
    }

    @Override // defpackage.lv20
    public final void S4() {
        this.g.S4();
    }

    public final void S6(long j) {
        q3c q3cVar;
        Object value;
        r3c r3cVarU4;
        iap iapVar = U4().m;
        if (iapVar != null) {
            if (iapVar instanceof fap) {
                Unit unit = Unit.a;
                q3cVar = this;
            } else {
                Continuation continuation = null;
                if (iapVar instanceof eap) {
                    q3cVar = this;
                    ln1.f0(a930.G(this), null, null, new a2c(q3cVar, j, continuation, (byte) 1), 3);
                } else {
                    q3cVar = this;
                    if (iapVar instanceof gap) {
                        ln1.f0(a930.G(q3cVar), null, null, new a2c(q3cVar, j, continuation, (byte) 2), 3);
                    } else if (iapVar instanceof hap) {
                        ln1.f0(a930.G(q3cVar), null, null, new a2c(q3cVar, j, continuation, (byte) 3), 3);
                    }
                }
            }
            b6x b6xVar = q3cVar.d;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((r3c) b6xVar.U4()).getClass();
                r3cVarU4 = q3cVar.U4();
                q3cVar.l.getClass();
            } while (!e6xVar.k(value, ug5.v(r3cVarU4, fap.a)));
            return;
        }
        k530.a();
    }

    @Override // defpackage.lv20
    public final h50 T3(ev20 ev20Var) {
        return this.g.T3(ev20Var);
    }

    public final void T6(double d, long j, lqq lqqVar, String str) {
        str.getClass();
        lqqVar.getClass();
        ln1.f0(a930.G(this), null, null, new c2c(this, null, j, str, lqqVar, d), 3);
    }

    @Override // defpackage.qt20
    public final void U3() {
        D6();
    }

    @Override // defpackage.zq1
    public final void U5(p7k p7kVar, boolean z, MapPageContext mapPageContext) {
        p7kVar.getClass();
        mapPageContext.getClass();
        this.j.U5(p7kVar, z, mapPageContext);
    }

    public final void U6(List list) {
        Object value;
        ftb ftbVar;
        list.getClass();
        ktb ktbVar = this.J1;
        ktbVar.getClass();
        if (list.isEmpty()) {
            return;
        }
        e6x e6xVar = ktbVar.a;
        do {
            value = e6xVar.getValue();
            ftbVar = (ftb) value;
        } while (!e6xVar.k(value, ftbVar instanceof btb ? ((btb) ftbVar).b(list) : new dtb(list)));
    }

    @Override // defpackage.nr20
    public final void V3(boolean z) {
        F5(z);
    }

    public final void V6() {
        this.d.I4(new ohb(this, (byte) 3));
    }

    @Override // defpackage.lv20
    public final void W1(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        my0Var.getClass();
        this.g.W1(qv20Var, h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.fu20
    public final void W2(eu20 eu20Var, vie vieVar) {
        long j = eu20Var.i;
        lv20 lv20Var = this.g;
        qv20 qv20Var = (qv20) lv20Var.j4().getValue();
        h50 h50VarU5 = lv20Var.u5(j, vieVar);
        if (h50VarU5 != null) {
            f1(qv20Var, h50VarU5, gy0.Explore);
            G2(h50VarU5, true, false);
            ln1.f0(a930.G(this), null, null, new d2c(this, h50VarU5, null, (byte) 2), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object W6(vpb vpbVar, yk6 yk6Var) {
        g2c g2cVar;
        upb upbVar;
        upb upbVar2;
        jsb jsbVar;
        vrb vrbVar;
        Long l;
        if (yk6Var instanceof g2c) {
            g2cVar = (g2c) yk6Var;
            int i = g2cVar.k;
            if ((i & Level.ALL_INT) != 0) {
                g2cVar.k = i - Level.ALL_INT;
            } else {
                g2cVar = new g2c(this, yk6Var);
            }
        } else {
            g2cVar = new g2c(this, yk6Var);
        }
        Object objM = g2cVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g2cVar.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objM);
            upbVar = vpbVar instanceof upb ? (upb) vpbVar : null;
            if (upbVar == null || !upbVar.m) {
                z = false;
                upbVar2 = upbVar;
            } else {
                ycd ycdVarU = this.E1.u();
                g2cVar.h = upbVar;
                g2cVar.k = 1;
                objM = cn3.M(ycdVarU, g2cVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                upbVar2 = upbVar;
            }
            if (z) {
                return null;
            }
            ot00 ot00Var = ot00.ExploreTabListView;
            jsbVar = upbVar2.f;
            if (jsbVar instanceof vrb) {
                vrbVar = (vrb) jsbVar;
            } else {
                vrbVar = null;
            }
            if (vrbVar != null) {
                l = new Long(vrbVar.a);
            } else {
                l = null;
            }
            wpb wpbVar = upbVar2.g;
            return new ft00(ot00Var, l, wpbVar != null ? new Long(wpbVar.a) : null);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        upbVar2 = g2cVar.h;
        hzg.W(objM);
        if (!((Boolean) objM).booleanValue()) {
            upbVar = upbVar2;
            z = false;
            upbVar2 = upbVar;
        }
        if (z) {
            return null;
        }
        ot00 ot00Var2 = ot00.ExploreTabListView;
        jsbVar = upbVar2.f;
        if (jsbVar instanceof vrb) {
            vrbVar = (vrb) jsbVar;
        } else {
            vrbVar = null;
        }
        if (vrbVar != null) {
            l = new Long(vrbVar.a);
        } else {
            l = null;
        }
        wpb wpbVar2 = upbVar2.g;
        return new ft00(ot00Var2, l, wpbVar2 != null ? new Long(wpbVar2.a) : null);
    }

    @Override // defpackage.lv20
    public final void X1(String str) {
        this.g.X1(str);
    }

    @Override // defpackage.nr20
    public final void X4(long j) {
        e6x e6xVar;
        Object value;
        this.T1 = my0.EditForm;
        do {
            e6xVar = this.S1;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.TRUE));
    }

    @Override // defpackage.zq1
    public final void X5(qlo qloVar, double d) {
        this.j.X5(qloVar, d);
    }

    public final void X6() {
        tbb tbbVar = this.k;
        if (FilterKt.hasLocation(((dab) tbbVar).d())) {
            tbb.a(tbbVar, ((dab) tbbVar).d(), 2);
            return;
        }
        tfj.b(this.F, "ExploreViewModel", "retrying call to get location by IP", luv.b(pfj.a), 4);
        ln1.f0(a930.G(this), null, null, new h2c(this, null, (byte) 0), 3);
    }

    public final void Y6(double d, long j, String str) {
        F6();
        a7(new veb(Long.valueOf(j), str, null, null, d, null, null, null, dpb.PARK, null, null, null, null, null, 130016));
        ln1.f0(a930.G(this), null, null, new h2c(this, null, (byte) 1), 3);
    }

    @Override // defpackage.lv20
    public final void Z3(g50 g50Var) {
        this.g.Z3(g50Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object Z6(long j, String str, double d, lqq lqqVar, i43 i43Var, List list, boolean z, yk6 yk6Var) {
        i2c i2cVar;
        long j2;
        double d2;
        String str2;
        double d3;
        String str3;
        if (yk6Var instanceof i2c) {
            i2cVar = (i2c) yk6Var;
            int i = i2cVar.m;
            if ((i & Level.ALL_INT) != 0) {
                i2cVar.m = i - Level.ALL_INT;
            } else {
                i2cVar = new i2c(this, yk6Var);
            }
        } else {
            i2cVar = new i2c(this, yk6Var);
        }
        i2c i2cVar2 = i2cVar;
        Object obj = i2cVar2.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = i2cVar2.m;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            this.i2 = false;
            F6();
            if (z) {
                i2cVar2.i = str;
                i2cVar2.h = j;
                d3 = d;
                i2cVar2.j = d3;
                i2cVar2.m = 1;
                if (N6(j, lqqVar, i43Var, list, i2cVar2) == obj2) {
                    return obj2;
                }
                j2 = j;
                str3 = str;
            } else {
                j2 = j;
                d2 = d;
                str2 = str;
            }
            a7(new veb(new Long(j2), str2, null, null, d2, null, null, null, dpb.POI, null, null, null, null, null, 130016));
            ln1.f0(a930.G(this), null, null, new h2c(this, continuation, (byte) 2), 3);
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        double d4 = i2cVar2.j;
        j2 = i2cVar2.h;
        str3 = i2cVar2.i;
        hzg.W(obj);
        d3 = d4;
        d2 = d3;
        str2 = str3;
        a7(new veb(new Long(j2), str2, null, null, d2, null, null, null, dpb.POI, null, null, null, null, null, 130016));
        ln1.f0(a930.G(this), null, null, new h2c(this, continuation, (byte) 2), 3);
        return Unit.a;
    }

    @Override // defpackage.jo5
    public final Object a6(Set set, boolean z, Continuation continuation) {
        return this.e.a6(set, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e A[EDGE_INSN: B:38:0x008e->B:39:0x008f BREAK  A[LOOP:0: B:33:0x007b->B:63:?]] */
    /* JADX WARN: Code duplicated, block: B:61:0x008e A[SYNTHETIC] */
    public final void a7(veb vebVar) {
        agb agbVarV;
        tfg tfgVarH;
        Iterator it;
        zfb zfbVar;
        vebVar.getClass();
        dpb dpbVar = vebVar.i;
        boolean z = true;
        boolean z2 = dpbVar == dpb.PARK;
        boolean z3 = dpbVar == dpb.POI;
        Long l = vebVar.a;
        if (l == null) {
            z = false;
            break;
        }
        long jLongValue = l.longValue();
        List list = U4().d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    bgb bgbVar = (bgb) this.H1.f.b.getValue();
                    bgbVar.getClass();
                    agbVarV = ta20.v(bgbVar);
                    if (agbVarV != null || (zfbVar = agbVarV.a) == null) {
                        tfgVarH = isg.H(new x8k[0]);
                    } else {
                        tfgVarH = zfbVar.d;
                    }
                    if (tfgVarH.b.isEmpty()) {
                        it = tfgVarH.b.iterator();
                        do {
                            if (it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (((joq) it.next()).i != jLongValue);
                    } else {
                        z = false;
                        break;
                    }
                } else if (((vrb) it2.next()).a == jLongValue) {
                }
            }
        } else {
            bgb bgbVar2 = (bgb) this.H1.f.b.getValue();
            bgbVar2.getClass();
            agbVarV = ta20.v(bgbVar2);
            if (agbVarV != null) {
                tfgVarH = isg.H(new x8k[0]);
            } else {
                tfgVarH = isg.H(new x8k[0]);
            }
            if (tfgVarH.b.isEmpty()) {
                it = tfgVarH.b.iterator();
                do {
                    if (it.hasNext()) {
                        z = false;
                        break;
                    }
                } while (((joq) it.next()).i != jLongValue);
            } else {
                z = false;
                break;
            }
        }
        if ((z2 || z3) && z) {
            Filter filterD = ((dab) this.k).d();
            Integer distanceAway = filterD.getDistanceAway();
            rje distanceAwayIsochrone = filterD.getDistanceAwayIsochrone();
            if (distanceAway != null && distanceAwayIsochrone != null) {
                this.l2 = new Pair(distanceAway, distanceAwayIsochrone);
            }
        }
        nvb nvbVar = this.p;
        ovb ovbVar = ovb.MostPopular;
        nvbVar.getClass();
        ovbVar.getClass();
        synchronized (nvbVar.c) {
            try {
                if (!nvbVar.d) {
                    nvbVar.a.m(null, new psw(ovbVar, 2));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ((dab) this.k).f(vebVar);
    }

    @Override // defpackage.zq1
    public final ycd b0() {
        return this.j.e;
    }

    @Override // defpackage.lv20
    public final void b1(h50 h50Var, or20 or20Var, gy0 gy0Var) {
        or20Var.getClass();
        gy0Var.getClass();
        this.g.b1(h50Var, or20Var, gy0Var);
    }

    @Override // defpackage.st20
    public final void b6() {
        this.f.b6();
    }

    public final void b7() {
        Filter filterCopy$default;
        h5n h5nVar = (h5n) this.w2.getValue();
        dab dabVar = (dab) this.k;
        dabVar.getClass();
        y.e("ExploreFilterProvider", "Clear custom location");
        Location location = dabVar.d;
        if (location != null && h5nVar != null) {
            vie vieVar = new vie(location.getLatitude(), location.getLongitude(), (n3l) null);
            rt60 rt60Var = dabVar.a;
            tfj tfjVar = (tfj) rt60Var.d;
            rie rieVar = h5nVar.a;
            vie vieVar2 = rieVar.a;
            vie vieVar3 = rieVar.c;
            vie vieVarE = ofj.E(vieVar2, vieVar3);
            vie vieVarE2 = ofj.E(rieVar.b, rieVar.d);
            ov3 ov3Var = (ov3) rt60Var.b;
            double dA = ov3Var.a(vieVar2, vieVar3);
            double dA2 = ov3Var.a(vieVarE, vieVarE2);
            double d = 16000.0d / dA2;
            double dS = ((k930) rt60Var.c).s(vieVarE2, vieVarE);
            vie vieVarD = qyx.d(qyx.d(vieVar, (dA2 / 2.0d) * d, dS), (dA / 2.0d) * d, 90.0d + dS);
            double d2 = dA2 * d;
            vie vieVarD2 = qyx.d(vieVarD, d2, 180.0d + dS);
            vie vieVarD3 = qyx.d(vieVarD, dA * d, dS - 90.0d);
            rie rieVar2 = new rie(vieVarD, vieVarD2, vieVarD3, qyx.d(vieVarD3, d2, 180.0d + dS));
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "original geobounds: ".concat(hvo.p(rieVar)), null, 12);
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "resized geobounds: ".concat(hvo.p(rieVar2)), null, 12);
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "original top to bottom distance: ".concat(n3l.k(dA)), null, 12);
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "original left to right distance: ".concat(n3l.k(dA2)), null, 12);
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "diameter change factor: " + d, null, 12);
            tfj.c(tfjVar, "AdjustGeoBoundsToFitDiameter", "horizontal bearing: ".concat(qt8.c(dS)), null, 12);
            y.a("ExploreFilterProvider", "Updating filter bounding box to: " + rieVar2);
            AroundPointFilter aroundPointFilter = new AroundPointFilter(location.getLatitude(), location.getLongitude(), null, true, location.getProvider());
            filterCopy$default = Filter.copy$default(dabVar.d(), null, null, false, new LocationFilter(aroundPointFilter, dab.h(rieVar2, h5nVar.b, true), null, aroundPointFilter, null, false, 52, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null);
        } else if (location != null) {
            filterCopy$default = FilterKt.filterWithLocation(dabVar.d(), location);
        } else {
            y.h("ExploreFilterProvider", "clearCustomLocation with no location available");
            filterCopy$default = Filter.copy$default(dabVar.d(), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 25165815, null);
        }
        dabVar.c.g(Boolean.TRUE);
        tbb.a(dabVar, filterCopy$default, 6);
    }

    @Override // defpackage.aoh
    public final void c0(String str) {
        str.getClass();
        this.i.c0(str);
    }

    public final void c7(String str) {
        AroundPointFilter aroundPointFilter;
        AroundPointFilter centerPoint;
        BoundingBoxFilter boundingBox;
        str.getClass();
        tbb tbbVar = this.k;
        LocationFilter location = ((dab) tbbVar).d().getLocation();
        if (location == null || (boundingBox = location.getBoundingBox()) == null) {
            aroundPointFilter = null;
        } else {
            aroundPointFilter = new AroundPointFilter((boundingBox.getSouthWestLatitude() + boundingBox.getNorthEastLatitude()) / 2.0d, (boundingBox.getSouthWestLongitude() + boundingBox.getNorthEastLongitude()) / 2.0d, null, false, null, 24, null);
        }
        if (aroundPointFilter == null) {
            centerPoint = location != null ? location.getCenterPoint() : null;
        } else {
            centerPoint = aroundPointFilter;
        }
        tbb.a(tbbVar, new Filter(null, str, true, new LocationFilter(null, null, null, centerPoint, null, false, 55, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554417, null), 6);
    }

    @Override // defpackage.hu20
    public final void e4(long j, g50 g50Var, or20 or20Var) {
        or20Var.getClass();
        this.g.Z3(g50Var);
        k3(w3c.a);
    }

    @Override // defpackage.lv20
    public final void e6(long j, long j2, h50 h50Var) {
        h50Var.getClass();
        this.g.e6(j, j2, h50Var);
    }

    public final void e7(boolean z) {
        if (!z && U4().g.a) {
            this.v.a(uh0.FilterApplied);
        }
        this.d.I4(new n0c(this, z, (byte) 1));
    }

    @Override // defpackage.lv20
    public final void f1(qv20 qv20Var, h50 h50Var, gy0 gy0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        this.g.f1(qv20Var, h50Var, gy0Var);
    }

    public final void f7() {
        this.i.b();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e4 A[PHI: r5
  0x00e4: PHI (r5v36 java.lang.Double) = (r5v4 java.lang.Double), (r5v6 java.lang.Double) binds: [B:35:0x00e2, B:41:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v36, types: [y9a] */
    public final Serializable g7(List list, String str, List list2, rie rieVar, yk6 yk6Var) {
        o3c o3cVar;
        double d;
        Double d2;
        double dDoubleValue;
        ArrayList arrayList;
        pw5 pw5Var;
        List list3;
        double d3;
        ArrayList arrayList2;
        double d4;
        vie vieVar;
        vie vieVar2;
        double d5;
        double d6;
        rzc rzcVar;
        double d7;
        int i;
        ?? arrayList3;
        ArrayList arrayList4;
        Object next;
        List list4;
        int i2;
        List list5;
        boolean z;
        List list6;
        boolean z2;
        List list7;
        Double dValueOf;
        boolean z3;
        szc szcVar;
        Object next2;
        if (yk6Var instanceof o3c) {
            o3cVar = (o3c) yk6Var;
            int i3 = o3cVar.p;
            if ((i3 & Level.ALL_INT) != 0) {
                o3cVar.p = i3 - Level.ALL_INT;
            } else {
                o3cVar = new o3c(this, yk6Var);
            }
        } else {
            o3cVar = new o3c(this, yk6Var);
        }
        Object obj = o3cVar.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = o3cVar.p;
        if (i4 == 0) {
            hzg.W(obj);
            ArrayList arrayListS = CollectionsKt.S(CollectionsKt.s0(a.c(str), list2));
            if (rieVar != null) {
                vie vieVar3 = rieVar.a;
                vie vieVar4 = rieVar.b;
                double dB = vieVar4.b(vieVar3) * 1000.0d;
                float f = this.z2 - 48.0f;
                d = 0.0d;
                double d8 = vieVar3.b;
                double d9 = vieVar4.b;
                double d10 = dB / ((double) f);
                this.M.getClass();
                double d11 = d8 + d9;
                double d12 = 2.0d;
                double dAbs = Math.abs(d11 / 2.0d);
                double d13 = 22.0d;
                double d14 = 0.0d;
                double d15 = 0.0d;
                while (true) {
                    if (d14 >= d13) {
                        d7 = d15;
                        break;
                    }
                    double d16 = d12;
                    d7 = (d14 + d13) / d16;
                    double dA = fik.a(d7, dAbs) - d10;
                    if (Math.abs(dA) < 0.01d) {
                        break;
                    }
                    if (dA > 0.0d) {
                        d14 = d7;
                        d15 = d14;
                    } else {
                        d13 = d7;
                        d15 = d13;
                    }
                    d12 = d16;
                }
                d2 = new Double(d7);
            } else {
                d = 0.0d;
                d2 = null;
            }
            e6x e6xVar = this.w2;
            h5n h5nVar = (h5n) e6xVar.getValue();
            double d17 = h5nVar != null ? h5nVar.b : d;
            if (d2 == null) {
                h5n h5nVar2 = (h5n) e6xVar.getValue();
                d2 = h5nVar2 != null ? new Double(h5nVar2.e) : null;
                if (d2 != null) {
                    dDoubleValue = d2.doubleValue();
                } else {
                    dDoubleValue = 8.0d;
                }
            } else {
                dDoubleValue = d2.doubleValue();
            }
            list.getClass();
            List list8 = list;
            arrayList = new ArrayList(jz4.q(10, list8));
            Iterator it = list8.iterator();
            while (it.hasNext()) {
                yob yobVar = (yob) it.next();
                String strB = yobVar.getObjectId();
                ysb ysbVar = yobVar.d;
                vrb vrbVar = yobVar.n;
                wrb wrbVar = yobVar.o;
                strB.getClass();
                dpb dpbVar = yobVar.b;
                int[] iArr = gpb.a;
                Iterator it2 = it;
                int i5 = iArr[dpbVar.ordinal()];
                if (i5 != 3) {
                    if (i5 != 5) {
                        Location locationA = yobVar.a();
                        if (locationA != null) {
                            vieVar2 = new vie(locationA.getLatitude(), locationA.getLongitude(), (n3l) null);
                        }
                    } else if (wrbVar != null) {
                        vieVar = wrbVar.b;
                        vieVar2 = vieVar;
                    }
                    vieVar2 = null;
                } else if (vrbVar != null) {
                    vieVar = vrbVar.d;
                    vieVar2 = vieVar;
                } else {
                    vieVar2 = null;
                }
                veb vebVar = yobVar.e;
                int i6 = iArr[dpbVar.ordinal()];
                if (i6 != 1) {
                    if (i6 == 3) {
                        if (vrbVar != null) {
                            d5 = vrbVar.i;
                        } else if (vebVar != null) {
                            d5 = vebVar.e;
                        } else {
                            d6 = d;
                        }
                        d6 = d5;
                    } else if (i6 != 4) {
                        if (i6 == 5) {
                            if (wrbVar != null) {
                                d5 = wrbVar.h;
                            } else if (vebVar != null) {
                                d5 = vebVar.e;
                            }
                            d6 = d5;
                        }
                        d6 = d;
                    } else if (vebVar != null) {
                        d5 = vebVar.e;
                        d6 = d5;
                    } else {
                        d6 = d;
                    }
                } else if (ysbVar != null) {
                    d5 = ysbVar.g;
                    d6 = d5;
                } else {
                    d6 = d;
                }
                if ((vrbVar != null ? vrbVar.g : null) == urb.National) {
                    rzcVar = rzc.NationalPark;
                } else if ((vrbVar != null ? vrbVar.g : null) == urb.Other) {
                    rzcVar = rzc.RegionalPark;
                } else if (wrbVar != null) {
                    rzcVar = rzc.Poi;
                } else {
                    rzcVar = ysbVar != null ? rzc.Trail : rzc.Unknown;
                }
                arrayList.add(new szc(strB, vieVar2, d6, rzcVar, ysbVar != null ? ysbVar.f : null));
                it = it2;
            }
            o3cVar.h = list;
            pw5Var = this.K;
            o3cVar.i = pw5Var;
            o3cVar.j = arrayList;
            o3cVar.k = arrayListS;
            o3cVar.l = d17;
            o3cVar.m = dDoubleValue;
            o3cVar.p = 1;
            Object objB = this.V.b.b(ggc.ShouldFilterCollisions, o3cVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            list3 = list;
            d3 = dDoubleValue;
            arrayList2 = arrayListS;
            d4 = d17;
            obj = objB;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d18 = o3cVar.m;
            double d19 = o3cVar.l;
            arrayList2 = o3cVar.k;
            arrayList = o3cVar.j;
            pw5Var = o3cVar.i;
            list3 = o3cVar.h;
            hzg.W(obj);
            d3 = d18;
            d4 = d19;
            d = 0.0d;
        }
        pw5 pw5Var2 = pw5Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        pw5Var2.getClass();
        arrayList.getClass();
        arrayList2.getClass();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((szc) obj2).d == rzc.NationalPark) {
                arrayList5.add(obj2);
            }
        }
        List listB0 = CollectionsKt.B0(arrayList5, new ms7((byte) 14));
        if (zBooleanValue) {
            List<szc> list9 = listB0;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list9) {
                if (arrayList2.contains(((szc) obj3).a)) {
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList(arrayList6);
            for (szc szcVar2 : list9) {
                if (!arrayList2.contains(szcVar2.a)) {
                    Iterator it3 = arrayList7.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            szcVar = szcVar2;
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                        szc szcVar3 = szcVar2;
                        szcVar = szcVar3;
                        if (pw5Var2.r((szc) next2, szcVar3, d4, d3, true)) {
                            break;
                        }
                        szcVar2 = szcVar;
                    }
                    if (((szc) next2) == null) {
                        arrayList7.add(szcVar);
                    }
                }
            }
            listB0 = arrayList7;
        }
        List list10 = listB0;
        double d20 = 9.0d;
        if (d3 < 7.0d) {
            i = 0;
        } else if (d3 < 9.0d) {
            i = 3;
        } else {
            i = d3 < 13.0d ? 5 : Integer.MAX_VALUE;
        }
        List listF0 = CollectionsKt.F0(i, list10);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : arrayList) {
            if (((szc) obj4).d == rzc.Trail) {
                arrayList8.add(obj4);
            }
        }
        List listB1 = CollectionsKt.B0(arrayList8, new ms7((byte) 15));
        if (zBooleanValue) {
            listB1 = pw5Var2.h(listB1, listF0, d4, d3, arrayList2);
        }
        List list11 = listF0;
        int i7 = (d3 > 13.0d ? 1 : (d3 == 13.0d ? 0 : -1));
        int i8 = i7 < 0 ? 10 : d3 < 15.0d ? 12 : Integer.MAX_VALUE;
        int i9 = d3 < 15.0d ? 100 : 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj5 : listB1) {
            double d21 = d20;
            szc szcVar4 = (szc) obj5;
            vie vieVar5 = szcVar4.e;
            if (vieVar5 == null) {
                vieVar5 = szcVar4.b;
            }
            Object arrayList9 = linkedHashMap.get(vieVar5);
            if (arrayList9 == null) {
                arrayList9 = new ArrayList();
                linkedHashMap.put(vieVar5, arrayList9);
            }
            ((List) arrayList9).add(obj5);
            d20 = d21;
        }
        double d22 = d20;
        ArrayList arrayList10 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            vie vieVar6 = (vie) entry.getKey();
            List list12 = (List) entry.getValue();
            List list13 = list12;
            Iterator it4 = list13.iterator();
            if (it4.hasNext()) {
                double dMax = ((szc) it4.next()).c;
                while (it4.hasNext()) {
                    dMax = Math.max(dMax, ((szc) it4.next()).c);
                    zBooleanValue = zBooleanValue;
                    list11 = list11;
                }
                z2 = zBooleanValue;
                list7 = list11;
                dValueOf = Double.valueOf(dMax);
            } else {
                z2 = zBooleanValue;
                list7 = list11;
                dValueOf = null;
            }
            double dDoubleValue2 = dValueOf != null ? dValueOf.doubleValue() : d;
            if (!(list13 instanceof Collection) || !list13.isEmpty()) {
                Iterator it5 = list13.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z3 = false;
                        break;
                    }
                    if (arrayList2.contains(((szc) it5.next()).a)) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
                break;
                break;
            }
            arrayList10.add(new tzc(vieVar6, list12, dDoubleValue2, z3));
            zBooleanValue = z2;
            list11 = list7;
        }
        boolean z4 = zBooleanValue;
        List list14 = list11;
        List listB2 = CollectionsKt.B0(arrayList10, new ne6((Object) new ms7((byte) 18), (byte) 5));
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Iterator it6 = listB2.iterator();
        while (it6.hasNext() && arrayList11.size() < i8) {
            tzc tzcVar = (tzc) it6.next();
            boolean z5 = tzcVar.d;
            List list15 = tzcVar.b;
            if (!z4 || z5) {
                list4 = listB2;
                i2 = i7;
                list5 = list3;
                z = false;
            } else if (arrayList12.isEmpty()) {
                arrayList13.add(muv.d(tzcVar));
                list4 = listB2;
                i2 = i7;
                list5 = list3;
                z = false;
            } else {
                ArrayList arrayList14 = new ArrayList();
                for (Object obj6 : arrayList13) {
                    List list16 = listB2;
                    Set set = (Set) obj6;
                    int i10 = i7;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        list6 = list3;
                        break;
                        break;
                    }
                    Iterator it7 = set.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            list6 = list3;
                            break;
                        }
                        tzc tzcVar2 = (tzc) it7.next();
                        Iterator it8 = it7;
                        List list17 = list15;
                        list6 = list3;
                        if (!(list17 instanceof Collection) || !list17.isEmpty()) {
                            Iterator it9 = list17.iterator();
                            while (it9.hasNext()) {
                                szc szcVar5 = (szc) it9.next();
                                List list18 = tzcVar2.b;
                                Iterator it10 = it9;
                                if (!(list18 instanceof Collection) || !list18.isEmpty()) {
                                    Iterator it11 = list18.iterator();
                                    while (it11.hasNext()) {
                                        if (pw5Var2.r((szc) it11.next(), szcVar5, d4, d3, false)) {
                                            arrayList14.add(obj6);
                                            break;
                                        }
                                    }
                                }
                                it9 = it10;
                            }
                        }
                        it7 = it8;
                        list3 = list6;
                    }
                    i7 = i10;
                    listB2 = list16;
                    list3 = list6;
                }
                list4 = listB2;
                i2 = i7;
                list5 = list3;
                if (!arrayList14.isEmpty()) {
                    Iterator it12 = arrayList14.iterator();
                    while (true) {
                        if (!it12.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((Set) it12.next()).size() >= 3) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    if (arrayList14.isEmpty()) {
                        arrayList13.add(muv.d(tzcVar));
                    } else {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.add(tzcVar);
                        Iterator it13 = arrayList14.iterator();
                        while (it13.hasNext()) {
                            linkedHashSet.addAll((Set) it13.next());
                        }
                        p310.a(arrayList13).removeAll(arrayList14);
                        arrayList13.add(linkedHashSet);
                    }
                }
            }
            if (!z) {
                arrayList11.add(tzcVar);
                arrayList12.addAll(list15);
            }
            i7 = i2;
            listB2 = list4;
            list3 = list5;
        }
        List list19 = listB2;
        int i11 = i7;
        List list20 = list3;
        ArrayList arrayList15 = new ArrayList();
        Iterator it14 = arrayList11.iterator();
        while (it14.hasNext()) {
            oz4.w(arrayList15, ((tzc) it14.next()).b);
        }
        if (i9 <= 0) {
            arrayList3 = y9a.b;
        } else {
            ArrayList arrayList16 = new ArrayList();
            for (Object obj7 : list19) {
                if (!arrayList11.contains((tzc) obj7)) {
                    arrayList16.add(obj7);
                }
            }
            List listF1 = CollectionsKt.F0(i9, arrayList16);
            ArrayList<szc> arrayList17 = new ArrayList();
            Iterator it15 = listF1.iterator();
            while (it15.hasNext()) {
                oz4.w(arrayList17, ((tzc) it15.next()).b);
            }
            arrayList3 = new ArrayList(jz4.q(10, arrayList17));
            for (szc szcVar6 : arrayList17) {
                rzc rzcVar2 = rzc.CollapsedTrail;
                String str2 = szcVar6.a;
                vie vieVar7 = szcVar6.b;
                double d23 = szcVar6.c;
                vie vieVar8 = szcVar6.e;
                rzcVar2.getClass();
                arrayList3.add(new szc(str2, vieVar7, d23, rzcVar2, vieVar8));
            }
        }
        List listH = (List) arrayList3;
        List list21 = list14;
        ArrayList arrayListS0 = CollectionsKt.s0(list21, arrayList15);
        ArrayList arrayList18 = new ArrayList();
        for (Object obj8 : arrayList) {
            if (((szc) obj8).d == rzc.RegionalPark) {
                arrayList18.add(obj8);
            }
        }
        List listB3 = CollectionsKt.B0(arrayList18, new ms7((byte) 16));
        if (z4) {
            arrayList4 = arrayList2;
            listB3 = pw5Var2.h(listB3, arrayListS0, d4, d3, arrayList4);
        } else {
            arrayList4 = arrayList2;
        }
        List list22 = listB3;
        List listF2 = CollectionsKt.F0(i11 < 0 ? 0 : d3 < 15.0d ? 3 : Integer.MAX_VALUE, list22);
        ArrayList arrayListS1 = CollectionsKt.s0(CollectionsKt.s0(list21, arrayList15), listF2);
        ArrayList arrayList19 = new ArrayList();
        for (Object obj9 : arrayList) {
            if (((szc) obj9).d == rzc.Poi) {
                arrayList19.add(obj9);
            }
        }
        List listB4 = CollectionsKt.B0(arrayList19, new ms7((byte) 17));
        if (z4) {
            listB4 = pw5Var2.h(listB4, arrayListS1, d4, d3, arrayList4);
        }
        List list23 = listB4;
        List listF3 = CollectionsKt.F0(d3 < d22 ? 0 : d3 < 15.0d ? 3 : 5, list23);
        y9a y9aVar = y9a.b;
        if (z4) {
            listH = pw5Var2.h(listH, y9aVar, d4, d3, arrayList4);
        }
        ArrayList<szc> arrayListS2 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(list21, arrayList15), listF2), listH), listF3);
        list20.getClass();
        ArrayList arrayList20 = new ArrayList();
        for (szc szcVar7 : arrayListS2) {
            Iterator it16 = list20.iterator();
            do {
                if (!it16.hasNext()) {
                    next = null;
                    break;
                }
                next = it16.next();
            } while (!Intrinsics.f(((yob) next).getObjectId(), szcVar7.a));
            yob yobVar2 = (yob) next;
            if (yobVar2 != null) {
                arrayList20.add(new ty4(yobVar2, szcVar7.d == rzc.CollapsedTrail));
            }
        }
        return arrayList20;
    }

    public final void h7(int i) {
        if (this.i2) {
            return;
        }
        y.a("ExploreViewModel", "Header height to " + i);
        Integer numValueOf = Integer.valueOf(i);
        e6x e6xVar = this.s2;
        e6xVar.getClass();
        e6xVar.m(null, numValueOf);
    }

    @Override // defpackage.lv20
    public final Object i5(List list, lwx lwxVar) {
        return this.g.i5(list, lwxVar);
    }

    public final void i7(HomepageState homepageState) {
        homepageState.getClass();
        e6x e6xVar = this.q2;
        this.p2 = (HomepageState) e6xVar.getValue();
        e6xVar.getClass();
        e6xVar.m(null, homepageState);
    }

    @Override // defpackage.lv20
    public final c6x j4() {
        return this.g.j4();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v41, types: [y9a] */
    /* JADX WARN: Type inference failed for: r33v0, types: [q3c] */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v109 */
    /* JADX WARN: Type inference failed for: r4v110 */
    /* JADX WARN: Type inference failed for: r4v111 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [uc5, wc5] */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final Object j7(ArrayList arrayList, vrb vrbVar, wrb wrbVar, boolean z, boolean z2, nsb nsbVar, rie rieVar, wc5 wc5Var, yk6 yk6Var) {
        p3c p3cVar;
        lxm lxmVar;
        ?? arrayList2;
        y60 y60Var;
        String str;
        wc5 wc5Var2;
        lxm lxmVar2;
        boolean z3;
        boolean z4;
        ArrayList arrayList3;
        nsb nsbVar2;
        ?? r4;
        Object next;
        ysb ysbVar;
        y60 y60Var2;
        x60 x60Var;
        v30 v30Var;
        y60 y60Var3;
        List list;
        vrb vrbVar2;
        wrb wrbVar2;
        Object jb00Var;
        boolean zC;
        boolean zB;
        ArrayList arrayList4;
        boolean z5;
        boolean zContains;
        boolean z6;
        hb00 hb00Var;
        hb00 hb00Var2;
        boolean z7;
        Double dValueOf;
        boolean z8;
        ArrayList arrayList5 = arrayList;
        vrb vrbVar3 = vrbVar;
        wrb wrbVar3 = wrbVar;
        if (yk6Var instanceof p3c) {
            p3cVar = (p3c) yk6Var;
            int i = p3cVar.s;
            if ((i & Level.ALL_INT) != 0) {
                p3cVar.s = i - Level.ALL_INT;
            } else {
                p3cVar = new p3c(this, yk6Var);
            }
        } else {
            p3cVar = new p3c(this, yk6Var);
        }
        p3c p3cVar2 = p3cVar;
        Object objG7 = p3cVar2.q;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = p3cVar2.s;
        izb izbVar = this.L1;
        List list2 = null;
        if (i2 == 0) {
            hzg.W(objG7);
            i3v i3vVar = this.s;
            uf3 uf3Var = i3vVar.c;
            arrayList5.getClass();
            if ((arrayList5.equals(i3vVar.b) || arrayList5.isEmpty()) && uf3Var.b) {
                ((i3v) uf3Var.c).a.e(ykb.SearchSelectionToResults);
                uf3Var.b = false;
            }
            i3vVar.b = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                vrb vrbVar4 = ((yob) it.next()).n;
                q6p q6pVar = vrbVar4 != null ? new q6p(vrbVar4.a) : null;
                if (q6pVar != null) {
                    arrayList6.add(q6pVar);
                }
            }
            ArrayList arrayList7 = new ArrayList(arrayList6);
            if (vrbVar3 != null) {
                arrayList7.add(new q6p(vrbVar3.a));
            }
            tab tabVar = this.B;
            tabVar.getClass();
            e6x e6xVar = (e6x) tabVar.c;
            while (true) {
                Object value = e6xVar.getValue();
                if (e6xVar.k(value, CollectionsKt.Q0(arrayList7))) {
                    break;
                }
                arrayList5 = arrayList;
                list2 = null;
            }
            lxm lxmVarA = this.N.a();
            Object value2 = this.J1.b.b.getValue();
            etb etbVar = value2 instanceof etb ? (etb) value2 : list2;
            List listA = etbVar != null ? etbVar.a() : list2;
            if (listA == null) {
                listA = y9a.b;
            }
            List list3 = listA;
            if (list3.isEmpty()) {
                arrayList2 = y9a.b;
                lxmVar = lxmVarA;
            } else {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj2 : arrayList5) {
                    List list4 = list3;
                    ysb ysbVar2 = ((yob) obj2).d;
                    if (CollectionsKt.O((ysbVar2 == null || (y60Var = ysbVar2.c) == null) ? null : new v30(y60Var.b), list4)) {
                        arrayList8.add(obj2);
                    }
                    lxmVarA = lxmVarA;
                }
                lxmVar = lxmVarA;
                arrayList2 = new ArrayList();
                Iterator it2 = arrayList8.iterator();
                while (it2.hasNext()) {
                    l6i l6iVarJ = oie.J((yob) it2.next());
                    if (l6iVarJ != null) {
                        arrayList2.add(l6iVarJ);
                    }
                }
            }
            ?? r11 = arrayList2;
            ArrayList arrayList9 = new ArrayList();
            Iterator it3 = ((Iterable) r11).iterator();
            while (it3.hasNext()) {
                String str2 = ((l6i) it3.next()).a.c.c.a;
                if (str2 != null) {
                    arrayList9.add(str2);
                }
            }
            v30 v30Var2 = (v30) izbVar.d.b.getValue();
            if (v30Var2 != null) {
                long j = v30Var2.a;
                Iterator it4 = arrayList5.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    ysb ysbVar3 = ((yob) next).d;
                    v30Var = (ysbVar3 == null || (y60Var3 = ysbVar3.c) == null) ? null : new v30(y60Var3.b);
                } while (!(v30Var == null ? false : v30.b(v30Var.a, j)));
                yob yobVar = (yob) next;
                if (yobVar == null || (ysbVar = yobVar.d) == null || (y60Var2 = ysbVar.c) == null || (x60Var = y60Var2.c) == null) {
                    str = null;
                } else {
                    str = x60Var.a;
                }
            } else {
                str = null;
            }
            String str3 = wrbVar3 != null ? wrbVar3.d : null;
            List listM0 = CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(arrayList9, iz4.k(str))));
            p3cVar2.h = arrayList5;
            p3cVar2.i = vrbVar3;
            p3cVar2.j = wrbVar3;
            p3cVar2.k = nsbVar;
            wc5Var2 = wc5Var;
            p3cVar2.l = wc5Var2;
            lxmVar2 = lxmVar;
            p3cVar2.m = lxmVar2;
            p3cVar2.n = r11;
            z3 = z;
            p3cVar2.o = z3;
            z4 = z2;
            p3cVar2.p = z4;
            p3cVar2.s = 1;
            objG7 = g7(arrayList5, str3, listM0, rieVar, p3cVar2);
            if (objG7 == obj) {
                return obj;
            }
            arrayList3 = arrayList;
            nsbVar2 = nsbVar;
            r4 = r11;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z9 = p3cVar2.p;
            boolean z10 = p3cVar2.o;
            List list5 = (List) p3cVar2.n;
            lxm lxmVar3 = p3cVar2.m;
            wc5 wc5Var3 = p3cVar2.l;
            nsbVar2 = p3cVar2.k;
            wrb wrbVar4 = p3cVar2.j;
            vrb vrbVar5 = p3cVar2.i;
            arrayList3 = p3cVar2.h;
            hzg.W(objG7);
            z4 = z9;
            wc5Var2 = wc5Var3;
            wrbVar3 = wrbVar4;
            lxmVar2 = lxmVar3;
            vrbVar3 = vrbVar5;
            z3 = z10;
            r4 = list5;
        }
        List list6 = (List) objG7;
        v30 v30Var3 = (v30) izbVar.d.b.getValue();
        Set set = (Set) this.k2.getValue();
        kx50 kx50Var = this.I1;
        kx50Var.getClass();
        list6.getClass();
        r4.getClass();
        wc5Var2.getClass();
        set.getClass();
        List<ty4> list7 = list6;
        ArrayList arrayList10 = new ArrayList();
        ?? r5 = r4;
        for (ty4 ty4Var : list7) {
            ?? r34 = r5;
            ArrayList arrayList11 = arrayList3;
            yob yobVar2 = ty4Var.a;
            boolean z11 = ty4Var.b;
            l6i l6iVarJ2 = oie.J(yobVar2);
            Pair pair = l6iVarJ2 != null ? new Pair(l6iVarJ2, Boolean.valueOf(z11)) : null;
            if (pair != null) {
                arrayList10.add(pair);
            }
            r5 = r34;
            arrayList3 = arrayList11;
            nsbVar2 = nsbVar2;
        }
        ?? r35 = r5;
        ArrayList arrayList12 = arrayList3;
        nsb nsbVar3 = nsbVar2;
        ?? r36 = v30Var3 != null ? y9a.b : r35;
        ArrayList arrayList13 = new ArrayList(jz4.q(10, arrayList10));
        Iterator it5 = arrayList10.iterator();
        while (it5.hasNext()) {
            arrayList13.add(Long.valueOf(((l6i) ((Pair) it5.next()).b).a.c.b));
            z3 = z3;
            lxmVar2 = lxmVar2;
        }
        lxm lxmVar4 = lxmVar2;
        boolean z12 = z3;
        Set setQ0 = CollectionsKt.Q0(arrayList13);
        ArrayList arrayList14 = new ArrayList();
        for (Object obj3 : (Iterable) r36) {
            boolean z13 = z4;
            if (!setQ0.contains(Long.valueOf(((l6i) obj3).a.c.b))) {
                arrayList14.add(obj3);
            }
            z4 = z13;
        }
        boolean z14 = z4;
        ArrayList arrayList15 = new ArrayList(jz4.q(10, arrayList14));
        Iterator it6 = arrayList14.iterator();
        while (it6.hasNext()) {
            arrayList15.add(new Pair((l6i) it6.next(), Boolean.FALSE));
        }
        ArrayList arrayListS0 = CollectionsKt.s0(arrayList10, arrayList15);
        Object obj4 = null;
        tfj.i(((ofy) kx50Var.c).a(), "ExploreTrailMarkerModelsFactory", d6e.h(arrayListS0.size(), "Updating trail markers - ", " trails"), null, 12);
        Set setEntrySet = scj.z(arrayListS0, new rjb((byte) 10)).entrySet();
        ArrayList arrayList16 = new ArrayList();
        Iterator it7 = setEntrySet.iterator();
        while (it7.hasNext()) {
            Map.Entry entry = (Map.Entry) it7.next();
            vie vieVar = (vie) entry.getKey();
            List list8 = (List) entry.getValue();
            if (list8.isEmpty()) {
                v30Var3 = v30Var3;
                it7 = it7;
                vrbVar2 = vrbVar3;
                wrbVar2 = wrbVar3;
                list = list7;
                wc5Var2 = wc5Var2;
            } else {
                if (list8.size() >= 2) {
                    ?? r9 = wc5Var2 instanceof uc5 ? (uc5) wc5Var2 : obj4;
                    List list9 = list8;
                    ArrayList arrayList17 = new ArrayList(jz4.q(10, list9));
                    for (Iterator it8 = list9.iterator(); it8.hasNext(); it8 = it8) {
                        arrayList17.add(new v30(((l6i) ((Pair) it8.next()).b).a.c.b));
                    }
                    ArrayList arrayList18 = new ArrayList(jz4.q(10, arrayList17));
                    for (Iterator it9 = arrayList17.iterator(); it9.hasNext(); it9 = it9) {
                        arrayList18.add(Long.valueOf(((v30) it9.next()).a));
                    }
                    byte[] bytes = CollectionsKt.b0(CollectionsKt.A0(arrayList18), ",", null, null, null, 62).getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    long leastSignificantBits = UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits();
                    if (v30Var3 != null) {
                        list = list7;
                        arrayList4 = arrayList17;
                        zContains = arrayList17.contains(v30Var3);
                    } else {
                        Iterable iterable = (Iterable) r35;
                        ArrayList arrayList19 = new ArrayList(jz4.q(10, iterable));
                        Iterator it10 = iterable.iterator();
                        while (it10.hasNext()) {
                            arrayList19.add(((l6i) it10.next()).a);
                        }
                        ArrayList arrayList20 = new ArrayList(jz4.q(10, list9));
                        Iterator it11 = list9.iterator();
                        while (it11.hasNext()) {
                            arrayList20.add(((l6i) ((Pair) it11.next()).b).a);
                        }
                        if (arrayList19.size() != arrayList20.size()) {
                            list = list7;
                            arrayList4 = arrayList17;
                        } else {
                            ArrayList arrayListU0 = CollectionsKt.U0(arrayList19, arrayList20);
                            if (!arrayListU0.isEmpty()) {
                                Iterator it12 = arrayListU0.iterator();
                                while (true) {
                                    if (it12.hasNext()) {
                                        Pair pair2 = (Pair) it12.next();
                                        list = list7;
                                        arrayList4 = arrayList17;
                                        if (((ysb) pair2.b).c.b == ((ysb) pair2.c).c.b) {
                                            list7 = list;
                                            arrayList17 = arrayList4;
                                        }
                                    }
                                }
                            }
                            list = list7;
                            arrayList4 = arrayList17;
                            z5 = true;
                            zContains = z5;
                        }
                        z5 = false;
                        zContains = z5;
                    }
                    ArrayList arrayList21 = new ArrayList(jz4.q(10, list9));
                    Iterator it13 = list9.iterator();
                    while (it13.hasNext()) {
                        arrayList21.add((l6i) ((Pair) it13.next()).b);
                    }
                    if (arrayList21.isEmpty()) {
                        z6 = true;
                        hb00Var = hb00.Closed;
                        hb00Var2 = hb00Var;
                    } else {
                        Iterator it14 = arrayList21.iterator();
                        while (true) {
                            if (!it14.hasNext()) {
                                z6 = true;
                                hb00Var = hb00.Closed;
                                hb00Var2 = hb00Var;
                            } else if (!((l6i) it14.next()).b) {
                                if (!arrayList21.isEmpty()) {
                                    Iterator it15 = arrayList21.iterator();
                                    while (true) {
                                        if (it15.hasNext()) {
                                            l6i l6iVar = (l6i) it15.next();
                                            l6iVar.getClass();
                                            ysb ysbVar4 = l6iVar.a;
                                            if (r9 != 0) {
                                                y60 y60Var4 = ysbVar4.c;
                                                y60Var4.getClass();
                                                if (xc5.c(r9).c(y60Var4)) {
                                                    hb00Var2 = hb00.Saved;
                                                    z6 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (arrayList21.isEmpty()) {
                                    z6 = true;
                                    hb00Var = hb00.Completed;
                                } else {
                                    Iterator it16 = arrayList21.iterator();
                                    while (true) {
                                        if (it16.hasNext()) {
                                            ysb ysbVar5 = ((l6i) it16.next()).a;
                                            if (r9 != 0) {
                                                z6 = true;
                                                if (r9.a(ysbVar5.c.b)) {
                                                }
                                            } else {
                                                z6 = true;
                                            }
                                            hb00Var = hb00.Default;
                                        } else {
                                            z6 = true;
                                            hb00Var = hb00.Completed;
                                        }
                                    }
                                }
                                hb00Var2 = hb00Var;
                            }
                        }
                    }
                    boolean z15 = list9 instanceof Collection;
                    if (!z15 || !list9.isEmpty()) {
                        Iterator it17 = list9.iterator();
                        while (true) {
                            if (!it17.hasNext()) {
                                z7 = false;
                                break;
                            }
                            if (set.contains(new v30(((l6i) ((Pair) it17.next()).b).a.c.b))) {
                                z7 = z6;
                                break;
                            }
                        }
                    } else {
                        z7 = false;
                        break;
                    }
                    Iterator it18 = list9.iterator();
                    if (it18.hasNext()) {
                        double dMax = ((l6i) ((Pair) it18.next()).b).a.g;
                        while (it18.hasNext()) {
                            dMax = Math.max(dMax, ((l6i) ((Pair) it18.next()).b).a.g);
                        }
                        dValueOf = Double.valueOf(dMax);
                    } else {
                        dValueOf = null;
                    }
                    double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                    if (!z15 || !list9.isEmpty()) {
                        Iterator it19 = list9.iterator();
                        while (true) {
                            if (!it19.hasNext()) {
                                z8 = z6;
                                break;
                            }
                            if (!((Boolean) ((Pair) it19.next()).c).booleanValue()) {
                                z8 = false;
                                break;
                            }
                        }
                    } else {
                        z8 = z6;
                        break;
                    }
                    jb00Var = new ib00(leastSignificantBits, vieVar, arrayList4, zContains, hb00Var2, z7, dDoubleValue, z8);
                    vrbVar2 = vrbVar3;
                    wrbVar2 = wrbVar3;
                } else {
                    it7 = it7;
                    list = list7;
                    Pair pair3 = (Pair) CollectionsKt.firstOrNull(list8);
                    if (pair3 != null) {
                        l6i l6iVar2 = (l6i) pair3.b;
                        boolean zBooleanValue = ((Boolean) pair3.c).booleanValue();
                        uc5 uc5Var = wc5Var2 instanceof uc5 ? (uc5) wc5Var2 : null;
                        Boolean boolValueOf = uc5Var != null ? Boolean.valueOf(uc5Var.a(l6iVar2.a.c.b)) : null;
                        if (uc5Var != null) {
                            y60 y60Var5 = l6iVar2.a.c;
                            y60Var5.getClass();
                            zC = xc5.c(uc5Var).c(y60Var5);
                        } else {
                            zC = false;
                        }
                        ysb ysbVar6 = l6iVar2.a;
                        i70 i70Var = ysbVar6.e;
                        y60 y60Var6 = ysbVar6.c;
                        vie vieVar2 = i70Var.b;
                        long j2 = y60Var6.b;
                        long j3 = y60Var6.b;
                        if (v30Var3 == null) {
                            vrbVar2 = vrbVar3;
                            wrbVar2 = wrbVar3;
                            Iterable iterable2 = (Iterable) r35;
                            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                zB = false;
                                break;
                            }
                            Iterator it20 = iterable2.iterator();
                            while (true) {
                                if (!it20.hasNext()) {
                                    zB = false;
                                    break;
                                }
                                Iterator it21 = it20;
                                if (v30.b(((l6i) it20.next()).a.c.b, j3)) {
                                    zB = true;
                                    break;
                                }
                                it20 = it21;
                            }
                        } else {
                            vrbVar2 = vrbVar3;
                            wrbVar2 = wrbVar3;
                            zB = v30.b(v30Var3.a, j2);
                        }
                        jb00Var = new jb00(vieVar2, j2, zB, l6iVar2.b, new gh00(Intrinsics.f(boolValueOf, Boolean.TRUE), zC), l6iVar2.c, set.contains(new v30(j3)), ysbVar6.g, zBooleanValue);
                    } else {
                        vrbVar2 = vrbVar3;
                        wrbVar2 = wrbVar3;
                        jb00Var = null;
                    }
                }
                obj4 = jb00Var;
            }
            if (obj4 != null) {
                arrayList16.add(obj4);
            }
            it7 = it7;
            wc5Var2 = wc5Var2;
            list7 = list;
            vrbVar3 = vrbVar2;
            wrbVar3 = wrbVar2;
            v30Var3 = v30Var3;
            obj4 = null;
        }
        vrb vrbVar6 = vrbVar3;
        wrb wrbVar5 = wrbVar3;
        List list10 = list7;
        ArrayList<vrb> arrayList22 = new ArrayList();
        Iterator it22 = list10.iterator();
        while (it22.hasNext()) {
            vrb vrbVar7 = ((ty4) it22.next()).a.n;
            if (vrbVar7 != null) {
                arrayList22.add(vrbVar7);
            }
        }
        ArrayList arrayList23 = new ArrayList(jz4.q(10, arrayList22));
        for (vrb vrbVar8 : arrayList22) {
            vrb vrbVar9 = vrbVar6;
            boolean z16 = vrbVar6 != null && vrbVar9.a == vrbVar8.a;
            vrbVar8.getClass();
            arrayList23.add(new bfp(vrbVar8.a, vrbVar8.b, vrbVar8.d, vrbVar8.i, vrbVar8.e, vrbVar8.g, z16));
            vrbVar6 = vrbVar9;
        }
        ArrayList<wrb> arrayList24 = new ArrayList();
        Iterator it23 = list10.iterator();
        while (it23.hasNext()) {
            wrb wrbVar6 = ((ty4) it23.next()).a.o;
            if (wrbVar6 != null) {
                arrayList24.add(wrbVar6);
            }
        }
        ArrayList arrayList25 = new ArrayList(jz4.q(10, arrayList24));
        for (wrb wrbVar7 : arrayList24) {
            wrb wrbVar8 = wrbVar5;
            arrayList25.add(eo1.M(wrbVar7, wrbVar5 != null && wrbVar8.a == wrbVar7.a));
            wrbVar5 = wrbVar8;
        }
        k3(new fgb(arrayList16, arrayList23, arrayList25));
        k3(new jpb(list6));
        this.d.I4(new jn((q3c) this, arrayList12, z12, z14, nsbVar3, lxmVar4));
        return Unit.a;
    }

    @Override // defpackage.bib
    public final void k3(aib aibVar) {
        Iterator it = this.T2.iterator();
        while (it.hasNext()) {
            ((bib) it.next()).k3(aibVar);
        }
    }

    public final void k7(HomepageState homepageState) {
        if (homepageState == null || homepageState.equals(HomepageState.Default.c)) {
            i7(HomepageState.HybridSplitResults.c);
        } else if (homepageState instanceof HomepageState.InputMode) {
            k7(((HomepageState.InputMode) homepageState).c);
        } else {
            i7(homepageState);
        }
    }

    @Override // defpackage.lv20
    public final d50 l5() {
        return this.g.l5();
    }

    @Override // defpackage.nr20
    public final void m(long j, or20 or20Var) {
        or20Var.getClass();
        k3(v3c.a);
    }

    @Override // defpackage.lv20
    public final h50 m0(long j) {
        return this.g.m0(j);
    }

    @Override // defpackage.nr20
    public final void m2(String str) {
        this.g.B0(str);
    }

    @Override // defpackage.zq1
    public final void n() {
        this.j.n();
    }

    @Override // defpackage.lv20
    public final h50 n1(long j) {
        return this.g.n1(j);
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        y1x y1xVar = this.c2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        Continuation continuation = null;
        this.c2 = ln1.f0(a930.G(this), this.z, null, new o0c(this, continuation, HttpConstants.CR), 2);
        ln1.f0(a930.G(this), null, null, new o0c(this, continuation, (byte) 12), 3);
    }

    @Override // defpackage.lv20
    public final void p6(boolean z) {
        this.g.p6(z);
    }

    @Override // defpackage.nr20
    public final void q0(long j, or20 or20Var) {
        or20Var.getClass();
        this.g.y1(j, or20Var);
        D6();
        ln1.f0(a930.G(this), null, null, new o0c(this, null, (byte) 19), 3);
    }

    @Override // defpackage.qt20
    public final void s1(long j) {
        e6x e6xVar;
        Object value;
        this.T1 = my0.OverflowMenu;
        do {
            e6xVar = this.S1;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.TRUE));
    }

    @Override // defpackage.zq1
    public final void t1(int i, int i2) {
        this.j.t1(i, i2);
    }

    @Override // defpackage.zq1
    public final void t2() {
        this.j.t2();
    }

    @Override // defpackage.nr20
    public final void t5(long j, String str) {
        this.g.z6(j, str);
    }

    @Override // defpackage.lv20
    public final h50 u5(long j, vie vieVar) {
        return this.g.u5(j, vieVar);
    }

    @Override // defpackage.zq1
    public final void w1() {
        this.j.w1();
    }

    @Override // defpackage.aoh
    public final void x1() {
        this.i.x1();
    }

    @Override // defpackage.st20
    public final c6x x6() {
        return this.f.x6();
    }

    @Override // defpackage.lv20
    public final void y1(long j, or20 or20Var) {
        or20Var.getClass();
        this.g.y1(j, or20Var);
    }

    @Override // defpackage.lv20
    public final void z6(long j, String str) {
        this.g.z6(j, str);
    }

    @Override // defpackage.qt20
    public final void G() {
    }

    @Override // defpackage.qt20
    public final void h2(eso esoVar) {
    }

    @Override // defpackage.qt20
    public final void q6(long j) {
    }
}
