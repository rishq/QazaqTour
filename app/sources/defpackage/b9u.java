package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class b9u {
    public static final o8u Companion = new o8u();
    public static final xvh[] d;
    public final List a;
    public final x8u b;
    public final List c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new o4u((byte) 7)), null, myh.a(f2iVar, new o4u((byte) 8))};
    }

    public /* synthetic */ b9u(int i, List list, x8u x8uVar, List list2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, g8u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = x8uVar;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9u)) {
            return false;
        }
        b9u b9uVar = (b9u) obj;
        return Intrinsics.f(this.a, b9uVar.a) && Intrinsics.f(this.b, b9uVar.b) && Intrinsics.f(this.c, b9uVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoutingInfoResponseApiModel(routingTypes=");
        sb.append(this.a);
        sb.append(", costings=");
        sb.append(this.b);
        sb.append(", activityTypes=");
        return u.l(")", sb, this.c);
    }
}
