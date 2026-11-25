package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class tu1 {
    public static final ju1 Companion = new ju1();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new au1(1)), null, null};
    public final List a;
    public final mu1 b;
    public final iu1 c;

    public /* synthetic */ tu1(int i, List list, mu1 mu1Var, iu1 iu1Var) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, cu1.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = mu1Var;
        this.c = iu1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu1)) {
            return false;
        }
        tu1 tu1Var = (tu1) obj;
        return Intrinsics.f(this.a, tu1Var.a) && Intrinsics.f(this.b, tu1Var.b) && Intrinsics.f(this.c, tu1Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        mu1 mu1Var = this.b;
        int iHashCode2 = (iHashCode + (mu1Var == null ? 0 : mu1Var.hashCode())) * 31;
        iu1 iu1Var = this.c;
        return iHashCode2 + (iu1Var != null ? iu1Var.hashCode() : 0);
    }

    public final String toString() {
        return "ArFinderLandmarkResponseApiModel(pois=" + this.a + ", pagination=" + this.b + ", boundingBox=" + this.c + ")";
    }
}
