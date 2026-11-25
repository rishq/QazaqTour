package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class gb7 extends yb7 {
    public static final fb7 Companion = new fb7();
    public final long c;
    public final Long d;

    public /* synthetic */ gb7(int i, long j, Long l) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, eb7.a.getDescriptor());
            throw null;
        }
        this.c = j;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb7)) {
            return false;
        }
        gb7 gb7Var = (gb7) obj;
        return this.c == gb7Var.c && Intrinsics.f(this.d, gb7Var.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.c) * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("CustomRoute(mapLocalId=", this.c, ", mapRemoteId=", this.d);
        sbU.append(")");
        return sbU.toString();
    }

    public gb7(long j, Long l) {
        this.c = j;
        this.d = l;
    }
}
