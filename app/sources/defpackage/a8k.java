package defpackage;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class a8k {
    public static final String MAP_MARKER_TYPE = "photo";
    public static final a8k NONE = new a8k();
    private String createdDate;
    private boolean isMarkedForDeletion = false;
    private boolean isMarkedForSync = false;

    @iuj
    private long localId;
    private k8j location;

    @iuj
    private long mapLocalId;

    @SerializedName("mapId")
    private long mapRemoteId;

    @SerializedName("id")
    private long remoteId;

    @SerializedName(MAP_MARKER_TYPE)
    private pd00 trailPhoto;

    public a8k(long j, long j2, long j3, long j4, k8j k8jVar, pd00 pd00Var) {
        this.localId = j;
        this.remoteId = j2;
        this.mapLocalId = j3;
        this.mapRemoteId = j4;
        this.location = k8jVar;
        this.trailPhoto = pd00Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a8k)) {
            return false;
        }
        a8k a8kVar = (a8k) obj;
        if (this.localId != a8kVar.localId) {
            return false;
        }
        k8j k8jVar = this.location;
        k8j k8jVar2 = a8kVar.location;
        if (k8jVar == null) {
            if (k8jVar2 != null) {
                return false;
            }
        } else if (!k8jVar.equals(k8jVar2)) {
            return false;
        }
        if (this.mapLocalId != a8kVar.mapLocalId || this.mapRemoteId != a8kVar.mapRemoteId || this.remoteId != a8kVar.remoteId) {
            return false;
        }
        if (this.trailPhoto == null) {
            if (a8kVar.trailPhoto != null) {
                return false;
            }
        } else if (!this.trailPhoto.equals(a8kVar.trailPhoto)) {
            return false;
        }
        return true;
    }

    public String getCreatedDate() {
        return this.createdDate;
    }

    public long getLocalId() {
        return this.localId;
    }

    public k8j getLocation() {
        return this.location;
    }

    public long getMapLocalId() {
        return this.mapLocalId;
    }

    public long getMapRemoteId() {
        return this.mapRemoteId;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    @Deprecated
    public pd00 getTrailPhoto() {
        return this.trailPhoto;
    }

    public int hashCode() {
        long j = this.localId;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        k8j k8jVar = this.location;
        int iHashCode = k8jVar == null ? 0 : k8jVar.hashCode();
        long j2 = this.mapLocalId;
        return ((((((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (this.mapRemoteId ^ (this.mapRemoteId >>> 32)))) * 31) + ((int) ((this.remoteId >>> 32) ^ this.remoteId))) * 31) + (this.trailPhoto != null ? this.trailPhoto.hashCode() : 0);
    }

    public boolean isMarkedForDeletion() {
        return this.isMarkedForDeletion;
    }

    public boolean isMarkedForSync() {
        return this.isMarkedForSync;
    }

    public void setCreatedDate(String str) {
        this.createdDate = str;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setMapLocalId(long j) {
        this.mapLocalId = j;
    }

    public void setMapRemoteId(long j) {
        this.mapRemoteId = j;
    }

    public void setMarkedForDeletion(boolean z) {
        this.isMarkedForDeletion = z;
    }

    public void setMarkedForSync(boolean z) {
        this.isMarkedForSync = z;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setTrailPhoto(pd00 pd00Var) {
        this.trailPhoto = pd00Var;
    }

    public String toString() {
        return "MapPhoto [localId=" + this.localId + ", remoteId=" + this.remoteId + ", mapLocalId=" + this.mapLocalId + ", mapRemoteId=" + this.mapRemoteId + ", location=" + this.location + ", trailPhoto=" + this.trailPhoto + "]";
    }

    public a8k() {
    }
}
