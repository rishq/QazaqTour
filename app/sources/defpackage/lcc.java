package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lcc implements ddc {
    public static final kcc Companion = new kcc();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new jyb(6))};
    public final j920 a;

    public /* synthetic */ lcc(int i, j920 j920Var) {
        if (1 == (i & 1)) {
            this.a = j920Var;
        } else {
            waj.j0(i, 1, jcc.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lcc) && Intrinsics.f(this.a, ((lcc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ClaimedWebRetentionDiscount(updatedSub=" + this.a + ")";
    }

    public lcc(j920 j920Var) {
        j920Var.getClass();
        this.a = j920Var;
    }
}
