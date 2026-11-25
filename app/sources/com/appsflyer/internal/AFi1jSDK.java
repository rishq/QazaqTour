package com.appsflyer.internal;

import defpackage.fbu;
import defpackage.jg3;
import defpackage.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFi1jSDK {
    public final String AFAdRevenueData;
    public final long getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final String getRevenue;

    public AFi1jSDK(long j, long j2, String str, String str2) {
        this.getMediationNetwork = j;
        this.getCurrencyIso4217Code = j2;
        this.getRevenue = str;
        this.AFAdRevenueData = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFi1jSDK)) {
            return false;
        }
        AFi1jSDK aFi1jSDK = (AFi1jSDK) obj;
        return this.getMediationNetwork == aFi1jSDK.getMediationNetwork && this.getCurrencyIso4217Code == aFi1jSDK.getCurrencyIso4217Code && Intrinsics.f(this.getRevenue, aFi1jSDK.getRevenue) && Intrinsics.f(this.AFAdRevenueData, aFi1jSDK.AFAdRevenueData);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.getMediationNetwork) * 31, 31, this.getCurrencyIso4217Code);
        String str = this.getRevenue;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.AFAdRevenueData;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        long j = this.getMediationNetwork;
        long j2 = this.getCurrencyIso4217Code;
        String str = this.getRevenue;
        String str2 = this.AFAdRevenueData;
        StringBuilder sbP = fbu.p(j, "PlayIntegrityApiData(piaTimestamp=", ", ttrMillis=");
        jg3.j(j2, ", piaToken=", str, sbP);
        return u.q(sbP, ", errorCode=", str2, ")");
    }
}
