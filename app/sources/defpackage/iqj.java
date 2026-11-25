package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iqj {
    public static final hqj Companion = new hqj();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new v5j((byte) 16))};
    public final long a;
    public final List b;

    public /* synthetic */ iqj(long j, List list, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, gqj.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqj)) {
            return false;
        }
        iqj iqjVar = (iqj) obj;
        return this.a == iqjVar.a && Intrinsics.f(this.b, iqjVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SectionResult(mapId=" + this.a + ", sections=" + this.b + ")";
    }
}
