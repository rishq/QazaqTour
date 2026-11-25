package com.alltrails.alltrails.apiclient;

import defpackage.dor;
import defpackage.far;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class SwitchApiEnvironmentInterceptor_Factory implements dor {
    private final dor proceedHandlingIOExceptionProvider;

    private SwitchApiEnvironmentInterceptor_Factory(dor dorVar) {
        this.proceedHandlingIOExceptionProvider = dorVar;
    }

    public static SwitchApiEnvironmentInterceptor_Factory create(dor dorVar) {
        return new SwitchApiEnvironmentInterceptor_Factory(dorVar);
    }

    public static SwitchApiEnvironmentInterceptor newInstance(far farVar) {
        return new SwitchApiEnvironmentInterceptor(farVar);
    }

    @Override // defpackage.eor
    public SwitchApiEnvironmentInterceptor get() {
        return newInstance((far) this.proceedHandlingIOExceptionProvider.get());
    }
}
