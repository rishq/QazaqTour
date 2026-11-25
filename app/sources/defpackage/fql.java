package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fql {
    public final kee a;
    public final b40 b;
    public final rj00 c;

    public fql(kee keeVar, b40 b40Var, rj00 rj00Var) {
        keeVar.getClass();
        this.a = keeVar;
        this.b = b40Var;
        this.c = rj00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fql)) {
            return false;
        }
        fql fqlVar = (fql) obj;
        return Intrinsics.f(this.a, fqlVar.a) && Intrinsics.f(this.b, fqlVar.b) && Intrinsics.f(this.c, fqlVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b40 b40Var = this.b;
        int iHashCode2 = (iHashCode + (b40Var == null ? 0 : b40Var.hashCode())) * 31;
        rj00 rj00Var = this.c;
        return iHashCode2 + (rj00Var != null ? rj00Var.hashCode() : 0);
    }

    public final String toString() {
        return "NavigationDetectedState(gate=" + this.a + ", map=" + this.b + ", trailSession=" + this.c + ")";
    }
}
