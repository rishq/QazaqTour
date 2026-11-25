package com.alltrails.alltrails.track.util;

import defpackage.d6e;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000¨\u0006 "}, d2 = {"Lcom/alltrails/alltrails/track/util/SmootherStatistics;", "", "pointsIn", "", "pointsOut", "resultCodeCounts", "", "<init>", "(IILjava/util/Map;)V", "getPointsIn", "()I", "setPointsIn", "(I)V", "getPointsOut", "setPointsOut", "getResultCodeCounts", "()Ljava/util/Map;", "setResultCodeCounts", "(Ljava/util/Map;)V", "incrementResultCode", "", "resultCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SmootherStatistics {
    public static final int $stable = 8;
    private int pointsIn;
    private int pointsOut;
    private Map<Integer, Integer> resultCodeCounts;

    public /* synthetic */ SmootherStatistics(int i, int i2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? new HashMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmootherStatistics copy$default(SmootherStatistics smootherStatistics, int i, int i2, Map map, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = smootherStatistics.pointsIn;
        }
        if ((i3 & 2) != 0) {
            i2 = smootherStatistics.pointsOut;
        }
        if ((i3 & 4) != 0) {
            map = smootherStatistics.resultCodeCounts;
        }
        return smootherStatistics.copy(i, i2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPointsIn() {
        return this.pointsIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPointsOut() {
        return this.pointsOut;
    }

    public final Map<Integer, Integer> component3() {
        return this.resultCodeCounts;
    }

    public final SmootherStatistics copy(int pointsIn, int pointsOut, Map<Integer, Integer> resultCodeCounts) {
        resultCodeCounts.getClass();
        return new SmootherStatistics(pointsIn, pointsOut, resultCodeCounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmootherStatistics)) {
            return false;
        }
        SmootherStatistics smootherStatistics = (SmootherStatistics) other;
        return this.pointsIn == smootherStatistics.pointsIn && this.pointsOut == smootherStatistics.pointsOut && Intrinsics.f(this.resultCodeCounts, smootherStatistics.resultCodeCounts);
    }

    public final int getPointsIn() {
        return this.pointsIn;
    }

    public final int getPointsOut() {
        return this.pointsOut;
    }

    public final Map<Integer, Integer> getResultCodeCounts() {
        return this.resultCodeCounts;
    }

    public int hashCode() {
        return this.resultCodeCounts.hashCode() + d6e.a(this.pointsOut, Integer.hashCode(this.pointsIn) * 31, 31);
    }

    public final void incrementResultCode(int resultCode) {
        Integer num = this.resultCodeCounts.get(Integer.valueOf(resultCode));
        this.resultCodeCounts.put(Integer.valueOf(resultCode), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final void setPointsIn(int i) {
        this.pointsIn = i;
    }

    public final void setPointsOut(int i) {
        this.pointsOut = i;
    }

    public final void setResultCodeCounts(Map<Integer, Integer> map) {
        map.getClass();
        this.resultCodeCounts = map;
    }

    public String toString() {
        int i = this.pointsIn;
        int i2 = this.pointsOut;
        Map<Integer, Integer> map = this.resultCodeCounts;
        StringBuilder sbS = d6e.s(i, i2, "SmootherStatistics(pointsIn=", ", pointsOut=", ", resultCodeCounts=");
        sbS.append(map);
        sbS.append(")");
        return sbS.toString();
    }

    public SmootherStatistics(int i, int i2, Map<Integer, Integer> map) {
        map.getClass();
        this.pointsIn = i;
        this.pointsOut = i2;
        this.resultCodeCounts = map;
    }

    public SmootherStatistics() {
        this(0, 0, null, 7, null);
    }
}
