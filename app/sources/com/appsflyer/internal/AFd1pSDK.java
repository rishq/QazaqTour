package com.appsflyer.internal;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFd1pSDK {
    public static boolean getCurrencyIso4217Code(String str, String str2) {
        str.getClass();
        str2.getClass();
        int mediationNetwork = AFk1xSDK.getMediationNetwork(str);
        int mediationNetwork2 = AFk1xSDK.getMediationNetwork(str2);
        Pair<Integer, Integer> monetizationNetwork = AFd1rSDK.getMonetizationNetwork(str2);
        Pair<Integer, Integer> pairAFAdRevenueData = AFd1rSDK.AFAdRevenueData(str2);
        if (mediationNetwork2 != -1 && monetizationNetwork == null) {
            return mediationNetwork2 == mediationNetwork;
        }
        if (pairAFAdRevenueData != null) {
            return ((Number) pairAFAdRevenueData.b).intValue() <= mediationNetwork && mediationNetwork <= ((Number) pairAFAdRevenueData.c).intValue();
        }
        return monetizationNetwork != null && ((Number) monetizationNetwork.b).intValue() <= mediationNetwork && mediationNetwork <= ((Number) monetizationNetwork.c).intValue();
    }
}
