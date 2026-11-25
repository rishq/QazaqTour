package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lca {
    public static final kca Companion = new kca();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new qba(1)), null};
    public final List a;
    public final ica b;

    public lca(int i, List list, ica icaVar) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = icaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lca)) {
            return false;
        }
        lca lcaVar = (lca) obj;
        return Intrinsics.f(this.a, lcaVar.a) && Intrinsics.f(this.b, lcaVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ica icaVar = this.b;
        return iHashCode + (icaVar == null ? 0 : icaVar.hashCode());
    }

    public final String toString() {
        return "Response(trailIds=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
