package com.qazaqtour.qazaqtour.track.util;

import defpackage.dor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleRecorderContentUseCase_Factory implements dor {
    private final dor recorderContentManagerProvider;

    private SimpleRecorderContentUseCase_Factory(dor dorVar) {
        this.recorderContentManagerProvider = dorVar;
    }

    public static SimpleRecorderContentUseCase_Factory create(dor dorVar) {
        return new SimpleRecorderContentUseCase_Factory(dorVar);
    }

    public static SimpleRecorderContentUseCase newInstance(SimpleRecorderContentManager simpleRecorderContentManager) {
        return new SimpleRecorderContentUseCase(simpleRecorderContentManager);
    }

    @Override // defpackage.eor
    public SimpleRecorderContentUseCase get() {
        return newInstance((SimpleRecorderContentManager) this.recorderContentManagerProvider.get());
    }
}
