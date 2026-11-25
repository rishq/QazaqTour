package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p7f {
    public final v6f a;
    public final no5 b;

    public p7f(v6f v6fVar, no5 no5Var) {
        v6fVar.getClass();
        this.a = v6fVar;
        this.b = no5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7f)) {
            return false;
        }
        p7f p7fVar = (p7f) obj;
        return Intrinsics.f(this.a, p7fVar.a) && Intrinsics.f(this.b, p7fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        no5 no5Var = this.b;
        return iHashCode + (no5Var == null ? 0 : no5Var.hashCode());
    }

    public final String toString() {
        return "SelectedReport(pin=" + this.a + ", report=" + this.b + ")";
    }
}
