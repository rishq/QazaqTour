package com.qazaqtour.qazaqtour.apiclient;

import android.content.res.Resources;
import defpackage.dor;
import defpackage.far;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigInformationServiceRequestInterceptor_Factory implements dor {
    private final dor appVersionProvider;
    private final dor osVersionProvider;
    private final dor proceedHandlingIOExceptionProvider;
    private final dor resourcesProvider;

    private ConfigInformationServiceRequestInterceptor_Factory(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4) {
        this.resourcesProvider = dorVar;
        this.appVersionProvider = dorVar2;
        this.osVersionProvider = dorVar3;
        this.proceedHandlingIOExceptionProvider = dorVar4;
    }

    public static ConfigInformationServiceRequestInterceptor_Factory create(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4) {
        return new ConfigInformationServiceRequestInterceptor_Factory(dorVar, dorVar2, dorVar3, dorVar4);
    }

    public static ConfigInformationServiceRequestInterceptor newInstance(Resources resources, String str, String str2, far farVar) {
        return new ConfigInformationServiceRequestInterceptor(resources, str, str2, farVar);
    }

    @Override // defpackage.eor
    public ConfigInformationServiceRequestInterceptor get() {
        return newInstance((Resources) this.resourcesProvider.get(), (String) this.appVersionProvider.get(), (String) this.osVersionProvider.get(), (far) this.proceedHandlingIOExceptionProvider.get());
    }
}
