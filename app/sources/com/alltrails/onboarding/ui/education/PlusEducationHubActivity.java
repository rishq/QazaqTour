package com.alltrails.onboarding.ui.education;

import android.os.Bundle;
import defpackage.akq;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.el20;
import defpackage.f3y;
import defpackage.f8q;
import defpackage.ftu;
import defpackage.g7;
import defpackage.gh5;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.p61;
import defpackage.qi9;
import defpackage.qyn;
import defpackage.skq;
import defpackage.tos;
import defpackage.ut3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class PlusEducationHubActivity extends mk1 implements ejf {
    public static final /* synthetic */ int f = 0;
    public qi9 c;
    public el20 d;
    public final g7 e = new g7(tos.a.b(skq.class), new akq(this, (byte) 0), new qyn(this, (byte) 24), new akq(this, (byte) 1));

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.c;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        dy9.b(this, new f3y(0, 0, 0, new ftu((byte) 21)), 1);
        super.onCreate(bundle);
        mg5.a(this, new gh5(true, -317128952, new f8q(this, (byte) 6)));
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        s().B6();
        super.onDestroy();
    }

    public final skq s() {
        return (skq) this.e.getValue();
    }
}
