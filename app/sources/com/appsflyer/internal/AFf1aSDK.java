package com.appsflyer.internal;

import defpackage.coi;
import defpackage.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1aSDK {
    public final boolean getMediationNetwork;
    public final long getMonetizationNetwork;
    public final String getRevenue;

    public AFf1aSDK(String str, long j, boolean z) {
        str.getClass();
        this.getRevenue = str;
        this.getMonetizationNetwork = j;
        this.getMediationNetwork = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFf1aSDK)) {
            return false;
        }
        AFf1aSDK aFf1aSDK = (AFf1aSDK) obj;
        return Intrinsics.f(this.getRevenue, aFf1aSDK.getRevenue) && this.getMonetizationNetwork == aFf1aSDK.getMonetizationNetwork && this.getMediationNetwork == aFf1aSDK.getMediationNetwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iB = u.b(this.getRevenue.hashCode() * 31, 31, this.getMonetizationNetwork);
        boolean z = this.getMediationNetwork;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iB + r4;
    }

    public final String toString() {
        String str = this.getRevenue;
        long j = this.getMonetizationNetwork;
        return coi.m(u.t(j, "AFUninstallToken(token=", str, ", receivedTime="), ", isQueued=", this.getMediationNetwork, ")");
    }
}
