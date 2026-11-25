package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ihi {
    public static final hhi Companion = new hhi();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new nei(2))};
    public final List a;

    public /* synthetic */ ihi(int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ihi) && Intrinsics.f(this.a, ((ihi) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return yjx.j("ListHighlightMetadataApiModel(trailIds=", ")", this.a);
    }
}
