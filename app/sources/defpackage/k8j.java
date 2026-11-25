package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class k8j implements Serializable {
    private static final long serialVersionUID = 1;

    @iuj
    private String address1;

    @iuj
    private String address2;

    @iuj
    private String city;

    @SerializedName(alternate = {"cityId"}, value = "city_id")
    private Long cityId;

    @iuj
    private double clusterLatitude;

    @iuj
    private double clusterLongitude;

    @iuj
    private String country;

    @SerializedName(alternate = {"countryName"}, value = "country_name")
    private String countryName;

    @SerializedName("latitude")
    @iuj
    private double lat;

    @SerializedName("longitude")
    @iuj
    private double lng;
    private long localId;

    @iuj
    private String postalCode;

    @iuj
    private String region;

    @SerializedName(alternate = {"regionName"}, value = "region_name")
    private String regionName;

    public k8j(k8j k8jVar) {
        this.lat = Double.MIN_VALUE;
        this.lng = Double.MIN_VALUE;
        this.lat = k8jVar.lat;
        this.lng = k8jVar.lng;
        this.city = k8jVar.city;
        this.cityId = k8jVar.cityId;
        this.region = k8jVar.region;
        this.country = k8jVar.country;
        this.postalCode = k8jVar.postalCode;
        this.address1 = k8jVar.address1;
        this.address2 = k8jVar.address2;
        this.regionName = k8jVar.regionName;
        this.countryName = k8jVar.countryName;
        this.clusterLongitude = k8jVar.clusterLongitude;
        this.clusterLatitude = k8jVar.clusterLatitude;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k8j)) {
            return false;
        }
        k8j k8jVar = (k8j) obj;
        String str = this.address1;
        String str2 = k8jVar.address1;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.address2;
        String str4 = k8jVar.address2;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.city;
        String str6 = k8jVar.city;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        String str7 = this.country;
        String str8 = k8jVar.country;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        if (Double.doubleToLongBits(this.lat) != Double.doubleToLongBits(k8jVar.lat) || Double.doubleToLongBits(this.lng) != Double.doubleToLongBits(k8jVar.lng) || this.localId != k8jVar.localId) {
            return false;
        }
        String str9 = this.postalCode;
        String str10 = k8jVar.postalCode;
        if (str9 == null) {
            if (str10 != null) {
                return false;
            }
        } else if (!str9.equals(str10)) {
            return false;
        }
        String str11 = this.region;
        String str12 = k8jVar.region;
        if (str11 == null) {
            if (str12 != null) {
                return false;
            }
        } else if (!str11.equals(str12)) {
            return false;
        }
        return true;
    }

    public String getAddress1() {
        return this.address1;
    }

    public String getAddress2() {
        return this.address2;
    }

    public String getCity() {
        return this.city;
    }

    public Long getCityId() {
        return this.cityId;
    }

    public double getClusterLatitude() {
        return this.clusterLatitude;
    }

    public double getClusterLongitude() {
        return this.clusterLongitude;
    }

    public String getCountry() {
        return this.country;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLng() {
        return this.lng;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public String getRegion() {
        return this.region;
    }

    public String getRegionName() {
        return this.regionName;
    }

    public int hashCode() {
        String str = this.address1;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.address2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.country;
        int iHashCode4 = iHashCode3 + (str4 == null ? 0 : str4.hashCode());
        long jDoubleToLongBits = Double.doubleToLongBits(this.lat);
        int i = (iHashCode4 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.lng);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long j = this.localId;
        int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.postalCode;
        int iHashCode5 = (i3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.region;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public boolean isValid() {
        return (this.lat == 0.0d || this.lng == 0.0d) ? false : true;
    }

    public void setAddress1(String str) {
        this.address1 = str;
    }

    public void setAddress2(String str) {
        this.address2 = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCityId(Long l) {
        this.cityId = l;
    }

    public void setClusterLatitude(double d) {
        this.clusterLatitude = d;
    }

    public void setClusterLongitude(double d) {
        this.clusterLongitude = d;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCountryName(String str) {
        this.countryName = str;
    }

    public void setLat(double d) {
        this.lat = d;
    }

    public void setLng(double d) {
        this.lng = d;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setPostalCode(String str) {
        this.postalCode = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRegionName(String str) {
        this.regionName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Location [localId=");
        sb.append(this.localId);
        sb.append(", lat=");
        sb.append(this.lat);
        sb.append(", lng=");
        sb.append(this.lng);
        sb.append(", city=");
        sb.append(this.city);
        sb.append(", region=");
        sb.append(this.region);
        sb.append(", country=");
        sb.append(this.country);
        sb.append(", postalCode=");
        sb.append(this.postalCode);
        sb.append(", address1=");
        sb.append(this.address1);
        sb.append(", address2=");
        return u.p(sb, this.address2, "]");
    }

    public k8j() {
        this.lat = Double.MIN_VALUE;
        this.lng = Double.MIN_VALUE;
        this.clusterLongitude = Double.MIN_VALUE;
        this.clusterLatitude = Double.MIN_VALUE;
    }

    public k8j(long j, double d, double d2, String str, String str2, String str3, String str4, String str5, String str6, Long l) {
        this.localId = j;
        this.lat = d;
        this.lng = d2;
        this.city = str;
        this.region = str2;
        this.country = str3;
        this.postalCode = str4;
        this.address1 = str5;
        this.address2 = str6;
        this.cityId = l;
        this.clusterLongitude = Double.MIN_VALUE;
        this.clusterLatitude = Double.MIN_VALUE;
    }

    public k8j(double d, double d2, Double d3, Double d4, String str, String str2, String str3) {
        this.lat = d;
        this.lng = d2;
        this.city = str;
        this.region = str2;
        this.country = str3;
        this.clusterLatitude = d3 != null ? d3.doubleValue() : Double.MIN_VALUE;
        this.clusterLongitude = d4 != null ? d4.doubleValue() : Double.MIN_VALUE;
    }
}
