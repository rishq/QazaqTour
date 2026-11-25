package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class is7 {
    public final List a;
    public final q0u b;
    public final List c;
    public final q0u d;

    public is7(List list, q0u q0uVar, List list2, q0u q0uVar2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = q0uVar;
        this.c = list2;
        this.d = q0uVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is7)) {
            return false;
        }
        is7 is7Var = (is7) obj;
        return Intrinsics.f(this.a, is7Var.a) && Intrinsics.f(this.b, is7Var.b) && Intrinsics.f(this.c, is7Var.c) && Intrinsics.f(this.d, is7Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        q0u q0uVar = this.b;
        int iB = fbu.b((iHashCode + (q0uVar == null ? 0 : Long.hashCode(q0uVar.a))) * 31, 31, this.c);
        q0u q0uVar2 = this.d;
        return iB + (q0uVar2 != null ? Long.hashCode(q0uVar2.a) : 0);
    }

    public final String toString() {
        return "DeleteRouteResult(previousRoutes=" + this.a + ", previousSelectedRouteId=" + this.b + ", previousLineSegments=" + this.c + ", newSelectedRouteId=" + this.d + ")";
    }
}
