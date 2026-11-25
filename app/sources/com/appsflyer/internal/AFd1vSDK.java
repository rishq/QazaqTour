package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1vSDK implements AFd1uSDK {
    private final AFc1cSDK getMonetizationNetwork;

    public AFd1vSDK(AFc1cSDK aFc1cSDK) {
        aFc1cSDK.getClass();
        this.getMonetizationNetwork = aFc1cSDK;
    }

    @Override // com.appsflyer.internal.AFd1uSDK
    public final void getMonetizationNetwork(byte[] bArr, Map<String, String> map, int i) {
        bArr.getClass();
        if (new AFd1tSDK(bArr, map, 2000).AFAdRevenueData()) {
            this.getMonetizationNetwork.getCurrencyIso4217Code();
        }
    }
}
