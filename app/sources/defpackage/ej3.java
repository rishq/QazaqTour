package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class ej3 implements Serializable {

    @SerializedName("latitudeBottomRight")
    @iuj
    private double bottomRightLatitude;

    @SerializedName("longitudeBottomRight")
    @iuj
    private double bottomRightLongitude;
    private transient long localId;

    @SerializedName("latitudeTopLeft")
    @iuj
    private double topLeftLatitude;

    @SerializedName("longitudeTopLeft")
    @iuj
    private double topLeftLongitude;

    public ej3(ej3 ej3Var) {
        this.topLeftLatitude = Double.MIN_VALUE;
        this.topLeftLongitude = Double.MIN_VALUE;
        this.bottomRightLatitude = Double.MIN_VALUE;
        this.bottomRightLongitude = Double.MIN_VALUE;
        this.topLeftLatitude = ej3Var.topLeftLatitude;
        this.topLeftLongitude = ej3Var.topLeftLongitude;
        this.bottomRightLatitude = ej3Var.bottomRightLatitude;
        this.bottomRightLongitude = ej3Var.bottomRightLongitude;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ej3)) {
            return false;
        }
        ej3 ej3Var = (ej3) obj;
        return Double.doubleToLongBits(this.topLeftLatitude) == Double.doubleToLongBits(ej3Var.topLeftLatitude) && Double.doubleToLongBits(this.topLeftLongitude) == Double.doubleToLongBits(ej3Var.topLeftLongitude) && Double.doubleToLongBits(this.bottomRightLatitude) == Double.doubleToLongBits(ej3Var.bottomRightLatitude) && Double.doubleToLongBits(this.bottomRightLongitude) == Double.doubleToLongBits(ej3Var.bottomRightLongitude) && this.localId == ej3Var.localId;
    }

    public double getBottomRightLatitude() {
        return this.bottomRightLatitude;
    }

    public double getBottomRightLongitude() {
        return this.bottomRightLongitude;
    }

    public long getLocalId() {
        return this.localId;
    }

    public double getTopLeftLatitude() {
        return this.topLeftLatitude;
    }

    public double getTopLeftLongitude() {
        return this.topLeftLongitude;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.topLeftLatitude);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.topLeftLongitude);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.bottomRightLatitude);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.bottomRightLongitude);
        int i3 = ((i2 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long j = this.localId;
        return i3 + ((int) ((j >>> 32) ^ j));
    }

    public void setBottomRightLatitude(double d) {
        this.bottomRightLatitude = d;
    }

    public void setBottomRightLongitude(double d) {
        this.bottomRightLongitude = d;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setTopLeftLatitude(double d) {
        this.topLeftLatitude = d;
    }

    public void setTopLeftLongitude(double d) {
        this.topLeftLongitude = d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Bounds [localId=");
        sb.append(this.localId);
        sb.append(", topLeftLatitude=");
        sb.append(this.topLeftLatitude);
        sb.append(", topLeftLongitude=");
        sb.append(this.topLeftLongitude);
        sb.append(", bottomRightLatitude=");
        sb.append(this.bottomRightLatitude);
        sb.append(", bottomRightLongitude=");
        return d6e.f(this.bottomRightLongitude, "]", sb);
    }

    public ej3() {
        this.topLeftLatitude = Double.MIN_VALUE;
        this.topLeftLongitude = Double.MIN_VALUE;
        this.bottomRightLatitude = Double.MIN_VALUE;
        this.bottomRightLongitude = Double.MIN_VALUE;
    }

    public ej3(long j, double d, double d2, double d3, double d4) {
        this.localId = j;
        this.topLeftLatitude = d;
        this.topLeftLongitude = d2;
        this.bottomRightLatitude = d3;
        this.bottomRightLongitude = d4;
    }
}
