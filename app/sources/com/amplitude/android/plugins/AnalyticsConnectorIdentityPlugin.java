package com.amplitude.android.plugins;

import com.amplitude.core.platform.ObservePlugin;
import defpackage.ge;
import defpackage.j740;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.tb0;
import defpackage.va0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/android/plugins/AnalyticsConnectorIdentityPlugin;", "Lcom/amplitude/core/platform/ObservePlugin;", "<init>", "()V", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AnalyticsConnectorIdentityPlugin extends ObservePlugin {
    public va0 c;
    public jc0 d;

    @Override // com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        super.a(va0Var);
        String str = va0Var.a.e;
        Object obj = jc0.c;
        this.d = j740.E(str);
        tb0.a.b(va0Var, new ge(this, va0Var, (byte) 2));
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void d(String str) {
        tb0 tb0Var = tb0.a;
        va0 va0Var = this.c;
        if (va0Var != null) {
            tb0Var.b(va0Var, new kc0(this, str, (byte) 0));
        } else {
            Intrinsics.l("amplitude");
            throw null;
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
        this.c = va0Var;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void f(String str) {
        tb0 tb0Var = tb0.a;
        va0 va0Var = this.c;
        if (va0Var != null) {
            tb0Var.b(va0Var, new kc0(this, str, (byte) 1));
        } else {
            Intrinsics.l("amplitude");
            throw null;
        }
    }
}
