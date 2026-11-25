package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p4l {
    private final boolean isMarkedForDeletion;
    private final Long itemLocalId;
    private final Long itemRemoteId;
    private final r020.b itemType;

    public p4l(Long l, Long l2, r020.b bVar, boolean z) {
        bVar.getClass();
        this.itemRemoteId = l;
        this.itemLocalId = l2;
        this.itemType = bVar;
        this.isMarkedForDeletion = z;
    }

    public static /* synthetic */ p4l copy$default(p4l p4lVar, Long l, Long l2, r020.b bVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            l = p4lVar.itemRemoteId;
        }
        if ((i & 2) != 0) {
            l2 = p4lVar.itemLocalId;
        }
        if ((i & 4) != 0) {
            bVar = p4lVar.itemType;
        }
        if ((i & 8) != 0) {
            z = p4lVar.isMarkedForDeletion;
        }
        return p4lVar.copy(l, l2, bVar, z);
    }

    public final Long component1() {
        return this.itemRemoteId;
    }

    public final Long component2() {
        return this.itemLocalId;
    }

    public final r020.b component3() {
        return this.itemType;
    }

    public final boolean component4() {
        return this.isMarkedForDeletion;
    }

    public final p4l copy(Long l, Long l2, r020.b bVar, boolean z) {
        bVar.getClass();
        return new p4l(l, l2, bVar, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4l)) {
            return false;
        }
        p4l p4lVar = (p4l) obj;
        return Intrinsics.f(this.itemRemoteId, p4lVar.itemRemoteId) && Intrinsics.f(this.itemLocalId, p4lVar.itemLocalId) && this.itemType == p4lVar.itemType && this.isMarkedForDeletion == p4lVar.isMarkedForDeletion;
    }

    public final Long getItemLocalId() {
        return this.itemLocalId;
    }

    public final Long getItemRemoteId() {
        return this.itemRemoteId;
    }

    public final r020.b getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        Long l = this.itemRemoteId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.itemLocalId;
        return Boolean.hashCode(this.isMarkedForDeletion) + ((this.itemType.hashCode() + ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31)) * 31);
    }

    public final boolean isMarkedForDeletion() {
        return this.isMarkedForDeletion;
    }

    public String toString() {
        Long l = this.itemRemoteId;
        Long l2 = this.itemLocalId;
        r020.b bVar = this.itemType;
        boolean z = this.isMarkedForDeletion;
        StringBuilder sbD = phd.d("MinimalUserListItemEntity(itemRemoteId=", l, ", itemLocalId=", l2, ", itemType=");
        sbD.append(bVar);
        sbD.append(", isMarkedForDeletion=");
        sbD.append(z);
        sbD.append(")");
        return sbD.toString();
    }
}
