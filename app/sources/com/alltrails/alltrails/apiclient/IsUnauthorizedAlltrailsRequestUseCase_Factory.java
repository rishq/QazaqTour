package com.alltrails.alltrails.apiclient;

import defpackage.dor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class IsUnauthorizedAlltrailsRequestUseCase_Factory implements dor {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class InstanceHolder {
        static final IsUnauthorizedAlltrailsRequestUseCase_Factory INSTANCE = new IsUnauthorizedAlltrailsRequestUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static IsUnauthorizedAlltrailsRequestUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IsUnauthorizedAlltrailsRequestUseCase newInstance() {
        return new IsUnauthorizedAlltrailsRequestUseCase();
    }

    @Override // defpackage.eor
    public IsUnauthorizedAlltrailsRequestUseCase get() {
        return newInstance();
    }
}
