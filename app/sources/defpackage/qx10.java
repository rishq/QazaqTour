package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class qx10 {
    public static final px10 Companion = new px10();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new ll10(29)), null};
    public final List a;
    public final iuo b;

    public /* synthetic */ qx10(int i, List list, iuo iuoVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = iuoVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx10)) {
            return false;
        }
        qx10 qx10Var = (qx10) obj;
        return Intrinsics.f(this.a, qx10Var.a) && Intrinsics.f(this.b, qx10Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        iuo iuoVar = this.b;
        return iHashCode + (iuoVar != null ? iuoVar.hashCode() : 0);
    }

    public final String toString() {
        return "UserEventsResponse(events=" + this.a + ", pageInfo=" + this.b + ")";
    }
}
