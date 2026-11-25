package com.alltrails.feature.trip.assistant.ui;

import android.os.Bundle;
import defpackage.aqu;
import defpackage.baw;
import defpackage.bv00;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.gh5;
import defpackage.jiu;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.myh;
import defpackage.p61;
import defpackage.qi9;
import defpackage.ut3;
import defpackage.uw00;
import defpackage.uwl;
import defpackage.v2y;
import defpackage.x4w;
import defpackage.xgw;
import defpackage.xj00;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class TripAssistantActivity extends mk1 implements ejf {
    public static final /* synthetic */ int k = 0;
    public aqu c;
    public bv00 d;
    public uwl e;
    public jiu f;
    public baw g;
    public xgw h;
    public qi9 i;
    public final v2y j = myh.b(new x4w(this, this, 4));

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.i;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        mg5.a(this, new gh5(true, 1845167252, new xj00(this, (byte) 1)));
    }

    public final uw00 s() {
        return (uw00) this.j.getValue();
    }
}
