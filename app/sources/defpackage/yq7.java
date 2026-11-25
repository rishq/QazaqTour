package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.byot.ui.navigation.GetFlyoverIntentProvider$CustomRouteFlyoverArgs;
import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yq7 extends bl20 implements lf7, mf7, lv20, st20, hxa, dio, aoh, zq1, jo5, pbu {
    public final xs4 A;
    public final e6x A1;
    public final n640 B;
    public final g1s B1;
    public final n640 C;
    public final g1s C1;
    public final wgw D;
    public final g1s D1;
    public final owm E;
    public final e6x E1;
    public final u1b F;
    public final e6x F1;
    public final dl G;
    public final e6x G1;
    public final dh7 H;
    public final g1s H1;
    public final n640 I;
    public final g1s I1;
    public final sx5 J;
    public final g1s J1;
    public final vs5 K;
    public final e6x K1;
    public final skd L;
    public final g1s L1;
    public final lh7 M;
    public final e6x M1;
    public final at7 N;
    public final g1s N1;
    public final g2k O;
    public final e6x O1;
    public final dbu P;
    public final g1s P1;
    public final u8h Q;
    public final g1s Q1;
    public final dl R;
    public final g1s R1;
    public final hys S;
    public final g1s S1;
    public final aa9 T;
    public final g1s T1;
    public final ljo U;
    public final g1s U1;
    public final e6x V;
    public final g1s V1;
    public final g1s W;
    public final g1s W1;
    public final e6x X;
    public final e6x X1;
    public final g1s Y;
    public final e6x Y1;
    public final g1s Z;
    public final w8b Z1;
    public final g1s a2;
    public final t23 b2;
    public final /* synthetic */ cf7 c;
    public final ycd c2;
    public final /* synthetic */ xe7 d;
    public final e6x d2;
    public final /* synthetic */ tb60 e;
    public final g1s e2;
    public final /* synthetic */ jv20 f;
    public final e6x f2;
    public final /* synthetic */ rt20 g;
    public final g1s g2;
    public final /* synthetic */ dl20 h;
    public y1x h2;
    public final /* synthetic */ lp3 i;
    public final g1s i1;
    public y1x i2;
    public final /* synthetic */ fg7 j;
    public y1x j2;
    public final /* synthetic */ znh k;
    public y1x k2;
    public final /* synthetic */ yq1 l;
    public y1x l2;
    public final /* synthetic */ mo5 m;
    public tfg m2;
    public final /* synthetic */ o38 n;
    public y1x n2;
    public final /* synthetic */ pbu o;
    public bg7 o2;
    public final /* synthetic */ mxt p;
    public int p2;
    public final spu q;
    public String q2;
    public final ofy r;
    public nh60 r2;
    public final wu7 s;
    public boolean s2;
    public final i77 t;
    public final mg0 t2;
    public final sa10 u;
    public final yb7 u2;
    public final yif v;
    public final v2y v2;
    public final g830 w;
    public final s9 x;
    public final io6 y;
    public final e6x y1;
    public final io6 z;
    public final e6x z1;

    public yq7(spu spuVar, ofy ofyVar, wu7 wu7Var, i77 i77Var, sa10 sa10Var, s0o s0oVar, yif yifVar, g830 g830Var, s9 s9Var, io6 io6Var, io6 io6Var2, xs4 xs4Var, n640 n640Var, n640 n640Var2, wgw wgwVar, owm owmVar, u1b u1bVar, dl dlVar, dh7 dh7Var, n640 n640Var3, sx5 sx5Var, vs5 vs5Var, skd skdVar, cf7 cf7Var, lh7 lh7Var, at7 at7Var, xe7 xe7Var, tb60 tb60Var, jv20 jv20Var, rt20 rt20Var, znh znhVar, yq1 yq1Var, lp3 lp3Var, fg7 fg7Var, g2k g2kVar, mo5 mo5Var, xim ximVar, o38 o38Var, pbu pbuVar, dbu dbuVar, mxt mxtVar, kx50 kx50Var, u8h u8hVar, dl dlVar2, hys hysVar, aa9 aa9Var, ljo ljoVar) {
        ofyVar.getClass();
        wu7Var.getClass();
        sa10Var.getClass();
        s0oVar.getClass();
        yifVar.getClass();
        g830Var.getClass();
        s9Var.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        u1bVar.getClass();
        at7Var.getClass();
        pbuVar.getClass();
        u8hVar.getClass();
        this.c = cf7Var;
        this.d = xe7Var;
        this.e = tb60Var;
        this.f = jv20Var;
        this.g = rt20Var;
        this.h = new dl20(null, 3);
        this.i = lp3Var;
        this.j = fg7Var;
        this.k = znhVar;
        this.l = yq1Var;
        this.m = mo5Var;
        this.n = o38Var;
        this.o = pbuVar;
        this.p = mxtVar;
        this.q = spuVar;
        this.r = ofyVar;
        this.s = wu7Var;
        this.t = i77Var;
        this.u = sa10Var;
        this.v = yifVar;
        this.w = g830Var;
        this.x = s9Var;
        this.y = io6Var;
        this.z = io6Var2;
        this.A = xs4Var;
        this.B = n640Var;
        this.C = n640Var2;
        this.D = wgwVar;
        this.E = owmVar;
        this.F = u1bVar;
        this.G = dlVar;
        this.H = dh7Var;
        this.I = n640Var3;
        this.J = sx5Var;
        this.K = vs5Var;
        this.L = skdVar;
        this.M = lh7Var;
        this.N = at7Var;
        this.O = g2kVar;
        this.P = dbuVar;
        this.Q = u8hVar;
        this.R = dlVar2;
        this.S = hysVar;
        this.T = aa9Var;
        this.U = ljoVar;
        e6x e6xVarO = al6.O(br7.f);
        this.V = e6xVarO;
        g1s g1sVarS = oo3.s(e6xVarO);
        this.W = g1sVarS;
        Boolean bool = Boolean.TRUE;
        e6x e6xVarO2 = al6.O(bool);
        this.X = e6xVarO2;
        this.Y = oo3.s(e6xVarO2);
        g1s g1sVar = sa10Var.d;
        this.Z = g1sVar;
        this.i1 = sa10Var.f;
        e6x e6xVarO3 = al6.O(nur.a);
        this.y1 = e6xVarO3;
        this.z1 = al6.O(new z1o(0L));
        e6x e6xVarO4 = al6.O(sxt.a);
        this.A1 = e6xVarO4;
        this.B1 = oo3.s(e6xVarO4);
        this.C1 = (g1s) n640Var.f;
        this.D1 = (g1s) n640Var2.d;
        e6x e6xVarO5 = al6.O(qu7.c);
        this.E1 = e6xVarO5;
        Boolean bool2 = Boolean.FALSE;
        e6x e6xVarO6 = al6.O(bool2);
        this.F1 = e6xVarO6;
        e6x e6xVarO7 = al6.O(bool);
        this.G1 = e6xVarO7;
        e6x e6xVar = at7Var.o;
        ycd ycdVarV = j740.v(new ku5(e6xVar, (byte) 9));
        mr4 mr4VarG = a930.G(this);
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(ycdVarV, mr4VarG, c56Var, bool2);
        this.H1 = g1sVarU;
        g1s g1sVar2 = (g1s) tb60Var.d;
        g1s g1sVar3 = (g1s) xe7Var.k;
        byte b = 5;
        this.I1 = oo3.U(new vz2(new ycd[]{g1sVar2, j740.v(new wn7(g1sVar3, (byte) 11)), new ku5(e6xVarO, (byte) 10), e6xVarO3, e6xVarO5, e6xVarO6, e6xVarO7}, (byte) 3), a930.G(this), c56Var, nk7.i);
        this.J1 = (g1s) xs4Var.e;
        this.K1 = (e6x) dlVar.f;
        this.L1 = dh7Var.c;
        puq puqVar = puq.e;
        e6x e6xVarO8 = al6.O(puqVar);
        this.M1 = e6xVarO8;
        g1s g1sVarS2 = oo3.s(e6xVarO8);
        this.N1 = g1sVarS2;
        e6x e6xVarO9 = al6.O(puqVar);
        this.O1 = e6xVarO9;
        this.P1 = oo3.s(e6xVarO9);
        this.Q1 = oo3.U(fg7Var.d, a930.G(this), c56Var, puqVar);
        this.R1 = oo3.U(new nfd(znhVar.e, (g1s) lp3Var.e, new fd(3, (Continuation) null, (byte) 7)), a930.G(this), c56Var, uor.c);
        this.S1 = oo3.U((ycd) o38Var.p, a930.G(this), c56Var, bool2);
        this.T1 = oo3.U(ut3.f0(pbuVar.h5(), pbuVar.g0(), pbuVar.l3(), pbuVar.x4(), new dq7(this, null, (byte) 0)), a930.G(this), c56Var, yau.a);
        this.U1 = oo3.U((ycd) mxtVar.d, a930.G(this), c56Var, bool2);
        this.V1 = oo3.U(ximVar.a(ggc.WaypointCommunity), a930.G(this), c56Var, bool2);
        this.W1 = oo3.U(new ku5(e6xVar, (byte) 11), a930.G(this), c56Var, zel.d);
        e6x e6xVarO10 = al6.O(bool2);
        this.X1 = e6xVarO10;
        e6x e6xVarO11 = al6.O(null);
        this.Y1 = e6xVarO11;
        this.Z1 = new w8b(new nfd(e6xVarO10, e6xVarO11, new v61(3, (Continuation) null, (byte) 1)), (byte) 3);
        this.a2 = (g1s) n640Var3.e;
        byte b2 = 12;
        ycd ycdVarV2 = j740.v(new ku5(e6xVarO, b2));
        ycd ycdVarV3 = j740.v(new ku5(e6xVar, HttpConstants.CR));
        g1s g1sVar4 = jv20Var.e;
        byte b3 = 3;
        Continuation continuation = null;
        this.b2 = ut3.g0(ycdVarV2, ycdVarV3, j740.v(new wn7(g1sVar4, b2)), new ja0(4, continuation, b3));
        this.c2 = j740.v(new nfd(at7Var.j, j740.v(new ku5(e6xVar, (byte) 14)), new fd((int) b3, continuation, (byte) 6)));
        e6x e6xVarO12 = al6.O(bool2);
        this.d2 = e6xVarO12;
        this.e2 = oo3.s(e6xVarO12);
        e6x e6xVarO13 = al6.O(bool2);
        this.f2 = e6xVarO13;
        this.g2 = oo3.U(new wn7(g1sVar4, HttpConstants.CR), a930.G(this), c56Var, nv20.g);
        this.m2 = isg.H(new cuq[0]);
        this.p2 = -1;
        this.r2 = xh7.g;
        zt9 zt9Var = spuVar.b;
        mg0 mg0Var = (mg0) zt9Var.h("custom_route_entry_point");
        mg0Var = mg0Var == null ? mg0.Unknown : mg0Var;
        this.t2 = mg0Var;
        String str = (String) zt9Var.h("custom_route_init_with_action_key");
        yb7 yb7Var = (str == null || (yb7Var = (yb7) u8hVar.b(jq6.i0(u8hVar.b, tos.a(yb7.class)), str)) == null) ? ob7.INSTANCE : yb7Var;
        this.u2 = yb7Var;
        this.v2 = myh.b(new p37(this, (byte) 3));
        i77Var.c(new o57(mg0Var, Boolean.valueOf(!(yb7Var instanceof ob7))));
        uq50.O(new ced((ycd) xs4Var.c, new tl7(this, null, (byte) 3), (byte) 2), a930.G(this));
        uq50.O(new a9(new ycd[]{sa10Var.j, g1sVar, new ku5(e6xVarO5, (byte) 6), j740.v(new ku5(e6xVarO, (byte) 7)), j740.v(new wn7(g1sVar3, (byte) 3)), g1sVarU, e6xVarO13}, this, (byte) 23), a930.G(this));
        uq50.O(new ced(kx50Var.l(), new ln7(this, null, (byte) 1), (byte) 2), a930.G(this));
        byte b4 = 0;
        Continuation continuation2 = null;
        uq50.O(new ced(new on7(j740.w((g1s) cf7Var.j, new ys6(this), j740.g), (byte) 0), new pn7(this, continuation2, b4), (byte) 2), a930.G(this));
        uq50.O(ut3.g0(((zif) yifVar).a(tee.b), s0oVar.b(0L), g1sVarS, new yn7(this, continuation2, b4)), a930.G(this));
        uq50.O(new nfd(g1sVarS2, (e6x) xs4Var.g, new d90(this, continuation2, b)), a930.G(this));
        byte b5 = 1;
        byte b6 = 2;
        uq50.O(new ced((hh4) cf7Var.h, new hn7(this, continuation2, b5), b6), a930.G(this));
        uq50.O(new ced(j740.v(new wn7(g1sVar3, b5)), new tl7(this, continuation2, b6), b6), a930.G(this));
        uq50.O(new ced(j740.v(new wn7(g1sVar3, b6)), new hn7(this, continuation2, b6), b6), a930.G(this));
        uq50.O(new ced(lh7Var.f, new kn7(this, null), b6), a930.G(this));
        byte b7 = 8;
        uq50.O(new ku5(e6xVarO5, b7), a930.G(this));
        Continuation continuation3 = null;
        byte b8 = 2;
        uq50.O(new ced(at7Var.h, new ln7(this, continuation3, (byte) 0), b8), a930.G(this));
        uq50.O(new ced(j740.v(new wn7(g1sVar3, (byte) 4)), new hn7(this, continuation3, (byte) 3), b8), a930.G(this));
        byte b9 = 0;
        uq50.O(ut3.g0(j740.v(new wn7(g1sVar3, b9)), g1sVarU, e6xVarO13, new xn7(this, continuation3, b9)), a930.G(this));
        for (qlo qloVar : nuv.f(nuv.f(g2k.c, g2k.d), g2k.e)) {
            g2k g2kVar2 = this.O;
            Boolean bool3 = fm7.a[qloVar.ordinal()] == 1 ? Boolean.TRUE : null;
            g2kVar2.getClass();
            byte b10 = 3;
            Continuation continuation4 = null;
            uq50.O(new ced(j740.v(new w8b(new nfd(new e2k(g2kVar2.a.getData(), g2kVar2, qloVar, bool3, (byte) 0), this.X1, new x00(b10, continuation4, (byte) 4)), (byte) 3)), new ym7(this, qloVar, continuation4, b10), (byte) 2), a930.G(this));
        }
        Continuation continuation5 = null;
        if (this.u2 instanceof gb7) {
            mr4 mr4VarG2 = a930.G(this);
            fg7 fg7Var2 = this.j;
            g2k g2kVar3 = fg7Var2.a;
            qlo qloVar2 = qlo.LastSavedRouteOverlay;
            Set set = g2k.c;
            qloVar2.getClass();
            uq50.O(new ced(j740.v(new e2k(g2kVar3.a.getData(), g2kVar3, qloVar2, null, (byte) 0)), new jn5((Object) fg7Var2, (Continuation) null, (byte) 6), (byte) 2), mr4VarG2);
            g2k g2kVar4 = this.O;
            qlo qloVar3 = qlo.LastSavedRouteOverlay;
            g2kVar4.getClass();
            qloVar3.getClass();
            uq50.O(new ced(j740.v(new w8b(new nfd(new e2k(g2kVar4.a.getData(), g2kVar4, qloVar3, null, (byte) 0), this.X1, new x00(3, continuation5, (byte) 5)), (byte) 3)), new tl7(this, continuation5, (byte) 4), (byte) 2), a930.G(this));
        }
        ln1.f0(a930.G(this), null, null, new tl7(this, continuation5, HttpConstants.CR), 3);
        byte b11 = 28;
        uq50.O(new ced(j740.v(new nfd(new k0(this.l.d, (byte) 27), new k0((g1s) this.d.k, b11), gn7.b)), new hn7(this, continuation5, (byte) 0), (byte) 2), a930.G(this));
        Class<yq7> cls = yq7.class;
        uq50.O(new ced(j740.v(new qz((g1s) this.i.e, (byte) 18)), new y61(2, this, cls, "setYourWaypointsOverlay", "setYourWaypointsOverlay(Z)V", 4, (byte) 4), (byte) 2), a930.G(this));
        byte b12 = 19;
        byte b13 = 5;
        uq50.O(p45.G(new ced(new wn7(j740.v(new qz((g1s) this.i.e, b12)), b13), new tl7(this, continuation5, b13), (byte) 2), this.y), a930.G(this));
        e6x e6xVar2 = this.f2;
        g1s g1sVar5 = this.N.j;
        e6x e6xVar3 = this.V;
        uq50.O(new ced(j740.v(new w8b(ut3.e0(e6xVar2, g1sVar5, new wn7(e6xVar3, (byte) 6), new wn7(this.f.e, (byte) 7), new wn7(e6xVar3, b7), new dp7(null)), (byte) 3)), new pn7(this, continuation5, (byte) 1), (byte) 2), a930.G(this));
        byte b14 = 3;
        uq50.O(new nfd(this.V, j740.v(new nfd(new k0((g1s) this.n.n, (byte) 29), new ku5(this.N.o, (byte) 5), new x00(b14, continuation5, b14))), new a21(this, continuation5, b14)), a930.G(this));
        lp3Var.n(a930.G(this));
        byte b15 = 2;
        uq50.O(new ced((m4w) this.C.f, new y61(2, this, cls, "handleDialogEvent", "handleDialogEvent(Lcom/qazaqtour/byot/ui/delegate/CustomRoutesDialogDelegate$CustomRoutesDialogEvent;)V", 4, (byte) 3), b15), a930.G(this));
        dl dlVar3 = this.G;
        mr4 mr4VarG3 = a930.G(this);
        dlVar3.getClass();
        uq50.O(new ced((e6x) dlVar3.k, new l26(dlVar3, continuation5, b11), b15), mr4VarG3);
        dh7 dh7Var2 = this.H;
        mr4 mr4VarG4 = a930.G(this);
        ycd ycdVar = (ycd) xe7Var.n;
        dh7Var2.getClass();
        byte b16 = 2;
        uq50.O(new ced(j740.v(new k0(ycdVar, (byte) 26)), new qx5(dh7Var2, continuation5, b12), b16), mr4VarG4);
        w8b w8bVar = new w8b(dh7Var2.d, (byte) 3);
        l07 l07Var = new l07(b16);
        ebu ebuVar = j740.f;
        p310.e(2, l07Var);
        uq50.O(new nfd(o41.u(j740.w(w8bVar, ebuVar, l07Var), dh7.f), dh7Var2.e, new v8((Object) dh7Var2, continuation5, (byte) 15)), mr4VarG4);
        dl dlVar4 = this.R;
        mr4 mr4VarG5 = a930.G(this);
        g1s g1sVar6 = (g1s) xe7Var.l;
        dlVar4.getClass();
        at7 at7Var2 = (at7) dlVar4.c;
        byte b17 = 2;
        uq50.O(new ced(ut3.g0(at7Var2.o, g1sVar6, (e6x) dlVar4.g, new hx1(dlVar4, continuation5, (byte) 7)), new hcv(dlVar4, continuation5, (byte) 0), b17), mr4VarG5);
        byte b18 = 20;
        uq50.O(new ced(new nfd(at7Var2.o, g1sVar6, new d90(dlVar4, continuation5, b18)), new hcv(dlVar4, continuation5, (byte) 1), b17), mr4VarG5);
        this.g.O5(a930.G(this));
        n640 n640Var4 = this.I;
        mr4 mr4VarG6 = a930.G(this);
        t23 t23Var = this.b2;
        ycd ycdVar2 = this.c2;
        n640Var4.getClass();
        t23Var.getClass();
        ycdVar2.getClass();
        byte b19 = 0;
        uq50.O(new ced(j740.v(ut3.g0(new w8b((e6x) n640Var4.f, (byte) 3), j740.v(t23Var), j740.v(ycdVar2), new ph7(n640Var4, continuation5, b19))), new qx5(n640Var4, continuation5, b18), (byte) 2), mr4VarG6);
        ln1.f0(a930.G(this), null, null, new tl7(this, continuation5, b19), 3);
        ln1.f0(a930.G(this), this.y, null, new ia((Object) this, continuation5, (byte) 14), 2);
    }

    public static void G6(yq7 yq7Var, vie vieVar, sg0 sg0Var, eg0 eg0Var, int i) {
        Continuation continuation = null;
        sg0 sg0Var2 = (i & 2) != 0 ? null : sg0Var;
        if ((i & 4) != 0) {
            eg0Var = eg0.AddHandle;
        }
        eg0 eg0Var2 = eg0Var;
        if (((Boolean) yq7Var.H1.b.getValue()).booleanValue()) {
            l7(yq7Var, yq7Var.Y6(), eg0Var2, sg0Var2, false, 8);
            j7(yq7Var, yq7Var.y, null, new mm7(yq7Var, vieVar, continuation, (byte) 0), 2);
        }
    }

    public static y1x j7(yq7 yq7Var, CoroutineContext coroutineContext, jg7 jg7Var, Function2 function2, int i) {
        if ((i & 1) != 0) {
            coroutineContext = h.b;
        }
        y1x y1xVarF0 = ln1.f0(a930.G(yq7Var), coroutineContext, null, new tv4(yq7Var.h2, yq7Var, function2, (i & 2) != 0 ? null : jg7Var, (Continuation) null), 2);
        yq7Var.h2 = y1xVarF0;
        return y1xVarF0;
    }

    public static void l7(yq7 yq7Var, qg0 qg0Var, eg0 eg0Var, sg0 sg0Var, boolean z, int i) {
        if ((i & 4) != 0) {
            sg0Var = null;
        }
        sg0 sg0Var2 = sg0Var;
        if ((i & 8) != 0) {
            z = false;
        }
        yq7Var.getClass();
        yq7Var.t.c(new yt7(eg0Var, qg0Var, sg0Var2, Boolean.valueOf(z), 36));
    }

    @Override // defpackage.lf7
    public final void A() {
        k7(new op7(this, null, (byte) 0));
    }

    @Override // defpackage.nr20
    public final void A3(boolean z) {
        p6(z);
    }

    @Override // defpackage.lf7
    public final void A4() {
        this.r2 = wh7.g;
        z7();
    }

    @Override // defpackage.lv20
    public final void A5(h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.f.A5(h50Var, gy0Var, my0Var);
    }

    public final void A7() {
        xe7 xe7Var = this.d;
        xe7Var.s(new jj7(StringsKt.T(((se7) xe7Var.g).a) || ((se7) xe7Var.g).a.equals((String) xe7Var.m)));
    }

    @Override // defpackage.lv20
    public final void B0(String str) {
        this.f.B0(str);
    }

    @Override // defpackage.lf7
    public final void B2() {
        D7();
        M6(l5u.a);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object B6(vie vieVar, yk6 yk6Var) throws Exception {
        gm7 gm7Var;
        jg7 jg7Var;
        ofy ofyVar;
        Object value;
        laz lazVar;
        e6x e6xVar = this.V;
        if (yk6Var instanceof gm7) {
            gm7Var = (gm7) yk6Var;
            int i = gm7Var.m;
            if ((i & Level.ALL_INT) != 0) {
                gm7Var.m = i - Level.ALL_INT;
            } else {
                gm7Var = new gm7(this, yk6Var);
            }
        } else {
            gm7Var = new gm7(this, yk6Var);
        }
        gm7 gm7Var2 = gm7Var;
        Object obj = gm7Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gm7Var2.m;
        if (i2 == 0) {
            hzg.W(obj);
            jg7 jg7Var2 = jg7.SmartTapAddFirstRouteHandle;
            ofy ofyVar2 = this.r;
            ofyVar2.f(jg7Var2);
            try {
                laz lazVar2 = new laz(ofyVar2, jg7Var2);
                br7 br7Var = (br7) e6xVar.getValue();
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, br7.a((br7) value, isg.G(new a1u(vieVar)), 0, null, false, false, 28)));
                at7 at7Var = this.N;
                pau pauVarI = this.d.i();
                dnw dnwVar = dnw.AddFirstHandle;
                eaz eazVar = lazVar2.b;
                jg7 jg7Var3 = eazVar instanceof jg7 ? (jg7) eazVar : null;
                gm7Var2.h = ofyVar2;
                gm7Var2.i = jg7Var2;
                gm7Var2.j = lazVar2;
                gm7Var2.m = 1;
                if (at7Var.s(pauVarI, vieVar, br7Var, dnwVar, jg7Var3, gm7Var2) == vo6Var) {
                    return vo6Var;
                }
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                ofyVar.e(jg7Var);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = gm7Var2.j;
            jg7Var = gm7Var2.i;
            ofyVar = gm7Var2.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(jg7Var);
                throw e;
            }
        }
        lazVar.getClass();
        ofyVar.c(jg7Var);
        return Unit.a;
    }

    public final void B7() {
        ln1.f0(a930.G(this), this.z, null, new tl7(this, null, (byte) 15), 2);
    }

    @Override // defpackage.pbu
    public final c6x C2() {
        return this.o.C2();
    }

    @Override // defpackage.lv20
    public final c6x C3() {
        return this.f.g;
    }

    @Override // defpackage.lv20
    public final void C4(h50 h50Var, or20 or20Var) {
        h50Var.getClass();
        or20Var.getClass();
        this.f.C4(h50Var, or20Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object C6(z67 z67Var, yk6 yk6Var) {
        im7 im7Var;
        List list;
        z67 z67Var2 = z67Var;
        if (yk6Var instanceof im7) {
            im7Var = (im7) yk6Var;
            int i = im7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                im7Var.k = i - Level.ALL_INT;
            } else {
                im7Var = new im7(this, yk6Var);
            }
        } else {
            im7Var = new im7(this, yk6Var);
        }
        Object objK0 = im7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = im7Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            qx5 qx5Var = new qx5(this, z67Var2, continuation, (byte) 21);
            im7Var.h = z67Var2;
            im7Var.k = 1;
            objK0 = ln1.K0(this.z, qx5Var, im7Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z67Var2 = im7Var.h;
            hzg.W(objK0);
        }
        z67 z67Var3 = z67Var2;
        List list2 = (List) objK0;
        String strU7 = u7(z67Var3.a);
        String str = z67Var3.a;
        List list3 = z67Var3.g;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        int i3 = 0;
        for (Object obj : list3) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                iz4.p();
                throw null;
            }
            r0u r0uVarA = (r0u) obj;
            if (i3 == 0) {
                list = list2;
                r0uVarA = r0u.a(r0uVarA, null, null, list, null, false, false, null, 503);
            } else {
                list = list2;
            }
            arrayList.add(r0uVarA);
            list2 = list;
            i3 = i4;
        }
        return z67.a(z67Var3, strU7, list2, null, arrayList, str, 58);
    }

    public final void C7(long j, vie vieVar) {
        this.t.c(new rr7(j));
        ((e6x) this.G.k).m(null, new ulq(j));
        ln1.f0(a930.G(this), null, null, new nm7(this, vieVar, null, (byte) 4), 3);
        vieVar.getClass();
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        xe7Var.s(new kj7(j, vieVar));
    }

    @Override // defpackage.lf7
    public final void D() {
        y1x y1xVar = this.l2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        j5u j5uVar = (j5u) this.n.o;
        if (j5uVar != null) {
            w7(j5uVar, true);
        }
        y1x y1xVar2 = this.k2;
        if (y1xVar2 != null) {
            y1xVar2.a(null);
        }
        X6();
        e7();
    }

    @Override // defpackage.lf7
    public final void D2(int i, vie vieVar) {
        l7(this, Y6(), eg0.Dragged, null, false, 12);
        jg7 jg7Var = jg7.DragHandle;
        hm7 hm7Var = new hm7(this, i, vieVar, null, (byte) 1);
        y1x y1xVar = this.h2;
        this.h2 = ln1.f0(a930.G(this), this.y, null, new tv4(y1xVar, this, hm7Var, jg7Var, (Continuation) null), 2);
    }

    @Override // defpackage.lf7
    public final void D5(t2a t2aVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.V;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, br7.a((br7) value, null, 0, t2aVar != null ? (vie) t2aVar.i.getValue() : null, false, false, 27)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object D6(vie vieVar, yk6 yk6Var) throws Exception {
        jm7 jm7Var;
        jg7 jg7Var;
        ofy ofyVar;
        Object value;
        br7 br7Var;
        ArrayList arrayListS0;
        laz lazVar;
        e6x e6xVar = this.V;
        if (yk6Var instanceof jm7) {
            jm7Var = (jm7) yk6Var;
            int i = jm7Var.m;
            if ((i & Level.ALL_INT) != 0) {
                jm7Var.m = i - Level.ALL_INT;
            } else {
                jm7Var = new jm7(this, yk6Var);
            }
        } else {
            jm7Var = new jm7(this, yk6Var);
        }
        jm7 jm7Var2 = jm7Var;
        Object obj = jm7Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jm7Var2.m;
        if (i2 == 0) {
            hzg.W(obj);
            jg7 jg7Var2 = jg7.SmartTapToAddRouteHandle;
            ofy ofyVar2 = this.r;
            ofyVar2.f(jg7Var2);
            try {
                laz lazVar2 = new laz(ofyVar2, jg7Var2);
                br7 br7Var2 = (br7) e6xVar.getValue();
                do {
                    value = e6xVar.getValue();
                    br7Var = (br7) value;
                    arrayListS0 = CollectionsKt.s0(br7Var.a, a.c(new y0u(vieVar)));
                } while (!e6xVar.k(value, br7.a(br7Var, isg.c0(arrayListS0), arrayListS0.size() - 1, null, false, false, 28)));
                at7 at7Var = this.N;
                pau pauVarI = this.d.i();
                dnw dnwVar = dnw.AddFromExistingHandle;
                eaz eazVar = lazVar2.b;
                jg7 jg7Var3 = eazVar instanceof jg7 ? (jg7) eazVar : null;
                jm7Var2.h = ofyVar2;
                jm7Var2.i = jg7Var2;
                jm7Var2.j = lazVar2;
                jm7Var2.m = 1;
                if (at7Var.s(pauVarI, vieVar, br7Var2, dnwVar, jg7Var3, jm7Var2) == vo6Var) {
                    return vo6Var;
                }
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                ofyVar.e(jg7Var);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = jm7Var2.j;
            jg7Var = jm7Var2.i;
            ofyVar = jm7Var2.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(jg7Var);
                throw e;
            }
        }
        lazVar.getClass();
        ofyVar.c(jg7Var);
        return Unit.a;
    }

    public final void D7() {
        this.n.h(t5u.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // defpackage.lf7
    public final boolean E0(int i, b1u b1uVar) {
        vue vueVar;
        r0u r0uVarY7;
        b1uVar.getClass();
        ?? r6 = 0;
        r6 = 0;
        if (((Boolean) this.H1.b.getValue()).booleanValue()) {
            int i2 = Z6().b;
            b1u b1uVar2 = (b1u) Z6().a.b.get(i2);
            if (Intrinsics.f(b1uVar2.c(), b1uVar.c())) {
                ln1.f0(a930.G(this), null, null, new x72((Object) this, (Object) b1uVar2, i2, (Continuation) r6, (byte) 3), 3);
                return true;
            }
            x7(i);
            return true;
        }
        tfg tfgVar = ((bfl) this.N.o.getValue()).c;
        vie vieVarC = b1uVar.c();
        this.K.getClass();
        tfgVar.getClass();
        vieVarC.getClass();
        Iterator it = tfgVar.b.iterator();
        do {
            if (!it.hasNext()) {
                vueVar = null;
                break;
            }
            r0u r0uVar = (r0u) it.next();
            List listY = mbj.Y(r0uVar.d);
            Iterator it2 = listY.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (Intrinsics.f(((b1u) it2.next()).c(), vieVarC)) {
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (iIntValue == 0 && listY.size() > 1 && Intrinsics.f(((b1u) CollectionsKt.U(listY)).c(), ((b1u) CollectionsKt.d0(listY)).c())) {
                    iIntValue = listY.size() - 1;
                }
                vueVar = new vue(r0uVar.a, iIntValue);
            } else {
                vueVar = null;
            }
        } while (vueVar == null);
        if (vueVar != null && (r0uVarY7 = y7(vueVar.a)) != null) {
            x7(vueVar.b);
            r6 = r0uVarY7;
        }
        return r6 != 0;
    }

    @Override // defpackage.zq1
    public final void E5(qlo qloVar) {
        qloVar.getClass();
        this.l.E5(qloVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object E6(vie vieVar, yk6 yk6Var) throws Exception {
        km7 km7Var;
        jg7 jg7Var;
        ofy ofyVar;
        Object value;
        br7 br7Var;
        int i;
        ArrayList arrayListO0;
        laz lazVar;
        e6x e6xVar = this.V;
        if (yk6Var instanceof km7) {
            km7Var = (km7) yk6Var;
            int i2 = km7Var.m;
            if ((i2 & Level.ALL_INT) != 0) {
                km7Var.m = i2 - Level.ALL_INT;
            } else {
                km7Var = new km7(this, yk6Var);
            }
        } else {
            km7Var = new km7(this, yk6Var);
        }
        km7 km7Var2 = km7Var;
        Object obj = km7Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = km7Var2.m;
        if (i3 == 0) {
            hzg.W(obj);
            jg7 jg7Var2 = jg7.SmartTapToAddRouteHandle;
            ofy ofyVar2 = this.r;
            ofyVar2.f(jg7Var2);
            try {
                laz lazVar2 = new laz(ofyVar2, jg7Var2);
                br7 br7Var2 = (br7) e6xVar.getValue();
                do {
                    value = e6xVar.getValue();
                    br7Var = (br7) value;
                    i = br7Var.b + 1;
                    arrayListO0 = CollectionsKt.O0(br7Var.a);
                    arrayListO0.add(i, new w0u(vieVar));
                } while (!e6xVar.k(value, br7.a(br7Var, isg.c0(arrayListO0), i, null, false, false, 28)));
                at7 at7Var = this.N;
                pau pauVarI = this.d.i();
                dnw dnwVar = dnw.AddFromExistingHandle;
                eaz eazVar = lazVar2.b;
                jg7 jg7Var3 = eazVar instanceof jg7 ? (jg7) eazVar : null;
                km7Var2.h = ofyVar2;
                km7Var2.i = jg7Var2;
                km7Var2.j = lazVar2;
                km7Var2.m = 1;
                if (at7Var.s(pauVarI, vieVar, br7Var2, dnwVar, jg7Var3, km7Var2) == vo6Var) {
                    return vo6Var;
                }
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                ofyVar.e(jg7Var);
                throw e;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = km7Var2.j;
            jg7Var = km7Var2.i;
            ofyVar = km7Var2.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(jg7Var);
                throw e;
            }
        }
        lazVar.getClass();
        ofyVar.c(jg7Var);
        return Unit.a;
    }

    public final void E7() {
        e6x e6xVar;
        Object value;
        y1x y1xVar = this.n2;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        do {
            e6xVar = this.O1;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new puq(((puq) this.N1.b.getValue()).a, false, ouq.CUSTOM_ROUTES_PREVIOUS_ROUTE_LINE, null, 10)));
        this.n2 = ln1.f0(a930.G(this), null, null, new tl7(this, continuation, (byte) 16), 3);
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
        return this.f.F3();
    }

    @Override // defpackage.lv20
    public final void F5(boolean z) {
        this.f.F5(z);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object F6(vie vieVar, yk6 yk6Var) throws Exception {
        lm7 lm7Var;
        jg7 jg7Var;
        ofy ofyVar;
        Object value;
        br7 br7Var;
        laz lazVar;
        e6x e6xVar = this.V;
        if (yk6Var instanceof lm7) {
            lm7Var = (lm7) yk6Var;
            int i = lm7Var.m;
            if ((i & Level.ALL_INT) != 0) {
                lm7Var.m = i - Level.ALL_INT;
            } else {
                lm7Var = new lm7(this, yk6Var);
            }
        } else {
            lm7Var = new lm7(this, yk6Var);
        }
        lm7 lm7Var2 = lm7Var;
        Object obj = lm7Var2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lm7Var2.m;
        if (i2 == 0) {
            hzg.W(obj);
            jg7 jg7Var2 = jg7.SmartTapToAddRouteHandle;
            ofy ofyVar2 = this.r;
            ofyVar2.f(jg7Var2);
            try {
                laz lazVar2 = new laz(ofyVar2, jg7Var2);
                br7 br7Var2 = (br7) e6xVar.getValue();
                do {
                    value = e6xVar.getValue();
                    br7Var = (br7) value;
                } while (!e6xVar.k(value, br7.a(br7Var, isg.c0(CollectionsKt.s0(a.c(new a1u(vieVar)), br7Var.a)), 0, null, false, false, 28)));
                at7 at7Var = this.N;
                pau pauVarI = this.d.i();
                dnw dnwVar = dnw.AddFromExistingHandle;
                eaz eazVar = lazVar2.b;
                jg7 jg7Var3 = eazVar instanceof jg7 ? (jg7) eazVar : null;
                lm7Var2.h = ofyVar2;
                lm7Var2.i = jg7Var2;
                lm7Var2.j = lazVar2;
                lm7Var2.m = 1;
                if (at7Var.s(pauVarI, vieVar, br7Var2, dnwVar, jg7Var3, lm7Var2) == vo6Var) {
                    return vo6Var;
                }
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                lazVar = lazVar2;
            } catch (Exception e) {
                e = e;
                jg7Var = jg7Var2;
                ofyVar = ofyVar2;
                ofyVar.e(jg7Var);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lazVar = lm7Var2.j;
            jg7Var = lm7Var2.i;
            ofyVar = lm7Var2.h;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(jg7Var);
                throw e;
            }
        }
        lazVar.getClass();
        ofyVar.c(jg7Var);
        return Unit.a;
    }

    public final void F7(boolean z) {
        o38 o38Var = this.n;
        o38Var.getClass();
        o38Var.h(new u5u(z));
    }

    @Override // defpackage.qt20
    public final void G() {
        jv20 jv20Var = this.f;
        d50 d50Var = ((qv20) jv20Var.e.b.getValue()).c;
        h50 h50Var = null;
        Object obj = null;
        if (d50Var != null) {
            long j = d50Var.a;
            for (Object obj2 : jv20Var.F3().b) {
                if (d50.b(((h50) obj2).b, j)) {
                    obj = obj2;
                    break;
                }
            }
            h50Var = (h50) obj;
        }
        G2(h50Var, true, true);
    }

    @Override // defpackage.lv20
    public final void G0(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.f.G0(qv20Var, h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.lf7
    public final void G1(long j) {
        ln1.f0(a930.G(this), null, null, new pa1(this, j, null, (byte) 6), 3);
    }

    @Override // defpackage.st20
    public final void G2(h50 h50Var, boolean z, boolean z2) {
        this.g.G2(h50Var, z, z2);
    }

    @Override // defpackage.fu20
    public final boolean G4(eu20 eu20Var) {
        d50 d50Var;
        d50 d50Var2;
        Object next;
        qj7 qj7Var = ((rj7) ((g1s) this.d.k).b.getValue()).c;
        long j = eu20Var.i;
        this.H.a();
        if (qj7Var != null) {
            boolean z = qj7Var instanceof oj7;
            if (z) {
                d50Var = new d50(((oj7) qj7Var).a.b);
            } else if (qj7Var instanceof nj7) {
                d50Var = new d50(((nj7) qj7Var).a);
            } else if (qj7Var instanceof pj7) {
                d50Var = new d50(((pj7) qj7Var).a);
            } else if ((qj7Var instanceof hj7) || (qj7Var instanceof ij7) || (qj7Var instanceof jj7) || (qj7Var instanceof kj7) || (qj7Var instanceof mj7) || (qj7Var instanceof lj7)) {
                d50Var = null;
            }
            if (qj7Var instanceof nj7) {
                nj7 nj7Var = (nj7) qj7Var;
                d50Var2 = new d50(nj7Var.a);
                if (nj7Var.b != or20.Adding) {
                    d50Var2 = null;
                }
            } else {
                if (qj7Var instanceof pj7) {
                    pj7 pj7Var = (pj7) qj7Var;
                    d50Var2 = new d50(pj7Var.a);
                    if (pj7Var.b != or20.Adding) {
                    }
                } else if (!(qj7Var instanceof hj7) && !(qj7Var instanceof ij7) && !(qj7Var instanceof jj7) && !(qj7Var instanceof kj7) && !(qj7Var instanceof mj7) && !z && !(qj7Var instanceof lj7)) {
                    k530.a();
                    return false;
                }
                d50Var2 = null;
            }
            Iterator it = this.f.F3().b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!d50.b(((h50) next).b, j));
            h50 h50Var = (h50) next;
            if (h50Var != null) {
                h50 h50Var2 = d50.a(h50Var.b, d50Var) ? null : h50Var;
                if (h50Var2 != null) {
                    if (d50Var2 != null) {
                        m0(d50Var2.a);
                    }
                    I7(h50Var2, eu20Var.j);
                    A5(h50Var2, gy0.CustomRoutes, my0.MapPin);
                }
            }
            n1(j);
            return true;
        }
        k530.a();
        return false;
    }

    @Override // defpackage.lf7
    public final void G5() {
        Q6();
    }

    public final void G7(h50 h50Var, or20 or20Var) {
        Object value;
        or20Var.getClass();
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        e6x e6xVar = (e6x) xe7Var.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, rj7.a((rj7) value, null, null, new pj7(h50Var.b, or20Var), 0, false, false, 1019)));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    @Override // defpackage.nr20
    public final void H(ev20 ev20Var, or20 or20Var) {
        yq7 yq7Var;
        Object ktyVar;
        Object next;
        k40 k40Var;
        vie vieVar;
        or20Var.getClass();
        jv20 jv20Var = this.f;
        qu20 qu20VarB = ((qv20) jv20Var.e.b.getValue()).b(ev20Var.a);
        qv20 qv20Var = (qv20) jv20Var.e.b.getValue();
        byte b = 2;
        Continuation continuation = null;
        if (qu20VarB == qu20.Map) {
            qv20Var.getClass();
            or20Var.getClass();
            jv20Var.getClass();
            qv20Var.getClass();
            or20Var.getClass();
            int i = hv20.a[or20Var.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Iterator it = qv20Var.e.b.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!d50.b(((h50) next).b, ev20Var.a));
                    h50 h50Var = (h50) next;
                    if (h50Var != null && (k40Var = h50Var.k) != null && (vieVar = k40Var.b) != null) {
                        if (vieVar.equals(ev20Var.d)) {
                            vieVar = null;
                        }
                        if (vieVar != null) {
                            ktyVar = new v90(jv20Var, ev20Var, vieVar, (byte) 25);
                        }
                    }
                } else {
                    k530.a();
                }
                ktyVar = null;
            } else {
                ktyVar = new kty((Object) jv20Var, (Object) ev20Var, (byte) 12);
            }
            if (ktyVar != null) {
                this.u.a(new ar7(new p37(ktyVar, b)));
            }
            if (or20Var == or20.Adding) {
                yq7Var = this;
                l7(yq7Var, Y6(), eg0.WaypointAdded, null, false, 12);
            } else {
                yq7Var = this;
            }
        } else {
            yq7Var = this;
        }
        h50 h50VarT3 = jv20Var.T3(ev20Var);
        if (h50VarT3 != null) {
            int i2 = fm7.e[or20Var.ordinal()];
            if (i2 == 1) {
                gy0 gy0Var = gy0.CustomRoutes;
                my0 my0Var = my0.Map;
                boolean z = ev20Var.i;
                gy0Var.getClass();
                my0Var.getClass();
                jv20Var.h(h50VarT3, gy0Var, my0Var, z);
            } else {
                if (i2 != 2) {
                    k530.a();
                    return;
                }
                yq7Var.W1(qv20Var, h50VarT3, gy0.CustomRoutes, my0.EditForm);
            }
        }
        yq7Var.z7();
        if (qu20VarB == qu20.UserGlobal) {
            ln1.f0(a930.G(yq7Var), yq7Var.y, null, new mp7(h50VarT3, yq7Var, continuation, (byte) 0), 2);
        }
        vie vieVar2 = ev20Var.d;
        if (vieVar2 != null) {
            ln1.f0(a930.G(yq7Var), null, null, new nm7(yq7Var, vieVar2, continuation, b), 3);
        }
    }

    @Override // defpackage.lf7
    public final void H1(long j) {
        br7 br7Var = (br7) this.V.getValue();
        ln1.f0(a930.G(this), this.y, null, new np7(this, j, br7Var, null, (byte) 1), 2);
    }

    @Override // defpackage.hu20
    public final void H2(long j, or20 or20Var) {
        or20Var.getClass();
        y1(j, or20Var);
        z7();
    }

    public final void H6(vie vieVar) {
        ln1.f0(a930.G(this), null, null, new t36((Object) this, (Object) vieVar, (Continuation) null, (byte) 7), 3);
    }

    public final void H7(h50 h50Var, or20 or20Var) {
        Object value;
        or20Var.getClass();
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        e6x e6xVar = (e6x) xe7Var.h;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, rj7.a((rj7) value, null, null, new nj7(h50Var.b, or20Var), 0, false, false, 1019)));
    }

    @Override // defpackage.lf7
    public final void I0() {
        U0();
    }

    @Override // defpackage.lf7
    public final void I1(long j, boolean z) {
        ln1.f0(a930.G(this), this.y, null, new jp7(this, j, z, null, (byte) 1), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I6(ua7 ua7Var, z67 z67Var, yk6 yk6Var) {
        om7 om7Var;
        if (yk6Var instanceof om7) {
            om7Var = (om7) yk6Var;
            int i = om7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                om7Var.j = i - Level.ALL_INT;
            } else {
                om7Var = new om7(this, yk6Var);
            }
        } else {
            om7Var = new om7(this, yk6Var);
        }
        Object obj = om7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = om7Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            pm7 pm7Var = new pm7(ua7Var, this, z67Var, null);
            om7Var.j = 1;
            if (this.D.u(pm7Var, om7Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public final void I7(h50 h50Var, vie vieVar) {
        this.g.P(h50Var, true, true);
        ln1.f0(a930.G(this), null, null, new nm7(this, vieVar, null, (byte) 5), 3);
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        xe7Var.s(new oj7(h50Var));
    }

    public final void J6(List list) {
        list.getClass();
        this.i.v(list);
        ln1.f0(a930.G(this), null, null, new sm7(this, list, null, (byte) 0), 3);
    }

    public final void J7() {
        o38 o38Var = this.n;
        n5u n5uVar = ((o5u) ((g1s) o38Var.h).b.getValue()).a;
        Continuation continuation = null;
        o38Var.h(new s5u(new dxt(null)));
        y1x y1xVar = this.l2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.l2 = ln1.f0(a930.G(this), this.y, null, new t36((Object) this, (Object) n5uVar, continuation, (byte) 11), 2);
    }

    @Override // defpackage.lf7
    public final void K1() {
        this.C.r();
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.h.K2(function0);
    }

    @Override // defpackage.zq1
    public final void K4(qlo qloVar) {
        this.l.K4(qloVar);
    }

    public final void K6(List list) {
        Object value;
        bfl bflVar;
        ArrayList arrayList;
        e6x e6xVar;
        Object value2;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((r0u) it.next()).d);
        }
        this.F.getClass();
        list.getClass();
        List list2 = list;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (!((r0u) obj).f) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(u1b.e(u1b.c((r0u) it2.next())));
        }
        tfg tfgVarC0 = isg.c0(mbj.b0(arrayList4));
        at7 at7Var = this.N;
        at7Var.getClass();
        e6x e6xVar2 = at7Var.n;
        do {
            value = e6xVar2.getValue();
            bflVar = (bfl) value;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                linkedHashSet.add(new q0u(((r0u) it3.next()).a));
            }
            tfg tfgVar = bflVar.a;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : tfgVar.b) {
                long j = ((r0u) obj2).a;
                if (j > 0 && !linkedHashSet.contains(new q0u(j))) {
                    arrayList5.add(obj2);
                }
            }
            arrayList = new ArrayList(jz4.q(10, arrayList5));
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                arrayList.add(r0u.a((r0u) it4.next(), null, null, null, null, false, false, null, 479));
            }
        } while (!e6xVar2.k(value, bfl.a(bflVar, isg.c0(CollectionsKt.s0(list, arrayList)), null, 2)));
        at7Var.w(null);
        do {
            e6xVar = this.V;
            value2 = e6xVar.getValue();
        } while (!e6xVar.k(value2, br7.a((br7) value2, tfgVarC0, -1, null, false, false, 28)));
        O7(arrayList2, false);
        at7Var.i(tfgVarC0, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x0112  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (r8 == r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e3, code lost:
    
        if (r8 == r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x011a, code lost:
    
        if (r8 == r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0134, code lost:
    
        if (r8 == r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x014a, code lost:
    
        if ((r8 instanceof defpackage.npe) != false) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K7(defpackage.yb7 r7, defpackage.yk6 r8) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq7.K7(yb7, yk6):java.lang.Object");
    }

    @Override // defpackage.aoh
    public final void L1() {
        this.k.L1();
    }

    @Override // defpackage.lf7
    public final void L4() {
        dl20 dl20Var = this.h;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        am7 am7Var = am7.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(am7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) am7Var, (Continuation) null, (byte) 29), 3);
        this.t.b.b(new w((byte) 7));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[Catch: all -> 0x011f, TryCatch #0 {all -> 0x011f, blocks: (B:13:0x0033, B:34:0x00d5, B:36:0x00db, B:37:0x00e3, B:39:0x0100, B:42:0x011a, B:18:0x0042, B:31:0x00b9, B:33:0x00cd, B:21:0x004b, B:23:0x005e, B:26:0x0086, B:28:0x008c, B:32:0x00cb), top: B:47:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[Catch: all -> 0x011f, TryCatch #0 {all -> 0x011f, blocks: (B:13:0x0033, B:34:0x00d5, B:36:0x00db, B:37:0x00e3, B:39:0x0100, B:42:0x011a, B:18:0x0042, B:31:0x00b9, B:33:0x00cd, B:21:0x004b, B:23:0x005e, B:26:0x0086, B:28:0x008c, B:32:0x00cb), top: B:47:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb A[Catch: all -> 0x011f, TryCatch #0 {all -> 0x011f, blocks: (B:13:0x0033, B:34:0x00d5, B:36:0x00db, B:37:0x00e3, B:39:0x0100, B:42:0x011a, B:18:0x0042, B:31:0x00b9, B:33:0x00cd, B:21:0x004b, B:23:0x005e, B:26:0x0086, B:28:0x008c, B:32:0x00cb), top: B:47:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[Catch: all -> 0x011f, TryCatch #0 {all -> 0x011f, blocks: (B:13:0x0033, B:34:0x00d5, B:36:0x00db, B:37:0x00e3, B:39:0x0100, B:42:0x011a, B:18:0x0042, B:31:0x00b9, B:33:0x00cd, B:21:0x004b, B:23:0x005e, B:26:0x0086, B:28:0x008c, B:32:0x00cb), top: B:47:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:34:0x00d5->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object L6(yk6 yk6Var) {
        tm7 tm7Var;
        yb7 yb7Var;
        Iterable iterableJ;
        yq7 yq7Var;
        Iterator it;
        e6x e6xVar;
        Object value;
        br7 br7Var;
        y1x y1xVarJ7;
        yq7 yq7Var2 = this;
        if (yk6Var instanceof tm7) {
            tm7Var = (tm7) yk6Var;
            int i = tm7Var.m;
            if ((i & Level.ALL_INT) != 0) {
                tm7Var.m = i - Level.ALL_INT;
            } else {
                tm7Var = new tm7(yq7Var2, yk6Var);
            }
        } else {
            tm7Var = new tm7(yq7Var2, yk6Var);
        }
        Object obj = tm7Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tm7Var.m;
        byte b = 1;
        Continuation continuation = null;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    kb7 kb7Var = tm7Var.i;
                    yq7 yq7Var3 = tm7Var.h;
                    hzg.W(obj);
                    yb7Var = kb7Var;
                    yq7Var2 = yq7Var3;
                } else {
                    if (i2 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = tm7Var.j;
                    yq7Var = tm7Var.h;
                    hzg.W(obj);
                }
                while (it.hasNext()) {
                    vie vieVar = (vie) it.next();
                    e6xVar = yq7Var.V;
                    do {
                        value = e6xVar.getValue();
                        br7Var = (br7) value;
                    } while (!e6xVar.k(value, br7.a(br7Var, null, iz4.i(br7Var.a), null, false, false, 29)));
                    y1xVarJ7 = j7(yq7Var, yq7Var.y, null, new mm7(yq7Var, vieVar, continuation, b), 2);
                    tm7Var.h = yq7Var;
                    tm7Var.i = null;
                    tm7Var.j = it;
                    tm7Var.m = 2;
                    if (y1xVarJ7.w(tm7Var) == vo6Var) {
                        return vo6Var;
                    }
                }
                Unit unit = Unit.a;
                ect ectVar = gct.c;
                return unit;
            }
            hzg.W(obj);
            ect ectVar2 = gct.c;
            spu spuVar = yq7Var2.q;
            spuVar.getClass();
            String str = (String) spuVar.b.h("custom_route_starting_points_key");
            if (str != null) {
                u8h u8hVar = yq7Var2.Q;
                xzo xzoVar = u8hVar.b;
                fgh fghVarB = tos.b(vie.class);
                KTypeProjection.c.getClass();
                iterableJ = (List) u8hVar.b(jq6.i0(xzoVar, tos.c(List.class, mgh.a(fghVarB))), str);
                if (iterableJ == null) {
                    yb7Var = yq7Var2.u2;
                    if (!(yb7Var instanceof kb7)) {
                        e6x e6xVar2 = yq7Var2.Y1;
                        cg7 cg7Var = new cg7(iz4.j(((kb7) yb7Var).c, ((kb7) yb7Var).d));
                        tm7Var.h = yq7Var2;
                        tm7Var.i = (kb7) yb7Var;
                        tm7Var.m = 1;
                        e6xVar2.getClass();
                        e6xVar2.m(null, cg7Var);
                        if (Unit.a == vo6Var) {
                        }
                    } else {
                        iterableJ = y9a.b;
                    }
                }
                yq7Var = yq7Var2;
                it = iterableJ.iterator();
                while (it.hasNext()) {
                    vie vieVar2 = (vie) it.next();
                    e6xVar = yq7Var.V;
                    do {
                        value = e6xVar.getValue();
                        br7Var = (br7) value;
                    } while (!e6xVar.k(value, br7.a(br7Var, null, iz4.i(br7Var.a), null, false, false, 29)));
                    y1xVarJ7 = j7(yq7Var, yq7Var.y, null, new mm7(yq7Var, vieVar2, continuation, b), 2);
                    tm7Var.h = yq7Var;
                    tm7Var.i = null;
                    tm7Var.j = it;
                    tm7Var.m = 2;
                    if (y1xVarJ7.w(tm7Var) == vo6Var) {
                    }
                }
                Unit unit2 = Unit.a;
                ect ectVar3 = gct.c;
                return unit2;
            }
            yb7Var = yq7Var2.u2;
            if (!(yb7Var instanceof kb7)) {
                iterableJ = y9a.b;
                yq7Var = yq7Var2;
                it = iterableJ.iterator();
                while (it.hasNext()) {
                    vie vieVar3 = (vie) it.next();
                    e6xVar = yq7Var.V;
                    do {
                        value = e6xVar.getValue();
                        br7Var = (br7) value;
                    } while (!e6xVar.k(value, br7.a(br7Var, null, iz4.i(br7Var.a), null, false, false, 29)));
                    y1xVarJ7 = j7(yq7Var, yq7Var.y, null, new mm7(yq7Var, vieVar3, continuation, b), 2);
                    tm7Var.h = yq7Var;
                    tm7Var.i = null;
                    tm7Var.j = it;
                    tm7Var.m = 2;
                    if (y1xVarJ7.w(tm7Var) == vo6Var) {
                    }
                }
                Unit unit3 = Unit.a;
                ect ectVar4 = gct.c;
                return unit3;
            }
            e6x e6xVar3 = yq7Var2.Y1;
            cg7 cg7Var2 = new cg7(iz4.j(((kb7) yb7Var).c, ((kb7) yb7Var).d));
            tm7Var.h = yq7Var2;
            tm7Var.i = (kb7) yb7Var;
            tm7Var.m = 1;
            e6xVar3.getClass();
            e6xVar3.m(null, cg7Var2);
            if (Unit.a == vo6Var) {
            }
            return vo6Var;
            iterableJ = iz4.j(((kb7) yb7Var).c, ((kb7) yb7Var).d);
            yq7Var = yq7Var2;
            it = iterableJ.iterator();
            while (it.hasNext()) {
                vie vieVar4 = (vie) it.next();
                e6xVar = yq7Var.V;
                do {
                    value = e6xVar.getValue();
                    br7Var = (br7) value;
                } while (!e6xVar.k(value, br7.a(br7Var, null, iz4.i(br7Var.a), null, false, false, 29)));
                y1xVarJ7 = j7(yq7Var, yq7Var.y, null, new mm7(yq7Var, vieVar4, continuation, b), 2);
                tm7Var.h = yq7Var;
                tm7Var.i = null;
                tm7Var.j = it;
                tm7Var.m = 2;
                if (y1xVarJ7.w(tm7Var) == vo6Var) {
                    return vo6Var;
                }
            }
            Unit unit4 = Unit.a;
            ect ectVar5 = gct.c;
            return unit4;
        } catch (Throwable th) {
            ect ectVar6 = gct.c;
            return new fct(th);
        }
    }

    public final void L7(uz uzVar) {
        uzVar.getClass();
        this.d.q(uzVar);
    }

    @Override // defpackage.lf7
    public final void M() {
        J7();
    }

    @Override // defpackage.lf7
    public final void M0(boolean z) {
        e6x e6xVar;
        Object value;
        this.t.c(new qr7(z ? qg0.SmartDraw : qg0.FreeDraw));
        do {
            e6xVar = this.G1;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.valueOf(z)));
    }

    @Override // defpackage.lv20
    public final void M4(boolean z) {
        this.f.M4(z);
    }

    @Override // defpackage.lf7
    public final void M5(zh7 zh7Var) {
        int i = fm7.d[zh7Var.c.ordinal()];
        byte b = 10;
        io6 io6Var = this.y;
        Continuation continuation = null;
        dl20 dl20Var = this.h;
        xe7 xe7Var = this.d;
        if (i != 1) {
            if (i != 2) {
                k530.a();
                return;
            }
            dl20Var.K2(new ga(this, (rj7) ((g1s) xe7Var.k).b.getValue(), zh7Var, (byte) 21));
            ln1.f0(a930.G(this), io6Var, null, new a01(this, h57.OpenedPhotoTour, continuation, b), 2);
            return;
        }
        rj7 rj7Var = (rj7) ((g1s) xe7Var.k).b.getValue();
        dl20Var.getClass();
        xl7 xl7Var = new xl7(new GetFlyoverIntentProvider$CustomRouteFlyoverArgs(b7(), ((se7) xe7Var.g).a, rj7Var.g, rj7Var.f, rj7Var.h, rj7Var.i));
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(xl7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) xl7Var, continuation, (byte) 29), 3);
        ln1.f0(a930.G(this), io6Var, null, new a01(this, h57.OpenedFlyoverPreview, continuation, b), 2);
    }

    public final void M6(n5u n5uVar) {
        bfl bflVar = (bfl) this.N.o.getValue();
        if (bflVar.c.b.isEmpty()) {
            return;
        }
        k7(new x11(this, n5uVar, bflVar, null, (byte) 3));
    }

    public final void M7(String str, String str2, boolean z) {
        str.getClass();
        this.d.u(str, str2, z);
    }

    @Override // defpackage.lv20
    public final void N() {
        this.f.N();
    }

    @Override // defpackage.nr20
    public final void N3(String str) {
        this.f.X1(str);
    }

    @Override // defpackage.zq1
    public final c6x N4() {
        return this.l.d;
    }

    @Override // defpackage.pbu
    public final nbu N5() {
        return this.o.N5();
    }

    public final ua7 N6() {
        j1u j1uVar;
        Iterator it;
        String str;
        int i;
        kuq kuqVar;
        Double dValueOf = Double.valueOf(100000.0d);
        List list = (List) this.N.j.b.getValue();
        e6x e6xVar = this.V;
        tfg tfgVar = ((br7) e6xVar.getValue()).a;
        String str2 = (String) this.v2.getValue();
        Long lA7 = a7();
        xe7 xe7Var = this.d;
        se7 se7Var = (se7) xe7Var.g;
        String str3 = se7Var.a;
        String str4 = se7Var.b;
        String uid = xe7Var.g().a.getUid();
        List list2 = list;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            cci cciVar = (cci) it2.next();
            cciVar.getClass();
            cuq cuqVar = cciVar.a;
            String strM = vzd.m(cuqVar);
            guq guqVar = cuqVar.b;
            guqVar.getClass();
            if (guqVar.equals(f6j.M())) {
                kuqVar = kuq.LAT_LNG;
            } else {
                if (guqVar.equals(f6j.L())) {
                    kuqVar = kuq.ELEVATION;
                } else {
                    fg9 fg9Var = fg9.ELEVATION;
                    it = it2;
                    if (guqVar.equals(new guq(a.c(fg9Var), a.c(dValueOf)))) {
                        kuqVar = kuq.ELEVATION_ONE_DIMENSION;
                        i = 10;
                        str = strM;
                    } else {
                        fg9 fg9Var2 = fg9.LATITUDE;
                        fg9 fg9Var3 = fg9.LONGITUDE;
                        fg9 fg9Var4 = fg9.TIMESTAMP;
                        fg9 fg9Var5 = fg9.HACCURACY;
                        List listJ = iz4.j(fg9Var2, fg9Var3, fg9Var, fg9Var4, fg9Var5, fg9Var5);
                        str2 = str2;
                        str = strM;
                        str3 = str3;
                        e6xVar = e6xVar;
                        cciVar = cciVar;
                        lA7 = lA7;
                        str4 = str4;
                        i = 10;
                        if (!guqVar.equals(new guq(listJ, iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf)))) {
                            lr6.i(guqVar, "Unhandled PolylineEncodingFormat: ");
                            return null;
                        }
                        kuqVar = kuq.DEFAULT_LOCATION;
                    }
                }
                arrayList.add(new fci(cciVar.b, kuqVar, str));
                i2 = i;
                str2 = str2;
                lA7 = lA7;
                str3 = str3;
                str4 = str4;
                e6xVar = e6xVar;
                it2 = it;
            }
            it = it2;
            i = i2;
            str = strM;
            arrayList.add(new fci(cciVar.b, kuqVar, str));
            i2 = i;
            str2 = str2;
            lA7 = lA7;
            str3 = str3;
            str4 = str4;
            e6xVar = e6xVar;
            it2 = it;
        }
        e6x e6xVar2 = e6xVar;
        String str5 = str2;
        Long l = lA7;
        String str6 = str3;
        String str7 = str4;
        tfg tfgVarE = this.f.e();
        ArrayList arrayList2 = new ArrayList(jz4.q(i2, tfgVarE));
        for (h50 h50Var : tfgVarE.b) {
            h50Var.getClass();
            long j = h50Var.a;
            long j2 = h50Var.b;
            long j3 = h50Var.c;
            String str8 = h50Var.d;
            String str9 = h50Var.e;
            String str10 = str9 == null ? null : str9;
            String str11 = h50Var.f;
            String str12 = str11 == null ? null : str11;
            String str13 = h50Var.g;
            String str14 = str13 == null ? null : str13;
            String str15 = h50Var.h;
            String str16 = str15 == null ? null : str15;
            String str17 = h50Var.i;
            String str18 = str17 == null ? null : str17;
            int i3 = h50Var.j;
            vie vieVar = h50Var.k.b;
            String str19 = uid;
            double d = vieVar.b;
            double d2 = vieVar.c;
            n3l n3lVar = vieVar.d;
            Double dValueOf2 = n3lVar != null ? Double.valueOf(n3lVar.a) : null;
            g50 g50Var = h50Var.l;
            com.qazaqtour.invalid.localmunity.service.privacy.a aVar = h50Var.m;
            arrayList2.add(new lr20(j, j2, j3, str8, str10, str12, str14, str16, str18, i3, d, d2, dValueOf2, g50Var, aVar != null ? Boolean.valueOf(aVar.equals(com.qazaqtour.invalid.localmunity.service.privacy.a.Companion.getPUBLIC())) : null, h50Var.n));
            uid = str19;
        }
        String str20 = uid;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
        for (b1u b1uVar : tfgVar.b) {
            b1uVar.getClass();
            if (b1uVar instanceof w0u) {
                j1uVar = j1u.DEFAULT;
            } else if (b1uVar instanceof x0u) {
                j1uVar = j1u.DEFAULT_WITH_OFFSET;
            } else if (b1uVar instanceof a1u) {
                j1uVar = j1u.START;
            } else if (b1uVar instanceof y0u) {
                j1uVar = j1u.END;
            } else {
                if (!(b1uVar instanceof z0u)) {
                    k530.a();
                    return null;
                }
                j1uVar = j1u.OUT_AND_BACK;
            }
            j1u j1uVar2 = j1uVar;
            double d3 = b1uVar.c().b;
            double d4 = b1uVar.c().c;
            n3l n3lVar2 = b1uVar.c().d;
            arrayList3.add(new e1u(j1uVar2, d3, d4, n3lVar2 != null ? Double.valueOf(n3lVar2.a) : null));
        }
        return new ua7(str5, l, str6, str7, str20, arrayList, arrayList2, arrayList3, ((br7) e6xVar2.getValue()).b);
    }

    public final void N7(z67 z67Var, List list) {
        z67Var.getClass();
        list.getClass();
        fg7 fg7Var = this.j;
        fg7Var.getClass();
        e6x e6xVar = fg7Var.b;
        List list2 = z67Var.g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!((r0u) obj).f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList2, ((r0u) it.next()).d);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            list = arrayList2;
        }
        e6xVar.m(null, list);
    }

    @Override // defpackage.lf7
    public final void O2() {
        D7();
        M6(m5u.a);
    }

    @Override // defpackage.lf7
    public final void O3(oxt oxtVar, boolean z) {
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        xe7Var.s(new lj7(oxtVar, z));
    }

    @Override // defpackage.st20
    public final void O4(boolean z) {
        this.g.O4(z);
    }

    @Override // defpackage.st20
    public final void O5(mr4 mr4Var) {
        this.g.O5(mr4Var);
    }

    public final void O6() {
        dl20 dl20Var = this.h;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        ul7 ul7Var = ul7.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(ul7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ul7Var, (Continuation) null, (byte) 29), 3);
    }

    public final void O7(List list, boolean z) {
        e6x e6xVar;
        Object value;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((cci) it.next()).a);
        }
        puq puqVar = new puq(isg.c0(arrayList), z, null, null, 12);
        do {
            e6xVar = this.M1;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, puqVar));
    }

    @Override // defpackage.st20
    public final void P(h50 h50Var, boolean z, boolean z2) {
        this.g.P(h50Var, z, z2);
    }

    @Override // defpackage.lf7
    public final void P4(oxt oxtVar, boolean z, String str) {
        sr0 sr0Var;
        str.getClass();
        Long lB7 = b7();
        i77 i77Var = this.t;
        i77Var.getClass();
        str.getClass();
        int i = le7.c[oxtVar.ordinal()];
        if (i == 1) {
            sr0Var = sr0.Unknown;
        } else {
            if (i != 2) {
                if (i == 3) {
                    sr0Var = sr0.Prompted;
                } else {
                    k530.a();
                }
                V6();
                z7();
                ln1.f0(a930.G(this), null, null, new tl7(this, null, (byte) 7), 3);
                this.A.z(f7w.Collapsed);
            }
            sr0Var = sr0.Suggested;
        }
        i77Var.b.b(new rxt(lB7, str, z, sr0Var));
        V6();
        z7();
        ln1.f0(a930.G(this), null, null, new tl7(this, null, (byte) 7), 3);
        this.A.z(f7w.Collapsed);
    }

    public final void P6() {
        e6x e6xVar;
        Object value;
        y1x y1xVar = this.n2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        do {
            e6xVar = this.O1;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, puq.e));
    }

    public final void P7() {
        tfg tfgVar = ((br7) this.W.b.getValue()).a;
        y1x y1xVar = this.j2;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.j2 = ln1.f0(a930.G(this), null, null, new jn7(this, tfgVar, continuation, (byte) 1), 3);
    }

    @Override // defpackage.lf7
    public final void Q(wb5 wb5Var) {
        Object next;
        Iterator it = ((qv20) this.f.e.b.getValue()).e.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, wb5Var.f));
        h50 h50VarA = (h50) next;
        if (h50VarA == null) {
            h50VarA = wb5Var.a();
        }
        this.g.P(h50VarA, false, true);
        this.H.a();
        S4();
        xe7 xe7Var = this.d;
        xe7Var.getClass();
        xe7Var.s(new oj7(h50VarA));
    }

    @Override // defpackage.lf7
    public final void Q1(String str) {
        Object value;
        o5u o5uVar;
        e6x e6xVar = (e6x) this.n.g;
        do {
            value = e6xVar.getValue();
            o5uVar = (o5u) value;
            o5uVar.getClass();
        } while (!e6xVar.k(value, o5u.a(o5uVar, null, 0, false, sdx.J(1000, str), 15)));
    }

    @Override // defpackage.qt20
    public final void Q2(long j) {
        Continuation continuation;
        Object next;
        Iterator it = this.f.F3().b.iterator();
        do {
            continuation = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            ln1.f0(a930.G(this), null, null, new ym7((Object) this, (Object) h50Var, continuation, (byte) 11), 3);
            or20 or20Var = or20.Editing;
            H7(h50Var, or20Var);
            b1(h50Var, or20Var, gy0.CustomRoutes);
        }
    }

    @Override // defpackage.lf7
    public final void Q4(long j, boolean z) {
        ln1.f0(a930.G(this), this.y, null, new jp7(this, j, z, null, (byte) 0), 2);
    }

    @Override // defpackage.lf7
    public final void Q5() {
        this.G.y(false);
    }

    public final void Q6() {
        ((e6x) this.G.k).l(null);
        this.H.a();
        z7();
    }

    public final void Q7(long j, or20 or20Var) {
        jv20 jv20Var = this.f;
        Object value = jv20Var.g.b.getValue();
        Object obj = null;
        ur20 ur20Var = value instanceof ur20 ? (ur20) value : null;
        if (ur20Var != null && d50.b(ur20Var.b.a, j) && ur20Var.a == or20Var) {
            return;
        }
        for (Object obj2 : jv20Var.F3().b) {
            if (d50.b(((h50) obj2).b, j)) {
                obj = obj2;
                break;
            }
        }
        h50 h50Var = (h50) obj;
        if (h50Var != null) {
            C4(h50Var, or20Var);
        }
    }

    @Override // defpackage.lv20
    public final Object R0(Long l, vie vieVar, yk6 yk6Var) {
        return this.f.R0(l, vieVar, yk6Var);
    }

    @Override // defpackage.lf7
    public final void R1() {
        nbu nbuVarN5 = this.o.N5();
        if (nbuVarN5 != null) {
            if (nbuVarN5 instanceof mbu) {
                return;
            }
            if (nbuVarN5 instanceof lbu) {
                kbu kbuVar = ((lbu) nbuVarN5).a;
                tfg tfgVar = Z6().a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((b1u) it.next()).c());
                }
                if (arrayList.size() < 2) {
                    return;
                }
                j7(this, null, null, new t36((Object) this, (Object) arrayList, (Object) kbuVar, (Continuation) null, (byte) 10), 3);
                return;
            }
        }
        k530.a();
    }

    @Override // defpackage.dio
    public final List R3() {
        return this.i.R3();
    }

    public final void R6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.d2;
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.FALSE));
    }

    @Override // defpackage.lf7
    public final void S2(String str, String str2) {
        xe7 xe7Var = this.d;
        se7 se7Var = (se7) xe7Var.g;
        M7(str, str2, false);
        if (!((se7) xe7Var.g).a.equals(se7Var.a) || !Intrinsics.f(((se7) xe7Var.g).b, se7Var.b)) {
            this.s2 = true;
        }
        if (this.r2 instanceof yh7) {
            this.r2 = wh7.g;
            z7();
            ln1.f0(a930.G(this), this.y, null, new vc1(this, null, (byte) 2), 2);
        }
    }

    @Override // defpackage.lv20
    public final void S4() {
        this.f.S4();
    }

    @Override // defpackage.lf7
    public final void S5() {
        y1x y1xVar = this.l2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        D7();
    }

    public final void S6() {
        final j5u j5uVar = (j5u) this.n.o;
        if (j5uVar != null) {
            this.u.a(new ta10() { // from class: ql7
                @Override // defpackage.ta10
                public final void invoke() {
                    this.b.w7(j5uVar, true);
                }
            });
        }
        y1x y1xVar = this.k2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        X6();
        e7();
        r0u r0uVar = (r0u) CollectionsKt.f0(((bfl) this.N.o.getValue()).c);
        if (r0uVar != null) {
            y7(r0uVar.a);
        }
        L7(uz.Backpacking);
        P7();
    }

    @Override // defpackage.pbu
    public final void T2() {
        this.o.T2();
    }

    @Override // defpackage.lv20
    public final h50 T3(ev20 ev20Var) {
        return this.f.T3(ev20Var);
    }

    @Override // defpackage.lf7
    public final void T4() {
        D7();
        M6(k5u.a);
    }

    @Override // defpackage.lf7
    public final void T5(ztq ztqVar) {
        if (ztqVar instanceof xtq) {
            xtq xtqVar = (xtq) ztqVar;
            if (((Boolean) this.H1.b.getValue()).booleanValue()) {
                l7(this, Y6(), eg0.Tap, null, false, 12);
                j7(this, this.z, null, new hm7(this, xtqVar.b, xtqVar.a, null, (byte) 0), 2);
                return;
            }
            return;
        }
        if (!(ztqVar instanceof ytq)) {
            k530.a();
            return;
        }
        r0u r0uVar = (r0u) CollectionsKt.W(((ytq) ztqVar).a, ((bfl) this.N.o.getValue()).c);
        if (r0uVar != null) {
            y7(r0uVar.a);
        }
    }

    public final void T6() {
        Object value;
        e6x e6xVar = this.M.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, mh7.b));
    }

    @Override // defpackage.pbu
    public final void U0() {
        this.o.U0();
    }

    @Override // defpackage.qt20
    public final void U3() {
        b6();
        S4();
        z7();
    }

    @Override // defpackage.zq1
    public final void U5(p7k p7kVar, boolean z, MapPageContext mapPageContext) {
        p7kVar.getClass();
        mapPageContext.getClass();
        this.l.U5(p7kVar, z, mapPageContext);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0082 -> B:27:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object U6(defpackage.tfg r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.wm7
            if (r0 == 0) goto L13
            r0 = r7
            wm7 r0 = (defpackage.wm7) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            wm7 r0 = new wm7
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.util.Collection r6 = r0.j
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r2 = r0.i
            java.util.Collection r4 = r0.h
            java.util.Collection r4 = (java.util.Collection) r4
            defpackage.hzg.W(r7)
            goto L83
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L38:
            java.util.ArrayList r7 = defpackage.rr4.y(r7)
            java.util.Iterator r6 = r6.iterator()
        L40:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L52
            java.lang.Object r2 = r6.next()
            boolean r4 = r2 instanceof defpackage.dl7
            if (r4 == 0) goto L40
            r7.add(r2)
            goto L40
        L52:
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.jz4.q(r2, r7)
            r6.<init>(r2)
            java.util.Iterator r7 = r7.iterator()
            r2 = r7
        L62:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L8a
            java.lang.Object r7 = r2.next()
            dl7 r7 = (defpackage.dl7) r7
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            r0.h = r4
            r0.i = r2
            r0.j = r4
            r0.m = r3
            tb60 r4 = r5.e
            java.lang.Object r7 = r4.E(r7, r0)
            if (r7 != r1) goto L82
            return r1
        L82:
            r4 = r6
        L83:
            kotlin.Unit r7 = kotlin.Unit.a
            r6.add(r7)
            r6 = r4
            goto L62
        L8a:
            java.util.List r6 = (java.util.List) r6
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq7.U6(tfg, yk6):java.lang.Object");
    }

    @Override // defpackage.lf7
    public final void V(s6w s6wVar) {
        Object value;
        Object value2;
        ll7 ll7Var;
        float fC;
        double d;
        float fPow;
        float fC2;
        float f;
        xs4 xs4Var = this.A;
        xs4Var.getClass();
        e6x e6xVar = (e6x) xs4Var.f;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, s6wVar.f()));
        e6x e6xVar2 = (e6x) xs4Var.d;
        do {
            value2 = e6xVar2.getValue();
            ll7Var = (ll7) value2;
            h7w h7wVar = (h7w) s6wVar.f.get(f7w.Collapsed);
            float f2 = h7wVar != null ? h7wVar.a : 0.0f;
            Map map = s6wVar.f;
            f7w f7wVar = f7w.MidExpanded;
            h7w h7wVar2 = (h7w) map.get(f7wVar);
            float f3 = h7wVar2 != null ? h7wVar2.a : 0.0f;
            fC = ixr.c((s6wVar.c() - f3) / (f2 - f3), 0.0f, 1.0f);
            d = fC;
            fPow = 1.0f - ((float) Math.pow(d, 1.0d));
            h7w h7wVar3 = (h7w) s6wVar.f.get(f7wVar);
            float f4 = h7wVar3 != null ? h7wVar3.a : 0.0f;
            h7w h7wVar4 = (h7w) s6wVar.f.get(f7w.Expanded);
            fC2 = ixr.c((f4 - s6wVar.c()) / (f4 - (h7wVar4 != null ? h7wVar4.a : 0.0f)), 0.0f, 1.0f);
            h7w h7wVar5 = (h7w) s6wVar.f.get(f7wVar);
            f = h7wVar5 != null ? h7wVar5.a : 0.0f;
        } while (!e6xVar2.k(value2, ll7.a(ll7Var, fC, fPow, fC2, (int) Math.max(0.0f, (s6wVar.c() - f) * (s6wVar.c() > f ? 0.6f : 1.0f)), 1.0f - ((float) Math.pow(d, 0.10000000149011612d)), null, 32)));
    }

    @Override // defpackage.lf7
    public final void V1(wbv wbvVar) {
        Object value;
        Object objA;
        e6x e6xVar = (e6x) this.S.d;
        do {
            value = e6xVar.getValue();
            objA = (ccv) value;
            if (objA instanceof acv) {
                objA = acv.a((acv) objA, null, null, wbvVar, 47);
            }
        } while (!e6xVar.k(value, objA));
    }

    @Override // defpackage.lf7
    public final void V2(ed7 ed7Var) {
        ym7 ym7Var = new ym7((Object) this, (Object) ed7Var, (Continuation) null, (byte) 5);
        if (ed7Var instanceof hc7) {
            j7(this, null, null, ym7Var, 3);
        } else {
            ln1.f0(a930.G(this), null, null, ym7Var, 3);
        }
    }

    @Override // defpackage.nr20
    public final void V3(boolean z) {
        F5(z);
    }

    @Override // defpackage.mf7
    public final void V4(h57 h57Var, Long l, boolean z) {
        h57Var.getClass();
        this.t.V4(h57Var, l, z);
    }

    public final void V6() {
        this.p.e();
    }

    @Override // defpackage.lv20
    public final void W1(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        my0Var.getClass();
        this.f.W1(qv20Var, h50Var, gy0Var, my0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fu20
    public final void W2(eu20 eu20Var, vie vieVar) {
        long j = eu20Var.i;
        jv20 jv20Var = this.f;
        g1s g1sVar = jv20Var.e;
        g1s g1sVar2 = jv20Var.e;
        qu20 qu20VarB = ((qv20) g1sVar.b.getValue()).b(j);
        Object[] objArr = 0;
        if (qu20VarB == qu20.Map) {
            this.u.a(new ar7(new rl7(this, (qv20) g1sVar2.b.getValue(), objArr == true ? 1 : 0)));
        }
        qv20 qv20Var = (qv20) g1sVar2.b.getValue();
        h50 h50VarU5 = jv20Var.u5(j, vieVar);
        if (h50VarU5 != null) {
            f1(qv20Var, h50VarU5, gy0.CustomRoutes);
        }
        byte b = 1;
        rt20 rt20Var = this.g;
        if (h50VarU5 != null) {
            d50 d50Var = (d50) rt20Var.e.getValue();
            if (d50Var == null ? false : d50.b(d50Var.a, h50VarU5.b)) {
                rt20Var.P(h50VarU5, true, true);
            }
        } else {
            rt20Var.getClass();
        }
        Continuation continuation = null;
        if (qu20VarB == qu20.UserGlobal) {
            ln1.f0(a930.G(this), this.y, null, new mp7(h50VarU5, this, continuation, b), 2);
        }
        d50 d50VarL5 = jv20Var.l5();
        if (d50VarL5 != null ? d50.b(d50VarL5.a, j) : false) {
            ln1.f0(a930.G(this), null, null, new nm7(this, vieVar, continuation, (byte) 3), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e5 A[LOOP:0: B:36:0x00df->B:38:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object W6(List list, yk6 yk6Var) {
        xm7 xm7Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        if (yk6Var instanceof xm7) {
            xm7Var = (xm7) yk6Var;
            int i = xm7Var.l;
            if ((i & Level.ALL_INT) != 0) {
                xm7Var.l = i - Level.ALL_INT;
            } else {
                xm7Var = new xm7(this, yk6Var);
            }
        } else {
            xm7Var = new xm7(this, yk6Var);
        }
        Object obj = xm7Var.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = xm7Var.l;
        tb60 tb60Var = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            tfg tfgVar = ((kl7) ((g1s) tb60Var.d).b.getValue()).a;
            xm7Var.h = list;
            xm7Var.l = 1;
            if (U6(tfgVar, xm7Var) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            list = xm7Var.h;
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = xm7Var.i;
            List list2 = xm7Var.h;
            hzg.W(obj);
        }
        arrayList2 = new ArrayList(jz4.q(10, arrayList));
        it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((zwt) it.next()).a);
        }
        this.t.c(new n57(arrayList2));
        return Unit.a;
        HashSet hashSet = new HashSet();
        ArrayList<zwt> arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            zwt zwtVar = (zwt) obj3;
            if (hashSet.add(new Pair(zwtVar.b, zwtVar.a))) {
                arrayList3.add(obj3);
            }
        }
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            for (zwt zwtVar2 : arrayList3) {
                zwtVar2.getClass();
                arrayList4.add(new dl7(dpy.f(zwtVar2.a)));
            }
            xm7Var.h = null;
            xm7Var.i = arrayList3;
            xm7Var.l = 2;
            if (tb60Var.P(arrayList4, xm7Var) != obj2) {
                arrayList = arrayList3;
                arrayList2 = new ArrayList(jz4.q(10, arrayList));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((zwt) it.next()).a);
                }
                this.t.c(new n57(arrayList2));
            }
            return obj2;
        }
        return Unit.a;
    }

    @Override // defpackage.lv20
    public final void X1(String str) {
        this.f.X1(str);
    }

    @Override // defpackage.lf7
    public final void X3(long j) {
        Object value;
        e6x e6xVar = (e6x) this.C.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new sf7(j)));
    }

    @Override // defpackage.nr20
    public final void X4(long j) {
        Object value;
        my0 my0Var = my0.EditForm;
        n640 n640Var = this.C;
        n640Var.getClass();
        my0Var.getClass();
        e6x e6xVar = (e6x) n640Var.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new tf7(j, my0Var)));
    }

    @Override // defpackage.zq1
    public final void X5(qlo qloVar, double d) {
        this.l.X5(qloVar, d);
    }

    public final void X6() {
        Object value;
        o38 o38Var = this.n;
        o38Var.o = null;
        o38Var.f = y9a.b;
        e6x e6xVar = (e6x) o38Var.g;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, o5u.i));
    }

    @Override // defpackage.lf7
    public final void Y0() {
        k7(new op7(this, null, (byte) 1));
    }

    @Override // defpackage.lf7
    public final void Y1(cgc cgcVar) {
        ln1.f0(a930.G(this), null, null, new ym7((Object) this, (Object) cgcVar, (Continuation) null, (byte) 7), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lf7
    public final void Y3(int i, long j) {
        Object value;
        bfl bflVarA;
        at7 at7Var = this.N;
        e6x e6xVar = at7Var.n;
        dbu dbuVar = at7Var.f;
        do {
            value = e6xVar.getValue();
            bflVarA = (bfl) value;
            int i2 = 0;
            List listM0 = CollectionsKt.M0(CollectionsKt.B0(bflVarA.a, new ms7((byte) (0 == true ? 1 : 0))));
            Iterator it = listM0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (q0u.b(((r0u) it.next()).a, j)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 >= 0 && i2 != i) {
                fcv fcvVar = fcv.TO_NEXT;
                List listH = dbuVar.h(listM0, fcvVar, i2);
                if (listH != null) {
                    listM0 = listH;
                }
                fcv fcvVar2 = fcv.TO_PREVIOUS;
                List listH2 = dbuVar.h(listM0, fcvVar2, i2);
                if (listH2 != null) {
                    listM0 = listH2;
                }
                ArrayList arrayList = new ArrayList(listM0);
                arrayList.add(i, (r0u) arrayList.remove(i2));
                List listM1 = CollectionsKt.M0(arrayList);
                List listH3 = dbuVar.h(listM1, fcvVar2, i);
                if (listH3 != null) {
                    listM1 = listH3;
                }
                List listH4 = dbuVar.h(listM1, fcvVar, i);
                if (listH4 != null) {
                    listM1 = listH4;
                }
                bflVarA = bfl.a(bflVarA, isg.c0(listM1), null, 2);
            }
        } while (!e6xVar.k(value, bflVarA));
        P7();
    }

    public final qg0 Y6() {
        return ((qu7) this.E1.getValue()).a == 1 ? qg0.FreeDraw : qg0.Tap;
    }

    @Override // defpackage.lf7
    public final void Z1() {
        this.A.z(f7w.Collapsed);
        ln1.f0(a930.G(this), null, null, new tl7(this, null, (byte) 8), 3);
    }

    @Override // defpackage.lv20
    public final void Z3(g50 g50Var) {
        this.f.Z3(g50Var);
    }

    @Override // defpackage.lf7
    public final void Z4() {
        dl dlVar = this.G;
        ulq ulqVar = (ulq) ((e6x) dlVar.k).getValue();
        if (ulqVar != null) {
            ((e6x) dlVar.k).m(null, ulqVar);
        }
    }

    public final br7 Z6() {
        return (br7) this.V.getValue();
    }

    @Override // defpackage.lf7
    public final void a0(x8k x8kVar) {
        boolean zJ = this.d.j();
        dh7 dh7Var = this.H;
        if (zJ) {
            if (x8kVar.g() != c9k.PoiPin) {
                Q6();
                return;
            }
            long jC = x8kVar.c();
            dh7Var.c(jC);
            m7(jC);
            C7(jC, x8kVar.b());
            return;
        }
        if (x8kVar.g() == c9k.PoiPin) {
            long jC2 = x8kVar.c();
            dh7Var.c(jC2);
            m7(jC2);
            S4();
            C7(jC2, x8kVar.b());
        }
    }

    @Override // defpackage.lf7
    public final void a4() throws Exception {
        xe7 xe7Var = this.d;
        e6x e6xVar = (e6x) xe7Var.j;
        ofy ofyVar = (ofy) xe7Var.f;
        caz cazVar = (caz) xe7Var.o;
        ofyVar.f(cazVar);
        try {
            laz lazVar = new laz(ofyVar, cazVar);
            if (((Collection) e6xVar.getValue()).isEmpty()) {
                tfj.k(lazVar.d, "CustomRouteEditorContentDelegate", "available activity types has not been initialized", null, null, null, 28);
            } else {
                xe7Var.s(new hj7((tfg) e6xVar.getValue()));
            }
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    @Override // defpackage.lf7
    public final void a5() {
        mr4 mr4VarG = a930.G(this);
        n640 n640Var = this.C;
        n640Var.getClass();
        ln1.f0(mr4VarG, null, null, new jn5((Object) n640Var, (Continuation) null, (byte) 7), 3);
    }

    @Override // defpackage.jo5
    public final Object a6(Set set, boolean z, Continuation continuation) {
        return this.m.a6(set, z, continuation);
    }

    public final Long a7() {
        yb7 yb7Var = this.u2;
        gb7 gb7Var = yb7Var instanceof gb7 ? (gb7) yb7Var : null;
        if (gb7Var != null) {
            return Long.valueOf(gb7Var.c);
        }
        return null;
    }

    @Override // defpackage.zq1
    public final ycd b0() {
        return this.l.e;
    }

    @Override // defpackage.lv20
    public final void b1(h50 h50Var, or20 or20Var, gy0 gy0Var) {
        or20Var.getClass();
        gy0Var.getClass();
        this.f.b1(h50Var, or20Var, gy0Var);
    }

    @Override // defpackage.lf7
    public final void b4(String str) {
        Object value;
        Object objA;
        e6x e6xVar = (e6x) this.S.d;
        do {
            value = e6xVar.getValue();
            objA = (ccv) value;
            if (objA instanceof acv) {
                objA = acv.a((acv) objA, null, str, null, 55);
            }
        } while (!e6xVar.k(value, objA));
    }

    @Override // defpackage.lf7
    public final void b5() {
        z7();
    }

    @Override // defpackage.st20
    public final void b6() {
        this.g.b6();
    }

    public final Long b7() {
        yb7 yb7Var = this.u2;
        gb7 gb7Var = yb7Var instanceof gb7 ? (gb7) yb7Var : null;
        if (gb7Var != null) {
            return gb7Var.d;
        }
        return null;
    }

    @Override // defpackage.lf7
    public final void c() {
        vh7 vh7Var = (vh7) ((g1s) this.I.e).b.getValue();
        Continuation continuation = null;
        if (Intrinsics.f(vh7Var, uh7.a)) {
            ln1.f0(a930.G(this), null, null, new tl7(this, continuation, (byte) 6), 3);
            return;
        }
        if (vh7Var instanceof th7) {
            ln1.f0(a930.G(this), null, null, new ym7(vh7Var, this, continuation, (byte) 8), 3);
        } else if (Intrinsics.f(vh7Var, sh7.a)) {
            Unit unit = Unit.a;
        } else {
            k530.a();
        }
    }

    @Override // defpackage.aoh
    public final void c0(String str) {
        str.getClass();
        this.k.c0(str);
    }

    @Override // defpackage.lf7
    public final void c3(long j) {
        this.A.z(f7w.Collapsed);
        ln1.f0(a930.G(this), null, null, new q1(this, j, null, (byte) 2), 3);
    }

    @Override // defpackage.lf7
    public final void c5() {
        qj7 qj7Var = ((rj7) ((g1s) this.d.k).b.getValue()).c;
        if (qj7Var == null) {
            return;
        }
        if (qj7Var instanceof kj7) {
            vie vieVar = ((kj7) qj7Var).b;
            sg0 sg0Var = sg0.PoiPage;
            vieVar.getClass();
            sg0Var.getClass();
            G6(this, vieVar, sg0Var, null, 4);
            Q6();
            return;
        }
        if (qj7Var instanceof oj7) {
            vie vieVar2 = ((oj7) qj7Var).a.k.b;
            vieVar2.getClass();
            G6(this, vieVar2, null, null, 6);
            b6();
            S4();
            z7();
        }
    }

    public final String c7() {
        yb7 yb7Var = this.u2;
        boolean z = yb7Var instanceof gb7;
        v2y v2yVar = this.v2;
        return z ? cy3.i(((gb7) yb7Var).c, "edit_", "_", (String) v2yVar.getValue()) : rr4.l("new_", (String) v2yVar.getValue());
    }

    @Override // defpackage.lf7
    public final void d2(long j) {
        Object value;
        Object eoqVar;
        Object next;
        dl dlVar = this.G;
        e6x e6xVar = (e6x) dlVar.e;
        do {
            value = e6xVar.getValue();
            foq foqVar = (foq) value;
            boolean z = foqVar instanceof eoq;
            eoqVar = foqVar;
            if (z) {
                eoq eoqVar2 = (eoq) foqVar;
                tfg tfgVar = eoqVar2.a;
                Iterator it = tfgVar.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((qnq) next) instanceof nnq));
                qnq qnqVar = (qnq) next;
                eoqVar = eoqVar2;
                if (qnqVar != null) {
                    nnq nnqVar = (nnq) qnqVar;
                    nnq nnqVarA = nnq.a(nnqVar, Math.min(nnqVar.b + 3, nnqVar.a.size()));
                    ((vi) dlVar.d).f(at0.Reviews);
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    for (qnq qnqVar2 : tfgVar.b) {
                        if (qnqVar2 instanceof nnq) {
                            qnqVar2 = nnqVarA;
                        }
                        arrayList.add(qnqVar2);
                    }
                    eoqVar = new eoq(isg.c0(arrayList));
                }
            }
        } while (!e6xVar.k(value, eoqVar));
        sp0 sp0Var = sp0.Reviews;
        this.t.c(new hnq(Long.valueOf(j), qp0.CustomRoute, sp0Var));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.lf7
    public final void d3(long j) {
        ArrayList arrayList;
        Object value;
        Object next;
        this.C.r();
        br7 br7VarZ6 = Z6();
        at7 at7Var = this.N;
        e6x e6xVar = at7Var.n;
        dbu dbuVar = at7Var.f;
        bfl bflVar = (bfl) e6xVar.getValue();
        tfg tfgVar = bflVar.a;
        Iterator it = tfgVar.b.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (q0u.b(((r0u) it.next()).a, j)) {
                break;
            } else {
                i++;
            }
        }
        r0u r0uVar = (r0u) CollectionsKt.W(i, tfgVar);
        is7 is7Var = null;
        q0u q0uVar = null;
        if (r0uVar != null) {
            List listM0 = CollectionsKt.M0(tfgVar);
            List list = (List) at7Var.i.getValue();
            q0u q0uVar2 = bflVar.b;
            List listH = dbuVar.h(tfgVar, fcv.TO_PREVIOUS, i);
            List list2 = tfgVar;
            if (listH != null) {
                list2 = listH;
            }
            List listH2 = dbuVar.h(list2, fcv.TO_NEXT, i);
            List list3 = list2;
            if (listH2 != null) {
                list3 = listH2;
            }
            if (r0uVar.a > 0) {
                List list4 = list3;
                arrayList = new ArrayList(jz4.q(10, list4));
                int i2 = 0;
                for (Object obj : list4) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    r0u r0uVarA = (r0u) obj;
                    if (i2 == i) {
                        r0uVarA = r0u.a(r0uVarA, null, null, null, null, false, false, null, 479);
                    }
                    arrayList.add(r0uVarA);
                    i2 = i3;
                }
            } else {
                arrayList = new ArrayList();
                int i4 = 0;
                for (Object obj2 : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (i4 != i) {
                        arrayList.add(obj2);
                    }
                    i4 = i5;
                }
            }
            List listB0 = CollectionsKt.B0(arrayList, new gp6((byte) 29));
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, bfl.a((bfl) value, isg.c0(listB0), null, 2)));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listB0) {
                if (!((r0u) obj3).f) {
                    arrayList2.add(obj3);
                }
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(q0uVar2 == null ? false : q0u.b(q0uVar2.a, ((r0u) next).a)));
            r0u r0uVar2 = (r0u) next;
            if (r0uVar2 != null) {
                q0uVar = new q0u(r0uVar2.a);
            } else {
                r0u r0uVar3 = (r0u) CollectionsKt.firstOrNull(arrayList2);
                if (r0uVar3 != null) {
                    q0uVar = new q0u(r0uVar3.a);
                }
            }
            is7Var = new is7(listM0, q0uVar2, list, q0uVar);
        }
        if (is7Var == null) {
            return;
        }
        q0u q0uVar3 = is7Var.d;
        this.u.a(new pl7(this, is7Var, br7VarZ6, (byte) 0));
        P7();
        if (Intrinsics.f(((bfl) at7Var.o.getValue()).b, q0uVar3) || q0uVar3 == null) {
            return;
        }
        G1(q0uVar3.a);
    }

    public final void d7() {
        this.c.h();
    }

    @Override // defpackage.pbu
    public final void e0() {
        this.o.e0();
    }

    @Override // defpackage.lf7
    public final void e2() {
        e6x e6xVar;
        Object value;
        y9a y9aVar;
        at7 at7Var = this.N;
        tfg tfgVar = ((bfl) at7Var.o.getValue()).a;
        r0u r0uVarF0 = iaj.f0(tfgVar);
        at7Var.v(CollectionsKt.t0(tfgVar, r0uVarF0));
        at7Var.w(new q0u(r0uVarF0.a));
        do {
            e6xVar = this.V;
            value = e6xVar.getValue();
            y9aVar = y9a.b;
        } while (!e6xVar.k(value, new br7(-1, isg.c0(y9aVar))));
        O7(y9aVar, false);
        at7Var.i(y9aVar, y9aVar);
        this.A.z(f7w.Collapsed);
        P7();
    }

    @Override // defpackage.hu20
    public final void e4(long j, g50 g50Var, or20 or20Var) {
        Object next;
        or20Var.getClass();
        jv20 jv20Var = this.f;
        jv20Var.Z3(g50Var);
        Iterator it = jv20Var.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            H7(h50Var, or20Var);
        }
    }

    @Override // defpackage.lv20
    public final void e6(long j, long j2, h50 h50Var) {
        h50Var.getClass();
        this.f.e6(j, j2, h50Var);
    }

    public final void e7() {
        this.n.h(r5u.a);
    }

    @Override // defpackage.lf7, defpackage.pbu
    public final void f(rau rauVar) {
        this.o.f(rauVar);
    }

    @Override // defpackage.lf7
    public final void f0(long j) {
        i77 i77Var = this.t;
        i77Var.getClass();
        i77Var.a(new je7(i77Var, (byte) 1));
        ln1.f0(a930.G(this), null, null, new oa1(this, j, null), 3);
    }

    @Override // defpackage.lv20
    public final void f1(qv20 qv20Var, h50 h50Var, gy0 gy0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        this.f.f1(qv20Var, h50Var, gy0Var);
    }

    @Override // defpackage.lf7
    public final void f5(int i) {
        qg0 qg0Var;
        e6x e6xVar;
        Object value;
        if (i != 0) {
            qg0Var = i != 1 ? qg0.Unknown : qg0.FreeDraw;
        } else {
            qg0Var = qg0.Tap;
        }
        this.t.c(new qr7(qg0Var));
        do {
            e6xVar = this.E1;
            value = e6xVar.getValue();
            ((qu7) value).getClass();
        } while (!e6xVar.k(value, new qu7(i)));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0164  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0173  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0182  */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7 A[LOOP:0: B:34:0x00d2->B:78:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0121 A[SYNTHETIC] */
    public final Object f7(yk6 yk6Var) throws Exception {
        zm7 zm7Var;
        Object value;
        uue uueVar;
        ArrayList arrayList;
        xe7 xe7Var;
        List listJ;
        e6x e6xVar;
        Object value2;
        ArrayList<d8u> arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        x8g x8gVar;
        boolean z;
        ofy ofyVar;
        caz cazVar;
        if (yk6Var instanceof zm7) {
            zm7Var = (zm7) yk6Var;
            int i = zm7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                zm7Var.k = i - Level.ALL_INT;
            } else {
                zm7Var = new zm7(this, yk6Var);
            }
        } else {
            zm7Var = new zm7(this, yk6Var);
        }
        Object objF = zm7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zm7Var.k;
        boolean z2 = true;
        if (i2 == 0) {
            hzg.W(objF);
            zm7Var.k = 1;
            objF = ((jv7) this.s).f(zm7Var);
            if (objF != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objF);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uueVar = zm7Var.h;
            hzg.W(objF);
        }
        tue tueVar = (tue) uueVar;
        this.o.v4(((f8u) tueVar.a).d);
        arrayList = ((f8u) tueVar.a).c;
        xe7Var = this.d;
        xe7Var.getClass();
        listJ = iz4.j(uz.Hiking, uz.Backpacking, uz.MountainBiking, uz.RoadBiking, uz.OffRoadDriving, uz.ScenicDriving, uz.Running, uz.TrailRunning);
        e6xVar = (e6x) xe7Var.j;
        while (true) {
            value2 = e6xVar.getValue();
            arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((d8u) obj).a == uz.Unknown) {
                    z = z2;
                } else {
                    z = false;
                }
                if (z) {
                    ofyVar = (ofy) xe7Var.f;
                    cazVar = (caz) xe7Var.o;
                    ofyVar.f(cazVar);
                    try {
                        tfj.b(new laz(ofyVar, cazVar).d, "CustomRouteEditorContentDelegate", "unknown activity type filtered from activity type collection", null, 12);
                        ofyVar.c(cazVar);
                    } catch (Exception e) {
                        ofyVar.e(cazVar);
                        throw e;
                    }
                }
                if (!z) {
                    arrayList2.add(obj);
                }
                z2 = true;
            }
            m57 m57Var = m57.f;
            arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            for (d8u d8uVar : arrayList2) {
                d8uVar.getClass();
                switch (l57.a[d8uVar.d.ordinal()]) {
                    case 1:
                        mx8 mx8Var = mx8.a;
                        x8gVar = ax8.t;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 2:
                        mx8 mx8Var2 = mx8.a;
                        x8gVar = fx8.j;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 3:
                        mx8 mx8Var3 = mx8.a;
                        x8gVar = fx8.A;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 4:
                        mx8 mx8Var4 = mx8.a;
                        x8gVar = fx8.E;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 5:
                        mx8 mx8Var5 = mx8.a;
                        x8gVar = gx8.s;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 6:
                        mx8 mx8Var6 = mx8.a;
                        x8gVar = gx8.x;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 7:
                        mx8 mx8Var7 = mx8.a;
                        x8gVar = hx8.u;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 8:
                        mx8 mx8Var8 = mx8.a;
                        x8gVar = bx8.m;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 9:
                        mx8 mx8Var9 = mx8.a;
                        x8gVar = ax8.n;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 10:
                        mx8 mx8Var10 = mx8.a;
                        x8gVar = gx8.w;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    case 11:
                        mx8 mx8Var11 = mx8.a;
                        x8gVar = hx8.r;
                        arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                        break;
                    default:
                        k530.a();
                        break;
                }
            }
            arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (listJ.contains(((m57) obj2).a)) {
                    arrayList4.add(obj2);
                }
            }
            if (e6xVar.k(value2, isg.c0(arrayList4))) {
                z2 = true;
            }
        }
        return Unit.a;
        uue uueVar2 = (uue) objF;
        if (uueVar2 != null) {
            if (uueVar2 instanceof tue) {
                List list = ((f8u) ((tue) uueVar2).a).b;
                zm7Var.h = uueVar2;
                zm7Var.k = 2;
                uv uvVar = (uv) this.c.d;
                tfj.b(uvVar.a.a(), "AdvancedRoutingMenuActionsDelegate.Impl", "initializing advanced routing options cache with costing info: " + list, null, 12);
                e6x e6xVar2 = uvVar.h;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, list));
                Unit unit = Unit.a;
                if (unit != vo6.COROUTINE_SUSPENDED) {
                    unit = Unit.a;
                }
                if (unit != vo6Var) {
                    uueVar = uueVar2;
                    tue tueVar2 = (tue) uueVar;
                    this.o.v4(((f8u) tueVar2.a).d);
                    arrayList = ((f8u) tueVar2.a).c;
                    xe7Var = this.d;
                    xe7Var.getClass();
                    listJ = iz4.j(uz.Hiking, uz.Backpacking, uz.MountainBiking, uz.RoadBiking, uz.OffRoadDriving, uz.ScenicDriving, uz.Running, uz.TrailRunning);
                    e6xVar = (e6x) xe7Var.j;
                    while (true) {
                        value2 = e6xVar.getValue();
                        arrayList2 = new ArrayList();
                        while (r2.hasNext()) {
                            if (((d8u) obj).a == uz.Unknown) {
                                z = z2;
                            } else {
                                z = false;
                            }
                            if (z) {
                                ofyVar = (ofy) xe7Var.f;
                                cazVar = (caz) xe7Var.o;
                                ofyVar.f(cazVar);
                                tfj.b(new laz(ofyVar, cazVar).d, "CustomRouteEditorContentDelegate", "unknown activity type filtered from activity type collection", null, 12);
                                ofyVar.c(cazVar);
                            }
                            if (!z) {
                                arrayList2.add(obj);
                            }
                            z2 = true;
                        }
                        m57 m57Var2 = m57.f;
                        arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                        while (r1.hasNext()) {
                            d8uVar.getClass();
                            switch (l57.a[d8uVar.d.ordinal()]) {
                                case 1:
                                    mx8 mx8Var12 = mx8.a;
                                    x8gVar = ax8.t;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 2:
                                    mx8 mx8Var13 = mx8.a;
                                    x8gVar = fx8.j;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 3:
                                    mx8 mx8Var14 = mx8.a;
                                    x8gVar = fx8.A;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 4:
                                    mx8 mx8Var15 = mx8.a;
                                    x8gVar = fx8.E;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 5:
                                    mx8 mx8Var16 = mx8.a;
                                    x8gVar = gx8.s;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 6:
                                    mx8 mx8Var17 = mx8.a;
                                    x8gVar = gx8.x;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 7:
                                    mx8 mx8Var18 = mx8.a;
                                    x8gVar = hx8.u;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 8:
                                    mx8 mx8Var19 = mx8.a;
                                    x8gVar = bx8.m;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 9:
                                    mx8 mx8Var20 = mx8.a;
                                    x8gVar = ax8.n;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 10:
                                    mx8 mx8Var110 = mx8.a;
                                    x8gVar = gx8.w;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                case 11:
                                    mx8 mx8Var111 = mx8.a;
                                    x8gVar = hx8.r;
                                    arrayList3.add(new m57(d8uVar.a, d8uVar.c, x8gVar, d8uVar.b));
                                    break;
                                default:
                                    k530.a();
                                    break;
                            }
                        }
                        arrayList4 = new ArrayList();
                        while (r2.hasNext()) {
                            if (listJ.contains(((m57) obj2).a)) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (e6xVar.k(value2, isg.c0(arrayList4))) {
                            z2 = true;
                        }
                    }
                }
                return vo6Var;
            }
            if (uueVar2 instanceof sue) {
                tfj.k(this.r.a(), "CustomRouteEditorViewModel", rr4.l("error fetching routing info: ", ((sue) uueVar2).b.getMessage()), null, null, null, 28);
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.pbu
    public final c6x g0() {
        return this.o.g0();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[LOOP:0: B:36:0x00a6->B:38:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3 A[LOOP:1: B:40:0x00cd->B:42:0x00d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g7(yk6 yk6Var, String str, List list) {
        an7 an7Var;
        String str2;
        List list2;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        if (yk6Var instanceof an7) {
            an7Var = (an7) yk6Var;
            int i = an7Var.l;
            if ((i & Level.ALL_INT) != 0) {
                an7Var.l = i - Level.ALL_INT;
            } else {
                an7Var = new an7(this, yk6Var);
            }
        } else {
            an7Var = new an7(this, yk6Var);
        }
        Object objK0 = an7Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = an7Var.l;
        byte b = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                sm7 sm7Var = new sm7(this, list, continuation, b);
                an7Var.h = str;
                an7Var.i = null;
                an7Var.l = 1;
                objK0 = ln1.K0(this.y, sm7Var, an7Var);
                if (objK0 != vo6Var) {
                }
                return vo6Var;
            }
            return null;
        }
        if (i2 == 1) {
            List list3 = an7Var.i;
            str = an7Var.h;
            hzg.W(objK0);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = an7Var.i;
            String str3 = an7Var.h;
            hzg.W(objK0);
            str2 = str3;
        }
        List list4 = (List) objK0;
        String strU7 = u7(str2);
        arrayList = new ArrayList();
        it = list4.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((r0u) it.next()).d);
        }
        y67 y67Var = ((z67) CollectionsKt.U(list2)).d;
        arrayList2 = new ArrayList();
        it2 = list2.iterator();
        while (it2.hasNext()) {
            oz4.w(arrayList2, ((z67) it2.next()).e);
        }
        return new z67(strU7, (String) null, arrayList, y67Var, arrayList2, y9a.b, list4, str2);
        List list5 = (List) objK0;
        if (list5 != null) {
            if (list5.isEmpty()) {
                list5 = null;
            }
            if (list5 != null) {
                qx5 qx5Var = new qx5(list5, this, continuation, (byte) 22);
                an7Var.h = str;
                an7Var.i = list5;
                an7Var.l = 2;
                Object objK1 = ln1.K0(this.z, qx5Var, an7Var);
                if (objK1 != vo6Var) {
                    str2 = str;
                    list2 = list5;
                    objK0 = objK1;
                    List list6 = (List) objK0;
                    String strU8 = u7(str2);
                    arrayList = new ArrayList();
                    it = list6.iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList, ((r0u) it.next()).d);
                    }
                    y67 y67Var2 = ((z67) CollectionsKt.U(list2)).d;
                    arrayList2 = new ArrayList();
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        oz4.w(arrayList2, ((z67) it2.next()).e);
                    }
                    return new z67(strU8, (String) null, arrayList, y67Var2, arrayList2, y9a.b, list6, str2);
                }
                return vo6Var;
            }
        }
        return null;
    }

    @Override // defpackage.qt20
    public final void h2(eso esoVar) {
        h50 h50VarG;
        k40 k40Var;
        int i = fm7.c[esoVar.ordinal()];
        jv20 jv20Var = this.f;
        if (i == 1) {
            h50VarG = jv20Var.g(-1);
        } else if (i == 2) {
            h50VarG = jv20Var.g(1);
        } else if (i == 3) {
            h50VarG = jv20Var.c();
        } else {
            if (i != 4) {
                k530.a();
                return;
            }
            h50VarG = jv20Var.d();
        }
        vie vieVar = (h50VarG == null || (k40Var = h50VarG.k) == null) ? null : k40Var.b;
        if (h50VarG == null || vieVar == null) {
            return;
        }
        I7(h50VarG, vieVar);
        n1(h50VarG.b);
    }

    @Override // defpackage.lf7
    public final void h4() {
        Continuation continuation = null;
        ln1.f0(a930.G(this), null, null, new tl7(this, continuation, (byte) 12), 3);
        byte b = 2;
        pn7 pn7Var = new pn7(this, continuation, b);
        this.h2 = ln1.f0(a930.G(this), null, null, new ym7(this.h2, pn7Var, continuation, b), 3);
    }

    @Override // defpackage.pbu
    public final c6x h5() {
        return this.o.h5();
    }

    public final boolean h7() {
        return ((br7) this.V.getValue()).a.b.isEmpty();
    }

    @Override // defpackage.lf7
    public final void i2() {
        y1x y1xVar = this.k2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        j5u j5uVar = (j5u) this.n.o;
        if (j5uVar != null) {
            w7(j5uVar, false);
        }
        X6();
        F7(((Boolean) this.S1.b.getValue()).booleanValue());
    }

    @Override // defpackage.lf7
    public final void i4() {
        Continuation continuation = null;
        ln1.f0(a930.G(this), null, null, new tl7(this, continuation, (byte) 17), 3);
        pn7 pn7Var = new pn7(this, continuation, (byte) 3);
        this.h2 = ln1.f0(a930.G(this), null, null, new ym7((Object) this.h2, (Object) pn7Var, continuation, (byte) 2), 3);
    }

    @Override // defpackage.lv20
    public final Object i5(List list, lwx lwxVar) {
        return this.f.i5(list, lwxVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i7(yk6 yk6Var) {
        bn7 bn7Var;
        wq10 user;
        if (yk6Var instanceof bn7) {
            bn7Var = (bn7) yk6Var;
            int i = bn7Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bn7Var.j = i - Level.ALL_INT;
            } else {
                bn7Var = new bn7(this, yk6Var);
            }
        } else {
            bn7Var = new bn7(this, yk6Var);
        }
        Object l = bn7Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bn7Var.j;
        boolean z = false;
        Long l2 = null;
        if (i2 == 0) {
            hzg.W(l);
            Long lA7 = a7();
            if (lA7 != null) {
                long jLongValue = lA7.longValue();
                bn7Var.j = 1;
                b40 b40VarS = ((v78) ((jv7) this.s).d).s(jLongValue, false);
                l = (b40VarS == null || (user = b40VarS.getUser()) == null) ? null : new Long(user.getRemoteId());
                if (l == vo6Var) {
                    return vo6Var;
                }
            }
            ws10 ws10Var = this.x.a.k;
            ws10Var.getClass();
            long jP = ws10Var.p();
            if (l2 != null && jP == l2.longValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(l);
        l2 = (Long) l;
        ws10 ws10Var2 = this.x.a.k;
        ws10Var2.getClass();
        long jP2 = ws10Var2.p();
        if (l2 != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    @Override // defpackage.lf7
    public final void j0(long j) {
        Object acvVar;
        Object value;
        tfg tfgVar = ((bfl) this.N.o.getValue()).a;
        tfgVar.getClass();
        hys hysVar = this.S;
        hysVar.getClass();
        hn3 hn3Var = (hn3) hysVar.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : tfgVar.b) {
            if (!((r0u) obj).f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (q0u.b(((r0u) it.next()).a, j)) {
                break;
            } else {
                i++;
            }
        }
        r0u r0uVar = (r0u) CollectionsKt.W(i, arrayList);
        if (r0uVar != null) {
            String string = hn3Var.c.getString(R.string.custom_route_segment_label, String.valueOf(i + 1));
            string.getClass();
            String str = r0uVar.b;
            if (str == null) {
                str = string;
            } else {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str == null) {
                    str = string;
                }
            }
            String str2 = r0uVar.c;
            if (str2 == null) {
                str2 = "";
            }
            acvVar = new acv(j, str, string, c.q(str2, "<br>", "\n", false), r0uVar.e, isg.c0(wbv.getEntries()));
        } else {
            acvVar = bcv.a;
        }
        e6x e6xVar = (e6x) hysVar.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, acvVar));
        if (acvVar instanceof acv) {
            xe7 xe7Var = this.d;
            xe7Var.getClass();
            xe7Var.s(new mj7(j));
        }
    }

    @Override // defpackage.lv20
    public final c6x j4() {
        return this.f.e;
    }

    @Override // defpackage.lf7
    public final void k1() {
        Object value;
        e6x e6xVar = (e6x) this.S.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, bcv.a));
        z7();
    }

    @Override // defpackage.lf7
    public final void k6() {
        Object value;
        e6x e6xVar = this.y1;
        if (((our) e6xVar.getValue()) instanceof jur) {
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, nur.a));
        }
    }

    public final void k7(Function1 function1) {
        y1x y1xVar = this.k2;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.k2 = ln1.f0(a930.G(this), this.y, null, new t36((Object) function1, (Object) this, continuation, (byte) 8), 2);
    }

    @Override // defpackage.lf7
    public final void l(boolean z) {
        aa9.a(this.T, z);
    }

    @Override // defpackage.lf7
    public final void l2() {
        dl20 dl20Var = this.h;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        bm7 bm7Var = bm7.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(bm7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) bm7Var, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.pbu
    public final c6x l3() {
        return this.o.l3();
    }

    @Override // defpackage.lv20
    public final d50 l5() {
        return this.f.l5();
    }

    @Override // defpackage.lf7
    public final void l6(vie vieVar) {
        yq1 yq1Var = this.l;
        boolean zC = ((cr1) yq1Var.c.getValue()).c();
        yq1Var.t2();
        if (zC) {
            return;
        }
        d50 d50Var = ((qv20) this.f.e.b.getValue()).c;
        xe7 xe7Var = this.d;
        if (d50Var == null) {
            if (xe7Var.j()) {
                Q6();
                return;
            } else {
                G6(this, vieVar, null, null, 6);
                return;
            }
        }
        S4();
        if (((rj7) ((g1s) xe7Var.k).b.getValue()).c instanceof oj7) {
            b6();
            S4();
            z7();
        }
    }

    @Override // defpackage.nr20
    public final void m(long j, or20 or20Var) {
        Object next;
        or20Var.getClass();
        Iterator it = this.f.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var == null) {
            return;
        }
        G7(h50Var, or20Var);
    }

    @Override // defpackage.lv20
    public final h50 m0(long j) {
        return this.f.m0(j);
    }

    @Override // defpackage.nr20
    public final void m2(String str) {
        this.f.B0(str);
    }

    @Override // defpackage.lf7
    public final void m6(vie vieVar) {
        H6(vieVar);
    }

    public final void m7(long j) {
        op0 op0Var = op0.CustomRouteBuilder;
        this.t.c(new kro(b7(), null, null, null, null, null, null, null, null, null, null, null, kp0.CustomRouteBuilder, Long.valueOf(j), op0Var, null, null, null, 32636923));
    }

    @Override // defpackage.zq1
    public final void n() {
        this.l.n();
    }

    @Override // defpackage.lv20
    public final h50 n1(long j) {
        return this.f.n1(j);
    }

    @Override // defpackage.lf7
    public final void n4() {
        z7();
    }

    @Override // defpackage.lf7
    public final void n5(long j) {
        this.G.y(true);
        sp0 sp0Var = sp0.About;
        this.t.c(new hnq(Long.valueOf(j), qp0.CustomRoute, sp0Var));
    }

    public final void n7(n5u n5uVar) {
        sr0 sr0Var;
        n5uVar.getClass();
        i77 i77Var = this.t;
        i77Var.getClass();
        n5uVar.getClass();
        og0 og0Var = og0.RouteCannotBeCalculated;
        if (Intrinsics.f(n5uVar, l5u.a)) {
            sr0Var = sr0.EvenSplit;
        } else if (Intrinsics.f(n5uVar, m5u.a)) {
            sr0Var = sr0.Suggested;
        } else {
            if (!Intrinsics.f(n5uVar, k5u.a)) {
                k530.a();
                return;
            }
            sr0Var = sr0.Prompted;
        }
        i77Var.c(new xt7(og0Var, sr0Var));
    }

    @Override // defpackage.lf7
    public final void o6() {
        V6();
    }

    public final Unit o7(vie vieVar, float f) {
        dg7 dg7Var = new dg7(vieVar, new FlexMapPadding$Dp(7, 0.0f, 0.0f, f));
        e6x e6xVar = this.Y1;
        e6xVar.getClass();
        e6xVar.m(null, dg7Var);
        Unit unit = Unit.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return unit;
    }

    @Override // defpackage.lf7
    public final void p1(Function1 function1) {
        function1.getClass();
        T6();
        ln1.f0(a930.G(this), null, null, new ym7((Object) function1, this, (Continuation) null, (byte) 10), 3);
    }

    @Override // defpackage.lf7
    public final void p2() {
        A7();
    }

    @Override // defpackage.lf7
    public final void p3() {
        ln1.f0(a930.G(this), null, null, new gw(this, null, (byte) 19), 3);
    }

    @Override // defpackage.lv20
    public final void p6(boolean z) {
        this.f.p6(z);
    }

    public final void p7(boolean z) {
        if (cd2.D((br7) this.V.getValue())) {
            j7(this, null, null, new vm7(this, z, null, (byte) 1), 3);
        }
    }

    @Override // defpackage.lf7
    public final void q(long j) {
        e6x e6xVar;
        Object value;
        Object value2;
        Object objD;
        do {
            e6xVar = this.z1;
            value = e6xVar.getValue();
            long j2 = ((z1o) value).a;
        } while (!e6xVar.k(value, new z1o(j)));
        e6x e6xVar2 = (e6x) this.c.i;
        do {
            value2 = e6xVar2.getValue();
            objD = (kf7) value2;
            if (objD instanceof gf7) {
                objD = gf7.d((gf7) objD, j);
            }
        } while (!e6xVar2.k(value2, objD));
    }

    @Override // defpackage.nr20
    public final void q0(long j, or20 or20Var) {
        or20Var.getClass();
        y1(j, or20Var);
        z7();
    }

    @Override // defpackage.lf7
    public final void q1(m57 m57Var) {
        gg0 gg0Var;
        pau pauVarI = this.d.i();
        pau pauVar = m57Var.b;
        uz uzVar = m57Var.a;
        boolean z = pauVarI != pauVar;
        if (Z6().a.b.isEmpty() || !z) {
            L7(uzVar);
        } else {
            j7(this, null, null, new ym7((Object) this, (Object) m57Var, (Continuation) null, (byte) 4), 3);
        }
        uzVar.getClass();
        switch (zt7.a[uzVar.ordinal()]) {
            case 1:
                gg0Var = gg0.Backpacking;
                break;
            case 2:
                gg0Var = gg0.BikingTouring;
                break;
            case 3:
                gg0Var = gg0.Birding;
                break;
            case 4:
                gg0Var = gg0.Camping;
                break;
            case 5:
                gg0Var = gg0.SkiingCross;
                break;
            case 6:
                gg0Var = gg0.Fishing;
                break;
            case 7:
                gg0Var = gg0.Hiking;
                break;
            case 8:
                gg0Var = gg0.Horseback;
                break;
            case 9:
                gg0Var = gg0.BikingMtn;
                break;
            case 10:
                gg0Var = gg0.Ohv;
                break;
            case 11:
                gg0Var = gg0.PaddleSports;
                break;
            case 12:
                gg0Var = gg0.BikingRoad;
                break;
            case 13:
                gg0Var = gg0.RockClimbing;
                break;
            case 14:
                gg0Var = gg0.Running;
                break;
            case 15:
                gg0Var = gg0.RunningTrail;
                break;
            case 16:
                gg0Var = gg0.ScenicDriving;
                break;
            case 17:
                gg0Var = gg0.Skiing;
                break;
            case 18:
                gg0Var = gg0.Snowshoeing;
                break;
            case 19:
                gg0Var = gg0.ViaFerrata;
                break;
            case 20:
                gg0Var = gg0.Walking;
                break;
            case 21:
                gg0Var = gg0.Unknown;
                break;
            default:
                k530.a();
                return;
        }
        this.t.c(new k57(gg0Var));
    }

    @Override // defpackage.lf7
    public final void q3(gl7 gl7Var) {
        ln1.f0(a930.G(this), null, null, new ym7((Object) this, (Object) gl7Var, (Continuation) null, (byte) 6), 3);
    }

    @Override // defpackage.lf7
    public final void q4() {
        T2();
    }

    @Override // defpackage.qt20
    public final void q6(long j) {
        Object next;
        Iterator it = this.f.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            vie vieVar = h50Var.k.b;
            vieVar.getClass();
            G6(this, vieVar, null, null, 6);
            b6();
            S4();
            z7();
        }
    }

    public final void q7(fcv fcvVar) {
        Integer num = ((bfl) this.N.o.getValue()).g;
        if (num != null) {
            int iIntValue = num.intValue();
            br7 br7Var = (br7) this.V.getValue();
            ln1.f0(a930.G(this), this.y, null, new gp7(this, fcvVar, iIntValue, br7Var, null, (byte) 0), 2);
        }
    }

    @Override // defpackage.lf7
    public final void r5() {
        this.r.f(jg7.DragHandle);
    }

    @Override // defpackage.lf7
    public final void r6(List list) {
        jg7 jg7Var;
        boolean zBooleanValue = ((Boolean) this.G1.getValue()).booleanValue();
        boolean z = list.size() > 2;
        boolean zIsEmpty = Z6().a.b.isEmpty();
        if (zBooleanValue && zIsEmpty && !z) {
            jg7Var = jg7.SmartDrawAddFirstRouteHandle;
        } else if (zBooleanValue && zIsEmpty && z) {
            jg7Var = jg7.SmartDrawAddFirstPath;
        } else if (zBooleanValue && !z) {
            jg7Var = jg7.SmartDrawTapToAddRouteHandle;
        } else if (zBooleanValue) {
            jg7Var = jg7.SmartDrawAddPathToRoute;
        } else if (zIsEmpty && !z) {
            jg7Var = jg7.FreeDrawAddFirstRouteHandle;
        } else if (zIsEmpty && z) {
            jg7Var = jg7.FreeDrawAddFirstPath;
        } else {
            jg7Var = !z ? jg7.FreeDrawTapToAddRouteHandle : jg7.FreeDrawAddPathToRoute;
        }
        jg7 jg7Var2 = jg7Var;
        j7(this, null, jg7Var2, new hp7(this, jg7Var2, z, zBooleanValue, list, null), 1);
    }

    public final void r7(boolean z) {
        if (cd2.D((br7) this.V.getValue())) {
            j7(this, null, null, new vm7(this, z, null, (byte) 2), 3);
        }
    }

    @Override // defpackage.lf7
    public final void s0(long j) {
        sp0 sp0Var = sp0.Photos;
        this.t.c(new hnq(Long.valueOf(j), qp0.CustomRoute, sp0Var));
        dl20 dl20Var = this.h;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        yl7 yl7Var = yl7.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(yl7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) yl7Var, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.qt20
    public final void s1(long j) {
        Object value;
        my0 my0Var = my0.OverflowMenu;
        n640 n640Var = this.C;
        n640Var.getClass();
        my0Var.getClass();
        e6x e6xVar = (e6x) n640Var.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new tf7(j, my0Var)));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Code duplicated, block: B:95:0x023a  */
    /* JADX WARN: Code duplicated, block: B:97:0x023e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0245  */
    public final Object s7(laz lazVar, long j, yk6 yk6Var) throws Throwable {
        lp7 lp7Var;
        lvw lvwVar;
        String str;
        long j2;
        laz lazVar2;
        lvw lvwVar2;
        lvw lvwVar3;
        lvw lvwVar4;
        lvw lvwVar5;
        ofy ofyVar;
        eaz eazVar;
        ruw ruwVar;
        blu bluVar;
        int i;
        long j3;
        Object wl7Var;
        Long lValueOf;
        qxa qxaVar;
        laz lazVar3 = lazVar;
        if (yk6Var instanceof lp7) {
            lp7Var = (lp7) yk6Var;
            int i2 = lp7Var.o;
            if ((i2 & Level.ALL_INT) != 0) {
                lp7Var.o = i2 - Level.ALL_INT;
            } else {
                lp7Var = new lp7(this, yk6Var);
            }
        } else {
            lp7Var = new lp7(this, yk6Var);
        }
        Object obj = lp7Var.m;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = lp7Var.o;
        wu7 wu7Var = this.s;
        boolean z = true;
        Continuation continuation = null;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                ofy ofyVar2 = lazVar3.a;
                eaz eazVar2 = lazVar3.b;
                ruw ruwVar2 = new ruw("customRoute_sync", lazVar3.c);
                lvwVar = new lvw(ofyVar2, eazVar2, ruwVar2);
                phd.r("customRoute_sync", lazVar3.a.o(), eazVar2, ruwVar2);
                try {
                    lp7Var.h = lazVar3;
                    lp7Var.i = lazVar3;
                    lp7Var.j = "customRoute_sync";
                    lp7Var.k = lvwVar;
                    j2 = j;
                    lp7Var.l = j2;
                    lp7Var.o = 1;
                    Object objM = p45.m(((jv7) wu7Var).e.a.t(p2y.CustomRouteSaved), lp7Var);
                    if (objM != obj2) {
                        objM = Unit.a;
                    }
                    if (objM != obj2) {
                        objM = Unit.a;
                    }
                    if (objM != obj2) {
                        laz lazVar4 = lazVar3;
                        str = "customRoute_sync";
                        lazVar2 = lazVar4;
                        lvwVar2 = lvwVar;
                        lvwVar4 = lazVar4;
                    }
                    return obj2;
                } catch (Throwable th) {
                    th = th;
                    str = "customRoute_sync";
                    lvwVar3 = lazVar3;
                    phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar.c);
                    throw th;
                }
            }
            if (i3 == 1) {
                j2 = lp7Var.l;
                lvwVar2 = lp7Var.k;
                str = lp7Var.j;
                lvwVar4 = (lvw) lp7Var.i;
                laz lazVar5 = lp7Var.h;
                try {
                    hzg.W(obj);
                    lvwVar4 = lvwVar4;
                    lazVar2 = lazVar5;
                } catch (Throwable th2) {
                    th = th2;
                    lvwVar = lvwVar2;
                    lvwVar3 = lvwVar4;
                    phd.l(str, str, lvwVar3.a.o(), lvwVar3.b, lvwVar.c);
                    throw th;
                }
            } else {
                if (i3 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = lp7Var.l;
                bluVar = (blu) lp7Var.i;
                hzg.W(obj);
            }
            this.s2 = false;
            dl20 dl20Var = this.h;
            dl20Var.getClass();
            if (this.t2 == mg0.Navigator) {
                wl7Var = new cm7(j3);
            } else {
                if (bluVar != null) {
                    lValueOf = Long.valueOf(bluVar.a);
                } else {
                    lValueOf = null;
                }
                wl7Var = new wl7(j3, lValueOf);
            }
            qxaVar = dl20Var.c;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(wl7Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, wl7Var, continuation, (byte) 29), 3);
            return Unit.a;
            b40 b40VarS = ((v78) ((jv7) wu7Var).d).s(j2, true);
            if (b40VarS == null) {
                z = true;
                bluVar = null;
            } else {
                if (b40VarS.getRemoteId() <= 0) {
                    b40VarS = null;
                }
                if (b40VarS != null) {
                    b40 b40Var = b40VarS;
                    long remoteId = b40Var.getRemoteId();
                    cck mapSummaryStats = b40Var.getMapSummaryStats();
                    bluVar = new blu(remoteId, mapSummaryStats != null ? mapSummaryStats.getDuration() : null);
                } else {
                    z = true;
                    bluVar = null;
                }
            }
            phd.k("customRoute_loadSavedMap", ofyVar.o(), eazVar, ruwVar);
            this.r.c(jg7.EditorSaveRoute);
            tfg tfgVar = ((bfl) this.N.o.getValue()).a;
            int size = this.f.e().b.size();
            tfgVar.getClass();
            xe7 xe7Var = this.d;
            xe7Var.getClass();
            gg0 gg0Var = gg0.Hiking;
            Long lValueOf2 = bluVar != null ? Long.valueOf(bluVar.a) : null;
            String str2 = ((se7) xe7Var.g).b;
            Long lValueOf3 = Long.valueOf(str2 != null ? str2.length() : 0L);
            t1u t1uVarF = xe7Var.f();
            Long lValueOf4 = t1uVarF != null ? Long.valueOf((long) t1uVarF.b) : null;
            Long l = bluVar != null ? bluVar.b : null;
            Boolean boolValueOf = Boolean.valueOf(!((se7) xe7Var.g).a.equals((String) xe7Var.m));
            String str3 = ((se7) xe7Var.g).b;
            Boolean boolValueOf2 = Boolean.valueOf(!((str3 == null || StringsKt.T(str3)) ? z : false));
            t1u t1uVarF2 = xe7Var.f();
            Long lValueOf5 = t1uVarF2 != null ? Long.valueOf((long) t1uVarF2.f) : null;
            tfg tfgVar2 = tfgVar;
            if ((tfgVar2 instanceof Collection) && tfgVar2.isEmpty()) {
                i = 0;
            } else {
                Iterator<E> it = tfgVar2.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((r0u) it.next()).g && (i = i + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            es7 es7Var = new es7(gg0Var, lValueOf2, lValueOf3, lValueOf4, l, boolValueOf, boolValueOf2, lValueOf5, Long.valueOf(i), Long.valueOf(tfgVar.size()), Long.valueOf(size));
            i77 i77Var = this.t;
            i77Var.getClass();
            i77Var.c(es7Var);
            lp7Var.h = null;
            lp7Var.i = bluVar;
            lp7Var.j = null;
            lp7Var.k = null;
            lp7Var.l = j2;
            lp7Var.o = 2;
            if (this.D.k(lp7Var) != obj2) {
                j3 = j2;
                this.s2 = false;
                dl20 dl20Var2 = this.h;
                dl20Var2.getClass();
                if (this.t2 == mg0.Navigator) {
                    wl7Var = new cm7(j3);
                } else {
                    if (bluVar != null) {
                        lValueOf = Long.valueOf(bluVar.a);
                    } else {
                        lValueOf = null;
                    }
                    wl7Var = new wl7(j3, lValueOf);
                }
                qxaVar = dl20Var2.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(wl7Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00((Object) dl20Var2, wl7Var, continuation, (byte) 29), 3);
                return Unit.a;
            }
            return obj2;
        } catch (Throwable th3) {
            phd.k("customRoute_loadSavedMap", ofyVar.o(), eazVar, lvwVar5.c);
            throw th3;
        }
        Unit unit = Unit.a;
        vfy vfyVarO = lvwVar4.a.o();
        eaz eazVar3 = lvwVar4.b;
        ruw ruwVar3 = lvwVar2.c;
        str.getClass();
        vfyVarO.y(eazVar3, ruwVar3, new hvw(str));
        ofyVar = lazVar2.a;
        eazVar = lazVar2.b;
        ruwVar = new ruw("customRoute_loadSavedMap", lazVar2.c);
        lvwVar5 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("customRoute_loadSavedMap", ofyVar.o(), eazVar, ruwVar);
    }

    @Override // defpackage.lf7
    public final void t() {
        y1x y1xVar = this.k2;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        X6();
        e7();
    }

    @Override // defpackage.lf7
    public final void t0(f7w f7wVar) {
        this.A.z(f7wVar);
    }

    @Override // defpackage.zq1
    public final void t1(int i, int i2) {
        this.l.t1(i, i2);
    }

    @Override // defpackage.zq1
    public final void t2() {
        this.l.t2();
    }

    @Override // defpackage.nr20
    public final void t5(long j, String str) {
        this.f.z6(j, str);
    }

    public final void t7(fcv fcvVar) {
        Integer num = ((bfl) this.N.o.getValue()).g;
        if (num != null) {
            int iIntValue = num.intValue();
            br7 br7Var = (br7) this.V.getValue();
            ln1.f0(a930.G(this), this.y, null, new gp7(this, fcvVar, iIntValue, br7Var, null, (byte) 1), 2);
        }
    }

    @Override // defpackage.lf7
    public final void u0() {
        this.C.r();
    }

    @Override // defpackage.lv20
    public final h50 u5(long j, vie vieVar) {
        return this.f.u5(j, vieVar);
    }

    public final String u7(String str) {
        spu spuVar = this.q;
        spuVar.getClass();
        String str2 = (String) spuVar.b.h("custom_route_verified_route_title_prefix_key");
        if (str2 == null) {
            str2 = "";
        }
        return StringsKt.T(str2) ? str : d6e.B(str2, ServerSentEventKt.SPACE, str);
    }

    @Override // defpackage.lf7
    public final void v0() {
        Object value;
        d7();
        this.H.a();
        S4();
        O6();
        e6x e6xVar = this.y1;
        if (Intrinsics.f(e6xVar.getValue(), lur.a)) {
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, jur.a));
        }
    }

    @Override // defpackage.pbu
    public final void v4(gbu gbuVar) {
        this.o.v4(gbuVar);
    }

    @Override // defpackage.lf7
    public final void v5(String str) {
        Object value;
        Object objA;
        e6x e6xVar = (e6x) this.S.d;
        do {
            value = e6xVar.getValue();
            objA = (ccv) value;
            if (objA instanceof acv) {
                objA = acv.a((acv) objA, str, null, null, 61);
            }
        } while (!e6xVar.k(value, objA));
    }

    @Override // defpackage.lf7
    public final void v6() {
        ln1.f0(a930.G(this), null, null, new fp7(this, null), 3);
    }

    public final r0u v7() {
        bfl bflVar = (bfl) this.N.o.getValue();
        r0u r0uVar = bflVar.f;
        if (r0uVar != null) {
            return r0uVar;
        }
        r0u r0uVar2 = null;
        Object obj = null;
        if (!bflVar.e) {
            bflVar = null;
        }
        if (bflVar != null) {
            tfg tfgVar = bflVar.c;
            for (Object obj2 : tfgVar.b) {
                r0u r0uVar3 = (r0u) obj2;
                this.F.getClass();
                r0uVar3.getClass();
                if (u1b.b(r0uVar3).size() > 1) {
                    obj = obj2;
                    break;
                }
            }
            r0uVar2 = (r0u) obj;
            if (r0uVar2 == null) {
                return (r0u) CollectionsKt.firstOrNull(tfgVar);
            }
        }
        return r0uVar2;
    }

    @Override // defpackage.zq1
    public final void w1() {
        this.l.w1();
    }

    @Override // defpackage.lf7
    public final void w5(long j, my0 my0Var) {
        Continuation continuation;
        Object next;
        Object next2;
        my0Var.getClass();
        jv20 jv20Var = this.f;
        qv20 qv20Var = (qv20) jv20Var.e.b.getValue();
        Iterator it = qv20Var.b.b.iterator();
        do {
            continuation = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        qu20 qu20VarB = qv20Var.b(j);
        if (qu20VarB == qu20.Map) {
            this.u.a(new ar7(new rl7(this, qv20Var, (byte) 1)));
        }
        this.C.r();
        z7();
        Iterator it2 = qv20Var.e.b.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!d50.b(((h50) next2).b, j));
        h50 h50Var2 = (h50) next2;
        h50 h50VarM0 = jv20Var.m0(j);
        if (h50VarM0 != null) {
            h50Var2 = h50VarM0;
        }
        if (h50Var2 != null) {
            G0(qv20Var, h50Var2, gy0.CustomRoutes, my0Var);
        }
        if (qu20VarB == qu20.UserGlobal) {
            ln1.f0(a930.G(this), this.y, null, new t36((Object) h50VarM0, (Object) h50Var, (Object) this, continuation, (byte) 9), 2);
        }
        l7(this, Y6(), eg0.WaypointDeleted, null, false, 12);
    }

    public final void w7(j5u j5uVar, boolean z) {
        e6x e6xVar;
        Object value;
        List list = j5uVar.a;
        List list2 = j5uVar.d;
        br7 br7Var = j5uVar.e;
        ArrayList arrayListS0 = CollectionsKt.s0(list, j5uVar.b);
        at7 at7Var = this.N;
        at7Var.v(arrayListS0);
        at7Var.w(j5uVar.c);
        do {
            e6xVar = this.V;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, br7Var));
        O7(list2, false);
        at7Var.i(br7Var.a, list2);
        L7(j5uVar.f);
        V6();
        if (z) {
            P7();
        }
    }

    @Override // defpackage.aoh
    public final void x1() {
        this.k.x1();
    }

    @Override // defpackage.lf7
    public final void x2() {
        tfg tfgVarC0;
        at7 at7Var = this.N;
        bfl bflVar = (bfl) at7Var.o.getValue();
        tfg tfgVar = bflVar.a;
        tfgVar.getClass();
        hys hysVar = this.S;
        hysVar.getClass();
        ArrayList arrayList = new ArrayList(tfgVar);
        ccv ccvVar = (ccv) ((e6x) hysVar.d).getValue();
        if (ccvVar instanceof acv) {
            Iterator it = tfgVar.b.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (q0u.b(((r0u) it.next()).a, ((acv) ccvVar).a)) {
                    break;
                } else {
                    i++;
                }
            }
            r0u r0uVar = (r0u) CollectionsKt.W(i, tfgVar);
            tfgVarC0 = null;
            if (r0uVar != null) {
                acv acvVar = (acv) ccvVar;
                String str = acvVar.b;
                String str2 = (StringsKt.T(str) || str.equals(acvVar.c)) ? null : str;
                String str3 = acvVar.d;
                arrayList.set(i, r0u.a(r0uVar, str2, StringsKt.T(str3) ? null : str3, null, acvVar.e, false, false, null, 361));
                tfgVarC0 = isg.c0(arrayList);
            }
        } else {
            tfgVarC0 = isg.c0(arrayList);
        }
        if (tfgVarC0 == null) {
            return;
        }
        if (!tfgVarC0.equals(bflVar.a)) {
            this.s2 = true;
        }
        at7Var.v(tfgVarC0);
        z7();
        this.d.v(bflVar.b, tfgVarC0);
    }

    @Override // defpackage.pbu
    public final c6x x4() {
        return this.o.x4();
    }

    @Override // defpackage.lf7
    public final void x5(long j) {
        ln1.f0(a930.G(this), null, null, new np7(this, j, (br7) this.V.getValue(), null, (byte) 0), 3);
    }

    @Override // defpackage.st20
    public final c6x x6() {
        return this.g.d;
    }

    public final void x7(int i) {
        while (true) {
            e6x e6xVar = this.V;
            Object value = e6xVar.getValue();
            int i2 = i;
            if (e6xVar.k(value, br7.a((br7) value, null, i2, null, false, false, 29))) {
                return;
            } else {
                i = i2;
            }
        }
    }

    @Override // defpackage.lv20
    public final void y1(long j, or20 or20Var) {
        or20Var.getClass();
        this.f.y1(j, or20Var);
    }

    @Override // defpackage.lf7
    public final void y4(n5u n5uVar) {
        n5uVar.getClass();
        l5u l5uVar = l5u.a;
        if (n5uVar.equals(l5uVar)) {
            S6();
            this.t.d(l5uVar);
        } else if (n5uVar.equals(m5u.a) || n5uVar.equals(k5u.a)) {
            J7();
        } else {
            k530.a();
        }
    }

    @Override // defpackage.lf7
    public final void y5() {
        String str = ((se7) this.d.g).a;
        if ((this.r2 instanceof xh7) && str.equals(this.q2)) {
            this.r2 = yh7.g;
            A7();
        } else {
            ln1.f0(a930.G(this), this.y, null, new vc1(this, null, (byte) 2), 2);
        }
    }

    public final r0u y7(long j) {
        Object next;
        e6x e6xVar;
        Object value;
        at7 at7Var = this.N;
        bfl bflVar = (bfl) at7Var.o.getValue();
        Iterator it = bflVar.c.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!q0u.b(((r0u) next).a, j));
        r0u r0uVar = (r0u) next;
        if (r0uVar == null) {
            return null;
        }
        long j2 = r0uVar.a;
        at7Var.w(new q0u(j2));
        this.F.getClass();
        br7 br7VarD = u1b.d(r0uVar);
        List list = r0uVar.d;
        do {
            e6xVar = this.V;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, br7VarD));
        at7Var.i(br7VarD.a, list);
        O7(list, false);
        q0u q0uVar = new q0u(j2);
        tfg tfgVar = bflVar.c;
        tfgVar.getClass();
        this.d.v(q0uVar, tfgVar);
        this.A.z(f7w.Collapsed);
        return r0uVar;
    }

    @Override // defpackage.lv20
    public final void z6(long j, String str) {
        this.f.z6(j, str);
    }

    public final void z7() {
        this.d.s(ij7.a);
    }
}
