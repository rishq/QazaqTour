package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kci extends x9i {
    public static final a Companion = new a(null);
    public static final long serialVersionUID = 1;
    private double calories;
    private transient long pauseOffset;
    private double speedAverage;
    private transient double speedCurrentAverage;
    private double speedMax;
    private long timeEnd;
    private long timeMoving;
    private long timeStart;
    private long timeTotal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kci(kci kciVar) {
        super(kciVar);
        kciVar.getClass();
        this.speedAverage = kciVar.speedAverage;
        this.speedMax = kciVar.speedMax;
        this.timeMoving = kciVar.timeMoving;
        this.timeTotal = kciVar.timeTotal;
        this.timeStart = kciVar.timeStart;
        this.timeEnd = kciVar.timeEnd;
    }

    @Override // defpackage.x9i
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !super.equals(obj) || !(obj instanceof kci)) {
            return false;
        }
        kci kciVar = (kci) obj;
        return Double.doubleToLongBits(this.speedAverage) == Double.doubleToLongBits(kciVar.speedAverage) && Double.doubleToLongBits(this.speedMax) == Double.doubleToLongBits(kciVar.speedMax) && this.timeMoving == kciVar.timeMoving && this.timeTotal == kciVar.timeTotal && this.timeStart == kciVar.timeStart && this.timeEnd == kciVar.timeEnd;
    }

    public final double getCalories() {
        return this.calories;
    }

    public final long getPauseOffset() {
        return this.pauseOffset;
    }

    public final double getSpeedAverage() {
        return this.speedAverage;
    }

    public final double getSpeedCurrentAverage() {
        return this.speedCurrentAverage;
    }

    public final double getSpeedMax() {
        return this.speedMax;
    }

    public final long getTimeEnd() {
        return this.timeEnd;
    }

    public final long getTimeMoving() {
        return this.timeMoving;
    }

    public final long getTimeStart() {
        return this.timeStart;
    }

    public final long getTimeTotal() {
        return this.timeTotal;
    }

    @Override // defpackage.x9i
    public int hashCode() {
        int iHashCode = super.hashCode();
        long jDoubleToLongBits = Double.doubleToLongBits(this.speedAverage);
        int i = (iHashCode * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.speedMax);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long j = this.timeMoving;
        int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.timeTotal;
        int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.timeStart;
        int i5 = (i4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.timeEnd;
        return i5 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final void setCalories(double d) {
        this.calories = d;
    }

    public final void setPauseOffset(long j) {
        this.pauseOffset = j;
    }

    public final void setSpeedAverage(double d) {
        this.speedAverage = d;
    }

    public final void setSpeedCurrentAverage(double d) {
        this.speedCurrentAverage = d;
    }

    public final void setSpeedMax(double d) {
        this.speedMax = d;
    }

    public final void setTimeEnd(long j) {
        this.timeEnd = j;
    }

    public final void setTimeMoving(long j) {
        this.timeMoving = j;
    }

    public final void setTimeStart(long j) {
        this.timeStart = j;
    }

    public final void setTimeTotal(long j) {
        this.timeTotal = j;
    }

    @Override // defpackage.x9i
    public String toString() {
        StringBuilder sb = new StringBuilder("LineGeoStats [localId=");
        sb.append(getLocalId());
        sb.append(", distanceTotal=");
        sb.append(getDistanceTotal());
        sb.append(", elevationGain=");
        sb.append(getElevationGain());
        sb.append(", elevationGainLegacy=");
        sb.append(getElevationGainLegacy());
        sb.append(", elevationLoss=");
        sb.append(getElevationLoss());
        sb.append(", elevationMin=");
        sb.append(getElevationMax());
        sb.append(", elevationStart=");
        sb.append(getElevationStart());
        sb.append(", elevationEnd=");
        sb.append(getElevationEnd());
        sb.append(", speedAverage=");
        sb.append(this.speedAverage);
        sb.append(", speedMax=");
        sb.append(this.speedMax);
        sb.append(", timeMoving=");
        sb.append(this.timeMoving);
        sb.append(", timeTotal=");
        sb.append(this.timeTotal);
        sb.append(", timeStart=");
        sb.append(this.timeStart);
        sb.append(", timeEnd=");
        return d6e.r(sb, "]", this.timeEnd);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public kci() {
    }
}
