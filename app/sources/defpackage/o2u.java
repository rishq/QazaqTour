package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class o2u {
    public static final e2u Companion = new e2u();
    public static final xvh[] c;
    public final List a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new lws((byte) 26)), myh.a(f2iVar, new lws((byte) 27))};
    }

    public /* synthetic */ o2u(List list, List list2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, d2u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2u)) {
            return false;
        }
        o2u o2uVar = (o2u) obj;
        return Intrinsics.f(this.a, o2uVar.a) && Intrinsics.f(this.b, o2uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("RoutePhotoTourResponseApiModel(smoothedElevations=", ", locations=", ")", this.a, this.b);
    }
}
