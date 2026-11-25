package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pw20 implements uw20 {
    public static final ow20 Companion = new ow20();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new wx10(15))};
    public final double a;
    public final List b;

    public /* synthetic */ pw20(int i, double d, List list) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, nw20.a.getDescriptor());
            throw null;
        }
        this.a = d;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pw20)) {
            return false;
        }
        pw20 pw20Var = (pw20) obj;
        return Double.compare(this.a, pw20Var.a) == 0 && Intrinsics.f(this.b, pw20Var.b);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "WearSchemaRouteLoaded(routeLength=" + this.a + ", verifiedRoutePolylines=" + this.b + ")";
    }

    public pw20(double d, List list) {
        this.a = d;
        this.b = list;
    }
}
