package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cst {
    public final List a;
    public final qa5 b;

    public cst(List list, qa5 qa5Var) {
        list.getClass();
        this.a = list;
        this.b = qa5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cst)) {
            return false;
        }
        cst cstVar = (cst) obj;
        return Intrinsics.f(this.a, cstVar.a) && Intrinsics.f(this.b, cstVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qa5 qa5Var = this.b;
        return iHashCode + (qa5Var == null ? 0 : qa5Var.hashCode());
    }

    public final String toString() {
        return "ReviewsCollection(reviews=" + this.a + ", communityRating=" + this.b + ")";
    }
}
