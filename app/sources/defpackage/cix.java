package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class cix implements Serializable {
    public static final String PROVIDER_APPLE = "apple";
    public static final String PROVIDER_GOOGLE = "google";
    public static final String PROVIDER_RECURLY = "recurly";
    public static final String PROVIDER_UNKNOWN = "unknown";
    private static final long serialVersionUID = 1;
    private String expirationDate;
    private String proStatus;
    private String provider;
    private String startDate;

    public cix(String str, String str2, String str3, String str4) {
        this.provider = str;
        this.startDate = str2;
        this.expirationDate = str3;
        this.proStatus = str4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cix cixVar = (cix) obj;
        String str = this.expirationDate;
        String str2 = cixVar.expirationDate;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String str3 = this.proStatus;
        String str4 = cixVar.proStatus;
        if (str3 == null ? str4 != null : !str3.equals(str4)) {
            return false;
        }
        String str5 = this.provider;
        String str6 = cixVar.provider;
        if (str5 == null ? str6 != null : !str5.equals(str6)) {
            return false;
        }
        String str7 = this.startDate;
        String str8 = cixVar.startDate;
        return str7 == null ? str8 == null : str7.equals(str8);
    }

    public String getExpirationDate() {
        return this.expirationDate;
    }

    public String getProStatus() {
        return this.proStatus;
    }

    public String getProvider() {
        return this.provider;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        String str = this.provider;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.startDate;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.expirationDate;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.proStatus;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public void setExpirationDate(String str) {
        this.expirationDate = str;
    }

    public void setProStatus(String str) {
        this.proStatus = str;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public String toString() {
        return "Subscription [provider=" + this.provider + ", startDate=" + this.startDate + ", expirationDate=" + this.expirationDate + ", proStatus=" + this.proStatus;
    }

    public cix() {
    }
}
