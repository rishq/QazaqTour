package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u000bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lqb10;", "", "", "distance", "pace", "elevation", "bar", "avgSpeed", "<init>", "(DDDDLjava/lang/Double;)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "copy", "(DDDDLjava/lang/Double;)Lqb10;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getDistance", "getPace", "getElevation", "getBar", "Ljava/lang/Double;", "getAvgSpeed", "setAvgSpeed", "(Ljava/lang/Double;)V", "QazaqTour.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class qb10 {

    @SerializedName("avg_speed")
    private Double avgSpeed;
    private final double bar;
    private final double distance;
    private final double elevation;
    private final double pace;

    public qb10(double d, double d2, double d3, double d4, Double d5) {
        this.distance = d;
        this.pace = d2;
        this.elevation = d3;
        this.bar = d4;
        this.avgSpeed = d5;
    }

    public static /* synthetic */ qb10 copy$default(qb10 qb10Var, double d, double d2, double d3, double d4, Double d5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = qb10Var.distance;
        }
        double d6 = d;
        if ((i & 2) != 0) {
            d2 = qb10Var.pace;
        }
        return qb10Var.copy(d6, d2, (i & 4) != 0 ? qb10Var.elevation : d3, (i & 8) != 0 ? qb10Var.bar : d4, (i & 16) != 0 ? qb10Var.avgSpeed : d5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPace() {
        return this.pace;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getBar() {
        return this.bar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAvgSpeed() {
        return this.avgSpeed;
    }

    public final qb10 copy(double distance, double pace, double elevation, double bar, Double avgSpeed) {
        return new qb10(distance, pace, elevation, bar, avgSpeed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof qb10)) {
            return false;
        }
        qb10 qb10Var = (qb10) other;
        return Double.compare(this.distance, qb10Var.distance) == 0 && Double.compare(this.pace, qb10Var.pace) == 0 && Double.compare(this.elevation, qb10Var.elevation) == 0 && Double.compare(this.bar, qb10Var.bar) == 0 && Intrinsics.f(this.avgSpeed, qb10Var.avgSpeed);
    }

    public final Double getAvgSpeed() {
        return this.avgSpeed;
    }

    public final double getBar() {
        return this.bar;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final double getElevation() {
        return this.elevation;
    }

    public final double getPace() {
        return this.pace;
    }

    public int hashCode() {
        return jg3.a(this.bar, jg3.a(this.elevation, jg3.a(this.pace, Double.hashCode(this.distance) * 31, 31), 31), 31) + (this.avgSpeed == null ? 0 : this.avgSpeed.hashCode());
    }

    public final void setAvgSpeed(Double d) {
        this.avgSpeed = d;
    }

    public String toString() {
        double d = this.distance;
        double d2 = this.pace;
        double d3 = this.elevation;
        double d4 = this.bar;
        Double d5 = this.avgSpeed;
        StringBuilder sbT = rr4.t("UnitSplits(distance=", d, ", pace=");
        sbT.append(d2);
        jg3.o(sbT, ", elevation=", d3, ", bar=");
        sbT.append(d4);
        sbT.append(", avgSpeed=");
        sbT.append(d5);
        sbT.append(")");
        return sbT.toString();
    }
}
