package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class kvx {
    public static final gvx Companion = new gvx();
    public static final xvh[] c;
    public final List a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new ekx((byte) 15)), myh.a(f2iVar, new ekx((byte) 16))};
    }

    public kvx(List list, List list2, int i) {
        if (2 != (i & 2)) {
            waj.j0(i, 2, cvx.a.getDescriptor());
            throw null;
        }
        this.a = (i & 1) == 0 ? y9a.b : list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvx)) {
            return false;
        }
        kvx kvxVar = (kvx) obj;
        return Intrinsics.f(this.a, kvxVar.a) && Intrinsics.f(this.b, kvxVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("SurfaceTypeApiModel(segments=", ", aggregation=", ")", this.a, this.b);
    }
}
