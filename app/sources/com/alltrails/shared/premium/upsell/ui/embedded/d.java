package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.aq0;
import defpackage.jnx;
import defpackage.k530;
import defpackage.lnx;
import defpackage.mnx;
import defpackage.onx;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final aq0 a(onx onxVar) {
        if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
            return aq0.Plus;
        }
        if (Intrinsics.f(onxVar, lnx.INSTANCE)) {
            return aq0.Peak;
        }
        if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
            return aq0.Free;
        }
        k530.a();
        return null;
    }
}
