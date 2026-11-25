package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class n7f {
    public static final m7f Companion = new m7f();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new a7f(4)), null};
    public final List a;
    public final duo b;

    public n7f(int i, List list, duo duoVar) {
        this.a = (i & 1) == 0 ? y9a.b : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = duoVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7f)) {
            return false;
        }
        n7f n7fVar = (n7f) obj;
        return Intrinsics.f(this.a, n7fVar.a) && Intrinsics.f(this.b, n7fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        duo duoVar = this.b;
        return iHashCode + (duoVar == null ? 0 : duoVar.hashCode());
    }

    public final String toString() {
        return "GroundReportsResponse(groundReports=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
