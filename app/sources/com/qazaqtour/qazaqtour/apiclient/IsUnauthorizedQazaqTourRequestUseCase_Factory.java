package com.qazaqtour.qazaqtour.apiclient;

import defpackage.dor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class IsUnauthorizedQazaqTourRequestUseCase_Factory implements dor {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class InstanceHolder {
        static final IsUnauthorizedQazaqTourRequestUseCase_Factory INSTANCE = new IsUnauthorizedQazaqTourRequestUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static IsUnauthorizedQazaqTourRequestUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IsUnauthorizedQazaqTourRequestUseCase newInstance() {
        return new IsUnauthorizedQazaqTourRequestUseCase();
    }

    @Override // defpackage.eor
    public IsUnauthorizedQazaqTourRequestUseCase get() {
        return newInstance();
    }
}
