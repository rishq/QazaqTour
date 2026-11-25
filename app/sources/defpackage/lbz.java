package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class lbz {
    private float accuracy;
    private double altitude;
    private float bearing;
    private long id;
    private double latitude;
    private double longitude;
    private long mapId;
    private long segmentLocalId;
    private float speed;
    private long systemTime;
    private long time;
    private long trackLocalId;

    public lbz(long j, long j2, long j3, long j4) {
        this.id = j;
        this.segmentLocalId = j2;
        this.trackLocalId = j3;
        this.mapId = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lbz)) {
            return false;
        }
        lbz lbzVar = (lbz) obj;
        if (Float.floatToIntBits(this.accuracy) != Float.floatToIntBits(lbzVar.accuracy) || Double.doubleToLongBits(this.altitude) != Double.doubleToLongBits(lbzVar.altitude) || Float.floatToIntBits(this.bearing) != Float.floatToIntBits(lbzVar.bearing) || this.id != lbzVar.id || Double.doubleToLongBits(this.latitude) != Double.doubleToLongBits(lbzVar.latitude) || Double.doubleToLongBits(this.longitude) != Double.doubleToLongBits(lbzVar.longitude) || this.segmentLocalId != lbzVar.segmentLocalId || Float.floatToIntBits(this.speed) != Float.floatToIntBits(lbzVar.speed)) {
            return false;
        }
        long j = this.time;
        long j2 = lbzVar.time;
        if (j % 1000 != 0) {
            j = (j / 1000) * 1000;
        }
        if (j2 % 1000 != 0) {
            j2 = (j2 / 1000) * 1000;
        }
        return j == j2 && this.trackLocalId == lbzVar.trackLocalId && this.mapId == lbzVar.mapId;
    }

    public float getAccuracy() {
        return this.accuracy;
    }

    public double getAltitude() {
        return this.altitude;
    }

    public float getBearing() {
        return this.bearing;
    }

    public long getId() {
        return this.id;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public long getMapId() {
        return this.mapId;
    }

    public long getSegmentLocalId() {
        return this.segmentLocalId;
    }

    public float getSpeed() {
        return this.speed;
    }

    public long getSystemTime() {
        return this.systemTime;
    }

    public long getTime() {
        return this.time;
    }

    public long getTrackLocalId() {
        return this.trackLocalId;
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.accuracy) + 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.altitude);
        int iFloatToIntBits2 = (Float.floatToIntBits(this.bearing) + (((iFloatToIntBits * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31)) * 31;
        long j = this.id;
        int i = iFloatToIntBits2 + ((int) (j ^ (j >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.latitude);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.longitude);
        int i3 = ((i2 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long j2 = this.segmentLocalId;
        int iFloatToIntBits3 = Float.floatToIntBits(this.speed) + ((i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        long j3 = this.time;
        if (j3 % 1000 != 0) {
            j3 = (j3 / 1000) * 1000;
        }
        int i4 = ((iFloatToIntBits3 * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.trackLocalId;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.mapId;
        return i5 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public void setAccuracy(float f) {
        this.accuracy = f;
    }

    public void setAltitude(double d) {
        this.altitude = d;
    }

    public void setBearing(float f) {
        this.bearing = f;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setMapId(long j) {
        this.mapId = j;
    }

    public void setSegmentLocalId(long j) {
        this.segmentLocalId = j;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setSystemTime(long j) {
        this.systemTime = j;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setTrackLocalId(long j) {
        this.trackLocalId = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrackPointLocation [id=");
        sb.append(this.id);
        sb.append(", mapId=");
        sb.append(this.mapId);
        sb.append(", trackLocalId=");
        sb.append(this.trackLocalId);
        sb.append(", segmentLocalId=");
        sb.append(this.segmentLocalId);
        sb.append(", accuracy=");
        sb.append(this.accuracy);
        sb.append(", altitude=");
        sb.append(this.altitude);
        sb.append(", bearing=");
        sb.append(this.bearing);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", time=");
        return d6e.r(sb, "]", this.time);
    }

    public lbz() {
    }

    public lbz(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }
}
