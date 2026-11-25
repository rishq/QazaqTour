package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fy20 {
    public final String a;
    public final String b;
    public final cy20 c;
    public final ey20 d;
    public final Integer e;

    public fy20(String str, String str2, cy20 cy20Var, ey20 ey20Var, Integer num) {
        str.getClass();
        str2.getClass();
        cy20Var.getClass();
        ey20Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = cy20Var;
        this.d = ey20Var;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy20)) {
            return false;
        }
        fy20 fy20Var = (fy20) obj;
        return Intrinsics.f(this.a, fy20Var.a) && Intrinsics.f(this.b, fy20Var.b) && this.c == fy20Var.c && this.d == fy20Var.d && Intrinsics.f(this.e, fy20Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31;
        Integer num = this.e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TerrainCondition(title=", this.a, ", description=", this.b, ", iconKey=");
        sbW.append(this.c);
        sbW.append(", subtitleSource=");
        sbW.append(this.d);
        sbW.append(", reviewsCount=");
        return jwo.l(sbW, this.e, ")");
    }
}
