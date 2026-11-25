package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;
import defpackage.ene;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkConstraintAwareTimeoutInterceptor_Factory implements dor {
    private final dor constraintTierUseCaseProvider;

    private NetworkConstraintAwareTimeoutInterceptor_Factory(dor dorVar) {
        this.constraintTierUseCaseProvider = dorVar;
    }

    public static NetworkConstraintAwareTimeoutInterceptor_Factory create(dor dorVar) {
        return new NetworkConstraintAwareTimeoutInterceptor_Factory(dorVar);
    }

    public static NetworkConstraintAwareTimeoutInterceptor newInstance(ene eneVar) {
        return new NetworkConstraintAwareTimeoutInterceptor(eneVar);
    }

    @Override // defpackage.eor
    public NetworkConstraintAwareTimeoutInterceptor get() {
        return newInstance((ene) this.constraintTierUseCaseProvider.get());
    }
}
