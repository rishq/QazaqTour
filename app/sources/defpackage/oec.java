package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class oec implements ffc {
    public static final mec Companion = new mec();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(17))};
    public final nnx a;

    public /* synthetic */ oec(int i, nnx nnxVar) {
        if (1 == (i & 1)) {
            this.a = nnxVar;
        } else {
            waj.j0(i, 1, lec.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oec) && Intrinsics.f(this.a, ((oec) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FeatureInfoForAutorenewingSub(tier=" + this.a + ")";
    }

    public oec(nnx nnxVar) {
        nnxVar.getClass();
        this.a = nnxVar;
    }
}
