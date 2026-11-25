package com.amplitude.core.platform.plugins;

import com.amplitude.core.platform.DestinationPlugin;
import defpackage.d33;
import defpackage.gya;
import defpackage.hag;
import defpackage.hya;
import defpackage.io6;
import defpackage.iya;
import defpackage.ln1;
import defpackage.oa0;
import defpackage.to6;
import defpackage.va0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/core/platform/plugins/AmplitudeDestination;", "Lcom/amplitude/core/platform/DestinationPlugin;", "<init>", "()V", "analytics-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AmplitudeDestination extends DestinationPlugin {
    public iya f;
    public hag g;

    @Override // com.amplitude.core.platform.DestinationPlugin, com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        super.a(va0Var);
        iya iyaVar = new iya(va0Var);
        this.f = iyaVar;
        iyaVar.i = true;
        va0 va0Var2 = iyaVar.a;
        io6 io6Var = va0Var2.f;
        hya hyaVar = new hya(iyaVar, null);
        to6 to6Var = iyaVar.f;
        ln1.f0(to6Var, io6Var, null, hyaVar, 2);
        ln1.f0(to6Var, va0Var2.e, null, new gya(iyaVar, null), 2);
        this.g = new hag(va0Var.d(), va0Var, va0Var.f(), va0Var.a, this);
        IdentityEventSender identityEventSender = new IdentityEventSender();
        g();
        this.c.d(identityEventSender);
    }

    public final void h(d33 d33Var) {
        if (d33Var.a != null || d33Var.b != null) {
            ln1.f0(g().c, g().f, null, new oa0((Object) this, (Object) d33Var, (Continuation) null, (byte) 4), 2);
        } else {
            g().f().warn("Event is invalid for missing information like userId and deviceId. Dropping event: " + d33Var.a());
        }
    }
}
