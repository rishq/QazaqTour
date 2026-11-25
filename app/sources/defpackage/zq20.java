package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class zq20 implements Serializable {
    public static final int InvalidRemoteId = 0;
    public static final String MAP_MARKER_TYPE = "waypoint";

    @SerializedName("contentPrivacy")
    @iuj
    private String contentPrivacy;

    @iuj
    private String description;

    @SerializedName("description_lang")
    private final String descriptionLocale;

    @SerializedName("description_original")
    private final String descriptionOriginal;

    @SerializedName("isGlobal")
    @iuj
    private boolean isGlobal;
    private boolean isMarkedForDeletion;
    private boolean isMarkedForSync;
    private long localId;

    @iuj
    private k8j location;
    private long mapLocalId;

    @iuj
    private String name;

    @SerializedName("name_lang")
    private final String nameLocale;

    @SerializedName("name_original")
    private final String nameOriginal;
    private int order;

    @SerializedName("id")
    private long remoteId;

    @SerializedName("waypointCategory")
    @iuj
    private a waypointCategory;

    @iuj
    private ir20 waypointDisplayProperty;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class a implements Serializable {

        @SerializedName("id")
        @iuj
        private Long id;

        public Long getId() {
            return this.id;
        }
    }

    public zq20(zq20 zq20Var) {
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.name = zq20Var.name;
        this.nameOriginal = zq20Var.nameOriginal;
        this.description = zq20Var.description;
        this.descriptionOriginal = zq20Var.descriptionOriginal;
        k8j k8jVar = zq20Var.location;
        if (k8jVar != null) {
            this.location = new k8j(k8jVar);
        }
        ir20 ir20Var = zq20Var.waypointDisplayProperty;
        if (ir20Var != null) {
            this.waypointDisplayProperty = new ir20(ir20Var);
        }
        this.descriptionLocale = zq20Var.descriptionLocale;
        this.nameLocale = zq20Var.nameLocale;
        if (zq20Var.waypointCategory != null) {
            this.waypointCategory = new a();
            this.waypointCategory.id = zq20Var.waypointCategory.id;
        }
        this.contentPrivacy = zq20Var.contentPrivacy;
        this.isGlobal = zq20Var.isGlobal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zq20)) {
            return false;
        }
        zq20 zq20Var = (zq20) obj;
        String str = this.name;
        String str2 = zq20Var.name;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.description;
        String str4 = zq20Var.description;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        k8j k8jVar = this.location;
        k8j k8jVar2 = zq20Var.location;
        if (k8jVar == null) {
            if (k8jVar2 != null) {
                return false;
            }
        } else if (!k8jVar.equals(k8jVar2)) {
            return false;
        }
        if (this.order != zq20Var.getOrder()) {
            return false;
        }
        Long waypointCategoryId = getWaypointCategoryId();
        Long waypointCategoryId2 = zq20Var.getWaypointCategoryId();
        if (waypointCategoryId == null) {
            if (waypointCategoryId2 != null) {
                return false;
            }
        } else if (!waypointCategoryId.equals(waypointCategoryId2)) {
            return false;
        }
        if (this.contentPrivacy == null) {
            if (zq20Var.getContentPrivacy() != null) {
                return false;
            }
        } else if (!this.contentPrivacy.equals(zq20Var.getContentPrivacy())) {
            return false;
        }
        return this.isGlobal == zq20Var.isGlobal();
    }

    public String getContentPrivacy() {
        return this.contentPrivacy;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDescriptionLocale() {
        return this.descriptionLocale;
    }

    public String getDescriptionOriginal() {
        return this.descriptionOriginal;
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

    public String getName() {
        return this.name;
    }

    public String getNameLocale() {
        return this.nameLocale;
    }

    public String getNameOriginal() {
        return this.nameOriginal;
    }

    public int getOrder() {
        return this.order;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public Long getWaypointCategoryId() {
        if (this.waypointCategory != null) {
            return this.waypointCategory.id;
        }
        return null;
    }

    public ir20 getWaypointDisplayProperty() {
        return this.waypointDisplayProperty;
    }

    public int hashCode() {
        long jLongValue;
        long j = this.localId;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        k8j k8jVar = this.location;
        int iHashCode3 = ((iHashCode2 + (k8jVar == null ? 0 : k8jVar.hashCode())) * 31) + this.order;
        Long waypointCategoryId = getWaypointCategoryId();
        int i2 = iHashCode3 * 31;
        if (waypointCategoryId != null) {
            jLongValue = (waypointCategoryId.longValue() >>> 32) ^ waypointCategoryId.longValue();
        } else {
            jLongValue = 0;
        }
        return ((i2 + ((int) jLongValue)) * 31) + (this.contentPrivacy != null ? this.contentPrivacy.hashCode() : 0);
    }

    public boolean isGlobal() {
        return this.isGlobal;
    }

    public boolean isMarkedForDeletion() {
        return this.isMarkedForDeletion;
    }

    public boolean isMarkedForSync() {
        return this.isMarkedForSync;
    }

    public boolean isValidRemoteId() {
        return this.remoteId > 0;
    }

    public void setContentPrivacy(String str) {
        this.contentPrivacy = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setGlobal(boolean z) {
        this.isGlobal = z;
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

    public void setMarkedForDeletion(boolean z) {
        this.isMarkedForDeletion = z;
    }

    public void setMarkedForSync(boolean z) {
        this.isMarkedForSync = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setWaypointCategoryId(Long l) {
        if (this.waypointCategory == null) {
            this.waypointCategory = new a();
        }
        this.waypointCategory.id = l;
    }

    public void setWaypointDisplayProperty(ir20 ir20Var) {
        this.waypointDisplayProperty = ir20Var;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Waypoint [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", nameOriginal=");
        sb.append(this.nameOriginal);
        sb.append(", nameLocale=");
        sb.append(this.nameLocale);
        sb.append(", descriptionOriginal=");
        sb.append(this.descriptionOriginal);
        sb.append(", descriptionLocale=");
        sb.append(this.descriptionLocale);
        sb.append(", waypointCategoryId=");
        sb.append(getWaypointCategoryId());
        sb.append(", contentPrivacy=");
        sb.append(this.contentPrivacy);
        sb.append(", isGlobal=");
        return u.m("]", sb, this.isGlobal);
    }

    public zq20(String str, String str2, String str3, String str4) {
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.nameOriginal = str;
        this.nameLocale = str2;
        this.descriptionOriginal = str3;
        this.descriptionLocale = str4;
    }

    public zq20() {
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.nameOriginal = "";
        this.nameLocale = "";
        this.descriptionOriginal = "";
        this.descriptionLocale = "";
    }
}
