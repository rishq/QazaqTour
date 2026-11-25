package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ycc implements ddc {
    public static final xcc Companion = new xcc();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(12))};
    public final nnx a;

    public /* synthetic */ ycc(int i, nnx nnxVar) {
        if (1 == (i & 1)) {
            this.a = nnxVar;
        } else {
            waj.j0(i, 1, wcc.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ycc) && Intrinsics.f(this.a, ((ycc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ResumeCancelledSub(tier=" + this.a + ")";
    }

    public ycc(nnx nnxVar) {
        this.a = nnxVar;
    }
}
