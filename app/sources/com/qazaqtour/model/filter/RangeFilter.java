package com.qazaqtour.model.filter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/qazaqtour/model/filter/RangeFilter;", "", "min", "", "max", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getMin", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMax", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/qazaqtour/model/filter/RangeFilter;", "equals", "", "other", "hashCode", "", "toString", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class RangeFilter {
    private final Double max;
    private final Double min;

    public RangeFilter(Double d, Double d2) {
        this.min = d;
        this.max = d2;
    }

    public static /* synthetic */ RangeFilter copy$default(RangeFilter rangeFilter, Double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = rangeFilter.min;
        }
        if ((i & 2) != 0) {
            d2 = rangeFilter.max;
        }
        return rangeFilter.copy(d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    public final RangeFilter copy(Double min, Double max) {
        return new RangeFilter(min, max);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeFilter)) {
            return false;
        }
        RangeFilter rangeFilter = (RangeFilter) other;
        return Intrinsics.f(this.min, rangeFilter.min) && Intrinsics.f(this.max, rangeFilter.max);
    }

    public final Double getMax() {
        return this.max;
    }

    public final Double getMin() {
        return this.min;
    }

    public int hashCode() {
        Double d = this.min;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.max;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "RangeFilter(min=" + this.min + ", max=" + this.max + ")";
    }
}
