package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class kec implements ffc {
    public static final iec Companion = new iec();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(16))};
    public final k7b a;

    public /* synthetic */ kec(int i, k7b k7bVar) {
        if (1 == (i & 1)) {
            this.a = k7bVar;
        } else {
            waj.j0(i, 1, hec.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kec) && Intrinsics.f(this.a, ((kec) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ExpiringRetentionDiscount(retentionState=" + this.a + ")";
    }

    public kec(k7b k7bVar) {
        this.a = k7bVar;
    }
}
