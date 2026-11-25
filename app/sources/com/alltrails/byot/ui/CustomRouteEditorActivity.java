package com.alltrails.byot.ui;

import android.os.Build;
import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import defpackage.a930;
import defpackage.aqu;
import defpackage.b97;
import defpackage.c8d;
import defpackage.ced;
import defpackage.cn1;
import defpackage.dm;
import defpackage.doj;
import defpackage.dol;
import defpackage.dy9;
import defpackage.e2v;
import defpackage.e78;
import defpackage.el20;
import defpackage.f3y;
import defpackage.f6s;
import defpackage.f7k;
import defpackage.ftu;
import defpackage.g0k;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gb7;
import defpackage.gh5;
import defpackage.h4o;
import defpackage.h7z;
import defpackage.he7;
import defpackage.hk3;
import defpackage.ie7;
import defpackage.ik5;
import defpackage.ipl;
import defpackage.jd7;
import defpackage.jk5;
import defpackage.jy9;
import defpackage.jz4;
import defpackage.k7i;
import defpackage.kd7;
import defpackage.kl0;
import defpackage.ku5;
import defpackage.l4k;
import defpackage.l7l;
import defpackage.ln1;
import defpackage.lpe;
import defpackage.m4k;
import defpackage.md7;
import defpackage.mk1;
import defpackage.mok;
import defpackage.myh;
import defpackage.nb4;
import defpackage.noh;
import defpackage.o6v;
import defpackage.o7l;
import defpackage.od7;
import defpackage.ofy;
import defpackage.ooh;
import defpackage.or;
import defpackage.poh;
import defpackage.q2j;
import defpackage.q2q;
import defpackage.qac;
import defpackage.qk5;
import defpackage.qlo;
import defpackage.r07;
import defpackage.rd7;
import defpackage.rj3;
import defpackage.rjk;
import defpackage.rk5;
import defpackage.s36;
import defpackage.sxt;
import defpackage.szr;
import defpackage.t7k;
import defpackage.td7;
import defpackage.tl7;
import defpackage.tos;
import defpackage.txt;
import defpackage.uad;
import defpackage.un8;
import defpackage.uos;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.uwm;
import defpackage.uxt;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vd9;
import defpackage.vlf;
import defpackage.vuh;
import defpackage.w8b;
import defpackage.waj;
import defpackage.wce;
import defpackage.wvh;
import defpackage.ycd;
import defpackage.yj;
import defpackage.yjx;
import defpackage.yko;
import defpackage.ymg;
import defpackage.yq7;
import defpackage.zd7;
import defpackage.zd8;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class CustomRouteEditorActivity extends mk1 implements m4k {
    public static final /* synthetic */ int z = 0;
    public aqu c;
    public el20 d;
    public lpe e;
    public zd8 f;
    public ipl g;
    public wvh h;
    public yko i;
    public l j;
    public ofy k;
    public t7k l;
    public ymg m;
    public qac n;
    public String o;
    public final g7 p;
    public final g7 q;
    public final LinkedHashMap r;
    public final v2y s;
    public final yj t;
    public final v2y u;
    public final v2y v;
    public final g7 w;
    public final g7 x;
    public dol y;

    public CustomRouteEditorActivity() {
        byte b = 0;
        jd7 jd7Var = new jd7(this, b);
        uos uosVar = tos.a;
        byte b2 = 2;
        this.p = new g7(uosVar.b(f7k.class), new ie7(this, b2), jd7Var, new ie7(this, (byte) 3));
        byte b3 = 4;
        byte b4 = 5;
        this.q = new g7(uosVar.b(g0k.class), new ie7(this, b3), new jd7(this, b2), new ie7(this, b4));
        qlo.Companion.getClass();
        List list = qlo.f;
        int iA = rjk.a(jz4.q(10, list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list) {
            linkedHashMap.put(obj, q2j.T(this, new nb4((Object) this, obj, (byte) 22)));
        }
        this.r = linkedHashMap;
        this.s = myh.b(new jd7(this, b3));
        this.t = q2j.T(this, new kd7(this, b2));
        this.u = myh.b(new he7(this, this, b));
        byte b5 = 1;
        this.v = myh.b(new he7(this, this, b5));
        jd7 jd7Var2 = new jd7(this, b4);
        uos uosVar2 = tos.a;
        byte b6 = 6;
        this.w = new g7(uosVar2.b(e2v.class), new ie7(this, b6), jd7Var2, new ie7(this, (byte) 7));
        this.x = new g7(uosVar2.b(o6v.class), new ie7(this, b), new jd7(this, b6), new ie7(this, b5));
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        u().J4(new c8d(str, kl0.CustomRoute));
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 21;
        byte b2 = 1;
        dy9.b(this, new f3y(0, 0, 0, new ftu(b)), 1);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        ut3.w0(this);
        super.onCreate(bundle);
        h4o onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.getClass();
        byte b3 = 3;
        byte b4 = 2;
        szr.f(onBackPressedDispatcher, this, new kd7(this, b3), 2);
        Continuation continuation = null;
        ComposeView composeView = new ComposeView(this, null, 6);
        composeView.setViewCompositionStrategy(vlf.w);
        composeView.setContent(new gh5(true, -954919346, new r07(this, b4)));
        setContentView(composeView);
        yq7 yq7VarV = v();
        String string = getString(R.string.custom_routes_default_route_name);
        string.getClass();
        yq7VarV.getClass();
        yq7VarV.q2 = string;
        yq7VarV.d.u(string, null, true);
        uq50.O(new zd7(v().h.e, this, (byte) 0), vbh.B(getLifecycle()));
        uq50.O(new zd7(v().N1, this, (byte) 1), vbh.B(getLifecycle()));
        g1s g1sVar = v().L1;
        un8 un8Var = new un8(this);
        w8b w8bVar = v().Z1;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation2 = null;
        ln1.f0(vbh.B(getLifecycle()), null, null, new td7(un8Var, k7iVar, w8bVar, continuation2, this, (byte) 2), 3);
        uq50.O(new ced(new ku5(u().c.a, b4), new rd7(this, null), b4), vbh.B(getLifecycle()));
        uq50.O(new ced(new dm(new ku5(u().c.a, b3), (byte) 7), new or(this, continuation, b), b4), vbh.B(getLifecycle()));
        ln1.f0(vbh.B(getLifecycle()), null, null, new td7(new un8(this), k7iVar, ((o6v) this.x.getValue()).l, continuation2, this, (byte) 1), 3);
        un8 un8Var2 = new un8(this);
        ln1.f0(vbh.B(getLifecycle()), null, null, new td7(un8Var2, k7iVar, ((f7k) this.p.getValue()).g, continuation2, this, (byte) 0), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new s36(un8Var2, k7iVar, (ycd) cn1.i(((g0k) this.q.getValue()).e), continuation2, (Object) this, (byte) 5), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new od7(b2, this, continuation), 3);
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (isFinishing()) {
            return;
        }
        yq7 yq7VarV = v();
        yq7VarV.getClass();
        ln1.f0(a930.G(yq7VarV), yq7VarV.y, null, new tl7(yq7VarV, null, (byte) 14), 2);
    }

    public final void s(poh pohVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-319981287);
        int i2 = (wceVar.h(pohVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (pohVar instanceof noh) {
            wceVar.F0(1735633853);
            wceVar.w(false);
        } else {
            if (!(pohVar instanceof ooh)) {
                throw yjx.p(wceVar, 1735631952, false);
            }
            wceVar.F0(-2029848182);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ooh oohVar = (ooh) pohVar;
            yq7 yq7VarV = v();
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new jd7(this, (byte) 3);
                wceVar.R0(objO0);
            }
            uwm.m(oohVar, yq7VarV, (Function0) objO0, null, wceVar, i2 & 14);
            if (oohVar.d) {
                wceVar.F0(798820818);
                doj.r(wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(798897698);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, pohVar, i, (byte) 25);
        }
    }

    public final void t(uxt uxtVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1874177767);
        int i2 = (wceVar.h(uxtVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        int i3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (uxtVar != null) {
                if (uxtVar instanceof sxt) {
                    wceVar.F0(1493542027);
                    wceVar.w(false);
                } else if (uxtVar instanceof txt) {
                    wceVar.F0(1493544653);
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new b97((byte) 11);
                        wceVar.R0(objO0);
                    }
                    waj.x((Function0) objO0, new vd9(39, i3), false, szr.K(1612281979, wceVar, new md7(uxtVar, this)), wceVar, 3126, 4);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 1493540354, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new md7(this, uxtVar, i);
        }
    }

    public final uad u() {
        return (uad) this.u.getValue();
    }

    public final yq7 v() {
        return (yq7) this.v.getValue();
    }

    public final void w(MapOptionsArgs.InitialTab initialTab) {
        v().l.a();
        l lVar = this.j;
        if (lVar == null) {
            Intrinsics.l("showMapOptionsBottomSheetDialog");
            throw null;
        }
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        ((m) lVar).a(supportFragmentManager, -1L, v(), null, ((l4k) u().h.e.getValue()).a.getLayerUid(), false, false, v().u2 instanceof gb7 ? MapPageContext.EditCustomMap : MapPageContext.CreateCustomMap, true, initialTab, true);
    }
}
