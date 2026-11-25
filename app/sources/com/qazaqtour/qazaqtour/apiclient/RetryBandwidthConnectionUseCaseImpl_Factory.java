package com.qazaqtour.qazaqtour.apiclient;

import defpackage.d03;
import defpackage.dor;
import defpackage.ene;
import defpackage.hz0;
import defpackage.rmj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class RetryBandwidthConnectionUseCaseImpl_Factory implements dor {
    private final dor analyticsLoggerProvider;
    private final dor bandwidthMonitorProvider;
    private final dor bandwidthRetryPingProvider;
    private final dor getCurrentNetworkConstraintTierUseCaseProvider;
    private final dor lowBandwidthDetectionEnabledProvider;

    private RetryBandwidthConnectionUseCaseImpl_Factory(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4, dor dorVar5) {
        this.bandwidthRetryPingProvider = dorVar;
        this.bandwidthMonitorProvider = dorVar2;
        this.lowBandwidthDetectionEnabledProvider = dorVar3;
        this.getCurrentNetworkConstraintTierUseCaseProvider = dorVar4;
        this.analyticsLoggerProvider = dorVar5;
    }

    public static RetryBandwidthConnectionUseCaseImpl_Factory create(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4, dor dorVar5) {
        return new RetryBandwidthConnectionUseCaseImpl_Factory(dorVar, dorVar2, dorVar3, dorVar4, dorVar5);
    }

    public static RetryBandwidthConnectionUseCaseImpl newInstance(BandwidthRetryPing bandwidthRetryPing, d03 d03Var, rmj rmjVar, ene eneVar, hz0 hz0Var) {
        return new RetryBandwidthConnectionUseCaseImpl(bandwidthRetryPing, d03Var, rmjVar, eneVar, hz0Var);
    }

    @Override // defpackage.eor
    public RetryBandwidthConnectionUseCaseImpl get() {
        return newInstance((BandwidthRetryPing) this.bandwidthRetryPingProvider.get(), (d03) this.bandwidthMonitorProvider.get(), (rmj) this.lowBandwidthDetectionEnabledProvider.get(), (ene) this.getCurrentNetworkConstraintTierUseCaseProvider.get(), (hz0) this.analyticsLoggerProvider.get());
    }
}
