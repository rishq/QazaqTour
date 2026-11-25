package com.alltrails.alltrails.apiclient;

import defpackage.d03;
import defpackage.dor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class BandwidthSamplingEventListener_Factory implements dor {
    private final dor bandwidthMonitorProvider;

    private BandwidthSamplingEventListener_Factory(dor dorVar) {
        this.bandwidthMonitorProvider = dorVar;
    }

    public static BandwidthSamplingEventListener_Factory create(dor dorVar) {
        return new BandwidthSamplingEventListener_Factory(dorVar);
    }

    public static BandwidthSamplingEventListener newInstance(d03 d03Var) {
        return new BandwidthSamplingEventListener(d03Var);
    }

    @Override // defpackage.eor
    public BandwidthSamplingEventListener get() {
        return newInstance((d03) this.bandwidthMonitorProvider.get());
    }
}
