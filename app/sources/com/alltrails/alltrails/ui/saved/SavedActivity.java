package com.alltrails.alltrails.ui.saved;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.model.MapIdentifier;
import defpackage.a23;
import defpackage.ahb;
import defpackage.b39;
import defpackage.baj;
import defpackage.bis;
import defpackage.btu;
import defpackage.cd2;
import defpackage.d810;
import defpackage.da2;
import defpackage.din;
import defpackage.dms;
import defpackage.dy9;
import defpackage.ect;
import defpackage.egt;
import defpackage.ehb;
import defpackage.el20;
import defpackage.epu;
import defpackage.f6s;
import defpackage.fct;
import defpackage.fmt;
import defpackage.fx7;
import defpackage.fzi;
import defpackage.g7;
import defpackage.gct;
import defpackage.hmu;
import defpackage.hvo;
import defpackage.imi;
import defpackage.imu;
import defpackage.ipl;
import defpackage.isg;
import defpackage.itl;
import defpackage.j4y;
import defpackage.jq6;
import defpackage.jwo;
import defpackage.k6o;
import defpackage.kzi;
import defpackage.lgt;
import defpackage.ln1;
import defpackage.lse;
import defpackage.m7i;
import defpackage.myh;
import defpackage.n4l;
import defpackage.nju;
import defpackage.nqu;
import defpackage.oju;
import defpackage.osu;
import defpackage.osy;
import defpackage.oul;
import defpackage.pju;
import defpackage.psy;
import defpackage.q5z;
import defpackage.qd0;
import defpackage.qhn;
import defpackage.qju;
import defpackage.qk5;
import defpackage.qzi;
import defpackage.r7s;
import defpackage.rk5;
import defpackage.sao;
import defpackage.sfk;
import defpackage.sgm;
import defpackage.sju;
import defpackage.szr;
import defpackage.tju;
import defpackage.tos;
import defpackage.tvu;
import defpackage.u8h;
import defpackage.uhl;
import defpackage.un8;
import defpackage.uo1;
import defpackage.uos;
import defpackage.usf;
import defpackage.ut3;
import defpackage.v23;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vsu;
import defpackage.wce;
import defpackage.xju;
import defpackage.xyb;
import defpackage.y5h;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class SavedActivity extends v23 implements psy, ahb, a23 {
    public static final /* synthetic */ int y1 = 0;
    public d810 I;
    public el20 J;
    public xyb K;
    public r7s L;
    public sfk M;
    public da2 N;
    public hmu O;
    public ipl P;
    public final g7 Q;
    public lse R;
    public j4y S;
    public final g7 T;
    public final g7 U;
    public final g7 V;
    public final g7 W;
    public final g7 X;
    public fx7 Y;
    public final v2y Z;
    public final v2y i1;

    static {
        new sju((byte) 0);
    }

    public SavedActivity() {
        qju qjuVar = new qju(this, (byte) 1);
        uos uosVar = tos.a;
        this.Q = new g7(uosVar.b(epu.class), new xju(this, (byte) 6), qjuVar, new xju(this, (byte) 7));
        this.T = new g7(uosVar.b(dms.class), new xju(this, (byte) 8), new qju(this, (byte) 2), new xju(this, (byte) 9));
        this.U = new g7(uosVar.b(btu.class), new xju(this, (byte) 10), new qju(this, (byte) 3), new xju(this, (byte) 11));
        this.V = new g7(uosVar.b(imi.class), new xju(this, (byte) 0), new qju(this, (byte) 4), new xju(this, (byte) 1));
        this.W = new g7(uosVar.b(usf.class), new xju(this, (byte) 2), new qju(this, (byte) 5), new xju(this, (byte) 3));
        this.X = new g7(uosVar.b(osu.class), new xju(this, (byte) 4), new qju(this, (byte) 6), new xju(this, (byte) 5));
        this.Z = myh.b(new y5h((Object) this, (Object) this, (byte) 28));
        this.i1 = myh.b(new qju(this, (byte) 7));
    }

    @Override // defpackage.z13
    public final void E(long j, sgm sgmVar) {
        sgmVar.getClass();
        sfk sfkVar = this.M;
        if (sfkVar != null) {
            a0(sfkVar.c0(j).E(tvu.a), sgmVar);
        } else {
            Intrinsics.l("mapWorker");
            throw null;
        }
    }

    @Override // defpackage.z13
    public final void F(long j, sgm sgmVar) {
        sgmVar.getClass();
        sfk sfkVar = this.M;
        if (sfkVar != null) {
            a0(sfkVar.f0(j).E(tvu.a), sgmVar);
        } else {
            Intrinsics.l("mapWorker");
            throw null;
        }
    }

    @Override // defpackage.v23
    public final int I() {
        return R.layout.activity_base_bottom_navigation_no_toolbar;
    }

    @Override // defpackage.v23
    public final int L() {
        return R.menu.bottom_navigation_saved_enabled;
    }

    @Override // defpackage.v23
    public final int N() {
        return R.id.navigation_saved;
    }

    @Override // defpackage.v23
    public final k6o P() {
        return k6o.SAVED;
    }

    @Override // defpackage.v23
    public final boolean R() {
        if (getIntent().getBooleanExtra("saved_allow_back_to_previous_activity", false)) {
            return false;
        }
        moveTaskToBack(true);
        return true;
    }

    public final void V(rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2123007018);
        int i2 = (wceVar2.j(this) ? 4 : 2) | i;
        byte b = 0;
        byte b2 = 1;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            vsu vsuVar = (vsu) hvo.u(X().B6(), wceVar2, 0).getValue();
            if (vsuVar == null) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new oju(this, i, b);
                    return;
                }
                return;
            }
            uhl uhlVarU = hvo.u(X().D6(), wceVar2, 0);
            uhl uhlVarU2 = hvo.u(X().C6(), wceVar2, 0);
            uhl uhlVarU3 = hvo.u(((epu) this.Q.getValue()).b(), wceVar2, 0);
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            boolean zH = cd2.H(supportFragmentManager, wceVar2);
            Boolean boolValueOf = Boolean.valueOf(zH);
            boolean zI = wceVar2.i(zH) | wceVar2.j(this);
            Object objO0 = wceVar2.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new egt(zH, this, null, (byte) 7);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO0);
            wceVar = wceVar2;
            b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(2054753120, wceVar2, new pju(this, vsuVar, zH, uhlVarU, uhlVarU2, uhlVarU3)), wceVar, 3072, 6);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new oju(this, i, b2);
        }
    }

    public final hmu W() {
        hmu hmuVar = this.O;
        if (hmuVar != null) {
            return hmuVar;
        }
        Intrinsics.l("savedNavigation");
        throw null;
    }

    public final btu X() {
        return (btu) this.U.getValue();
    }

    public final el20 Y() {
        el20 el20Var = this.J;
        if (el20Var != null) {
            return el20Var;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final void Z(qzi qziVar) {
        int iY = jwo.y(qziVar);
        if (iY == 0) {
            ((imu) W()).c();
            return;
        }
        if (iY == 1) {
            ((imu) W()).b(((fzi) qziVar).b(), qziVar.a());
        } else {
            if (iY != 2) {
                return;
            }
            hmu hmuVarW = W();
            kzi kziVar = (kzi) qziVar;
            imu imuVar = (imu) hmuVarW;
            imuVar.d(qziVar.a(), kziVar.f(), kziVar.d(), kziVar.c());
        }
    }

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.K;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    public final void a0(qhn qhnVar, sgm sgmVar) {
        ut3.l0(ln1.D0(new din(qhnVar.w(tvu.a), new bis(new lgt(this, sgmVar, (byte) 21), HttpConstants.CR), (byte) 1).w(tvu.e), "SavedActivity", null, null, new nju(this, (byte) 0), 6), this);
    }

    public final void b0(long j, long j2) {
        ipl iplVar = this.P;
        if (iplVar == null) {
            Intrinsics.l("navigateToCustomRouteDetails");
            throw null;
        }
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        ipl.a(iplVar, this, lValueOf, j2 > 0 ? Long.valueOf(j2) : null, qd0.SavedTab);
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.SAVED;
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.K;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.ahb
    public final void g(MapIdentifier mapIdentifier) {
        ln1.f0(vbh.B(getLifecycle()), null, null, new tju(this, mapIdentifier, null), 3);
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        ((ViewGroup) findViewById(R.id.activityBottomNavLayout)).setFitsSystemWindows(false);
        ln1.f0(vbh.B(getLifecycle()), null, null, new n4l(this, bundle, new un8(this), null, (byte) 25), 3);
        d810 d810Var = this.I;
        if (d810Var == null) {
            Intrinsics.l("uiAlertConnection");
            throw null;
        }
        baj.b0(this, d810Var, new fmt((byte) 22), "SavedActivity-ui-alerts");
        m7i lifecycle = getLifecycle();
        xyb xybVar = this.K;
        if (xybVar != null) {
            lifecycle.a(xybVar);
        } else {
            Intrinsics.l("tileResourceProvider");
            throw null;
        }
    }

    @Override // defpackage.v23, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Object fctVar;
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        u8h u8hVarO = O();
        String stringExtra = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        Object obj = null;
        if (stringExtra != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVarO.b(jq6.i0(u8hVarO.b, tos.b(oul.class)), stringExtra);
                if (!(objB instanceof itl)) {
                    objB = null;
                }
                fctVar = (itl) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            obj = (oul) (fctVar instanceof fct ? null : fctVar);
        }
        itl itlVar = (itl) obj;
        if (itlVar != null) {
            X().E6(sju.d(itlVar.b()));
            qzi qziVarA = itlVar.a();
            if (qziVarA != null) {
                Z(qziVarA);
            }
        }
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((q5z) this.Z.getValue()).G6();
        ((imi) this.V.getValue()).E6();
        ((dms) this.T.getValue()).B6();
        K().d(uo1.SAVED, true);
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        bundle.putString("saved_selected_tab", ((nqu) X().D6().b.getValue()).name());
        super.onSaveInstanceState(bundle);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
