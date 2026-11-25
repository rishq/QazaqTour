package com.qazaqtour.qazaqtour.ui.navigator;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import defpackage.a23;
import defpackage.aqu;
import defpackage.aum;
import defpackage.baz;
import defpackage.ced;
import defpackage.chg;
import defpackage.daz;
import defpackage.dy9;
import defpackage.ea;
import defpackage.eaz;
import defpackage.el20;
import defpackage.f0m;
import defpackage.f2i;
import defpackage.fbr;
import defpackage.g7;
import defpackage.gxj;
import defpackage.i1m;
import defpackage.ln1;
import defpackage.luv;
import defpackage.mm00;
import defpackage.myh;
import defpackage.nfy;
import defpackage.np1;
import defpackage.ofy;
import defpackage.pfj;
import defpackage.q2j;
import defpackage.qlo;
import defpackage.rzi;
import defpackage.sjk;
import defpackage.szr;
import defpackage.tfj;
import defpackage.tnl;
import defpackage.tos;
import defpackage.ugm;
import defpackage.uo1;
import defpackage.uos;
import defpackage.uq50;
import defpackage.v1m;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vo5;
import defpackage.w1m;
import defpackage.w2l;
import defpackage.w52;
import defpackage.w7;
import defpackage.wvh;
import defpackage.x1m;
import defpackage.xo1;
import defpackage.xvh;
import defpackage.xwl;
import defpackage.y5h;
import defpackage.yj;
import defpackage.z13;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class NavigatorActivity extends z13 implements a23 {
    public static final /* synthetic */ int K = 0;
    public tnl A;
    public Boolean B;
    public final xvh C;
    public final xvh D;
    public final g7 E;
    public final v2y F;
    public final g7 G;
    public final yj H;
    public final yj I;
    public final baz J;
    public xo1 q;
    public ofy r;
    public aqu s;
    public el20 t;
    public wvh u;
    public wvh v;
    public final xvh w;
    public final xvh x;
    public fbr y;
    public wvh z;

    static {
        new vo5();
    }

    public NavigatorActivity() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b2 = b;
                NavigatorActivity navigatorActivity = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.w = myh.a(f2iVar, function0);
        final byte b2 = 1;
        this.x = myh.a(f2iVar, new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b3 = b2;
                NavigatorActivity navigatorActivity = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b3 = 2;
        this.C = myh.a(f2iVar, new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b4 = b3;
                NavigatorActivity navigatorActivity = this.c;
                switch (b4) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b4 = 3;
        this.D = myh.a(f2iVar, new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b5 = b4;
                NavigatorActivity navigatorActivity = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        });
        final byte b5 = 4;
        Function0 function1 = new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b6 = b5;
                NavigatorActivity navigatorActivity = this.c;
                switch (b6) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        uos uosVar = tos.a;
        this.E = new g7(uosVar.b(gxj.class), new x1m(this, b), function1, new x1m(this, b2));
        this.F = myh.b(new y5h((Object) this, (Object) this, (byte) 15));
        final byte b6 = 5;
        this.G = new g7(uosVar.b(aum.class), new x1m(this, b3), new Function0(this) { // from class: u1m
            public final /* synthetic */ NavigatorActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zBooleanValue;
                byte b7 = b6;
                NavigatorActivity navigatorActivity = this.c;
                switch (b7) {
                    case 0:
                        wvh wvhVar = navigatorActivity.v;
                        if (wvhVar != null) {
                            return (tfj) wvhVar.get();
                        }
                        Intrinsics.l("logWriterProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = navigatorActivity.u;
                        if (wvhVar2 != null) {
                            return (mm00) wvhVar2.get();
                        }
                        Intrinsics.l("trailingLineSegmentMapControllerProvider");
                        throw null;
                    case 2:
                        Boolean bool = navigatorActivity.B;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            tnl tnlVar = navigatorActivity.A;
                            if (tnlVar == null) {
                                Intrinsics.l("navFlexMapEnabledUseCase");
                                throw null;
                            }
                            zBooleanValue = ((Boolean) tnlVar.b.getValue(tnlVar, tnl.c[0])).booleanValue();
                        }
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        wvh wvhVar3 = navigatorActivity.z;
                        if (wvhVar3 != null) {
                            return (ugm) wvhVar3.get();
                        }
                        Intrinsics.l("navigatorMapProvider");
                        throw null;
                    case 4:
                        int i = NavigatorActivity.K;
                        el20 el20Var = navigatorActivity.t;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = NavigatorActivity.K;
                        el20 el20Var2 = navigatorActivity.t;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        }, new x1m(this, b4));
        this.H = q2j.T(this, new v1m(this, b));
        this.I = q2j.T(this, new v1m(this, b2));
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{chg.x, w2l.t});
        dazVar.getClass();
        this.J = daz.c(setA0);
    }

    public final a H() {
        return (a) this.F.getValue();
    }

    public final boolean I() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    public final void J(int i, String str) {
        ((tfj) this.w.getValue()).l("NavigatorActivity", "NavigatorActivity onTrimMemory", sjk.e(new Pair("trim_memory_level", String.valueOf(i)), new Pair("trim_memory_level_name", str), new Pair("is_foreground", String.valueOf(i < 20))), luv.b(pfj.a));
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.NAVIGATOR;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_up_out_navigator);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        Boolean boolValueOf;
        qlo qloVar;
        Continuation continuation = null;
        dy9.b(this, null, 3);
        byte b = 1;
        if (getResources().getConfiguration().smallestScreenWidthDp <= 600) {
            setRequestedOrientation(1);
        }
        if (bundle == null) {
            boolValueOf = null;
        } else {
            Bundle bundle2 = bundle.containsKey("navFlexMapEnabled") ? bundle : null;
            if (bundle2 != null) {
                boolValueOf = Boolean.valueOf(bundle2.getBoolean("navFlexMapEnabled"));
            } else {
                boolValueOf = null;
            }
        }
        this.B = boolValueOf;
        super.onCreate(bundle);
        byte b2 = 2;
        szr.f(getOnBackPressedDispatcher(), this, new v1m(this, b2), 2);
        if (!I()) {
            ln1.f0(vbh.B(getLifecycle()), null, null, new w1m(this, continuation, b), 3);
        }
        uq50.O(new ced(((aum) this.G.getValue()).B6(), new w1m(this, continuation, (byte) 0), (byte) 2), vbh.B(getLifecycle()));
        ofy ofyVar = this.r;
        if (ofyVar == null) {
            Intrinsics.l("telemetry");
            throw null;
        }
        this.J.startWith(ofyVar, new i1m(b2));
        ofy ofyVar2 = this.r;
        if (ofyVar2 == null) {
            Intrinsics.l("telemetry");
            throw null;
        }
        ofyVar2.f(np1.NavigatorLoad);
        overridePendingTransition(R.anim.slide_up_in_navigator, R.anim.noop);
        setContentView(R.layout.activity_navigator);
        if (getSupportFragmentManager().F("NavigatorComposeFragment") == null) {
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            aVar.d("NavigatorComposeFragment");
            boolean booleanExtra = getIntent().getBooleanExtra("actionExtendLiveShareDialog", false);
            boolean booleanExtra2 = getIntent().getBooleanExtra("actionExtendLiveShare", false);
            boolean booleanExtra3 = getIntent().getBooleanExtra("actionShowLiveShareSheet", false);
            long longExtra = getIntent().getLongExtra("poiId", -1L);
            Long lValueOf = longExtra == -1 ? null : Long.valueOf(longExtra);
            PoiSelectionSource$Navigator$DeepLink poiSelectionSource$Navigator$DeepLink = (PoiSelectionSource$Navigator$DeepLink) getIntent().getParcelableExtra("poiSource");
            Intent intent = getIntent();
            intent.getClass();
            int intExtra = intent.getIntExtra("overlayType", -1);
            qlo qloVar2 = intExtra > -1 ? qlo.values()[intExtra] : null;
            if (qloVar2 != null) {
                getIntent().removeExtra("overlayType");
                Unit unit = Unit.a;
                qloVar = qloVar2;
            } else {
                qloVar = null;
            }
            aVar.j(R.id.content_root, rzi.S(booleanExtra, booleanExtra2, booleanExtra3, lValueOf, poiSelectionSource$Navigator$DeepLink, qloVar, getIntent().getStringExtra("TOOLTIP_ID")), "NavigatorComposeFragment", 1);
            aVar.g();
        }
        getLifecycle().a((mm00) this.x.getValue());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Object objN = w7.n(intent, "RECORDER_ACTION", Parcelable.class);
        if (objN != null) {
            intent.removeExtra("RECORDER_ACTION");
            f0m f0mVar = objN instanceof f0m ? (f0m) objN : null;
            if (f0mVar != null) {
                H().W6(f0mVar);
            }
        }
        int intExtra = intent.getIntExtra("overlayType", -1);
        qlo qloVar = intExtra > -1 ? qlo.values()[intExtra] : null;
        if (qloVar != null) {
            intent.removeExtra("overlayType");
            H().B6(new xwl(qloVar));
        }
        if (intent.getLongExtra("poiId", -1L) < 0) {
            ((ugm) this.D.getValue()).x();
        }
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        xo1 xo1Var = this.q;
        Continuation continuation = null;
        if (xo1Var == null) {
            Intrinsics.l("appNavigationAnalyticsLogger");
            throw null;
        }
        xo1Var.d(uo1.NAVIGATOR, true);
        ln1.f0(vbh.B(getLifecycle()), null, null, new ea(this, continuation, (byte) 14), 3);
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        H().Z6(bundle);
        bundle.putBoolean("navFlexMapEnabled", I());
    }

    @Override // defpackage.mk1
    public final boolean onSupportNavigateUp() {
        getSupportFragmentManager().X();
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i >= 20) {
            J(i, "TRIM_MEMORY_UI_HIDDEN");
        }
        if (i >= 40) {
            J(i, "TRIM_MEMORY_BACKGROUND");
        }
        super.onTrimMemory(i);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
