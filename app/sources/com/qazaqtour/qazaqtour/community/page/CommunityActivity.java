package com.qazaqtour.invalid.localmunity.page;

import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.CommunityTab;
import defpackage.a23;
import defpackage.b55;
import defpackage.c55;
import defpackage.dms;
import defpackage.drl;
import defpackage.dy9;
import defpackage.ect;
import defpackage.el20;
import defpackage.fct;
import defpackage.g7;
import defpackage.gct;
import defpackage.gl;
import defpackage.jq6;
import defpackage.k7i;
import defpackage.ln1;
import defpackage.oul;
import defpackage.r45;
import defpackage.s45;
import defpackage.tos;
import defpackage.u8h;
import defpackage.un8;
import defpackage.uo1;
import defpackage.uos;
import defpackage.v23;
import defpackage.vbh;
import defpackage.zup;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class CommunityActivity extends v23 implements a23 {
    public static final /* synthetic */ int N = 0;
    public b55 I;
    public zup J;
    public el20 K;
    public final g7 L;
    public final g7 M;

    public CommunityActivity() {
        r45 r45Var = new r45(this, (byte) 1);
        uos uosVar = tos.a;
        this.L = new g7(uosVar.b(dms.class), new s45(this, (byte) 0), r45Var, new s45(this, (byte) 1));
        this.M = new g7(uosVar.b(c55.class), new s45(this, (byte) 2), new r45(this, (byte) 2), new s45(this, (byte) 3));
    }

    @Override // defpackage.v23
    public final int I() {
        return R.layout.activity_base_bottom_navigation_no_toolbar;
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.ACTIVITY;
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object fctVar;
        super.onCreate(bundle);
        Object obj = null;
        dy9.b(this, null, 3);
        this.f.setVisibility(8);
        un8 un8Var = new un8(this);
        ln1.f0(vbh.B(getLifecycle()), null, null, new gl(un8Var, k7i.STARTED, ((dms) this.L.getValue()).C6(), (Continuation) null, (Object) this, (byte) 14), 3);
        S(un8Var, new r45(this, (byte) 0));
        CommunityTab communityTab = (CommunityTab) getIntent().getParcelableExtra("community_initial_feed_tab");
        b55 b55Var = this.I;
        if (b55Var == null) {
            Intrinsics.l("communityActivityNavigator");
            throw null;
        }
        Intent intent = getIntent();
        intent.getClass();
        u8h u8hVarO = O();
        String stringExtra = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        if (stringExtra != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVarO.b(jq6.i0(u8hVarO.b, tos.b(oul.class)), stringExtra);
                if (!(objB instanceof drl)) {
                    objB = null;
                }
                fctVar = (drl) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            obj = (oul) (fctVar instanceof fct ? null : fctVar);
        }
        b55Var.i((drl) obj, communityTab);
        getIntent().removeExtra("community_initial_feed_tab");
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        zup zupVar = this.J;
        if (zupVar == null) {
            Intrinsics.l("performAuthenticationCheck");
            throw null;
        }
        zupVar.a(this);
        b55 b55Var = this.I;
        if (b55Var == null) {
            Intrinsics.l("communityActivityNavigator");
            throw null;
        }
        b55Var.j();
        ((dms) this.L.getValue()).B6();
        K().d(uo1.ACTIVITY, true);
    }
}
