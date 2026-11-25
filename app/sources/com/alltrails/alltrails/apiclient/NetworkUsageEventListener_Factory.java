package com.alltrails.alltrails.apiclient;

import defpackage.dor;
import defpackage.io6;
import defpackage.ofy;
import defpackage.to6;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkUsageEventListener_Factory implements dor {
    private final dor dispatcherProvider;
    private final dor scopeProvider;
    private final dor telemetryProvider;

    private NetworkUsageEventListener_Factory(dor dorVar, dor dorVar2, dor dorVar3) {
        this.telemetryProvider = dorVar;
        this.scopeProvider = dorVar2;
        this.dispatcherProvider = dorVar3;
    }

    public static NetworkUsageEventListener_Factory create(dor dorVar, dor dorVar2, dor dorVar3) {
        return new NetworkUsageEventListener_Factory(dorVar, dorVar2, dorVar3);
    }

    public static NetworkUsageEventListener newInstance(ofy ofyVar, to6 to6Var, io6 io6Var) {
        return new NetworkUsageEventListener(ofyVar, to6Var, io6Var);
    }

    @Override // defpackage.eor
    public NetworkUsageEventListener get() {
        return newInstance((ofy) this.telemetryProvider.get(), (to6) this.scopeProvider.get(), (io6) this.dispatcherProvider.get());
    }
}
