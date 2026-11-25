package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class x2u {
    public static final q2u Companion = new q2u();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new lws(28)), null};
    public final List a;
    public final t2u b;

    public /* synthetic */ x2u(int i, List list, t2u t2uVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, p2u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = t2uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2u)) {
            return false;
        }
        x2u x2uVar = (x2u) obj;
        return Intrinsics.f(this.a, x2uVar.a) && Intrinsics.f(this.b, x2uVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        t2u t2uVar = this.b;
        return iHashCode + (t2uVar != null ? Integer.hashCode(t2uVar.a) : 0);
    }

    public final String toString() {
        return "RoutePhotosCarouselResponseApiModel(photos=" + this.a + ", metadata=" + this.b + ")";
    }
}
