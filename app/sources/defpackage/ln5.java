package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ln5 {
    public final woy a;
    public final x8g b;
    public final lge c;
    public final vx20 d;

    public ln5(woy woyVar, x8g x8gVar, lge lgeVar, vx20 vx20Var) {
        this.a = woyVar;
        this.b = x8gVar;
        this.c = lgeVar;
        this.d = vx20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln5)) {
            return false;
        }
        ln5 ln5Var = (ln5) obj;
        return this.a.equals(ln5Var.a) && Intrinsics.f(this.b, ln5Var.b) && Intrinsics.f(this.c, ln5Var.c) && this.d == ln5Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        x8g x8gVar = this.b;
        int iHashCode2 = (iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        lge lgeVar = this.c;
        int iHashCode3 = (iHashCode2 + (lgeVar == null ? 0 : lgeVar.hashCode())) * 31;
        vx20 vx20Var = this.d;
        return iHashCode3 + (vx20Var != null ? vx20Var.hashCode() : 0);
    }

    public final String toString() {
        return "ConditionAlertViewState(htmlText=" + this.a + ", icon=" + this.b + ", gaugeLevel=" + this.c + ", alertType=" + this.d + ")";
    }
}
