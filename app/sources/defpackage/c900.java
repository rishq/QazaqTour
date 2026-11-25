package defpackage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class c900 implements Serializable {
    private String averageTimeUnit;
    private String averageTimeValue;
    private double durationMinutes;
    private double elevationGain;
    private double elevationMax;
    private double elevationStart;
    private double length;
    private long localId;
    private Map<Integer, Double> trailActivityDurations = new HashMap();
    private long trailId;

    public c900(long j, long j2, double d, double d2, double d3, double d4, double d5, String str, String str2) {
        this.localId = j;
        this.trailId = j2;
        this.length = d;
        this.elevationStart = d2;
        this.elevationGain = d3;
        this.elevationMax = d4;
        this.durationMinutes = d5;
        this.averageTimeValue = str;
        this.averageTimeUnit = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c900)) {
            return false;
        }
        c900 c900Var = (c900) obj;
        return Double.doubleToLongBits(this.elevationGain) == Double.doubleToLongBits(c900Var.elevationGain) && Double.doubleToLongBits(this.elevationMax) == Double.doubleToLongBits(c900Var.elevationMax) && Double.doubleToLongBits(this.elevationStart) == Double.doubleToLongBits(c900Var.elevationStart) && this.localId == c900Var.localId && Double.doubleToLongBits(this.length) == Double.doubleToLongBits(c900Var.length) && this.trailId == c900Var.trailId && this.averageTimeValue.equals(c900Var.averageTimeValue) && this.averageTimeUnit.equals(c900Var.averageTimeUnit);
    }

    public String getAverageTimeUnit() {
        return this.averageTimeUnit;
    }

    public String getAverageTimeValue() {
        return this.averageTimeValue;
    }

    public double getDurationByActivityType(an anVar) {
        if (anVar == null) {
            return this.durationMinutes;
        }
        return this.trailActivityDurations.containsKey(Integer.valueOf(anVar.ordinal())) ? this.trailActivityDurations.get(Integer.valueOf(anVar.ordinal())).doubleValue() : this.durationMinutes;
    }

    public double getDurationMinutes() {
        return this.durationMinutes;
    }

    public double getElevationGain() {
        return this.elevationGain;
    }

    public double getElevationMax() {
        return this.elevationMax;
    }

    public double getElevationStart() {
        return this.elevationStart;
    }

    public double getLength() {
        return this.length;
    }

    public long getLocalId() {
        return this.localId;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.elevationGain);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.elevationMax);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.elevationStart);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long j = this.localId;
        int i3 = i2 + ((int) (j ^ (j >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.length);
        int i4 = ((i3 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long j2 = this.trailId;
        return i4 + ((int) ((j2 >>> 32) ^ j2));
    }

    public void setAverageTimeUnit(String str) {
        this.averageTimeUnit = str;
    }

    public void setAverageTimeValue(String str) {
        this.averageTimeValue = str;
    }

    public void setDurationMinutes(double d) {
        this.durationMinutes = d;
    }

    public void setDurationMinutesCycling(double d) {
        this.trailActivityDurations.put(Integer.valueOf(an.RoadBiking.ordinal()), Double.valueOf(d));
        this.trailActivityDurations.put(Integer.valueOf(an.BikeTouring.ordinal()), Double.valueOf(d));
    }

    public void setDurationMinutesHiking(double d) {
        this.trailActivityDurations.put(Integer.valueOf(an.Hiking.ordinal()), Double.valueOf(d));
        this.trailActivityDurations.put(Integer.valueOf(an.Walking.ordinal()), Double.valueOf(d));
        this.trailActivityDurations.put(Integer.valueOf(an.Backpacking.ordinal()), Double.valueOf(d));
    }

    public void setDurationMinutesMountainBiking(double d) {
        this.trailActivityDurations.put(Integer.valueOf(an.MountainBiking.ordinal()), Double.valueOf(d));
    }

    public void setDurationMinutesRunning(double d) {
        this.trailActivityDurations.put(Integer.valueOf(an.Running.ordinal()), Double.valueOf(d));
        this.trailActivityDurations.put(Integer.valueOf(an.TrailRunning.ordinal()), Double.valueOf(d));
    }

    public void setElevationGain(double d) {
        this.elevationGain = d;
    }

    public void setElevationMax(double d) {
        this.elevationMax = d;
    }

    public void setElevationStart(double d) {
        this.elevationStart = d;
    }

    public void setLength(double d) {
        this.length = d;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setTrailId(long j) {
        this.trailId = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrailStats [localId=");
        sb.append(this.localId);
        sb.append(", trailId=");
        sb.append(this.trailId);
        sb.append(", length=");
        sb.append(this.length);
        sb.append(", elevationStart=");
        sb.append(this.elevationStart);
        sb.append(", elevationGain=");
        sb.append(this.elevationGain);
        sb.append(", elevationMax=");
        sb.append(this.elevationMax);
        sb.append(", averageTimeValue=");
        sb.append(this.averageTimeValue);
        sb.append(", averageTimeUnit=");
        return u.p(sb, this.averageTimeUnit, "]");
    }

    public c900() {
    }
}
