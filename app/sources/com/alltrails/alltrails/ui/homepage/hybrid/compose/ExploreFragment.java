package com.alltrails.alltrails.ui.homepage.hybrid.compose;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.b;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivityDependencyListenerNotAvailableException;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.homepage.hybrid.ExploreOfflineDialog;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.a01;
import defpackage.a21;
import defpackage.a4y;
import defpackage.a930;
import defpackage.acb;
import defpackage.al6;
import defpackage.b6a;
import defpackage.b6x;
import defpackage.b7a;
import defpackage.bl20;
import defpackage.c6a;
import defpackage.c8d;
import defpackage.ccb;
import defpackage.cd2;
import defpackage.ced;
import defpackage.cgu;
import defpackage.cn1;
import defpackage.cz7;
import defpackage.dcb;
import defpackage.dgh;
import defpackage.dm;
import defpackage.e1i;
import defpackage.e6x;
import defpackage.e78;
import defpackage.ehb;
import defpackage.ekb;
import defpackage.es0;
import defpackage.f2i;
import defpackage.f32;
import defpackage.f6s;
import defpackage.f7k;
import defpackage.f7w;
import defpackage.ftg;
import defpackage.fu;
import defpackage.g0k;
import defpackage.g1s;
import defpackage.g43;
import defpackage.g7;
import defpackage.g830;
import defpackage.ga;
import defpackage.gb1;
import defpackage.gl;
import defpackage.go3;
import defpackage.gsn;
import defpackage.gv5;
import defpackage.gw;
import defpackage.h1i;
import defpackage.h4v;
import defpackage.hdb;
import defpackage.hjb;
import defpackage.hv5;
import defpackage.hvb;
import defpackage.hvo;
import defpackage.hxf;
import defpackage.i43;
import defpackage.idb;
import defpackage.im3;
import defpackage.isg;
import defpackage.j39;
import defpackage.j740;
import defpackage.jk;
import defpackage.jz4;
import defpackage.k0;
import defpackage.k530;
import defpackage.k7i;
import defpackage.k7w;
import defpackage.kbb;
import defpackage.khl;
import defpackage.kl0;
import defpackage.ku5;
import defpackage.l07;
import defpackage.l6k;
import defpackage.l8i;
import defpackage.lk6;
import defpackage.lm5;
import defpackage.ln1;
import defpackage.luv;
import defpackage.lxm;
import defpackage.m230;
import defpackage.m4k;
import defpackage.m4w;
import defpackage.mb;
import defpackage.myh;
import defpackage.nbb;
import defpackage.nfd;
import defpackage.nn1;
import defpackage.nv5;
import defpackage.o41;
import defpackage.ogb;
import defpackage.oh4;
import defpackage.oi5;
import defpackage.oo3;
import defpackage.or;
import defpackage.ov5;
import defpackage.p45;
import defpackage.p530;
import defpackage.pfj;
import defpackage.pk5;
import defpackage.plo;
import defpackage.pqw;
import defpackage.psy;
import defpackage.pub;
import defpackage.q2j;
import defpackage.q3c;
import defpackage.q5z;
import defpackage.qcb;
import defpackage.qcm;
import defpackage.qin;
import defpackage.qk5;
import defpackage.qkb;
import defpackage.qlo;
import defpackage.qz;
import defpackage.r3c;
import defpackage.rjk;
import defpackage.rk5;
import defpackage.rt60;
import defpackage.s0f;
import defpackage.s36;
import defpackage.s5w;
import defpackage.sgb;
import defpackage.spu;
import defpackage.swp;
import defpackage.szr;
import defpackage.t0c;
import defpackage.t5a;
import defpackage.tfb;
import defpackage.tfj;
import defpackage.tmw;
import defpackage.to6;
import defpackage.tos;
import defpackage.tvu;
import defpackage.twp;
import defpackage.u;
import defpackage.uad;
import defpackage.ueb;
import defpackage.ued;
import defpackage.ufe;
import defpackage.uhl;
import defpackage.un8;
import defpackage.uos;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v30;
import defpackage.v61;
import defpackage.v6b;
import defpackage.v8;
import defpackage.vbh;
import defpackage.vcb;
import defpackage.vlf;
import defpackage.vnh;
import defpackage.vzf;
import defpackage.w52;
import defpackage.w5x;
import defpackage.w7i;
import defpackage.w8b;
import defpackage.wce;
import defpackage.whb;
import defpackage.wn7;
import defpackage.wsy;
import defpackage.x5;
import defpackage.xbb;
import defpackage.xhb;
import defpackage.xvh;
import defpackage.y61;
import defpackage.ybb;
import defpackage.ycd;
import defpackage.yj;
import defpackage.z7b;
import defpackage.z7k;
import defpackage.zbb;
import defpackage.zif;
import defpackage.zu5;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0013²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/homepage/hybrid/compose/ExploreFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "Lm4k;", "Lh4v;", "<init>", "()V", "Lk7w;", "sheetViewState", "Lr3c;", "exploreViewState", "", "isPreviewInProgress", "Ls5w;", "sheetScopeState", "isLoadingState", "hasFinishedInitialLoad", "exploreMapReadyForTooltips", "Lwhb;", "exploreMapTooltipState", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExploreFragment extends ComposeFragment implements m4k, h4v {
    public static final /* synthetic */ dgh[] O = {new khl(ExploreFragment.class, "mapView", "getMapView()Lcom/mapbox/maps/MapView;", 0)};
    public final xvh A;
    public final xvh B;
    public final xvh C;
    public final xvh D;
    public final xvh E;
    public final e6x F;
    public final xvh G;
    public final xvh H;
    public final xvh I;
    public final xvh J;
    public final xvh K;
    public final xvh L;
    public final xvh M;
    public final xvh N;
    public cz7 b;
    public final g7 c;
    public final g7 d;
    public final g7 e;
    public final g7 f;
    public final g7 g;
    public final g7 h;
    public final g7 i;
    public final g7 j;
    public nbb k;
    public final g7 l;
    public final g7 m;
    public final g7 n;
    public final g7 o;
    public final g7 p;
    public final yj q;
    public final yj r;
    public final LinkedHashMap s;
    public final rt60 t;
    public final m4w u;
    public final xvh v;
    public final xvh w;
    public final xvh x;
    public final xvh y;
    public final xvh z;

    public ExploreFragment() {
        byte b = 17;
        acb acbVar = new acb(this, b);
        uos uosVar = tos.a;
        byte b2 = 7;
        this.c = new g7(uosVar.b(q3c.class), new hdb(this, b2), acbVar, new hdb(this, (byte) 11));
        this.d = new g7(uosVar.b(m230.class), new hdb(this, (byte) 12), new xbb(this, b2), new hdb(this, HttpConstants.CR));
        this.e = new g7(uosVar.b(g0k.class), new hdb(this, (byte) 14), new xbb(this, b), new hdb(this, (byte) 15));
        byte b3 = 0;
        byte b4 = 21;
        this.f = p45.z(this, uosVar.b(q5z.class), new idb(this, b3), new x5(this, this, b4));
        idb idbVar = new idb(this, b2);
        byte b5 = 16;
        this.g = new g7(uosVar.b(q5z.class), new hdb(this, b5), idbVar, new hdb(this, b));
        byte b6 = 1;
        byte b7 = 2;
        this.h = p45.z(this, uosVar.b(c.class), new idb(this, b6), new idb(this, b7));
        byte b8 = 3;
        byte b9 = 4;
        this.i = p45.z(this, uosVar.b(hvb.class), new idb(this, b8), new idb(this, b9));
        byte b10 = 5;
        byte b11 = 6;
        this.j = p45.z(this, uosVar.b(uad.class), new idb(this, b10), new idb(this, b11));
        this.l = new g7(uosVar.b(vzf.class), new hdb(this, b3), new xbb(this, (byte) 18), new hdb(this, b6));
        this.m = new g7(uosVar.b(hxf.class), new hdb(this, b7), new xbb(this, (byte) 19), new hdb(this, b8));
        this.n = new g7(uosVar.b(f7k.class), new hdb(this, b9), new xbb(this, (byte) 20), new hdb(this, b10));
        byte b12 = 8;
        this.o = new g7(uosVar.b(ekb.class), new hdb(this, b11), new xbb(this, b4), new hdb(this, b12));
        byte b13 = 10;
        this.p = new g7(uosVar.b(tmw.class), new hdb(this, (byte) 9), new xbb(this, (byte) 22), new hdb(this, b13));
        this.q = q2j.U(this, new ybb(this, b3));
        this.r = q2j.U(this, new ybb(this, b6));
        qlo.Companion.getClass();
        List list = qlo.f;
        int iA = rjk.a(jz4.q(10, list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list) {
            linkedHashMap.put(obj, q2j.U(this, new b6a(this, (qlo) obj, b13)));
        }
        this.s = linkedHashMap;
        this.t = e78.i(this).a(this, O[0]);
        this.u = cn1.c(1, 0, im3.DROP_OLDEST, 2);
        ccb ccbVar = new ccb(this, b7);
        f2i f2iVar = f2i.NONE;
        this.v = myh.a(f2iVar, ccbVar);
        this.w = myh.a(f2iVar, new ccb(this, b10));
        this.x = myh.a(f2iVar, new xbb(this, b3));
        this.y = myh.a(f2iVar, new xbb(this, b6));
        this.z = myh.a(f2iVar, new xbb(this, b7));
        this.A = myh.a(f2iVar, new xbb(this, b8));
        this.B = myh.a(f2iVar, new xbb(this, b9));
        this.C = myh.a(f2iVar, new xbb(this, b10));
        this.D = myh.a(f2iVar, new xbb(this, b11));
        this.E = myh.a(f2iVar, new xbb(this, b12));
        this.F = al6.O(sgb.a);
        this.G = myh.a(f2iVar, new xbb(this, (byte) 9));
        this.H = myh.a(f2iVar, new xbb(this, b13));
        this.I = myh.a(f2iVar, new xbb(this, (byte) 11));
        this.J = myh.a(f2iVar, new xbb(this, (byte) 12));
        this.K = myh.a(f2iVar, new xbb(this, HttpConstants.CR));
        this.L = myh.a(f2iVar, new xbb(this, (byte) 14));
        this.M = myh.a(f2iVar, new xbb(this, (byte) 15));
        this.N = myh.a(f2iVar, new xbb(this, b5));
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-681171638);
        byte b = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarU = hvo.u(V().h, wceVar, 0);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            lxm lxmVar = ((r3c) ut3.d0(W().d.d, wceVar, 0).getValue()).q;
            cd2.o(W(), (k7w) uhlVarU.getValue(), e1iVarA, wceVar, 0);
            wceVar.F0(-1770891121);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            WeakHashMap weakHashMap = p530.x;
            int iX0 = (int) j39Var.x0(uq50.j(wsy.a(wceVar).f, wceVar).d());
            wceVar.w(false);
            Integer numValueOf = Integer.valueOf(iX0);
            boolean zJ = wceVar.j(this) | wceVar.f(iX0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (zJ || objO0 == pk5Var) {
                objO0 = new go3(this, iX0, continuation, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, numValueOf, (Function2) objO0);
            uhl uhlVarD0 = ut3.d0(W().d.d, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(((f7k) this.n.getValue()).k, wceVar, 0);
            uhl uhlVarD2 = ut3.d0(V().n, wceVar, 0);
            uhl uhlVarT = hvo.t(W().o2, Boolean.TRUE, null, null, null, wceVar, 48, 14);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Boolean bool = (Boolean) uhlVarT.getValue();
            bool.getClass();
            boolean zH = wceVar.h(uhlVarT);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new lk6(uhlVarT, uhlVar, continuation, (byte) 1);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, bool, (Function2) objO2);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = pqw.b(new ga(this, uhlVarD2, uhlVar, (byte) 25));
                wceVar.R0(objO3);
            }
            w5x w5xVar = (w5x) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = pqw.b(new f32(this, uhlVarD1, uhlVarD0, w5xVar));
                wceVar.R0(objO4);
            }
            w5x w5xVar2 = (w5x) objO4;
            whb whbVar = (whb) w5xVar2.getValue();
            boolean zJ2 = wceVar.j(this);
            Object objO5 = wceVar.o0();
            if (zJ2 || objO5 == pk5Var) {
                objO5 = new dcb(this, w5xVar2, null);
                wceVar.R0(objO5);
            }
            isg.k(wceVar, whbVar, (Function2) objO5);
            c6a.a((t5a) U().I, null, szr.K(1029335425, wceVar, new mb(lxmVar, e1iVarA, this, uhlVarU, w5xVar2, HttpConstants.CR)), wceVar, 384, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbb(this, i);
        }
    }

    public final void T(boolean z) {
        Window window;
        Window window2;
        if (!z) {
            q activity = getActivity();
            if (activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            window.setNavigationBarColor(j740.y(R.attr.denaliColorBackgroundPrimary, contextRequireContext));
            return;
        }
        q activity2 = getActivity();
        if (activity2 == null || (window2 = activity2.getWindow()) == null) {
            return;
        }
        Context contextRequireContext2 = requireContext();
        contextRequireContext2.getClass();
        window2.setNavigationBarColor(j740.y(R.attr.denaliColorTransparent, contextRequireContext2));
        if (Build.VERSION.SDK_INT >= 29) {
            window2.setNavigationBarContrastEnforced(false);
        }
    }

    public final cz7 U() {
        cz7 cz7Var = this.b;
        if (cz7Var != null) {
            return cz7Var;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    public final hvb V() {
        return (hvb) this.i.getValue();
    }

    public final q3c W() {
        return (q3c) this.c.getValue();
    }

    public final uad X() {
        return (uad) this.j.getValue();
    }

    public final c Y() {
        return (c) this.h.getValue();
    }

    public final tfb Z() {
        return (tfb) this.z.getValue();
    }

    public final ogb a0() {
        return (ogb) this.w.getValue();
    }

    public final qin b0() {
        ehb ehbVarA;
        jk activity = getActivity();
        psy psyVar = activity instanceof psy ? (psy) activity : null;
        if (psyVar != null && (ehbVarA = psyVar.a()) != null) {
            return ehbVarA.a();
        }
        k530.l("tileDownloadStatusResourceProvider is required, but is null");
        return null;
    }

    public final qkb c0() {
        return (qkb) this.A.getValue();
    }

    public final es0 d0() {
        return ((s5w) V().n.b.getValue()).f == f7w.Expanded ? es0.ExploreListView : es0.ExploreMapView;
    }

    public final pub e0() {
        return (pub) this.B.getValue();
    }

    public final void f0(String str) {
        q3c q3cVarW = W();
        ln1.f0(a930.G(q3cVarW), null, null, new v6b((Object) q3cVarW, (Object) str, (Continuation) null, (byte) 23), 3);
    }

    public final void g0() {
        new ftg("ExploreOfflineDialog", this, new l07((byte) 16), new z7b(0, ExploreOfflineDialog.s, hjb.class, "newInstance", "newInstance()Lcom/alltrails/alltrails/ui/homepage/hybrid/ExploreOfflineDialog;", 0, (byte) 28), new b7a((byte) 21)).q();
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        ogb ogbVarA0 = a0();
        ogbVarA0.getClass();
        i43.Companion.getClass();
        if (g43.a(str) != null) {
            ogbVarA0.a.J4(new c8d(str, kl0.Explore));
        }
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        tfj.b(getTelemetry().a(), "ExploreFragment", "onCreate", null, 12);
        getLifecycle().a(W());
        getLifecycle().a((a4y) W().P1.getValue());
        getLifecycle().a(((f7k) this.n.getValue()).n);
        q3c q3cVarW = W();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        q3cVarW.z2 = displayMetrics.widthPixels / displayMetrics.density;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        q3c q3cVarW = W();
        q3cVarW.n.b(new xhb(System.currentTimeMillis() / 1000.0d, q3cVarW.d2, q3cVarW.e2));
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Float f;
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w52.t("android.permission.ACCESS_FINE_LOCATION", strArr)) {
            ((swp) ((twp) U().b)).h(strArr, iArr);
            boolean zB = ((swp) ((twp) U().b)).b();
            nbb nbbVar = this.k;
            Continuation continuation = null;
            if (!zB) {
                if (nbbVar != null) {
                    nbbVar.s = null;
                    nbbVar.v++;
                    nbbVar.B3();
                    return;
                }
                return;
            }
            if (nbbVar == null || (f = nbbVar.s) == null) {
                return;
            }
            float fFloatValue = f.floatValue();
            nbbVar.s = null;
            ln1.f0(a930.G(nbbVar), nbbVar.k, null, new kbb(nbbVar, fFloatValue, continuation, (byte) 0), 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        String string;
        super.onResume();
        vnh vnhVarD0 = ln1.D0(((g0k) this.e.getValue()).e.w(tvu.e), "MapHostUIEvent", null, null, new ybb(this, (byte) 7), 6);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner);
        Continuation continuation = null;
        ((l6k) U().w).a.m(null, -1L);
        ln1.f0(nn1.H(this), null, null, new or(this, continuation, (byte) 26), 3);
        qkb qkbVarC0 = c0();
        ln1.f0((to6) qkbVarC0.f.invoke(), null, null, new gw(qkbVarC0, continuation, (byte) 27), 3);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("RequestedOverlayTypeKey")) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("RequestedOverlayTypeKey");
            } else {
                arguments2 = null;
            }
            setArguments(arguments2);
            ueb uebVar = (ueb) this.x.getValue();
            uebVar.getClass();
            qlo.Companion.getClass();
            qlo qloVarA = plo.a(string);
            if (qloVarA != null) {
                ln1.f0((to6) uebVar.h.invoke(), null, null, new v6b((Object) uebVar, (Object) qloVarA, continuation, (byte) 11), 3);
            }
        }
        q3c q3cVarW = W();
        ln1.f0(a930.G(q3cVarW), null, null, new t0c(q3cVarW, continuation, (byte) 0), 3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        q3c q3cVarW = W();
        HomepageState homepageState = (HomepageState) q3cVarW.r2.b.getValue();
        tfj.b(q3cVarW.F, "ExploreViewModel", "saving HomepageState: " + homepageState, luv.b(pfj.a), 4);
        bundle.putParcelable("ArgSavedHomepageState", homepageState);
        Iterable iterable = (Iterable) q3cVarW.k2.getValue();
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((v30) it.next()).a));
        }
        bundle.putLongArray("ArgSavedViewedTrailIds", CollectionsKt.N0(arrayList));
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        hvb hvbVarV = V();
        spu spuVar = hvbVarV.d;
        f7w f7wVar = hvbVarV.m;
        if (f7wVar == null) {
            f7wVar = ((s5w) hvbVarV.n.b.getValue()).f;
        }
        spuVar.c(Integer.valueOf(f7wVar.ordinal()), "ArgRequestedSheetState");
        spuVar.c(Integer.valueOf(hvbVarV.U4().e), "ArgBottomControlsBottomPaddingPx");
        spuVar.c(Integer.valueOf(hvbVarV.U4().g), "ArgTopControlsTopPaddingPx");
        c cVarY = Y();
        tfj.b(cVarY.q, "HomepageHeaderViewModel", "Saving ExploreHeaderViewState: " + cVarY.U4(), luv.b(pfj.a), 4);
        cVarY.e.c(cVarY.U4(), "ArgSavedExploreHeaderViewState");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object value;
        view.getClass();
        super.onViewCreated(view, bundle);
        Continuation continuation = null;
        tfj.b(getTelemetry().a(), "ExploreFragment", "onViewCreated", null, 12);
        oh4 oh4VarC = ued.c(new w8b(new dm(new wn7(X().f.c, (byte) 18), (byte) 10), (byte) 1), new v8(continuation, (Object) this, (byte) 17));
        s0f s0fVar = (s0f) U().u;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        byte b = 3;
        w8b w8bVar = new w8b(oh4VarC, (byte) 3);
        ku5 ku5Var = new ku5(X().c.a, (byte) 16);
        q3c q3cVarW = W();
        hvb hvbVarV = V();
        g0k g0kVar = (g0k) this.e.getValue();
        un8 un8Var = new un8(viewLifecycleOwner);
        ycd ycdVarT = o41.t(w8bVar, 100L);
        k7i k7iVar = k7i.STARTED;
        Continuation continuation2 = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7iVar, ycdVarT, continuation2, (Object) s0fVar, (byte) 22), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7iVar, (ycd) ku5Var, continuation2, (Object) s0fVar, (byte) 23), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new a01(un8Var, k7iVar, (ycd) hvbVarV.n, continuation2, (Object) q3cVarW, (Object) s0fVar, (byte) 5), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new gl(un8Var, k7iVar, (ycd) cn1.i(g0kVar.e), continuation2, (Object) s0fVar, (byte) 24), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner2, viewLifecycleOwner2);
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new s36(un8VarC, k7iVar, new w8b(j740.v(new wn7(W().E2, (byte) 20)), (byte) 3), (Continuation) null, this, HttpConstants.CR), 3);
        U();
        q3c q3cVarW2 = W();
        hvb hvbVarV2 = V();
        Continuation continuation3 = null;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new gl(un8VarC, k7iVar, j740.v(ut3.f0(new qz(Y().d.d, (byte) 9), hvbVarV2.n, q3cVarW2.J2, q3cVarW2.v2, zu5.b)), continuation3, (Object) new ybb(this, (byte) 4), (byte) 18), 3);
        nv5 nv5Var = (nv5) U().v;
        q3c q3cVarW3 = W();
        hvb hvbVarV3 = V();
        c cVarY = Y();
        k0 k0Var = new k0(hvbVarV3.h, (byte) 14);
        g1s g1sVar = hvbVarV3.n;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new fu(un8VarC, k7iVar, j740.v(new nfd(k0Var, g1sVar, gv5.b)), continuation3, (Object) nv5Var, (Object) hvbVarV3, (bl20) cVarY, (byte) 4), 3);
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new fu(un8VarC, k7iVar, (ycd) ut3.g0(q3cVarW3.O2, new k0(q3cVarW3.r2, (byte) 15), g1sVar, hv5.b), continuation3, (Object) cVarY, (Object) nv5Var, (bl20) hvbVarV3, (byte) 5), 3);
        Continuation continuation4 = null;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new qcb(un8VarC, k7iVar, Y().c.e, continuation4, this, (byte) 0), 3);
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new qcb(un8VarC, k7iVar, ((f7k) this.n.getValue()).g, continuation4, this, (byte) 1), 3);
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) ((m230) this.d.getValue()).h, continuation4, (Object) this, (byte) 14), 3);
        U();
        w7i w7iVarB = vbh.B(getLifecycle());
        q3c q3cVarW4 = W();
        hvb hvbVarV4 = V();
        g1s g1sVar2 = q3cVarW4.B2;
        g1sVar2.getClass();
        byte b2 = HttpConstants.CR;
        uq50.O(new ced(new cgu(new qcm(g1sVar2, new gsn(b2), continuation, (byte) 24)), new ov5(hvbVarV4, continuation, (byte) 0), (byte) 2), w7iVarB);
        U();
        w7i w7iVarB2 = vbh.B(getLifecycle());
        q3c q3cVarW5 = W();
        pub pubVarE0 = e0();
        pubVarE0.getClass();
        uq50.O(new ced(j740.w(new qz(q3cVarW5.G1.e, (byte) 10), new oi5((byte) 1), j740.g), new y61(2, pubVarE0, pub.class, "setNullStateVisibility", "setNullStateVisibility(Lcom/alltrails/explore/ui/state/ExploreSheetContent$Results;)V", 4, (byte) 2), (byte) 2), w7iVarB2);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new s36(new un8(viewLifecycleOwner3), k7iVar, (ycd) X().i.d, (Continuation) null, (Object) this, (byte) 12), 3);
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) W().t2, (Continuation) null, this.v.getValue(), (byte) 15), 3);
        W().y2.l(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.get("IamTypeKey") != null) {
            q3c q3cVarW6 = W();
            boolean zT = kotlin.text.c.t(q3cVarW6.N.a.h(), "T-Mobile", true);
            b6x b6xVar = q3cVarW6.d;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((r3c) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value, r3c.m(q3cVarW6.U4(), null, null, null, null, false, null, null, false, false, null, null, null, null, false, false, null, true, zT, false, null, null, null, null, 33161215)));
        }
        tfb tfbVarZ = Z();
        gb1 gb1Var = new gb1(this, continuation, b);
        tfbVarZ.getClass();
        ln1.f0((to6) tfbVarZ.g.invoke(), null, null, new v6b((Object) tfbVarZ, (Object) gb1Var, continuation, b2), 3);
        getViewLifecycleOwner().getClass();
        q activity = getActivity();
        HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
        if (homepageActivity == null) {
            throw new HomepageActivityDependencyListenerNotAvailableException();
        }
        uq50.O(new ced(new qz(oo3.s(homepageActivity.G1), (byte) 22), new vcb((byte) 1, this, continuation), (byte) 2), vbh.B(getLifecycle()));
    }

    @Override // defpackage.m4k
    public final z7k x() {
        e6x e6xVar = X().e.c;
        q3c q3cVarW = W();
        ku5 ku5Var = new ku5(X().c.a, (byte) 17);
        g830 g830Var = q3cVarW.I;
        ufe ufeVar = ufe.b;
        g830Var.getClass();
        Continuation continuation = null;
        byte b = 5;
        Class<ogb> cls = ogb.class;
        return new z7k(new nfd(e6xVar, new nfd(j740.v(((zif) g830Var.a).a(ufeVar)), j740.v(ku5Var), new a21(q3cVarW, continuation, b)), new v61(3, continuation, b)), new z7b(0, a0(), cls, "on3dClick", "on3dClick()V", 0, (byte) 9), new z7b(0, a0(), cls, "on2dClick", "on2dClick()V", 0, (byte) 10));
    }
}
