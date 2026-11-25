package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a63 implements Serializable {
    private static final long serialVersionUID = 1;
    private String description;
    private int likeCount;
    private long localId;
    private String localPath;
    private k8j location;
    private i2l metadata;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("href")
    public String remotePath;
    private String title;

    public a63(long j, long j2, String str, String str2, int i, k8j k8jVar, String str3, i2l i2lVar) {
        this.remotePath = "";
        this.localId = j;
        this.remoteId = j2;
        this.title = str;
        this.description = str2;
        this.likeCount = i;
        this.location = k8jVar;
        this.localPath = str3;
        this.metadata = i2lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a63)) {
            return false;
        }
        a63 a63Var = (a63) obj;
        String str = this.description;
        String str2 = a63Var.description;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        if (this.likeCount != a63Var.likeCount || this.localId != a63Var.localId) {
            return false;
        }
        k8j k8jVar = this.location;
        k8j k8jVar2 = a63Var.location;
        if (k8jVar == null) {
            if (k8jVar2 != null) {
                return false;
            }
        } else if (!k8jVar.equals(k8jVar2)) {
            return false;
        }
        i2l i2lVar = this.metadata;
        i2l i2lVar2 = a63Var.metadata;
        if (i2lVar == null) {
            if (i2lVar2 != null) {
                return false;
            }
        } else if (!i2lVar.equals(i2lVar2)) {
            return false;
        }
        if (this.remoteId != a63Var.remoteId) {
            return false;
        }
        String str3 = this.title;
        String str4 = a63Var.title;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return true;
    }

    public String getDescription() {
        return this.description;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public k8j getLocation() {
        return this.location;
    }

    public i2l getMetadata() {
        return this.metadata;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) + 31) * 31) + this.likeCount) * 31;
        long j = this.localId;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        k8j k8jVar = this.location;
        int iHashCode2 = (i + (k8jVar == null ? 0 : k8jVar.hashCode())) * 31;
        i2l i2lVar = this.metadata;
        int iHashCode3 = (((iHashCode2 + (i2lVar == null ? 0 : i2lVar.hashCode())) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        String str2 = this.title;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setMetadata(i2l i2lVar) {
        this.metadata = i2lVar;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "BasePhoto [localId=" + this.localId + ", remoteId=" + this.remoteId + ", title=" + this.title + ", description=" + this.description + ", likeCount=" + this.likeCount + ", location=" + this.location + ", localPath=" + this.localPath + ", metadata=" + this.metadata + "]";
    }

    public a63(long j, i2l i2lVar) {
        this.remotePath = "";
        this.remoteId = j;
        this.metadata = i2lVar;
    }

    public a63() {
        this.remotePath = "";
        this.location = new k8j();
        this.metadata = new i2l();
    }
}
