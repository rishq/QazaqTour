package com.qazaqtour.qazaqtour.ui.hiketogether;

import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import defpackage.ae0;
import defpackage.byx;
import defpackage.dy9;
import defpackage.el20;
import defpackage.f3y;
import defpackage.fs6;
import defpackage.g7;
import defpackage.gh5;
import defpackage.hsf;
import defpackage.krf;
import defpackage.mg5;
import defpackage.pbf;
import defpackage.ri1;
import defpackage.tos;
import defpackage.u;
import defpackage.uos;
import defpackage.z13;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class HikeTogetherEventActivity extends z13 {
    public static final /* synthetic */ int t = 0;
    public el20 q;
    public final g7 r;
    public final g7 s;

    public HikeTogetherEventActivity() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: irf
            public final /* synthetic */ HikeTogetherEventActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                HikeTogetherEventActivity hikeTogetherEventActivity = this.c;
                switch (b2) {
                    case 0:
                        int i = HikeTogetherEventActivity.t;
                        el20 el20Var = hikeTogetherEventActivity.q;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = HikeTogetherEventActivity.t;
                        el20 el20Var2 = hikeTogetherEventActivity.q;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        uos uosVar = tos.a;
        final byte b2 = 1;
        this.r = new g7(uosVar.b(hsf.class), new krf(this, b), function0, new krf(this, b2));
        this.s = new g7(uosVar.b(fs6.class), new krf(this, (byte) 2), new Function0(this) { // from class: irf
            public final /* synthetic */ HikeTogetherEventActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                HikeTogetherEventActivity hikeTogetherEventActivity = this.c;
                switch (b3) {
                    case 0:
                        int i = HikeTogetherEventActivity.t;
                        el20 el20Var = hikeTogetherEventActivity.q;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        int i2 = HikeTogetherEventActivity.t;
                        el20 el20Var2 = hikeTogetherEventActivity.q;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        }, new krf(this, (byte) 3));
    }

    public static String K(String str) {
        String websiteHost = ri1.a.c().getWebsiteHost();
        if (StringsKt.T(websiteHost)) {
            websiteHost = "invalid.local";
        }
        return u.k("https://", websiteHost, "/event/", str, "?utm_campaign=mobile-android");
    }

    public final hsf H() {
        return (hsf) this.r.getValue();
    }

    public final ae0 I() {
        String stringExtra = getIntent().getStringExtra("hike_together_entry_point");
        Object obj = null;
        if (stringExtra == null) {
            return null;
        }
        for (Object obj2 : ae0.getEntries()) {
            if (Intrinsics.f(((ae0) obj2).name(), stringExtra)) {
                obj = obj2;
                break;
            }
        }
        return (ae0) obj;
    }

    public final String J() {
        String stringExtra = getIntent().getStringExtra("hike_together_event_id");
        if (stringExtra != null) {
            if (StringsKt.T(stringExtra)) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return null;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String strJ = J();
        if (strJ == null) {
            finish();
            return;
        }
        boolean z = bundle == null && getIntent().getBooleanExtra("hike_together_event_created", false);
        byte b = 3;
        dy9.a(this, new f3y(0, 0, 1, new byx(b)), new f3y(0, 0, 1, new byx(b)));
        mg5.a(this, new gh5(true, 1357075534, new pbf(this, b)));
        H().C6(strJ, I(), getIntent().getBooleanExtra("hike_together_from_invite", false), z);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        String strJ = J();
        if (strJ == null) {
            return;
        }
        H().C6(strJ, I(), getIntent().getBooleanExtra("hike_together_from_invite", false), intent.getBooleanExtra("hike_together_event_created", false));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
