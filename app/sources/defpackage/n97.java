package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n97 implements x97 {
    public final h40 a;
    public final d50 b;

    public n97(h40 h40Var, d50 d50Var) {
        h40Var.getClass();
        this.a = h40Var;
        this.b = d50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n97)) {
            return false;
        }
        n97 n97Var = (n97) obj;
        return Intrinsics.f(this.a, n97Var.a) && Intrinsics.f(this.b, n97Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d50 d50Var = this.b;
        return iHashCode + (d50Var == null ? 0 : Long.hashCode(d50Var.a));
    }

    public final String toString() {
        return "NavigateToNavigator(mapIdentity=" + this.a + ", selectWaypointId=" + this.b + ")";
    }
}
