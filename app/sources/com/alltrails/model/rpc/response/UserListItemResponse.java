package com.alltrails.model.rpc.response;

import com.google.gson.annotations.SerializedName;
import defpackage.d6e;
import defpackage.hza;
import defpackage.i2l;
import defpackage.jg3;
import defpackage.r020;
import defpackage.sza;
import defpackage.u;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J|\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b0\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b3\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b4\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b5\u0010\u0013R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u0010\u001dR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b8\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\b:\u0010 ¨\u0006;"}, d2 = {"Lcom/alltrails/model/rpc/response/UserListItemResponse;", "", "", "id", "remoteId", r020.LIST_LOCAL_ID_COLUMN, "Lr020$b;", LinkHeader.Parameters.Type, r020.ITEM_REMOTE_ID_COLUMN, "itemLocalId", "sortOrder", "", "markedForSync", r020.MARKED_FOR_DELETION_COLUMN, "Li2l;", "metadata", "<init>", "(JLjava/lang/Long;JLr020$b;Ljava/lang/Long;Ljava/lang/Long;JZZLi2l;)V", "component1", "()J", "component2", "()Ljava/lang/Long;", "component3", "component4", "()Lr020$b;", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()Li2l;", "copy", "(JLjava/lang/Long;JLr020$b;Ljava/lang/Long;Ljava/lang/Long;JZZLi2l;)Lcom/alltrails/model/rpc/response/UserListItemResponse;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/Long;", "getRemoteId", "getListLocalId", "Lr020$b;", "getType", "getItemRemoteId", "getItemLocalId", "getSortOrder", "Z", "getMarkedForSync", "getMarkedForDeletion", "Li2l;", "getMetadata", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class UserListItemResponse {

    @sza
    private final long id;
    private final Long itemLocalId;

    @SerializedName("objectId")
    private final Long itemRemoteId;
    private final long listLocalId;
    private final boolean markedForDeletion;
    private final boolean markedForSync;
    private final i2l metadata;

    @SerializedName("id")
    private final Long remoteId;

    @SerializedName("order")
    private final long sortOrder;
    private final r020.b type;

    public /* synthetic */ UserListItemResponse(long j, Long l, long j2, r020.b bVar, Long l2, Long l3, long j3, boolean z, boolean z2, i2l i2lVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, l, j2, (i & 8) != 0 ? r020.b.Trail : bVar, l2, l3, j3, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, i2lVar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final i2l getMetadata() {
        return this.metadata;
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
    public final r020.b getType() {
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

    public final UserListItemResponse copy(long id, Long remoteId, long listLocalId, r020.b type, Long itemRemoteId, Long itemLocalId, long sortOrder, boolean markedForSync, boolean markedForDeletion, i2l metadata) {
        type.getClass();
        return new UserListItemResponse(id, remoteId, listLocalId, type, itemRemoteId, itemLocalId, sortOrder, markedForSync, markedForDeletion, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserListItemResponse)) {
            return false;
        }
        UserListItemResponse userListItemResponse = (UserListItemResponse) other;
        return this.id == userListItemResponse.id && Intrinsics.f(this.remoteId, userListItemResponse.remoteId) && this.listLocalId == userListItemResponse.listLocalId && this.type == userListItemResponse.type && Intrinsics.f(this.itemRemoteId, userListItemResponse.itemRemoteId) && Intrinsics.f(this.itemLocalId, userListItemResponse.itemLocalId) && this.sortOrder == userListItemResponse.sortOrder && this.markedForSync == userListItemResponse.markedForSync && this.markedForDeletion == userListItemResponse.markedForDeletion && Intrinsics.f(this.metadata, userListItemResponse.metadata);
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

    public final i2l getMetadata() {
        return this.metadata;
    }

    public final Long getRemoteId() {
        return this.remoteId;
    }

    public final long getSortOrder() {
        return this.sortOrder;
    }

    public final r020.b getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (((this.type.hashCode() + u.b(((Long.hashCode(this.id) * 31) + (this.remoteId == null ? 0 : this.remoteId.hashCode())) * 31, 31, this.listLocalId)) * 31) + (this.itemRemoteId == null ? 0 : this.itemRemoteId.hashCode())) * 31;
        Long l = this.itemLocalId;
        int iB = jg3.b(jg3.b(u.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.sortOrder), 31, this.markedForSync), 31, this.markedForDeletion);
        i2l i2lVar = this.metadata;
        return iB + (i2lVar != null ? i2lVar.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        Long l = this.remoteId;
        long j2 = this.listLocalId;
        r020.b bVar = this.type;
        Long l2 = this.itemRemoteId;
        Long l3 = this.itemLocalId;
        long j3 = this.sortOrder;
        boolean z = this.markedForSync;
        boolean z2 = this.markedForDeletion;
        i2l i2lVar = this.metadata;
        StringBuilder sbU = d6e.u("UserListItemResponse(id=", j, ", remoteId=", l);
        u.B(j2, ", listLocalId=", ", type=", sbU);
        sbU.append(bVar);
        sbU.append(", itemRemoteId=");
        sbU.append(l2);
        sbU.append(", itemLocalId=");
        sbU.append(l3);
        sbU.append(", sortOrder=");
        sbU.append(j3);
        hza.k(", markedForSync=", ", markedForDeletion=", sbU, z, z2);
        sbU.append(", metadata=");
        sbU.append(i2lVar);
        sbU.append(")");
        return sbU.toString();
    }

    public UserListItemResponse(long j, Long l, long j2, r020.b bVar, Long l2, Long l3, long j3, boolean z, boolean z2, i2l i2lVar) {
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
        this.metadata = i2lVar;
    }
}
