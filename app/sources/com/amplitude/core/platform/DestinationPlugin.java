package com.amplitude.core.platform;

import defpackage.d33;
import defpackage.k930;
import defpackage.njq;
import defpackage.va0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/core/platform/DestinationPlugin;", "Lcom/amplitude/core/platform/EventPlugin;", "<init>", "()V", "analytics-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class DestinationPlugin implements EventPlugin {
    public va0 d;
    public final njq b = njq.Destination;
    public final k930 c = new k930((byte) 22);
    public final boolean e = true;

    @Override // com.amplitude.core.platform.Plugin
    public void a(va0 va0Var) {
        super.a(va0Var);
        k930 k930Var = this.c;
        k930Var.getClass();
        k930Var.d = va0Var;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final d33 c(d33 d33Var) {
        return null;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
        this.d = va0Var;
    }

    public final va0 g() {
        va0 va0Var = this.d;
        if (va0Var != null) {
            return va0Var;
        }
        Intrinsics.l("amplitude");
        throw null;
    }

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getD() {
        return this.b;
    }
}
