package defpackage;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class onh {
    public static final String MAP_MARKER_TYPE = "label";

    @iuj
    private String description;
    private transient long localId;

    @iuj
    private k8j location;

    @iuj
    private String name;

    @SerializedName("id")
    private long remoteId;

    public onh(onh onhVar) {
        this.name = onhVar.name;
        this.description = onhVar.description;
        k8j k8jVar = onhVar.location;
        if (k8jVar != null) {
            this.location = new k8j(k8jVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof onh)) {
            return false;
        }
        onh onhVar = (onh) obj;
        String str = this.name;
        String str2 = onhVar.name;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.description;
        String str4 = onhVar.description;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        k8j k8jVar = this.location;
        k8j k8jVar2 = onhVar.location;
        if (k8jVar == null) {
            if (k8jVar2 != null) {
                return false;
            }
        } else if (!k8jVar.equals(k8jVar2)) {
            return false;
        }
        return true;
    }

    public String getDescription() {
        return this.description;
    }

    public long getLocalId() {
        return this.localId;
    }

    public k8j getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public int hashCode() {
        long j = this.localId;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        k8j k8jVar = this.location;
        return iHashCode2 + (k8jVar != null ? k8jVar.hashCode() : 0);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public String toString() {
        return "Label [localId=" + this.localId + ", remoteId=" + this.remoteId + ", name=" + this.name + ", description=" + this.description + ", location=" + this.location + "]";
    }

    public onh() {
    }

    public onh(long j, long j2, String str, String str2, k8j k8jVar) {
        this.localId = j;
        this.remoteId = j2;
        this.name = str;
        this.description = str2;
        this.location = k8jVar;
    }
}
