package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;
import defpackage.ofy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleAuthTokenRefreshResultLogger_Impl_Factory implements dor {
    private final dor telemetryProvider;

    private HandleAuthTokenRefreshResultLogger_Impl_Factory(dor dorVar) {
        this.telemetryProvider = dorVar;
    }

    public static HandleAuthTokenRefreshResultLogger_Impl_Factory create(dor dorVar) {
        return new HandleAuthTokenRefreshResultLogger_Impl_Factory(dorVar);
    }

    public static HandleAuthTokenRefreshResultLogger.Impl newInstance(ofy ofyVar) {
        return new HandleAuthTokenRefreshResultLogger.Impl(ofyVar);
    }

    @Override // defpackage.eor
    public HandleAuthTokenRefreshResultLogger.Impl get() {
        return newInstance((ofy) this.telemetryProvider.get());
    }
}
