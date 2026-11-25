package com.qazaqtour.model.filter;

import defpackage.coi;
import defpackage.jg3;
import defpackage.qbw;
import defpackage.qt8;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013B;\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010&\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0092\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b7\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b:\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b;\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b<\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010#R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b?\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bA\u0010'R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bB\u0010'¨\u0006C"}, d2 = {"Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "", "", "northEastLatitude", "northEastLongitude", "southWestLatitude", "southWestLongitude", "northWestLatitude", "northWestLongitude", "southEastLatitude", "southEastLongitude", "", "name", "Lqt8;", "bearing", "", "shouldAnimateToBounds", "shouldIncludeViewportContext", "<init>", "(DDDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lqbw;", "simpleBounds", "shouldSendViewportContext", "(Lqbw;Ljava/lang/String;DZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "component9", "()Ljava/lang/String;", "component10-6mh3BeE", "component10", "component11", "()Z", "component12", "copy-5sHM-CI", "(DDDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DZZ)Lcom/qazaqtour/model/filter/BoundingBoxFilter;", "copy", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "D", "getNorthEastLatitude", "getNorthEastLongitude", "getSouthWestLatitude", "getSouthWestLongitude", "Ljava/lang/Double;", "getNorthWestLatitude", "getNorthWestLongitude", "getSouthEastLatitude", "getSouthEastLongitude", "Ljava/lang/String;", "getName", "getBearing-6mh3BeE", "Z", "getShouldAnimateToBounds", "getShouldIncludeViewportContext", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class BoundingBoxFilter {
    private final double bearing;
    private final String name;
    private final double northEastLatitude;
    private final double northEastLongitude;
    private final Double northWestLatitude;
    private final Double northWestLongitude;
    private final boolean shouldAnimateToBounds;
    private final boolean shouldIncludeViewportContext;
    private final Double southEastLatitude;
    private final Double southEastLongitude;
    private final double southWestLatitude;
    private final double southWestLongitude;

    /* JADX WARN: Illegal instructions before constructor call */
    public BoundingBoxFilter(double d, double d2, double d3, double d4, Double d5, Double d6, Double d7, Double d8, String str, double d9, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d10 = (i & 16) != 0 ? null : d5;
        Double d11 = (i & 32) != 0 ? null : d6;
        Double d12 = (i & 64) != 0 ? null : d7;
        Double d13 = (i & 128) != 0 ? null : d8;
        String str2 = (i & 256) != 0 ? null : str;
        double d14 = (i & 512) != 0 ? 0.0d : d9;
        boolean z3 = (i & 1024) != 0 ? false : z;
        this(d, d2, d3, d4, d10, d11, d12, d13, str2, d14, z3, (i & 2048) != 0 ? z3 : z2, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getNorthEastLatitude() {
        return this.northEastLatitude;
    }

    /* JADX INFO: renamed from: component10-6mh3BeE, reason: not valid java name and from getter */
    public final double getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShouldAnimateToBounds() {
        return this.shouldAnimateToBounds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getShouldIncludeViewportContext() {
        return this.shouldIncludeViewportContext;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getNorthEastLongitude() {
        return this.northEastLongitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSouthWestLatitude() {
        return this.southWestLatitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getSouthWestLongitude() {
        return this.southWestLongitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getNorthWestLatitude() {
        return this.northWestLatitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getNorthWestLongitude() {
        return this.northWestLongitude;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getSouthEastLatitude() {
        return this.southEastLatitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSouthEastLongitude() {
        return this.southEastLongitude;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: copy-5sHM-CI, reason: not valid java name */
    public final BoundingBoxFilter m59copy5sHMCI(double northEastLatitude, double northEastLongitude, double southWestLatitude, double southWestLongitude, Double northWestLatitude, Double northWestLongitude, Double southEastLatitude, Double southEastLongitude, String name, double bearing, boolean shouldAnimateToBounds, boolean shouldIncludeViewportContext) {
        return new BoundingBoxFilter(northEastLatitude, northEastLongitude, southWestLatitude, southWestLongitude, northWestLatitude, northWestLongitude, southEastLatitude, southEastLongitude, name, bearing, shouldAnimateToBounds, shouldIncludeViewportContext, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundingBoxFilter)) {
            return false;
        }
        BoundingBoxFilter boundingBoxFilter = (BoundingBoxFilter) other;
        return Double.compare(this.northEastLatitude, boundingBoxFilter.northEastLatitude) == 0 && Double.compare(this.northEastLongitude, boundingBoxFilter.northEastLongitude) == 0 && Double.compare(this.southWestLatitude, boundingBoxFilter.southWestLatitude) == 0 && Double.compare(this.southWestLongitude, boundingBoxFilter.southWestLongitude) == 0 && Intrinsics.f(this.northWestLatitude, boundingBoxFilter.northWestLatitude) && Intrinsics.f(this.northWestLongitude, boundingBoxFilter.northWestLongitude) && Intrinsics.f(this.southEastLatitude, boundingBoxFilter.southEastLatitude) && Intrinsics.f(this.southEastLongitude, boundingBoxFilter.southEastLongitude) && Intrinsics.f(this.name, boundingBoxFilter.name) && qt8.b(this.bearing, boundingBoxFilter.bearing) && this.shouldAnimateToBounds == boundingBoxFilter.shouldAnimateToBounds && this.shouldIncludeViewportContext == boundingBoxFilter.shouldIncludeViewportContext;
    }

    /* JADX INFO: renamed from: getBearing-6mh3BeE, reason: not valid java name */
    public final double m60getBearing6mh3BeE() {
        return this.bearing;
    }

    public final String getName() {
        return this.name;
    }

    public final double getNorthEastLatitude() {
        return this.northEastLatitude;
    }

    public final double getNorthEastLongitude() {
        return this.northEastLongitude;
    }

    public final Double getNorthWestLatitude() {
        return this.northWestLatitude;
    }

    public final Double getNorthWestLongitude() {
        return this.northWestLongitude;
    }

    public final boolean getShouldAnimateToBounds() {
        return this.shouldAnimateToBounds;
    }

    public final boolean getShouldIncludeViewportContext() {
        return this.shouldIncludeViewportContext;
    }

    public final Double getSouthEastLatitude() {
        return this.southEastLatitude;
    }

    public final Double getSouthEastLongitude() {
        return this.southEastLongitude;
    }

    public final double getSouthWestLatitude() {
        return this.southWestLatitude;
    }

    public final double getSouthWestLongitude() {
        return this.southWestLongitude;
    }

    public int hashCode() {
        int iA = jg3.a(this.southWestLongitude, jg3.a(this.southWestLatitude, jg3.a(this.northEastLongitude, Double.hashCode(this.northEastLatitude) * 31, 31), 31), 31);
        Double d = this.northWestLatitude;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.northWestLongitude;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.southEastLatitude;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.southEastLongitude;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str = this.name;
        return Boolean.hashCode(this.shouldIncludeViewportContext) + jg3.b(jg3.a(this.bearing, (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, 31), 31, this.shouldAnimateToBounds);
    }

    public String toString() {
        double d = this.northEastLatitude;
        double d2 = this.northEastLongitude;
        double d3 = this.southWestLatitude;
        double d4 = this.southWestLongitude;
        Double d5 = this.northWestLatitude;
        Double d6 = this.northWestLongitude;
        Double d7 = this.southEastLatitude;
        Double d8 = this.southEastLongitude;
        String str = this.name;
        String strC = qt8.c(this.bearing);
        boolean z = this.shouldAnimateToBounds;
        boolean z2 = this.shouldIncludeViewportContext;
        StringBuilder sbT = rr4.t("BoundingBoxFilter(northEastLatitude=", d, ", northEastLongitude=");
        sbT.append(d2);
        jg3.o(sbT, ", southWestLatitude=", d3, ", southWestLongitude=");
        sbT.append(d4);
        sbT.append(", northWestLatitude=");
        sbT.append(d5);
        sbT.append(", northWestLongitude=");
        sbT.append(d6);
        sbT.append(", southEastLatitude=");
        sbT.append(d7);
        sbT.append(", southEastLongitude=");
        sbT.append(d8);
        sbT.append(", name=");
        sbT.append(str);
        sbT.append(", bearing=");
        sbT.append(strC);
        sbT.append(", shouldAnimateToBounds=");
        sbT.append(z);
        return coi.m(sbT, ", shouldIncludeViewportContext=", z2, ")");
    }

    public /* synthetic */ BoundingBoxFilter(qbw qbwVar, String str, double d, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(qbwVar, str, d, z, z2);
    }

    private BoundingBoxFilter(double d, double d2, double d3, double d4, Double d5, Double d6, Double d7, Double d8, String str, double d9, boolean z, boolean z2) {
        this.northEastLatitude = d;
        this.northEastLongitude = d2;
        this.southWestLatitude = d3;
        this.southWestLongitude = d4;
        this.northWestLatitude = d5;
        this.northWestLongitude = d6;
        this.southEastLatitude = d7;
        this.southEastLongitude = d8;
        this.name = str;
        this.bearing = d9;
        this.shouldAnimateToBounds = z;
        this.shouldIncludeViewportContext = z2;
    }

    public /* synthetic */ BoundingBoxFilter(double d, double d2, double d3, double d4, Double d5, Double d6, Double d7, Double d8, String str, double d9, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, d7, d8, str, d9, z, z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BoundingBoxFilter(qbw qbwVar, String str, double d, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2 = (i & 2) != 0 ? null : str;
        double d2 = (i & 4) != 0 ? 0.0d : d;
        boolean z3 = (i & 8) != 0 ? false : z;
        this(qbwVar, str2, d2, z3, (i & 16) != 0 ? z3 : z2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private BoundingBoxFilter(qbw qbwVar, String str, double d, boolean z, boolean z2) {
        this(qbwVar.getNortheast().getLatitude(), qbwVar.getNortheast().getLongitude(), qbwVar.getSouthwest().getLatitude(), qbwVar.getSouthwest().getLongitude(), null, null, null, null, str, d, z, z2, 240, null);
        qbwVar.getClass();
    }
}
