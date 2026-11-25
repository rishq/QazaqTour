package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0011\u0010\u0005R\u001a\u0010\u0014\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0013\u0010\u0005R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\r\u0010\u0005¨\u0006\u0017"}, d2 = {"Lsdz;", "", "Ln3l;", "a", "D", "()D", "distanceTotal", "Lwu9;", "b", "J", "g", "()J", "timeTotal", "c", "f", "timeMoving", "Lo3l;", DateTokenConverter.CONVERTER_KEY, "speedAverage", "e", "speedMax", "elevationGain", "elevationLoss", "AllTrails.base:base-trackrecorder"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class sdz {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("distanceTotal")
    private final double distanceTotal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("timeTotal")
    private final long timeTotal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("timeMoving")
    private final long timeMoving;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("speedAverage")
    private final double speedAverage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("speedMax")
    private final double speedMax;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("elevationGain")
    private final double elevationGain;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("elevationLoss")
    private final double elevationLoss;

    public sdz(double d, double d2, double d3, double d4, double d5, long j, long j2) {
        this.distanceTotal = d;
        this.timeTotal = j;
        this.timeMoving = j2;
        this.speedAverage = d2;
        this.speedMax = d3;
        this.elevationGain = d4;
        this.elevationLoss = d5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getDistanceTotal() {
        return this.distanceTotal;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getElevationGain() {
        return this.elevationGain;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getElevationLoss() {
        return this.elevationLoss;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final double getSpeedAverage() {
        return this.speedAverage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getSpeedMax() {
        return this.speedMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sdz) {
            sdz sdzVar = (sdz) obj;
            if (n3l.g(this.distanceTotal, sdzVar.distanceTotal) && wu9.d(this.timeTotal, sdzVar.timeTotal) && wu9.d(this.timeMoving, sdzVar.timeMoving) && Double.compare(this.speedAverage, sdzVar.speedAverage) == 0 && Double.compare(this.speedMax, sdzVar.speedMax) == 0 && n3l.g(this.elevationGain, sdzVar.elevationGain) && n3l.g(this.elevationLoss, sdzVar.elevationLoss)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTimeMoving() {
        return this.timeMoving;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTimeTotal() {
        return this.timeTotal;
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.distanceTotal) * 31;
        long j = this.timeTotal;
        vu9 vu9Var = wu9.c;
        return Double.hashCode(this.elevationLoss) + jg3.a(this.elevationGain, jg3.a(this.speedMax, jg3.a(this.speedAverage, u.b(u.b(iHashCode, 31, j), 31, this.timeMoving), 31), 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.distanceTotal);
        String strR = wu9.r(this.timeTotal);
        String strR2 = wu9.r(this.timeMoving);
        String strA = o3l.a(this.speedAverage);
        String strA2 = o3l.a(this.speedMax);
        String strK2 = n3l.k(this.elevationGain);
        String strK3 = n3l.k(this.elevationLoss);
        StringBuilder sbW = rr4.w("TrackRecorderGeoStats(distanceTotal=", strK, ", timeTotal=", strR, ", timeMoving=");
        rr4.B(sbW, strR2, ", speedAverage=", strA, ", speedMax=");
        rr4.B(sbW, strA2, ", elevationGain=", strK2, ", elevationLoss=");
        return u.p(sbW, strK3, ")");
    }
}
