package com.qazaqtour.model.filter;

import defpackage.veb;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b*\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017¨\u0006-"}, d2 = {"Lcom/qazaqtour/model/filter/LocationFilter;", "", "Lcom/qazaqtour/model/filter/AroundPointFilter;", "aroundPoint", "Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "boundingBox", "Lveb;", "exploreLocation", "centerPoint", "exploreBox", "", "forceGeocodingLookup", "<init>", "(Lcom/qazaqtour/model/filter/AroundPointFilter;Lcom/qazaqtour/model/filter/BoundingBoxFilter;Lveb;Lcom/qazaqtour/model/filter/AroundPointFilter;Lcom/qazaqtour/model/filter/BoundingBoxFilter;Z)V", "component1", "()Lcom/qazaqtour/model/filter/AroundPointFilter;", "component2", "()Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "component3", "()Lveb;", "component4", "component5", "component6", "()Z", "copy", "(Lcom/qazaqtour/model/filter/AroundPointFilter;Lcom/qazaqtour/model/filter/BoundingBoxFilter;Lveb;Lcom/qazaqtour/model/filter/AroundPointFilter;Lcom/qazaqtour/model/filter/BoundingBoxFilter;Z)Lcom/qazaqtour/model/filter/LocationFilter;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/qazaqtour/model/filter/AroundPointFilter;", "getAroundPoint", "Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "getBoundingBox", "Lveb;", "getExploreLocation", "getCenterPoint", "getExploreBox", "Z", "getForceGeocodingLookup", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class LocationFilter {
    private final AroundPointFilter aroundPoint;
    private final BoundingBoxFilter boundingBox;
    private final AroundPointFilter centerPoint;
    private final BoundingBoxFilter exploreBox;
    private final veb exploreLocation;
    private final boolean forceGeocodingLookup;

    public /* synthetic */ LocationFilter(AroundPointFilter aroundPointFilter, BoundingBoxFilter boundingBoxFilter, veb vebVar, AroundPointFilter aroundPointFilter2, BoundingBoxFilter boundingBoxFilter2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : aroundPointFilter, (i & 2) != 0 ? null : boundingBoxFilter, (i & 4) != 0 ? null : vebVar, (i & 8) != 0 ? null : aroundPointFilter2, (i & 16) != 0 ? null : boundingBoxFilter2, (i & 32) != 0 ? false : z);
    }

    public static /* synthetic */ LocationFilter copy$default(LocationFilter locationFilter, AroundPointFilter aroundPointFilter, BoundingBoxFilter boundingBoxFilter, veb vebVar, AroundPointFilter aroundPointFilter2, BoundingBoxFilter boundingBoxFilter2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            aroundPointFilter = locationFilter.aroundPoint;
        }
        if ((i & 2) != 0) {
            boundingBoxFilter = locationFilter.boundingBox;
        }
        if ((i & 4) != 0) {
            vebVar = locationFilter.exploreLocation;
        }
        if ((i & 8) != 0) {
            aroundPointFilter2 = locationFilter.centerPoint;
        }
        if ((i & 16) != 0) {
            boundingBoxFilter2 = locationFilter.exploreBox;
        }
        if ((i & 32) != 0) {
            z = locationFilter.forceGeocodingLookup;
        }
        BoundingBoxFilter boundingBoxFilter3 = boundingBoxFilter2;
        boolean z2 = z;
        return locationFilter.copy(aroundPointFilter, boundingBoxFilter, vebVar, aroundPointFilter2, boundingBoxFilter3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AroundPointFilter getAroundPoint() {
        return this.aroundPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BoundingBoxFilter getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final veb getExploreLocation() {
        return this.exploreLocation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AroundPointFilter getCenterPoint() {
        return this.centerPoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BoundingBoxFilter getExploreBox() {
        return this.exploreBox;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getForceGeocodingLookup() {
        return this.forceGeocodingLookup;
    }

    public final LocationFilter copy(AroundPointFilter aroundPoint, BoundingBoxFilter boundingBox, veb exploreLocation, AroundPointFilter centerPoint, BoundingBoxFilter exploreBox, boolean forceGeocodingLookup) {
        return new LocationFilter(aroundPoint, boundingBox, exploreLocation, centerPoint, exploreBox, forceGeocodingLookup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationFilter)) {
            return false;
        }
        LocationFilter locationFilter = (LocationFilter) other;
        return Intrinsics.f(this.aroundPoint, locationFilter.aroundPoint) && Intrinsics.f(this.boundingBox, locationFilter.boundingBox) && Intrinsics.f(this.exploreLocation, locationFilter.exploreLocation) && Intrinsics.f(this.centerPoint, locationFilter.centerPoint) && Intrinsics.f(this.exploreBox, locationFilter.exploreBox) && this.forceGeocodingLookup == locationFilter.forceGeocodingLookup;
    }

    public final AroundPointFilter getAroundPoint() {
        return this.aroundPoint;
    }

    public final BoundingBoxFilter getBoundingBox() {
        return this.boundingBox;
    }

    public final AroundPointFilter getCenterPoint() {
        return this.centerPoint;
    }

    public final BoundingBoxFilter getExploreBox() {
        return this.exploreBox;
    }

    public final veb getExploreLocation() {
        return this.exploreLocation;
    }

    public final boolean getForceGeocodingLookup() {
        return this.forceGeocodingLookup;
    }

    public int hashCode() {
        AroundPointFilter aroundPointFilter = this.aroundPoint;
        int iHashCode = (aroundPointFilter == null ? 0 : aroundPointFilter.hashCode()) * 31;
        BoundingBoxFilter boundingBoxFilter = this.boundingBox;
        int iHashCode2 = (iHashCode + (boundingBoxFilter == null ? 0 : boundingBoxFilter.hashCode())) * 31;
        veb vebVar = this.exploreLocation;
        int iHashCode3 = (iHashCode2 + (vebVar == null ? 0 : vebVar.hashCode())) * 31;
        AroundPointFilter aroundPointFilter2 = this.centerPoint;
        int iHashCode4 = (iHashCode3 + (aroundPointFilter2 == null ? 0 : aroundPointFilter2.hashCode())) * 31;
        BoundingBoxFilter boundingBoxFilter2 = this.exploreBox;
        return Boolean.hashCode(this.forceGeocodingLookup) + ((iHashCode4 + (boundingBoxFilter2 != null ? boundingBoxFilter2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "LocationFilter(aroundPoint=" + this.aroundPoint + ", boundingBox=" + this.boundingBox + ", exploreLocation=" + this.exploreLocation + ", centerPoint=" + this.centerPoint + ", exploreBox=" + this.exploreBox + ", forceGeocodingLookup=" + this.forceGeocodingLookup + ")";
    }

    public LocationFilter(AroundPointFilter aroundPointFilter, BoundingBoxFilter boundingBoxFilter, veb vebVar, AroundPointFilter aroundPointFilter2, BoundingBoxFilter boundingBoxFilter2, boolean z) {
        this.aroundPoint = aroundPointFilter;
        this.boundingBox = boundingBoxFilter;
        this.exploreLocation = vebVar;
        this.centerPoint = aroundPointFilter2;
        this.exploreBox = boundingBoxFilter2;
        this.forceGeocodingLookup = z;
    }

    public LocationFilter() {
        this(null, null, null, null, null, false, 63, null);
    }
}
