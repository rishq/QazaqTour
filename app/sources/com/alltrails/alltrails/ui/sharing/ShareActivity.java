package com.alltrails.alltrails.ui.sharing;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import defpackage.byv;
import defpackage.byx;
import defpackage.c9j;
import defpackage.caz;
import defpackage.d6e;
import defpackage.daz;
import defpackage.dy9;
import defpackage.e3o;
import defpackage.eaz;
import defpackage.f3y;
import defpackage.gh5;
import defpackage.h28;
import defpackage.hz0;
import defpackage.i28;
import defpackage.iaj;
import defpackage.j28;
import defpackage.kiu;
import defpackage.laz;
import defpackage.luv;
import defpackage.mg5;
import defpackage.mxt;
import defpackage.myh;
import defpackage.ofy;
import defpackage.sfk;
import defpackage.szr;
import defpackage.tfj;
import defpackage.tvu;
import defpackage.v2y;
import defpackage.vf3;
import defpackage.wb;
import defpackage.wek;
import defpackage.wku;
import defpackage.z13;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ShareActivity extends z13 {
    public static final /* synthetic */ int I = 0;
    public mxt A;
    public h28 B;
    public i28 D;
    public j28 E;
    public final caz H;
    public long q;
    public long r;
    public Long s;
    public BaseShareFragment v;
    public sfk x;
    public hz0 y;
    public ofy z;
    public long t = 0;
    public String u = "";
    public final int w = R.id.full_screen_layout;
    public final v2y C = myh.b(new byv(this, this, 0));
    public final v2y F = myh.b(new byv(this, this, 1));
    public final v2y G = myh.b(new byv(this, this, 2));

    static {
        new wku((byte) 1);
    }

    public ShareActivity() {
        daz dazVar = eaz.V0;
        Set setB = luv.b(e3o.t);
        dazVar.getClass();
        this.H = daz.a("ShareActivity PLAT-6629", setB);
    }

    public final void H(laz lazVar, long j) {
        if (this.q == 0) {
            tfj.h(lazVar.c(), "ShareActivity", "Neither mapRemoteId or trailRemoteId were received.", null, null, null, 28);
            finish();
            return;
        }
        tfj.h(lazVar.c(), "ShareActivity", d6e.i(this.q, "Routed to Map Share Fragment with Map Remote Id: "), null, null, null, 28);
        sfk sfkVar = this.x;
        if (sfkVar == null) {
            Intrinsics.l("mapWorker");
            throw null;
        }
        new vf3(new wek(sfkVar, this.q, (byte) 1), (byte) 2).E(tvu.a).b(new c9j("ShareActivity", "Error rebuilding static map", (wb) null));
        BaseShareFragment baseShareFragment = (BaseShareFragment) getSupportFragmentManager().F("MapShareFragment");
        int i = this.w;
        if (baseShareFragment == null) {
            int i2 = MapShareFragment.E;
            MapShareFragment mapShareFragmentE0 = iaj.e0(this.q, j);
            this.v = mapShareFragmentE0;
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.n(i, mapShareFragmentE0, "MapShareFragment");
            aVar.g();
        } else {
            this.v = baseShareFragment;
            y supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.getClass();
            a aVar2 = new a(supportFragmentManager2);
            aVar2.n(i, baseShareFragment, "MapShareFragment");
            aVar2.g();
        }
        setTitle(getString(R.string.share_title));
    }

    @Override // defpackage.z13, defpackage.mk1, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        context.getClass();
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
        configuration.fontScale = 1.0f;
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        this.q = getIntent().getLongExtra("MAP_REMOTE_ID", 0L);
        this.r = getIntent().getLongExtra("TRAIL_REMOTE_ID", 0L);
        this.t = getIntent().getLongExtra("CHALLENGE_SHAREABLE_ASSET_ID", 0L);
        long longExtra = getIntent().getLongExtra("PHOTO_LOCAL_ID", 0L);
        final byte b = 0;
        boolean booleanExtra = getIntent().getBooleanExtra("STAMP_BOOK_SHAREABLE_ASSET", false);
        final byte b2 = 1;
        boolean z = this.r != 0;
        boolean z2 = this.t != 0;
        if (getIntent().hasExtra("STAMP_BOOK_SHAREABLE_ASSET_PARK_ID")) {
            this.s = Long.valueOf(getIntent().getLongExtra("STAMP_BOOK_SHAREABLE_ASSET_PARK_ID", 0L));
        }
        String stringExtra = getIntent().getStringExtra("CHALLENGE_SHAREABLE_ASSET_BADGE_URL");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.u = stringExtra;
        final byte b3 = 2;
        szr.f(getOnBackPressedDispatcher(), this, new kiu(this, (byte) 22), 2);
        if (z || booleanExtra || z2) {
            dy9.a(this, new f3y(0, 0, 2, new byx((byte) 2)), new f3y(0, 0, 2, new byx((byte) 2)));
        } else {
            dy9.b(this, null, 3);
            setContentView(R.layout.activity_generic_container);
            this.f = (Toolbar) findViewById(R.id.toolbar);
            B(null);
        }
        ofy ofyVar = this.z;
        if (ofyVar == null) {
            Intrinsics.l("telemetry");
            throw null;
        }
        caz cazVar = this.H;
        ofyVar.f(cazVar);
        try {
            laz lazVar = new laz(ofyVar, cazVar);
            if (z2) {
                tfj.h(lazVar.c(), "ShareActivity", "Routed to Challenge Shareable Assets", null, null, null, 28);
                mg5.a(this, new gh5(true, -1493285994, new Function2(this) { // from class: xxv
                    public final /* synthetic */ ShareActivity c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b4 = b3;
                        Continuation continuation = null;
                        pk5 pk5Var = qk5.a;
                        ShareActivity shareActivity = this.c;
                        byte b5 = 2;
                        byte b6 = 1;
                        byte b7 = 0;
                        switch (b4) {
                            case 0:
                                v2y v2yVar = shareActivity.C;
                                rk5 rk5Var = (rk5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                int i = ShareActivity.I;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                    uhl uhlVarU = hvo.u(((ok00) v2yVar.getValue()).j, wceVar, 0);
                                    ok00 ok00Var = (ok00) v2yVar.getValue();
                                    boolean zJ = wceVar.j(shareActivity);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new egt(shareActivity, continuation, (byte) 18);
                                        wceVar.R0(objO0);
                                    }
                                    isg.k(wceVar, ok00Var, (Function2) objO0);
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1862444406, wceVar, new yxv(shareActivity, uhlVarU, b7)), wceVar, 3120, 4);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                v2y v2yVar2 = shareActivity.F;
                                rk5 rk5Var2 = (rk5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                int i2 = ShareActivity.I;
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uhl uhlVarU2 = hvo.u(((t1x) v2yVar2.getValue()).j, wceVar2, 0);
                                    e1s e1sVar = ((t1x) v2yVar2.getValue()).k;
                                    boolean zJ2 = wceVar2.j(shareActivity);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new zxv(shareActivity, continuation, b6);
                                        wceVar2.R0(objO1);
                                    }
                                    v5g.j(e1sVar, (Function2) objO1, wceVar2, 0);
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1788187344, wceVar2, new yxv(shareActivity, uhlVarU2, b6)), wceVar2, 3120, 4);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                v2y v2yVar3 = shareActivity.G;
                                rk5 rk5Var3 = (rk5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                int i3 = ShareActivity.I;
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                                    uhl uhlVarU3 = hvo.u(((mf4) v2yVar3.getValue()).h, wceVar3, 0);
                                    e1s e1sVar2 = ((mf4) v2yVar3.getValue()).i;
                                    boolean zJ3 = wceVar3.j(shareActivity);
                                    Object objO2 = wceVar3.o0();
                                    if (zJ3 || objO2 == pk5Var) {
                                        objO2 = new zxv(shareActivity, continuation, b7);
                                        wceVar3.R0(objO2);
                                    }
                                    v5g.j(e1sVar2, (Function2) objO2, wceVar3, 0);
                                    b39.b(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1020463961, wceVar3, new yxv(shareActivity, uhlVarU3, b5)), wceVar3, 3120, 4);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
            } else if (booleanExtra) {
                tfj.h(lazVar.c(), "ShareActivity", "Routed to Stamp Shareable Assets", null, null, null, 28);
                mg5.a(this, new gh5(true, 1315365311, new Function2(this) { // from class: xxv
                    public final /* synthetic */ ShareActivity c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b4 = b2;
                        Continuation continuation = null;
                        pk5 pk5Var = qk5.a;
                        ShareActivity shareActivity = this.c;
                        byte b5 = 2;
                        byte b6 = 1;
                        byte b7 = 0;
                        switch (b4) {
                            case 0:
                                v2y v2yVar = shareActivity.C;
                                rk5 rk5Var = (rk5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                int i = ShareActivity.I;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                    uhl uhlVarU = hvo.u(((ok00) v2yVar.getValue()).j, wceVar, 0);
                                    ok00 ok00Var = (ok00) v2yVar.getValue();
                                    boolean zJ = wceVar.j(shareActivity);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new egt(shareActivity, continuation, (byte) 18);
                                        wceVar.R0(objO0);
                                    }
                                    isg.k(wceVar, ok00Var, (Function2) objO0);
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1862444406, wceVar, new yxv(shareActivity, uhlVarU, b7)), wceVar, 3120, 4);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                v2y v2yVar2 = shareActivity.F;
                                rk5 rk5Var2 = (rk5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                int i2 = ShareActivity.I;
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uhl uhlVarU2 = hvo.u(((t1x) v2yVar2.getValue()).j, wceVar2, 0);
                                    e1s e1sVar = ((t1x) v2yVar2.getValue()).k;
                                    boolean zJ2 = wceVar2.j(shareActivity);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new zxv(shareActivity, continuation, b6);
                                        wceVar2.R0(objO1);
                                    }
                                    v5g.j(e1sVar, (Function2) objO1, wceVar2, 0);
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1788187344, wceVar2, new yxv(shareActivity, uhlVarU2, b6)), wceVar2, 3120, 4);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                v2y v2yVar3 = shareActivity.G;
                                rk5 rk5Var3 = (rk5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                int i3 = ShareActivity.I;
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                                    uhl uhlVarU3 = hvo.u(((mf4) v2yVar3.getValue()).h, wceVar3, 0);
                                    e1s e1sVar2 = ((mf4) v2yVar3.getValue()).i;
                                    boolean zJ3 = wceVar3.j(shareActivity);
                                    Object objO2 = wceVar3.o0();
                                    if (zJ3 || objO2 == pk5Var) {
                                        objO2 = new zxv(shareActivity, continuation, b7);
                                        wceVar3.R0(objO2);
                                    }
                                    v5g.j(e1sVar2, (Function2) objO2, wceVar3, 0);
                                    b39.b(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1020463961, wceVar3, new yxv(shareActivity, uhlVarU3, b5)), wceVar3, 3120, 4);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
            } else if (z) {
                tfj.h(lazVar.c(), "ShareActivity", "Routed to Trail Shareable Assets with Trail Remote Id: " + this.r, null, null, null, 28);
                mg5.a(this, new gh5(true, 1643215097, new Function2(this) { // from class: xxv
                    public final /* synthetic */ ShareActivity c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b4 = b;
                        Continuation continuation = null;
                        pk5 pk5Var = qk5.a;
                        ShareActivity shareActivity = this.c;
                        byte b5 = 2;
                        byte b6 = 1;
                        byte b7 = 0;
                        switch (b4) {
                            case 0:
                                v2y v2yVar = shareActivity.C;
                                rk5 rk5Var = (rk5) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                int i = ShareActivity.I;
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                    uhl uhlVarU = hvo.u(((ok00) v2yVar.getValue()).j, wceVar, 0);
                                    ok00 ok00Var = (ok00) v2yVar.getValue();
                                    boolean zJ = wceVar.j(shareActivity);
                                    Object objO0 = wceVar.o0();
                                    if (zJ || objO0 == pk5Var) {
                                        objO0 = new egt(shareActivity, continuation, (byte) 18);
                                        wceVar.R0(objO0);
                                    }
                                    isg.k(wceVar, ok00Var, (Function2) objO0);
                                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1862444406, wceVar, new yxv(shareActivity, uhlVarU, b7)), wceVar, 3120, 4);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            case 1:
                                v2y v2yVar2 = shareActivity.F;
                                rk5 rk5Var2 = (rk5) obj;
                                int iIntValue2 = ((Integer) obj2).intValue();
                                int i2 = ShareActivity.I;
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uhl uhlVarU2 = hvo.u(((t1x) v2yVar2.getValue()).j, wceVar2, 0);
                                    e1s e1sVar = ((t1x) v2yVar2.getValue()).k;
                                    boolean zJ2 = wceVar2.j(shareActivity);
                                    Object objO1 = wceVar2.o0();
                                    if (zJ2 || objO1 == pk5Var) {
                                        objO1 = new zxv(shareActivity, continuation, b6);
                                        wceVar2.R0(objO1);
                                    }
                                    v5g.j(e1sVar, (Function2) objO1, wceVar2, 0);
                                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1788187344, wceVar2, new yxv(shareActivity, uhlVarU2, b6)), wceVar2, 3120, 4);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                v2y v2yVar3 = shareActivity.G;
                                rk5 rk5Var3 = (rk5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                int i3 = ShareActivity.I;
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                                    uhl uhlVarU3 = hvo.u(((mf4) v2yVar3.getValue()).h, wceVar3, 0);
                                    e1s e1sVar2 = ((mf4) v2yVar3.getValue()).i;
                                    boolean zJ3 = wceVar3.j(shareActivity);
                                    Object objO2 = wceVar3.o0();
                                    if (zJ3 || objO2 == pk5Var) {
                                        objO2 = new zxv(shareActivity, continuation, b7);
                                        wceVar3.R0(objO2);
                                    }
                                    v5g.j(e1sVar2, (Function2) objO2, wceVar3, 0);
                                    b39.b(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1020463961, wceVar3, new yxv(shareActivity, uhlVarU3, b5)), wceVar3, 3120, 4);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }));
            } else {
                H(lazVar, longExtra);
            }
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getOnBackPressedDispatcher().c();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
