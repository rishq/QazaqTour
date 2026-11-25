package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class kea {
    public static final jea Companion = new jea();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new qba(3))};
    public final long a;
    public final List b;

    public /* synthetic */ kea(long j, List list, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, iea.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kea)) {
            return false;
        }
        kea keaVar = (kea) obj;
        return this.a == keaVar.a && Intrinsics.f(this.b, keaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Response(userId=" + this.a + ", permissions=" + this.b + ")";
    }
}
