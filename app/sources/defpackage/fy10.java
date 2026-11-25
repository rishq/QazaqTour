package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 b2\u00020\u0001:\u0002cdB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003BK\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u0010B;\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u001a\u0010 \u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u001c\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010,R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010\u0017R\"\u00108\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00105\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010\u0017R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00105R$\u0010;\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010H\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u0010LR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR#\u0010V\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00180T8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010ZR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b[\u0010$\"\u0004\b\\\u0010&R\"\u0010]\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u00105\u001a\u0004\b]\u0010\u0014\"\u0004\b^\u0010\u0017R\"\u0010_\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010\"\u001a\u0004\b`\u0010$\"\u0004\ba\u0010&¨\u0006e"}, d2 = {"Lfy10;", "Ljava/io/Serializable;", "<init>", "()V", "", "localId", "remoteId", "userId", "", "name", "description", "Lfy10$b;", LinkHeader.Parameters.Type, "", "Lr020;", "items", "(JJJLjava/lang/String;Ljava/lang/String;Lfy10$b;Ljava/util/Set;)V", "(JJJLjava/lang/String;Ljava/lang/String;Lfy10$b;)V", "", "needsReorder", "()Z", "", "setNeedsReorder", "(Z)V", "", ContentDisposition.Parameters.Size, "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "obj", "equals", "(Ljava/lang/Object;)Z", "J", "getLocalId", "()J", "setLocalId", "(J)V", "getRemoteId", "setRemoteId", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getDescription", "setDescription", "Lfy10$b;", "getType", "()Lfy10$b;", "setType", "(Lfy10$b;)V", "markedForSync", "Z", "getMarkedForSync", "setMarkedForSync", r020.MARKED_FOR_DELETION_COLUMN, "getMarkedForDeletion", "setMarkedForDeletion", "order", "Ljava/lang/Integer;", "getOrder", "()Ljava/lang/Integer;", "setOrder", "(Ljava/lang/Integer;)V", "Lcom/alltrails/alltrails/community/service/privacy/a;", "privacyLevel", "Lcom/alltrails/alltrails/community/service/privacy/a;", "getPrivacyLevel", "()Lcom/alltrails/alltrails/community/service/privacy/a;", "setPrivacyLevel", "(Lcom/alltrails/alltrails/community/service/privacy/a;)V", "itemCount", "I", "getItemCount", "setItemCount", "(I)V", "Li2l;", "metadata", "Li2l;", "getMetadata", "()Li2l;", "setMetadata", "(Li2l;)V", "", "Lr020$b;", "itemCountBreakdown", "Ljava/util/Map;", "getItemCountBreakdown", "()Ljava/util/Map;", "Ljava/util/Set;", "getUserId", "setUserId", "isCollaborative", "setCollaborative", "ownerId", "getOwnerId", "setOwnerId", "Companion", "b", "a", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public class fy10 implements Serializable {
    public static final String TAG = "UserList";
    private static final long serialVersionUID = 1;
    private String description;

    @SerializedName("isCollaborative")
    private boolean isCollaborative;
    private int itemCount;
    private final Map<r020.b, Integer> itemCountBreakdown;
    private transient Set<r020> items;
    private long localId;
    private boolean markedForDeletion;
    private boolean markedForSync;
    private i2l metadata;
    private String name;
    private boolean needsReorder;
    private Integer order;

    @SerializedName("ownerId")
    private long ownerId;

    @SerializedName("contentPrivacy")
    private a privacyLevel;

    @SerializedName("id")
    private long remoteId;
    private b type;
    private transient long userId;

    public fy10(long j, long j2, long j3, String str, String str2, b bVar, Set<r020> set) {
        str.getClass();
        str2.getClass();
        this.name = "";
        this.description = "";
        this.itemCountBreakdown = new LinkedHashMap();
        this.localId = j;
        this.remoteId = j2;
        this.userId = j3;
        this.name = str;
        this.description = str2;
        this.type = bVar;
        this.items = set;
        this.markedForDeletion = false;
        this.markedForSync = false;
        if (set == null) {
            this.items = new LinkedHashSet();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof fy10)) {
            return false;
        }
        fy10 fy10Var = (fy10) obj;
        return Intrinsics.f(this.description, fy10Var.description) && this.localId == fy10Var.localId && Intrinsics.f(this.name, fy10Var.name) && this.remoteId == fy10Var.remoteId && this.type == fy10Var.type;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final Map<r020.b, Integer> getItemCountBreakdown() {
        return this.itemCountBreakdown;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public final boolean getMarkedForDeletion() {
        return this.markedForDeletion;
    }

    public final boolean getMarkedForSync() {
        return this.markedForSync;
    }

    public final i2l getMetadata() {
        return this.metadata;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getOrder() {
        return this.order;
    }

    public final long getOwnerId() {
        return this.ownerId;
    }

    public final a getPrivacyLevel() {
        return this.privacyLevel;
    }

    public final long getRemoteId() {
        return this.remoteId;
    }

    public final b getType() {
        return this.type;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = 0;
        int iHashCode2 = (str == null || str == null) ? 0 : str.hashCode();
        long j = this.localId;
        int i = (((iHashCode2 + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.name;
        int iHashCode3 = (((i + (str2 == null ? 0 : str2.hashCode())) * 31) + ((int) (this.remoteId ^ (this.remoteId >>> 32)))) * 31;
        b bVar = this.type;
        if (bVar != null && bVar != null) {
            iHashCode = bVar.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    /* JADX INFO: renamed from: isCollaborative, reason: from getter */
    public final boolean getIsCollaborative() {
        return this.isCollaborative;
    }

    /* JADX INFO: renamed from: needsReorder, reason: from getter */
    public final boolean getNeedsReorder() {
        return this.needsReorder;
    }

    public final void setCollaborative(boolean z) {
        this.isCollaborative = z;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setItemCount(int i) {
        this.itemCount = i;
    }

    public final void setLocalId(long j) {
        this.localId = j;
    }

    public final void setMarkedForDeletion(boolean z) {
        this.markedForDeletion = z;
    }

    public final void setMarkedForSync(boolean z) {
        this.markedForSync = z;
    }

    public final void setMetadata(i2l i2lVar) {
        this.metadata = i2lVar;
    }

    public final void setName(String str) {
        str.getClass();
        this.name = str;
    }

    public final void setNeedsReorder(boolean needsReorder) {
        this.needsReorder = needsReorder;
    }

    public final void setOrder(Integer num) {
        this.order = num;
    }

    public final void setOwnerId(long j) {
        this.ownerId = j;
    }

    public final void setPrivacyLevel(a aVar) {
        this.privacyLevel = aVar;
    }

    public final void setRemoteId(long j) {
        this.remoteId = j;
    }

    public final void setType(b bVar) {
        this.type = bVar;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public final int size() {
        Set<r020> set = this.items;
        if (set != null) {
            return set.size();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UserList [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", privacylevel=");
        sb.append(this.privacyLevel);
        sb.append(", isCollaborative=");
        sb.append(this.isCollaborative);
        sb.append(", ownerId=");
        return d6e.r(sb, "]", this.ownerId);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum b {
        USER_BUILT_IN(s320.BuiltIn.getSystemName()),
        USER_CUSTOM(s320.Custom.getSystemName());

        private final String systemName;
        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        public static final a Companion = new a(null);

        b(String str) {
            this.systemName = str;
        }

        public static final b fromSystemName(String str) {
            return Companion.fromSystemName(str);
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getSystemName() {
            return this.systemName;
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b fromSystemName(String str) {
                str.getClass();
                b bVar = b.USER_BUILT_IN;
                if (Intrinsics.f(str, bVar.getSystemName())) {
                    return bVar;
                }
                b bVar2 = b.USER_CUSTOM;
                if (Intrinsics.f(str, bVar2.getSystemName())) {
                    return bVar2;
                }
                return null;
            }

            private a() {
            }
        }
    }

    public fy10() {
        this.name = "";
        this.description = "";
        this.itemCountBreakdown = new LinkedHashMap();
    }

    public fy10(long j, long j2, long j3, String str, String str2, b bVar) {
        str.getClass();
        str2.getClass();
        this.name = "";
        this.description = "";
        this.itemCountBreakdown = new LinkedHashMap();
        this.localId = j;
        this.remoteId = j2;
        this.userId = j3;
        this.name = str;
        this.description = str2;
        this.type = bVar;
        this.items = new LinkedHashSet();
        this.markedForDeletion = false;
        this.markedForSync = false;
    }
}
