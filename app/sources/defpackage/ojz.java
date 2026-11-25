package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ojz implements qjz {
    public final vx20 a;
    public final pn5 b;
    public final Integer c;
    public final cy20 d;

    public ojz(vx20 vx20Var, pn5 pn5Var, Integer num, cy20 cy20Var) {
        this.a = vx20Var;
        this.b = pn5Var;
        this.c = num;
        this.d = cy20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ojz)) {
            return false;
        }
        ojz ojzVar = (ojz) obj;
        return this.a == ojzVar.a && this.b == ojzVar.b && Intrinsics.f(this.c, ojzVar.c) && this.d == ojzVar.d;
    }

    public final int hashCode() {
        vx20 vx20Var = this.a;
        int iHashCode = (vx20Var == null ? 0 : vx20Var.hashCode()) * 31;
        pn5 pn5Var = this.b;
        int iHashCode2 = (iHashCode + (pn5Var == null ? 0 : pn5Var.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        cy20 cy20Var = this.d;
        return iHashCode3 + (cy20Var != null ? cy20Var.hashCode() : 0);
    }

    public final String toString() {
        return "ConditionsCardViewed(alertType=" + this.a + ", subtitleSource=" + this.b + ", reviewsCount=" + this.c + ", conditionKey=" + this.d + ")";
    }
}
