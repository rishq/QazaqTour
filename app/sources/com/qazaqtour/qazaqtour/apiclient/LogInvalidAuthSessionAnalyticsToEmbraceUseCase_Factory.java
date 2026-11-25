package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;
import defpackage.ofy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class LogInvalidAuthSessionAnalyticsToEmbraceUseCase_Factory implements dor {
    private final dor telemetryProvider;

    private LogInvalidAuthSessionAnalyticsToEmbraceUseCase_Factory(dor dorVar) {
        this.telemetryProvider = dorVar;
    }

    public static LogInvalidAuthSessionAnalyticsToEmbraceUseCase_Factory create(dor dorVar) {
        return new LogInvalidAuthSessionAnalyticsToEmbraceUseCase_Factory(dorVar);
    }

    public static LogInvalidAuthSessionAnalyticsToEmbraceUseCase newInstance(ofy ofyVar) {
        return new LogInvalidAuthSessionAnalyticsToEmbraceUseCase(ofyVar);
    }

    @Override // defpackage.eor
    public LogInvalidAuthSessionAnalyticsToEmbraceUseCase get() {
        return newInstance((ofy) this.telemetryProvider.get());
    }
}
