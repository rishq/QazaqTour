package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i110 {
    public final p0u a;
    public final xer b;
    public final ei9 c;
    public final boolean d;

    public i110(p0u p0uVar, xer xerVar, ei9 ei9Var, boolean z) {
        xerVar.getClass();
        ei9Var.getClass();
        this.a = p0uVar;
        this.b = xerVar;
        this.c = ei9Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i110)) {
            return false;
        }
        i110 i110Var = (i110) obj;
        return Intrinsics.f(this.a, i110Var.a) && Intrinsics.f(this.b, i110Var.b) && Intrinsics.f(this.c, i110Var.c) && this.d == i110Var.d;
    }

    public final int hashCode() {
        p0u p0uVar = this.a;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + ((p0uVar == null ? 0 : p0uVar.hashCode()) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SessionUpdate(directions=" + this.a + ", progress=" + this.b + ", dismissedState=" + this.c + ", routeChanged=" + this.d + ")";
    }
}
