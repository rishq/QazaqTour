package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a80 {
    public static final a80 g;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    static {
        y9a y9aVar = y9a.b;
        g = new a80(y9aVar, y9aVar, y9aVar, y9aVar, y9aVar, y9aVar);
    }

    public a80(List list, List list2, List list3, List list4, List list5, List list6) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a80)) {
            return false;
        }
        a80 a80Var = (a80) obj;
        return Intrinsics.f(this.a, a80Var.a) && Intrinsics.f(this.b, a80Var.b) && Intrinsics.f(this.c, a80Var.c) && Intrinsics.f(this.d, a80Var.d) && Intrinsics.f(this.e, a80Var.e) && Intrinsics.f(this.f, a80Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.b(fbu.b(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("TrailAttributes(activities=", ", features=", ", obstacles=", this.a, this.b);
        rr4.C(sbX, this.c, ", ratingReasons=", this.d, ", trailInfo=");
        sbX.append(this.e);
        sbX.append(", conditionOptions=");
        sbX.append(this.f);
        sbX.append(")");
        return sbX.toString();
    }
}
