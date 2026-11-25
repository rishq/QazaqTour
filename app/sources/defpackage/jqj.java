package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jqj {
    public static final fqj Companion = new fqj();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new v5j((byte) 15))};
    public final List a;

    public /* synthetic */ jqj(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, eqj.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jqj) && Intrinsics.f(this.a, ((jqj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("MapBulkSectionsApiModel(results=", ")", this.a);
    }
}
