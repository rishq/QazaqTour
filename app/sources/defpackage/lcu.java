package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lcu {
    public static final hcu Companion = new hcu();
    public static final xvh[] d;
    public final List a;
    public final nov b;
    public final List c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new o4u((byte) 26)), null, myh.a(f2iVar, new o4u((byte) 27))};
    }

    public /* synthetic */ lcu(int i, List list, nov novVar, List list2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, gcu.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = novVar;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lcu)) {
            return false;
        }
        lcu lcuVar = (lcu) obj;
        return Intrinsics.f(this.a, lcuVar.a) && Intrinsics.f(this.b, lcuVar.b) && Intrinsics.f(this.c, lcuVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoutingRouteResponseApiModel(routes=");
        sb.append(this.a);
        sb.append(", costings=");
        sb.append(this.b);
        sb.append(", alerts=");
        return u.l(")", sb, this.c);
    }
}
