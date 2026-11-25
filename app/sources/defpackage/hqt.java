package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hqt {
    public final long a;
    public final Long b;
    public final boolean c;
    public final boolean d;

    public hqt(long j, Long l, boolean z, boolean z2) {
        this.a = j;
        this.b = l;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hqt)) {
            return false;
        }
        hqt hqtVar = (hqt) obj;
        return this.a == hqtVar.a && Intrinsics.f(this.b, hqtVar.b) && this.c == hqtVar.c && this.d == hqtVar.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        return Boolean.hashCode(this.d) + jg3.b((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("ReviewSyncStateEntity(reviewLocalId=", this.a, ", reviewCanonicalId=", this.b);
        hza.k(", isMarkedForSync=", ", isMarkedForDeletion=", sbU, this.c, this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
