package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class q9u {
    public static final j9u Companion = new j9u();
    public static final xvh[] d;
    public final List a;
    public final List b;
    public final int c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new o4u((byte) 14)), myh.a(f2iVar, new o4u((byte) 15)), null};
    }

    public q9u(int i, List list, List list2, int i2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, i9u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9u)) {
            return false;
        }
        q9u q9uVar = (q9u) obj;
        return Intrinsics.f(this.a, q9uVar.a) && Intrinsics.f(this.b, q9uVar.b) && this.c == q9uVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d6e.q(rr4.x("RoutingMapMatchResponseApiModel(routes=", ", alerts=", ", errors=", this.a, this.b), ")", this.c);
    }
}
