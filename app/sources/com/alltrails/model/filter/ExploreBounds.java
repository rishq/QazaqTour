package com.alltrails.model.filter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/alltrails/model/filter/ExploreBounds;", "", "latitudeTopLeft", "", "longitudeTopLeft", "latitudeBottomRight", "longitudeBottomRight", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getLatitudeTopLeft", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitudeTopLeft", "getLatitudeBottomRight", "getLongitudeBottomRight", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/alltrails/model/filter/ExploreBounds;", "equals", "", "other", "hashCode", "", "toString", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ExploreBounds {
    private final Double latitudeBottomRight;
    private final Double latitudeTopLeft;
    private final Double longitudeBottomRight;
    private final Double longitudeTopLeft;

    public ExploreBounds(Double d, Double d2, Double d3, Double d4) {
        this.latitudeTopLeft = d;
        this.longitudeTopLeft = d2;
        this.latitudeBottomRight = d3;
        this.longitudeBottomRight = d4;
    }

    public static /* synthetic */ ExploreBounds copy$default(ExploreBounds exploreBounds, Double d, Double d2, Double d3, Double d4, int i, Object obj) {
        if ((i & 1) != 0) {
            d = exploreBounds.latitudeTopLeft;
        }
        if ((i & 2) != 0) {
            d2 = exploreBounds.longitudeTopLeft;
        }
        if ((i & 4) != 0) {
            d3 = exploreBounds.latitudeBottomRight;
        }
        if ((i & 8) != 0) {
            d4 = exploreBounds.longitudeBottomRight;
        }
        return exploreBounds.copy(d, d2, d3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLatitudeTopLeft() {
        return this.latitudeTopLeft;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLongitudeTopLeft() {
        return this.longitudeTopLeft;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLatitudeBottomRight() {
        return this.latitudeBottomRight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLongitudeBottomRight() {
        return this.longitudeBottomRight;
    }

    public final ExploreBounds copy(Double latitudeTopLeft, Double longitudeTopLeft, Double latitudeBottomRight, Double longitudeBottomRight) {
        return new ExploreBounds(latitudeTopLeft, longitudeTopLeft, latitudeBottomRight, longitudeBottomRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreBounds)) {
            return false;
        }
        ExploreBounds exploreBounds = (ExploreBounds) other;
        return Intrinsics.f(this.latitudeTopLeft, exploreBounds.latitudeTopLeft) && Intrinsics.f(this.longitudeTopLeft, exploreBounds.longitudeTopLeft) && Intrinsics.f(this.latitudeBottomRight, exploreBounds.latitudeBottomRight) && Intrinsics.f(this.longitudeBottomRight, exploreBounds.longitudeBottomRight);
    }

    public final Double getLatitudeBottomRight() {
        return this.latitudeBottomRight;
    }

    public final Double getLatitudeTopLeft() {
        return this.latitudeTopLeft;
    }

    public final Double getLongitudeBottomRight() {
        return this.longitudeBottomRight;
    }

    public final Double getLongitudeTopLeft() {
        return this.longitudeTopLeft;
    }

    public int hashCode() {
        Double d = this.latitudeTopLeft;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.longitudeTopLeft;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.latitudeBottomRight;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.longitudeBottomRight;
        return iHashCode3 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        return "ExploreBounds(latitudeTopLeft=" + this.latitudeTopLeft + ", longitudeTopLeft=" + this.longitudeTopLeft + ", latitudeBottomRight=" + this.latitudeBottomRight + ", longitudeBottomRight=" + this.longitudeBottomRight + ")";
    }
}
