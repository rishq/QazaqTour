package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sec implements ffc {
    public static final qec Companion = new qec();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(18))};
    public final nnx a;

    public /* synthetic */ sec(int i, nnx nnxVar) {
        if (1 == (i & 1)) {
            this.a = nnxVar;
        } else {
            waj.j0(i, 1, pec.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sec) && Intrinsics.f(this.a, ((sec) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NativeResubscribeExpiredSub(tier=" + this.a + ")";
    }

    public sec(nnx nnxVar) {
        nnxVar.getClass();
        this.a = nnxVar;
    }
}
