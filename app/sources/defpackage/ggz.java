package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ggz implements Serializable {
    public static final String ACTIVITY = "activity";
    public static final String ADA = "ada";
    public static Comparator<ggz> COMPARATOR = new a();
    public static final String CONDITION_OPTIONS = "condition-option";
    private static final String DEFAULT = "default";
    public static final String DOGS = "dogs";
    public static final String DOGS_LEASH = "dogs-leash";
    public static final String DOGS_NO = "dogs-no";
    public static final String FEATURE = "feature";
    public static final String KIDS = "kids";
    public static final String OBSTACLE = "obstacle";
    public static final String PARTIALLY_PAVED = "partially-paved";
    public static final String PAVED = "paved";
    public static final String RATING_REASON = "rating_reason";
    public static final String STROLLERS = "strollers";
    private static final String[] SUITABILITY_ATTRIBUTES_ARRAY;
    private static final List<String> SUITABILITY_ATTRIBUTES_LIST;
    public static final String TRAIL_INFO = "trail_info";
    private b attributeType;
    private boolean isActive;
    private long localId;
    private String name;
    private int sortOrder;

    @iuj
    private String uid;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(ggz ggzVar, ggz ggzVar2) {
            return ggzVar.getName().compareToIgnoreCase(ggzVar2.getName());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum b {
        Unknown(""),
        Activity(ggz.ACTIVITY),
        Feature(ggz.FEATURE),
        Obstacle(ggz.OBSTACLE),
        Access(ggz.FEATURE),
        RatingReason(ggz.RATING_REASON),
        TrailInfo(ggz.TRAIL_INFO),
        ConditionOption(ggz.CONDITION_OPTIONS);

        private String dbValue;

        b(String str) {
            this.dbValue = str;
        }

        public String getDbValue() {
            return this.dbValue;
        }
    }

    static {
        String[] strArr = {DOGS, DOGS_LEASH, KIDS, ADA, PAVED, PARTIALLY_PAVED, STROLLERS};
        SUITABILITY_ATTRIBUTES_ARRAY = strArr;
        SUITABILITY_ATTRIBUTES_LIST = Arrays.asList(strArr);
    }

    public ggz(ggz ggzVar) {
        this.isActive = false;
        this.sortOrder = 0;
        this.attributeType = ggzVar.getAttributeType();
        this.uid = ggzVar.getUid();
        this.name = ggzVar.getName();
        this.sortOrder = ggzVar.getSortOrder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ggz)) {
            return false;
        }
        ggz ggzVar = (ggz) obj;
        String str = this.uid;
        String str2 = ggzVar.uid;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.name;
        String str4 = ggzVar.name;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return this.attributeType == ggzVar.attributeType;
    }

    public b getAttributeType() {
        return this.attributeType;
    }

    public long getLocalId() {
        return this.localId;
    }

    public String getName() {
        return this.name;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean isActive() {
        return this.isActive;
    }

    public boolean isActivity() {
        return this.attributeType == b.Activity;
    }

    public boolean isDefault() {
        return "default".equalsIgnoreCase(getUid());
    }

    public boolean isFeature() {
        return this.attributeType == b.Feature;
    }

    public boolean isSuitability() {
        if (this.attributeType == b.Feature) {
            return SUITABILITY_ATTRIBUTES_LIST.contains(getUid());
        }
        return false;
    }

    public boolean isSuitabilityOrNoDogs() {
        if (this.attributeType == b.Feature) {
            return SUITABILITY_ATTRIBUTES_LIST.contains(getUid()) || DOGS_NO.equalsIgnoreCase(getUid());
        }
        return false;
    }

    public void setActive(boolean z) {
        this.isActive = z;
    }

    public void setAttributeType(b bVar) {
        this.attributeType = bVar;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSortOrder(int i) {
        this.sortOrder = i;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrailAttribute [localId=");
        sb.append(this.localId);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", sortOrder=");
        return d6e.q(sb, "]", this.sortOrder);
    }

    public ggz(b bVar, long j, String str, String str2, boolean z, int i) {
        this.attributeType = bVar;
        this.localId = j;
        this.uid = str;
        this.name = str2;
        this.isActive = z;
        this.sortOrder = i;
    }

    public ggz(b bVar, String str, String str2) {
        this.isActive = false;
        this.sortOrder = 0;
        this.attributeType = bVar;
        this.uid = str;
        this.name = str2;
    }
}
