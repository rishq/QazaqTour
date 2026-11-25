package com.qazaqtour.report.conditions.ui;

import android.os.Bundle;
import defpackage.a930;
import defpackage.b6x;
import defpackage.dy9;
import defpackage.e6x;
import defpackage.el20;
import defpackage.f8q;
import defpackage.g5t;
import defpackage.g7;
import defpackage.gh5;
import defpackage.h5t;
import defpackage.i5t;
import defpackage.ln1;
import defpackage.m3t;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.ofy;
import defpackage.tfj;
import defpackage.tos;
import defpackage.ut3;
import defpackage.v30;
import defpackage.w8r;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ReportConditionsActivity extends mk1 {
    public static final /* synthetic */ int f = 0;
    public el20 c;
    public ofy d;
    public final g7 e = new g7(tos.a.b(h5t.class), new m3t(this, (byte) 0), new w8r(this, 15), new m3t(this, (byte) 1));

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object value;
        i5t i5tVar;
        ut3.w0(this);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("extra_map_local_id", -1L);
        if (longExtra == -1) {
            ofy ofyVar = this.d;
            if (ofyVar == null) {
                Intrinsics.l("telemetry");
                throw null;
            }
            tfj.k(ofyVar.a(), "ReportConditionsActivity", "Missing required extra parameter: extra_map_local_id", null, null, null, 28);
            finish();
        }
        long longExtra2 = getIntent().getLongExtra("extra_trail_remote_id", -1L);
        Long lValueOf = Long.valueOf(longExtra2);
        if (longExtra2 == -1) {
            lValueOf = null;
        }
        v30 v30Var = lValueOf != null ? new v30(lValueOf.longValue()) : null;
        h5t h5tVarS = s();
        b6x b6xVar = h5tVarS.c;
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            i5tVar = (i5t) b6xVar.U4();
            i5tVar.getClass();
        } while (!e6xVar.k(value, i5t.c(i5tVar, longExtra, v30Var, null, null, false, 28)));
        ln1.f0(a930.G(h5tVarS), null, null, new g5t((Object) h5tVarS, (Object) v30Var, continuation, (byte) 0), 3);
        mg5.a(this, new gh5(true, 2097815845, new f8q(this, (byte) 24)));
    }

    public final h5t s() {
        return (h5t) this.e.getValue();
    }
}
