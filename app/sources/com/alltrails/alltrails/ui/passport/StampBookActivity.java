package com.alltrails.alltrails.ui.passport;

import android.os.Bundle;
import defpackage.djq;
import defpackage.dy9;
import defpackage.e1s;
import defpackage.el20;
import defpackage.g0x;
import defpackage.g7;
import defpackage.gh5;
import defpackage.h0x;
import defpackage.i0x;
import defpackage.k7i;
import defpackage.ln1;
import defpackage.mg5;
import defpackage.tos;
import defpackage.un8;
import defpackage.vbh;
import defpackage.y0x;
import defpackage.ycd;
import defpackage.z13;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class StampBookActivity extends z13 {
    public static final /* synthetic */ int s = 0;
    public el20 q;
    public final g7 r = new g7(tos.a.b(y0x.class), new i0x(this, (byte) 0), new h0x(this, (byte) 0), new i0x(this, (byte) 1));

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        un8 un8Var = new un8(this);
        e1s e1sVar = ((y0x) this.r.getValue()).h;
        ln1.f0(vbh.B(getLifecycle()), null, null, new djq(un8Var, k7i.STARTED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 21), 3);
        dy9.b(this, null, 3);
        mg5.a(this, new gh5(true, 1487619499, new g0x(this, (byte) 0)));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
