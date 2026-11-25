package com.amplitude.core.platform.plugins;

import com.amplitude.core.platform.Plugin;
import defpackage.d33;
import defpackage.njq;
import defpackage.va0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/core/platform/plugins/GetAmpliExtrasPlugin;", "Lcom/amplitude/core/platform/Plugin;", "<init>", "()V", "analytics-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GetAmpliExtrasPlugin implements Plugin {
    public final njq b = njq.Enrichment;

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getB() {
        return this.b;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final d33 c(d33 d33Var) {
        return d33Var;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
    }
}
