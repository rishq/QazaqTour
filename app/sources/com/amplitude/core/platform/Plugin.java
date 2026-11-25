package com.amplitude.core.platform;

import defpackage.bb0;
import defpackage.d33;
import defpackage.njq;
import defpackage.va0;
import defpackage.wa0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000:\u0001\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/amplitude/core/platform/Plugin;", "njq", "analytics-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface Plugin {
    default void a(va0 va0Var) {
        e(va0Var);
        wa0 wa0Var = (wa0) va0Var.s.getValue();
        bb0 bb0Var = (bb0) va0Var.q.getValue();
        wa0Var.getClass();
        bb0Var.getClass();
    }

    void e(va0 va0Var);

    njq getType();

    default void b() {
    }

    default d33 c(d33 d33Var) {
        return d33Var;
    }

    default void d(String str) {
    }

    default void f(String str) {
    }
}
