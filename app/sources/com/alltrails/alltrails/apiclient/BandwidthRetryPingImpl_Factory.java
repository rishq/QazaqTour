package com.alltrails.alltrails.apiclient;

import defpackage.dor;
import defpackage.io6;
import defpackage.ofy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class BandwidthRetryPingImpl_Factory implements dor {
    private final dor ioDispatcherProvider;
    private final dor telemetryProvider;

    private BandwidthRetryPingImpl_Factory(dor dorVar, dor dorVar2) {
        this.telemetryProvider = dorVar;
        this.ioDispatcherProvider = dorVar2;
    }

    public static BandwidthRetryPingImpl_Factory create(dor dorVar, dor dorVar2) {
        return new BandwidthRetryPingImpl_Factory(dorVar, dorVar2);
    }

    public static BandwidthRetryPingImpl newInstance(ofy ofyVar, io6 io6Var) {
        return new BandwidthRetryPingImpl(ofyVar, io6Var);
    }

    @Override // defpackage.eor
    public BandwidthRetryPingImpl get() {
        return newInstance((ofy) this.telemetryProvider.get(), (io6) this.ioDispatcherProvider.get());
    }
}
