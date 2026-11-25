package com.qazaqtour.qazaqtour.ui.parks;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import defpackage.aqu;
import defpackage.baj;
import defpackage.baw;
import defpackage.c4p;
import defpackage.d810;
import defpackage.da2;
import defpackage.dol;
import defpackage.dy9;
import defpackage.ehb;
import defpackage.el20;
import defpackage.f000;
import defpackage.f2i;
import defpackage.gh5;
import defpackage.h4p;
import defpackage.har;
import defpackage.j4p;
import defpackage.lce;
import defpackage.ln1;
import defpackage.m4p;
import defpackage.myh;
import defpackage.oap;
import defpackage.ofy;
import defpackage.osy;
import defpackage.psy;
import defpackage.q2j;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.w5l;
import defpackage.wvh;
import defpackage.xvh;
import defpackage.xyb;
import defpackage.y5h;
import defpackage.yj;
import defpackage.z13;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ParkActivity extends z13 implements psy {
    public static final /* synthetic */ int L = 0;
    public har A;
    public ofy B;
    public d810 C;
    public f000 D;
    public xyb E;
    public m4p F;
    public final v2y G;
    public final yj H;
    public final yj I;
    public aqu q;
    public el20 r;
    public wvh s;
    public baw t;
    public final xvh u;
    public dol v;
    public lce x;
    public oap y;
    public da2 z;
    public final v2y w = myh.b(new y5h((Object) this, (Object) this, (byte) 18));
    public final yj J = q2j.T(this, new h4p(this, 2));
    public final yj K = q2j.T(this, new h4p(this, 3));

    public ParkActivity() {
        final byte b = 0;
        this.u = myh.a(f2i.NONE, new Function0(this) { // from class: g4p
            public final /* synthetic */ ParkActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ParkActivity parkActivity = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = parkActivity.s;
                        if (wvhVar != null) {
                            return (jiu) wvhVar.get();
                        }
                        Intrinsics.l("lazyAddToListController");
                        throw null;
                    default:
                        int i = ParkActivity.L;
                        y supportFragmentManager = parkActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(parkActivity, supportFragmentManager);
                }
            }
        });
        final byte b2 = 1;
        this.G = myh.b(new Function0(this) { // from class: g4p
            public final /* synthetic */ ParkActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ParkActivity parkActivity = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = parkActivity.s;
                        if (wvhVar != null) {
                            return (jiu) wvhVar.get();
                        }
                        Intrinsics.l("lazyAddToListController");
                        throw null;
                    default:
                        int i = ParkActivity.L;
                        y supportFragmentManager = parkActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(parkActivity, supportFragmentManager);
                }
            }
        });
        this.H = q2j.T(this, new h4p(this, b));
        this.I = q2j.T(this, new h4p(this, b2));
    }

    public final b H() {
        return (b) this.w.getValue();
    }

    public final void I(Long l) {
        if (l != null) {
            int i = HomepageActivity.O1;
            long jLongValue = l.longValue();
            Intent intent = new Intent(this, (Class<?>) HomepageActivity.class);
            intent.putExtra("ParkIdKey", jLongValue);
            intent.putExtra("ParkLandingMapKey", true);
            intent.setFlags(268468224);
            startActivity(intent);
        }
    }

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.E;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.E;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Continuation continuation = null;
        byte b = 3;
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        m4p m4pVarU = m4p.u(getLayoutInflater());
        m4pVarU.getClass();
        this.F = m4pVarU;
        setContentView(m4pVarU.d);
        m4p m4pVar = this.F;
        if (m4pVar == null) {
            Intrinsics.l("parkActivityViewBinding");
            throw null;
        }
        m4pVar.s.setContent(new gh5(true, -218902203, new w5l(this, (byte) 21)));
        ln1.f0(vbh.B(getLifecycle()), null, null, new j4p(this, continuation, (byte) 1), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new j4p(this, continuation, b), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new j4p(this, continuation, (byte) 5), 3);
        d810 d810Var = this.C;
        if (d810Var != null) {
            baj.b0(this, d810Var, new c4p((byte) 2), "ParkActivity-ui-alerts");
        } else {
            Intrinsics.l("uiAlertConnection");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString("ParkSlugKey");
        if (string != null) {
            H().F6(string);
            return;
        }
        long j = extras.getLong("ParkIdKey");
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            H().E6(lValueOf.longValue());
        }
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onPause() {
        super.onPause();
        H().H6();
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        H().I6();
        dy9.b(this, null, 3);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
