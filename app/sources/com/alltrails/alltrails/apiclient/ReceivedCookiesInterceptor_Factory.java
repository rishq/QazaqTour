package com.alltrails.alltrails.apiclient;

import defpackage.dor;
import defpackage.far;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ReceivedCookiesInterceptor_Factory implements dor {
    private final dor proceedHandlingIOExceptionProvider;

    private ReceivedCookiesInterceptor_Factory(dor dorVar) {
        this.proceedHandlingIOExceptionProvider = dorVar;
    }

    public static ReceivedCookiesInterceptor_Factory create(dor dorVar) {
        return new ReceivedCookiesInterceptor_Factory(dorVar);
    }

    public static ReceivedCookiesInterceptor newInstance(far farVar) {
        return new ReceivedCookiesInterceptor(farVar);
    }

    @Override // defpackage.eor
    public ReceivedCookiesInterceptor get() {
        return newInstance((far) this.proceedHandlingIOExceptionProvider.get());
    }
}
