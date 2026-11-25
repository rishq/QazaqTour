package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xz5 {
    public final wdi a;
    public final oe0 b;
    public final Integer c;
    public final Integer d;
    public final long e;
    public final jpx f;

    public xz5(wdi wdiVar, oe0 oe0Var, Integer num, Integer num2, long j, jpx jpxVar, int i) {
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        jpxVar = (i & 32) != 0 ? null : jpxVar;
        wdiVar.getClass();
        oe0Var.getClass();
        this.a = wdiVar;
        this.b = oe0Var;
        this.c = num;
        this.d = num2;
        this.e = j;
        this.f = jpxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz5)) {
            return false;
        }
        xz5 xz5Var = (xz5) obj;
        return this.a == xz5Var.a && this.b == xz5Var.b && Intrinsics.f(this.c, xz5Var.c) && Intrinsics.f(this.d, xz5Var.d) && this.e == xz5Var.e && Intrinsics.f(this.f, xz5Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iB = u.b((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.e);
        jpx jpxVar = this.f;
        return iB + (jpxVar != null ? jpxVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionAnalyticsContext(action=");
        sb.append(this.a);
        sb.append(", itemLocation=");
        sb.append(this.b);
        sb.append(", itemIndex=");
        sh5.x(sb, this.c, ", carouselIndex=", this.d, ", targetUserId=");
        sb.append(this.e);
        sb.append(", suggestionContext=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
