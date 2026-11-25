package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class b2u {
    public static final a2u Companion = new a2u();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new lws(25))};
    public final List a;

    public /* synthetic */ b2u(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, z1u.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b2u) && Intrinsics.f(this.a, ((b2u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Route(paths=", ")", this.a);
    }

    public b2u(ArrayList arrayList) {
        this.a = arrayList;
    }
}
