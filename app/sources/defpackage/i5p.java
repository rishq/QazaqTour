package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5p {
    public final List a;
    public final List b;
    public final long c;

    public i5p(List list, List list2, long j) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5p)) {
            return false;
        }
        i5p i5pVar = (i5p) obj;
        if (!Intrinsics.f(this.a, i5pVar.a) || !Intrinsics.f(this.b, i5pVar.b)) {
            return false;
        }
        long j = i5pVar.c;
        int i = h5p.b;
        int i2 = xty.b;
        return wu9.d(this.c, j);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        int i = h5p.b;
        int i2 = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.c) + iB;
    }

    public final String toString() {
        int i = h5p.b;
        return u.p(rr4.x("ParkAlertsModel(sections=", ", links=", ", updatedAtTime=", this.a, this.b), d6e.B("UpdatedAtTime(value=", xty.b(this.c), ")"), ")");
    }

    public /* synthetic */ i5p(List list, List list2, long j, int i) {
        this(list, list2, j);
    }
}
