package com.qazaqtour.growth.plus.upsell.ui.modular;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import defpackage.aaa;
import defpackage.al6;
import defpackage.anc;
import defpackage.bio;
import defpackage.car;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.el5;
import defpackage.exq;
import defpackage.gvp;
import defpackage.hvw;
import defpackage.hz0;
import defpackage.jar;
import defpackage.lgj;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.p61;
import defpackage.p8i;
import defpackage.qfj;
import defpackage.qi9;
import defpackage.qqh;
import defpackage.ruw;
import defpackage.s5d;
import defpackage.t9h;
import defpackage.tu9;
import defpackage.u8h;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.var;
import defpackage.vbh;
import defpackage.ve8;
import defpackage.w8r;
import defpackage.ykg;
import defpackage.z;
import defpackage.zup;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ProUpgradeActivity extends mk1 implements ejf, ve8 {
    public static final car i = new car();
    public static final t9h j = al6.L(u8h.d, new exq(HttpConstants.CR));
    public hz0 c;
    public el5 d;
    public jar e;
    public qi9 f;
    public zup g;
    public final v2y h = myh.b(new w8r(this, 1));

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.f;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.upsell_fade_out);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        overridePendingTransition(R.anim.upsell_fade_in, 0);
        Object[] objArr = 0;
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        p8i p8iVar = var.j.g;
        el5 el5Var = this.d;
        if (el5Var == null) {
            Intrinsics.l("backgroundObserver");
            throw null;
        }
        p8iVar.a(el5Var);
        new s5d((byte) 2);
        gvp gvpVar = new gvp("ProUpgradeActivity", "onCreateView");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        setContentView(R.layout.activity_proupgrade);
        ((ykg) lgjVar.o()).g(gvpVar, new ruw("setContentView and Toolbar Configured", gvpVar.asSpanRoot()), hvw.a("setContentView and Toolbar Configured"));
        ln1.f0(vbh.B(getLifecycle()), null, null, new bio((Object) this, (Continuation) (objArr == true ? 1 : 0), (byte) 16), 3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        hz0 hz0Var = this.c;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        qqh qqhVar = qqh.UPSELL_SHEET;
        v2y v2yVar = this.h;
        String analyticsValue = ((UpsellTrigger) v2yVar.getValue()).getC().getAnalyticsValue();
        tu9 tu9Var = new tu9((byte) 1);
        tu9Var.put("LastUpsellSeenDatetime", String.valueOf(jCurrentTimeMillis));
        tu9Var.put("LastUpsellSeenType", qqhVar != null ? qqhVar.getTypeString() : null);
        tu9Var.put("LastUpsellSeenTrigger", analyticsValue);
        hz0Var.a(tu9Var);
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        Fragment fragmentF = getSupportFragmentManager().F("ModularUpsellFragment");
        Fragment fragment = fragmentF instanceof ModularUpsellFragment ? (ModularUpsellFragment) fragmentF : null;
        if (fragment == null) {
            UpsellTrigger upsellTrigger = (UpsellTrigger) v2yVar.getValue();
            upsellTrigger.getClass();
            ModularUpsellFragment modularUpsellFragment = new ModularUpsellFragment();
            Bundle bundle2 = new Bundle();
            t9h t9hVar = modularUpsellFragment.g;
            try {
                t9hVar.getClass();
                bundle2.putString("ModularUpsellFragment:trigger_key", t9hVar.c(UpsellTrigger.Companion.serializer(), upsellTrigger));
            } catch (Exception unused) {
            }
            modularUpsellFragment.setArguments(bundle2);
            fragment = modularUpsellFragment;
        }
        aVar.n(R.id.full_screen_layout, fragment, "ModularUpsellFragment");
        aVar.f = 0;
        if (!isFinishing()) {
            aVar.h(true, true);
        }
        String str = StringsKt.T("") ? null : "";
        if (str != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
        }
        lgjVar.c(gvpVar);
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        p8i p8iVar = var.j.g;
        el5 el5Var = this.d;
        if (el5Var == null) {
            Intrinsics.l("backgroundObserver");
            throw null;
        }
        p8iVar.c(el5Var);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        zup zupVar = this.g;
        if (zupVar != null) {
            zupVar.a(this);
        } else {
            Intrinsics.l("performAuthenticationCheck");
            throw null;
        }
    }
}
