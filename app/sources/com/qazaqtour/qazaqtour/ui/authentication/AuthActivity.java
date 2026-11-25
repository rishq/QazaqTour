package com.qazaqtour.qazaqtour.ui.authentication;

import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import defpackage.a23;
import defpackage.bl2;
import defpackage.dm2;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.gy7;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.nj8;
import defpackage.of2;
import defpackage.ol2;
import defpackage.or;
import defpackage.p61;
import defpackage.pf2;
import defpackage.qi9;
import defpackage.sol;
import defpackage.t8h;
import defpackage.u8h;
import defpackage.uo1;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.ve8;
import defpackage.x5;
import defpackage.xo1;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AuthActivity extends mk1 implements a23, ejf, ve8 {
    public static final of2 i = new of2();
    public qi9 c;
    public gy7 d;
    public xo1 e;
    public nj8 f;
    public sol g;
    public final v2y h = myh.b(new x5(this, this, 4));

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.c;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.AUTH;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.wait_then_fade_out);
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        setContentView(R.layout.fragment_container);
        ln1.f0(vbh.B(getLifecycle()), null, null, new pf2(this, continuation, (byte) 1), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new or(this, continuation, (byte) 8), 3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        t8h t8hVar = u8h.d;
        Object objB = null;
        try {
            String stringExtra = intent.getStringExtra("AuthenticationTriggerKey");
            if (stringExtra != null) {
                t8hVar.getClass();
                objB = t8hVar.b(ol2.Companion.serializer(), stringExtra);
            }
        } catch (Exception unused) {
        }
        ol2 ol2Var = (ol2) objB;
        if (ol2Var == null) {
            ol2Var = bl2.INSTANCE;
        }
        ((dm2) this.h.getValue()).H6(ol2Var);
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        xo1 xo1Var = this.e;
        if (xo1Var != null) {
            xo1Var.d(uo1.AUTH, true);
        } else {
            Intrinsics.l("appNavigationAnalyticsLogger");
            throw null;
        }
    }
}
