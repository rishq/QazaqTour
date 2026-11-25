package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;
import defpackage.far;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceInformationServiceRequestInterceptor_Factory implements dor {
    private final dor proceedHandlingIOExceptionProvider;

    private DeviceInformationServiceRequestInterceptor_Factory(dor dorVar) {
        this.proceedHandlingIOExceptionProvider = dorVar;
    }

    public static DeviceInformationServiceRequestInterceptor_Factory create(dor dorVar) {
        return new DeviceInformationServiceRequestInterceptor_Factory(dorVar);
    }

    public static DeviceInformationServiceRequestInterceptor newInstance(far farVar) {
        return new DeviceInformationServiceRequestInterceptor(farVar);
    }

    @Override // defpackage.eor
    public DeviceInformationServiceRequestInterceptor get() {
        return newInstance((far) this.proceedHandlingIOExceptionProvider.get());
    }
}
