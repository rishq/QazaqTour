package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class x9i {
    public static final a Companion = new a(null);
    public static final long serialVersionUID = 1;
    private double distanceTotal;
    private long elevationEnd;
    private long elevationGain;
    private long elevationGainLegacy;
    private long elevationLoss;
    private long elevationMax;
    private long elevationMin;
    private long elevationStart;
    private transient long localId;

    public x9i(x9i x9iVar) {
        x9iVar.getClass();
        this.distanceTotal = x9iVar.distanceTotal;
        this.elevationGain = x9iVar.elevationGain;
        this.elevationGainLegacy = x9iVar.elevationGainLegacy;
        this.elevationLoss = x9iVar.elevationLoss;
        this.elevationMin = x9iVar.elevationMin;
        this.elevationMax = x9iVar.elevationMax;
        this.elevationStart = x9iVar.elevationStart;
        this.elevationEnd = x9iVar.elevationEnd;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof x9i)) {
            return false;
        }
        x9i x9iVar = (x9i) obj;
        return Double.doubleToLongBits(this.distanceTotal) == Double.doubleToLongBits(x9iVar.distanceTotal) && this.elevationGain == x9iVar.elevationGain && this.elevationGainLegacy == x9iVar.elevationGainLegacy && this.elevationLoss == x9iVar.elevationLoss && this.elevationMin == x9iVar.elevationMin && this.elevationMax == x9iVar.elevationMax && this.elevationStart == x9iVar.elevationStart && this.elevationEnd == x9iVar.elevationEnd;
    }

    public final double getDistanceTotal() {
        return this.distanceTotal;
    }

    public final long getElevationEnd() {
        return this.elevationEnd;
    }

    public final long getElevationGain() {
        return this.elevationGain;
    }

    public final long getElevationGainLegacy() {
        return this.elevationGainLegacy;
    }

    public final long getElevationLoss() {
        return this.elevationLoss;
    }

    public final long getElevationMax() {
        return this.elevationMax;
    }

    public final long getElevationMin() {
        return this.elevationMin;
    }

    public final long getElevationStart() {
        return this.elevationStart;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public int hashCode() {
        long j = this.localId;
        long jDoubleToLongBits = Double.doubleToLongBits(this.distanceTotal);
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j2 = this.elevationGain;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.elevationGainLegacy;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.elevationLoss;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.elevationMin;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.elevationMax;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.elevationStart;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.elevationEnd;
        return i7 + ((int) ((j8 >>> 32) ^ j8));
    }

    public final void setDistanceTotal(double d) {
        this.distanceTotal = d;
    }

    public final void setElevationEnd(long j) {
        this.elevationEnd = j;
    }

    public final void setElevationGain(long j) {
        this.elevationGain = j;
    }

    public final void setElevationGainLegacy(long j) {
        this.elevationGainLegacy = j;
    }

    public final void setElevationLoss(long j) {
        this.elevationLoss = j;
    }

    public final void setElevationMax(long j) {
        this.elevationMax = j;
    }

    public final void setElevationMin(long j) {
        this.elevationMin = j;
    }

    public final void setElevationStart(long j) {
        this.elevationStart = j;
    }

    public final void setLocalId(long j) {
        this.localId = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LineGeoStats [localId=");
        sb.append(this.localId);
        sb.append(", distanceTotal=");
        sb.append(this.distanceTotal);
        sb.append(", elevationGain=");
        sb.append(this.elevationGain);
        sb.append(", elevationGainLegacy=");
        sb.append(this.elevationGainLegacy);
        sb.append(", elevationLoss=");
        sb.append(this.elevationLoss);
        sb.append(", elevationMin=");
        sb.append(this.elevationMax);
        sb.append(", elevationStart=");
        sb.append(this.elevationStart);
        sb.append(", elevationEnd=");
        return d6e.r(sb, "]", this.elevationEnd);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public x9i() {
    }
}
