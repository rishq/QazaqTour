package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lx620;", "", "<init>", "()V", "", "recordingsCount", "J", "getRecordingsCount", "()J", "setRecordingsCount", "(J)V", "", "distance", "D", "getDistance", "()D", "setDistance", "(D)V", "elevationGain", "getElevationGain", "setElevationGain", "timeMoving", "getTimeMoving", "setTimeMoving", "calories", "getCalories", "setCalories", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class x620 {

    @SerializedName("calories")
    private double calories;

    @SerializedName("distance")
    private double distance;

    @SerializedName("elevation_gain")
    private double elevationGain;

    @SerializedName("recordings_count")
    private long recordingsCount;

    @SerializedName("time_moving")
    private long timeMoving;

    public final double getCalories() {
        return this.calories;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final double getElevationGain() {
        return this.elevationGain;
    }

    public final long getRecordingsCount() {
        return this.recordingsCount;
    }

    public final long getTimeMoving() {
        return this.timeMoving;
    }

    public final void setCalories(double d) {
        this.calories = d;
    }

    public final void setDistance(double d) {
        this.distance = d;
    }

    public final void setElevationGain(double d) {
        this.elevationGain = d;
    }

    public final void setRecordingsCount(long j) {
        this.recordingsCount = j;
    }

    public final void setTimeMoving(long j) {
        this.timeMoving = j;
    }
}
