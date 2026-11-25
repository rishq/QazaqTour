package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r920 {
    public final qbv a;
    public final int b;
    public final double c;
    public final id20 d;
    public final vg9 e;

    public r920(qbv qbvVar, int i, double d, id20 id20Var, vg9 vg9Var) {
        vg9Var.getClass();
        this.a = qbvVar;
        this.b = i;
        this.c = d;
        this.d = id20Var;
        this.e = vg9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r920)) {
            return false;
        }
        r920 r920Var = (r920) obj;
        return this.a.equals(r920Var.a) && this.b == r920Var.b && Double.compare(this.c, r920Var.c) == 0 && Intrinsics.f(this.d, r920Var.d) && this.e == r920Var.e;
    }

    public final int hashCode() {
        int iA = jg3.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
        id20 id20Var = this.d;
        return this.e.hashCode() + ((iA + (id20Var == null ? 0 : id20Var.hashCode())) * 31);
    }

    public final String toString() {
        return "SegmentCache(segment=" + this.a + ", index=" + this.b + ", percentComplete=" + this.c + ", userDirectionVector=" + this.d + ", userDirection=" + this.e + ")";
    }
}
