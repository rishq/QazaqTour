package com.alltrails.model.filter;

import defpackage.jg3;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/alltrails/model/filter/AroundPointFilter;", "", "latitude", "", "longitude", "radiusMeters", "isNearby", "", "provider", "", "<init>", "(DDLjava/lang/Double;ZLjava/lang/String;)V", "getLatitude", "()D", "getLongitude", "getRadiusMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "getProvider", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(DDLjava/lang/Double;ZLjava/lang/String;)Lcom/alltrails/model/filter/AroundPointFilter;", "equals", "other", "hashCode", "", "toString", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class AroundPointFilter {
    private final boolean isNearby;
    private final double latitude;
    private final double longitude;
    private final String provider;
    private final Double radiusMeters;

    public /* synthetic */ AroundPointFilter(double d, double d2, Double d3, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str);
    }

    public static /* synthetic */ AroundPointFilter copy$default(AroundPointFilter aroundPointFilter, double d, double d2, Double d3, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d = aroundPointFilter.latitude;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = aroundPointFilter.longitude;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = aroundPointFilter.radiusMeters;
        }
        Double d6 = d3;
        if ((i & 8) != 0) {
            z = aroundPointFilter.isNearby;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str = aroundPointFilter.provider;
        }
        return aroundPointFilter.copy(d4, d5, d6, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRadiusMeters() {
        return this.radiusMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNearby() {
        return this.isNearby;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    public final AroundPointFilter copy(double latitude, double longitude, Double radiusMeters, boolean isNearby, String provider) {
        return new AroundPointFilter(latitude, longitude, radiusMeters, isNearby, provider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AroundPointFilter)) {
            return false;
        }
        AroundPointFilter aroundPointFilter = (AroundPointFilter) other;
        return Double.compare(this.latitude, aroundPointFilter.latitude) == 0 && Double.compare(this.longitude, aroundPointFilter.longitude) == 0 && Intrinsics.f(this.radiusMeters, aroundPointFilter.radiusMeters) && this.isNearby == aroundPointFilter.isNearby && Intrinsics.f(this.provider, aroundPointFilter.provider);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final Double getRadiusMeters() {
        return this.radiusMeters;
    }

    public int hashCode() {
        int iA = jg3.a(this.longitude, Double.hashCode(this.latitude) * 31, 31);
        Double d = this.radiusMeters;
        int iB = jg3.b((iA + (d == null ? 0 : d.hashCode())) * 31, 31, this.isNearby);
        String str = this.provider;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final boolean isNearby() {
        return this.isNearby;
    }

    public String toString() {
        double d = this.latitude;
        double d2 = this.longitude;
        Double d3 = this.radiusMeters;
        boolean z = this.isNearby;
        String str = this.provider;
        StringBuilder sbT = rr4.t("AroundPointFilter(latitude=", d, ", longitude=");
        sbT.append(d2);
        sbT.append(", radiusMeters=");
        sbT.append(d3);
        sbT.append(", isNearby=");
        sbT.append(z);
        sbT.append(", provider=");
        sbT.append(str);
        sbT.append(")");
        return sbT.toString();
    }

    public AroundPointFilter(double d, double d2, Double d3, boolean z, String str) {
        this.latitude = d;
        this.longitude = d2;
        this.radiusMeters = d3;
        this.isNearby = z;
        this.provider = str;
    }
}
