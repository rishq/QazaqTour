package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cck {
    private final Double calories;
    private final Double distanceTotal;
    private final Long duration;
    private final Double elevationGain;
    private final Double elevationGainLegacy;
    private final Double elevationLoss;
    private final Double paceAverage;
    private final Double speedAverage;
    private final Long timeMoving;
    private final Long timeTotal;

    public cck(Double d, Long l, Long l2, Double d2, Double d3, Double d4, Long l3, Double d5, Double d6, Double d7) {
        this.calories = d;
        this.timeTotal = l;
        this.timeMoving = l2;
        this.paceAverage = d2;
        this.speedAverage = d3;
        this.distanceTotal = d4;
        this.duration = l3;
        this.elevationGain = d5;
        this.elevationGainLegacy = d6;
        this.elevationLoss = d7;
    }

    public static /* synthetic */ cck copy$default(cck cckVar, Double d, Long l, Long l2, Double d2, Double d3, Double d4, Long l3, Double d5, Double d6, Double d7, int i, Object obj) {
        if ((i & 1) != 0) {
            d = cckVar.calories;
        }
        if ((i & 2) != 0) {
            l = cckVar.timeTotal;
        }
        if ((i & 4) != 0) {
            l2 = cckVar.timeMoving;
        }
        if ((i & 8) != 0) {
            d2 = cckVar.paceAverage;
        }
        if ((i & 16) != 0) {
            d3 = cckVar.speedAverage;
        }
        if ((i & 32) != 0) {
            d4 = cckVar.distanceTotal;
        }
        if ((i & 64) != 0) {
            l3 = cckVar.duration;
        }
        if ((i & 128) != 0) {
            d5 = cckVar.elevationGain;
        }
        if ((i & 256) != 0) {
            d6 = cckVar.elevationGainLegacy;
        }
        if ((i & 512) != 0) {
            d7 = cckVar.elevationLoss;
        }
        Double d8 = d6;
        Double d9 = d7;
        Long l4 = l3;
        Double d10 = d5;
        Double d11 = d3;
        Double d12 = d4;
        return cckVar.copy(d, l, l2, d2, d11, d12, l4, d10, d8, d9);
    }

    public final Double component1() {
        return this.calories;
    }

    public final Double component10() {
        return this.elevationLoss;
    }

    public final Long component2() {
        return this.timeTotal;
    }

    public final Long component3() {
        return this.timeMoving;
    }

    public final Double component4() {
        return this.paceAverage;
    }

    public final Double component5() {
        return this.speedAverage;
    }

    public final Double component6() {
        return this.distanceTotal;
    }

    public final Long component7() {
        return this.duration;
    }

    public final Double component8() {
        return this.elevationGain;
    }

    public final Double component9() {
        return this.elevationGainLegacy;
    }

    public final cck copy(Double d, Long l, Long l2, Double d2, Double d3, Double d4, Long l3, Double d5, Double d6, Double d7) {
        return new cck(d, l, l2, d2, d3, d4, l3, d5, d6, d7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cck)) {
            return false;
        }
        cck cckVar = (cck) obj;
        return Intrinsics.f(this.calories, cckVar.calories) && Intrinsics.f(this.timeTotal, cckVar.timeTotal) && Intrinsics.f(this.timeMoving, cckVar.timeMoving) && Intrinsics.f(this.paceAverage, cckVar.paceAverage) && Intrinsics.f(this.speedAverage, cckVar.speedAverage) && Intrinsics.f(this.distanceTotal, cckVar.distanceTotal) && Intrinsics.f(this.duration, cckVar.duration) && Intrinsics.f(this.elevationGain, cckVar.elevationGain) && Intrinsics.f(this.elevationGainLegacy, cckVar.elevationGainLegacy) && Intrinsics.f(this.elevationLoss, cckVar.elevationLoss);
    }

    public final Double getCalories() {
        return this.calories;
    }

    public final Double getDistanceTotal() {
        return this.distanceTotal;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Double getElevationGain() {
        return this.elevationGain;
    }

    public final Double getElevationGainLegacy() {
        return this.elevationGainLegacy;
    }

    public final Double getElevationLoss() {
        return this.elevationLoss;
    }

    public final Double getPaceAverage() {
        return this.paceAverage;
    }

    public final Double getSpeedAverage() {
        return this.speedAverage;
    }

    public final Long getTimeMoving() {
        return this.timeMoving;
    }

    public final Long getTimeTotal() {
        return this.timeTotal;
    }

    public int hashCode() {
        Double d = this.calories;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.timeTotal;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.timeMoving;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d2 = this.paceAverage;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.speedAverage;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.distanceTotal;
        int iHashCode6 = (iHashCode5 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Long l3 = this.duration;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Double d5 = this.elevationGain;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.elevationGainLegacy;
        int iHashCode9 = (iHashCode8 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.elevationLoss;
        return iHashCode9 + (d7 != null ? d7.hashCode() : 0);
    }

    public String toString() {
        Double d = this.calories;
        Long l = this.timeTotal;
        Long l2 = this.timeMoving;
        Double d2 = this.paceAverage;
        Double d3 = this.speedAverage;
        Double d4 = this.distanceTotal;
        Long l3 = this.duration;
        Double d5 = this.elevationGain;
        Double d6 = this.elevationGainLegacy;
        Double d7 = this.elevationLoss;
        StringBuilder sb = new StringBuilder("MapSummaryStats(calories=");
        sb.append(d);
        sb.append(", timeTotal=");
        sb.append(l);
        sb.append(", timeMoving=");
        sb.append(l2);
        sb.append(", paceAverage=");
        sb.append(d2);
        sb.append(", speedAverage=");
        phd.n(sb, d3, ", distanceTotal=", d4, ", duration=");
        sb.append(l3);
        sb.append(", elevationGain=");
        sb.append(d5);
        sb.append(", elevationGainLegacy=");
        sb.append(d6);
        sb.append(", elevationLoss=");
        sb.append(d7);
        sb.append(")");
        return sb.toString();
    }
}
