package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class na8 {
    public final long a;
    public final Long b;
    public final Long c;
    public final Long d;

    public na8(long j, Long l, Long l2, Long l3) {
        this.a = j;
        this.b = l;
        this.c = l2;
        this.d = l3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof na8)) {
            return false;
        }
        na8 na8Var = (na8) obj;
        return this.a == na8Var.a && Intrinsics.f(this.b, na8Var.b) && Intrinsics.f(this.c, na8Var.c) && Intrinsics.f(this.d, na8Var.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.d;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("EntityExpiration(_expirationId=", this.a, ", timeCreatedMsFromUnixEpoch=", this.b);
        sbU.append(", timeUpdatedMsFromUnixEpoch=");
        sbU.append(this.c);
        sbU.append(", expiryInSeconds=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
