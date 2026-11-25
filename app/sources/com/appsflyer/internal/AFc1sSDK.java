package com.appsflyer.internal;

import defpackage.d6e;
import defpackage.fbu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFc1sSDK {
    final String AFAdRevenueData;
    final List<AFe1pSDK> getMediationNetwork;
    final int getMonetizationNetwork;

    /* JADX WARN: Multi-variable type inference failed */
    public AFc1sSDK(String str, List<? extends AFe1pSDK> list, int i) {
        str.getClass();
        list.getClass();
        this.AFAdRevenueData = str;
        this.getMediationNetwork = list;
        this.getMonetizationNetwork = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFc1sSDK)) {
            return false;
        }
        AFc1sSDK aFc1sSDK = (AFc1sSDK) obj;
        return Intrinsics.f(this.AFAdRevenueData, aFc1sSDK.AFAdRevenueData) && Intrinsics.f(this.getMediationNetwork, aFc1sSDK.getMediationNetwork) && this.getMonetizationNetwork == aFc1sSDK.getMonetizationNetwork;
    }

    public final int hashCode() {
        return Integer.hashCode(this.getMonetizationNetwork) + fbu.b(this.AFAdRevenueData.hashCode() * 31, 31, this.getMediationNetwork);
    }

    public final String toString() {
        String str = this.AFAdRevenueData;
        List<AFe1pSDK> list = this.getMediationNetwork;
        int i = this.getMonetizationNetwork;
        StringBuilder sb = new StringBuilder("StorageConfigTypeEntry(cacheDirName=");
        sb.append(str);
        sb.append(", eventTypes=");
        sb.append(list);
        sb.append(", maxCapacity=");
        return d6e.q(sb, ")", i);
    }
}
