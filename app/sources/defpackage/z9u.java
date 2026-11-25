package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class z9u {
    public static final s9u Companion = new s9u();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new o4u(17)), null};
    public final List a;
    public final eov b;

    public /* synthetic */ z9u(int i, List list, eov eovVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, r9u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = eovVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9u)) {
            return false;
        }
        z9u z9uVar = (z9u) obj;
        return Intrinsics.f(this.a, z9uVar.a) && this.b == z9uVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RoutingMetadataRequestApiModel(routes=" + this.a + ", activityUid=" + this.b + ")";
    }

    public z9u(List list, eov eovVar) {
        list.getClass();
        eovVar.getClass();
        this.a = list;
        this.b = eovVar;
    }
}
