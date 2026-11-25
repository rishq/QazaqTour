package com.alltrails.alltrails.ui.user.profile;

import android.os.Bundle;
import com.alltrails.alltrails.R;
import defpackage.a23;
import defpackage.azu;
import defpackage.djq;
import defpackage.dms;
import defpackage.dy9;
import defpackage.egn;
import defpackage.el20;
import defpackage.exq;
import defpackage.g7;
import defpackage.hw5;
import defpackage.icr;
import defpackage.io6;
import defpackage.k6o;
import defpackage.k7i;
import defpackage.kcr;
import defpackage.ldr;
import defpackage.ln1;
import defpackage.lv8;
import defpackage.mcr;
import defpackage.r01;
import defpackage.s9;
import defpackage.szr;
import defpackage.tos;
import defpackage.un8;
import defpackage.uo1;
import defpackage.uos;
import defpackage.v23;
import defpackage.vbh;
import defpackage.w7i;
import defpackage.y;
import defpackage.zup;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ProfileActivity extends v23 implements a23 {
    public static final /* synthetic */ int O = 0;
    public ldr I;
    public el20 J;
    public zup K;
    public azu L;
    public final g7 M;
    public final g7 N;

    static {
        new hw5();
    }

    public ProfileActivity() {
        icr icrVar = new icr(this, (byte) 1);
        uos uosVar = tos.a;
        this.M = new g7(uosVar.b(mcr.class), new kcr(this, (byte) 0), icrVar, new kcr(this, (byte) 1));
        this.N = new g7(uosVar.b(dms.class), new kcr(this, (byte) 2), new icr(this, (byte) 2), new kcr(this, (byte) 3));
    }

    @Override // defpackage.v23
    public final int I() {
        return R.layout.activity_profile;
    }

    @Override // defpackage.v23
    public final int L() {
        return R.menu.bottom_navigation_profile;
    }

    @Override // defpackage.v23
    public final int N() {
        return R.id.navigation_profile;
    }

    @Override // defpackage.v23
    public final k6o P() {
        return k6o.PROFILE;
    }

    @Override // defpackage.v23
    public final void U(boolean z) {
        super.U(false);
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.PROFILE;
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        long jLongValue;
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        long longExtra = getIntent().getLongExtra("ProfileActivity.Key.UserRemoteId", -1L);
        Long lValueOf = (longExtra == -1 || longExtra == 0) ? null : Long.valueOf(longExtra);
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            s9 s9Var = this.s;
            if (s9Var == null) {
                Intrinsics.l("withCurrentUser");
                throw null;
            }
            jLongValue = ((Number) new exq((byte) 16).invoke(s9Var.a.k)).longValue();
        }
        byte b = 0;
        super.U(false);
        szr.f(getOnBackPressedDispatcher(), this, new egn((Object) this, (byte) 28), 2);
        w7i w7iVarB = vbh.B(getLifecycle());
        io6 io6Var = this.t;
        if (io6Var == null) {
            Intrinsics.l("mainDispatcher");
            throw null;
        }
        ln1.f0(w7iVarB, io6Var, null, new lv8(this, jLongValue, continuation, (byte) 10), 2);
        un8 un8Var = new un8(this);
        ln1.f0(vbh.B(getLifecycle()), null, null, new djq(un8Var, k7i.STARTED, ((dms) this.N.getValue()).C6(), (Continuation) null, (Object) this, (byte) 1), 3);
        S(un8Var, new icr(this, b));
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onPause() {
        y.a("ProfileActivity", "onPause");
        super.onPause();
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        zup zupVar = this.K;
        if (zupVar == null) {
            Intrinsics.l("performAuthenticationCheck");
            throw null;
        }
        zupVar.a(this);
        r01.e("My Profile", this);
        ((dms) this.N.getValue()).B6();
        K().d(uo1.PROFILE, true);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
