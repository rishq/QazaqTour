package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jst {
    public final long a;
    public final List b;
    public final List c;
    public final List d;
    public final String e;

    public jst(long j, List list, List list2, List list3, String str) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        str.getClass();
        this.a = j;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jst)) {
            return false;
        }
        jst jstVar = (jst) obj;
        return this.a == jstVar.a && Intrinsics.f(this.b, jstVar.b) && Intrinsics.f(this.c, jstVar.c) && Intrinsics.f(this.d, jstVar.d) && Intrinsics.f(this.e, jstVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(fbu.b(fbu.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewsFilterSearchRequest(trailRemoteId=");
        sb.append(this.a);
        sb.append(", activities=");
        sb.append(this.b);
        sb.append(", months=");
        sb.append(this.c);
        sb.append(", ratings=");
        sb.append(this.d);
        return u.q(sb, ", query=", this.e, ")");
    }
}
