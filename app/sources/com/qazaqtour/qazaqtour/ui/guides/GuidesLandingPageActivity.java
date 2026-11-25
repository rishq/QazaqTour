package com.qazaqtour.qazaqtour.ui.guides;

import android.os.Bundle;
import defpackage.dy9;
import defpackage.eef;
import defpackage.el20;
import defpackage.fef;
import defpackage.g7;
import defpackage.gh5;
import defpackage.i4w;
import defpackage.k7i;
import defpackage.ln1;
import defpackage.mg5;
import defpackage.nff;
import defpackage.s36;
import defpackage.s7c;
import defpackage.tos;
import defpackage.un8;
import defpackage.vbh;
import defpackage.ycd;
import defpackage.z13;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class GuidesLandingPageActivity extends z13 {
    public static final /* synthetic */ int s = 0;
    public el20 q;
    public final g7 r = new g7(tos.a.b(nff.class), new fef(this, (byte) 0), new s7c(this, 20), new fef(this, (byte) 1));

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        un8 un8Var = new un8(this);
        g7 g7Var = this.r;
        i4w i4wVarC6 = ((nff) g7Var.getValue()).C6();
        ln1.f0(vbh.B(getLifecycle()), null, null, new s36(un8Var, k7i.STARTED, (ycd) i4wVarC6, (Continuation) null, (Object) this, (byte) 29), 3);
        ((nff) g7Var.getValue()).E6();
        mg5.a(this, new gh5(true, 1677619248, new eef(this, (byte) 0)));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
