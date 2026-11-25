package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class s17 {
    public static final r17 Companion = new r17();
    public static final xvh[] c;
    public final List a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new nj5((byte) 22)), myh.a(f2iVar, new nj5((byte) 23))};
    }

    public /* synthetic */ s17(List list, List list2, int i) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, q17.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s17)) {
            return false;
        }
        s17 s17Var = (s17) obj;
        return Intrinsics.f(this.a, s17Var.a) && Intrinsics.f(this.b, s17Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.i("CuesApiModel(forwardPath=", ", reversePath=", ")", this.a, this.b);
    }
}
