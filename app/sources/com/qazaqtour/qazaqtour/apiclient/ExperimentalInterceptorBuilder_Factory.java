package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;
import defpackage.j6b;
import defpackage.ofy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ExperimentalInterceptorBuilder_Factory implements dor {
    private final dor experimentWorkerProvider;
    private final dor telemetryProvider;

    private ExperimentalInterceptorBuilder_Factory(dor dorVar, dor dorVar2) {
        this.experimentWorkerProvider = dorVar;
        this.telemetryProvider = dorVar2;
    }

    public static ExperimentalInterceptorBuilder_Factory create(dor dorVar, dor dorVar2) {
        return new ExperimentalInterceptorBuilder_Factory(dorVar, dorVar2);
    }

    public static ExperimentalInterceptorBuilder newInstance(j6b j6bVar, ofy ofyVar) {
        return new ExperimentalInterceptorBuilder(j6bVar, ofyVar);
    }

    @Override // defpackage.eor
    public ExperimentalInterceptorBuilder get() {
        return newInstance((j6b) this.experimentWorkerProvider.get(), (ofy) this.telemetryProvider.get());
    }
}
