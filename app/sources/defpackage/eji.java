package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eji {
    private final Long itemLocalId;
    private final Long itemRemoteId;
    private final r020.b type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public eji(r020 r020Var) {
        this(r020Var.getType(), r020Var.getItemRemoteId(), r020Var.getItemLocalId());
        r020Var.getClass();
    }

    public static /* synthetic */ eji copy$default(eji ejiVar, r020.b bVar, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = ejiVar.type;
        }
        if ((i & 2) != 0) {
            l = ejiVar.itemRemoteId;
        }
        if ((i & 4) != 0) {
            l2 = ejiVar.itemLocalId;
        }
        return ejiVar.copy(bVar, l, l2);
    }

    public final r020.b component1() {
        return this.type;
    }

    public final Long component2() {
        return this.itemRemoteId;
    }

    public final Long component3() {
        return this.itemLocalId;
    }

    public final eji copy(r020.b bVar, Long l, Long l2) {
        bVar.getClass();
        return new eji(bVar, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eji)) {
            return false;
        }
        eji ejiVar = (eji) obj;
        return this.type == ejiVar.type && Intrinsics.f(this.itemRemoteId, ejiVar.itemRemoteId) && Intrinsics.f(this.itemLocalId, ejiVar.itemLocalId);
    }

    public final Long getItemLocalId() {
        return this.itemLocalId;
    }

    public final Long getItemRemoteId() {
        return this.itemRemoteId;
    }

    public final r020.b getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Long l = this.itemRemoteId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.itemLocalId;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final boolean matchesItem(r020 r020Var) {
        r020Var.getClass();
        if (this.type != r020Var.getType()) {
            return false;
        }
        Long l = this.itemRemoteId;
        long jLongValue = l != null ? l.longValue() : -1L;
        Long itemRemoteId = r020Var.getItemRemoteId();
        if (itemRemoteId != null && jLongValue == itemRemoteId.longValue()) {
            return true;
        }
        Long l2 = this.itemLocalId;
        long jLongValue2 = l2 != null ? l2.longValue() : -1L;
        Long itemLocalId = r020Var.getItemLocalId();
        return itemLocalId != null && jLongValue2 == itemLocalId.longValue();
    }

    public String toString() {
        r020.b bVar = this.type;
        Long l = this.itemRemoteId;
        Long l2 = this.itemLocalId;
        StringBuilder sb = new StringBuilder("ListItemIdentifier(type=");
        sb.append(bVar);
        sb.append(", itemRemoteId=");
        sb.append(l);
        sb.append(", itemLocalId=");
        return h18.m(sb, l2, ")");
    }

    public eji(r020.b bVar, Long l, Long l2) {
        bVar.getClass();
        this.type = bVar;
        this.itemRemoteId = l;
        this.itemLocalId = l2;
    }
}
