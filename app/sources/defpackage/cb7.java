package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class cb7 extends yb7 {
    public static final bb7 Companion = new bb7();
    public final long c;
    public final Long d;

    public /* synthetic */ cb7(int i, long j, Long l) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ab7.a.getDescriptor());
            throw null;
        }
        this.c = j;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb7)) {
            return false;
        }
        cb7 cb7Var = (cb7) obj;
        return this.c == cb7Var.c && Intrinsics.f(this.d, cb7Var.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.c) * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("ActivityRoute(mapLocalId=", this.c, ", mapRemoteId=", this.d);
        sbU.append(")");
        return sbU.toString();
    }

    public cb7(long j, Long l) {
        this.c = j;
        this.d = l;
    }
}
