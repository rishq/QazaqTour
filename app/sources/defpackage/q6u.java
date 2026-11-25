package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class q6u {
    public static final m6u Companion = new m6u();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new o4u(4)), null};
    public final List a;
    public final wxw b;

    public /* synthetic */ q6u(int i, List list, wxw wxwVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, i6u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wxwVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q6u)) {
            return false;
        }
        q6u q6uVar = (q6u) obj;
        return Intrinsics.f(this.a, q6uVar.a) && Intrinsics.f(this.b, q6uVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wxw wxwVar = this.b;
        return iHashCode + (wxwVar == null ? 0 : wxwVar.hashCode());
    }

    public final String toString() {
        return "RouteSummaryResultApiModel(itinerary=" + this.a + ", splitResult=" + this.b + ")";
    }
}
