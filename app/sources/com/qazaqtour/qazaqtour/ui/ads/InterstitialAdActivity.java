package com.qazaqtour.qazaqtour.ui.ads;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import com.qazaqtour.denali.view.DenaliButtonPrimarySmall;
import defpackage.baw;
import defpackage.dy9;
import defpackage.el20;
import defpackage.g7;
import defpackage.h2f;
import defpackage.hi;
import defpackage.ln1;
import defpackage.nyg;
import defpackage.ojd;
import defpackage.rog;
import defpackage.szr;
import defpackage.tos;
import defpackage.vbh;
import defpackage.vyg;
import defpackage.z13;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class InterstitialAdActivity extends z13 {
    public static final /* synthetic */ int u = 0;
    public el20 q;
    public final g7 r = new g7(tos.a.b(vyg.class), new nyg(this, (byte) 0), new rog(this, (byte) 4), new nyg(this, (byte) 1));
    public hi s;
    public baw t;

    public final vyg H() {
        return (vyg) this.r.getValue();
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        hi hiVarB = hi.b(getLayoutInflater());
        this.s = hiVarB;
        setContentView(hiVarB.a());
        szr.f(getOnBackPressedDispatcher(), this, new ojd(this, (byte) 24), 2);
        hi hiVar = this.s;
        if (hiVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        final byte b = 0;
        ((ImageView) hiVar.e).setOnClickListener(new View.OnClickListener(this) { // from class: kyg
            public final /* synthetic */ InterstitialAdActivity c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                InterstitialAdActivity interstitialAdActivity = this.c;
                switch (b2) {
                    case 0:
                        int i = InterstitialAdActivity.u;
                        interstitialAdActivity.H();
                        vyg.D6();
                        interstitialAdActivity.finish();
                        break;
                    default:
                        int i2 = InterstitialAdActivity.u;
                        vyg vygVarH = interstitialAdActivity.H();
                        y.a("InterstitialAdViewModel", "onPlusUpgradeButtonClicked()");
                        dl20 dl20Var = vygVarH.c;
                        qxa qxaVar = dl20Var.c;
                        syg sygVar = syg.a;
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(sygVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, sygVar, (Continuation) null, (byte) 29), 3);
                        break;
                }
            }
        });
        hi hiVar2 = this.s;
        if (hiVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        final byte b2 = 1;
        ((DenaliButtonPrimarySmall) hiVar2.f).setOnClickListener(new View.OnClickListener(this) { // from class: kyg
            public final /* synthetic */ InterstitialAdActivity c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                InterstitialAdActivity interstitialAdActivity = this.c;
                switch (b3) {
                    case 0:
                        int i = InterstitialAdActivity.u;
                        interstitialAdActivity.H();
                        vyg.D6();
                        interstitialAdActivity.finish();
                        break;
                    default:
                        int i2 = InterstitialAdActivity.u;
                        vyg vygVarH = interstitialAdActivity.H();
                        y.a("InterstitialAdViewModel", "onPlusUpgradeButtonClicked()");
                        dl20 dl20Var = vygVarH.c;
                        qxa qxaVar = dl20Var.c;
                        syg sygVar = syg.a;
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(sygVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, sygVar, (Continuation) null, (byte) 29), 3);
                        break;
                }
            }
        });
        ln1.f0(vbh.B(getLifecycle()), null, null, new h2f(this, continuation, (byte) 14), 3);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        H().C6();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
