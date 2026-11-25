package com.appsflyer.internal;

import com.google.android.gms.appset.AppSetIdInfo;
import defpackage.l7o;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements AFd1xSDK.AFa1vSDK, AFf1mSDK, l7o {
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj) {
        this.b = obj;
    }

    @Override // com.appsflyer.internal.AFd1xSDK.AFa1vSDK
    public void onConfigurationChanged(boolean z) {
        ((AFa1ySDK) this.b).getMediationNetwork(z);
    }

    @Override // com.appsflyer.internal.AFf1mSDK
    public void onRemoteConfigUpdateFinished(AFf1pSDK aFf1pSDK) {
        ((AFa1ySDK) this.b).AFAdRevenueData(aFf1pSDK);
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        AFb1cSDK.getMonetizationNetwork((AFb1cSDK) this.b, (AppSetIdInfo) obj);
    }
}
