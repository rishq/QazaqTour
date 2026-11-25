package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class stl extends oul {
    public static final rtl Companion = new rtl();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new prl(20))};
    public final ulx b;

    public /* synthetic */ stl(int i, ulx ulxVar) {
        if (1 == (i & 1)) {
            this.b = ulxVar;
        } else {
            waj.j0(i, 1, qtl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof stl) && Intrinsics.f(this.b, ((stl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "SubscriptionManagement(screen=" + this.b + ")";
    }

    public stl(ulx ulxVar) {
        this.b = ulxVar;
    }
}
