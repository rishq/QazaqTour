package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002EFBs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0088\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b7\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b8\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b;\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b<\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b=\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010$R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b@\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010'R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bC\u0010'¨\u0006G"}, d2 = {"Lr020;", "", "", "id", "remoteId", r020.LIST_LOCAL_ID_COLUMN, "Lr020$b;", LinkHeader.Parameters.Type, r020.ITEM_REMOTE_ID_COLUMN, "itemLocalId", "sortOrder", "", "markedForSync", r020.MARKED_FOR_DELETION_COLUMN, "Ljava/time/Instant;", "createdAt", "updatedAt", "<init>", "(JLjava/lang/Long;JLr020$b;Ljava/lang/Long;Ljava/lang/Long;JZZLjava/time/Instant;Ljava/time/Instant;)V", "Ld120;", "toDomainDefault", "()Ld120;", "Leji;", "identifier", "()Leji;", "component1", "()J", "component2", "()Ljava/lang/Long;", "component3", "component4", "()Lr020$b;", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()Ljava/time/Instant;", "component11", "copy", "(JLjava/lang/Long;JLr020$b;Ljava/lang/Long;Ljava/lang/Long;JZZLjava/time/Instant;Ljava/time/Instant;)Lr020;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/Long;", "getRemoteId", "getListLocalId", "Lr020$b;", "getType", "getItemRemoteId", "getItemLocalId", "getSortOrder", "Z", "getMarkedForSync", "getMarkedForDeletion", "Ljava/time/Instant;", "getCreatedAt", "getUpdatedAt", "Companion", "a", "b", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class r020 {
    public static final String ITEM_REMOTE_ID_COLUMN = "itemRemoteId";
    public static final String LIST_LOCAL_ID_COLUMN = "listLocalId";
    public static final String MARKED_FOR_DELETION_COLUMN = "markedForDeletion";
    public static final String TABLE_NAME = "UserListItem2";
    private final Instant createdAt;

    @sza
    private final long id;
    private final Long itemLocalId;

    @SerializedName("objectId")
    private final Long itemRemoteId;
    private final long listLocalId;
    private final boolean markedForDeletion;
    private final boolean markedForSync;

    @SerializedName("id")
    private final Long remoteId;

    @SerializedName("order")
    private final long sortOrder;
    private final b type;
    private final Instant updatedAt;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lr020$b;", "", "", "serializedName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lx120;", "toDomain", "()Lx120;", "Ljava/lang/String;", "getSerializedName", "()Ljava/lang/String;", "Trail", "Map", "Recording", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum b {
        Trail("trail"),
        Map(b40.PRESENTATION_TYPE_MAP),
        Recording("track");

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
        private final String serializedName;

        b(String str) {
            this.serializedName = str;
        }

        public static wra getEntries() {
            return $ENTRIES;
        }

        public final String getSerializedName() {
            return this.serializedName;
        }

        public final x120 toDomain() {
            int i = s020.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return x120.Trail;
            }
            if (i == 2) {
                return x120.Map;
            }
            if (i == 3) {
                return x120.Recording;
            }
            k530.a();
            return null;
        }
    }

    public /* synthetic */ r020(long j, Long l, long j2, b bVar, Long l2, Long l3, long j3, boolean z, boolean z2, Instant instant, Instant instant2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, l, j2, (i & 8) != 0 ? b.Trail : bVar, l2, l3, j3, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? null : instant, (i & 1024) != 0 ? null : instant2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Instant getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Instant getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRemoteId() {
        return this.remoteId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getListLocalId() {
        return this.listLocalId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final b getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getItemRemoteId() {
        return this.itemRemoteId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getItemLocalId() {
        return this.itemLocalId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMarkedForSync() {
        return this.markedForSync;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMarkedForDeletion() {
        return this.markedForDeletion;
    }

    public final r020 copy(long id, Long remoteId, long listLocalId, b type, Long itemRemoteId, Long itemLocalId, long sortOrder, boolean markedForSync, boolean markedForDeletion, Instant createdAt, Instant updatedAt) {
        type.getClass();
        return new r020(id, remoteId, listLocalId, type, itemRemoteId, itemLocalId, sortOrder, markedForSync, markedForDeletion, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof r020)) {
            return false;
        }
        r020 r020Var = (r020) other;
        return this.id == r020Var.id && Intrinsics.f(this.remoteId, r020Var.remoteId) && this.listLocalId == r020Var.listLocalId && this.type == r020Var.type && Intrinsics.f(this.itemRemoteId, r020Var.itemRemoteId) && Intrinsics.f(this.itemLocalId, r020Var.itemLocalId) && this.sortOrder == r020Var.sortOrder && this.markedForSync == r020Var.markedForSync && this.markedForDeletion == r020Var.markedForDeletion && Intrinsics.f(this.createdAt, r020Var.createdAt) && Intrinsics.f(this.updatedAt, r020Var.updatedAt);
    }

    public final Instant getCreatedAt() {
        return this.createdAt;
    }

    public final long getId() {
        return this.id;
    }

    public final Long getItemLocalId() {
        return this.itemLocalId;
    }

    public final Long getItemRemoteId() {
        return this.itemRemoteId;
    }

    public final long getListLocalId() {
        return this.listLocalId;
    }

    public final boolean getMarkedForDeletion() {
        return this.markedForDeletion;
    }

    public final boolean getMarkedForSync() {
        return this.markedForSync;
    }

    public final Long getRemoteId() {
        return this.remoteId;
    }

    public final long getSortOrder() {
        return this.sortOrder;
    }

    public final b getType() {
        return this.type;
    }

    public final Instant getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = (((this.type.hashCode() + u.b(((Long.hashCode(this.id) * 31) + (this.remoteId == null ? 0 : this.remoteId.hashCode())) * 31, 31, this.listLocalId)) * 31) + (this.itemRemoteId == null ? 0 : this.itemRemoteId.hashCode())) * 31;
        Long l = this.itemLocalId;
        int iB = jg3.b(jg3.b(u.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.sortOrder), 31, this.markedForSync), 31, this.markedForDeletion);
        Instant instant = this.createdAt;
        int iHashCode2 = (iB + (instant == null ? 0 : instant.hashCode())) * 31;
        Instant instant2 = this.updatedAt;
        return iHashCode2 + (instant2 != null ? instant2.hashCode() : 0);
    }

    public final eji identifier() {
        return new eji(this.type, this.itemRemoteId, this.itemLocalId);
    }

    public final d120 toDomainDefault() {
        Long l = this.itemRemoteId;
        long jH0 = 0;
        long jLongValue = l != null ? l.longValue() : 0L;
        long j = this.id;
        x120 domain = this.type.toDomain();
        Instant instant = this.createdAt;
        if (instant != null) {
            long epochMilli = instant.toEpochMilli();
            vu9 vu9Var = wu9.c;
            jH0 = bb20.H0(epochMilli, cv9.MILLISECONDS);
        }
        int i = xty.b;
        return new d120(jLongValue, j, domain, jH0);
    }

    public String toString() {
        long j = this.id;
        Long l = this.remoteId;
        long j2 = this.listLocalId;
        b bVar = this.type;
        Long l2 = this.itemRemoteId;
        Long l3 = this.itemLocalId;
        long j3 = this.sortOrder;
        boolean z = this.markedForSync;
        boolean z2 = this.markedForDeletion;
        Instant instant = this.createdAt;
        Instant instant2 = this.updatedAt;
        StringBuilder sbU = d6e.u("UserListItem2(id=", j, ", remoteId=", l);
        u.B(j2, ", listLocalId=", ", type=", sbU);
        sbU.append(bVar);
        sbU.append(", itemRemoteId=");
        sbU.append(l2);
        sbU.append(", itemLocalId=");
        sbU.append(l3);
        sbU.append(", sortOrder=");
        sbU.append(j3);
        hza.k(", markedForSync=", ", markedForDeletion=", sbU, z, z2);
        sbU.append(", createdAt=");
        sbU.append(instant);
        sbU.append(", updatedAt=");
        sbU.append(instant2);
        sbU.append(")");
        return sbU.toString();
    }

    public r020(long j, Long l, long j2, b bVar, Long l2, Long l3, long j3, boolean z, boolean z2, Instant instant, Instant instant2) {
        bVar.getClass();
        this.id = j;
        this.remoteId = l;
        this.listLocalId = j2;
        this.type = bVar;
        this.itemRemoteId = l2;
        this.itemLocalId = l3;
        this.sortOrder = j3;
        this.markedForSync = z;
        this.markedForDeletion = z2;
        this.createdAt = instant;
        this.updatedAt = instant2;
    }
}
