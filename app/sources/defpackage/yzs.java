package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yzs {
    public final List a;
    public final List b;
    public final int c;
    public final qa5 d;

    public yzs(List list, List list2, int i, qa5 qa5Var) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = qa5Var;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yzs)) {
            return false;
        }
        yzs yzsVar = (yzs) obj;
        return Intrinsics.f(this.a, yzsVar.a) && Intrinsics.f(this.b, yzsVar.b) && this.c == yzsVar.c && Intrinsics.f(this.d, yzsVar.d);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b), 31);
        qa5 qa5Var = this.d;
        return iA + (qa5Var == null ? 0 : qa5Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("RemoteReviews(items=", ", activities=", ", totalReviewsCount=", this.a, this.b);
        sbX.append(this.c);
        sbX.append(", communityRating=");
        sbX.append(this.d);
        sbX.append(")");
        return sbX.toString();
    }
}
